package com.j5evo.carlink.youtube;

import android.content.Context;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class CarYouTubeNativePlayerView extends FrameLayout implements TextureView.SurfaceTextureListener {
    private static final String TAG = "CarYouTubePlayer";

    private TextureView textureView;
    private Surface surface;
    private MediaPlayer mediaPlayer;
    private final Handler handler = new Handler(Looper.getMainLooper());

    // UI Components
    private FrameLayout playerContainer;
    private FrameLayout drivingSafetyOverlay;
    private TextView tvDrivingTitle;
    private TextView tvDrivingTrack;
    private LinearLayout controlsOverlay;
    private ImageView btnPlayPause;
    private SeekBar seekBar;
    private TextView tvTime;
    private TextView tvVideoTitle;
    private TextView tvVideoChannel;
    private ProgressBar bufferProgress;

    // Feed / List UI
    private LinearLayout feedContainer;
    private ListView videoListView;
    private VideoAdapter videoAdapter;
    private EditText etSearch;

    // State
    private final List<YouTubeVideoModel> videoList = new ArrayList<>();
    private int currentPlayingIndex = -1;
    private YouTubeVideoModel currentVideo;
    private boolean isPlaying = false;
    private boolean isDriving = false;
    private boolean isUserSeeking = false;
    private String currentGear = "P";

    private final Runnable progressTracker = new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer != null && isPlaying && !isUserSeeking) {
                try {
                    int pos = mediaPlayer.getCurrentPosition();
                    int dur = mediaPlayer.getDuration();
                    if (dur > 0) {
                        seekBar.setMax(dur);
                        seekBar.setProgress(pos);
                        tvTime.setText(formatTime(pos) + " / " + formatTime(dur));
                    }
                } catch (Exception ignored) {
                }
            }
            handler.postDelayed(this, 1000);
        }
    };

    public CarYouTubeNativePlayerView(Context context) {
        super(context);
        init(context);
    }

    public CarYouTubeNativePlayerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        setBackgroundColor(Color.parseColor("#0C0F14"));

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        // ==========================================
        // 1. TOP SECTION: VIDEO PLAYER & CONTROLS (Aspect ~16:9 on portrait screen)
        // ==========================================
        playerContainer = new FrameLayout(context);
        int playerHeight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 280, getResources().getDisplayMetrics());
        LinearLayout.LayoutParams playerParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, playerHeight);
        playerContainer.setLayoutParams(playerParams);
        playerContainer.setBackgroundColor(Color.BLACK);

        textureView = new TextureView(context);
        textureView.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        textureView.setSurfaceTextureListener(this);
        playerContainer.addView(textureView);

        // Buffer progress indicator
        bufferProgress = new ProgressBar(context);
        LayoutParams bpParams = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        bpParams.gravity = Gravity.CENTER;
        bufferProgress.setLayoutParams(bpParams);
        bufferProgress.setVisibility(GONE);
        playerContainer.addView(bufferProgress);

        // Controls overlay (Play, SeekBar, Titles)
        buildControlsOverlay(context);
        playerContainer.addView(controlsOverlay);

        // Safety driving mode overlay (HUD)
        buildDrivingSafetyOverlay(context);
        playerContainer.addView(drivingSafetyOverlay);

        root.addView(playerContainer);

        // ==========================================
        // 2. BOTTOM SECTION: QUICK CATEGORIES, SEARCH, & VIDEO LIST
        // ==========================================
        feedContainer = new LinearLayout(context);
        feedContainer.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams feedParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f);
        feedContainer.setLayoutParams(feedParams);
        feedContainer.setPadding(20, 16, 20, 16);

        // Search Bar & Categories
        buildSearchAndCategoryBar(context);

        // Video Results ListView
        videoListView = new ListView(context);
        videoListView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f));
        videoListView.setDivider(null);
        videoListView.setDividerHeight(12);
        videoAdapter = new VideoAdapter();
        videoListView.setAdapter(videoAdapter);
        feedContainer.addView(videoListView);

        root.addView(feedContainer);
        addView(root);

        // Load initial music category
        loadCategory("music");
    }

    private void buildControlsOverlay(Context context) {
        controlsOverlay = new LinearLayout(context);
        controlsOverlay.setOrientation(LinearLayout.VERTICAL);
        controlsOverlay.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        controlsOverlay.setBackgroundColor(Color.parseColor("#55000000"));
        controlsOverlay.setPadding(16, 12, 16, 12);

        // Top info bar
        LinearLayout topBar = new LinearLayout(context);
        topBar.setOrientation(LinearLayout.VERTICAL);
        topBar.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        tvVideoTitle = new TextView(context);
        tvVideoTitle.setTextColor(Color.WHITE);
        tvVideoTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        tvVideoTitle.setTypeface(Typeface.DEFAULT_BOLD);
        tvVideoTitle.setText("WALI Carlink Native YouTube Player");
        tvVideoTitle.setSingleLine(true);
        topBar.addView(tvVideoTitle);

        tvVideoChannel = new TextView(context);
        tvVideoChannel.setTextColor(Color.parseColor("#00E5FF"));
        tvVideoChannel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvVideoChannel.setText("Bebas Iklan • Audio Hardware Decoding");
        topBar.addView(tvVideoChannel);

        controlsOverlay.addView(topBar);

        // Center space (tap to toggle controls)
        View centerSpacer = new View(context);
        LinearLayout.LayoutParams spacerParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f);
        centerSpacer.setLayoutParams(spacerParams);
        centerSpacer.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePlayPause();
            }
        });
        controlsOverlay.addView(centerSpacer);

        // Bottom control row
        LinearLayout bottomBar = new LinearLayout(context);
        bottomBar.setOrientation(LinearLayout.HORIZONTAL);
        bottomBar.setGravity(Gravity.CENTER_VERTICAL);
        bottomBar.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        btnPlayPause = new ImageView(context);
        int btnSize = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 44, getResources().getDisplayMetrics());
        btnPlayPause.setLayoutParams(new LinearLayout.LayoutParams(btnSize, btnSize));
        btnPlayPause.setImageResource(android.R.drawable.ic_media_play);
        btnPlayPause.setColorFilter(Color.WHITE);
        btnPlayPause.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePlayPause();
            }
        });
        bottomBar.addView(btnPlayPause);

        seekBar = new SeekBar(context);
        LinearLayout.LayoutParams sbParams = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        sbParams.setMargins(12, 0, 12, 0);
        seekBar.setLayoutParams(sbParams);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    tvTime.setText(formatTime(progress) + " / " + formatTime(seekBar.getMax()));
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                isUserSeeking = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                isUserSeeking = false;
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.seekTo(seekBar.getProgress());
                    } catch (Exception ignored) {
                    }
                }
            }
        });
        bottomBar.addView(seekBar);

        tvTime = new TextView(context);
        tvTime.setTextColor(Color.parseColor("#B0BEC5"));
        tvTime.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvTime.setText("00:00 / 00:00");
        bottomBar.addView(tvTime);

        controlsOverlay.addView(bottomBar);
    }

    private void buildDrivingSafetyOverlay(Context context) {
        drivingSafetyOverlay = new FrameLayout(context);
        drivingSafetyOverlay.setLayoutParams(new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        drivingSafetyOverlay.setBackgroundColor(Color.parseColor("#FA0B0E14"));
        drivingSafetyOverlay.setVisibility(GONE);

        LinearLayout card = new LinearLayout(context);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        LayoutParams cardParams = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.gravity = Gravity.CENTER;
        card.setLayoutParams(cardParams);
        card.setPadding(32, 24, 32, 24);

        TextView icon = new TextView(context);
        icon.setText("🛡️");
        icon.setTextSize(TypedValue.COMPLEX_UNIT_SP, 36);
        icon.setGravity(Gravity.CENTER);
        card.addView(icon);

        tvDrivingTitle = new TextView(context);
        tvDrivingTitle.setText("MODE BERKENDARA AMAN");
        tvDrivingTitle.setTextColor(Color.parseColor("#00E5FF"));
        tvDrivingTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        tvDrivingTitle.setTypeface(Typeface.DEFAULT_BOLD);
        tvDrivingTitle.setGravity(Gravity.CENTER);
        tvDrivingTitle.setPadding(0, 10, 0, 4);
        card.addView(tvDrivingTitle);

        TextView desc = new TextView(context);
        desc.setText("Layar video dinonaktifkan demi keselamatan saat mobil melaju.\nAudio tetap diputar melalui sistem speaker kabin Wuling Almaz.");
        desc.setTextColor(Color.parseColor("#90A4AE"));
        desc.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        desc.setGravity(Gravity.CENTER);
        desc.setLineSpacing(4, 1.0f);
        card.addView(desc);

        tvDrivingTrack = new TextView(context);
        tvDrivingTrack.setTextColor(Color.parseColor("#FFD600"));
        tvDrivingTrack.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        tvDrivingTrack.setTypeface(Typeface.DEFAULT_BOLD);
        tvDrivingTrack.setGravity(Gravity.CENTER);
        tvDrivingTrack.setPadding(0, 12, 0, 0);
        tvDrivingTrack.setText("Memutar: -");
        card.addView(tvDrivingTrack);

        drivingSafetyOverlay.addView(card);
    }

    private void buildSearchAndCategoryBar(Context context) {
        // Search row
        LinearLayout searchRow = new LinearLayout(context);
        searchRow.setOrientation(LinearLayout.HORIZONTAL);
        searchRow.setGravity(Gravity.CENTER_VERTICAL);
        searchRow.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        etSearch = new EditText(context);
        etSearch.setLayoutParams(new LinearLayout.LayoutParams(0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 44, getResources().getDisplayMetrics()), 1.0f));
        etSearch.setHint("Cari lagu, video, atau topik...");
        etSearch.setHintTextColor(Color.parseColor("#607D8B"));
        etSearch.setTextColor(Color.WHITE);
        etSearch.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        etSearch.setBackgroundColor(Color.parseColor("#18202B"));
        etSearch.setPadding(20, 0, 20, 0);
        searchRow.addView(etSearch);

        TextView btnSearch = new TextView(context);
        btnSearch.setText("Cari");
        btnSearch.setTextColor(Color.WHITE);
        btnSearch.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        btnSearch.setTypeface(Typeface.DEFAULT_BOLD);
        btnSearch.setGravity(Gravity.CENTER);
        btnSearch.setBackgroundColor(Color.parseColor("#E53935"));
        int btnW = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 70, getResources().getDisplayMetrics());
        btnSearch.setLayoutParams(new LinearLayout.LayoutParams(btnW, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 44, getResources().getDisplayMetrics())));
        btnSearch.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                String q = etSearch.getText().toString().trim();
                if (!q.isEmpty()) {
                    performSearch(q);
                }
            }
        });
        searchRow.addView(btnSearch);

        feedContainer.addView(searchRow);

        // Quick Category pills
        LinearLayout catRow = new LinearLayout(context);
        catRow.setOrientation(LinearLayout.HORIZONTAL);
        catRow.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        catRow.setPadding(0, 12, 0, 12);

        addCategoryPill(catRow, "🎵 Musik", "music");
        addCategoryPill(catRow, "🚗 Wuling Almaz", "wuling");
        addCategoryPill(catRow, "📰 Berita", "news");
        addCategoryPill(catRow, "🎙️ Podcast", "podcast");

        feedContainer.addView(catRow);
    }

    private void addCategoryPill(LinearLayout parent, final String label, final String categoryKey) {
        TextView pill = new TextView(getContext());
        pill.setText(label);
        pill.setTextColor(Color.parseColor("#E0E0E0"));
        pill.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        pill.setGravity(Gravity.CENTER);
        pill.setBackgroundColor(Color.parseColor("#1C2633"));
        pill.setPadding(20, 10, 20, 10);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        params.setMargins(4, 0, 4, 0);
        pill.setLayoutParams(params);
        pill.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                loadCategory(categoryKey);
            }
        });
        parent.addView(pill);
    }

    public void loadCategory(String category) {
        bufferProgress.setVisibility(VISIBLE);
        YouTubeStreamEngine.getInstance().loadCategory(category, new YouTubeStreamEngine.Callback() {
            @Override
            public void onLoaded(List<YouTubeVideoModel> videos) {
                bufferProgress.setVisibility(GONE);
                videoList.clear();
                videoList.addAll(videos);
                videoAdapter.notifyDataSetChanged();
                if (!videos.isEmpty() && currentVideo == null) {
                    playVideo(0);
                }
            }

            @Override
            public void onError(String error) {
                bufferProgress.setVisibility(GONE);
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void performSearch(String query) {
        bufferProgress.setVisibility(VISIBLE);
        YouTubeStreamEngine.getInstance().search(query, "search", new YouTubeStreamEngine.Callback() {
            @Override
            public void onLoaded(List<YouTubeVideoModel> videos) {
                bufferProgress.setVisibility(GONE);
                videoList.clear();
                videoList.addAll(videos);
                videoAdapter.notifyDataSetChanged();
                if (!videos.isEmpty()) {
                    playVideo(0);
                }
            }

            @Override
            public void onError(String error) {
                bufferProgress.setVisibility(GONE);
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void playVideo(final int index) {
        if (index < 0 || index >= videoList.size()) return;
        currentPlayingIndex = index;
        final YouTubeVideoModel video = videoList.get(index);
        currentVideo = video;

        tvVideoTitle.setText(video.getTitle());
        tvVideoChannel.setText(video.getChannelTitle());
        tvDrivingTrack.setText("Memutar: " + video.getTitle());
        bufferProgress.setVisibility(VISIBLE);

        YouTubeStreamEngine.getInstance().resolveStream(video, new YouTubeStreamEngine.StreamCallback() {
            @Override
            public void onStreamReady(String directStreamUrl) {
                startPlayback(directStreamUrl);
            }

            @Override
            public void onError(String error) {
                bufferProgress.setVisibility(GONE);
                Toast.makeText(getContext(), "Gagal memutar: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startPlayback(String streamUrl) {
        stop();
        try {
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build());

            if (surface != null && !isDriving) {
                mediaPlayer.setSurface(surface);
            }

            mediaPlayer.setDataSource(getContext(), Uri.parse(streamUrl));
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    bufferProgress.setVisibility(GONE);
                    mp.start();
                    isPlaying = true;
                    btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
                    handler.post(progressTracker);
                }
            });

            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    playNext();
                }
            });

            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    bufferProgress.setVisibility(GONE);
                    Log.w(TAG, "MediaPlayer error: what=" + what + " extra=" + extra);
                    return true;
                }
            });

            mediaPlayer.prepareAsync();
        } catch (Exception e) {
            bufferProgress.setVisibility(GONE);
            Log.e(TAG, "Error initializing MediaPlayer: " + e.getMessage());
        }
    }

    // ==========================================
    // SAFETY GEAR INTERLOCK FOR JAECOO J5
    // ==========================================
    public void setDrivingMode(boolean driving, String gearName) {
        this.isDriving = driving;
        this.currentGear = gearName;

        if (driving) {
            // Gear is D or R -> Hide video surface, activate audio-only safety overlay
            drivingSafetyOverlay.setVisibility(VISIBLE);
            tvDrivingTitle.setText("MODE BERKENDARA AMAN (Gigi " + gearName + ")");
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.setSurface(null);
                } catch (Exception ignored) {
                }
            }
        } else {
            // Gear is P -> Restore video surface
            drivingSafetyOverlay.setVisibility(GONE);
            if (mediaPlayer != null && surface != null) {
                try {
                    mediaPlayer.setSurface(surface);
                } catch (Exception ignored) {
                }
            }
        }
    }

    public void togglePlayPause() {
        if (mediaPlayer == null) return;
        try {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                isPlaying = false;
                btnPlayPause.setImageResource(android.R.drawable.ic_media_play);
            } else {
                mediaPlayer.start();
                isPlaying = true;
                btnPlayPause.setImageResource(android.R.drawable.ic_media_pause);
            }
        } catch (Exception ignored) {
        }
    }

    public void playNext() {
        if (!videoList.isEmpty()) {
            int next = (currentPlayingIndex + 1) % videoList.size();
            playVideo(next);
        }
    }

    public void playPrev() {
        if (!videoList.isEmpty()) {
            int prev = currentPlayingIndex - 1;
            if (prev < 0) prev = videoList.size() - 1;
            playVideo(prev);
        }
    }

    public void stop() {
        handler.removeCallbacks(progressTracker);
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception ignored) {
            }
            mediaPlayer = null;
        }
        isPlaying = false;
        btnPlayPause.setImageResource(android.R.drawable.ic_media_play);
    }

    @Override
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
        this.surface = new Surface(surfaceTexture);
        if (mediaPlayer != null && !isDriving) {
            try {
                mediaPlayer.setSurface(surface);
            } catch (Exception ignored) {
            }
        }
    }

    @Override
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int width, int height) {
    }

    @Override
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (surface != null) {
            surface.release();
            surface = null;
        }
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setSurface(null);
            } catch (Exception ignored) {
            }
        }
        return true;
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private String formatTime(int ms) {
        int seconds = (ms / 1000) % 60;
        int minutes = (ms / (1000 * 60)) % 60;
        int hours = ms / (1000 * 60 * 60);
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%02d:%02d", minutes, seconds);
    }

    // ==========================================
    // ADAPTER FOR VIDEO CARDS
    // ==========================================
    private class VideoAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return videoList.size();
        }

        @Override
        public Object getItem(int position) {
            return videoList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(final int position, View convertView, ViewGroup parent) {
            LinearLayout itemLayout;
            if (convertView == null) {
                itemLayout = new LinearLayout(getContext());
                itemLayout.setOrientation(LinearLayout.HORIZONTAL);
                itemLayout.setGravity(Gravity.CENTER_VERTICAL);
                itemLayout.setBackgroundColor(Color.parseColor("#141A24"));
                itemLayout.setPadding(16, 14, 16, 14);

                ImageView thumb = new ImageView(getContext());
                int thumbW = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 60, getResources().getDisplayMetrics());
                int thumbH = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 42, getResources().getDisplayMetrics());
                thumb.setLayoutParams(new LinearLayout.LayoutParams(thumbW, thumbH));
                thumb.setImageResource(android.R.drawable.ic_media_play);
                thumb.setColorFilter(Color.parseColor("#E53935"));
                itemLayout.addView(thumb);

                LinearLayout textCol = new LinearLayout(getContext());
                textCol.setOrientation(LinearLayout.VERTICAL);
                LinearLayout.LayoutParams colParams = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
                colParams.setMargins(16, 0, 16, 0);
                textCol.setLayoutParams(colParams);

                TextView title = new TextView(getContext());
                title.setId(View.generateViewId());
                title.setTextColor(Color.WHITE);
                title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
                title.setTypeface(Typeface.DEFAULT_BOLD);
                title.setSingleLine(true);
                textCol.addView(title);

                TextView channel = new TextView(getContext());
                channel.setId(View.generateViewId());
                channel.setTextColor(Color.parseColor("#90A4AE"));
                channel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
                channel.setSingleLine(true);
                textCol.addView(channel);

                itemLayout.addView(textCol);

                TextView dur = new TextView(getContext());
                dur.setId(View.generateViewId());
                dur.setTextColor(Color.parseColor("#FFD600"));
                dur.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
                itemLayout.addView(dur);

                itemLayout.setTag(new View[]{title, channel, dur});
            } else {
                itemLayout = (LinearLayout) convertView;
            }

            View[] holder = (View[]) itemLayout.getTag();
            TextView title = (TextView) holder[0];
            TextView channel = (TextView) holder[1];
            TextView dur = (TextView) holder[2];

            final YouTubeVideoModel item = videoList.get(position);
            title.setText(item.getTitle());
            channel.setText(item.getChannelTitle());
            dur.setText(item.getDuration());

            if (position == currentPlayingIndex) {
                itemLayout.setBackgroundColor(Color.parseColor("#263238"));
                title.setTextColor(Color.parseColor("#00E5FF"));
            } else {
                itemLayout.setBackgroundColor(Color.parseColor("#141A24"));
                title.setTextColor(Color.WHITE);
            }

            itemLayout.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    playVideo(position);
                }
            });

            return itemLayout;
        }
    }
}
