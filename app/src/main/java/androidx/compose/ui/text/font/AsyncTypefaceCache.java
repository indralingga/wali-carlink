package androidx.compose.ui.text.font;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J#\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011ø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\b\u0012J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u0017JH\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u001e\u0010\u0019\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0086@¢\u0006\u0002\u0010\u001cJ+\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086\bR\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "", "()V", "PermanentFailure", "Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "Ljava/lang/Object;", "cacheLock", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "permanentCache", "Landroidx/compose/ui/text/caches/SimpleArrayMap;", "Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "resultCache", "Landroidx/compose/ui/text/caches/LruCache;", "get", "font", "Landroidx/compose/ui/text/font/Font;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "get-1ASDuI8", "put", "", "result", "forever", "", "runCached", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Landroidx/compose/ui/text/font/Font;Landroidx/compose/ui/text/font/PlatformFontLoader;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCachedBlocking", "Lkotlin/Function0;", "AsyncTypefaceResult", "Key", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AsyncTypefaceCache {
    public static final int $stable = 8;
    private final java.lang.Object PermanentFailure = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5363constructorimpl(null);
    private final androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache.Key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult> resultCache = new androidx.compose.ui.text.caches.LruCache<>(16);
    private final androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache.Key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult> permanentCache = new androidx.compose.ui.text.caches.SimpleArrayMap<>(0, 1, null);
    private final androidx.compose.ui.text.platform.SynchronizedObject cacheLock = androidx.compose.ui.text.platform.Synchronization_jvmKt.createSynchronizedObject();

    /* JADX INFO: renamed from: androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1, reason: invalid class name */
    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.AsyncTypefaceCache", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0}, l = {398}, m = "runCached", n = {"this", "key", "forever"}, s = {"L$0", "L$1", "Z$0"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.ui.text.font.AsyncTypefaceCache.this.runCached(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0088\u0001\u0002¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "", "result", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "isPermanentFailure", "", "isPermanentFailure-impl", "(Ljava/lang/Object;)Z", "getResult", "()Ljava/lang/Object;", "equals", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    public static final class AsyncTypefaceResult {
        private final java.lang.Object result;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult m5362boximpl(java.lang.Object obj) {
            return new androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult(obj);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static java.lang.Object m5363constructorimpl(java.lang.Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m5364equalsimpl(java.lang.Object obj, java.lang.Object obj2) {
            return (obj2 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) && kotlin.jvm.internal.Intrinsics.areEqual(obj, ((androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) obj2).m5369unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m5365equalsimpl0(java.lang.Object obj, java.lang.Object obj2) {
            return kotlin.jvm.internal.Intrinsics.areEqual(obj, obj2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m5366hashCodeimpl(java.lang.Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: isPermanentFailure-impl, reason: not valid java name */
        public static final boolean m5367isPermanentFailureimpl(java.lang.Object obj) {
            return obj == null;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static java.lang.String m5368toStringimpl(java.lang.Object obj) {
            return "AsyncTypefaceResult(result=" + obj + ')';
        }

        public boolean equals(java.lang.Object obj) {
            return m5364equalsimpl(this.result, obj);
        }

        public final java.lang.Object getResult() {
            return this.result;
        }

        public int hashCode() {
            return m5366hashCodeimpl(this.result);
        }

        public java.lang.String toString() {
            return m5368toStringimpl(this.result);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ java.lang.Object m5369unboximpl() {
            return this.result;
        }

        private /* synthetic */ AsyncTypefaceResult(java.lang.Object obj) {
            this.result = obj;
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "", "font", "Landroidx/compose/ui/text/font/Font;", "loaderKey", "(Landroidx/compose/ui/text/font/Font;Ljava/lang/Object;)V", "getFont", "()Landroidx/compose/ui/text/font/Font;", "getLoaderKey", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Key {
        public static final int $stable = 8;
        private final androidx.compose.ui.text.font.Font font;
        private final java.lang.Object loaderKey;

        public static /* synthetic */ androidx.compose.ui.text.font.AsyncTypefaceCache.Key copy$default(androidx.compose.ui.text.font.AsyncTypefaceCache.Key key, androidx.compose.ui.text.font.Font font, java.lang.Object obj, int i, java.lang.Object obj2) {
            if ((i & 1) != 0) {
                font = key.font;
            }
            if ((i & 2) != 0) {
                obj = key.loaderKey;
            }
            return key.copy(font, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final androidx.compose.ui.text.font.Font getFont() {
            return this.font;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.Object getLoaderKey() {
            return this.loaderKey;
        }

        public final androidx.compose.ui.text.font.AsyncTypefaceCache.Key copy(androidx.compose.ui.text.font.Font font, java.lang.Object loaderKey) {
            return new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, loaderKey);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.Key)) {
                return false;
            }
            androidx.compose.ui.text.font.AsyncTypefaceCache.Key key = (androidx.compose.ui.text.font.AsyncTypefaceCache.Key) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.font, key.font) && kotlin.jvm.internal.Intrinsics.areEqual(this.loaderKey, key.loaderKey);
        }

        public final androidx.compose.ui.text.font.Font getFont() {
            return this.font;
        }

        public final java.lang.Object getLoaderKey() {
            return this.loaderKey;
        }

        public int hashCode() {
            int iHashCode = this.font.hashCode() * 31;
            java.lang.Object obj = this.loaderKey;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public java.lang.String toString() {
            return "Key(font=" + this.font + ", loaderKey=" + this.loaderKey + ')';
        }

        public Key(androidx.compose.ui.text.font.Font font, java.lang.Object obj) {
            this.font = font;
            this.loaderKey = obj;
        }
    }

    public static /* synthetic */ void put$default(androidx.compose.ui.text.font.AsyncTypefaceCache asyncTypefaceCache, androidx.compose.ui.text.font.Font font, androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader, java.lang.Object obj, boolean z, int i, java.lang.Object obj2) {
        if ((i & 8) != 0) {
            z = false;
        }
        asyncTypefaceCache.put(font, platformFontLoader, obj, z);
    }

    public final void put(androidx.compose.ui.text.font.Font font, androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader, java.lang.Object result, boolean forever) {
        androidx.compose.ui.text.font.AsyncTypefaceCache.Key key = new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
        synchronized (this.cacheLock) {
            try {
                if (result == null) {
                    this.permanentCache.put(key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5362boximpl(this.PermanentFailure));
                } else if (forever) {
                    this.permanentCache.put(key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5362boximpl(androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5363constructorimpl(result)));
                } else {
                    this.resultCache.put(key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5362boximpl(androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5363constructorimpl(result)));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: get-1ASDuI8, reason: not valid java name */
    public final androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult m5361get1ASDuI8(androidx.compose.ui.text.font.Font font, androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader) {
        androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult;
        androidx.compose.ui.text.font.AsyncTypefaceCache.Key key = new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
        synchronized (this.cacheLock) {
            asyncTypefaceResult = this.resultCache.get(key);
            if (asyncTypefaceResult == null) {
                asyncTypefaceResult = this.permanentCache.get(key);
            }
        }
        return asyncTypefaceResult;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object runCached(androidx.compose.ui.text.font.Font font, androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader, boolean z, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> function1, kotlin.coroutines.Continuation<java.lang.Object> continuation) {
        androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1 anonymousClass1;
        androidx.compose.ui.text.font.AsyncTypefaceCache asyncTypefaceCache;
        androidx.compose.ui.text.font.AsyncTypefaceCache.Key key;
        if (continuation instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.ui.text.font.AsyncTypefaceCache.AnonymousClass1(continuation);
        }
        java.lang.Object obj = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            androidx.compose.ui.text.font.AsyncTypefaceCache.Key key2 = new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
            synchronized (this.cacheLock) {
                androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = this.resultCache.get(key2);
                if (asyncTypefaceResult == null) {
                    asyncTypefaceResult = this.permanentCache.get(key2);
                }
                if (asyncTypefaceResult != null) {
                    return asyncTypefaceResult.m5369unboximpl();
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = key2;
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                java.lang.Object objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                asyncTypefaceCache = this;
                obj = objInvoke;
                key = key2;
            }
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass1.Z$0;
            key = (androidx.compose.ui.text.font.AsyncTypefaceCache.Key) anonymousClass1.L$1;
            asyncTypefaceCache = (androidx.compose.ui.text.font.AsyncTypefaceCache) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        synchronized (asyncTypefaceCache.cacheLock) {
            try {
                if (obj == null) {
                    asyncTypefaceCache.permanentCache.put(key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5362boximpl(asyncTypefaceCache.PermanentFailure));
                } else if (z) {
                    asyncTypefaceCache.permanentCache.put(key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5362boximpl(androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5363constructorimpl(obj)));
                } else {
                    asyncTypefaceCache.resultCache.put(key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5362boximpl(androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5363constructorimpl(obj)));
                }
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final java.lang.Object runCachedBlocking(androidx.compose.ui.text.font.Font font, androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader, kotlin.jvm.functions.Function0<? extends java.lang.Object> block) {
        synchronized (this.cacheLock) {
            try {
                androidx.compose.ui.text.font.AsyncTypefaceCache.Key key = new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) this.resultCache.get(key);
                if (asyncTypefaceResult == null) {
                    asyncTypefaceResult = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) this.permanentCache.get(key);
                }
                if (asyncTypefaceResult != null) {
                    java.lang.Object objM5369unboximpl = asyncTypefaceResult.m5369unboximpl();
                    kotlin.jvm.internal.InlineMarker.finallyStart(2);
                    kotlin.jvm.internal.InlineMarker.finallyEnd(2);
                    return objM5369unboximpl;
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.jvm.internal.InlineMarker.finallyStart(1);
                kotlin.jvm.internal.InlineMarker.finallyEnd(1);
                java.lang.Object objInvoke = block.invoke();
                put$default(this, font, platformFontLoader, objInvoke, false, 8, null);
                return objInvoke;
            } catch (java.lang.Throwable th) {
                kotlin.jvm.internal.InlineMarker.finallyStart(1);
                kotlin.jvm.internal.InlineMarker.finallyEnd(1);
                throw th;
            }
        }
    }
}
