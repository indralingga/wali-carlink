package androidx.compose.material3;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001aH\u0001¢\u0006\u0004\b%\u0010#R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00038@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\fR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0015\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/material3/NavigationRailItemColors;", "", "selectedIconColor", "Landroidx/compose/ui/graphics/Color;", "selectedTextColor", "selectedIndicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledIconColor-0d7_KjU", "()J", "J", "getDisabledTextColor-0d7_KjU", "indicatorColor", "getIndicatorColor-0d7_KjU$material3_release", "getSelectedIconColor-0d7_KjU", "getSelectedIndicatorColor-0d7_KjU", "getSelectedTextColor-0d7_KjU", "getUnselectedIconColor-0d7_KjU", "getUnselectedTextColor-0d7_KjU", "copy", "copy-4JmcsL4", "(JJJJJJJ)Landroidx/compose/material3/NavigationRailItemColors;", "equals", "", "other", "hashCode", "", "iconColor", "Landroidx/compose/runtime/State;", "selected", "enabled", "iconColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "textColor", "textColor$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigationRailItemColors {
    public static final int $stable = 0;
    private final long disabledIconColor;
    private final long disabledTextColor;
    private final long selectedIconColor;
    private final long selectedIndicatorColor;
    private final long selectedTextColor;
    private final long unselectedIconColor;
    private final long unselectedTextColor;

    public /* synthetic */ NavigationRailItemColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7);
    }

    /* JADX INFO: renamed from: getDisabledIconColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledIconColor() {
        return this.disabledIconColor;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledTextColor() {
        return this.disabledTextColor;
    }

    /* JADX INFO: renamed from: getIndicatorColor-0d7_KjU$material3_release, reason: not valid java name and from getter */
    public final long getSelectedIndicatorColor() {
        return this.selectedIndicatorColor;
    }

    /* JADX INFO: renamed from: getSelectedIconColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedIconColor() {
        return this.selectedIconColor;
    }

    /* JADX INFO: renamed from: getSelectedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1779getSelectedIndicatorColor0d7_KjU() {
        return this.selectedIndicatorColor;
    }

    /* JADX INFO: renamed from: getSelectedTextColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedTextColor() {
        return this.selectedTextColor;
    }

    /* JADX INFO: renamed from: getUnselectedIconColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getUnselectedIconColor() {
        return this.unselectedIconColor;
    }

    /* JADX INFO: renamed from: getUnselectedTextColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    private NavigationRailItemColors(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.selectedIconColor = j;
        this.selectedTextColor = j2;
        this.selectedIndicatorColor = j3;
        this.unselectedIconColor = j4;
        this.unselectedTextColor = j5;
        this.disabledIconColor = j6;
        this.disabledTextColor = j7;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> iconColor$material3_release(boolean z, boolean z2, androidx.compose.runtime.Composer composer, int i) {
        long j;
        composer.startReplaceableGroup(2131995553);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(iconColor)P(1)424@19150L132:NavigationRail.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2131995553, i, -1, "androidx.compose.material3.NavigationRailItemColors.iconColor (NavigationRail.kt:418)");
        }
        if (z2) {
            j = z ? this.selectedIconColor : this.unselectedIconColor;
        } else {
            j = this.disabledIconColor;
        }
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateM165animateColorAsStateeuL9pac = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(j, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composer, 48, 12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateM165animateColorAsStateeuL9pac;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> textColor$material3_release(boolean z, boolean z2, androidx.compose.runtime.Composer composer, int i) {
        long j;
        composer.startReplaceableGroup(-758555563);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(textColor)P(1)443@19780L132:NavigationRail.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-758555563, i, -1, "androidx.compose.material3.NavigationRailItemColors.textColor (NavigationRail.kt:437)");
        }
        if (z2) {
            j = z ? this.selectedTextColor : this.unselectedTextColor;
        } else {
            j = this.disabledTextColor;
        }
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateM165animateColorAsStateeuL9pac = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(j, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composer, 48, 12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateM165animateColorAsStateeuL9pac;
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof androidx.compose.material3.NavigationRailItemColors)) {
            return false;
        }
        androidx.compose.material3.NavigationRailItemColors navigationRailItemColors = (androidx.compose.material3.NavigationRailItemColors) other;
        return androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedIconColor, navigationRailItemColors.selectedIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.unselectedIconColor, navigationRailItemColors.unselectedIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedTextColor, navigationRailItemColors.selectedTextColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.unselectedTextColor, navigationRailItemColors.unselectedTextColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedIndicatorColor, navigationRailItemColors.selectedIndicatorColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledIconColor, navigationRailItemColors.disabledIconColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledTextColor, navigationRailItemColors.disabledTextColor);
    }

    public int hashCode() {
        return (((((((((((androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedIconColor) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.unselectedIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedTextColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.unselectedTextColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedIndicatorColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledIconColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledTextColor);
    }

    /* JADX INFO: renamed from: copy-4JmcsL4, reason: not valid java name */
    public final androidx.compose.material3.NavigationRailItemColors m1774copy4JmcsL4(long selectedIconColor, long selectedTextColor, long selectedIndicatorColor, long unselectedIconColor, long unselectedTextColor, long disabledIconColor, long disabledTextColor) {
        return new androidx.compose.material3.NavigationRailItemColors(selectedIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedIconColor : this.selectedIconColor, selectedTextColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedTextColor : this.selectedTextColor, selectedIndicatorColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedIndicatorColor : this.selectedIndicatorColor, unselectedIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? unselectedIconColor : this.unselectedIconColor, unselectedTextColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? unselectedTextColor : this.unselectedTextColor, disabledIconColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledIconColor : this.disabledIconColor, disabledTextColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledTextColor : this.disabledTextColor, null);
    }
}
