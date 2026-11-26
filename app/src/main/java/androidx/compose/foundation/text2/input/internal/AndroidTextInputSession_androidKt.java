package androidx.compose.foundation.text2.input.internal;

/* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002\u001a \u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0002\u001a8\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0017H\u0080@¢\u0006\u0002\u0010\u0019\u001a\u001c\u0010\u001a\u001a\u00020\u000b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0004\u0010\u0005¨\u0006\u001e"}, d2 = {"TAG", "", "TIA_DEBUG", "", "getTIA_DEBUG$annotations", "()V", "hasFlag", "bits", "", "flag", "logDebug", "", "tag", "content", "Lkotlin/Function0;", "platformSpecificTextInputSession", "", "Landroidx/compose/ui/platform/PlatformTextInputSession;", "state", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "onImeAction", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "(Landroidx/compose/ui/platform/PlatformTextInputSession;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/input/ImeOptions;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "Landroid/view/inputmethod/EditorInfo;", "textFieldValue", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextInputSession_androidKt {
    private static final java.lang.String TAG = "AndroidTextInputSession";
    public static final boolean TIA_DEBUG = false;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {50}, m = "platformSpecificTextInputSession", n = {}, s = {})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, this);
        }
    }

    public static /* synthetic */ void getTIA_DEBUG$annotations() {
    }

    private static final boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    private static final void logDebug(java.lang.String str, kotlin.jvm.functions.Function0<java.lang.String> function0) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final java.lang.Object platformSpecificTextInputSession(androidx.compose.ui.platform.PlatformTextInputSession platformTextInputSession, androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState, androidx.compose.ui.text.input.ImeOptions imeOptions, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> function1, kotlin.coroutines.Continuation<?> continuation) {
        androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass1 anonymousClass1;
        if (continuation instanceof androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass1(continuation);
        }
        java.lang.Object obj = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2 anonymousClass2 = new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2(platformTextInputSession, transformedTextFieldState, androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager_androidKt.ComposeInputMethodManager(platformTextInputSession.getView()), imeOptions, function1, null);
            anonymousClass1.label = 1;
            if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(obj);
        }
        throw new kotlin.KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2", f = "AndroidTextInputSession.android.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<?>, java.lang.Object> {
        final /* synthetic */ androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager $composeImm;
        final /* synthetic */ androidx.compose.ui.text.input.ImeOptions $imeOptions;
        final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> $onImeAction;
        final /* synthetic */ androidx.compose.foundation.text2.input.internal.TransformedTextFieldState $state;
        final /* synthetic */ androidx.compose.ui.platform.PlatformTextInputSession $this_platformSpecificTextInputSession;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(androidx.compose.ui.platform.PlatformTextInputSession platformTextInputSession, androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState, androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager composeInputMethodManager, androidx.compose.ui.text.input.ImeOptions imeOptions, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> function1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_platformSpecificTextInputSession = platformTextInputSession;
            this.$state = transformedTextFieldState;
            this.$composeImm = composeInputMethodManager;
            this.$imeOptions = imeOptions;
            this.$onImeAction = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2 anonymousClass2 = new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2(this.$this_platformSpecificTextInputSession, this.$state, this.$composeImm, this.$imeOptions, this.$onImeAction, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<?> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager $composeImm;
            final /* synthetic */ androidx.compose.ui.text.input.ImeOptions $imeOptions;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.TransformedTextFieldState $state;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState, androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager composeInputMethodManager, androidx.compose.ui.text.input.ImeOptions imeOptions, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2.AnonymousClass1> continuation) {
                super(2, continuation);
                this.$state = transformedTextFieldState;
                this.$composeImm = composeInputMethodManager;
                this.$imeOptions = imeOptions;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2.AnonymousClass1(this.$state, this.$composeImm, this.$imeOptions, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState = this.$state;
                    final androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager composeInputMethodManager = this.$composeImm;
                    final androidx.compose.ui.text.input.ImeOptions imeOptions = this.$imeOptions;
                    this.label = 1;
                    if (transformedTextFieldState.collectImeNotifications(new androidx.compose.foundation.text2.input.TextFieldState.NotifyImeListener() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1$$ExternalSyntheticLambda0
                        @Override // androidx.compose.foundation.text2.input.TextFieldState.NotifyImeListener
                        public final void onChange(androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence2) {
                            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2.AnonymousClass1.invokeSuspend$lambda$0(composeInputMethodManager, imeOptions, textFieldCharSequence, textFieldCharSequence2);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                throw new kotlin.KotlinNothingValueException();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager composeInputMethodManager, androidx.compose.ui.text.input.ImeOptions imeOptions, androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence2) {
                if (!androidx.compose.ui.text.TextRange.m5288equalsimpl0(textFieldCharSequence.getSelectionInChars(), textFieldCharSequence2.getSelectionInChars()) || !kotlin.jvm.internal.Intrinsics.areEqual(textFieldCharSequence.getCompositionInChars(), textFieldCharSequence2.getCompositionInChars())) {
                    int iM5293getMinimpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(textFieldCharSequence2.getSelectionInChars());
                    int iM5292getMaximpl = androidx.compose.ui.text.TextRange.m5292getMaximpl(textFieldCharSequence2.getSelectionInChars());
                    androidx.compose.ui.text.TextRange compositionInChars = textFieldCharSequence2.getCompositionInChars();
                    int iM5293getMinimpl2 = compositionInChars != null ? androidx.compose.ui.text.TextRange.m5293getMinimpl(compositionInChars.getPackedValue()) : -1;
                    androidx.compose.ui.text.TextRange compositionInChars2 = textFieldCharSequence2.getCompositionInChars();
                    composeInputMethodManager.updateSelection(iM5293getMinimpl, iM5292getMaximpl, iM5293getMinimpl2, compositionInChars2 != null ? androidx.compose.ui.text.TextRange.m5292getMaximpl(compositionInChars2.getPackedValue()) : -1);
                }
                if (textFieldCharSequence.contentEquals(textFieldCharSequence2) || androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(imeOptions.getKeyboardType(), androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5525getPasswordPjHm6EE())) {
                    return;
                }
                composeInputMethodManager.restartInput();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default((kotlinx.coroutines.CoroutineScope) this.L$0, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2.AnonymousClass1(this.$state, this.$composeImm, this.$imeOptions, null), 1, null);
                androidx.compose.ui.platform.PlatformTextInputSession platformTextInputSession = this.$this_platformSpecificTextInputSession;
                final androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState = this.$state;
                final androidx.compose.ui.text.input.ImeOptions imeOptions = this.$imeOptions;
                final androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager composeInputMethodManager = this.$composeImm;
                final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> function1 = this.$onImeAction;
                this.label = 1;
                if (platformTextInputSession.startInputMethod(new androidx.compose.ui.platform.PlatformTextInputMethodRequest() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$$ExternalSyntheticLambda0
                    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
                    public final android.view.inputmethod.InputConnection createInputConnection(android.view.inputmethod.EditorInfo editorInfo) {
                        return androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.AnonymousClass2.invokeSuspend$lambda$0(transformedTextFieldState, imeOptions, composeInputMethodManager, function1, editorInfo);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            throw new kotlin.KotlinNothingValueException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final android.view.inputmethod.InputConnection invokeSuspend$lambda$0(final androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState, androidx.compose.ui.text.input.ImeOptions imeOptions, final androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager composeInputMethodManager, final kotlin.jvm.functions.Function1 function1, android.view.inputmethod.EditorInfo editorInfo) {
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.logDebug$default(null, new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final java.lang.String invoke() {
                    return "createInputConnection(value=\"" + ((java.lang.Object) transformedTextFieldState.getText()) + "\")";
                }
            }, 1, null);
            androidx.compose.foundation.text2.input.internal.TextInputSession textInputSession = new androidx.compose.foundation.text2.input.internal.TextInputSession() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1
                @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
                public androidx.compose.foundation.text2.input.TextFieldCharSequence getText() {
                    return transformedTextFieldState.getText();
                }

                @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
                public void sendKeyEvent(android.view.KeyEvent keyEvent) {
                    composeInputMethodManager.sendKeyEvent(keyEvent);
                }

                @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
                /* JADX INFO: renamed from: onImeAction-KlQnJC8, reason: not valid java name */
                public void mo1168onImeActionKlQnJC8(int imeAction) {
                    kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> function2 = function1;
                    if (function2 != null) {
                        function2.invoke(androidx.compose.ui.text.input.ImeAction.m5457boximpl(imeAction));
                    }
                }

                @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
                public void requestEdit(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text2.input.internal.EditingBuffer, kotlin.Unit> block) {
                    androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                    androidx.compose.foundation.text2.input.TextFieldState textFieldState = transformedTextFieldState2.textFieldState;
                    androidx.compose.foundation.text2.input.InputTransformation inputTransformation = transformedTextFieldState2.inputTransformation;
                    androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior textFieldEditUndoBehavior = androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible;
                    androidx.compose.foundation.text2.input.TextFieldCharSequence text = textFieldState.getText();
                    textFieldState.getMainBuffer().getChangeTracker().clearChanges();
                    block.invoke(textFieldState.getMainBuffer());
                    if (textFieldState.getMainBuffer().getChangeTracker().getChangeCount() == 0 && androidx.compose.ui.text.TextRange.m5288equalsimpl0(text.getSelectionInChars(), textFieldState.getMainBuffer().m1170getSelectiond9O1mEE()) && kotlin.jvm.internal.Intrinsics.areEqual(text.getCompositionInChars(), textFieldState.getMainBuffer().m1169getCompositionMzsxiRA())) {
                        return;
                    }
                    textFieldState.commitEditAsUser(text, inputTransformation, false, textFieldEditUndoBehavior);
                }
            };
            androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt.update(editorInfo, transformedTextFieldState.getText(), imeOptions);
            return new androidx.compose.foundation.text2.input.internal.StatelessInputConnection(textInputSession);
        }
    }

    public static final void update(android.view.inputmethod.EditorInfo editorInfo, androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, androidx.compose.ui.text.input.ImeOptions imeOptions) {
        int imeAction = imeOptions.getImeAction();
        int i = 3;
        int i2 = 6;
        if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5472getDefaulteUduSuo())) {
            if (!imeOptions.getSingleLine()) {
                i2 = 0;
            }
        } else if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5476getNoneeUduSuo())) {
            i2 = 1;
        } else if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5474getGoeUduSuo())) {
            i2 = 2;
        } else if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5475getNexteUduSuo())) {
            i2 = 5;
        } else if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5477getPreviouseUduSuo())) {
            i2 = 7;
        } else if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5478getSearcheUduSuo())) {
            i2 = 3;
        } else if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5479getSendeUduSuo())) {
            i2 = 4;
        } else if (!androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeAction, androidx.compose.ui.text.input.ImeAction.INSTANCE.m5473getDoneeUduSuo())) {
            throw new java.lang.IllegalStateException("invalid ImeAction".toString());
        }
        editorInfo.imeOptions = i2;
        int keyboardType = imeOptions.getKeyboardType();
        if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5527getTextPjHm6EE())) {
            i = 1;
        } else if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5520getAsciiPjHm6EE())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i = 1;
        } else if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5523getNumberPjHm6EE())) {
            i = 2;
        } else if (!androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5526getPhonePjHm6EE())) {
            if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5528getUriPjHm6EE())) {
                i = 17;
            } else if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5522getEmailPjHm6EE())) {
                i = 33;
            } else if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5525getPasswordPjHm6EE())) {
                i = 129;
            } else if (androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5524getNumberPasswordPjHm6EE())) {
                i = 18;
            } else {
                if (!androidx.compose.ui.text.input.KeyboardType.m5507equalsimpl0(keyboardType, androidx.compose.ui.text.input.KeyboardType.INSTANCE.m5521getDecimalPjHm6EE())) {
                    throw new java.lang.IllegalStateException("Invalid Keyboard Type".toString());
                }
                i = 8194;
            }
        }
        editorInfo.inputType = i;
        if (!imeOptions.getSingleLine() && hasFlag(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (androidx.compose.ui.text.input.ImeAction.m5460equalsimpl0(imeOptions.getImeAction(), androidx.compose.ui.text.input.ImeAction.INSTANCE.m5472getDefaulteUduSuo())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (hasFlag(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            if (androidx.compose.ui.text.input.KeyboardCapitalization.m5492equalsimpl0(capitalization, androidx.compose.ui.text.input.KeyboardCapitalization.INSTANCE.m5500getCharactersIUNYP9k())) {
                editorInfo.inputType |= 4096;
            } else if (androidx.compose.ui.text.input.KeyboardCapitalization.m5492equalsimpl0(capitalization, androidx.compose.ui.text.input.KeyboardCapitalization.INSTANCE.m5503getWordsIUNYP9k())) {
                editorInfo.inputType |= 8192;
            } else if (androidx.compose.ui.text.input.KeyboardCapitalization.m5492equalsimpl0(capitalization, androidx.compose.ui.text.input.KeyboardCapitalization.INSTANCE.m5502getSentencesIUNYP9k())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = androidx.compose.ui.text.TextRange.m5295getStartimpl(textFieldCharSequence.getSelectionInChars());
        editorInfo.initialSelEnd = androidx.compose.ui.text.TextRange.m5290getEndimpl(textFieldCharSequence.getSelectionInChars());
        androidx.core.view.inputmethod.EditorInfoCompat.setInitialSurroundingText(editorInfo, textFieldCharSequence);
        editorInfo.imeOptions |= 33554432;
    }

    static /* synthetic */ void logDebug$default(java.lang.String str, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = TAG;
        }
        logDebug(str, function0);
    }
}
