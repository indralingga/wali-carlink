package androidx.compose.material3;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.TimePickerState$update$2", f = "TimePicker.kt", i = {}, l = {689, 691}, m = "invokeSuspend", n = {}, s = {})
final class TimePickerState$update$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ boolean $fromTap;
    final /* synthetic */ float $value;
    int label;
    final /* synthetic */ androidx.compose.material3.TimePickerState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimePickerState$update$2(androidx.compose.material3.TimePickerState timePickerState, float f, boolean z, kotlin.coroutines.Continuation<? super androidx.compose.material3.TimePickerState$update$2> continuation) {
        super(1, continuation);
        this.this$0 = timePickerState;
        this.$value = f;
        this.$fromTap = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> continuation) {
        return new androidx.compose.material3.TimePickerState$update$2(this.this$0, this.$value, this.$fromTap, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        return ((androidx.compose.material3.TimePickerState$update$2) create(continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            if (androidx.compose.material3.Selection.m1910equalsimpl0(this.this$0.m2238getSelectionJiIwxys$material3_release(), androidx.compose.material3.Selection.INSTANCE.m1914getHourJiIwxys())) {
                androidx.compose.material3.TimePickerState timePickerState = this.this$0;
                timePickerState.setHourAngle$material3_release((timePickerState.toHour(this.$value) % 12) * 0.5235988f);
            } else if (this.$fromTap) {
                androidx.compose.material3.TimePickerState timePickerState2 = this.this$0;
                timePickerState2.setMinuteAngle$material3_release((timePickerState2.toMinute(this.$value) - (this.this$0.toMinute(this.$value) % 5)) * 0.10471976f);
            } else {
                androidx.compose.material3.TimePickerState timePickerState3 = this.this$0;
                timePickerState3.setMinuteAngle$material3_release(timePickerState3.toMinute(this.$value) * 0.10471976f);
            }
            if (!this.$fromTap) {
                this.label = 2;
                if (this.this$0.getCurrentAngle$material3_release().snapTo(kotlin.coroutines.jvm.internal.Boxing.boxFloat(this.this$0.offsetHour(this.$value)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.label = 1;
                if (this.this$0.getCurrentAngle$material3_release().snapTo(kotlin.coroutines.jvm.internal.Boxing.boxFloat(this.this$0.getMinuteAngle$material3_release()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
        }
        return kotlin.Unit.INSTANCE;
    }
}
