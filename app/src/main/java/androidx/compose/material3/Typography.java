package androidx.compose.material3;

/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\u009c\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020*H\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u0006+"}, d2 = {"Landroidx/compose/material3/Typography;", "", "displayLarge", "Landroidx/compose/ui/text/TextStyle;", "displayMedium", "displaySmall", "headlineLarge", "headlineMedium", "headlineSmall", "titleLarge", "titleMedium", "titleSmall", "bodyLarge", "bodyMedium", "bodySmall", "labelLarge", "labelMedium", "labelSmall", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "getBodyLarge", "()Landroidx/compose/ui/text/TextStyle;", "getBodyMedium", "getBodySmall", "getDisplayLarge", "getDisplayMedium", "getDisplaySmall", "getHeadlineLarge", "getHeadlineMedium", "getHeadlineSmall", "getLabelLarge", "getLabelMedium", "getLabelSmall", "getTitleLarge", "getTitleMedium", "getTitleSmall", "copy", "equals", "", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Typography {
    public static final int $stable = 0;
    private final androidx.compose.ui.text.TextStyle bodyLarge;
    private final androidx.compose.ui.text.TextStyle bodyMedium;
    private final androidx.compose.ui.text.TextStyle bodySmall;
    private final androidx.compose.ui.text.TextStyle displayLarge;
    private final androidx.compose.ui.text.TextStyle displayMedium;
    private final androidx.compose.ui.text.TextStyle displaySmall;
    private final androidx.compose.ui.text.TextStyle headlineLarge;
    private final androidx.compose.ui.text.TextStyle headlineMedium;
    private final androidx.compose.ui.text.TextStyle headlineSmall;
    private final androidx.compose.ui.text.TextStyle labelLarge;
    private final androidx.compose.ui.text.TextStyle labelMedium;
    private final androidx.compose.ui.text.TextStyle labelSmall;
    private final androidx.compose.ui.text.TextStyle titleLarge;
    private final androidx.compose.ui.text.TextStyle titleMedium;
    private final androidx.compose.ui.text.TextStyle titleSmall;

    public Typography() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, androidx.compose.ui.layout.LayoutKt.LargeDimension, null);
    }

    public final androidx.compose.ui.text.TextStyle getBodyLarge() {
        return this.bodyLarge;
    }

    public final androidx.compose.ui.text.TextStyle getBodyMedium() {
        return this.bodyMedium;
    }

    public final androidx.compose.ui.text.TextStyle getBodySmall() {
        return this.bodySmall;
    }

    public final androidx.compose.ui.text.TextStyle getDisplayLarge() {
        return this.displayLarge;
    }

    public final androidx.compose.ui.text.TextStyle getDisplayMedium() {
        return this.displayMedium;
    }

    public final androidx.compose.ui.text.TextStyle getDisplaySmall() {
        return this.displaySmall;
    }

    public final androidx.compose.ui.text.TextStyle getHeadlineLarge() {
        return this.headlineLarge;
    }

    public final androidx.compose.ui.text.TextStyle getHeadlineMedium() {
        return this.headlineMedium;
    }

    public final androidx.compose.ui.text.TextStyle getHeadlineSmall() {
        return this.headlineSmall;
    }

    public final androidx.compose.ui.text.TextStyle getLabelLarge() {
        return this.labelLarge;
    }

    public final androidx.compose.ui.text.TextStyle getLabelMedium() {
        return this.labelMedium;
    }

    public final androidx.compose.ui.text.TextStyle getLabelSmall() {
        return this.labelSmall;
    }

    public final androidx.compose.ui.text.TextStyle getTitleLarge() {
        return this.titleLarge;
    }

    public final androidx.compose.ui.text.TextStyle getTitleMedium() {
        return this.titleMedium;
    }

    public final androidx.compose.ui.text.TextStyle getTitleSmall() {
        return this.titleSmall;
    }

    public Typography(androidx.compose.ui.text.TextStyle textStyle, androidx.compose.ui.text.TextStyle textStyle2, androidx.compose.ui.text.TextStyle textStyle3, androidx.compose.ui.text.TextStyle textStyle4, androidx.compose.ui.text.TextStyle textStyle5, androidx.compose.ui.text.TextStyle textStyle6, androidx.compose.ui.text.TextStyle textStyle7, androidx.compose.ui.text.TextStyle textStyle8, androidx.compose.ui.text.TextStyle textStyle9, androidx.compose.ui.text.TextStyle textStyle10, androidx.compose.ui.text.TextStyle textStyle11, androidx.compose.ui.text.TextStyle textStyle12, androidx.compose.ui.text.TextStyle textStyle13, androidx.compose.ui.text.TextStyle textStyle14, androidx.compose.ui.text.TextStyle textStyle15) {
        this.displayLarge = textStyle;
        this.displayMedium = textStyle2;
        this.displaySmall = textStyle3;
        this.headlineLarge = textStyle4;
        this.headlineMedium = textStyle5;
        this.headlineSmall = textStyle6;
        this.titleLarge = textStyle7;
        this.titleMedium = textStyle8;
        this.titleSmall = textStyle9;
        this.bodyLarge = textStyle10;
        this.bodyMedium = textStyle11;
        this.bodySmall = textStyle12;
        this.labelLarge = textStyle13;
        this.labelMedium = textStyle14;
        this.labelSmall = textStyle15;
    }

    public /* synthetic */ Typography(androidx.compose.ui.text.TextStyle textStyle, androidx.compose.ui.text.TextStyle textStyle2, androidx.compose.ui.text.TextStyle textStyle3, androidx.compose.ui.text.TextStyle textStyle4, androidx.compose.ui.text.TextStyle textStyle5, androidx.compose.ui.text.TextStyle textStyle6, androidx.compose.ui.text.TextStyle textStyle7, androidx.compose.ui.text.TextStyle textStyle8, androidx.compose.ui.text.TextStyle textStyle9, androidx.compose.ui.text.TextStyle textStyle10, androidx.compose.ui.text.TextStyle textStyle11, androidx.compose.ui.text.TextStyle textStyle12, androidx.compose.ui.text.TextStyle textStyle13, androidx.compose.ui.text.TextStyle textStyle14, androidx.compose.ui.text.TextStyle textStyle15, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getDisplayLarge() : textStyle, (i & 2) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getDisplayMedium() : textStyle2, (i & 4) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getDisplaySmall() : textStyle3, (i & 8) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getHeadlineLarge() : textStyle4, (i & 16) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getHeadlineMedium() : textStyle5, (i & 32) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getHeadlineSmall() : textStyle6, (i & 64) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getTitleLarge() : textStyle7, (i & 128) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getTitleMedium() : textStyle8, (i & 256) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getTitleSmall() : textStyle9, (i & 512) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getBodyLarge() : textStyle10, (i & 1024) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getBodyMedium() : textStyle11, (i & 2048) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getBodySmall() : textStyle12, (i & 4096) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getLabelLarge() : textStyle13, (i & 8192) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getLabelMedium() : textStyle14, (i & 16384) != 0 ? androidx.compose.material3.tokens.TypographyTokens.INSTANCE.getLabelSmall() : textStyle15);
    }

    public final androidx.compose.material3.Typography copy(androidx.compose.ui.text.TextStyle displayLarge, androidx.compose.ui.text.TextStyle displayMedium, androidx.compose.ui.text.TextStyle displaySmall, androidx.compose.ui.text.TextStyle headlineLarge, androidx.compose.ui.text.TextStyle headlineMedium, androidx.compose.ui.text.TextStyle headlineSmall, androidx.compose.ui.text.TextStyle titleLarge, androidx.compose.ui.text.TextStyle titleMedium, androidx.compose.ui.text.TextStyle titleSmall, androidx.compose.ui.text.TextStyle bodyLarge, androidx.compose.ui.text.TextStyle bodyMedium, androidx.compose.ui.text.TextStyle bodySmall, androidx.compose.ui.text.TextStyle labelLarge, androidx.compose.ui.text.TextStyle labelMedium, androidx.compose.ui.text.TextStyle labelSmall) {
        return new androidx.compose.material3.Typography(displayLarge, displayMedium, displaySmall, headlineLarge, headlineMedium, headlineSmall, titleLarge, titleMedium, titleSmall, bodyLarge, bodyMedium, bodySmall, labelLarge, labelMedium, labelSmall);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.material3.Typography)) {
            return false;
        }
        androidx.compose.material3.Typography typography = (androidx.compose.material3.Typography) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.displayLarge, typography.displayLarge) && kotlin.jvm.internal.Intrinsics.areEqual(this.displayMedium, typography.displayMedium) && kotlin.jvm.internal.Intrinsics.areEqual(this.displaySmall, typography.displaySmall) && kotlin.jvm.internal.Intrinsics.areEqual(this.headlineLarge, typography.headlineLarge) && kotlin.jvm.internal.Intrinsics.areEqual(this.headlineMedium, typography.headlineMedium) && kotlin.jvm.internal.Intrinsics.areEqual(this.headlineSmall, typography.headlineSmall) && kotlin.jvm.internal.Intrinsics.areEqual(this.titleLarge, typography.titleLarge) && kotlin.jvm.internal.Intrinsics.areEqual(this.titleMedium, typography.titleMedium) && kotlin.jvm.internal.Intrinsics.areEqual(this.titleSmall, typography.titleSmall) && kotlin.jvm.internal.Intrinsics.areEqual(this.bodyLarge, typography.bodyLarge) && kotlin.jvm.internal.Intrinsics.areEqual(this.bodyMedium, typography.bodyMedium) && kotlin.jvm.internal.Intrinsics.areEqual(this.bodySmall, typography.bodySmall) && kotlin.jvm.internal.Intrinsics.areEqual(this.labelLarge, typography.labelLarge) && kotlin.jvm.internal.Intrinsics.areEqual(this.labelMedium, typography.labelMedium) && kotlin.jvm.internal.Intrinsics.areEqual(this.labelSmall, typography.labelSmall);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.displayLarge.hashCode() * 31) + this.displayMedium.hashCode()) * 31) + this.displaySmall.hashCode()) * 31) + this.headlineLarge.hashCode()) * 31) + this.headlineMedium.hashCode()) * 31) + this.headlineSmall.hashCode()) * 31) + this.titleLarge.hashCode()) * 31) + this.titleMedium.hashCode()) * 31) + this.titleSmall.hashCode()) * 31) + this.bodyLarge.hashCode()) * 31) + this.bodyMedium.hashCode()) * 31) + this.bodySmall.hashCode()) * 31) + this.labelLarge.hashCode()) * 31) + this.labelMedium.hashCode()) * 31) + this.labelSmall.hashCode();
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Typography(displayLarge=");
        sb.append(this.displayLarge).append(", displayMedium=").append(this.displayMedium).append(",displaySmall=").append(this.displaySmall).append(", headlineLarge=").append(this.headlineLarge).append(", headlineMedium=").append(this.headlineMedium).append(", headlineSmall=").append(this.headlineSmall).append(", titleLarge=").append(this.titleLarge).append(", titleMedium=").append(this.titleMedium).append(", titleSmall=").append(this.titleSmall).append(", bodyLarge=").append(this.bodyLarge).append(", bodyMedium=").append(this.bodyMedium).append(", bodySmall=");
        sb.append(this.bodySmall).append(", labelLarge=").append(this.labelLarge).append(", labelMedium=").append(this.labelMedium).append(", labelSmall=").append(this.labelSmall).append(')');
        return sb.toString();
    }
}
