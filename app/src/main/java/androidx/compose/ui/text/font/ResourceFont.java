package androidx.compose.ui.text.font;

/* JADX INFO: compiled from: Font.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJD\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u0010!\u001a\u00020\u0003H\u0016J\b\u0010\"\u001a\u00020#H\u0016R$\u0010\n\u001a\u00020\u000b8WX\u0097\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0006\u001a\u00020\u0007X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u00020\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/ui/text/font/ResourceFont;", "Landroidx/compose/ui/text/font/Font;", "resId", "", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "loadingStrategy", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "(ILandroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLoadingStrategy-PKNRLFQ$annotations", "()V", "getLoadingStrategy-PKNRLFQ", "()I", "I", "getResId", "getStyle-_-LCdwA", "getVariationSettings", "()Landroidx/compose/ui/text/font/FontVariation$Settings;", "getWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "copy", "copy-RetOiIg", "(ILandroidx/compose/ui/text/font/FontWeight;I)Landroidx/compose/ui/text/font/ResourceFont;", "copy-F3nL8kk", "(ILandroidx/compose/ui/text/font/FontWeight;IILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/ResourceFont;", "equals", "", "other", "", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResourceFont implements androidx.compose.ui.text.font.Font {
    public static final int $stable = 0;
    private final int loadingStrategy;
    private final int resId;
    private final int style;
    private final androidx.compose.ui.text.font.FontVariation.Settings variationSettings;
    private final androidx.compose.ui.text.font.FontWeight weight;

    public /* synthetic */ ResourceFont(int i, androidx.compose.ui.text.font.FontWeight fontWeight, int i2, androidx.compose.ui.text.font.FontVariation.Settings settings, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, fontWeight, i2, settings, i3);
    }

    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ$annotations, reason: not valid java name */
    public static /* synthetic */ void m5443getLoadingStrategyPKNRLFQ$annotations() {
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ, reason: from getter */
    public int getLoadingStrategy() {
        return this.loadingStrategy;
    }

    public final int getResId() {
        return this.resId;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: getStyle-_-LCdwA, reason: from getter */
    public int getStyle() {
        return this.style;
    }

    public final androidx.compose.ui.text.font.FontVariation.Settings getVariationSettings() {
        return this.variationSettings;
    }

    @Override // androidx.compose.ui.text.font.Font
    public androidx.compose.ui.text.font.FontWeight getWeight() {
        return this.weight;
    }

    private ResourceFont(int i, androidx.compose.ui.text.font.FontWeight fontWeight, int i2, androidx.compose.ui.text.font.FontVariation.Settings settings, int i3) {
        this.resId = i;
        this.weight = fontWeight;
        this.style = i2;
        this.variationSettings = settings;
        this.loadingStrategy = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ResourceFont(int i, androidx.compose.ui.text.font.FontWeight fontWeight, int i2, androidx.compose.ui.text.font.FontVariation.Settings settings, int i3, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        androidx.compose.ui.text.font.FontWeight normal = (i4 & 2) != 0 ? androidx.compose.ui.text.font.FontWeight.INSTANCE.getNormal() : fontWeight;
        int iM5412getNormal_LCdwA = (i4 & 4) != 0 ? androidx.compose.ui.text.font.FontStyle.INSTANCE.m5412getNormal_LCdwA() : i2;
        this(i, normal, iM5412getNormal_LCdwA, (i4 & 8) != 0 ? androidx.compose.ui.text.font.FontVariation.INSTANCE.m5427Settings6EWAqTQ(normal, iM5412getNormal_LCdwA, new androidx.compose.ui.text.font.FontVariation.Setting[0]) : settings, (i4 & 16) != 0 ? androidx.compose.ui.text.font.FontLoadingStrategy.INSTANCE.m5396getAsyncPKNRLFQ() : i3, null);
    }

    /* JADX INFO: renamed from: copy-RetOiIg$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.ResourceFont m5442copyRetOiIg$default(androidx.compose.ui.text.font.ResourceFont resourceFont, int i, androidx.compose.ui.text.font.FontWeight fontWeight, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = resourceFont.resId;
        }
        if ((i3 & 2) != 0) {
            fontWeight = resourceFont.getWeight();
        }
        if ((i3 & 4) != 0) {
            i2 = resourceFont.getStyle();
        }
        return resourceFont.m5445copyRetOiIg(i, fontWeight, i2);
    }

    /* JADX INFO: renamed from: copy-RetOiIg, reason: not valid java name */
    public final androidx.compose.ui.text.font.ResourceFont m5445copyRetOiIg(int resId, androidx.compose.ui.text.font.FontWeight weight, int style) {
        return m5441copyF3nL8kk$default(this, resId, weight, style, getLoadingStrategy(), null, 16, null);
    }

    /* JADX INFO: renamed from: copy-F3nL8kk$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.ResourceFont m5441copyF3nL8kk$default(androidx.compose.ui.text.font.ResourceFont resourceFont, int i, androidx.compose.ui.text.font.FontWeight fontWeight, int i2, int i3, androidx.compose.ui.text.font.FontVariation.Settings settings, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            i = resourceFont.resId;
        }
        if ((i4 & 2) != 0) {
            fontWeight = resourceFont.getWeight();
        }
        androidx.compose.ui.text.font.FontWeight fontWeight2 = fontWeight;
        if ((i4 & 4) != 0) {
            i2 = resourceFont.getStyle();
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = resourceFont.getLoadingStrategy();
        }
        int i6 = i3;
        if ((i4 & 16) != 0) {
            settings = resourceFont.variationSettings;
        }
        return resourceFont.m5444copyF3nL8kk(i, fontWeight2, i5, i6, settings);
    }

    /* JADX INFO: renamed from: copy-F3nL8kk, reason: not valid java name */
    public final androidx.compose.ui.text.font.ResourceFont m5444copyF3nL8kk(int resId, androidx.compose.ui.text.font.FontWeight weight, int style, int loadingStrategy, androidx.compose.ui.text.font.FontVariation.Settings variationSettings) {
        return new androidx.compose.ui.text.font.ResourceFont(resId, weight, style, variationSettings, loadingStrategy, null);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.ui.text.font.ResourceFont)) {
            return false;
        }
        androidx.compose.ui.text.font.ResourceFont resourceFont = (androidx.compose.ui.text.font.ResourceFont) other;
        return this.resId == resourceFont.resId && kotlin.jvm.internal.Intrinsics.areEqual(getWeight(), resourceFont.getWeight()) && androidx.compose.ui.text.font.FontStyle.m5405equalsimpl0(getStyle(), resourceFont.getStyle()) && kotlin.jvm.internal.Intrinsics.areEqual(this.variationSettings, resourceFont.variationSettings) && androidx.compose.ui.text.font.FontLoadingStrategy.m5392equalsimpl0(getLoadingStrategy(), resourceFont.getLoadingStrategy());
    }

    public int hashCode() {
        return (((((((this.resId * 31) + getWeight().hashCode()) * 31) + androidx.compose.ui.text.font.FontStyle.m5406hashCodeimpl(getStyle())) * 31) + androidx.compose.ui.text.font.FontLoadingStrategy.m5393hashCodeimpl(getLoadingStrategy())) * 31) + this.variationSettings.hashCode();
    }

    public java.lang.String toString() {
        return "ResourceFont(resId=" + this.resId + ", weight=" + getWeight() + ", style=" + ((java.lang.Object) androidx.compose.ui.text.font.FontStyle.m5407toStringimpl(getStyle())) + ", loadingStrategy=" + ((java.lang.Object) androidx.compose.ui.text.font.FontLoadingStrategy.m5394toStringimpl(getLoadingStrategy())) + ')';
    }
}
