package com.j5evo.carlink.media;

/* JADX INFO: compiled from: LocalPlayerController.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010?\u001a\u00020\u0019H\u0002J\u0010\u0010@\u001a\u00020\u00192\b\u0010A\u001a\u0004\u0018\u00010BJ\u0006\u0010C\u001a\u00020)J\u0006\u0010D\u001a\u00020)J\u0006\u0010E\u001a\u00020\u0019J\u001a\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\f2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010IJ\u0006\u0010J\u001a\u00020\u0019J\b\u0010K\u001a\u00020\u0019H\u0002J\u0006\u0010L\u001a\u00020\u0019J\u000e\u0010M\u001a\u00020\u00192\u0006\u0010N\u001a\u00020)J\u0010\u0010O\u001a\u00020\u00192\b\u0010H\u001a\u0004\u0018\u00010IJ\b\u0010P\u001a\u00020\u0019H\u0002J\u0006\u0010Q\u001a\u00020\u0019J\b\u0010R\u001a\u00020\u0019H\u0002J\u0006\u0010S\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#RL\u0010'\u001a4\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u0019\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101RL\u00102\u001a4\u0012\u0013\u0012\u001103¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(4\u0012\u0013\u0012\u001103¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u0019\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u0002032\u0006\u0010\u000b\u001a\u000203@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001e\u0010=\u001a\u0002032\u0006\u0010\u000b\u001a\u000203@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<¨\u0006T"}, d2 = {"Lcom/j5evo/carlink/media/LocalPlayerController;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "TAG", "", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "audioManager", "Landroid/media/AudioManager;", "<set-?>", "Lcom/j5evo/carlink/media/LocalMediaManager$LocalMediaItem;", "currentItem", "getCurrentItem", "()Lcom/j5evo/carlink/media/LocalMediaManager$LocalMediaItem;", "handler", "Landroid/os/Handler;", "", "isPlaying", "()Z", "mediaPlayer", "Landroid/media/MediaPlayer;", "onCompletion", "Lkotlin/Function0;", "", "getOnCompletion", "()Lkotlin/jvm/functions/Function0;", "setOnCompletion", "(Lkotlin/jvm/functions/Function0;)V", "onError", "Lkotlin/Function1;", "getOnError", "()Lkotlin/jvm/functions/Function1;", "setOnError", "(Lkotlin/jvm/functions/Function1;)V", "onPlaybackStateChanged", "getOnPlaybackStateChanged", "setOnPlaybackStateChanged", "onProgressUpdate", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "currentMs", "totalMs", "getOnProgressUpdate", "()Lkotlin/jvm/functions/Function2;", "setOnProgressUpdate", "(Lkotlin/jvm/functions/Function2;)V", "onVideoSizeChanged", "", "width", "height", "getOnVideoSizeChanged", "setOnVideoSizeChanged", "progressRunnable", "Ljava/lang/Runnable;", "videoHeight", "getVideoHeight", "()I", "videoWidth", "getVideoWidth", "abandonAudioFocus", "attachSurface", "surfaceHolder", "Landroid/view/SurfaceHolder;", "getCurrentPosition", "getDuration", "pause", "playMedia", "item", "surface", "Landroid/view/Surface;", "release", "requestAudioFocus", "resume", "seekTo", "positionMs", "setSurface", "startProgressTracker", "stop", "stopProgressTracker", "togglePlayPause", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LocalPlayerController {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private android.media.AudioFocusRequest audioFocusRequest;
    private final android.media.AudioManager audioManager;
    private final android.content.Context context;
    private com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem currentItem;
    private final android.os.Handler handler;
    private boolean isPlaying;
    private android.media.MediaPlayer mediaPlayer;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onCompletion;
    private kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onError;
    private kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onPlaybackStateChanged;
    private kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> onProgressUpdate;
    private kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> onVideoSizeChanged;
    private java.lang.Runnable progressRunnable;
    private int videoHeight;
    private int videoWidth;

    public final com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem getCurrentItem() {
        return this.currentItem;
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnCompletion() {
        return this.onCompletion;
    }

    public final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> getOnError() {
        return this.onError;
    }

    public final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> getOnPlaybackStateChanged() {
        return this.onPlaybackStateChanged;
    }

    public final kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Long, kotlin.Unit> getOnProgressUpdate() {
        return this.onProgressUpdate;
    }

    public final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, kotlin.Unit> getOnVideoSizeChanged() {
        return this.onVideoSizeChanged;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    /* JADX INFO: renamed from: isPlaying, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    public final void setOnCompletion(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        this.onCompletion = function0;
    }

    public final void setOnError(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        this.onError = function1;
    }

    public final void setOnPlaybackStateChanged(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        this.onPlaybackStateChanged = function1;
    }

    public final void setOnProgressUpdate(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> function2) {
        this.onProgressUpdate = function2;
    }

    public final void setOnVideoSizeChanged(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function2) {
        this.onVideoSizeChanged = function2;
    }

    public LocalPlayerController(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "LocalPlayerController";
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        java.lang.Object systemService = context.getSystemService(android.support.car.Car.AUDIO_SERVICE);
        this.audioManager = systemService instanceof android.media.AudioManager ? (android.media.AudioManager) systemService : null;
    }

    public static /* synthetic */ void playMedia$default(com.j5evo.carlink.media.LocalPlayerController localPlayerController, com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem localMediaItem, android.view.Surface surface, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            surface = null;
        }
        localPlayerController.playMedia(localMediaItem, surface);
    }

    public final void playMedia(final com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item, android.view.Surface surface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "item");
        stop();
        this.currentItem = item;
        this.videoWidth = 0;
        this.videoHeight = 0;
        requestAudioFocus();
        try {
            android.media.MediaPlayer mediaPlayer = new android.media.MediaPlayer();
            mediaPlayer.setAudioAttributes(new android.media.AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            mediaPlayer.setVolume(1.0f, 1.0f);
            mediaPlayer.setDataSource(this.context, item.getContentUri());
            if (surface != null && item.isVideo()) {
                mediaPlayer.setSurface(surface);
            }
            mediaPlayer.setOnVideoSizeChangedListener(new android.media.MediaPlayer.OnVideoSizeChangedListener() { // from class: com.j5evo.carlink.media.LocalPlayerController$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(android.media.MediaPlayer mediaPlayer2, int i, int i2) {
                    com.j5evo.carlink.media.LocalPlayerController.playMedia$lambda$4$lambda$0(this.f$0, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.setOnPreparedListener(new android.media.MediaPlayer.OnPreparedListener() { // from class: com.j5evo.carlink.media.LocalPlayerController$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(android.media.MediaPlayer mediaPlayer2) {
                    com.j5evo.carlink.media.LocalPlayerController.playMedia$lambda$4$lambda$1(this.f$0, item, mediaPlayer2);
                }
            });
            mediaPlayer.setOnCompletionListener(new android.media.MediaPlayer.OnCompletionListener() { // from class: com.j5evo.carlink.media.LocalPlayerController$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(android.media.MediaPlayer mediaPlayer2) {
                    com.j5evo.carlink.media.LocalPlayerController.playMedia$lambda$4$lambda$2(this.f$0, mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new android.media.MediaPlayer.OnErrorListener() { // from class: com.j5evo.carlink.media.LocalPlayerController$$ExternalSyntheticLambda3
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(android.media.MediaPlayer mediaPlayer2, int i, int i2) {
                    return com.j5evo.carlink.media.LocalPlayerController.playMedia$lambda$4$lambda$3(this.f$0, item, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.prepareAsync();
            this.mediaPlayer = mediaPlayer;
        } catch (java.lang.Exception e) {
            android.util.Log.e(this.TAG, "Exception playMedia: " + e.getMessage());
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1 = this.onError;
            if (function1 != null) {
                function1.invoke("Gagal membuka file: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playMedia$lambda$4$lambda$0(com.j5evo.carlink.media.LocalPlayerController this$0, android.media.MediaPlayer mediaPlayer, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this$0.videoWidth = i;
        this$0.videoHeight = i2;
        android.util.Log.d(this$0.TAG, "Video size changed: " + i + " x " + i2);
        kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function2 = this$0.onVideoSizeChanged;
        if (function2 != null) {
            function2.invoke(java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playMedia$lambda$4$lambda$1(com.j5evo.carlink.media.LocalPlayerController this$0, com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item, android.media.MediaPlayer mediaPlayer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        if (mediaPlayer.getVideoWidth() > 0 && mediaPlayer.getVideoHeight() > 0) {
            this$0.videoWidth = mediaPlayer.getVideoWidth();
            this$0.videoHeight = mediaPlayer.getVideoHeight();
            kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function2 = this$0.onVideoSizeChanged;
            if (function2 != null) {
                function2.invoke(java.lang.Integer.valueOf(mediaPlayer.getVideoWidth()), java.lang.Integer.valueOf(mediaPlayer.getVideoHeight()));
            }
        }
        mediaPlayer.start();
        this$0.isPlaying = true;
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this$0.onPlaybackStateChanged;
        if (function1 != null) {
            function1.invoke(true);
        }
        this$0.startProgressTracker();
        android.util.Log.d(this$0.TAG, "Playing local media: " + item.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playMedia$lambda$4$lambda$2(com.j5evo.carlink.media.LocalPlayerController this$0, android.media.MediaPlayer mediaPlayer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isPlaying = false;
        this$0.stopProgressTracker();
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this$0.onPlaybackStateChanged;
        if (function1 != null) {
            function1.invoke(false);
        }
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this$0.onCompletion;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playMedia$lambda$4$lambda$3(com.j5evo.carlink.media.LocalPlayerController this$0, com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item, android.media.MediaPlayer mediaPlayer, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        android.util.Log.e(this$0.TAG, "MediaPlayer error: what=" + i + ", extra=" + i2);
        kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1 = this$0.onError;
        if (function1 == null) {
            return false;
        }
        function1.invoke("Gagal memutar " + item.getTitle());
        return false;
    }

    public final void setSurface(android.view.Surface surface) {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(surface);
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Error setting surface: " + e.getMessage());
        }
    }

    public final void attachSurface(android.view.SurfaceHolder surfaceHolder) {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setDisplay(surfaceHolder);
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Error attaching surface: " + e.getMessage());
        }
    }

    public final long getCurrentPosition() {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                return mediaPlayer.getCurrentPosition();
            }
            return 0L;
        } catch (java.lang.Exception unused) {
            return 0L;
        }
    }

    public final long getDuration() {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                return mediaPlayer.getDuration();
            }
            return 0L;
        } catch (java.lang.Exception unused) {
            return 0L;
        }
    }

    public final void resume() {
        requestAudioFocus();
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer == null || mediaPlayer.isPlaying()) {
                return;
            }
            mediaPlayer.start();
            this.isPlaying = true;
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this.onPlaybackStateChanged;
            if (function1 != null) {
                function1.invoke(true);
            }
            startProgressTracker();
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Error resume: " + e.getMessage());
        }
    }

    public final void pause() {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return;
            }
            mediaPlayer.pause();
            this.isPlaying = false;
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this.onPlaybackStateChanged;
            if (function1 != null) {
                function1.invoke(false);
            }
            stopProgressTracker();
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Error pause: " + e.getMessage());
        }
    }

    public final boolean togglePlayPause() {
        if (this.isPlaying) {
            pause();
        } else {
            resume();
        }
        return this.isPlaying;
    }

    public final void seekTo(long positionMs) {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.seekTo((int) positionMs);
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Error seekTo: " + e.getMessage());
        }
    }

    public final void stop() {
        stopProgressTracker();
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.reset();
                mediaPlayer.release();
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Error stop: " + e.getMessage());
        }
        this.mediaPlayer = null;
        this.isPlaying = false;
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this.onPlaybackStateChanged;
        if (function1 != null) {
            function1.invoke(false);
        }
    }

    public final void release() {
        stop();
        abandonAudioFocus();
    }

    private final void startProgressTracker() {
        stopProgressTracker();
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.j5evo.carlink.media.LocalPlayerController.startProgressTracker.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    android.media.MediaPlayer mediaPlayer = com.j5evo.carlink.media.LocalPlayerController.this.mediaPlayer;
                    if (mediaPlayer != null) {
                        com.j5evo.carlink.media.LocalPlayerController localPlayerController = com.j5evo.carlink.media.LocalPlayerController.this;
                        if (mediaPlayer.isPlaying()) {
                            long currentPosition = mediaPlayer.getCurrentPosition();
                            long duration = mediaPlayer.getDuration();
                            kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Long, kotlin.Unit> onProgressUpdate = localPlayerController.getOnProgressUpdate();
                            if (onProgressUpdate != null) {
                                onProgressUpdate.invoke(java.lang.Long.valueOf(currentPosition), java.lang.Long.valueOf(duration));
                            }
                        }
                    }
                } catch (java.lang.Exception unused) {
                }
                com.j5evo.carlink.media.LocalPlayerController.this.handler.postDelayed(this, 300L);
            }
        };
        this.progressRunnable = runnable;
        android.os.Handler handler = this.handler;
        kotlin.jvm.internal.Intrinsics.checkNotNull(runnable);
        handler.post(runnable);
    }

    private final void stopProgressTracker() {
        java.lang.Runnable runnable = this.progressRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.progressRunnable = null;
    }

    private final void requestAudioFocus() {
        android.media.AudioManager audioManager;
        try {
            android.media.AudioManager audioManager2 = this.audioManager;
            if (audioManager2 != null) {
                audioManager2.setStreamVolume(3, audioManager2.getStreamMaxVolume(3), 0);
            }
            if (android.os.Build.VERSION.SDK_INT < 26) {
                android.media.AudioManager audioManager3 = this.audioManager;
                if (audioManager3 != null) {
                    audioManager3.requestAudioFocus(null, 3, 1);
                    return;
                }
                return;
            }
            android.media.AudioFocusRequest audioFocusRequestBuild = new android.media.AudioFocusRequest.Builder(1).setAudioAttributes(new android.media.AudioAttributes.Builder().setContentType(2).setUsage(1).build()).build();
            this.audioFocusRequest = audioFocusRequestBuild;
            if (audioFocusRequestBuild == null || (audioManager = this.audioManager) == null) {
                return;
            }
            audioManager.requestAudioFocus(audioFocusRequestBuild);
        } catch (java.lang.Exception unused) {
        }
    }

    private final void abandonAudioFocus() {
        android.media.AudioManager audioManager;
        try {
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                android.media.AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
                if (audioFocusRequest != null && (audioManager = this.audioManager) != null) {
                    audioManager.abandonAudioFocusRequest(audioFocusRequest);
                }
            } else {
                android.media.AudioManager audioManager2 = this.audioManager;
                if (audioManager2 != null) {
                    audioManager2.abandonAudioFocus(null);
                }
            }
        } catch (java.lang.Exception unused) {
        }
    }
}
