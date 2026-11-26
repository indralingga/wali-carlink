package androidx.compose.material3;

/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0000\u001aA\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0012H\u0001¢\u0006\u0002\u0010\u0017\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0018"}, d2 = {"DragHandleVerticalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "sheetState", "Landroidx/compose/material3/SheetState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "onFling", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "velocity", "", "rememberSheetState", "skipPartiallyExpanded", "", "confirmValueChange", "Landroidx/compose/material3/SheetValue;", "initialValue", "skipHiddenState", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/SheetValue;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SheetDefaultsKt {
    private static final float DragHandleVerticalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(22);

    public static final androidx.compose.ui.input.nestedscroll.NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(final androidx.compose.material3.SheetState sheetState, final androidx.compose.foundation.gestures.Orientation orientation, final kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> function1) {
        return new androidx.compose.ui.input.nestedscroll.NestedScrollConnection() { // from class: androidx.compose.material3.SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection.1
            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
            public long mo465onPreScrollOzD1aCk(long available, int source) {
                float fOffsetToFloat = offsetToFloat(available);
                if (fOffsetToFloat < 0.0f && androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(source, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4512getDragWNlRxjI())) {
                    return toOffset(sheetState.getAnchoredDraggableState$material3_release().dispatchRawDelta(fOffsetToFloat));
                }
                return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
            public long mo464onPostScrollDzOQY0M(long consumed, long available, int source) {
                if (androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(source, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4512getDragWNlRxjI())) {
                    return toOffset(sheetState.getAnchoredDraggableState$material3_release().dispatchRawDelta(offsetToFloat(available)));
                }
                return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPreFling-QWom1Mo */
            public java.lang.Object mo705onPreFlingQWom1Mo(long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
                float fVelocityToFloat = velocityToFloat(j);
                float fRequireOffset = sheetState.requireOffset();
                float fMinAnchor = sheetState.getAnchoredDraggableState$material3_release().getAnchors().minAnchor();
                if (fVelocityToFloat < 0.0f && fRequireOffset > fMinAnchor) {
                    function1.invoke(kotlin.coroutines.jvm.internal.Boxing.boxFloat(fVelocityToFloat));
                } else {
                    j = androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M();
                }
                return androidx.compose.ui.unit.Velocity.m6021boximpl(j);
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
            public java.lang.Object mo463onPostFlingRZ2iAVY(long j, long j2, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
                function1.invoke(kotlin.coroutines.jvm.internal.Boxing.boxFloat(velocityToFloat(j2)));
                return androidx.compose.ui.unit.Velocity.m6021boximpl(j2);
            }

            private final long toOffset(float f) {
                float f2 = orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? f : 0.0f;
                if (orientation != androidx.compose.foundation.gestures.Orientation.Vertical) {
                    f = 0.0f;
                }
                return androidx.compose.ui.geometry.OffsetKt.Offset(f2, f);
            }

            private final float velocityToFloat(long j) {
                return orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.unit.Velocity.m6030getXimpl(j) : androidx.compose.ui.unit.Velocity.m6031getYimpl(j);
            }

            private final float offsetToFloat(long j) {
                return orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.geometry.Offset.m3233getXimpl(j) : androidx.compose.ui.geometry.Offset.m3234getYimpl(j);
            }
        };
    }

    public static final androidx.compose.material3.SheetState rememberSheetState(boolean z, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> function1, androidx.compose.material3.SheetValue sheetValue, boolean z2, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1032784200);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberSheetState)P(3)482@18033L7,490@18313L179,483@18052L440:SheetDefaults.kt#uh7d8r");
        final boolean z3 = (i2 & 1) != 0 ? false : z;
        final kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> function2 = (i2 & 2) != 0 ? new kotlin.jvm.functions.Function1<androidx.compose.material3.SheetValue, java.lang.Boolean>() { // from class: androidx.compose.material3.SheetDefaultsKt.rememberSheetState.1
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Boolean invoke(androidx.compose.material3.SheetValue sheetValue2) {
                return true;
            }
        } : function1;
        final androidx.compose.material3.SheetValue sheetValue2 = (i2 & 4) != 0 ? androidx.compose.material3.SheetValue.Hidden : sheetValue;
        final boolean z4 = (i2 & 8) != 0 ? false : z2;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1032784200, i, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:480)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localDensity);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final androidx.compose.ui.unit.Density density = (androidx.compose.ui.unit.Density) objConsume;
        java.lang.Object[] objArr = {java.lang.Boolean.valueOf(z3), function2};
        androidx.compose.runtime.saveable.Saver<androidx.compose.material3.SheetState, androidx.compose.material3.SheetValue> Saver = androidx.compose.material3.SheetState.INSTANCE.Saver(z3, function2, density);
        composer.startReplaceableGroup(1097108455);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SheetDefaults.kt#9igjgp");
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer.changed(z3)) || (i & 6) == 4) | composer.changed(density) | ((((i & 896) ^ 384) > 256 && composer.changed(sheetValue2)) || (i & 384) == 256) | ((((i & 112) ^ 48) > 32 && composer.changed(function2)) || (i & 48) == 32) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(z4)) || (i & 3072) == 2048);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<androidx.compose.material3.SheetState>() { // from class: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final androidx.compose.material3.SheetState invoke() {
                    return new androidx.compose.material3.SheetState(z3, density, sheetValue2, function2, z4);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.material3.SheetState sheetState = (androidx.compose.material3.SheetState) androidx.compose.runtime.saveable.RememberSaveableKt.m3091rememberSaveable(objArr, (androidx.compose.runtime.saveable.Saver) Saver, (java.lang.String) null, (kotlin.jvm.functions.Function0) objRememberedValue, composer, 0, 4);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return sheetState;
    }
}
