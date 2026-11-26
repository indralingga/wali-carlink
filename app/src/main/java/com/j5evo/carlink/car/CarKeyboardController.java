package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarKeyboardController.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001;B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\bH\u0002J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0002J\b\u0010/\u001a\u00020\tH\u0002J\b\u00100\u001a\u00020\tH\u0002J\u0006\u00101\u001a\u00020\tJ\u0006\u00102\u001a\u00020\u000eJ\u0010\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\fH\u0002J\u0010\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0003H\u0002J\b\u00107\u001a\u00020\tH\u0003J\b\u00108\u001a\u00020\tH\u0002J\u0006\u00109\u001a\u00020\tJ\b\u0010:\u001a\u00020\tH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\b0\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010#\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\"0\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006<"}, d2 = {"Lcom/j5evo/carlink/car/CarKeyboardController;", "", "keyboardPanel", "Landroid/view/View;", "targetEditText", "Landroid/widget/EditText;", "onEnterPressed", "Lkotlin/Function1;", "", "", "(Landroid/view/View;Landroid/widget/EditText;Lkotlin/jvm/functions/Function1;)V", "currentMode", "Lcom/j5evo/carlink/car/CarKeyboardController$KeyboardMode;", "isShiftActive", "", "onBackspace", "Lkotlin/Function0;", "getOnBackspace", "()Lkotlin/jvm/functions/Function0;", "setOnBackspace", "(Lkotlin/jvm/functions/Function0;)V", "onCharTyped", "getOnCharTyped", "()Lkotlin/jvm/functions/Function1;", "setOnCharTyped", "(Lkotlin/jvm/functions/Function1;)V", "onClear", "getOnClear", "setOnClear", "otherLetterKeyIds", "", "", "otherLetterKeys", "", "Lkotlin/Pair;", "topRowKeys", "writeToTargetInput", "getWriteToTargetInput", "()Z", "setWriteToTargetInput", "(Z)V", "appendCharacter", "char", "formatKeyWithSuperscript", "", "letter", "num", "handleBackspace", "handleClear", "hideKeyboard", "isVisible", "setMode", "mode", "setupAllTaggedButtons", "view", "setupInputTriggers", "setupKeyListeners", "showKeyboard", "toggleShift", "KeyboardMode", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarKeyboardController {
    public static final int $stable = 8;
    private com.j5evo.carlink.car.CarKeyboardController.KeyboardMode currentMode;
    private boolean isShiftActive;
    private final android.view.View keyboardPanel;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onBackspace;
    private kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onCharTyped;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onClear;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onEnterPressed;
    private final java.util.Set<java.lang.Integer> otherLetterKeyIds;
    private final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.String>> otherLetterKeys;
    private final android.widget.EditText targetEditText;
    private final java.util.List<kotlin.Pair<java.lang.Integer, kotlin.Pair<java.lang.String, java.lang.String>>> topRowKeys;
    private boolean writeToTargetInput;

    /* JADX INFO: compiled from: CarKeyboardController.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/j5evo/carlink/car/CarKeyboardController$KeyboardMode;", "", "(Ljava/lang/String;I)V", "ALPHA", "SYMBOLS", "SYMBOLS_EXTRA", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private enum KeyboardMode {
        ALPHA,
        SYMBOLS,
        SYMBOLS_EXTRA;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.j5evo.carlink.car.CarKeyboardController.KeyboardMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CarKeyboardController.kt */
    @kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.values().length];
            try {
                iArr[com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.ALPHA.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.SYMBOLS.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.SYMBOLS_EXTRA.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnBackspace() {
        return this.onBackspace;
    }

    public final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> getOnCharTyped() {
        return this.onCharTyped;
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnClear() {
        return this.onClear;
    }

    public final boolean getWriteToTargetInput() {
        return this.writeToTargetInput;
    }

    public final void setOnBackspace(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        this.onBackspace = function0;
    }

    public final void setOnCharTyped(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        this.onCharTyped = function1;
    }

    public final void setOnClear(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        this.onClear = function0;
    }

    public final void setWriteToTargetInput(boolean z) {
        this.writeToTargetInput = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarKeyboardController(android.view.View keyboardPanel, android.widget.EditText editText, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onEnterPressed) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keyboardPanel, "keyboardPanel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onEnterPressed, "onEnterPressed");
        this.keyboardPanel = keyboardPanel;
        this.targetEditText = editText;
        this.onEnterPressed = onEnterPressed;
        this.writeToTargetInput = true;
        this.currentMode = com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.ALPHA;
        this.topRowKeys = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new kotlin.Pair[]{new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_q), new kotlin.Pair("q", "1")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_w), new kotlin.Pair("w", "2")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_e), new kotlin.Pair("e", "3")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_r), new kotlin.Pair("r", "4")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_t), new kotlin.Pair("t", "5")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_y), new kotlin.Pair("y", "6")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_u), new kotlin.Pair("u", "7")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_i), new kotlin.Pair("i", "8")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_o), new kotlin.Pair("o", "9")), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_p), new kotlin.Pair("p", "0"))});
        java.util.List<kotlin.Pair<java.lang.Integer, java.lang.String>> listListOf = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new kotlin.Pair[]{new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_a), "a"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_s), "s"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_d), "d"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_f), "f"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_g), "g"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_h), "h"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_j), "j"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_k), "k"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_l), "l"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_z), "z"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_x), "x"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_c), "c"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_v), "v"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_b), "b"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_n), "n"), new kotlin.Pair(java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_m), "m")});
        this.otherLetterKeys = listListOf;
        java.util.List<kotlin.Pair<java.lang.Integer, java.lang.String>> list = listListOf;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(java.lang.Integer.valueOf(((java.lang.Number) ((kotlin.Pair) it.next()).getFirst()).intValue()));
        }
        this.otherLetterKeyIds = kotlin.collections.CollectionsKt.toSet(arrayList);
        this.keyboardPanel.setFocusable(false);
        this.keyboardPanel.setFocusableInTouchMode(false);
        setupKeyListeners();
        setupInputTriggers();
        setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.ALPHA);
    }

    public /* synthetic */ CarKeyboardController(android.view.View view, android.widget.EditText editText, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i & 2) != 0 ? null : editText, function1);
    }

    private final void setupInputTriggers() {
        android.widget.EditText editText = this.targetEditText;
        if (editText == null) {
            return;
        }
        editText.setShowSoftInputOnFocus(false);
        editText.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.j5evo.carlink.car.CarKeyboardController.setupInputTriggers$lambda$1(this.f$0, view);
            }
        });
        editText.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.j5evo.carlink.car.CarKeyboardController.setupInputTriggers$lambda$2(this.f$0, view, motionEvent);
            }
        });
        editText.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view, boolean z) {
                com.j5evo.carlink.car.CarKeyboardController.setupInputTriggers$lambda$3(this.f$0, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupInputTriggers$lambda$1(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showKeyboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupInputTriggers$lambda$2(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view, android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 1) {
            return false;
        }
        this$0.showKeyboard();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupInputTriggers$lambda$3(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            this$0.showKeyboard();
        }
    }

    public final void showKeyboard() {
        setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.ALPHA);
        this.keyboardPanel.setVisibility(0);
    }

    public final void hideKeyboard() {
        this.keyboardPanel.setVisibility(8);
    }

    public final boolean isVisible() {
        return this.keyboardPanel.getVisibility() == 0;
    }

    private final void setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode mode) {
        this.currentMode = mode;
        android.view.View viewFindViewById = this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.keyboard_view_alpha);
        android.view.View viewFindViewById2 = this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.keyboard_view_symbols);
        android.view.View viewFindViewById3 = this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.keyboard_view_symbols_extra);
        android.widget.Button button = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_mode_switch);
        int i = com.j5evo.carlink.car.CarKeyboardController.WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            if (button == null) {
                return;
            }
            button.setText("?123");
            return;
        }
        if (i == 2) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            if (button == null) {
                return;
            }
            button.setText("ABC");
            return;
        }
        if (i != 3) {
            return;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        if (button == null) {
            return;
        }
        button.setText("ABC");
    }

    private final java.lang.CharSequence formatKeyWithSuperscript(java.lang.String letter, java.lang.String num) {
        java.lang.String str = letter + num;
        android.text.SpannableString spannableString = new android.text.SpannableString(str);
        int length = letter.length();
        int length2 = str.length();
        spannableString.setSpan(new android.text.style.SuperscriptSpan(), length, length2, 33);
        spannableString.setSpan(new android.text.style.RelativeSizeSpan(0.55f), length, length2, 33);
        spannableString.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#8E9DA8")), length, length2, 33);
        return spannableString;
    }

    private final void setupKeyListeners() {
        for (kotlin.Pair<java.lang.Integer, kotlin.Pair<java.lang.String, java.lang.String>> pair : this.topRowKeys) {
            int iIntValue = pair.component1().intValue();
            kotlin.Pair<java.lang.String, java.lang.String> pairComponent2 = pair.component2();
            final java.lang.String strComponent1 = pairComponent2.component1();
            final java.lang.String strComponent2 = pairComponent2.component2();
            android.view.View viewFindViewById = this.keyboardPanel.findViewById(iIntValue);
            if (viewFindViewById != null) {
                viewFindViewById.setFocusable(false);
                viewFindViewById.setFocusableInTouchMode(false);
                viewFindViewById.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view) {
                        com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$4(this.f$0, strComponent1, view);
                    }
                });
                viewFindViewById.setOnLongClickListener(new android.view.View.OnLongClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(android.view.View view) {
                        return com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$5(this.f$0, strComponent2, view);
                    }
                });
            }
        }
        for (kotlin.Pair<java.lang.Integer, java.lang.String> pair2 : this.otherLetterKeys) {
            int iIntValue2 = pair2.component1().intValue();
            final java.lang.String strComponent3 = pair2.component2();
            android.widget.Button button = (android.widget.Button) this.keyboardPanel.findViewById(iIntValue2);
            if (button != null) {
                button.setFocusable(false);
                button.setFocusableInTouchMode(false);
                java.lang.String upperCase = strComponent3.toUpperCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                button.setText(upperCase);
                button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view) {
                        com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$6(this.f$0, strComponent3, view);
                    }
                });
            }
        }
        android.widget.Button button2 = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_shift);
        if (button2 != null) {
            button2.setFocusable(false);
            button2.setFocusableInTouchMode(false);
            button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$8$lambda$7(this.f$0, view);
                }
            });
        }
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.Integer[]{java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_backspace), java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_backspace_sym), java.lang.Integer.valueOf(com.j5evo.carlink.R.id.key_backspace_extra)}).iterator();
        while (it.hasNext()) {
            android.widget.Button button3 = (android.widget.Button) this.keyboardPanel.findViewById(((java.lang.Number) it.next()).intValue());
            if (button3 != null) {
                button3.setFocusable(false);
                button3.setFocusableInTouchMode(false);
                button3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view) {
                        com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$11$lambda$9(this.f$0, view);
                    }
                });
                button3.setOnLongClickListener(new android.view.View.OnLongClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda12
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(android.view.View view) {
                        return com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$11$lambda$10(this.f$0, view);
                    }
                });
            }
        }
        android.widget.Button button4 = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_mode_switch);
        if (button4 != null) {
            button4.setFocusable(false);
            button4.setFocusableInTouchMode(false);
            button4.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$13$lambda$12(this.f$0, view);
                }
            });
        }
        android.widget.Button button5 = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_symbols_extra);
        if (button5 != null) {
            button5.setFocusable(false);
            button5.setFocusableInTouchMode(false);
            button5.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$15$lambda$14(this.f$0, view);
                }
            });
        }
        android.widget.Button button6 = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_symbols_first);
        if (button6 != null) {
            button6.setFocusable(false);
            button6.setFocusableInTouchMode(false);
            button6.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$17$lambda$16(this.f$0, view);
                }
            });
        }
        android.widget.Button button7 = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_hide);
        if (button7 != null) {
            button7.setFocusable(false);
            button7.setFocusableInTouchMode(false);
            button7.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$19$lambda$18(this.f$0, view);
                }
            });
        }
        android.widget.Button button8 = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_enter);
        if (button8 != null) {
            button8.setFocusable(false);
            button8.setFocusableInTouchMode(false);
            button8.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.j5evo.carlink.car.CarKeyboardController.setupKeyListeners$lambda$21$lambda$20(this.f$0, view);
                }
            });
        }
        setupAllTaggedButtons(this.keyboardPanel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$4(com.j5evo.carlink.car.CarKeyboardController this$0, java.lang.String letter, android.view.View view) {
        java.lang.String lowerCase;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(letter, "$letter");
        if (this$0.isShiftActive) {
            lowerCase = letter.toUpperCase(java.util.Locale.ROOT);
            str = "toUpperCase(...)";
        } else {
            lowerCase = letter.toLowerCase(java.util.Locale.ROOT);
            str = "toLowerCase(...)";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, str);
        this$0.appendCharacter(lowerCase);
        if (this$0.isShiftActive) {
            this$0.toggleShift();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupKeyListeners$lambda$5(com.j5evo.carlink.car.CarKeyboardController this$0, java.lang.String num, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(num, "$num");
        this$0.appendCharacter(num);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$6(com.j5evo.carlink.car.CarKeyboardController this$0, java.lang.String letter, android.view.View view) {
        java.lang.String lowerCase;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(letter, "$letter");
        if (this$0.isShiftActive) {
            lowerCase = letter.toUpperCase(java.util.Locale.ROOT);
            str = "toUpperCase(...)";
        } else {
            lowerCase = letter.toLowerCase(java.util.Locale.ROOT);
            str = "toLowerCase(...)";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, str);
        this$0.appendCharacter(lowerCase);
        if (this$0.isShiftActive) {
            this$0.toggleShift();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$8$lambda$7(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggleShift();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$11$lambda$9(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.handleBackspace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupKeyListeners$lambda$11$lambda$10(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.handleClear();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$13$lambda$12(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.currentMode == com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.ALPHA) {
            this$0.setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.SYMBOLS);
        } else {
            this$0.setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.ALPHA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$15$lambda$14(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.SYMBOLS_EXTRA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$17$lambda$16(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setMode(com.j5evo.carlink.car.CarKeyboardController.KeyboardMode.SYMBOLS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$19$lambda$18(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideKeyboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupKeyListeners$lambda$21$lambda$20(com.j5evo.carlink.car.CarKeyboardController this$0, android.view.View view) {
        java.lang.String string;
        android.text.Editable text;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        android.widget.EditText editText = this$0.targetEditText;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        this$0.hideKeyboard();
        this$0.onEnterPressed.invoke(string);
    }

    private final void setupAllTaggedButtons(android.view.View view) {
        if (view instanceof android.widget.Button) {
            android.widget.Button button = (android.widget.Button) view;
            java.lang.Object tag = button.getTag();
            final java.lang.String string = tag != null ? tag.toString() : null;
            java.lang.String str = string;
            if (str == null || str.length() == 0) {
                return;
            }
            button.setFocusable(false);
            button.setFocusableInTouchMode(false);
            if (button.getId() == com.j5evo.carlink.R.id.key_q || button.getId() == com.j5evo.carlink.R.id.key_w || button.getId() == com.j5evo.carlink.R.id.key_e || button.getId() == com.j5evo.carlink.R.id.key_r || button.getId() == com.j5evo.carlink.R.id.key_t || button.getId() == com.j5evo.carlink.R.id.key_y || button.getId() == com.j5evo.carlink.R.id.key_u || button.getId() == com.j5evo.carlink.R.id.key_i || button.getId() == com.j5evo.carlink.R.id.key_o || button.getId() == com.j5evo.carlink.R.id.key_p || this.otherLetterKeyIds.contains(java.lang.Integer.valueOf(button.getId())) || button.getId() == com.j5evo.carlink.R.id.key_enter || button.getId() == com.j5evo.carlink.R.id.key_hide || button.getId() == com.j5evo.carlink.R.id.key_mode_switch || button.getId() == com.j5evo.carlink.R.id.key_symbols_extra || button.getId() == com.j5evo.carlink.R.id.key_symbols_first || button.getId() == com.j5evo.carlink.R.id.key_backspace || button.getId() == com.j5evo.carlink.R.id.key_backspace_sym || button.getId() == com.j5evo.carlink.R.id.key_backspace_extra || button.getId() == com.j5evo.carlink.R.id.key_shift) {
                return;
            }
            view.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.car.CarKeyboardController$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view2) {
                    com.j5evo.carlink.car.CarKeyboardController.setupAllTaggedButtons$lambda$22(this.f$0, string, view2);
                }
            });
            return;
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                android.view.View childAt = viewGroup.getChildAt(i);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                setupAllTaggedButtons(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAllTaggedButtons$lambda$22(com.j5evo.carlink.car.CarKeyboardController this$0, java.lang.String str, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.appendCharacter(str);
    }

    private final void toggleShift() {
        this.isShiftActive = !this.isShiftActive;
        android.widget.Button button = (android.widget.Button) this.keyboardPanel.findViewById(com.j5evo.carlink.R.id.key_shift);
        if (button != null) {
            button.setTextColor(android.graphics.Color.parseColor(this.isShiftActive ? "#00E5FF" : "#E2E8EC"));
        }
    }

    private final void appendCharacter(java.lang.String str) {
        android.widget.EditText editText;
        if (this.writeToTargetInput && (editText = this.targetEditText) != null) {
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(editText.getSelectionStart(), 0);
            int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(this.targetEditText.getSelectionEnd(), 0);
            this.targetEditText.getText().replace(java.lang.Math.min(iCoerceAtLeast, iCoerceAtLeast2), java.lang.Math.max(iCoerceAtLeast, iCoerceAtLeast2), str, 0, str.length());
        }
        kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1 = this.onCharTyped;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    private final void handleBackspace() {
        android.widget.EditText editText;
        if (this.writeToTargetInput && (editText = this.targetEditText) != null) {
            int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(editText.getSelectionStart(), 0);
            int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(this.targetEditText.getSelectionEnd(), 0);
            if (iCoerceAtLeast != iCoerceAtLeast2) {
                this.targetEditText.getText().delete(java.lang.Math.min(iCoerceAtLeast, iCoerceAtLeast2), java.lang.Math.max(iCoerceAtLeast, iCoerceAtLeast2));
            } else if (iCoerceAtLeast > 0) {
                this.targetEditText.getText().delete(iCoerceAtLeast - 1, iCoerceAtLeast);
            }
        }
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onBackspace;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void handleClear() {
        android.widget.EditText editText;
        if (this.writeToTargetInput && (editText = this.targetEditText) != null) {
            editText.setText("");
        }
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onClear;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
