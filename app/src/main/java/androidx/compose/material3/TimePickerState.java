package androidx.compose.material3;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010G\u001a\u00020HH\u0080@¢\u0006\u0004\bI\u0010JJ\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0015\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u0003H\u0000¢\u0006\u0002\bMJ%\u0010N\u001a\u00020H2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u0013H\u0000¢\u0006\u0002\bRJ\u0010\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013H\u0002J0\u0010U\u001a\u00020H2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u0006H\u0080@¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020H2\u0006\u0010\u0017\u001a\u00020\u0003H\u0000¢\u0006\u0002\bZJ\u0015\u0010[\u001a\u00020H2\u0006\u00101\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\\J\u000e\u0010]\u001a\u00020HH\u0086@¢\u0006\u0002\u0010JJ\"\u0010^\u001a\u00020H2\u0006\u0010L\u001a\u00020\u00132\b\b\u0002\u0010_\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b`\u0010aJ\f\u0010b\u001a\u00020\u0003*\u00020\u0013H\u0002J\f\u0010c\u001a\u00020\u0003*\u00020\u0013H\u0002R1\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0019R\u0011\u0010#\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001b\u0010%\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010$R+\u0010(\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0010\u001a\u0004\b)\u0010$\"\u0004\b*\u0010+R+\u0010-\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0010\u001a\u0004\b.\u0010$\"\u0004\b/\u0010+R\u0011\u00101\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b2\u0010\u0019R+\u00103\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u001eR\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010:\u001a\u0002092\u0006\u0010\b\u001a\u0002098@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b>\u0010\u0010\u001a\u0004\b;\u0010\u0019\"\u0004\b<\u0010=R!\u0010?\u001a\u00020@8@X\u0080\u0084\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u0010'\u001a\u0004\bA\u0010\fR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006e"}, d2 = {"Landroidx/compose/material3/TimePickerState;", "", "initialHour", "", "initialMinute", "is24Hour", "", "(IIZ)V", "<set-?>", "Landroidx/compose/ui/unit/IntOffset;", "center", "getCenter-nOcc-ac$material3_release", "()J", "setCenter--gyyYBs$material3_release", "(J)V", "center$delegate", "Landroidx/compose/runtime/MutableState;", "currentAngle", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "getCurrentAngle$material3_release", "()Landroidx/compose/animation/core/Animatable;", "hour", "getHour", "()I", "hourAngle", "getHourAngle$material3_release", "()F", "setHourAngle$material3_release", "(F)V", "hourAngle$delegate", "Landroidx/compose/runtime/MutableFloatState;", "hourForDisplay", "getHourForDisplay$material3_release", "is24hour", "()Z", "isAfternoon", "isAfternoon$delegate", "Landroidx/compose/runtime/State;", "isAfternoonToggle", "isAfternoonToggle$material3_release", "setAfternoonToggle$material3_release", "(Z)V", "isAfternoonToggle$delegate", "isInnerCircle", "isInnerCircle$material3_release", "setInnerCircle$material3_release", "isInnerCircle$delegate", "minute", "getMinute", "minuteAngle", "getMinuteAngle$material3_release", "setMinuteAngle$material3_release", "minuteAngle$delegate", "mutex", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/material3/Selection;", "selection", "getSelection-JiIwxys$material3_release", "setSelection-iHAOin8$material3_release", "(I)V", "selection$delegate", "selectorPos", "Landroidx/compose/ui/unit/DpOffset;", "getSelectorPos-RKDOV3M$material3_release", "selectorPos$delegate", "values", "", "getValues$material3_release", "()Ljava/util/List;", "animateToCurrent", "", "animateToCurrent$material3_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSelected", "value", "isSelected$material3_release", "moveSelector", "x", "y", "maxDist", "moveSelector$material3_release", "offsetHour", "angle", "onTap", "autoSwitchToMinute", "onTap$material3_release", "(FFFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setHour", "setHour$material3_release", "setMinute", "setMinute$material3_release", "settle", "update", "fromTap", "update$material3_release", "(FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toHour", "toMinute", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimePickerState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.material3.TimePickerState.Companion INSTANCE = new androidx.compose.material3.TimePickerState.Companion(null);

    /* JADX INFO: renamed from: center$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState center;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> currentAngle;

    /* JADX INFO: renamed from: hourAngle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableFloatState hourAngle;
    private final boolean is24hour;

    /* JADX INFO: renamed from: isAfternoon$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State isAfternoon;

    /* JADX INFO: renamed from: isAfternoonToggle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState isAfternoonToggle;

    /* JADX INFO: renamed from: isInnerCircle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState isInnerCircle;

    /* JADX INFO: renamed from: minuteAngle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableFloatState minuteAngle;
    private final androidx.compose.foundation.MutatorMutex mutex;

    /* JADX INFO: renamed from: selection$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState selection;

    /* JADX INFO: renamed from: selectorPos$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State selectorPos;

    /* JADX INFO: renamed from: androidx.compose.material3.TimePickerState$settle$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimePicker.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.TimePickerState", f = "TimePicker.kt", i = {0, 0}, l = {733, 734}, m = "settle", n = {"this", "targetValue"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.material3.TimePickerState.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.TimePickerState.this.settle(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float offsetHour(float angle) {
        float f = angle + 1.5707964f;
        return f < 0.0f ? f + 6.2831855f : f;
    }

    public final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> getCurrentAngle$material3_release() {
        return this.currentAngle;
    }

    /* JADX INFO: renamed from: is24hour, reason: from getter */
    public final boolean getIs24hour() {
        return this.is24hour;
    }

    public TimePickerState(int i, int i2, final boolean z) {
        if (i < 0 || i >= 24) {
            throw new java.lang.IllegalArgumentException("initialHour should in [0..23] range".toString());
        }
        if (i2 < 0 || i2 >= 60) {
            throw new java.lang.IllegalArgumentException("initialMinute should be in [0..59] range".toString());
        }
        this.is24hour = z;
        this.selectorPos = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy(), new kotlin.jvm.functions.Function0<androidx.compose.ui.unit.DpOffset>() { // from class: androidx.compose.material3.TimePickerState$selectorPos$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ androidx.compose.ui.unit.DpOffset invoke() {
                return androidx.compose.ui.unit.DpOffset.m5850boximpl(m2242invokeRKDOV3M());
            }

            /* JADX INFO: renamed from: invoke-RKDOV3M, reason: not valid java name */
            public final long m2242invokeRKDOV3M() {
                float f;
                boolean zIsInnerCircle$material3_release = this.this$0.isInnerCircle$material3_release();
                float f2 = 2;
                float fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.TimePickerTokens.INSTANCE.m2902getClockDialSelectorHandleContainerSizeD9Ej5fM() / f2);
                if (z && zIsInnerCircle$material3_release && androidx.compose.material3.Selection.m1910equalsimpl0(this.this$0.m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1914getHourJiIwxys())) {
                    f = androidx.compose.material3.TimePickerKt.InnerCircleRadius;
                } else {
                    f = androidx.compose.material3.TimePickerKt.OuterCircleSizeRadius;
                }
                float fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.ui.unit.Dp.m5795constructorimpl(f - fM5795constructorimpl) + fM5795constructorimpl);
                return androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.ui.unit.Dp.m5795constructorimpl(((float) java.lang.Math.cos(this.this$0.getCurrentAngle$material3_release().getValue().floatValue())) * fM5795constructorimpl2) + androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.TimePickerTokens.INSTANCE.m2900getClockDialContainerSizeD9Ej5fM() / f2)), androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.ui.unit.Dp.m5795constructorimpl(fM5795constructorimpl2 * ((float) java.lang.Math.sin(this.this$0.getCurrentAngle$material3_release().getValue().floatValue()))) + androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.TimePickerTokens.INSTANCE.m2900getClockDialContainerSizeD9Ej5fM() / f2)));
            }
        });
        this.center = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.unit.IntOffset.m5914boximpl(androidx.compose.ui.unit.IntOffset.INSTANCE.m5933getZeronOccac()), null, 2, null);
        this.selection = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.material3.Selection.m1907boximpl(androidx.compose.material3.Selection.INSTANCE.m1914getHourJiIwxys()), null, 2, null);
        this.isAfternoonToggle = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(java.lang.Boolean.valueOf(i >= 12 && !z), null, 2, null);
        this.isInnerCircle = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(java.lang.Boolean.valueOf(i >= 12), null, 2, null);
        this.hourAngle = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(((i % 12) * 0.5235988f) - 1.5707964f);
        this.minuteAngle = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf((i2 * 0.10471976f) - 1.5707964f);
        this.mutex = new androidx.compose.foundation.MutatorMutex();
        this.isAfternoon = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.TimePickerState.isAfternoon.2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Boolean invoke() {
                return java.lang.Boolean.valueOf((androidx.compose.material3.TimePickerState.this.getIs24hour() && androidx.compose.material3.TimePickerState.this.isInnerCircle$material3_release()) || androidx.compose.material3.TimePickerState.this.isAfternoonToggle$material3_release());
            }
        });
        this.currentAngle = androidx.compose.animation.core.AnimatableKt.Animatable$default(getHourAngle$material3_release(), 0.0f, 2, null);
    }

    public final int getMinute() {
        return toMinute(getMinuteAngle$material3_release());
    }

    public final int getHour() {
        return toHour(getHourAngle$material3_release()) + (isAfternoon() ? 12 : 0);
    }

    public final int getHourForDisplay$material3_release() {
        return hourForDisplay(getHour());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getCenter-nOcc-ac$material3_release, reason: not valid java name */
    public final long m2237getCenternOccac$material3_release() {
        return ((androidx.compose.ui.unit.IntOffset) this.center.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setCenter--gyyYBs$material3_release, reason: not valid java name */
    public final void m2240setCentergyyYBs$material3_release(long j) {
        this.center.setValue(androidx.compose.ui.unit.IntOffset.m5914boximpl(j));
    }

    public final java.util.List<java.lang.Integer> getValues$material3_release() {
        return androidx.compose.material3.Selection.m1910equalsimpl0(m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1915getMinuteJiIwxys()) ? androidx.compose.material3.TimePickerKt.Minutes : androidx.compose.material3.TimePickerKt.Hours;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getSelection-JiIwxys$material3_release, reason: not valid java name */
    public final int m2238getSelectionJiIwxys$material3_release() {
        return ((androidx.compose.material3.Selection) this.selection.getValue()).m1913unboximpl();
    }

    /* JADX INFO: renamed from: setSelection-iHAOin8$material3_release, reason: not valid java name */
    public final void m2241setSelectioniHAOin8$material3_release(int i) {
        this.selection.setValue(androidx.compose.material3.Selection.m1907boximpl(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isAfternoonToggle$material3_release() {
        return ((java.lang.Boolean) this.isAfternoonToggle.getValue()).booleanValue();
    }

    public final void setAfternoonToggle$material3_release(boolean z) {
        this.isAfternoonToggle.setValue(java.lang.Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInnerCircle$material3_release() {
        return ((java.lang.Boolean) this.isInnerCircle.getValue()).booleanValue();
    }

    public final void setInnerCircle$material3_release(boolean z) {
        this.isInnerCircle.setValue(java.lang.Boolean.valueOf(z));
    }

    public final float getHourAngle$material3_release() {
        return this.hourAngle.getFloatValue();
    }

    public final float getMinuteAngle$material3_release() {
        return this.minuteAngle.getFloatValue();
    }

    public final void setMinute$material3_release(int minute) {
        setMinuteAngle$material3_release((minute * 0.10471976f) - 1.5707964f);
    }

    public final void setHour$material3_release(int hour) {
        setInnerCircle$material3_release(hour >= 12);
        setHourAngle$material3_release(((hour % 12) * 0.5235988f) - 1.5707964f);
    }

    public final void moveSelector$material3_release(float x, float y, float maxDist) {
        if (androidx.compose.material3.Selection.m1910equalsimpl0(m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1914getHourJiIwxys()) && this.is24hour) {
            setInnerCircle$material3_release(androidx.compose.material3.TimePickerKt.dist(x, y, androidx.compose.ui.unit.IntOffset.m5923getXimpl(m2237getCenternOccac$material3_release()), androidx.compose.ui.unit.IntOffset.m5924getYimpl(m2237getCenternOccac$material3_release())) < maxDist);
        }
    }

    public final boolean isSelected$material3_release(int value) {
        if (androidx.compose.material3.Selection.m1910equalsimpl0(m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1915getMinuteJiIwxys())) {
            if (value == getMinute()) {
                return true;
            }
        } else {
            if (getHour() == value + (isAfternoon() ? 12 : 0)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ java.lang.Object update$material3_release$default(androidx.compose.material3.TimePickerState timePickerState, float f, boolean z, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return timePickerState.update$material3_release(f, z, continuation);
    }

    public final java.lang.Object update$material3_release(float f, boolean z, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objMutate = this.mutex.mutate(androidx.compose.foundation.MutatePriority.UserInput, new androidx.compose.material3.TimePickerState$update$2(this, f, z, null), continuation);
        return objMutate == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate : kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object animateToCurrent$material3_release(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.material3.TimePickerState$animateToCurrent$1 timePickerState$animateToCurrent$1;
        androidx.compose.material3.TimePickerState timePickerState;
        float f;
        if (continuation instanceof androidx.compose.material3.TimePickerState$animateToCurrent$1) {
            timePickerState$animateToCurrent$1 = (androidx.compose.material3.TimePickerState$animateToCurrent$1) continuation;
            if ((timePickerState$animateToCurrent$1.label & Integer.MIN_VALUE) != 0) {
                timePickerState$animateToCurrent$1.label -= Integer.MIN_VALUE;
            } else {
                timePickerState$animateToCurrent$1 = new androidx.compose.material3.TimePickerState$animateToCurrent$1(this, continuation);
            }
        } else {
            timePickerState$animateToCurrent$1 = new androidx.compose.material3.TimePickerState$animateToCurrent$1(this, continuation);
        }
        androidx.compose.material3.TimePickerState$animateToCurrent$1 timePickerState$animateToCurrent$2 = timePickerState$animateToCurrent$1;
        java.lang.Object obj = timePickerState$animateToCurrent$2.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = timePickerState$animateToCurrent$2.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            kotlin.Pair pairValuesForAnimation = androidx.compose.material3.Selection.m1910equalsimpl0(m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1914getHourJiIwxys()) ? androidx.compose.material3.TimePickerKt.valuesForAnimation(getMinuteAngle$material3_release(), getHourAngle$material3_release()) : androidx.compose.material3.TimePickerKt.valuesForAnimation(getHourAngle$material3_release(), getMinuteAngle$material3_release());
            float fFloatValue = ((java.lang.Number) pairValuesForAnimation.component1()).floatValue();
            float fFloatValue2 = ((java.lang.Number) pairValuesForAnimation.component2()).floatValue();
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatable = this.currentAngle;
            java.lang.Float fBoxFloat = kotlin.coroutines.jvm.internal.Boxing.boxFloat(fFloatValue);
            timePickerState$animateToCurrent$2.L$0 = this;
            timePickerState$animateToCurrent$2.F$0 = fFloatValue2;
            timePickerState$animateToCurrent$2.label = 1;
            if (animatable.snapTo(fBoxFloat, timePickerState$animateToCurrent$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            timePickerState = this;
            f = fFloatValue2;
        } else {
            if (i == 1) {
                f = timePickerState$animateToCurrent$2.F$0;
                timePickerState = (androidx.compose.material3.TimePickerState) timePickerState$animateToCurrent$2.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return kotlin.Unit.INSTANCE;
        }
        androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatable2 = timePickerState.currentAngle;
        java.lang.Float fBoxFloat2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(f);
        androidx.compose.animation.core.TweenSpec tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, null, 6, null);
        timePickerState$animateToCurrent$2.L$0 = null;
        timePickerState$animateToCurrent$2.label = 2;
        if (androidx.compose.animation.core.Animatable.animateTo$default(animatable2, fBoxFloat2, tweenSpecTween$default, null, null, timePickerState$animateToCurrent$2, 12, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.Unit.INSTANCE;
    }

    private final int hourForDisplay(int hour) {
        if (this.is24hour) {
            return hour % 24;
        }
        if (hour % 12 == 0) {
            return 12;
        }
        return isAfternoon() ? hour - 12 : hour;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int toHour(float f) {
        return ((int) ((((double) f) + (((double) 0.2617994f) + 1.5707963267948966d)) / ((double) 0.5235988f))) % 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int toMinute(float f) {
        return ((int) ((((double) f) + (((double) 0.05235988f) + 1.5707963267948966d)) / ((double) 0.10471976f))) % 60;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object settle(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.material3.TimePickerState.AnonymousClass1 anonymousClass1;
        kotlin.Pair pairValuesForAnimation;
        androidx.compose.material3.TimePickerState timePickerState;
        if (continuation instanceof androidx.compose.material3.TimePickerState.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.material3.TimePickerState.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.material3.TimePickerState.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.material3.TimePickerState.AnonymousClass1(continuation);
        }
        androidx.compose.material3.TimePickerState.AnonymousClass1 anonymousClass2 = anonymousClass1;
        java.lang.Object obj = anonymousClass2.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            pairValuesForAnimation = androidx.compose.material3.TimePickerKt.valuesForAnimation(this.currentAngle.getValue().floatValue(), getMinuteAngle$material3_release());
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatable = this.currentAngle;
            java.lang.Object first = pairValuesForAnimation.getFirst();
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = pairValuesForAnimation;
            anonymousClass2.label = 1;
            if (animatable.snapTo((java.lang.Float) first, anonymousClass2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            timePickerState = this;
        } else {
            if (i == 1) {
                pairValuesForAnimation = (kotlin.Pair) anonymousClass2.L$1;
                timePickerState = (androidx.compose.material3.TimePickerState) anonymousClass2.L$0;
                kotlin.ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return kotlin.Unit.INSTANCE;
        }
        androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatable2 = timePickerState.currentAngle;
        java.lang.Object second = pairValuesForAnimation.getSecond();
        androidx.compose.animation.core.TweenSpec tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, null, 6, null);
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.label = 2;
        if (androidx.compose.animation.core.Animatable.animateTo$default(animatable2, second, tweenSpecTween$default, null, null, anonymousClass2, 12, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object onTap$material3_release(float f, float f2, float f3, boolean z, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.material3.TimePickerState$onTap$1 timePickerState$onTap$1;
        boolean z2;
        float f4;
        float f5;
        androidx.compose.material3.TimePickerState timePickerState;
        kotlin.Pair pairValuesForAnimation;
        androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatable;
        java.lang.Object second;
        androidx.compose.animation.core.TweenSpec tweenSpecTween$default;
        if (continuation instanceof androidx.compose.material3.TimePickerState$onTap$1) {
            timePickerState$onTap$1 = (androidx.compose.material3.TimePickerState$onTap$1) continuation;
            if ((timePickerState$onTap$1.label & Integer.MIN_VALUE) != 0) {
                timePickerState$onTap$1.label -= Integer.MIN_VALUE;
            } else {
                timePickerState$onTap$1 = new androidx.compose.material3.TimePickerState$onTap$1(this, continuation);
            }
        } else {
            timePickerState$onTap$1 = new androidx.compose.material3.TimePickerState$onTap$1(this, continuation);
        }
        androidx.compose.material3.TimePickerState$onTap$1 timePickerState$onTap$2 = timePickerState$onTap$1;
        java.lang.Object obj = timePickerState$onTap$2.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = timePickerState$onTap$2.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            float fAtan = androidx.compose.material3.TimePickerKt.atan(f2 - androidx.compose.ui.unit.IntOffset.m5924getYimpl(m2237getCenternOccac$material3_release()), f - androidx.compose.ui.unit.IntOffset.m5923getXimpl(m2237getCenternOccac$material3_release()));
            timePickerState$onTap$2.L$0 = this;
            timePickerState$onTap$2.F$0 = f;
            timePickerState$onTap$2.F$1 = f2;
            timePickerState$onTap$2.F$2 = f3;
            timePickerState$onTap$2.Z$0 = z;
            timePickerState$onTap$2.label = 1;
            if (update$material3_release(fAtan, true, timePickerState$onTap$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
            f4 = f3;
            f5 = f2;
            timePickerState = this;
        } else {
            if (i != 1) {
                if (i == 2) {
                    pairValuesForAnimation = (kotlin.Pair) timePickerState$onTap$2.L$1;
                    timePickerState = (androidx.compose.material3.TimePickerState) timePickerState$onTap$2.L$0;
                    kotlin.ResultKt.throwOnFailure(obj);
                    animatable = timePickerState.currentAngle;
                    second = pairValuesForAnimation.getSecond();
                    tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, null, 6, null);
                    timePickerState$onTap$2.L$0 = null;
                    timePickerState$onTap$2.L$1 = null;
                    timePickerState$onTap$2.label = 3;
                    if (androidx.compose.animation.core.Animatable.animateTo$default(animatable, second, tweenSpecTween$default, null, null, timePickerState$onTap$2, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                        return kotlin.Unit.INSTANCE;
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
            boolean z3 = timePickerState$onTap$2.Z$0;
            float f6 = timePickerState$onTap$2.F$2;
            float f7 = timePickerState$onTap$2.F$1;
            f = timePickerState$onTap$2.F$0;
            androidx.compose.material3.TimePickerState timePickerState2 = (androidx.compose.material3.TimePickerState) timePickerState$onTap$2.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
            z2 = z3;
            f4 = f6;
            f5 = f7;
            timePickerState = timePickerState2;
        }
        timePickerState.moveSelector$material3_release(f, f5, f4);
        if (!androidx.compose.material3.Selection.m1910equalsimpl0(timePickerState.m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1914getHourJiIwxys())) {
            timePickerState$onTap$2.L$0 = null;
            timePickerState$onTap$2.label = 4;
            if (timePickerState.settle(timePickerState$onTap$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.Unit.INSTANCE;
        }
        if (!z2) {
            pairValuesForAnimation = androidx.compose.material3.TimePickerKt.valuesForAnimation(timePickerState.currentAngle.getValue().floatValue(), timePickerState.getHourAngle$material3_release());
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatable2 = timePickerState.currentAngle;
            java.lang.Object first = pairValuesForAnimation.getFirst();
            timePickerState$onTap$2.L$0 = timePickerState;
            timePickerState$onTap$2.L$1 = pairValuesForAnimation;
            timePickerState$onTap$2.label = 2;
            if (animatable2.snapTo((java.lang.Float) first, timePickerState$onTap$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            animatable = timePickerState.currentAngle;
            second = pairValuesForAnimation.getSecond();
            tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, null, 6, null);
            timePickerState$onTap$2.L$0 = null;
            timePickerState$onTap$2.L$1 = null;
            timePickerState$onTap$2.label = 3;
            if (androidx.compose.animation.core.Animatable.animateTo$default(animatable, second, tweenSpecTween$default, null, null, timePickerState$onTap$2, 12, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            timePickerState.m2241setSelectioniHAOin8$material3_release(androidx.compose.material3.Selection.INSTANCE.m1915getMinuteJiIwxys());
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/TimePickerState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/TimePickerState;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.TimePickerState, ?> Saver() {
            return androidx.compose.runtime.saveable.SaverKt.Saver(new kotlin.jvm.functions.Function2<androidx.compose.runtime.saveable.SaverScope, androidx.compose.material3.TimePickerState, java.util.List<? extends java.lang.Object>>() { // from class: androidx.compose.material3.TimePickerState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                public final java.util.List<java.lang.Object> invoke(androidx.compose.runtime.saveable.SaverScope saverScope, androidx.compose.material3.TimePickerState timePickerState) {
                    return kotlin.collections.CollectionsKt.listOf(java.lang.Integer.valueOf(timePickerState.getHour()), java.lang.Integer.valueOf(timePickerState.getMinute()), java.lang.Boolean.valueOf(timePickerState.getIs24hour()));
                }
            }, new kotlin.jvm.functions.Function1<java.util.List, androidx.compose.material3.TimePickerState>() { // from class: androidx.compose.material3.TimePickerState$Companion$Saver$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ androidx.compose.material3.TimePickerState invoke(java.util.List list) {
                    return invoke2((java.util.List<? extends java.lang.Object>) list);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final androidx.compose.material3.TimePickerState invoke2(java.util.List<? extends java.lang.Object> list) {
                    java.lang.Object obj = list.get(0);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((java.lang.Integer) obj).intValue();
                    java.lang.Object obj2 = list.get(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((java.lang.Integer) obj2).intValue();
                    java.lang.Object obj3 = list.get(2);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    return new androidx.compose.material3.TimePickerState(iIntValue, iIntValue2, ((java.lang.Boolean) obj3).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: getSelectorPos-RKDOV3M$material3_release, reason: not valid java name */
    public final long m2239getSelectorPosRKDOV3M$material3_release() {
        return ((androidx.compose.ui.unit.DpOffset) this.selectorPos.getValue()).getPackedValue();
    }

    public final void setHourAngle$material3_release(float f) {
        this.hourAngle.setFloatValue(f);
    }

    public final void setMinuteAngle$material3_release(float f) {
        this.minuteAngle.setFloatValue(f);
    }

    private final boolean isAfternoon() {
        return ((java.lang.Boolean) this.isAfternoon.getValue()).booleanValue();
    }
}
