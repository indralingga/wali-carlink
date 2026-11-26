package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: BoxWithConstraints.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0004HÂ\u0003J\u0016\u0010\u0016\u001a\u00020\u0006HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\tJ'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0015\u0010#\u001a\u00020$*\u00020$2\u0006\u0010%\u001a\u00020&H\u0097\u0001J\r\u0010'\u001a\u00020$*\u00020$H\u0097\u0001R\u001c\u0010\u0005\u001a\u00020\u0006X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl;", "Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "Landroidx/compose/foundation/layout/BoxScope;", "density", "Landroidx/compose/ui/unit/Density;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/ui/unit/Density;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getConstraints-msEJaDk", "()J", "J", "maxHeight", "Landroidx/compose/ui/unit/Dp;", "getMaxHeight-D9Ej5fM", "()F", "maxWidth", "getMaxWidth-D9Ej5fM", "minHeight", "getMinHeight-D9Ej5fM", "minWidth", "getMinWidth-D9Ej5fM", "component1", "component2", "component2-msEJaDk", "copy", "copy-0kLqBqw", "(Landroidx/compose/ui/unit/Density;J)Landroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl;", "equals", "", "other", "", "hashCode", "", "toString", "", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment;", "matchParentSize", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BoxWithConstraintsScopeImpl implements androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.foundation.layout.BoxScope {
    private final /* synthetic */ androidx.compose.foundation.layout.BoxScopeInstance $$delegate_0;
    private final long constraints;
    private final androidx.compose.ui.unit.Density density;

    public /* synthetic */ BoxWithConstraintsScopeImpl(androidx.compose.ui.unit.Density density, long j, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(density, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final androidx.compose.ui.unit.Density getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: copy-0kLqBqw$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl m567copy0kLqBqw$default(androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl, androidx.compose.ui.unit.Density density, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            density = boxWithConstraintsScopeImpl.density;
        }
        if ((i & 2) != 0) {
            j = boxWithConstraintsScopeImpl.constraints;
        }
        return boxWithConstraintsScopeImpl.m569copy0kLqBqw(density, j);
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier modifier, androidx.compose.ui.Alignment alignment) {
        return this.$$delegate_0.align(modifier, alignment);
    }

    /* JADX INFO: renamed from: component2-msEJaDk, reason: not valid java name and from getter */
    public final long getConstraints() {
        return this.constraints;
    }

    /* JADX INFO: renamed from: copy-0kLqBqw, reason: not valid java name */
    public final androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl m569copy0kLqBqw(androidx.compose.ui.unit.Density density, long constraints) {
        return new androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl(density, constraints, null);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl)) {
            return false;
        }
        androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.density, boxWithConstraintsScopeImpl.density) && androidx.compose.ui.unit.Constraints.m5744equalsimpl0(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo562getConstraintsmsEJaDk() {
        return this.constraints;
    }

    public int hashCode() {
        return (this.density.hashCode() * 31) + androidx.compose.ui.unit.Constraints.m5754hashCodeimpl(this.constraints);
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public androidx.compose.ui.Modifier matchParentSize(androidx.compose.ui.Modifier modifier) {
        return this.$$delegate_0.matchParentSize(modifier);
    }

    public java.lang.String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((java.lang.Object) androidx.compose.ui.unit.Constraints.m5756toStringimpl(this.constraints)) + ')';
    }

    private BoxWithConstraintsScopeImpl(androidx.compose.ui.unit.Density density, long j) {
        this.density = density;
        this.constraints = j;
        this.$$delegate_0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM */
    public float mo566getMinWidthD9Ej5fM() {
        return this.density.mo374toDpu2uoSUM(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(mo562getConstraintsmsEJaDk()));
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM */
    public float mo564getMaxWidthD9Ej5fM() {
        return androidx.compose.ui.unit.Constraints.m5747getHasBoundedWidthimpl(mo562getConstraintsmsEJaDk()) ? this.density.mo374toDpu2uoSUM(androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(mo562getConstraintsmsEJaDk())) : androidx.compose.ui.unit.Dp.INSTANCE.m5814getInfinityD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM */
    public float mo565getMinHeightD9Ej5fM() {
        return this.density.mo374toDpu2uoSUM(androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(mo562getConstraintsmsEJaDk()));
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM */
    public float mo563getMaxHeightD9Ej5fM() {
        return androidx.compose.ui.unit.Constraints.m5746getHasBoundedHeightimpl(mo562getConstraintsmsEJaDk()) ? this.density.mo374toDpu2uoSUM(androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(mo562getConstraintsmsEJaDk())) : androidx.compose.ui.unit.Dp.INSTANCE.m5814getInfinityD9Ej5fM();
    }
}
