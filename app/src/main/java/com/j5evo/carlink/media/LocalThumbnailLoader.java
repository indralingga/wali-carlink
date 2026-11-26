package com.j5evo.carlink.media;

/* JADX INFO: compiled from: LocalThumbnailLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00110\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/j5evo/carlink/media/LocalThumbnailLoader;", "", "()V", "TAG", "", "cacheSize", "", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "mainHandler", "Landroid/os/Handler;", "maxMemory", "memoryCache", "com/j5evo/carlink/media/LocalThumbnailLoader$memoryCache$1", "Lcom/j5evo/carlink/media/LocalThumbnailLoader$memoryCache$1;", "loadThumbnail", "", "context", "Landroid/content/Context;", "item", "Lcom/j5evo/carlink/media/LocalMediaManager$LocalMediaItem;", "targetWidth", "targetHeight", "callback", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LocalThumbnailLoader {
    public static final int $stable;
    public static final com.j5evo.carlink.media.LocalThumbnailLoader INSTANCE = new com.j5evo.carlink.media.LocalThumbnailLoader();
    private static final java.lang.String TAG = "LocalThumbnailLoader";
    private static final int cacheSize;
    private static final java.util.concurrent.ExecutorService executor;
    private static final android.os.Handler mainHandler;
    private static final int maxMemory;
    private static final com.j5evo.carlink.media.LocalThumbnailLoader$memoryCache$1 memoryCache;

    private LocalThumbnailLoader() {
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.j5evo.carlink.media.LocalThumbnailLoader$memoryCache$1] */
    static {
        int iMaxMemory = (int) (java.lang.Runtime.getRuntime().maxMemory() / ((long) 1024));
        maxMemory = iMaxMemory;
        final int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(iMaxMemory / 8, 4096);
        cacheSize = iCoerceAtLeast;
        memoryCache = new android.util.LruCache<java.lang.Long, android.graphics.Bitmap>(iCoerceAtLeast) { // from class: com.j5evo.carlink.media.LocalThumbnailLoader$memoryCache$1
            @Override // android.util.LruCache
            public /* bridge */ /* synthetic */ int sizeOf(java.lang.Long l, android.graphics.Bitmap bitmap) {
                return sizeOf(l.longValue(), bitmap);
            }

            protected int sizeOf(long key, android.graphics.Bitmap bitmap) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                return kotlin.ranges.RangesKt.coerceAtLeast(bitmap.getByteCount() / 1024, 1);
            }
        };
        executor = java.util.concurrent.Executors.newFixedThreadPool(3);
        mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        $stable = 8;
    }

    public static /* synthetic */ void loadThumbnail$default(com.j5evo.carlink.media.LocalThumbnailLoader localThumbnailLoader, android.content.Context context, com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem localMediaItem, int i, int i2, kotlin.jvm.functions.Function1 function1, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            i = 160;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = androidx.compose.material3.MenuKt.InTransitionDuration;
        }
        localThumbnailLoader.loadThumbnail(context, localMediaItem, i4, i2, function1);
    }

    public final void loadThumbnail(final android.content.Context context, final com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item, final int targetWidth, final int targetHeight, final kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        android.graphics.Bitmap bitmap = memoryCache.get(java.lang.Long.valueOf(item.getId()));
        if (bitmap != null) {
            callback.invoke(bitmap);
        } else {
            executor.execute(new java.lang.Runnable() { // from class: com.j5evo.carlink.media.LocalThumbnailLoader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.media.LocalThumbnailLoader.loadThumbnail$lambda$1(context, item, targetWidth, targetHeight, callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v16, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, android.graphics.Bitmap, java.lang.Object] */
    public static final void loadThumbnail$lambda$1(android.content.Context context, com.j5evo.carlink.media.LocalMediaManager.LocalMediaItem item, int i, int i2, final kotlin.jvm.functions.Function1 callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "$callback");
        final kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            try {
                objectRef.element = context.getContentResolver().loadThumbnail(item.getContentUri(), new android.util.Size(i, i2), null);
            } catch (java.lang.Exception unused) {
            }
        }
        if (objectRef.element == 0 && item.isVideo()) {
            try {
                android.media.MediaMetadataRetriever mediaMetadataRetriever = new android.media.MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(context, item.getContentUri());
                android.graphics.Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(androidx.compose.animation.core.AnimationKt.MillisToNanos, 2);
                T frameAtTime2 = frameAtTime;
                if (frameAtTime == null) {
                    frameAtTime2 = mediaMetadataRetriever.getFrameAtTime();
                }
                objectRef.element = frameAtTime2;
                mediaMetadataRetriever.release();
            } catch (java.lang.Exception e) {
                android.util.Log.d(TAG, "MediaMetadataRetriever error for " + item.getTitle() + ": " + e.getMessage());
            }
        }
        if (objectRef.element == 0 && item.isVideo()) {
            try {
                objectRef.element = android.provider.MediaStore.Video.Thumbnails.getThumbnail(context.getContentResolver(), item.getId(), 1, null);
            } catch (java.lang.Exception unused2) {
            }
        }
        if (objectRef.element != 0) {
            try {
                if (((android.graphics.Bitmap) objectRef.element).getWidth() > ((double) i) * 1.5d || ((android.graphics.Bitmap) objectRef.element).getHeight() > ((double) i2) * 1.5d) {
                    ?? CreateScaledBitmap = android.graphics.Bitmap.createScaledBitmap((android.graphics.Bitmap) objectRef.element, i, i2, true);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(CreateScaledBitmap, "createScaledBitmap(...)");
                    if (!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) CreateScaledBitmap, objectRef.element)) {
                        ((android.graphics.Bitmap) objectRef.element).recycle();
                        objectRef.element = CreateScaledBitmap;
                    }
                }
                memoryCache.put(java.lang.Long.valueOf(item.getId()), objectRef.element);
            } catch (java.lang.Exception unused3) {
            }
        }
        mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.media.LocalThumbnailLoader$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.media.LocalThumbnailLoader.loadThumbnail$lambda$1$lambda$0(callback, objectRef);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadThumbnail$lambda$1$lambda$0(kotlin.jvm.functions.Function1 callback, kotlin.jvm.internal.Ref.ObjectRef bitmap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "$callback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        callback.invoke(bitmap.element);
    }
}
