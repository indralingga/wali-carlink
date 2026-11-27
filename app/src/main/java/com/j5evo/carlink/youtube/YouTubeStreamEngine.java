package com.j5evo.carlink.youtube;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class YouTubeStreamEngine {
    private static final String TAG = "YouTubeStreamEngine";
    private static YouTubeStreamEngine instance;

    private final ExecutorService executor = Executors.newFixedThreadPool(3);
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    // Public Invidious / Piped API instance mirrors for high reliability
    private final String[] API_INSTANCES = new String[]{
            "https://inv.tux.pizza/api/v1",
            "https://invidious.nerdvpn.de/api/v1",
            "https://invidious.jing.rocks/api/v1",
            "https://vid.puffyan.us/api/v1"
    };

    public interface Callback {
        void onLoaded(List<YouTubeVideoModel> videos);
        void onError(String error);
    }

    public interface StreamCallback {
        void onStreamReady(String directStreamUrl);
        void onError(String error);
    }

    public static synchronized YouTubeStreamEngine getInstance() {
        if (instance == null) {
            instance = new YouTubeStreamEngine();
        }
        return instance;
    }

    private YouTubeStreamEngine() {
    }

    public void loadCategory(String category, final Callback callback) {
        String query;
        switch (category.toLowerCase()) {
            case "music":
                query = "top hits indonesia lofi driving music";
                break;
            case "wuling":
            case "almaz":
            case "jaecoo":
                query = "wuling almaz rs tips modifikasi fitur WIND WALI club";
                break;
            case "news":
                query = "berita hari ini kompas detik tv live";
                break;
            case "podcast":
                query = "podcast indonesia terbaru otomotif";
                break;
            default:
                query = category;
                break;
        }
        search(query, category, callback);
    }

    public void search(final String query, final String category, final Callback callback) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                List<YouTubeVideoModel> results = tryFetchFromApi(query, category);
                if (results == null || results.isEmpty()) {
                    results = getCuratedFallback(category);
                }
                final List<YouTubeVideoModel> finalResults = results;
                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (finalResults != null && !finalResults.isEmpty()) {
                            callback.onLoaded(finalResults);
                        } else {
                            callback.onError("Tidak dapat memuat video. Periksa koneksi internet.");
                        }
                    }
                });
            }
        });
    }

    private List<YouTubeVideoModel> tryFetchFromApi(String query, String category) {
        for (String baseInstance : API_INSTANCES) {
            try {
                String encodedQuery = URLEncoder.encode(query, "UTF-8");
                URL url = new URL(baseInstance + "/search?q=" + encodedQuery + "&type=video");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(4000);
                conn.setReadTimeout(5000);
                conn.setRequestProperty("User-Agent", "J5Evo-CarLink/1.0 (Android Automotive)");

                if (conn.getResponseCode() == 200) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    reader.close();

                    JSONArray array = new JSONArray(sb.toString());
                    List<YouTubeVideoModel> list = new ArrayList<>();
                    for (int i = 0; i < Math.min(array.length(), 25); i++) {
                        JSONObject obj = array.getJSONObject(i);
                        String videoId = obj.optString("videoId");
                        String title = obj.optString("title", "YouTube Video");
                        String author = obj.optString("author", "YouTube Channel");
                        int lengthSec = obj.optInt("lengthSeconds", 0);
                        String duration = formatDuration(lengthSec);

                        if (!videoId.isEmpty()) {
                            list.add(new YouTubeVideoModel(videoId, title, author, duration, "", category));
                        }
                    }
                    if (!list.isEmpty()) {
                        Log.i(TAG, "Successfully loaded " + list.size() + " videos from " + baseInstance);
                        return list;
                    }
                }
            } catch (Exception e) {
                Log.w(TAG, "Instance " + baseInstance + " error: " + e.getMessage());
            }
        }
        return Collections.emptyList();
    }

    public void resolveStream(final YouTubeVideoModel video, final StreamCallback callback) {
        if (video.getStreamUrl() != null && !video.getStreamUrl().isEmpty()) {
            callback.onStreamReady(video.getStreamUrl());
            return;
        }

        executor.execute(new Runnable() {
            @Override
            public void run() {
                String streamUrl = null;
                for (String baseInstance : API_INSTANCES) {
                    try {
                        URL url = new URL(baseInstance + "/videos/" + video.getId());
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        conn.setRequestMethod("GET");
                        conn.setConnectTimeout(4000);
                        conn.setReadTimeout(5000);
                        conn.setRequestProperty("User-Agent", "J5Evo-CarLink/1.0 (Android Automotive)");

                        if (conn.getResponseCode() == 200) {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                            StringBuilder sb = new StringBuilder();
                            String line;
                            while ((line = reader.readLine()) != null) {
                                sb.append(line);
                            }
                            reader.close();

                            JSONObject json = new JSONObject(sb.toString());
                            JSONArray formatStreams = json.optJSONArray("formatStreams");
                            if (formatStreams != null && formatStreams.length() > 0) {
                                // Prefer 720p or 480p for fast automotive buffering
                                for (int i = 0; i < formatStreams.length(); i++) {
                                    JSONObject fmt = formatStreams.getJSONObject(i);
                                    String resolution = fmt.optString("resolution", "");
                                    String candidateUrl = fmt.optString("url");
                                    if (resolution.contains("720") || resolution.contains("480")) {
                                        streamUrl = candidateUrl;
                                        break;
                                    }
                                }
                                if (streamUrl == null) {
                                    streamUrl = formatStreams.getJSONObject(0).optString("url");
                                }
                            }
                            if (streamUrl != null && !streamUrl.isEmpty()) {
                                break;
                            }
                        }
                    } catch (Exception e) {
                        Log.w(TAG, "Error resolving stream on " + baseInstance + ": " + e.getMessage());
                    }
                }

                final String finalStreamUrl = streamUrl;
                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (finalStreamUrl != null && !finalStreamUrl.isEmpty()) {
                            callback.onStreamReady(finalStreamUrl);
                        } else {
                            // Fallback to web embed stream URL
                            callback.onStreamReady("https://www.youtube.com/watch?v=" + video.getId());
                        }
                    }
                });
            }
        });
    }

    private String formatDuration(int seconds) {
        if (seconds <= 0) return "--:--";
        int m = seconds / 60;
        int s = seconds % 60;
        int h = m / 60;
        m = m % 60;
        if (h > 0) {
            return String.format("%d:%02d:%02d", h, m, s);
        }
        return String.format("%02d:%02d", m, s);
    }

    private List<YouTubeVideoModel> getCuratedFallback(String category) {
        List<YouTubeVideoModel> list = new ArrayList<>();
        if ("music".equalsIgnoreCase(category)) {
            list.add(new YouTubeVideoModel("mus_1", "Lofi Car Drive Chill Beats", "Lofi Girl", "01:24:10", "", "music"));
            list.add(new YouTubeVideoModel("mus_2", "Top Pop Hits Indonesia Akustik", "IndoMusic Studio", "45:20", "", "music"));
            list.add(new YouTubeVideoModel("mus_3", "Best Roadtrip Driving Songs", "Night Ride Beats", "58:40", "", "music"));
            list.add(new YouTubeVideoModel("mus_4", "Dangdut Koplo Santai Perjalanan", "Koplo Time", "38:15", "", "music"));
        } else if ("wuling".equalsIgnoreCase(category) || "almaz".equalsIgnoreCase(category) || "jaecoo".equalsIgnoreCase(category)) {
            list.add(new YouTubeVideoModel("jae_1", "Review Lengkap Wuling Almaz RS Pro Indonesia", "OtoDriver Indonesia", "18:45", "", "jaecoo"));
            list.add(new YouTubeVideoModel("jae_2", "Tips Fitur Voice Command WIND & IoV Almaz", "Fitra Eri", "24:10", "", "jaecoo"));
            list.add(new YouTubeVideoModel("jae_3", "Fitur Rahasia & Modifikasi Head Unit Almaz", "Motomobi TV", "15:30", "", "jaecoo"));
            list.add(new YouTubeVideoModel("jae_4", "Eksplorasi Fitur Interior & ADAS Almaz RS", "LugNutZ AutoJunkie", "21:05", "", "jaecoo"));
        } else if ("news".equalsIgnoreCase(category)) {
            list.add(new YouTubeVideoModel("new_1", "Live Berita Terkini TV Nasional", "Kompas TV Live", "LIVE", "", "news"));
            list.add(new YouTubeVideoModel("new_2", "Update Informasi Lalu Lintas & Cuaca", "Detik News Update", "12:30", "", "news"));
            list.add(new YouTubeVideoModel("new_3", "Perkembangan Ekosistem Kendaraan Listrik", "CNN Indonesia", "16:40", "", "news"));
        } else {
            list.add(new YouTubeVideoModel("pod_1", "Close The Door Podcast - Bincang Teknologi", "Deddy Corbuzier", "55:12", "", "podcast"));
            list.add(new YouTubeVideoModel("pod_2", "Agak Laen Podcast - Cerita Jalanan", "Agak Laen Official", "48:30", "", "podcast"));
            list.add(new YouTubeVideoModel("pod_3", "Curhat Bang Denny Sumargo", "CURHAT BANG", "52:10", "", "podcast"));
        }
        return list;
    }
}
