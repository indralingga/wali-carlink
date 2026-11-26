package androidx.compose.material3.tokens;

/* JADX INFO: compiled from: LinearProgressIndicatorTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0006R\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0006R\u0011\u0010\u0014\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0006R\u0011\u0010\u0016\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0006R\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001a\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u001b\u0010\nR\u0011\u0010\u001c\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/tokens/LinearProgressIndicatorTokens;", "", "()V", "ActiveIndicatorColor", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getActiveIndicatorColor", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ActiveIndicatorHeight", "Landroidx/compose/ui/unit/Dp;", "getActiveIndicatorHeight-D9Ej5fM", "()F", "F", "ActiveShape", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "getActiveShape", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "FourColorActiveIndicatorFourColor", "getFourColorActiveIndicatorFourColor", "FourColorActiveIndicatorOneColor", "getFourColorActiveIndicatorOneColor", "FourColorActiveIndicatorThreeColor", "getFourColorActiveIndicatorThreeColor", "FourColorActiveIndicatorTwoColor", "getFourColorActiveIndicatorTwoColor", "TrackColor", "getTrackColor", "TrackHeight", "getTrackHeight-D9Ej5fM", "TrackShape", "getTrackShape", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LinearProgressIndicatorTokens {
    public static final int $stable = 0;
    private static final float ActiveIndicatorHeight;
    private static final float TrackHeight;
    public static final androidx.compose.material3.tokens.LinearProgressIndicatorTokens INSTANCE = new androidx.compose.material3.tokens.LinearProgressIndicatorTokens();
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens ActiveIndicatorColor = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Primary;
    private static final androidx.compose.material3.tokens.ShapeKeyTokens ActiveShape = androidx.compose.material3.tokens.ShapeKeyTokens.CornerNone;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens FourColorActiveIndicatorFourColor = androidx.compose.material3.tokens.ColorSchemeKeyTokens.TertiaryContainer;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens FourColorActiveIndicatorOneColor = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Primary;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens FourColorActiveIndicatorThreeColor = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Tertiary;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens FourColorActiveIndicatorTwoColor = androidx.compose.material3.tokens.ColorSchemeKeyTokens.PrimaryContainer;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens TrackColor = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceVariant;
    private static final androidx.compose.material3.tokens.ShapeKeyTokens TrackShape = androidx.compose.material3.tokens.ShapeKeyTokens.CornerNone;

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getActiveIndicatorColor() {
        return ActiveIndicatorColor;
    }

    /* JADX INFO: renamed from: getActiveIndicatorHeight-D9Ej5fM, reason: not valid java name */
    public final float m2667getActiveIndicatorHeightD9Ej5fM() {
        return ActiveIndicatorHeight;
    }

    public final androidx.compose.material3.tokens.ShapeKeyTokens getActiveShape() {
        return ActiveShape;
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getFourColorActiveIndicatorFourColor() {
        return FourColorActiveIndicatorFourColor;
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getFourColorActiveIndicatorOneColor() {
        return FourColorActiveIndicatorOneColor;
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getFourColorActiveIndicatorThreeColor() {
        return FourColorActiveIndicatorThreeColor;
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getFourColorActiveIndicatorTwoColor() {
        return FourColorActiveIndicatorTwoColor;
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getTrackColor() {
        return TrackColor;
    }

    /* JADX INFO: renamed from: getTrackHeight-D9Ej5fM, reason: not valid java name */
    public final float m2668getTrackHeightD9Ej5fM() {
        return TrackHeight;
    }

    public final androidx.compose.material3.tokens.ShapeKeyTokens getTrackShape() {
        return TrackShape;
    }

    private LinearProgressIndicatorTokens() {
    }

    static {
        float f = (float) 4.0d;
        ActiveIndicatorHeight = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        TrackHeight = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
    }
}
