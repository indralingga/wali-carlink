package androidx.compose.ui.text.font;

/* JADX INFO: compiled from: AndroidFontLoader.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFontLoader;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cacheKey", "", "getCacheKey", "()Ljava/lang/Object;", "kotlin.jvm.PlatformType", "awaitLoad", "Landroid/graphics/Typeface;", "font", "Landroidx/compose/ui/text/font/Font;", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlocking", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidFontLoader implements androidx.compose.ui.text.font.PlatformFontLoader {
    public static final int $stable = 8;
    private final java.lang.Object cacheKey;
    private final android.content.Context context;

    /* JADX INFO: renamed from: androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFontLoader.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.text.font.AndroidFontLoader", f = "AndroidFontLoader.android.kt", i = {1, 1}, l = {57, 58}, m = "awaitLoad", n = {"this", "font"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.ui.text.font.AndroidFontLoader.this.awaitLoad(null, this);
        }
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object getCacheKey() {
        return this.cacheKey;
    }

    public AndroidFontLoader(android.content.Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public android.graphics.Typeface loadBlocking(androidx.compose.ui.text.font.Font font) {
        java.lang.Object objM6374constructorimpl;
        android.graphics.Typeface typefaceLoad;
        if (font instanceof androidx.compose.ui.text.font.AndroidFont) {
            androidx.compose.ui.text.font.AndroidFont androidFont = (androidx.compose.ui.text.font.AndroidFont) font;
            return androidFont.getTypefaceLoader().loadBlocking(this.context, androidFont);
        }
        if (!(font instanceof androidx.compose.ui.text.font.ResourceFont)) {
            return null;
        }
        int loadingStrategy = font.getLoadingStrategy();
        if (androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(loadingStrategy, androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5397getBlockingPKNRLFQ())) {
            typefaceLoad = androidx.compose.ui.text.font.AndroidFontLoader_androidKt.load((androidx.compose.ui.text.font.ResourceFont) font, this.context);
        } else if (androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(loadingStrategy, androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5398getOptionalLocalPKNRLFQ())) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                androidx.compose.ui.text.font.AndroidFontLoader androidFontLoader = this;
                objM6374constructorimpl = kotlin.Result.m6374constructorimpl(androidx.compose.ui.text.font.AndroidFontLoader_androidKt.load((androidx.compose.ui.text.font.ResourceFont) font, this.context));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                objM6374constructorimpl = kotlin.Result.m6374constructorimpl(kotlin.ResultKt.createFailure(th));
            }
            typefaceLoad = (android.graphics.Typeface) (kotlin.Result.m6380isFailureimpl(objM6374constructorimpl) ? null : objM6374constructorimpl);
        } else {
            if (androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(loadingStrategy, androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5396getAsyncPKNRLFQ())) {
                throw new java.lang.UnsupportedOperationException("Unsupported Async font load path");
            }
            throw new java.lang.IllegalArgumentException("Unknown loading type " + ((java.lang.Object) androidx.compose.ui.text.font.FontLoadingStrategy.m5394toStringimpl(font.getLoadingStrategy())));
        }
        return androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings(typefaceLoad, ((androidx.compose.ui.text.font.ResourceFont) font).getVariationSettings(), this.context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object awaitLoad(androidx.compose.ui.text.font.Font font, kotlin.coroutines.Continuation<? super android.graphics.Typeface> continuation) {
        androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1 anonymousClass1;
        androidx.compose.ui.text.font.AndroidFontLoader androidFontLoader;
        if (continuation instanceof androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.ui.text.font.AndroidFontLoader.AnonymousClass1(continuation);
        }
        java.lang.Object objLoadAsync = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.ResultKt.throwOnFailure(objLoadAsync);
            }
            if (i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            font = (androidx.compose.ui.text.font.Font) anonymousClass1.L$1;
            androidFontLoader = (androidx.compose.ui.text.font.AndroidFontLoader) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(objLoadAsync);
            return androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings((android.graphics.Typeface) objLoadAsync, ((androidx.compose.ui.text.font.ResourceFont) font).getVariationSettings(), androidFontLoader.context);
        }
        kotlin.ResultKt.throwOnFailure(objLoadAsync);
        if (font instanceof androidx.compose.ui.text.font.AndroidFont) {
            androidx.compose.ui.text.font.AndroidFont androidFont = (androidx.compose.ui.text.font.AndroidFont) font;
            androidx.compose.ui.text.font.AndroidFont.TypefaceLoader typefaceLoader = androidFont.getTypefaceLoader();
            android.content.Context context = this.context;
            anonymousClass1.label = 1;
            objLoadAsync = typefaceLoader.awaitLoad(context, androidFont, anonymousClass1);
            return objLoadAsync == coroutine_suspended ? coroutine_suspended : objLoadAsync;
        }
        if (font instanceof androidx.compose.ui.text.font.ResourceFont) {
            android.content.Context context2 = this.context;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = font;
            anonymousClass1.label = 2;
            objLoadAsync = androidx.compose.ui.text.font.AndroidFontLoader_androidKt.loadAsync((androidx.compose.ui.text.font.ResourceFont) font, context2, anonymousClass1);
            if (objLoadAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
            androidFontLoader = this;
            return androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings((android.graphics.Typeface) objLoadAsync, ((androidx.compose.ui.text.font.ResourceFont) font).getVariationSettings(), androidFontLoader.context);
        }
        throw new java.lang.IllegalArgumentException("Unknown font type: " + font);
    }
}
