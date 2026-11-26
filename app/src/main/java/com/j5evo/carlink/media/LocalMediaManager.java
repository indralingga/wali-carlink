package com.j5evo.carlink.media;

/* JADX INFO: compiled from: LocalMediaManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/j5evo/carlink/media/LocalMediaManager;", "", "()V", "TAG", "", "extractFolderName", "path", "extractFolders", "", "Lcom/j5evo/carlink/media/LocalMediaManager$MediaFolder;", "items", "Lcom/j5evo/carlink/media/LocalMediaManager$LocalMediaItem;", "getLocalLrcLyrics", "Lcom/j5evo/carlink/lyrics/LyricsManager$SongLyrics;", "item", "scanAllMedia", "context", "Landroid/content/Context;", "scanAudio", "scanVideo", "scanVideoViaMediaStore", "targetFolderName", "LocalMediaItem", "MediaFolder", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LocalMediaManager {
    public static final int $stable = 0;
    public static final com.j5evo.carlink.media.LocalMediaManager INSTANCE = new com.j5evo.carlink.media.LocalMediaManager();
    private static final java.lang.String TAG = "LocalMediaManager";

    private LocalMediaManager() {
    }

    /* JADX INFO: compiled from: LocalMediaManager.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012¨\u00060"}, d2 = {"Lcom/j5evo/carlink/media/LocalMediaManager$LocalMediaItem;", "", "id", "", "title", "", "artist", "album", "durationMs", "dataPath", "contentUri", "Landroid/net/Uri;", "isVideo", "", "folderName", "sizeBytes", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Landroid/net/Uri;ZLjava/lang/String;J)V", "getAlbum", "()Ljava/lang/String;", "getArtist", "getContentUri", "()Landroid/net/Uri;", "getDataPath", "durationFormatted", "getDurationFormatted", "getDurationMs", "()J", "getFolderName", "getId", "()Z", "getSizeBytes", "getTitle", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class LocalMediaItem {
        public static final int $stable = 8;
        private final java.lang.String album;
        private final java.lang.String artist;
        private final android.net.Uri contentUri;
        private final java.lang.String dataPath;
        private final long durationMs;
        private final java.lang.String folderName;
        private final long id;
        private final boolean isVideo;
        private final long sizeBytes;
        private final java.lang.String title;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getArtist() {
            return this.artist;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getAlbum() {
            return this.album;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getDataPath() {
            return this.dataPath;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final android.net.Uri getContentUri() {
            return this.contentUri;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIsVideo() {
            return this.isVideo;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final java.lang.String getFolderName() {
            return this.folderName;
        }

        public final com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem copy(long id, java.lang.String title, java.lang.String artist, java.lang.String album, long durationMs, java.lang.String dataPath, android.net.Uri contentUri, boolean isVideo, java.lang.String folderName, long sizeBytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(title, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artist, "artist");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(album, "album");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataPath, "dataPath");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(folderName, "folderName");
            return new com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem(id, title, artist, album, durationMs, dataPath, contentUri, isVideo, folderName, sizeBytes);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem)) {
                return false;
            }
            com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem localMediaItem = (com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) other;
            return this.id == localMediaItem.id && kotlin.jvm.internal.Intrinsics.areEqual(this.title, localMediaItem.title) && kotlin.jvm.internal.Intrinsics.areEqual(this.artist, localMediaItem.artist) && kotlin.jvm.internal.Intrinsics.areEqual(this.album, localMediaItem.album) && this.durationMs == localMediaItem.durationMs && kotlin.jvm.internal.Intrinsics.areEqual(this.dataPath, localMediaItem.dataPath) && kotlin.jvm.internal.Intrinsics.areEqual(this.contentUri, localMediaItem.contentUri) && this.isVideo == localMediaItem.isVideo && kotlin.jvm.internal.Intrinsics.areEqual(this.folderName, localMediaItem.folderName) && this.sizeBytes == localMediaItem.sizeBytes;
        }

        public final java.lang.String getAlbum() {
            return this.album;
        }

        public final java.lang.String getArtist() {
            return this.artist;
        }

        public final android.net.Uri getContentUri() {
            return this.contentUri;
        }

        public final java.lang.String getDataPath() {
            return this.dataPath;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final java.lang.String getFolderName() {
            return this.folderName;
        }

        public final long getId() {
            return this.id;
        }

        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        public final java.lang.String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((((((((((java.lang.Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.artist.hashCode()) * 31) + this.album.hashCode()) * 31) + java.lang.Long.hashCode(this.durationMs)) * 31) + this.dataPath.hashCode()) * 31) + this.contentUri.hashCode()) * 31) + java.lang.Boolean.hashCode(this.isVideo)) * 31) + this.folderName.hashCode()) * 31) + java.lang.Long.hashCode(this.sizeBytes);
        }

        public final boolean isVideo() {
            return this.isVideo;
        }

        public java.lang.String toString() {
            return "LocalMediaItem(id=" + this.id + ", title=" + this.title + ", artist=" + this.artist + ", album=" + this.album + ", durationMs=" + this.durationMs + ", dataPath=" + this.dataPath + ", contentUri=" + this.contentUri + ", isVideo=" + this.isVideo + ", folderName=" + this.folderName + ", sizeBytes=" + this.sizeBytes + ")";
        }

        public LocalMediaItem(long j, java.lang.String title, java.lang.String artist, java.lang.String album, long j2, java.lang.String dataPath, android.net.Uri contentUri, boolean z, java.lang.String folderName, long j3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(title, "title");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artist, "artist");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(album, "album");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataPath, "dataPath");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(folderName, "folderName");
            this.id = j;
            this.title = title;
            this.artist = artist;
            this.album = album;
            this.durationMs = j2;
            this.dataPath = dataPath;
            this.contentUri = contentUri;
            this.isVideo = z;
            this.folderName = folderName;
            this.sizeBytes = j3;
        }

        public final java.lang.String getDurationFormatted() {
            long j = this.durationMs;
            if (j <= 0) {
                return this.isVideo ? "Video" : "--:--";
            }
            long j2 = j / ((long) 1000);
            long j3 = 60;
            long j4 = j2 / j3;
            long j5 = j2 % j3;
            kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
            java.lang.String str = java.lang.String.format("%02d:%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Long.valueOf(j4), java.lang.Long.valueOf(j5)}, 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* JADX INFO: compiled from: LocalMediaManager.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/j5evo/carlink/media/LocalMediaManager$MediaFolder;", "", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "", "path", "itemCount", "", "hasAudio", "", "hasVideo", "(Ljava/lang/String;Ljava/lang/String;IZZ)V", "displayName", "getDisplayName", "()Ljava/lang/String;", "getHasAudio", "()Z", "getHasVideo", "getItemCount", "()I", "getName", "getPath", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MediaFolder {
        public static final int $stable = 0;
        private final boolean hasAudio;
        private final boolean hasVideo;
        private final int itemCount;
        private final java.lang.String name;
        private final java.lang.String path;

        public static /* synthetic */ com.j5evo.carlink.media.LocalMediaManager.MediaFolder copy$default(com.j5evo.carlink.media.LocalMediaManager.MediaFolder mediaFolder, java.lang.String str, java.lang.String str2, int i, boolean z, boolean z2, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                str = mediaFolder.name;
            }
            if ((i2 & 2) != 0) {
                str2 = mediaFolder.path;
            }
            java.lang.String str3 = str2;
            if ((i2 & 4) != 0) {
                i = mediaFolder.itemCount;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                z = mediaFolder.hasAudio;
            }
            boolean z3 = z;
            if ((i2 & 16) != 0) {
                z2 = mediaFolder.hasVideo;
            }
            return mediaFolder.copy(str, str3, i3, z3, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getItemCount() {
            return this.itemCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHasAudio() {
            return this.hasAudio;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getHasVideo() {
            return this.hasVideo;
        }

        public final com.j5evo.carlink.media.LocalMediaManager.MediaFolder copy(java.lang.String name, java.lang.String path, int itemCount, boolean hasAudio, boolean hasVideo) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
            return new com.j5evo.carlink.media.LocalMediaManager.MediaFolder(name, path, itemCount, hasAudio, hasVideo);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.media.LocalMediaManager.MediaFolder)) {
                return false;
            }
            com.j5evo.carlink.media.LocalMediaManager.MediaFolder mediaFolder = (com.j5evo.carlink.media.LocalMediaManager.MediaFolder) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.name, mediaFolder.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.path, mediaFolder.path) && this.itemCount == mediaFolder.itemCount && this.hasAudio == mediaFolder.hasAudio && this.hasVideo == mediaFolder.hasVideo;
        }

        public final boolean getHasAudio() {
            return this.hasAudio;
        }

        public final boolean getHasVideo() {
            return this.hasVideo;
        }

        public final int getItemCount() {
            return this.itemCount;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getPath() {
            return this.path;
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + this.path.hashCode()) * 31) + java.lang.Integer.hashCode(this.itemCount)) * 31) + java.lang.Boolean.hashCode(this.hasAudio)) * 31) + java.lang.Boolean.hashCode(this.hasVideo);
        }

        public java.lang.String toString() {
            return "MediaFolder(name=" + this.name + ", path=" + this.path + ", itemCount=" + this.itemCount + ", hasAudio=" + this.hasAudio + ", hasVideo=" + this.hasVideo + ")";
        }

        public MediaFolder(java.lang.String name, java.lang.String path, int i, boolean z, boolean z2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
            this.name = name;
            this.path = path;
            this.itemCount = i;
            this.hasAudio = z;
            this.hasVideo = z2;
        }

        public /* synthetic */ MediaFolder(java.lang.String str, java.lang.String str2, int i, boolean z, boolean z2, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2);
        }

        public final java.lang.String getDisplayName() {
            java.lang.String str = this.name;
            int iHashCode = str.hashCode();
            if (iHashCode != -1997469950) {
                if (iHashCode != -1034571332) {
                    if (iHashCode == -500116099 && str.equals("Semua Lagu & Video")) {
                        return "Semua File (" + this.itemCount + ")";
                    }
                } else if (str.equals("Semua Lagu")) {
                    return "🎵 Semua Lagu (" + this.itemCount + ")";
                }
            } else if (str.equals("Semua Video")) {
                return "🎬 Semua Video (" + this.itemCount + ")";
            }
            boolean z = this.hasAudio;
            if (z && !this.hasVideo) {
                return "🎵 " + this.name + " (" + this.itemCount + ")";
            }
            if (this.hasVideo && !z) {
                return "🎬 " + this.name + " (" + this.itemCount + ")";
            }
            return "📁 " + this.name + " (" + this.itemCount + ")";
        }
    }

    public final java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> scanAllMedia(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(scanAudio(context));
        arrayList.addAll(scanVideo(context));
        return kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.j5evo.carlink.media.LocalMediaManager$scanAllMedia$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                java.lang.String lowerCase = ((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) t).getTitle().toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                java.lang.String lowerCase2 = ((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) t2).getTitle().toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return kotlin.comparisons.ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    public final java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> scanAudio(android.content.Context context) {
        java.lang.Throwable th;
        java.lang.String strExtractFolderName;
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            android.database.Cursor cursorQuery = context.getContentResolver().query(android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new java.lang.String[]{"_id", "title", "artist", "album", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_DURATION, "_data", "_size", "bucket_display_name"}, "duration >= 15000", null, "title ASC");
            if (cursorQuery != null) {
                android.database.Cursor cursor = cursorQuery;
                try {
                    android.database.Cursor cursor2 = cursor;
                    int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("title");
                    int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("artist");
                    int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("album");
                    int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow(androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_DURATION);
                    int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("_size");
                    int columnIndex = cursor2.getColumnIndex("bucket_display_name");
                    while (cursor2.moveToNext()) {
                        try {
                            java.lang.String string2 = cursor2.getString(columnIndexOrThrow6);
                            if (string2 == null) {
                                string2 = "";
                            } else {
                                kotlin.jvm.internal.Intrinsics.checkNotNull(string2);
                            }
                            java.lang.String lowerCase = string2.toLowerCase(java.util.Locale.ROOT);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            int i = columnIndexOrThrow6;
                            android.database.Cursor cursor3 = cursor;
                            try {
                                if (!kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/whatsapp/", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/telegram/", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/android/data/", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/callrecordings/", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/recordings/", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/.trashed", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "/voice/", false, 2, (java.lang.Object) null)) {
                                    long j = cursor2.getLong(columnIndexOrThrow);
                                    java.lang.String string3 = cursor2.getString(columnIndexOrThrow2);
                                    if (string3 == null) {
                                        string3 = "Unknown Title";
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(string3);
                                    }
                                    java.lang.String str = string3;
                                    java.lang.String string4 = cursor2.getString(columnIndexOrThrow3);
                                    if (string4 == null) {
                                        string4 = "Unknown Artist";
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(string4);
                                    }
                                    java.lang.String string5 = cursor2.getString(columnIndexOrThrow4);
                                    if (string5 == null) {
                                        string5 = "Unknown Album";
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(string5);
                                    }
                                    java.lang.String str2 = string5;
                                    long j2 = cursor2.getLong(columnIndexOrThrow5);
                                    long j3 = cursor2.getLong(columnIndexOrThrow7);
                                    if (columnIndex != -1 && (string = cursor2.getString(columnIndex)) != null && string.length() != 0) {
                                        strExtractFolderName = cursor2.getString(columnIndex);
                                    } else {
                                        strExtractFolderName = INSTANCE.extractFolderName(string2);
                                    }
                                    java.lang.String str3 = strExtractFolderName;
                                    android.net.Uri uriWithAppendedId = android.content.ContentUris.withAppendedId(android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, j);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                                    java.lang.String str4 = kotlin.text.StringsKt.equals(string4, "<unknown>", true) ? "Artis Lokal" : string4;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(str3);
                                    arrayList.add(new com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem(j, str, str4, str2, j2, string2, uriWithAppendedId, false, str3, j3));
                                }
                                columnIndexOrThrow6 = i;
                                cursor = cursor3;
                                cursor2 = cursor2;
                            } catch (java.lang.Throwable th2) {
                                th = th2;
                                cursor = cursor3;
                                try {
                                    throw th;
                                } catch (java.lang.Throwable th3) {
                                    kotlin.io.CloseableKt.closeFinally(cursor, th);
                                    throw th3;
                                }
                            }
                        } catch (java.lang.Throwable th4) {
                            th = th4;
                            th = th;
                            throw th;
                        }
                    }
                    android.database.Cursor cursor4 = cursor;
                    try {
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(cursor, null);
                    } catch (java.lang.Throwable th5) {
                        th = th5;
                        cursor = cursor4;
                        th = th;
                        throw th;
                    }
                } catch (java.lang.Throwable th6) {
                    th = th6;
                }
            }
        } catch (java.lang.Exception e) {
            android.util.Log.e(TAG, "Error scan audio: " + e.getMessage());
        }
        return arrayList;
    }

    public final java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> scanVideo(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String videoFolderUri = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getVideoFolderUri(context);
        java.lang.String str = videoFolderUri;
        if (str == null || str.length() == 0) {
            android.util.Log.d(TAG, "Tidak ada folder video yang dipilih di Pengaturan. Auto-scan dilewati demi privasi.");
            return kotlin.collections.CollectionsKt.emptyList();
        }
        java.lang.String videoFolderName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getVideoFolderName(context);
        if (videoFolderName == null) {
            videoFolderName = "Folder Video";
        }
        java.lang.String str2 = videoFolderName;
        java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> listScanVideoViaMediaStore = scanVideoViaMediaStore(context, str2);
        if (!listScanVideoViaMediaStore.isEmpty()) {
            return listScanVideoViaMediaStore;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            androidx.documentfile.provider.DocumentFile documentFileFromTreeUri = androidx.documentfile.provider.DocumentFile.fromTreeUri(context, android.net.Uri.parse(videoFolderUri));
            if (documentFileFromTreeUri != null && documentFileFromTreeUri.exists() && documentFileFromTreeUri.isDirectory()) {
                scanVideo$scanDir$default(arrayList, str2, documentFileFromTreeUri, 0, 8, null);
                return arrayList;
            }
            android.util.Log.w(TAG, "Root document tree tidak valid atau tidak ditemukan");
            return kotlin.collections.CollectionsKt.emptyList();
        } catch (java.lang.Exception e) {
            android.util.Log.e(TAG, "Error scan video from folder: " + e.getMessage());
        }
    }

    static /* synthetic */ void scanVideo$scanDir$default(java.util.List list, java.lang.String str, androidx.documentfile.provider.DocumentFile documentFile, int i, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        scanVideo$scanDir(list, str, documentFile, i);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    private static final void scanVideo$scanDir(java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> list, java.lang.String str, androidx.documentfile.provider.DocumentFile documentFile, int i) {
        long length;
        boolean z = true;
        if (i > 1) {
            return;
        }
        androidx.documentfile.provider.DocumentFile[] documentFileArrListFiles = documentFile.listFiles();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(documentFileArrListFiles, "listFiles(...)");
        int length2 = documentFileArrListFiles.length;
        int i2 = 0;
        while (i2 < length2) {
            androidx.documentfile.provider.DocumentFile documentFile2 = documentFileArrListFiles[i2];
            java.lang.String name = documentFile2.getName();
            if (name == null) {
                name = "";
            }
            if (!kotlin.text.StringsKt.startsWith$default(name, ".", false, 2, (java.lang.Object) null)) {
                java.lang.String str2 = name;
                if (!kotlin.text.StringsKt.contains(str2, "trashed", z) && !kotlin.text.StringsKt.startsWith$default(name, "tmp_", false, 2, (java.lang.Object) null)) {
                    if (documentFile2.isDirectory()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(documentFile2);
                        scanVideo$scanDir(list, str, documentFile2, i + 1);
                    } else if (documentFile2.isFile()) {
                        java.lang.String type = documentFile2.getType();
                        if (kotlin.text.StringsKt.startsWith$default(type != null ? type : "", "video/", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.endsWith(name, ".mp4", z) || kotlin.text.StringsKt.endsWith(name, ".mkv", z) || kotlin.text.StringsKt.endsWith(name, ".avi", z) || kotlin.text.StringsKt.endsWith(name, ".webm", z) || kotlin.text.StringsKt.endsWith(name, ".mov", z) || kotlin.text.StringsKt.endsWith(name, ".3gp", z)) {
                            long jAbs = java.lang.Math.abs(documentFile2.getUri().toString().hashCode());
                            if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str2, (java.lang.CharSequence) ".", false, 2, (java.lang.Object) null)) {
                                name = kotlin.text.StringsKt.substringBeforeLast$default(name, ".", (java.lang.String) null, 2, (java.lang.Object) null);
                            }
                            java.lang.String str3 = name;
                            try {
                                length = documentFile2.length();
                            } catch (java.lang.Exception unused) {
                                length = 0;
                            }
                            long j = length;
                            java.lang.String string = documentFile2.getUri().toString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            android.net.Uri uri = documentFile2.getUri();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
                            list.add(new com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem(jAbs, str3, "Video Offline", str, 0L, string, uri, true, str, j));
                        }
                    }
                }
            }
            i2++;
            documentFileArrListFiles = documentFileArrListFiles;
            z = true;
        }
    }

    private final java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> scanVideoViaMediaStore(android.content.Context context, java.lang.String targetFolderName) {
        java.lang.String string;
        java.lang.String str = targetFolderName;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            android.database.Cursor cursorQuery = context.getContentResolver().query(android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new java.lang.String[]{"_id", "title", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_DURATION, "_data", "_size", "bucket_display_name"}, "bucket_display_name = ? OR _data LIKE ?", new java.lang.String[]{str, "%/" + str + "/%"}, "title ASC");
            if (cursorQuery != null) {
                android.database.Cursor cursor = cursorQuery;
                try {
                    android.database.Cursor cursor2 = cursor;
                    int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("title");
                    int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow(androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_DURATION);
                    int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("_size");
                    int columnIndex = cursor2.getColumnIndex("bucket_display_name");
                    while (cursor2.moveToNext()) {
                        long j = cursor2.getLong(columnIndexOrThrow);
                        java.lang.String string2 = cursor2.getString(columnIndexOrThrow2);
                        if (string2 == null) {
                            string2 = "Video";
                        } else {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(string2);
                        }
                        java.lang.String str2 = string2;
                        long j2 = cursor2.getLong(columnIndexOrThrow3);
                        java.lang.String string3 = cursor2.getString(columnIndexOrThrow4);
                        if (string3 == null) {
                            string3 = "";
                        } else {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(string3);
                        }
                        java.lang.String str3 = string3;
                        long j3 = cursor2.getLong(columnIndexOrThrow5);
                        java.lang.String string4 = (columnIndex == -1 || (string = cursor2.getString(columnIndex)) == null || string.length() == 0) ? str : cursor2.getString(columnIndex);
                        android.net.Uri uriWithAppendedId = android.content.ContentUris.withAppendedId(android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(string4);
                        arrayList.add(new com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem(j, str2, "Video Offline", string4, j2, str3, uriWithAppendedId, true, string4, j3));
                        str = targetFolderName;
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(cursor, null);
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(TAG, "scanVideoViaMediaStore error: " + e.getMessage());
        }
        return arrayList;
    }

    private final java.lang.String extractFolderName(java.lang.String path) {
        try {
            java.io.File parentFile = new java.io.File(path).getParentFile();
            java.lang.String name = parentFile != null ? parentFile.getName() : null;
            return name == null ? "Penyimpanan HP" : name;
        } catch (java.lang.Exception unused) {
            return "Penyimpanan HP";
        }
    }

    public final java.util.List<com.j5evo.carlink.media.LocalMediaManager.MediaFolder> extractFolders(java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> items) {
        java.lang.String dataPath;
        boolean z;
        boolean z2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(items, "items");
        java.util.List<com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem> list = items;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (true ^ ((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) obj).isVideo()) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (java.lang.Object obj2 : list) {
            if (((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) obj2).isVideo()) {
                arrayList3.add(obj2);
            }
        }
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        arrayList4.add(new com.j5evo.carlink.media.LocalMediaManager.MediaFolder("Semua Lagu", "", arrayList2.size(), true, false));
        arrayList4.add(new com.j5evo.carlink.media.LocalMediaManager.MediaFolder("Semua Video", "", arrayList3.size(), false, true));
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.Object obj3 : list) {
            java.lang.String folderName = ((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) obj3).getFolderName();
            java.lang.Object obj4 = linkedHashMap.get(folderName);
            if (obj4 == null) {
                obj4 = (java.util.List) new java.util.ArrayList();
                linkedHashMap.put(folderName, obj4);
            }
            ((java.util.List) obj4).add(obj3);
        }
        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            java.util.List list2 = (java.util.List) entry.getValue();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(str, "Semua Lagu") && !kotlin.jvm.internal.Intrinsics.areEqual(str, "Semua Video")) {
                com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem localMediaItem = (com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) kotlin.collections.CollectionsKt.firstOrNull(list2);
                java.lang.String str2 = "";
                if (localMediaItem == null || (dataPath = localMediaItem.getDataPath()) == null) {
                    dataPath = "";
                }
                try {
                    java.lang.String parent = new java.io.File(dataPath).getParent();
                    if (parent != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(parent);
                        str2 = parent;
                    }
                } catch (java.lang.Exception unused) {
                }
                java.lang.String str3 = str2;
                java.util.List list3 = list2;
                boolean z3 = list3 instanceof java.util.Collection;
                if (!z3 || !list3.isEmpty()) {
                    java.util.Iterator it = list3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (!((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) it.next()).isVideo()) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                if (!z3 || !list3.isEmpty()) {
                    java.util.Iterator it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (((com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem) it2.next()).isVideo()) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                arrayList4.add(new com.j5evo.carlink.media.LocalMediaManager.MediaFolder(str, str3, list2.size(), z, z2));
            }
        }
        return kotlin.collections.CollectionsKt.sortedWith(arrayList4, new java.util.Comparator() { // from class: com.j5evo.carlink.media.LocalMediaManager$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj5, java.lang.Object obj6) {
                return com.j5evo.carlink.media.LocalMediaManager.extractFolders$lambda$9((com.j5evo.carlink.media.LocalMediaManager.MediaFolder) obj5, (com.j5evo.carlink.media.LocalMediaManager.MediaFolder) obj6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int extractFolders$lambda$9(com.j5evo.carlink.media.LocalMediaManager.MediaFolder mediaFolder, com.j5evo.carlink.media.LocalMediaManager.MediaFolder mediaFolder2) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(mediaFolder.getName(), "Semua Lagu")) {
            return -1;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(mediaFolder2.getName(), "Semua Lagu")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(mediaFolder.getName(), "Semua Video")) {
                return -1;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(mediaFolder2.getName(), "Semua Video")) {
                if (kotlin.text.StringsKt.equals(mediaFolder.getName(), "Camera", true)) {
                    return -1;
                }
                if (!kotlin.text.StringsKt.equals(mediaFolder2.getName(), "Camera", true)) {
                    if (kotlin.text.StringsKt.equals(mediaFolder.getName(), "Download", true)) {
                        return -1;
                    }
                    if (!kotlin.text.StringsKt.equals(mediaFolder2.getName(), "Download", true)) {
                        return kotlin.text.StringsKt.compareTo(mediaFolder.getName(), mediaFolder2.getName(), true);
                    }
                }
            }
        }
        return 1;
    }

    public final com.j5evo.carlink.lyrics.LyricsManager.SongLyrics getLocalLrcLyrics(final com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "item");
        if (kotlin.text.StringsKt.isBlank(item.getDataPath())) {
            return null;
        }
        try {
            java.io.File file = new java.io.File(item.getDataPath());
            java.io.File parentFile = file.getParentFile();
            if (parentFile == null) {
                return null;
            }
            java.io.File file2 = new java.io.File(parentFile, kotlin.io.FilesKt.getNameWithoutExtension(file) + ".lrc");
            if (file2.exists() && file2.canRead()) {
                java.lang.String text$default = kotlin.io.FilesKt.readText$default(file2, null, 1, null);
                if (!kotlin.text.StringsKt.isBlank(text$default)) {
                    android.util.Log.d(TAG, "Found local .lrc file: " + file2.getAbsolutePath());
                    return com.j5evo.carlink.lyrics.LyricsManager.INSTANCE.parseLrcContent(text$default, item.getTitle(), item.getArtist());
                }
            }
            java.io.File[] fileArrListFiles = parentFile.listFiles(new java.io.FileFilter() { // from class: com.j5evo.carlink.media.LocalMediaManager$$ExternalSyntheticLambda1
                @Override // java.io.FileFilter
                public final boolean accept(java.io.File file3) {
                    return com.j5evo.carlink.media.LocalMediaManager.getLocalLrcLyrics$lambda$10(item, file3);
                }
            });
            java.io.File file3 = fileArrListFiles != null ? (java.io.File) kotlin.collections.ArraysKt.firstOrNull(fileArrListFiles) : null;
            if (file3 != null && file3.canRead()) {
                java.lang.String text$default2 = kotlin.io.FilesKt.readText$default(file3, null, 1, null);
                if (!kotlin.text.StringsKt.isBlank(text$default2)) {
                    android.util.Log.d(TAG, "Found candidate local .lrc file: " + file3.getAbsolutePath());
                    return com.j5evo.carlink.lyrics.LyricsManager.INSTANCE.parseLrcContent(text$default2, item.getTitle(), item.getArtist());
                }
            }
            return null;
        } catch (java.lang.Exception e) {
            android.util.Log.w(TAG, "Failed reading local .lrc: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getLocalLrcLyrics$lambda$10(com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item, java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        if (file.isFile()) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(file);
            if (kotlin.text.StringsKt.equals(kotlin.io.FilesKt.getExtension(file), "lrc", true) && (kotlin.text.StringsKt.contains((java.lang.CharSequence) kotlin.io.FilesKt.getNameWithoutExtension(file), (java.lang.CharSequence) item.getTitle(), true) || kotlin.text.StringsKt.contains((java.lang.CharSequence) item.getTitle(), (java.lang.CharSequence) kotlin.io.FilesKt.getNameWithoutExtension(file), true))) {
                return true;
            }
        }
        return false;
    }
}
