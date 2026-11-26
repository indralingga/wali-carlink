package com.j5evo.carlink.lyrics;

/* JADX INFO: compiled from: LyricsManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002#$B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J:\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00150\u0019J$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00042\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00150\u0019J\"\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u0004J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/j5evo/carlink/lyrics/LyricsManager;", "", "()V", "TAG", "", "<set-?>", "Lcom/j5evo/carlink/lyrics/LyricsManager$SongLyrics;", "currentLyrics", "getCurrentLyrics", "()Lcom/j5evo/carlink/lyrics/LyricsManager$SongLyrics;", "currentSongQuery", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "mainHandler", "Landroid/os/Handler;", "cleanTitleForSearch", "rawTitle", "executeLrclibSearch", "query", "fetchLocalMediaLyrics", "", "rawArtist", "dataPath", "onResult", "Lkotlin/Function1;", "fetchLyrics", "parseLrcContent", "content", "trackName", "artistName", "parseSyncedLyrics", "", "Lcom/j5evo/carlink/lyrics/LyricsManager$LyricLine;", "synced", "LyricLine", "SongLyrics", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LyricsManager {
    private static final java.lang.String TAG = "LyricsManager";
    private static com.j5evo.carlink.lyrics.LyricsManager.SongLyrics currentLyrics;
    private static java.lang.String currentSongQuery;
    public static final com.j5evo.carlink.lyrics.LyricsManager INSTANCE = new com.j5evo.carlink.lyrics.LyricsManager();
    private static final java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();
    private static final android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    public static final int $stable = 8;

    public final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics getCurrentLyrics() {
        return currentLyrics;
    }

    private LyricsManager() {
    }

    /* JADX INFO: compiled from: LyricsManager.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/j5evo/carlink/lyrics/LyricsManager$LyricLine;", "", "timeMs", "", "text", "", "(JLjava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTimeMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class LyricLine {
        public static final int $stable = 0;
        private final java.lang.String text;
        private final long timeMs;

        public static /* synthetic */ com.j5evo.carlink.lyrics.LyricsManager.LyricLine copy$default(com.j5evo.carlink.lyrics.LyricsManager.LyricLine lyricLine, long j, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                j = lyricLine.timeMs;
            }
            if ((i & 2) != 0) {
                str = lyricLine.text;
            }
            return lyricLine.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimeMs() {
            return this.timeMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getText() {
            return this.text;
        }

        public final com.j5evo.carlink.lyrics.LyricsManager.LyricLine copy(long timeMs, java.lang.String text) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            return new com.j5evo.carlink.lyrics.LyricsManager.LyricLine(timeMs, text);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.lyrics.LyricsManager.LyricLine)) {
                return false;
            }
            com.j5evo.carlink.lyrics.LyricsManager.LyricLine lyricLine = (com.j5evo.carlink.lyrics.LyricsManager.LyricLine) other;
            return this.timeMs == lyricLine.timeMs && kotlin.jvm.internal.Intrinsics.areEqual(this.text, lyricLine.text);
        }

        public final java.lang.String getText() {
            return this.text;
        }

        public final long getTimeMs() {
            return this.timeMs;
        }

        public int hashCode() {
            return (java.lang.Long.hashCode(this.timeMs) * 31) + this.text.hashCode();
        }

        public java.lang.String toString() {
            return "LyricLine(timeMs=" + this.timeMs + ", text=" + this.text + ")";
        }

        public LyricLine(long j, java.lang.String text) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            this.timeMs = j;
            this.text = text;
        }
    }

    /* JADX INFO: compiled from: LyricsManager.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/j5evo/carlink/lyrics/LyricsManager$SongLyrics;", "", "trackName", "", "artistName", "lines", "", "Lcom/j5evo/carlink/lyrics/LyricsManager$LyricLine;", "isSynced", "", "plainLyrics", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "getArtistName", "()Ljava/lang/String;", "()Z", "getLines", "()Ljava/util/List;", "getPlainLyrics", "getTrackName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class SongLyrics {
        public static final int $stable = 8;
        private final java.lang.String artistName;
        private final boolean isSynced;
        private final java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> lines;
        private final java.lang.String plainLyrics;
        private final java.lang.String trackName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.j5evo.carlink.lyrics.LyricsManager.SongLyrics copy$default(com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyrics, java.lang.String str, java.lang.String str2, java.util.List list, boolean z, java.lang.String str3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = songLyrics.trackName;
            }
            if ((i & 2) != 0) {
                str2 = songLyrics.artistName;
            }
            java.lang.String str4 = str2;
            if ((i & 4) != 0) {
                list = songLyrics.lines;
            }
            java.util.List list2 = list;
            if ((i & 8) != 0) {
                z = songLyrics.isSynced;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                str3 = songLyrics.plainLyrics;
            }
            return songLyrics.copy(str, str4, list2, z2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getTrackName() {
            return this.trackName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getArtistName() {
            return this.artistName;
        }

        public final java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> component3() {
            return this.lines;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSynced() {
            return this.isSynced;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getPlainLyrics() {
            return this.plainLyrics;
        }

        public final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics copy(java.lang.String trackName, java.lang.String artistName, java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> lines, boolean isSynced, java.lang.String plainLyrics) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trackName, "trackName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artistName, "artistName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lines, "lines");
            return new com.j5evo.carlink.lyrics.LyricsManager.SongLyrics(trackName, artistName, lines, isSynced, plainLyrics);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.lyrics.LyricsManager.SongLyrics)) {
                return false;
            }
            com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyrics = (com.j5evo.carlink.lyrics.LyricsManager.SongLyrics) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.trackName, songLyrics.trackName) && kotlin.jvm.internal.Intrinsics.areEqual(this.artistName, songLyrics.artistName) && kotlin.jvm.internal.Intrinsics.areEqual(this.lines, songLyrics.lines) && this.isSynced == songLyrics.isSynced && kotlin.jvm.internal.Intrinsics.areEqual(this.plainLyrics, songLyrics.plainLyrics);
        }

        public final java.lang.String getArtistName() {
            return this.artistName;
        }

        public final java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> getLines() {
            return this.lines;
        }

        public final java.lang.String getPlainLyrics() {
            return this.plainLyrics;
        }

        public final java.lang.String getTrackName() {
            return this.trackName;
        }

        public int hashCode() {
            int iHashCode = ((((((this.trackName.hashCode() * 31) + this.artistName.hashCode()) * 31) + this.lines.hashCode()) * 31) + java.lang.Boolean.hashCode(this.isSynced)) * 31;
            java.lang.String str = this.plainLyrics;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final boolean isSynced() {
            return this.isSynced;
        }

        public java.lang.String toString() {
            return "SongLyrics(trackName=" + this.trackName + ", artistName=" + this.artistName + ", lines=" + this.lines + ", isSynced=" + this.isSynced + ", plainLyrics=" + this.plainLyrics + ")";
        }

        public SongLyrics(java.lang.String trackName, java.lang.String artistName, java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> lines, boolean z, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trackName, "trackName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artistName, "artistName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lines, "lines");
            this.trackName = trackName;
            this.artistName = artistName;
            this.lines = lines;
            this.isSynced = z;
            this.plainLyrics = str;
        }
    }

    public final java.lang.String cleanTitleForSearch(java.lang.String rawTitle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawTitle, "rawTitle");
        return kotlin.text.StringsKt.trim((java.lang.CharSequence) new kotlin.text.Regex("\\s+").replace(new kotlin.text.Regex("[|/•~_]").replace(new kotlin.text.Regex("(?i)\\s*(feat\\.|ft\\.|featuring)\\s+[^,\\-\\]\\)]+").replace(new kotlin.text.Regex("(?i)\\[(official\\s*(music\\s*)?video|official\\s*audio|lyric\\s*video|lirik|lyrics|audio|remastered|hd|4k|live|clip|acoustic|cover|320\\s*kbps|128\\s*kbps|lagu.*?|mp3.*?|free\\s*download|hq).*?\\]").replace(new kotlin.text.Regex("(?i)\\((official\\s*(music\\s*)?video|official\\s*audio|lyric\\s*video|lirik|lyrics|audio|remastered|hd|4k|live|clip|acoustic|cover|320\\s*kbps|128\\s*kbps|full\\s*album|hq).*?\\)").replace(new kotlin.text.Regex("(?i)(y2mate(\\.com)?|planetlagu|stafaband|lagu123|mp3skulls?|ytmp3|spotifydown|downloadlagu|matikiri)[-_\\s]*").replace(kotlin.text.StringsKt.replace(new kotlin.text.Regex("^[0-9]{1,3}[\\.\\-_\\s]+").replace(new kotlin.text.Regex("(?i)\\.(mp3|m4a|flac|wav|aac|ogg|opus|wma|mp4|webm)$").replace(kotlin.text.StringsKt.trim((java.lang.CharSequence) rawTitle).toString(), ""), ""), "- YouTube", "", true), ""), ""), ""), ""), " "), " ")).toString();
    }

    public final java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> parseSyncedLyrics(java.lang.String synced) {
        java.lang.String string;
        java.lang.Long longOrNull;
        java.lang.Long longOrNull2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(synced, "synced");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.regex.Pattern patternCompile = java.util.regex.Pattern.compile("\\[(\\d{2}):(\\d{2})\\.(\\d{2,3})\\](.*)");
        java.util.Iterator it = kotlin.text.StringsKt.split$default((java.lang.CharSequence) synced, new java.lang.String[]{"\n"}, false, 0, 6, (java.lang.Object) null).iterator();
        while (it.hasNext()) {
            java.util.regex.Matcher matcher = patternCompile.matcher(kotlin.text.StringsKt.trim((java.lang.CharSequence) it.next()).toString());
            if (matcher.matches()) {
                java.lang.String strGroup = matcher.group(1);
                long jLongValue = 0;
                long jLongValue2 = (strGroup == null || (longOrNull2 = kotlin.text.StringsKt.toLongOrNull(strGroup)) == null) ? 0L : longOrNull2.longValue();
                java.lang.String strGroup2 = matcher.group(2);
                if (strGroup2 != null && (longOrNull = kotlin.text.StringsKt.toLongOrNull(strGroup2)) != null) {
                    jLongValue = longOrNull.longValue();
                }
                java.lang.String strGroup3 = matcher.group(3);
                if (strGroup3 == null) {
                    strGroup3 = "0";
                }
                long j = (jLongValue2 * 60000) + (jLongValue * 1000) + (strGroup3.length() == 2 ? java.lang.Long.parseLong(strGroup3) * ((long) 10) : java.lang.Long.parseLong(strGroup3));
                java.lang.String strGroup4 = matcher.group(4);
                if (strGroup4 == null || (string = kotlin.text.StringsKt.trim((java.lang.CharSequence) strGroup4).toString()) == null) {
                    string = "";
                }
                arrayList.add(new com.j5evo.carlink.lyrics.LyricsManager.LyricLine(j, string));
            }
        }
        return kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.j5evo.carlink.lyrics.LyricsManager$parseSyncedLyrics$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Long.valueOf(((com.j5evo.carlink.lyrics.LyricsManager.LyricLine) t).getTimeMs()), java.lang.Long.valueOf(((com.j5evo.carlink.lyrics.LyricsManager.LyricLine) t2).getTimeMs()));
            }
        });
    }

    public static /* synthetic */ com.j5evo.carlink.lyrics.LyricsManager.SongLyrics parseLrcContent$default(com.j5evo.carlink.lyrics.LyricsManager lyricsManager, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        return lyricsManager.parseLrcContent(str, str2, str3);
    }

    public final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics parseLrcContent(java.lang.String content, java.lang.String trackName, java.lang.String artistName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(trackName, "trackName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artistName, "artistName");
        java.util.ArrayList syncedLyrics = parseSyncedLyrics(content);
        boolean z = !syncedLyrics.isEmpty();
        java.lang.String str = !z ? content : null;
        if (!z) {
            java.util.List listSplit$default = kotlin.text.StringsKt.split$default((java.lang.CharSequence) content, new java.lang.String[]{"\n"}, false, 0, 6, (java.lang.Object) null);
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            java.util.Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.j5evo.carlink.lyrics.LyricsManager.LyricLine(-1L, kotlin.text.StringsKt.trim((java.lang.CharSequence) it.next()).toString()));
            }
            syncedLyrics = arrayList;
        }
        return new com.j5evo.carlink.lyrics.LyricsManager.SongLyrics(trackName, artistName, syncedLyrics, z, str);
    }

    public static /* synthetic */ void fetchLocalMediaLyrics$default(com.j5evo.carlink.lyrics.LyricsManager lyricsManager, java.lang.String str, java.lang.String str2, java.lang.String str3, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        lyricsManager.fetchLocalMediaLyrics(str, str2, str3, function1);
    }

    public final void fetchLocalMediaLyrics(java.lang.String rawTitle, java.lang.String rawArtist, java.lang.String dataPath, final kotlin.jvm.functions.Function1<? super com.j5evo.carlink.lyrics.LyricsManager.SongLyrics, kotlin.Unit> onResult) {
        java.lang.String strCleanTitleForSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawTitle, "rawTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "onResult");
        final java.lang.String strCleanTitleForSearch2 = cleanTitleForSearch(rawTitle);
        java.lang.String str = rawArtist;
        if (str == null || kotlin.text.StringsKt.isBlank(str) || kotlin.text.StringsKt.equals(rawArtist, "Artis Lokal", true) || kotlin.text.StringsKt.equals(rawArtist, "<unknown>", true) || kotlin.text.StringsKt.equals(rawArtist, "Unknown Artist", true) || kotlin.text.StringsKt.equals(rawArtist, "Unknown", true)) {
            strCleanTitleForSearch = "";
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(rawArtist);
            strCleanTitleForSearch = cleanTitleForSearch(rawArtist);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String str2 = strCleanTitleForSearch2;
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str2, (java.lang.CharSequence) " - ", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str2, (java.lang.CharSequence) " – ", false, 2, (java.lang.Object) null)) {
            java.util.List listSplit$default = kotlin.text.StringsKt.split$default((java.lang.CharSequence) str2, new java.lang.String[]{kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str2, (java.lang.CharSequence) " – ", false, 2, (java.lang.Object) null) ? " – " : " - "}, false, 0, 6, (java.lang.Object) null);
            if (listSplit$default.size() >= 2) {
                java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) listSplit$default.get(0)).toString();
                java.lang.String string2 = kotlin.text.StringsKt.trim((java.lang.CharSequence) kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.drop(listSplit$default, 1), " ", null, null, 0, null, null, 62, null)).toString();
                if ((!kotlin.text.StringsKt.isBlank(string)) && (!kotlin.text.StringsKt.isBlank(string2))) {
                    arrayList.add(string + " " + string2);
                    arrayList.add(string2);
                }
            }
        }
        if (true ^ kotlin.text.StringsKt.isBlank(strCleanTitleForSearch)) {
            arrayList.add(strCleanTitleForSearch + " " + strCleanTitleForSearch2);
            arrayList.add(strCleanTitleForSearch2 + " " + strCleanTitleForSearch);
        }
        arrayList.add(strCleanTitleForSearch2);
        java.util.List listDistinct = kotlin.collections.CollectionsKt.distinct(arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj : listDistinct) {
            if (((java.lang.String) obj).length() >= 2) {
                arrayList2.add(obj);
            }
        }
        final java.util.ArrayList arrayList3 = arrayList2;
        android.util.Log.d(TAG, "fetchLocalMediaLyrics for '" + rawTitle + "' with candidate queries: " + arrayList3);
        executor.execute(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.lyrics.LyricsManager.fetchLocalMediaLyrics$lambda$5(arrayList3, strCleanTitleForSearch2, onResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLocalMediaLyrics$lambda$5(java.util.List uniqueQueries, java.lang.String cleanTitle, final kotlin.jvm.functions.Function1 onResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uniqueQueries, "$uniqueQueries");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanTitle, "$cleanTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        java.util.Iterator it = uniqueQueries.iterator();
        while (it.hasNext()) {
            java.lang.String str = (java.lang.String) it.next();
            final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyricsExecuteLrclibSearch = INSTANCE.executeLrclibSearch(str);
            if (songLyricsExecuteLrclibSearch != null && (!songLyricsExecuteLrclibSearch.getLines().isEmpty())) {
                currentLyrics = songLyricsExecuteLrclibSearch;
                currentSongQuery = cleanTitle;
                android.util.Log.d(TAG, "Lirik ditemukan untuk query '" + str + "': " + songLyricsExecuteLrclibSearch.getTrackName() + " - " + songLyricsExecuteLrclibSearch.getArtistName() + " (" + songLyricsExecuteLrclibSearch.getLines().size() + " baris)");
                mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.lyrics.LyricsManager.fetchLocalMediaLyrics$lambda$5$lambda$3(onResult, songLyricsExecuteLrclibSearch);
                    }
                });
                return;
            }
        }
        currentLyrics = null;
        mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.lyrics.LyricsManager.fetchLocalMediaLyrics$lambda$5$lambda$4(onResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLocalMediaLyrics$lambda$5$lambda$3(kotlin.jvm.functions.Function1 onResult, com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyrics) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        onResult.invoke(songLyrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLocalMediaLyrics$lambda$5$lambda$4(kotlin.jvm.functions.Function1 onResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        onResult.invoke(null);
    }

    public final void fetchLyrics(java.lang.String rawTitle, final kotlin.jvm.functions.Function1<? super com.j5evo.carlink.lyrics.LyricsManager.SongLyrics, kotlin.Unit> onResult) {
        final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyrics;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawTitle, "rawTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "onResult");
        final java.lang.String strCleanTitleForSearch = cleanTitleForSearch(rawTitle);
        if (strCleanTitleForSearch.length() < 2 || kotlin.text.StringsKt.equals(strCleanTitleForSearch, "YouTube", true)) {
            currentLyrics = null;
            mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.lyrics.LyricsManager.fetchLyrics$lambda$6(onResult);
                }
            });
        } else if (kotlin.text.StringsKt.equals(strCleanTitleForSearch, currentSongQuery, true) && (songLyrics = currentLyrics) != null) {
            mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.lyrics.LyricsManager.fetchLyrics$lambda$7(onResult, songLyrics);
                }
            });
        } else {
            currentSongQuery = strCleanTitleForSearch;
            executor.execute(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.lyrics.LyricsManager.fetchLyrics$lambda$10(strCleanTitleForSearch, onResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLyrics$lambda$6(kotlin.jvm.functions.Function1 onResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        onResult.invoke(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLyrics$lambda$7(kotlin.jvm.functions.Function1 onResult, com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyrics) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        onResult.invoke(songLyrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLyrics$lambda$10(java.lang.String query, final kotlin.jvm.functions.Function1 onResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "$query");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyricsExecuteLrclibSearch = INSTANCE.executeLrclibSearch(query);
        if (songLyricsExecuteLrclibSearch != null && (!songLyricsExecuteLrclibSearch.getLines().isEmpty())) {
            currentLyrics = songLyricsExecuteLrclibSearch;
            mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.lyrics.LyricsManager.fetchLyrics$lambda$10$lambda$8(onResult, songLyricsExecuteLrclibSearch);
                }
            });
        } else {
            currentLyrics = null;
            mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.lyrics.LyricsManager$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.lyrics.LyricsManager.fetchLyrics$lambda$10$lambda$9(onResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLyrics$lambda$10$lambda$8(kotlin.jvm.functions.Function1 onResult, com.j5evo.carlink.lyrics.LyricsManager.SongLyrics songLyrics) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        onResult.invoke(songLyrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLyrics$lambda$10$lambda$9(kotlin.jvm.functions.Function1 onResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onResult, "$onResult");
        onResult.invoke(null);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0162 A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #2 {Exception -> 0x017a, blocks: (B:36:0x00ee, B:46:0x0158, B:48:0x0162, B:38:0x00f4, B:40:0x0103, B:41:0x012e, B:43:0x0134, B:44:0x014f, B:45:0x0153, B:55:0x0176, B:56:0x0179, B:52:0x0173, B:10:0x0067), top: B:68:0x0067, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x017c  */
    private final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics executeLrclibSearch(java.lang.String query) {
        org.json.JSONObject jSONObject;
        java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> listEmptyList;
        java.util.List<com.j5evo.carlink.lyrics.LyricsManager.LyricLine> list;
        try {
            java.net.URLConnection uRLConnectionOpenConnection = new java.net.URL("https://lrclib.net/api/search?q=" + java.net.URLEncoder.encode(query, "UTF-8")).openConnection();
            kotlin.jvm.internal.Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(4000);
            httpURLConnection.setReadTimeout(4000);
            httpURLConnection.setRequestProperty(com.google.common.net.HttpHeaders.USER_AGENT, "J5Evo-Carlink-Infotainment/2.0");
            if (httpURLConnection.getResponseCode() == 200) {
                java.io.InputStream inputStream = httpURLConnection.getInputStream();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                java.io.Reader inputStreamReader = new java.io.InputStreamReader(inputStream, kotlin.text.Charsets.UTF_8);
                java.io.BufferedReader bufferedReader = inputStreamReader instanceof java.io.BufferedReader ? (java.io.BufferedReader) inputStreamReader : new java.io.BufferedReader(inputStreamReader, 8192);
                try {
                    try {
                        java.lang.String text = kotlin.io.TextStreamsKt.readText(bufferedReader);
                        kotlin.io.CloseableKt.closeFinally(bufferedReader, null);
                        org.json.JSONArray jSONArray = new org.json.JSONArray(text);
                        if (jSONArray.length() > 0) {
                            int length = jSONArray.length();
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    jSONObject = null;
                                    break;
                                }
                                jSONObject = jSONArray.getJSONObject(i);
                                java.lang.String strOptString = jSONObject.optString("syncedLyrics", "");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
                                if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                                    break;
                                }
                                i++;
                            }
                            if (jSONObject == null) {
                                int length2 = jSONArray.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    org.json.JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                                    java.lang.String strOptString2 = jSONObject2.optString("plainLyrics", "");
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
                                    if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                                        jSONObject = jSONObject2;
                                        break;
                                    }
                                }
                            }
                            if (jSONObject != null) {
                                java.lang.String strOptString3 = jSONObject.optString("trackName", query);
                                java.lang.String strOptString4 = jSONObject.optString("artistName", "");
                                java.lang.String strOptString5 = jSONObject.optString("syncedLyrics", "");
                                java.lang.String strOptString6 = jSONObject.optString("plainLyrics", "");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString5);
                                boolean z = !kotlin.text.StringsKt.isBlank(strOptString5);
                                if (z) {
                                    listEmptyList = parseSyncedLyrics(strOptString5);
                                } else {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString6);
                                    if (!kotlin.text.StringsKt.isBlank(strOptString6)) {
                                        java.util.List listSplit$default = kotlin.text.StringsKt.split$default((java.lang.CharSequence) strOptString6, new java.lang.String[]{"\n"}, false, 0, 6, (java.lang.Object) null);
                                        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                                        java.util.Iterator it = listSplit$default.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(new com.j5evo.carlink.lyrics.LyricsManager.LyricLine(-1L, kotlin.text.StringsKt.trim((java.lang.CharSequence) it.next()).toString()));
                                        }
                                        list = arrayList;
                                    } else {
                                        listEmptyList = kotlin.collections.CollectionsKt.emptyList();
                                    }
                                    if (!list.isEmpty()) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString3);
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString4);
                                        return new com.j5evo.carlink.lyrics.LyricsManager.SongLyrics(strOptString3, strOptString4, list, z, strOptString6);
                                    }
                                }
                                list = listEmptyList;
                                if (!list.isEmpty()) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString3);
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString4);
                                    return new com.j5evo.carlink.lyrics.LyricsManager.SongLyrics(strOptString3, strOptString4, list, z, strOptString6);
                                }
                            }
                        }
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            kotlin.io.CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (java.lang.Exception e) {
                    e = e;
                    android.util.Log.w(TAG, "executeLrclibSearch error for query '" + query + "': " + e.getMessage());
                    return null;
                }
            }
        } catch (java.lang.Exception e2) {
            e = e2;
        }
        return null;
    }
}
