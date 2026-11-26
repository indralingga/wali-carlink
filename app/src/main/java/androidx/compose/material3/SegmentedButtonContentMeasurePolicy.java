package androidx.compose.material3;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/SegmentedButtonContentMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "animatable", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "getAnimatable", "()Landroidx/compose/animation/core/Animatable;", "setAnimatable", "(Landroidx/compose/animation/core/Animatable;)V", "initialOffset", "Ljava/lang/Integer;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SegmentedButtonContentMeasurePolicy implements androidx.compose.ui.layout.MultiContentMeasurePolicy {
    public static final int $stable = 0;
    private androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> animatable;
    private java.lang.Integer initialOffset;
    private final kotlinx.coroutines.CoroutineScope scope;

    public final androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> getAnimatable() {
        return this.animatable;
    }

    public final kotlinx.coroutines.CoroutineScope getScope() {
        return this.scope;
    }

    public final void setAnimatable(androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> animatable) {
        this.animatable = animatable;
    }

    public SegmentedButtonContentMeasurePolicy(kotlinx.coroutines.CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo1710measure3p2s80s(final androidx.compose.ui.layout.MeasureScope measureScope, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.Measurable>> list, long j) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.util.List<? extends androidx.compose.ui.layout.Measurable> list2 = list.get(0);
        int i = 1;
        java.util.List<? extends androidx.compose.ui.layout.Measurable> list3 = list.get(1);
        java.util.ArrayList arrayList = new java.util.ArrayList(list2.size());
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(list2.get(i2).mo4744measureBRTryo0(j));
        }
        final java.util.ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            obj = arrayList2.get(0);
            int width = ((androidx.compose.ui.layout.Placeable) obj).getWidth();
            int lastIndex = kotlin.collections.CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex) {
                int i3 = 1;
                while (true) {
                    java.lang.Object obj4 = arrayList2.get(i3);
                    int width2 = ((androidx.compose.ui.layout.Placeable) obj4).getWidth();
                    if (width < width2) {
                        obj = obj4;
                        width = width2;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            obj = null;
        }
        androidx.compose.ui.layout.Placeable placeable = (androidx.compose.ui.layout.Placeable) obj;
        int width3 = placeable != null ? placeable.getWidth() : 0;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(list3.size());
        int size2 = list3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            arrayList3.add(list3.get(i4).mo4744measureBRTryo0(j));
        }
        final java.util.ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            obj2 = arrayList4.get(0);
            int width4 = ((androidx.compose.ui.layout.Placeable) obj2).getWidth();
            int lastIndex2 = kotlin.collections.CollectionsKt.getLastIndex(arrayList4);
            if (1 <= lastIndex2) {
                int i5 = 1;
                while (true) {
                    java.lang.Object obj5 = arrayList4.get(i5);
                    int width5 = ((androidx.compose.ui.layout.Placeable) obj5).getWidth();
                    if (width4 < width5) {
                        obj2 = obj5;
                        width4 = width5;
                    }
                    if (i5 == lastIndex2) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            obj2 = null;
        }
        androidx.compose.ui.layout.Placeable placeable2 = (androidx.compose.ui.layout.Placeable) obj2;
        java.lang.Integer numValueOf = placeable2 != null ? java.lang.Integer.valueOf(placeable2.getWidth()) : null;
        if (!arrayList4.isEmpty()) {
            obj3 = arrayList4.get(0);
            int height = ((androidx.compose.ui.layout.Placeable) obj3).getHeight();
            int lastIndex3 = kotlin.collections.CollectionsKt.getLastIndex(arrayList4);
            if (1 <= lastIndex3) {
                while (true) {
                    java.lang.Object obj6 = arrayList4.get(i);
                    int height2 = ((androidx.compose.ui.layout.Placeable) obj6).getHeight();
                    if (height < height2) {
                        obj3 = obj6;
                        height = height2;
                    }
                    if (i == lastIndex3) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            obj3 = null;
        }
        androidx.compose.ui.layout.Placeable placeable3 = (androidx.compose.ui.layout.Placeable) obj3;
        int height3 = placeable3 != null ? placeable3.getHeight() : 0;
        int iMax = java.lang.Math.max(measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.m1889getIconSizeD9Ej5fM()), width3) + measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SegmentedButtonKt.IconSpacing) + (numValueOf != null ? numValueOf.intValue() : 0);
        int i6 = width3 == 0 ? (-(measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.m1889getIconSizeD9Ej5fM()) + measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SegmentedButtonKt.IconSpacing))) / 2 : 0;
        if (this.initialOffset == null) {
            this.initialOffset = java.lang.Integer.valueOf(i6);
        } else {
            androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> animatable = this.animatable;
            if (animatable == null) {
                java.lang.Integer num = this.initialOffset;
                kotlin.jvm.internal.Intrinsics.checkNotNull(num);
                animatable = new androidx.compose.animation.core.Animatable<>(num, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), null, null, 12, null);
                this.animatable = animatable;
            }
            if (animatable.getTargetValue().intValue() != i6) {
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$1(animatable, i6, null), 3, null);
            }
        }
        final int i7 = i6;
        final int i8 = height3;
        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, iMax, height3, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                java.util.List<androidx.compose.ui.layout.Placeable> list4 = arrayList2;
                int i9 = i8;
                int size3 = list4.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    androidx.compose.ui.layout.Placeable placeable4 = list4.get(i10);
                    androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeable4, 0, (i9 - placeable4.getHeight()) / 2, 0.0f, 4, null);
                }
                int i11 = measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SegmentedButtonDefaults.INSTANCE.m1889getIconSizeD9Ej5fM()) + measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SegmentedButtonKt.IconSpacing);
                androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> animatable2 = this.getAnimatable();
                int iIntValue = i11 + (animatable2 != null ? animatable2.getValue().intValue() : i7);
                java.util.List<androidx.compose.ui.layout.Placeable> list5 = arrayList4;
                int i12 = i8;
                int size4 = list5.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    androidx.compose.ui.layout.Placeable placeable5 = list5.get(i13);
                    androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeable5, iIntValue, (i12 - placeable5.getHeight()) / 2, 0.0f, 4, null);
                }
            }
        }, 4, null);
    }
}
