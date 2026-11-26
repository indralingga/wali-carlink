package com.j5evo.carlink.service;

/* JADX INFO: compiled from: CarMediaBrowserService.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J$\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00042\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001fH\u0016J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0004H\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J\b\u0010%\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/j5evo/carlink/service/CarMediaBrowserService;", "Landroidx/media/MediaBrowserServiceCompat;", "()V", "currentMediaId", "", "isPlaying", "", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat;", "silentAudioTrack", "Landroid/media/AudioTrack;", "buildPlaybackState", "Landroid/support/v4/media/session/PlaybackStateCompat;", "state", "", "handlePause", "", "handlePlay", "mediaId", "handleStop", "onCreate", "onDestroy", "onGetRoot", "Landroidx/media/MediaBrowserServiceCompat$BrowserRoot;", "clientPackageName", "clientUid", "rootHints", "Landroid/os/Bundle;", "onLoadChildren", "parentId", "result", "Landroidx/media/MediaBrowserServiceCompat$Result;", "", "Landroid/support/v4/media/MediaBrowserCompat$MediaItem;", "sendMediaCommand", "cmd", "startSilentAudio", "stopSilentAudio", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarMediaBrowserService extends androidx.media.MediaBrowserServiceCompat {
    public static final int $stable = 8;
    private java.lang.String currentMediaId = "action_cockpit";
    private boolean isPlaying;
    private android.support.v4.media.session.MediaSessionCompat mediaSession;
    private android.media.AudioTrack silentAudioTrack;

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onCreate() {
        super.onCreate();
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = new android.support.v4.media.session.MediaSessionCompat(this, "CarMediaBrowserService");
        mediaSessionCompat.setFlags(3);
        mediaSessionCompat.setCallback(new android.support.v4.media.session.MediaSessionCompat.Callback() { // from class: com.j5evo.carlink.service.CarMediaBrowserService$onCreate$1$1
            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onPlay() {
                this.this$0.sendMediaCommand("PLAY");
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onPause() {
                this.this$0.sendMediaCommand("PAUSE");
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onStop() {
                this.this$0.handleStop();
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onPlayFromMediaId(java.lang.String mediaId, android.os.Bundle extras) {
                com.j5evo.carlink.service.CarMediaBrowserService carMediaBrowserService = this.this$0;
                if (mediaId == null) {
                    mediaId = "action_cockpit";
                }
                carMediaBrowserService.handlePlay(mediaId);
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onSkipToNext() {
                this.this$0.sendMediaCommand("NEXT");
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onSkipToPrevious() {
                this.this$0.sendMediaCommand("PREV");
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public boolean onMediaButtonEvent(android.content.Intent mediaButtonEvent) {
                android.view.KeyEvent keyEvent = mediaButtonEvent != null ? (android.view.KeyEvent) mediaButtonEvent.getParcelableExtra("android.intent.extra.KEY_EVENT") : null;
                if (keyEvent != null && keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 79 || keyCode == 85) {
                        this.this$0.sendMediaCommand("PLAY_PAUSE");
                        return true;
                    }
                    if (keyCode == 126) {
                        this.this$0.sendMediaCommand("PLAY");
                        return true;
                    }
                    if (keyCode != 127) {
                        switch (keyCode) {
                            case 87:
                            case 90:
                                this.this$0.sendMediaCommand("NEXT");
                                return true;
                            case 88:
                            case 89:
                                this.this$0.sendMediaCommand("PREV");
                                return true;
                        }
                    }
                    this.this$0.sendMediaCommand("PAUSE");
                    return true;
                }
                return super.onMediaButtonEvent(mediaButtonEvent);
            }
        });
        mediaSessionCompat.setPlaybackState(buildPlaybackState(0));
        mediaSessionCompat.setActive(true);
        this.mediaSession = mediaSessionCompat;
        setSessionToken(mediaSessionCompat.getSessionToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMediaCommand(java.lang.String cmd) {
        try {
            android.content.Intent intent = new android.content.Intent("com.j5evo.carlink.ACTION_MEDIA_CONTROL");
            intent.setPackage(getPackageName());
            intent.putExtra("COMMAND", cmd);
            sendBroadcast(intent);
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    public final void handlePlay(java.lang.String mediaId) {
        java.lang.String str;
        java.lang.String str2;
        android.graphics.Bitmap bitmapDecodeResource;
        this.currentMediaId = mediaId;
        this.isPlaying = true;
        startSilentAudio();
        int iHashCode = mediaId.hashCode();
        if (iHashCode != -1764771297) {
            if (iHashCode != -974597570) {
                if (iHashCode == 1387510298 && mediaId.equals("action_youtube")) {
                    str = "🔴 YouTube Player";
                    str2 = "Streaming Video & Musik J5Evo";
                } else {
                    str2 = "By Ghany Cahyadi";
                    str = "J5Evo Carlink";
                }
            } else if (mediaId.equals("action_cockpit")) {
                str = "🚗 J5Evo Cockpit & Telemetri";
                str2 = "Speedometer, Baterai EV & Estimasi Jarak";
            } else {
                str2 = "By Ghany Cahyadi";
                str = "J5Evo Carlink";
            }
        } else if (mediaId.equals("action_browser")) {
            str = "🌐 Web Browser Bebas";
            str2 = "Jelajah Internet di Layar Mobil";
        } else {
            str2 = "By Ghany Cahyadi";
            str = "J5Evo Carlink";
        }
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = null;
        try {
            bitmapDecodeResource = android.graphics.BitmapFactory.decodeResource(getResources(), com.j5evo.carlink.R.drawable.ic_j5evo_logo);
        } catch (java.lang.Exception unused) {
            bitmapDecodeResource = null;
        }
        android.support.v4.media.MediaMetadataCompat.Builder builderPutString = new android.support.v4.media.MediaMetadataCompat.Builder().putString(android.support.v4.media.MediaMetadataCompat.METADATA_KEY_MEDIA_ID, mediaId).putString(android.support.v4.media.MediaMetadataCompat.METADATA_KEY_TITLE, str).putString(android.support.v4.media.MediaMetadataCompat.METADATA_KEY_ARTIST, str2).putString(android.support.v4.media.MediaMetadataCompat.METADATA_KEY_ALBUM, "J5Evo Carlink");
        if (bitmapDecodeResource != null) {
            builderPutString.putBitmap(android.support.v4.media.MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmapDecodeResource);
            builderPutString.putBitmap(android.support.v4.media.MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, bitmapDecodeResource);
        }
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat2 = this.mediaSession;
        if (mediaSessionCompat2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat2 = null;
        }
        mediaSessionCompat2.setMetadata(builderPutString.build());
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat3 = this.mediaSession;
        if (mediaSessionCompat3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
        } else {
            mediaSessionCompat = mediaSessionCompat3;
        }
        mediaSessionCompat.setPlaybackState(buildPlaybackState(3));
        try {
            android.content.Intent intent = new android.content.Intent("com.j5evo.carlink.ACTION_SWITCH_TAB");
            intent.setPackage(getPackageName());
            intent.putExtra("TARGET_ACTION", mediaId);
            sendBroadcast(intent);
        } catch (java.lang.Exception unused2) {
        }
        try {
            android.content.Intent intent2 = new android.content.Intent(getApplicationContext(), (java.lang.Class<?>) com.j5evo.carlink.ui.phone.PhoneMainActivity.class);
            intent2.addFlags(805306368);
            intent2.putExtra("TARGET_ACTION", mediaId);
            startActivity(intent2);
        } catch (java.lang.Exception unused3) {
        }
    }

    private final void handlePause() {
        this.isPlaying = false;
        stopSilentAudio();
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setPlaybackState(buildPlaybackState(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleStop() {
        this.isPlaying = false;
        stopSilentAudio();
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setPlaybackState(buildPlaybackState(1));
    }

    private final android.support.v4.media.session.PlaybackStateCompat buildPlaybackState(int state) {
        android.support.v4.media.session.PlaybackStateCompat playbackStateCompatBuild = new android.support.v4.media.session.PlaybackStateCompat.Builder().setActions(1591L).setState(state, -1L, 1.0f).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(playbackStateCompatBuild, "build(...)");
        return playbackStateCompatBuild;
    }

    private final void startSilentAudio() {
        if (this.silentAudioTrack == null) {
            try {
                android.media.AudioTrack audioTrackBuild = new android.media.AudioTrack.Builder().setAudioAttributes(new android.media.AudioAttributes.Builder().setContentType(2).setUsage(1).build()).setAudioFormat(new android.media.AudioFormat.Builder().setEncoding(2).setSampleRate(44100).setChannelMask(4).build()).setBufferSizeInBytes(android.media.AudioTrack.getMinBufferSize(44100, 4, 2)).setTransferMode(1).build();
                this.silentAudioTrack = audioTrackBuild;
                if (audioTrackBuild != null) {
                    audioTrackBuild.play();
                }
            } catch (java.lang.Exception unused) {
            }
        }
    }

    private final void stopSilentAudio() {
        try {
            android.media.AudioTrack audioTrack = this.silentAudioTrack;
            if (audioTrack != null) {
                audioTrack.pause();
            }
            android.media.AudioTrack audioTrack2 = this.silentAudioTrack;
            if (audioTrack2 != null) {
                audioTrack2.flush();
            }
            android.media.AudioTrack audioTrack3 = this.silentAudioTrack;
            if (audioTrack3 != null) {
                audioTrack3.release();
            }
        } catch (java.lang.Exception unused) {
        }
        this.silentAudioTrack = null;
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public androidx.media.MediaBrowserServiceCompat.BrowserRoot onGetRoot(java.lang.String clientPackageName, int clientUid, android.os.Bundle rootHints) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientPackageName, "clientPackageName");
        return new androidx.media.MediaBrowserServiceCompat.BrowserRoot("root_j5evo", null);
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void onLoadChildren(java.lang.String parentId, androidx.media.MediaBrowserServiceCompat.Result<java.util.List<android.support.v4.media.MediaBrowserCompat.MediaItem>> result) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parentId, "parentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        android.support.v4.media.MediaBrowserCompat.MediaItem mediaItem = new android.support.v4.media.MediaBrowserCompat.MediaItem(new android.support.v4.media.MediaDescriptionCompat.Builder().setMediaId("action_cockpit").setTitle("🚗 J5Evo Cockpit & Telemetri").setSubtitle("Speedometer, Baterai & Estimasi Jarak").build(), 2);
        android.support.v4.media.MediaBrowserCompat.MediaItem mediaItem2 = new android.support.v4.media.MediaBrowserCompat.MediaItem(new android.support.v4.media.MediaDescriptionCompat.Builder().setMediaId("action_youtube").setTitle("🔴 YouTube (Desktop & Mobile)").setSubtitle("Nonton Video & Lagu Fullscreen").build(), 2);
        android.support.v4.media.MediaBrowserCompat.MediaItem mediaItem3 = new android.support.v4.media.MediaBrowserCompat.MediaItem(new android.support.v4.media.MediaDescriptionCompat.Builder().setMediaId("action_browser").setTitle("🌐 Web Browser Bebas").setSubtitle("Jelajah Internet di Head Unit").build(), 2);
        arrayList.add(mediaItem);
        arrayList.add(mediaItem2);
        arrayList.add(mediaItem3);
        result.sendResult(arrayList);
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public void onDestroy() {
        stopSilentAudio();
        android.support.v4.media.session.MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.release();
        super.onDestroy();
    }
}
