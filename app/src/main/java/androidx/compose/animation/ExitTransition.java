package androidx.compose.animation;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0087\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X \u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/ExitTransition;", "", "()V", "data", "Landroidx/compose/animation/TransitionData;", "getData$animation_release", "()Landroidx/compose/animation/TransitionData;", "equals", "", "other", "hashCode", "", "plus", "exit", "toString", "", "Companion", "Landroidx/compose/animation/ExitTransitionImpl;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ExitTransition {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.animation.ExitTransition.Companion INSTANCE = new androidx.compose.animation.ExitTransition.Companion(null);
    private static final androidx.compose.animation.ExitTransition KeepUntilTransitionsFinished;
    private static final androidx.compose.animation.ExitTransition None;

    public /* synthetic */ ExitTransition(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract androidx.compose.animation.TransitionData getData$animation_release();

    private ExitTransition() {
    }

    public final androidx.compose.animation.ExitTransition plus(androidx.compose.animation.ExitTransition exit) {
        androidx.compose.animation.Fade fade = getData$animation_release().getFade();
        if (fade == null) {
            fade = exit.getData$animation_release().getFade();
        }
        androidx.compose.animation.Fade fade2 = fade;
        androidx.compose.animation.Slide slide = getData$animation_release().getSlide();
        if (slide == null) {
            slide = exit.getData$animation_release().getSlide();
        }
        androidx.compose.animation.Slide slide2 = slide;
        androidx.compose.animation.ChangeSize changeSize = getData$animation_release().getChangeSize();
        if (changeSize == null) {
            changeSize = exit.getData$animation_release().getChangeSize();
        }
        androidx.compose.animation.ChangeSize changeSize2 = changeSize;
        androidx.compose.animation.Scale scale = getData$animation_release().getScale();
        if (scale == null) {
            scale = exit.getData$animation_release().getScale();
        }
        return new androidx.compose.animation.ExitTransitionImpl(new androidx.compose.animation.TransitionData(fade2, slide2, changeSize2, scale, getData$animation_release().getHold() || exit.getData$animation_release().getHold(), kotlin.collections.MapsKt.plus(getData$animation_release().getEffectsMap(), exit.getData$animation_release().getEffectsMap())));
    }

    public boolean equals(java.lang.Object other) {
        return (other instanceof androidx.compose.animation.ExitTransition) && kotlin.jvm.internal.Intrinsics.areEqual(((androidx.compose.animation.ExitTransition) other).getData$animation_release(), getData$animation_release());
    }

    public java.lang.String toString() {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this, None)) {
            return "ExitTransition.None";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this, KeepUntilTransitionsFinished)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        androidx.compose.animation.TransitionData data$animation_release = getData$animation_release();
        java.lang.StringBuilder sb = new java.lang.StringBuilder("ExitTransition: \nFade - ");
        androidx.compose.animation.Fade fade = data$animation_release.getFade();
        java.lang.StringBuilder sbAppend = sb.append(fade != null ? fade.toString() : null).append(",\nSlide - ");
        androidx.compose.animation.Slide slide = data$animation_release.getSlide();
        java.lang.StringBuilder sbAppend2 = sbAppend.append(slide != null ? slide.toString() : null).append(",\nShrink - ");
        androidx.compose.animation.ChangeSize changeSize = data$animation_release.getChangeSize();
        java.lang.StringBuilder sbAppend3 = sbAppend2.append(changeSize != null ? changeSize.toString() : null).append(",\nScale - ");
        androidx.compose.animation.Scale scale = data$animation_release.getScale();
        return sbAppend3.append(scale != null ? scale.toString() : null).append(",\nKeepUntilTransitionsFinished - ").append(data$animation_release.getHold()).toString();
    }

    public int hashCode() {
        return getData$animation_release().hashCode();
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/animation/ExitTransition$Companion;", "", "()V", "KeepUntilTransitionsFinished", "Landroidx/compose/animation/ExitTransition;", "getKeepUntilTransitionsFinished$animation_release", "()Landroidx/compose/animation/ExitTransition;", "None", "getNone", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final androidx.compose.animation.ExitTransition getNone() {
            return androidx.compose.animation.ExitTransition.None;
        }

        public final androidx.compose.animation.ExitTransition getKeepUntilTransitionsFinished$animation_release() {
            return androidx.compose.animation.ExitTransition.KeepUntilTransitionsFinished;
        }
    }

    static {
        androidx.compose.animation.Fade fade = null;
        androidx.compose.animation.Slide slide = null;
        androidx.compose.animation.ChangeSize changeSize = null;
        androidx.compose.animation.Scale scale = null;
        java.util.Map map = null;
        kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
        None = new androidx.compose.animation.ExitTransitionImpl(new androidx.compose.animation.TransitionData(fade, slide, changeSize, scale, false, map, 63, defaultConstructorMarker));
        KeepUntilTransitionsFinished = new androidx.compose.animation.ExitTransitionImpl(new androidx.compose.animation.TransitionData(fade, slide, changeSize, scale, true, map, 47, defaultConstructorMarker));
    }
}
