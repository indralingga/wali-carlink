package androidx.compose.material3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J%\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0092\u0001\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J%\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010 J%\u0010#\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010 R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\t\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\n\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\r\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u000f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, d2 = {"Landroidx/compose/material3/SelectableChipColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "(JJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "Landroidx/compose/runtime/State;", "enabled", "", "selected", "containerColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "copy", "copy-daRQuJA", "(JJJJJJJJJJJJJ)Landroidx/compose/material3/SelectableChipColors;", "equals", "other", "hashCode", "", "labelColor-WaAFU9c$material3_release", "(ZZ)J", "leadingIconContentColor", "leadingIconContentColor-WaAFU9c$material3_release", "trailingIconContentColor", "trailingIconContentColor-WaAFU9c$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectableChipColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long disabledContainerColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconColor;
    private final long disabledSelectedContainerColor;
    private final long disabledTrailingIconColor;
    private final long labelColor;
    private final long leadingIconColor;
    private final long selectedContainerColor;
    private final long selectedLabelColor;
    private final long selectedLeadingIconColor;
    private final long selectedTrailingIconColor;
    private final long trailingIconColor;

    public /* synthetic */ SelectableChipColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: labelColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1895labelColorWaAFU9c$material3_release(boolean enabled, boolean selected) {
        if (enabled) {
            return !selected ? this.labelColor : this.selectedLabelColor;
        }
        return this.disabledLabelColor;
    }

    /* JADX INFO: renamed from: leadingIconContentColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1896leadingIconContentColorWaAFU9c$material3_release(boolean enabled, boolean selected) {
        if (enabled) {
            return !selected ? this.leadingIconColor : this.selectedLeadingIconColor;
        }
        return this.disabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: trailingIconContentColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1897trailingIconContentColorWaAFU9c$material3_release(boolean enabled, boolean selected) {
        if (enabled) {
            return !selected ? this.trailingIconColor : this.selectedTrailingIconColor;
        }
        return this.disabledTrailingIconColor;
    }

    private SelectableChipColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.containerColor = j;
        this.labelColor = j2;
        this.leadingIconColor = j3;
        this.trailingIconColor = j4;
        this.disabledContainerColor = j5;
        this.disabledLabelColor = j6;
        this.disabledLeadingIconColor = j7;
        this.disabledTrailingIconColor = j8;
        this.selectedContainerColor = j9;
        this.disabledSelectedContainerColor = j10;
        this.selectedLabelColor = j11;
        this.selectedLeadingIconColor = j12;
        this.selectedTrailingIconColor = j13;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> containerColor$material3_release(boolean z, boolean z2, androidx.compose.runtime.Composer composer, int i) {
        long j;
        composer.startReplaceableGroup(-2126903408);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(containerColor)2570@121588L28:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2126903408, i, -1, "androidx.compose.material3.SelectableChipColors.containerColor (Chip.kt:2564)");
        }
        if (z) {
            j = !z2 ? this.containerColor : this.selectedContainerColor;
        } else {
            j = z2 ? this.disabledSelectedContainerColor : this.disabledContainerColor;
        }
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateRememberUpdatedState = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(androidx.compose.ui.graphics.Color.m3464boximpl(j), composer, 0);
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
        if (other == null || !(other instanceof androidx.compose.material3.SelectableChipColors)) {
            return false;
        }
        androidx.compose.material3.SelectableChipColors selectableChipColors = (androidx.compose.material3.SelectableChipColors) other;
        return androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.containerColor, selectableChipColors.containerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.labelColor, selectableChipColors.labelColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.leadingIconColor, selectableChipColors.leadingIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.trailingIconColor, selectableChipColors.trailingIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledContainerColor, selectableChipColors.disabledContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledLabelColor, selectableChipColors.disabledLabelColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledLeadingIconColor, selectableChipColors.disabledLeadingIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledTrailingIconColor, selectableChipColors.disabledTrailingIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedContainerColor, selectableChipColors.selectedContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledSelectedContainerColor, selectableChipColors.disabledSelectedContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedLabelColor, selectableChipColors.selectedLabelColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedLeadingIconColor, selectableChipColors.selectedLeadingIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedTrailingIconColor, selectableChipColors.selectedTrailingIconColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((((androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.containerColor) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.labelColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.leadingIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.trailingIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledLabelColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledLeadingIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledTrailingIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledSelectedContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedLabelColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedLeadingIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedTrailingIconColor);
    }

    /* JADX INFO: renamed from: copy-daRQuJA, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1894copydaRQuJA(long containerColor, long labelColor, long leadingIconColor, long trailingIconColor, long disabledContainerColor, long disabledLabelColor, long disabledLeadingIconColor, long disabledTrailingIconColor, long selectedContainerColor, long disabledSelectedContainerColor, long selectedLabelColor, long selectedLeadingIconColor, long selectedTrailingIconColor) {
        return new androidx.compose.material3.SelectableChipColors(containerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? containerColor : this.containerColor, labelColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? labelColor : this.labelColor, leadingIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? leadingIconColor : this.leadingIconColor, trailingIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? trailingIconColor : this.trailingIconColor, disabledContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledContainerColor : this.disabledContainerColor, disabledLabelColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledLabelColor : this.disabledLabelColor, disabledLeadingIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledLeadingIconColor : this.disabledLeadingIconColor, disabledTrailingIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledTrailingIconColor : this.disabledTrailingIconColor, selectedContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedContainerColor : this.selectedContainerColor, disabledSelectedContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledSelectedContainerColor : this.disabledSelectedContainerColor, selectedLabelColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedLabelColor : this.selectedLabelColor, selectedLeadingIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedLeadingIconColor : this.selectedLeadingIconColor, selectedTrailingIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedTrailingIconColor : this.selectedTrailingIconColor, null);
    }
}
