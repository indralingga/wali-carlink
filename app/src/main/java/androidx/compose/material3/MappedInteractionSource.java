package androidx.compose.material3;

/* JADX INFO: compiled from: MappedInteractionSource.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/MappedInteractionSource;", "Landroidx/compose/foundation/interaction/InteractionSource;", "underlyingInteractionSource", "delta", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/foundation/interaction/InteractionSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "interactions", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/compose/foundation/interaction/Interaction;", "getInteractions", "()Lkotlinx/coroutines/flow/Flow;", "mappedPresses", "", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "mapPress", "press", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MappedInteractionSource implements androidx.compose.foundation.interaction.InteractionSource {
    public static final int $stable = 0;
    private final long delta;
    private final kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> interactions;
    private final java.util.Map<androidx.compose.foundation.interaction.PressInteraction.Press, androidx.compose.foundation.interaction.PressInteraction.Press> mappedPresses;

    public /* synthetic */ MappedInteractionSource(androidx.compose.foundation.interaction.InteractionSource interactionSource, long j, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(interactionSource, j);
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> getInteractions() {
        return this.interactions;
    }

    private MappedInteractionSource(androidx.compose.foundation.interaction.InteractionSource interactionSource, long j) {
        this.delta = j;
        this.mappedPresses = new java.util.LinkedHashMap();
        final kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> interactions = interactionSource.getInteractions();
        this.interactions = new kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction>() { // from class: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector<? super androidx.compose.foundation.interaction.Interaction> flowCollector, kotlin.coroutines.Continuation continuation) {
                java.lang.Object objCollect = interactions.collect(new androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2(flowCollector, this), continuation);
                return objCollect == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.FlowCollector {
                final /* synthetic */ kotlinx.coroutines.flow.FlowCollector $this_unsafeFlow;
                final /* synthetic */ androidx.compose.material3.MappedInteractionSource this$0;

                /* JADX INFO: renamed from: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2", f = "MappedInteractionSource.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
                    java.lang.Object L$0;
                    int label;
                    /* synthetic */ java.lang.Object result;

                    public AnonymousClass1(kotlin.coroutines.Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(kotlinx.coroutines.flow.FlowCollector flowCollector, androidx.compose.material3.MappedInteractionSource mappedInteractionSource) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = mappedInteractionSource;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final java.lang.Object emit(java.lang.Object obj, kotlin.coroutines.Continuation continuation) {
                    androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1 anonymousClass1;
                    if (continuation instanceof androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) {
                        anonymousClass1 = (androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1(continuation);
                    }
                    java.lang.Object obj2 = anonymousClass1.result;
                    java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        kotlin.ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.FlowCollector flowCollector = this.$this_unsafeFlow;
                        androidx.compose.foundation.interaction.PressInteraction.Release release = (androidx.compose.foundation.interaction.Interaction) obj;
                        if (release instanceof androidx.compose.foundation.interaction.PressInteraction.Press) {
                            androidx.compose.foundation.interaction.PressInteraction.Press pressMapPress = this.this$0.mapPress((androidx.compose.foundation.interaction.PressInteraction.Press) release);
                            this.this$0.mappedPresses.put(release, pressMapPress);
                            release = pressMapPress;
                        } else if (release instanceof androidx.compose.foundation.interaction.PressInteraction.Cancel) {
                            androidx.compose.foundation.interaction.PressInteraction.Cancel cancel = (androidx.compose.foundation.interaction.PressInteraction.Cancel) release;
                            androidx.compose.foundation.interaction.PressInteraction.Press press = (androidx.compose.foundation.interaction.PressInteraction.Press) this.this$0.mappedPresses.remove(cancel.getPress());
                            if (press != null) {
                                cancel = new androidx.compose.foundation.interaction.PressInteraction.Cancel(press);
                            }
                            release = cancel;
                        } else if (release instanceof androidx.compose.foundation.interaction.PressInteraction.Release) {
                            androidx.compose.foundation.interaction.PressInteraction.Release release2 = (androidx.compose.foundation.interaction.PressInteraction.Release) release;
                            androidx.compose.foundation.interaction.PressInteraction.Press press2 = (androidx.compose.foundation.interaction.PressInteraction.Press) this.this$0.mappedPresses.remove(release2.getPress());
                            if (press2 != null) {
                                release2 = new androidx.compose.foundation.interaction.PressInteraction.Release(press2);
                            }
                            release = release2;
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(release, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj2);
                    }
                    return kotlin.Unit.INSTANCE;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.foundation.interaction.PressInteraction.Press mapPress(androidx.compose.foundation.interaction.PressInteraction.Press press) {
        return new androidx.compose.foundation.interaction.PressInteraction.Press(androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(press.getPressPosition(), this.delta), null);
    }
}
