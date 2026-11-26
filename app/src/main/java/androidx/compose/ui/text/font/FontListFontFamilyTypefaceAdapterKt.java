package androidx.compose.ui.text.font;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aR\u0010\u0000\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\fH\u0002¨\u0006\r"}, d2 = {"firstImmediatelyAvailable", "Lkotlin/Pair;", "", "Landroidx/compose/ui/text/font/Font;", "", "typefaceRequest", "Landroidx/compose/ui/text/font/TypefaceRequest;", "asyncTypefaceCache", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "createDefaultTypeface", "Lkotlin/Function1;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontListFontFamilyTypefaceAdapterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Pair<java.util.List<androidx.compose.ui.text.font.Font>, java.lang.Object> firstImmediatelyAvailable(java.util.List<? extends androidx.compose.ui.text.font.Font> list, androidx.compose.ui.text.font.TypefaceRequest typefaceRequest, androidx.compose.ui.text.font.AsyncTypefaceCache asyncTypefaceCache, androidx.compose.ui.text.font.PlatformFontLoader platformFontLoader, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceRequest, ? extends java.lang.Object> function1) {
        java.lang.Object objLoadBlocking;
        java.lang.Object objM6374constructorimpl;
        int size = list.size();
        java.util.List listMutableListOf = null;
        for (int i = 0; i < size; i++) {
            androidx.compose.ui.text.font.Font font = list.get(i);
            int loadingStrategy = font.getLoadingStrategy();
            if (!androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(loadingStrategy, androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5397getBlockingPKNRLFQ())) {
                if (!androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(loadingStrategy, androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5398getOptionalLocalPKNRLFQ())) {
                    if (androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(loadingStrategy, androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5396getAsyncPKNRLFQ())) {
                        androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResultM5361get1ASDuI8 = asyncTypefaceCache.m5361get1ASDuI8(font, platformFontLoader);
                        if (asyncTypefaceResultM5361get1ASDuI8 != null) {
                            if (!androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5367isPermanentFailureimpl(asyncTypefaceResultM5361get1ASDuI8.m5369unboximpl()) && asyncTypefaceResultM5361get1ASDuI8.m5369unboximpl() != null) {
                                return kotlin.TuplesKt.to(listMutableListOf, androidx.compose.ui.text.font.FontSynthesis_androidKt.m5426synthesizeTypefaceFxwP2eA(typefaceRequest.m5451getFontSynthesisGVVA2EU(), asyncTypefaceResultM5361get1ASDuI8.m5369unboximpl(), font, typefaceRequest.getFontWeight(), typefaceRequest.m5450getFontStyle_LCdwA()));
                            }
                        } else if (listMutableListOf == null) {
                            listMutableListOf = kotlin.collections.CollectionsKt.mutableListOf(font);
                        } else {
                            listMutableListOf.add(font);
                        }
                    } else {
                        throw new java.lang.IllegalStateException("Unknown font type " + font);
                    }
                } else {
                    synchronized (asyncTypefaceCache.cacheLock) {
                        androidx.compose.ui.text.font.AsyncTypefaceCache.Key key = new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key);
                        if (asyncTypefaceResult == null) {
                            asyncTypefaceResult = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key);
                        }
                        if (asyncTypefaceResult != null) {
                            objM6374constructorimpl = asyncTypefaceResult.m5369unboximpl();
                        } else {
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            try {
                                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                                objM6374constructorimpl = kotlin.Result.m6374constructorimpl(platformFontLoader.loadBlocking(font));
                            } catch (java.lang.Throwable th) {
                                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                                objM6374constructorimpl = kotlin.Result.m6374constructorimpl(kotlin.ResultKt.createFailure(th));
                            }
                            if (kotlin.Result.m6380isFailureimpl(objM6374constructorimpl)) {
                                objM6374constructorimpl = null;
                            }
                            androidx.compose.ui.text.font.AsyncTypefaceCache.put$default(asyncTypefaceCache, font, platformFontLoader, objM6374constructorimpl, false, 8, null);
                        }
                    }
                    if (objM6374constructorimpl != null) {
                        return kotlin.TuplesKt.to(listMutableListOf, androidx.compose.ui.text.font.FontSynthesis_androidKt.m5426synthesizeTypefaceFxwP2eA(typefaceRequest.m5451getFontSynthesisGVVA2EU(), objM6374constructorimpl, font, typefaceRequest.getFontWeight(), typefaceRequest.m5450getFontStyle_LCdwA()));
                    }
                }
            } else {
                synchronized (asyncTypefaceCache.cacheLock) {
                    androidx.compose.ui.text.font.AsyncTypefaceCache.Key key2 = new androidx.compose.ui.text.font.AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                    androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key2);
                    if (asyncTypefaceResult2 == null) {
                        asyncTypefaceResult2 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key2);
                    }
                    if (asyncTypefaceResult2 != null) {
                        objLoadBlocking = asyncTypefaceResult2.m5369unboximpl();
                    } else {
                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                        try {
                            objLoadBlocking = platformFontLoader.loadBlocking(font);
                            androidx.compose.ui.text.font.AsyncTypefaceCache.put$default(asyncTypefaceCache, font, platformFontLoader, objLoadBlocking, false, 8, null);
                        } catch (java.lang.Exception e) {
                            throw new java.lang.IllegalStateException("Unable to load font " + font, e);
                        }
                    }
                }
                if (objLoadBlocking == null) {
                    throw new java.lang.IllegalStateException("Unable to load font " + font);
                }
                return kotlin.TuplesKt.to(listMutableListOf, androidx.compose.ui.text.font.FontSynthesis_androidKt.m5426synthesizeTypefaceFxwP2eA(typefaceRequest.m5451getFontSynthesisGVVA2EU(), objLoadBlocking, font, typefaceRequest.getFontWeight(), typefaceRequest.m5450getFontStyle_LCdwA()));
            }
        }
        return kotlin.TuplesKt.to(listMutableListOf, function1.invoke(typefaceRequest));
    }
}
