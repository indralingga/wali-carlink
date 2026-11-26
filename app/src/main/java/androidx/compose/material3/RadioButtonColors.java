package androidx.compose.material3;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/RadioButtonColors;", "", "selectedColor", "Landroidx/compose/ui/graphics/Color;", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledSelectedColor-0d7_KjU", "()J", "J", "getDisabledUnselectedColor-0d7_KjU", "getSelectedColor-0d7_KjU", "getUnselectedColor-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Landroidx/compose/material3/RadioButtonColors;", "equals", "", "other", "hashCode", "", "radioColor", "Landroidx/compose/runtime/State;", "enabled", "selected", "radioColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RadioButtonColors {
    public static final int $stable = 0;
    private final long disabledSelectedColor;
    private final long disabledUnselectedColor;
    private final long selectedColor;
    private final long unselectedColor;

    public /* synthetic */ RadioButtonColors(long j, long j2, long j3, long j4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }

    /* JADX INFO: renamed from: getDisabledSelectedColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledSelectedColor() {
        return this.disabledSelectedColor;
    }

    /* JADX INFO: renamed from: getDisabledUnselectedColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledUnselectedColor() {
        return this.disabledUnselectedColor;
    }

    /* JADX INFO: renamed from: getSelectedColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedColor() {
        return this.selectedColor;
    }

    /* JADX INFO: renamed from: getUnselectedColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getUnselectedColor() {
        return this.unselectedColor;
    }

    private RadioButtonColors(long j, long j2, long j3, long j4) {
        this.selectedColor = j;
        this.unselectedColor = j2;
        this.disabledSelectedColor = j3;
        this.disabledUnselectedColor = j4;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> radioColor$material3_release(boolean z, boolean z2, androidx.compose.runtime.Composer composer, int i) {
        long j;
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateRememberUpdatedState;
        composer.startReplaceableGroup(-1840145292);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(radioColor):RadioButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1840145292, i, -1, "androidx.compose.material3.RadioButtonColors.radioColor (RadioButton.kt:224)");
        }
        if (z && z2) {
            j = this.selectedColor;
        } else if (!z || z2) {
            j = (z || !z2) ? this.disabledUnselectedColor : this.disabledSelectedColor;
        } else {
            j = this.unselectedColor;
        }
        long j2 = j;
        if (z) {
            composer.startReplaceableGroup(-1943768162);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "235@10088L75");
            stateRememberUpdatedState = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(j2, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 48, 12);
            composer.endReplaceableGroup();
        } else {
            composer.startReplaceableGroup(-1943768057);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "237@10193L28");
            stateRememberUpdatedState = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(androidx.compose.ui.graphics.Color.m3464boximpl(j2), composer, 0);
            composer.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateRememberUpdatedState;
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof androidx.compose.material3.RadioButtonColors)) {
            return false;
        }
        androidx.compose.material3.RadioButtonColors radioButtonColors = (androidx.compose.material3.RadioButtonColors) other;
        return androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedColor, radioButtonColors.selectedColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.unselectedColor, radioButtonColors.unselectedColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledSelectedColor, radioButtonColors.disabledSelectedColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledUnselectedColor, radioButtonColors.disabledUnselectedColor);
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedColor) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.unselectedColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledSelectedColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledUnselectedColor);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final androidx.compose.material3.RadioButtonColors m1831copyjRlVdoo(long selectedColor, long unselectedColor, long disabledSelectedColor, long disabledUnselectedColor) {
        return new androidx.compose.material3.RadioButtonColors(selectedColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedColor : this.selectedColor, unselectedColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? unselectedColor : this.unselectedColor, disabledSelectedColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledSelectedColor : this.disabledSelectedColor, disabledUnselectedColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledUnselectedColor : this.disabledUnselectedColor, null);
    }
}
