package androidx.compose.material3;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ8\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\n2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010H\u0002J<\u0010\u0011\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\n2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010H\u0002J\"\u0010\u0014\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\"\u0010\u0015\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016J,\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001e\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\"\u0010\u001f\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/material3/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "singleLine", "", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "intrinsicWidth", "", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "intrinsicMeasurer", "Lkotlin/Function2;", "intrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "width", "maxIntrinsicHeight", "maxIntrinsicWidth", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TextFieldMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final float animationProgress;
    private final androidx.compose.foundation.layout.PaddingValues paddingValues;
    private final boolean singleLine;

    public TextFieldMeasurePolicy(boolean z, float f, androidx.compose.foundation.layout.PaddingValues paddingValues) {
        this.singleLine = z;
        this.animationProgress = f;
        this.paddingValues = paddingValues;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo98measure3p2s80s(final androidx.compose.ui.layout.MeasureScope measureScope, java.util.List<? extends androidx.compose.ui.layout.Measurable> list, long j) {
        androidx.compose.ui.layout.Measurable measurable;
        androidx.compose.ui.layout.Measurable measurable2;
        androidx.compose.ui.layout.Measurable measurable3;
        androidx.compose.ui.layout.Measurable measurable4;
        androidx.compose.ui.layout.Measurable measurable5;
        androidx.compose.ui.layout.Measurable measurable6;
        androidx.compose.ui.layout.Measurable measurable7;
        java.util.List<? extends androidx.compose.ui.layout.Measurable> list2 = list;
        final int i = measureScope.mo371roundToPx0680j_4(this.paddingValues.getTop());
        int i2 = measureScope.mo371roundToPx0680j_4(this.paddingValues.getBottom());
        long jM5742copyZbe2FdA$default = androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                measurable = null;
                break;
            }
            measurable = list2.get(i3);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable), androidx.compose.material3.TextFieldImplKt.LeadingId)) {
                break;
            }
            i3++;
        }
        androidx.compose.ui.layout.Measurable measurable8 = measurable;
        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable8 != null ? measurable8.mo4744measureBRTryo0(jM5742copyZbe2FdA$default) : null;
        int iWidthOrZero = androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo0);
        int iMax = java.lang.Math.max(0, androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo0));
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                measurable2 = null;
                break;
            }
            measurable2 = list2.get(i4);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable2), androidx.compose.material3.TextFieldImplKt.TrailingId)) {
                break;
            }
            i4++;
        }
        androidx.compose.ui.layout.Measurable measurable9 = measurable2;
        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo1 = measurable9 != null ? measurable9.mo4744measureBRTryo0(androidx.compose.ui.unit.ConstraintsKt.m5768offsetNN6EwU$default(jM5742copyZbe2FdA$default, -iWidthOrZero, 0, 2, null)) : null;
        int iWidthOrZero2 = iWidthOrZero + androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo1);
        int iMax2 = java.lang.Math.max(iMax, androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo1));
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                measurable3 = null;
                break;
            }
            measurable3 = list2.get(i5);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable3), androidx.compose.material3.TextFieldImplKt.PrefixId)) {
                break;
            }
            i5++;
        }
        androidx.compose.ui.layout.Measurable measurable10 = measurable3;
        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo2 = measurable10 != null ? measurable10.mo4744measureBRTryo0(androidx.compose.ui.unit.ConstraintsKt.m5768offsetNN6EwU$default(jM5742copyZbe2FdA$default, -iWidthOrZero2, 0, 2, null)) : null;
        int iWidthOrZero3 = iWidthOrZero2 + androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo2);
        int iMax3 = java.lang.Math.max(iMax2, androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo2));
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                measurable4 = null;
                break;
            }
            measurable4 = list2.get(i6);
            int i7 = size4;
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable4), androidx.compose.material3.TextFieldImplKt.SuffixId)) {
                break;
            }
            i6++;
            size4 = i7;
        }
        androidx.compose.ui.layout.Measurable measurable11 = measurable4;
        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo3 = measurable11 != null ? measurable11.mo4744measureBRTryo0(androidx.compose.ui.unit.ConstraintsKt.m5768offsetNN6EwU$default(jM5742copyZbe2FdA$default, -iWidthOrZero3, 0, 2, null)) : null;
        int iWidthOrZero4 = iWidthOrZero3 + androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo3);
        int iMax4 = java.lang.Math.max(iMax3, androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo3));
        int i8 = -iWidthOrZero4;
        long jM5767offsetNN6EwU = androidx.compose.ui.unit.ConstraintsKt.m5767offsetNN6EwU(jM5742copyZbe2FdA$default, i8, -i2);
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                measurable5 = null;
                break;
            }
            androidx.compose.ui.layout.Measurable measurable12 = list2.get(i9);
            int i10 = size5;
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable12), androidx.compose.material3.TextFieldImplKt.LabelId)) {
                measurable5 = measurable12;
                break;
            }
            i9++;
            size5 = i10;
        }
        androidx.compose.ui.layout.Measurable measurable13 = measurable5;
        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo4 = measurable13 != null ? measurable13.mo4744measureBRTryo0(jM5767offsetNN6EwU) : null;
        int size6 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size6) {
                measurable6 = null;
                break;
            }
            measurable6 = list2.get(i11);
            int i12 = size6;
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable6), androidx.compose.material3.TextFieldImplKt.SupportingId)) {
                break;
            }
            i11++;
            size6 = i12;
        }
        androidx.compose.ui.layout.Measurable measurable14 = measurable6;
        int iMinIntrinsicHeight = measurable14 != null ? measurable14.minIntrinsicHeight(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j)) : 0;
        int iHeightOrZero = androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo4) + i;
        long jM5767offsetNN6EwU2 = androidx.compose.ui.unit.ConstraintsKt.m5767offsetNN6EwU(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, 0, 0, 0, 0, 11, null), i8, ((-iHeightOrZero) - i2) - iMinIntrinsicHeight);
        int size7 = list.size();
        int i13 = 0;
        while (i13 < size7) {
            int i14 = size7;
            androidx.compose.ui.layout.Measurable measurable15 = list2.get(i13);
            int i15 = i13;
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable15), androidx.compose.material3.TextFieldImplKt.TextFieldId)) {
                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo5 = measurable15.mo4744measureBRTryo0(jM5767offsetNN6EwU2);
                long jM5742copyZbe2FdA$default2 = androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(jM5767offsetNN6EwU2, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size8) {
                        measurable7 = null;
                        break;
                    }
                    measurable7 = list2.get(i16);
                    int i17 = size8;
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable7), androidx.compose.material3.TextFieldImplKt.PlaceholderId)) {
                        break;
                    }
                    i16++;
                    list2 = list;
                    size8 = i17;
                }
                androidx.compose.ui.layout.Measurable measurable16 = measurable7;
                androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo6 = measurable16 != null ? measurable16.mo4744measureBRTryo0(jM5742copyZbe2FdA$default2) : null;
                int iMax5 = java.lang.Math.max(iMax4, java.lang.Math.max(androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo5), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo6)) + iHeightOrZero + i2);
                final int iM2187calculateWidthyeHjK3Y = androidx.compose.material3.TextFieldKt.m2187calculateWidthyeHjK3Y(androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo0), androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo1), androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo2), androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo3), placeableMo4744measureBRTryo5.getWidth(), androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo4), androidx.compose.material3.TextFieldImplKt.widthOrZero(placeableMo4744measureBRTryo6), j);
                androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo7 = measurable14 != null ? measurable14.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(androidx.compose.ui.unit.ConstraintsKt.m5768offsetNN6EwU$default(jM5742copyZbe2FdA$default, 0, -iMax5, 1, null), 0, iM2187calculateWidthyeHjK3Y, 0, 0, 9, null)) : null;
                int iHeightOrZero2 = androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo7);
                final int iM2186calculateHeightmKXJcVc = androidx.compose.material3.TextFieldKt.m2186calculateHeightmKXJcVc(placeableMo4744measureBRTryo5.getHeight(), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo4), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo0), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo1), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo2), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo3), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo6), androidx.compose.material3.TextFieldImplKt.heightOrZero(placeableMo4744measureBRTryo7), this.animationProgress, j, measureScope.getDensity(), this.paddingValues);
                int i18 = iM2186calculateHeightmKXJcVc - iHeightOrZero2;
                int size9 = list.size();
                for (int i19 = 0; i19 < size9; i19++) {
                    androidx.compose.ui.layout.Measurable measurable17 = list.get(i19);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable17), androidx.compose.material3.TextFieldImplKt.ContainerId)) {
                        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo8 = measurable17.mo4744measureBRTryo0(androidx.compose.ui.unit.ConstraintsKt.Constraints(iM2187calculateWidthyeHjK3Y != Integer.MAX_VALUE ? iM2187calculateWidthyeHjK3Y : 0, iM2187calculateWidthyeHjK3Y, i18 != Integer.MAX_VALUE ? i18 : 0, i18));
                        final androidx.compose.ui.layout.Placeable placeable = placeableMo4744measureBRTryo4;
                        final androidx.compose.ui.layout.Placeable placeable2 = placeableMo4744measureBRTryo6;
                        final androidx.compose.ui.layout.Placeable placeable3 = placeableMo4744measureBRTryo1;
                        final androidx.compose.ui.layout.Placeable placeable4 = placeableMo4744measureBRTryo3;
                        final androidx.compose.ui.layout.Placeable placeable5 = placeableMo4744measureBRTryo7;
                        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, iM2187calculateWidthyeHjK3Y, iM2186calculateHeightmKXJcVc, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$measure$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                androidx.compose.ui.layout.Placeable placeable6 = placeable;
                                if (placeable6 == null) {
                                    androidx.compose.material3.TextFieldKt.placeWithoutLabel(placementScope, iM2187calculateWidthyeHjK3Y, iM2186calculateHeightmKXJcVc, placeableMo4744measureBRTryo5, placeable2, placeableMo4744measureBRTryo0, placeable3, placeableMo4744measureBRTryo2, placeable4, placeableMo4744measureBRTryo8, placeable5, this.singleLine, measureScope.getDensity(), this.paddingValues);
                                    return;
                                }
                                int i20 = iM2187calculateWidthyeHjK3Y;
                                int i21 = iM2186calculateHeightmKXJcVc;
                                androidx.compose.ui.layout.Placeable placeable7 = placeableMo4744measureBRTryo5;
                                androidx.compose.ui.layout.Placeable placeable8 = placeable2;
                                androidx.compose.ui.layout.Placeable placeable9 = placeableMo4744measureBRTryo0;
                                androidx.compose.ui.layout.Placeable placeable10 = placeable3;
                                androidx.compose.ui.layout.Placeable placeable11 = placeableMo4744measureBRTryo2;
                                androidx.compose.ui.layout.Placeable placeable12 = placeable4;
                                androidx.compose.ui.layout.Placeable placeable13 = placeableMo4744measureBRTryo8;
                                androidx.compose.ui.layout.Placeable placeable14 = placeable5;
                                boolean z = this.singleLine;
                                int i22 = i;
                                androidx.compose.material3.TextFieldKt.placeWithLabel(placementScope, i20, i21, placeable7, placeable6, placeable8, placeable9, placeable10, placeable11, placeable12, placeable13, placeable14, z, i22, placeable.getHeight() + i22, this.animationProgress, measureScope.getDensity());
                            }
                        }, 4, null);
                    }
                }
                throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i13 = i15 + 1;
            size7 = i14;
            list2 = list;
        }
        throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new kotlin.jvm.functions.Function2<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicHeight.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, java.lang.Integer num) {
                return invoke(intrinsicMeasurable, num.intValue());
            }

            public final java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return java.lang.Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new kotlin.jvm.functions.Function2<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicHeight.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, java.lang.Integer num) {
                return invoke(intrinsicMeasurable, num.intValue());
            }

            public final java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return java.lang.Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> list, int i) {
        return intrinsicWidth(list, i, new kotlin.jvm.functions.Function2<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy.maxIntrinsicWidth.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, java.lang.Integer num) {
                return invoke(intrinsicMeasurable, num.intValue());
            }

            public final java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return java.lang.Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> list, int i) {
        return intrinsicWidth(list, i, new kotlin.jvm.functions.Function2<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy.minIntrinsicWidth.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, java.lang.Integer num) {
                return invoke(intrinsicMeasurable, num.intValue());
            }

            public final java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return java.lang.Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i2));
            }
        });
    }

    private final int intrinsicWidth(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> measurables, int height, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> intrinsicMeasurer) {
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable2;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable3;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable4;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable5;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable6;
        int size = measurables.size();
        for (int i = 0; i < size; i++) {
            androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable7 = measurables.get(i);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable7), androidx.compose.material3.TextFieldImplKt.TextFieldId)) {
                int iIntValue = intrinsicMeasurer.invoke(intrinsicMeasurable7, java.lang.Integer.valueOf(height)).intValue();
                int size2 = measurables.size();
                int i2 = 0;
                while (true) {
                    intrinsicMeasurable = null;
                    if (i2 >= size2) {
                        intrinsicMeasurable2 = null;
                        break;
                    }
                    intrinsicMeasurable2 = measurables.get(i2);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable2), androidx.compose.material3.TextFieldImplKt.LabelId)) {
                        break;
                    }
                    i2++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable2;
                int iIntValue2 = intrinsicMeasurable8 != null ? intrinsicMeasurer.invoke(intrinsicMeasurable8, java.lang.Integer.valueOf(height)).intValue() : 0;
                int size3 = measurables.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        intrinsicMeasurable3 = null;
                        break;
                    }
                    intrinsicMeasurable3 = measurables.get(i3);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable3), androidx.compose.material3.TextFieldImplKt.TrailingId)) {
                        break;
                    }
                    i3++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable9 = intrinsicMeasurable3;
                int iIntValue3 = intrinsicMeasurable9 != null ? intrinsicMeasurer.invoke(intrinsicMeasurable9, java.lang.Integer.valueOf(height)).intValue() : 0;
                int size4 = measurables.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        intrinsicMeasurable4 = null;
                        break;
                    }
                    intrinsicMeasurable4 = measurables.get(i4);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable4), androidx.compose.material3.TextFieldImplKt.PrefixId)) {
                        break;
                    }
                    i4++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable4;
                int iIntValue4 = intrinsicMeasurable10 != null ? intrinsicMeasurer.invoke(intrinsicMeasurable10, java.lang.Integer.valueOf(height)).intValue() : 0;
                int size5 = measurables.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size5) {
                        intrinsicMeasurable5 = null;
                        break;
                    }
                    intrinsicMeasurable5 = measurables.get(i5);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable5), androidx.compose.material3.TextFieldImplKt.SuffixId)) {
                        break;
                    }
                    i5++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable11 = intrinsicMeasurable5;
                int iIntValue5 = intrinsicMeasurable11 != null ? intrinsicMeasurer.invoke(intrinsicMeasurable11, java.lang.Integer.valueOf(height)).intValue() : 0;
                int size6 = measurables.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        intrinsicMeasurable6 = null;
                        break;
                    }
                    intrinsicMeasurable6 = measurables.get(i6);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable6), androidx.compose.material3.TextFieldImplKt.LeadingId)) {
                        break;
                    }
                    i6++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable12 = intrinsicMeasurable6;
                int iIntValue6 = intrinsicMeasurable12 != null ? intrinsicMeasurer.invoke(intrinsicMeasurable12, java.lang.Integer.valueOf(height)).intValue() : 0;
                int size7 = measurables.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable13 = measurables.get(i7);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable13), androidx.compose.material3.TextFieldImplKt.PlaceholderId)) {
                        intrinsicMeasurable = intrinsicMeasurable13;
                        break;
                    }
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable14 = intrinsicMeasurable;
                return androidx.compose.material3.TextFieldKt.m2187calculateWidthyeHjK3Y(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, intrinsicMeasurable14 != null ? intrinsicMeasurer.invoke(intrinsicMeasurable14, java.lang.Integer.valueOf(height)).intValue() : 0, androidx.compose.material3.TextFieldImplKt.getZeroConstraints());
            }
        }
        throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final int intrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> list, int i, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> function2) {
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable;
        int iSubstractConstraintSafely;
        int iIntValue;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable2;
        int iIntValue2;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable3;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable4;
        int i2;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable5;
        int iIntValue3;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable6;
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable7;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                intrinsicMeasurable = null;
                break;
            }
            intrinsicMeasurable = list.get(i3);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable), androidx.compose.material3.TextFieldImplKt.LeadingId)) {
                break;
            }
            i3++;
        }
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable;
        if (intrinsicMeasurable8 != null) {
            iSubstractConstraintSafely = androidx.compose.material3.TextFieldKt.substractConstraintSafely(i, intrinsicMeasurable8.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = function2.invoke(intrinsicMeasurable8, java.lang.Integer.valueOf(i)).intValue();
        } else {
            iSubstractConstraintSafely = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                intrinsicMeasurable2 = null;
                break;
            }
            intrinsicMeasurable2 = list.get(i4);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable2), androidx.compose.material3.TextFieldImplKt.TrailingId)) {
                break;
            }
            i4++;
        }
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable9 = intrinsicMeasurable2;
        if (intrinsicMeasurable9 != null) {
            iSubstractConstraintSafely = androidx.compose.material3.TextFieldKt.substractConstraintSafely(iSubstractConstraintSafely, intrinsicMeasurable9.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(intrinsicMeasurable9, java.lang.Integer.valueOf(i)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                intrinsicMeasurable3 = null;
                break;
            }
            intrinsicMeasurable3 = list.get(i5);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable3), androidx.compose.material3.TextFieldImplKt.LabelId)) {
                break;
            }
            i5++;
        }
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable3;
        int iIntValue4 = intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, java.lang.Integer.valueOf(iSubstractConstraintSafely)).intValue() : 0;
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                intrinsicMeasurable4 = null;
                break;
            }
            intrinsicMeasurable4 = list.get(i6);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable4), androidx.compose.material3.TextFieldImplKt.PrefixId)) {
                break;
            }
            i6++;
        }
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable11 = intrinsicMeasurable4;
        if (intrinsicMeasurable11 != null) {
            int iIntValue5 = function2.invoke(intrinsicMeasurable11, java.lang.Integer.valueOf(iSubstractConstraintSafely)).intValue();
            iSubstractConstraintSafely = androidx.compose.material3.TextFieldKt.substractConstraintSafely(iSubstractConstraintSafely, intrinsicMeasurable11.maxIntrinsicWidth(Integer.MAX_VALUE));
            i2 = iIntValue5;
        } else {
            i2 = 0;
        }
        int size5 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size5) {
                intrinsicMeasurable5 = null;
                break;
            }
            intrinsicMeasurable5 = list.get(i7);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable5), androidx.compose.material3.TextFieldImplKt.SuffixId)) {
                break;
            }
            i7++;
        }
        androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable12 = intrinsicMeasurable5;
        if (intrinsicMeasurable12 != null) {
            iIntValue3 = function2.invoke(intrinsicMeasurable12, java.lang.Integer.valueOf(iSubstractConstraintSafely)).intValue();
            iSubstractConstraintSafely = androidx.compose.material3.TextFieldKt.substractConstraintSafely(iSubstractConstraintSafely, intrinsicMeasurable12.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size6 = list.size();
        for (int i8 = 0; i8 < size6; i8++) {
            androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable13 = list.get(i8);
            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable13), androidx.compose.material3.TextFieldImplKt.TextFieldId)) {
                int iIntValue6 = function2.invoke(intrinsicMeasurable13, java.lang.Integer.valueOf(iSubstractConstraintSafely)).intValue();
                int size7 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        intrinsicMeasurable6 = null;
                        break;
                    }
                    intrinsicMeasurable6 = list.get(i9);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable6), androidx.compose.material3.TextFieldImplKt.PlaceholderId)) {
                        break;
                    }
                    i9++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable14 = intrinsicMeasurable6;
                int iIntValue7 = intrinsicMeasurable14 != null ? function2.invoke(intrinsicMeasurable14, java.lang.Integer.valueOf(iSubstractConstraintSafely)).intValue() : 0;
                int size8 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        intrinsicMeasurable7 = null;
                        break;
                    }
                    intrinsicMeasurable7 = list.get(i10);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.material3.TextFieldImplKt.getLayoutId(intrinsicMeasurable7), androidx.compose.material3.TextFieldImplKt.SupportingId)) {
                        break;
                    }
                    i10++;
                }
                androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable15 = intrinsicMeasurable7;
                return androidx.compose.material3.TextFieldKt.m2186calculateHeightmKXJcVc(iIntValue6, iIntValue4, iIntValue, iIntValue2, i2, iIntValue3, iIntValue7, intrinsicMeasurable15 != null ? function2.invoke(intrinsicMeasurable15, java.lang.Integer.valueOf(i)).intValue() : 0, this.animationProgress, androidx.compose.material3.TextFieldImplKt.getZeroConstraints(), intrinsicMeasureScope.getDensity(), this.paddingValues);
            }
        }
        throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
