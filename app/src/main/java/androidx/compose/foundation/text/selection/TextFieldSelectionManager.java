package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: TextFieldSelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010n\u001a\u00020B2\u0006\u0010o\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020B2\b\b\u0002\u0010s\u001a\u00020!H\u0000¢\u0006\u0002\btJ\"\u0010u\u001a\u00020?2\u0006\u0010v\u001a\u00020[2\u0006\u0010w\u001a\u00020xH\u0002ø\u0001\u0000¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020WH\u0000¢\u0006\u0002\b|J\r\u0010}\u001a\u00020BH\u0000¢\u0006\u0002\b~J\u001d\u0010\u007f\u001a\u00020B2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\fH\u0000ø\u0001\u0000¢\u0006\u0003\b\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020B2\t\b\u0002\u0010\u0082\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u0085\u0001J\n\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0002J\"\u0010\u0088\u0001\u001a\u00020\f2\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J!\u0010\u008d\u0001\u001a\u00020\f2\u0007\u0010\u008e\u0001\u001a\u00020!H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0018\u0010\u0091\u0001\u001a\u00020W2\u0007\u0010\u008e\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u0094\u0001J\u000f\u0010\u0095\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0096\u0001J\u000f\u0010\u0097\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u009a\u0001J\u0013\u0010\u009b\u0001\u001a\u00020B2\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001H\u0002J\u000f\u0010\u009e\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u009f\u0001J\u0012\u0010 \u0001\u001a\u00020B2\u0007\u0010¡\u0001\u001a\u00020!H\u0002JK\u0010¢\u0001\u001a\u00020x2\u0006\u0010b\u001a\u00020?2\u0007\u0010£\u0001\u001a\u00020\f2\u0007\u0010¤\u0001\u001a\u00020!2\u0007\u0010\u008e\u0001\u001a\u00020!2\b\u0010¥\u0001\u001a\u00030¦\u00012\u0007\u0010§\u0001\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR5\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R/\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\u000205X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020B0AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u000e\u0010G\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010J\u001a\u0004\u0018\u00010KX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010P\u001a\u0004\u0018\u00010QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020WX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0004\u0018\u00010[8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR+\u0010b\u001a\u00020?2\u0006\u0010\u000b\u001a\u00020?8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010\u0013\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010h\u001a\u00020iX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010m\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006ª\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "", "undoManager", "Landroidx/compose/foundation/text/UndoManager;", "(Landroidx/compose/foundation/text/UndoManager;)V", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "getClipboardManager$foundation_release", "()Landroidx/compose/ui/platform/ClipboardManager;", "setClipboardManager$foundation_release", "(Landroidx/compose/ui/platform/ClipboardManager;)V", "<set-?>", "Landroidx/compose/ui/geometry/Offset;", "currentDragPosition", "getCurrentDragPosition-_m7T9-E", "()Landroidx/compose/ui/geometry/Offset;", "setCurrentDragPosition-_kEHs6E", "(Landroidx/compose/ui/geometry/Offset;)V", "currentDragPosition$delegate", "Landroidx/compose/runtime/MutableState;", "dragBeginOffsetInText", "", "Ljava/lang/Integer;", "dragBeginPosition", "J", "dragTotalDistance", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "", "editable", "getEditable", "()Z", "setEditable", "(Z)V", "editable$delegate", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "(Landroidx/compose/ui/focus/FocusRequester;)V", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setHapticFeedBack", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "mouseSelectionObserver", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "getMouseSelectionObserver$foundation_release", "()Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "getOffsetMapping$foundation_release", "()Landroidx/compose/ui/text/input/OffsetMapping;", "setOffsetMapping$foundation_release", "(Landroidx/compose/ui/text/input/OffsetMapping;)V", "oldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "", "getOnValueChange$foundation_release", "()Lkotlin/jvm/functions/Function1;", "setOnValueChange$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "previousRawDragOffset", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "state", "Landroidx/compose/foundation/text/TextFieldState;", "getState$foundation_release", "()Landroidx/compose/foundation/text/TextFieldState;", "setState$foundation_release", "(Landroidx/compose/foundation/text/TextFieldState;)V", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "setTextToolbar", "(Landroidx/compose/ui/platform/TextToolbar;)V", "touchSelectionObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "getTouchSelectionObserver$foundation_release", "()Landroidx/compose/foundation/text/TextDragObserver;", "transformedText", "Landroidx/compose/ui/text/AnnotatedString;", "getTransformedText$foundation_release$annotations", "()V", "getTransformedText$foundation_release", "()Landroidx/compose/ui/text/AnnotatedString;", "getUndoManager", "()Landroidx/compose/foundation/text/UndoManager;", "value", "getValue$foundation_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "setValue$foundation_release", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "value$delegate", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "getVisualTransformation$foundation_release", "()Landroidx/compose/ui/text/input/VisualTransformation;", "setVisualTransformation$foundation_release", "(Landroidx/compose/ui/text/input/VisualTransformation;)V", "contextMenuOpenAdjustment", "position", "contextMenuOpenAdjustment-k-4lQ0M", "(J)V", "copy", "cancelSelection", "copy$foundation_release", "createTextFieldValue", "annotatedString", "selection", "Landroidx/compose/ui/text/TextRange;", "createTextFieldValue-FDrldGo", "(Landroidx/compose/ui/text/AnnotatedString;J)Landroidx/compose/ui/text/input/TextFieldValue;", "cursorDragObserver", "cursorDragObserver$foundation_release", "cut", "cut$foundation_release", "deselect", "deselect-_kEHs6E$foundation_release", "enterSelectionMode", "showFloatingToolbar", "enterSelectionMode$foundation_release", "exitSelectionMode", "exitSelectionMode$foundation_release", "getContentRect", "Landroidx/compose/ui/geometry/Rect;", "getCursorPosition", "density", "Landroidx/compose/ui/unit/Density;", "getCursorPosition-tuRUvjQ$foundation_release", "(Landroidx/compose/ui/unit/Density;)J", "getHandlePosition", "isStartHandle", "getHandlePosition-tuRUvjQ$foundation_release", "(Z)J", "handleDragObserver", "handleDragObserver$foundation_release", "hideSelectionToolbar", "hideSelectionToolbar$foundation_release", "isTextChanged", "isTextChanged$foundation_release", "paste", "paste$foundation_release", "selectAll", "selectAll$foundation_release", "setHandleState", "handleState", "Landroidx/compose/foundation/text/HandleState;", "showSelectionToolbar", "showSelectionToolbar$foundation_release", "updateFloatingToolbar", "show", "updateSelection", "currentPosition", "isStartOfSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "isTouchBasedSelection", "updateSelection-8UEBfa8", "(Landroidx/compose/ui/text/input/TextFieldValue;JZZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldSelectionManager {
    public static final int $stable = 8;
    private androidx.compose.ui.platform.ClipboardManager clipboardManager;

    /* JADX INFO: renamed from: currentDragPosition$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState currentDragPosition;
    private java.lang.Integer dragBeginOffsetInText;
    private long dragBeginPosition;
    private long dragTotalDistance;

    /* JADX INFO: renamed from: draggingHandle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState draggingHandle;

    /* JADX INFO: renamed from: editable$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState editable;
    private androidx.compose.ui.focus.FocusRequester focusRequester;
    private androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
    private final androidx.compose.foundation.text.selection.MouseSelectionObserver mouseSelectionObserver;
    private androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private androidx.compose.ui.text.input.TextFieldValue oldValue;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> onValueChange;
    private int previousRawDragOffset;
    private androidx.compose.foundation.text.selection.SelectionLayout previousSelectionLayout;
    private androidx.compose.foundation.text.TextFieldState state;
    private androidx.compose.ui.platform.TextToolbar textToolbar;
    private final androidx.compose.foundation.text.TextDragObserver touchSelectionObserver;
    private final androidx.compose.foundation.text.UndoManager undoManager;

    /* JADX INFO: renamed from: value$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState value;
    private androidx.compose.ui.text.input.VisualTransformation visualTransformation;

    /* JADX WARN: Multi-variable type inference failed */
    public TextFieldSelectionManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void getTransformedText$foundation_release$annotations() {
    }

    /* JADX INFO: renamed from: getClipboardManager$foundation_release, reason: from getter */
    public final androidx.compose.ui.platform.ClipboardManager getClipboardManager() {
        return this.clipboardManager;
    }

    public final androidx.compose.ui.focus.FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    public final androidx.compose.ui.hapticfeedback.HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    /* JADX INFO: renamed from: getMouseSelectionObserver$foundation_release, reason: from getter */
    public final androidx.compose.foundation.text.selection.MouseSelectionObserver getMouseSelectionObserver() {
        return this.mouseSelectionObserver;
    }

    /* JADX INFO: renamed from: getOffsetMapping$foundation_release, reason: from getter */
    public final androidx.compose.ui.text.input.OffsetMapping getOffsetMapping() {
        return this.offsetMapping;
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> getOnValueChange$foundation_release() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: getState$foundation_release, reason: from getter */
    public final androidx.compose.foundation.text.TextFieldState getState() {
        return this.state;
    }

    public final androidx.compose.ui.platform.TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    /* JADX INFO: renamed from: getTouchSelectionObserver$foundation_release, reason: from getter */
    public final androidx.compose.foundation.text.TextDragObserver getTouchSelectionObserver() {
        return this.touchSelectionObserver;
    }

    public final androidx.compose.foundation.text.UndoManager getUndoManager() {
        return this.undoManager;
    }

    /* JADX INFO: renamed from: getVisualTransformation$foundation_release, reason: from getter */
    public final androidx.compose.ui.text.input.VisualTransformation getVisualTransformation() {
        return this.visualTransformation;
    }

    public final void setClipboardManager$foundation_release(androidx.compose.ui.platform.ClipboardManager clipboardManager) {
        this.clipboardManager = clipboardManager;
    }

    public final void setFocusRequester(androidx.compose.ui.focus.FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    public final void setHapticFeedBack(androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedback) {
        this.hapticFeedBack = hapticFeedback;
    }

    public final void setOffsetMapping$foundation_release(androidx.compose.ui.text.input.OffsetMapping offsetMapping) {
        this.offsetMapping = offsetMapping;
    }

    public final void setOnValueChange$foundation_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> function1) {
        this.onValueChange = function1;
    }

    public final void setState$foundation_release(androidx.compose.foundation.text.TextFieldState textFieldState) {
        this.state = textFieldState;
    }

    public final void setTextToolbar(androidx.compose.ui.platform.TextToolbar textToolbar) {
        this.textToolbar = textToolbar;
    }

    public final void setVisualTransformation$foundation_release(androidx.compose.ui.text.input.VisualTransformation visualTransformation) {
        this.visualTransformation = visualTransformation;
    }

    public TextFieldSelectionManager(androidx.compose.foundation.text.UndoManager undoManager) {
        this.undoManager = undoManager;
        this.offsetMapping = androidx.compose.foundation.text.ValidatingOffsetMappingKt.getValidatingEmptyOffsetMappingIdentity();
        this.onValueChange = new kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$onValueChange$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.text.input.TextFieldValue textFieldValue) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.text.input.TextFieldValue textFieldValue) {
                invoke2(textFieldValue);
                return kotlin.Unit.INSTANCE;
            }
        };
        this.value = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new androidx.compose.ui.text.input.TextFieldValue((java.lang.String) null, 0L, (androidx.compose.ui.text.TextRange) null, 7, (kotlin.jvm.internal.DefaultConstructorMarker) null), null, 2, null);
        this.visualTransformation = androidx.compose.ui.text.input.VisualTransformation.INSTANCE.getNone();
        this.editable = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
        this.dragBeginPosition = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        this.dragTotalDistance = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        this.draggingHandle = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.currentDragPosition = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.previousRawDragOffset = -1;
        this.oldValue = new androidx.compose.ui.text.input.TextFieldValue((java.lang.String) null, 0L, (androidx.compose.ui.text.TextRange) null, 7, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        this.touchSelectionObserver = new androidx.compose.foundation.text.TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDown-k-4lQ0M */
            public void mo968onDownk4lQ0M(long point) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onUp() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onStart-k-4lQ0M */
            public void mo970onStartk4lQ0M(long startPoint) {
                androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
                androidx.compose.foundation.text.TextLayoutResultProxy layoutResult2;
                if (this.this$0.getDraggingHandle() != null) {
                    return;
                }
                this.this$0.setDraggingHandle(androidx.compose.foundation.text.Handle.SelectionEnd);
                this.this$0.previousRawDragOffset = -1;
                this.this$0.hideSelectionToolbar$foundation_release();
                androidx.compose.foundation.text.TextFieldState state = this.this$0.getState();
                if (state == null || (layoutResult2 = state.getLayoutResult()) == null || !layoutResult2.m1003isPositionOnTextk4lQ0M(startPoint)) {
                    androidx.compose.foundation.text.TextFieldState state2 = this.this$0.getState();
                    if (state2 != null && (layoutResult = state2.getLayoutResult()) != null) {
                        androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                        int iTransformedToOriginal = textFieldSelectionManager.getOffsetMapping().transformedToOriginal(androidx.compose.foundation.text.TextLayoutResultProxy.m1001getOffsetForPosition3MmeM6k$default(layoutResult, startPoint, false, 2, null));
                        androidx.compose.ui.text.input.TextFieldValue textFieldValueM1120createTextFieldValueFDrldGo = textFieldSelectionManager.m1120createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation_release().getAnnotatedString(), androidx.compose.ui.text.TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal));
                        textFieldSelectionManager.enterSelectionMode$foundation_release(false);
                        textFieldSelectionManager.setHandleState(androidx.compose.foundation.text.HandleState.Cursor);
                        androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack = textFieldSelectionManager.getHapticFeedBack();
                        if (hapticFeedBack != null) {
                            hapticFeedBack.mo4145performHapticFeedbackCdsT49E(androidx.compose.ui.hapticfeedback.HapticFeedbackType.INSTANCE.m4154getTextHandleMove5zf0vsI());
                        }
                        textFieldSelectionManager.getOnValueChange$foundation_release().invoke(textFieldValueM1120createTextFieldValueFDrldGo);
                    }
                } else {
                    if (this.this$0.getValue$foundation_release().getText().length() == 0) {
                        return;
                    }
                    this.this$0.enterSelectionMode$foundation_release(false);
                    androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                    this.this$0.dragBeginOffsetInText = java.lang.Integer.valueOf(androidx.compose.ui.text.TextRange.m5295getStartimpl(textFieldSelectionManager2.m1123updateSelection8UEBfa8(androidx.compose.ui.text.input.TextFieldValue.m5529copy3r_uNRQ$default(textFieldSelectionManager2.getValue$foundation_release(), (androidx.compose.ui.text.AnnotatedString) null, androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE(), (androidx.compose.ui.text.TextRange) null, 5, (java.lang.Object) null), startPoint, true, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate(), true)));
                }
                this.this$0.dragBeginPosition = startPoint;
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager3 = this.this$0;
                textFieldSelectionManager3.m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset.m3222boximpl(textFieldSelectionManager3.dragBeginPosition));
                this.this$0.dragTotalDistance = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
            }

            /* JADX WARN: Code duplicated, block: B:18:0x00af  */
            /* JADX WARN: Code duplicated, block: B:20:0x00b5  */
            /* JADX WARN: Code duplicated, block: B:21:0x00ba  */
            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDrag-k-4lQ0M */
            public void mo969onDragk4lQ0M(long delta) {
                androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
                java.lang.Integer num;
                int iM1002getOffsetForPosition3MmeM6k;
                long jM1123updateSelection8UEBfa8;
                androidx.compose.foundation.text.selection.SelectionAdjustment characterWithWordAccelerate;
                if (this.this$0.getValue$foundation_release().getText().length() == 0) {
                    return;
                }
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.dragTotalDistance = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(textFieldSelectionManager.dragTotalDistance, delta);
                androidx.compose.foundation.text.TextFieldState state = this.this$0.getState();
                if (state != null && (layoutResult = state.getLayoutResult()) != null) {
                    androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                    textFieldSelectionManager2.m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance)));
                    if (textFieldSelectionManager2.dragBeginOffsetInText != null) {
                        num = textFieldSelectionManager2.dragBeginOffsetInText;
                        if (num != null) {
                            iM1002getOffsetForPosition3MmeM6k = num.intValue();
                        } else {
                            iM1002getOffsetForPosition3MmeM6k = layoutResult.m1002getOffsetForPosition3MmeM6k(textFieldSelectionManager2.dragBeginPosition, false);
                        }
                        androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E);
                        int iM1002getOffsetForPosition3MmeM6k2 = layoutResult.m1002getOffsetForPosition3MmeM6k(offsetM1126getCurrentDragPosition_m7T9E.getPackedValue(), false);
                        if (textFieldSelectionManager2.dragBeginOffsetInText != null) {
                        }
                        androidx.compose.ui.text.input.TextFieldValue value$foundation_release = textFieldSelectionManager2.getValue$foundation_release();
                        androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E2 = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E2);
                        jM1123updateSelection8UEBfa8 = textFieldSelectionManager2.m1123updateSelection8UEBfa8(value$foundation_release, offsetM1126getCurrentDragPosition_m7T9E2.getPackedValue(), false, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate(), true);
                    } else {
                        androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E3 = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E3);
                        if (layoutResult.m1003isPositionOnTextk4lQ0M(offsetM1126getCurrentDragPosition_m7T9E3.getPackedValue())) {
                            num = textFieldSelectionManager2.dragBeginOffsetInText;
                            if (num != null) {
                                iM1002getOffsetForPosition3MmeM6k = num.intValue();
                            } else {
                                iM1002getOffsetForPosition3MmeM6k = layoutResult.m1002getOffsetForPosition3MmeM6k(textFieldSelectionManager2.dragBeginPosition, false);
                            }
                            androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E4 = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E4);
                            int iM1002getOffsetForPosition3MmeM6k3 = layoutResult.m1002getOffsetForPosition3MmeM6k(offsetM1126getCurrentDragPosition_m7T9E4.getPackedValue(), false);
                            if (textFieldSelectionManager2.dragBeginOffsetInText != null && iM1002getOffsetForPosition3MmeM6k == iM1002getOffsetForPosition3MmeM6k3) {
                                return;
                            }
                            androidx.compose.ui.text.input.TextFieldValue value$foundation_release2 = textFieldSelectionManager2.getValue$foundation_release();
                            androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E5 = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E5);
                            jM1123updateSelection8UEBfa8 = textFieldSelectionManager2.m1123updateSelection8UEBfa8(value$foundation_release2, offsetM1126getCurrentDragPosition_m7T9E5.getPackedValue(), false, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate(), true);
                        } else {
                            int iTransformedToOriginal = textFieldSelectionManager2.getOffsetMapping().transformedToOriginal(androidx.compose.foundation.text.TextLayoutResultProxy.m1001getOffsetForPosition3MmeM6k$default(layoutResult, textFieldSelectionManager2.dragBeginPosition, false, 2, null));
                            androidx.compose.ui.text.input.OffsetMapping offsetMapping = textFieldSelectionManager2.getOffsetMapping();
                            androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E6 = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E6);
                            if (iTransformedToOriginal == offsetMapping.transformedToOriginal(androidx.compose.foundation.text.TextLayoutResultProxy.m1001getOffsetForPosition3MmeM6k$default(layoutResult, offsetM1126getCurrentDragPosition_m7T9E6.getPackedValue(), false, 2, null))) {
                                characterWithWordAccelerate = androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getNone();
                            } else {
                                characterWithWordAccelerate = androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate();
                            }
                            androidx.compose.ui.text.input.TextFieldValue value$foundation_release3 = textFieldSelectionManager2.getValue$foundation_release();
                            androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E7 = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E7);
                            jM1123updateSelection8UEBfa8 = textFieldSelectionManager2.m1123updateSelection8UEBfa8(value$foundation_release3, offsetM1126getCurrentDragPosition_m7T9E7.getPackedValue(), false, false, characterWithWordAccelerate, true);
                        }
                    }
                    androidx.compose.ui.text.TextRange.m5283boximpl(jM1123updateSelection8UEBfa8);
                }
                this.this$0.updateFloatingToolbar(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                this.this$0.setDraggingHandle(null);
                this.this$0.m1122setCurrentDragPosition_kEHs6E(null);
                this.this$0.updateFloatingToolbar(true);
                this.this$0.dragBeginOffsetInText = null;
            }
        };
        this.mouseSelectionObserver = new androidx.compose.foundation.text.selection.MouseSelectionObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1
            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public void onDragDone() {
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onExtend-k-4lQ0M */
            public boolean mo1042onExtendk4lQ0M(long downPosition) {
                androidx.compose.foundation.text.TextFieldState state = this.this$0.getState();
                if (state == null || state.getLayoutResult() == null) {
                    return false;
                }
                this.this$0.previousRawDragOffset = -1;
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.m1123updateSelection8UEBfa8(textFieldSelectionManager.getValue$foundation_release(), downPosition, false, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getNone(), false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M */
            public boolean mo1043onExtendDragk4lQ0M(long dragPosition) {
                androidx.compose.foundation.text.TextFieldState state;
                if (this.this$0.getValue$foundation_release().getText().length() == 0 || (state = this.this$0.getState()) == null || state.getLayoutResult() == null) {
                    return false;
                }
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.m1123updateSelection8UEBfa8(textFieldSelectionManager.getValue$foundation_release(), dragPosition, false, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getNone(), false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onStart-3MmeM6k */
            public boolean mo1044onStart3MmeM6k(long downPosition, androidx.compose.foundation.text.selection.SelectionAdjustment adjustment) {
                androidx.compose.foundation.text.TextFieldState state;
                if (this.this$0.getValue$foundation_release().getText().length() == 0 || (state = this.this$0.getState()) == null || state.getLayoutResult() == null) {
                    return false;
                }
                androidx.compose.ui.focus.FocusRequester focusRequester = this.this$0.getFocusRequester();
                if (focusRequester != null) {
                    focusRequester.requestFocus();
                }
                this.this$0.dragBeginPosition = downPosition;
                this.this$0.previousRawDragOffset = -1;
                androidx.compose.foundation.text.selection.TextFieldSelectionManager.enterSelectionMode$foundation_release$default(this.this$0, false, 1, null);
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.m1123updateSelection8UEBfa8(textFieldSelectionManager.getValue$foundation_release(), this.this$0.dragBeginPosition, true, false, adjustment, false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onDrag-3MmeM6k */
            public boolean mo1041onDrag3MmeM6k(long dragPosition, androidx.compose.foundation.text.selection.SelectionAdjustment adjustment) {
                androidx.compose.foundation.text.TextFieldState state;
                if (this.this$0.getValue$foundation_release().getText().length() == 0 || (state = this.this$0.getState()) == null || state.getLayoutResult() == null) {
                    return false;
                }
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.m1123updateSelection8UEBfa8(textFieldSelectionManager.getValue$foundation_release(), dragPosition, false, false, adjustment, false);
                return true;
            }
        };
    }

    public /* synthetic */ TextFieldSelectionManager(androidx.compose.foundation.text.UndoManager undoManager, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : undoManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.compose.ui.text.input.TextFieldValue getValue$foundation_release() {
        return (androidx.compose.ui.text.input.TextFieldValue) this.value.getValue();
    }

    public final androidx.compose.ui.text.AnnotatedString getTransformedText$foundation_release() {
        androidx.compose.foundation.text.TextDelegate textDelegate;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState == null || (textDelegate = textFieldState.getTextDelegate()) == null) {
            return null;
        }
        return textDelegate.getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEditable() {
        return ((java.lang.Boolean) this.editable.getValue()).booleanValue();
    }

    public final void setEditable(boolean z) {
        this.editable.setValue(java.lang.Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.compose.foundation.text.Handle getDraggingHandle() {
        return (androidx.compose.foundation.text.Handle) this.draggingHandle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final androidx.compose.ui.geometry.Offset m1126getCurrentDragPosition_m7T9E() {
        return (androidx.compose.ui.geometry.Offset) this.currentDragPosition.getValue();
    }

    public final androidx.compose.foundation.text.TextDragObserver handleDragObserver$foundation_release(final boolean isStartHandle) {
        return new androidx.compose.foundation.text.TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onStart-k-4lQ0M */
            public void mo970onStartk4lQ0M(long startPoint) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDown-k-4lQ0M */
            public void mo968onDownk4lQ0M(long point) {
                androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
                this.this$0.setDraggingHandle(isStartHandle ? androidx.compose.foundation.text.Handle.SelectionStart : androidx.compose.foundation.text.Handle.SelectionEnd);
                long jM1068getAdjustedCoordinatesk4lQ0M = androidx.compose.foundation.text.selection.SelectionHandlesKt.m1068getAdjustedCoordinatesk4lQ0M(this.this$0.m1128getHandlePositiontuRUvjQ$foundation_release(isStartHandle));
                androidx.compose.foundation.text.TextFieldState state = this.this$0.getState();
                if (state == null || (layoutResult = state.getLayoutResult()) == null) {
                    return;
                }
                long jM1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release = layoutResult.m1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release(jM1068getAdjustedCoordinatesk4lQ0M);
                this.this$0.dragBeginPosition = jM1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release;
                this.this$0.m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset.m3222boximpl(jM1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release));
                this.this$0.dragTotalDistance = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
                this.this$0.previousRawDragOffset = -1;
                androidx.compose.foundation.text.TextFieldState state2 = this.this$0.getState();
                if (state2 != null) {
                    state2.setInTouchMode(true);
                }
                this.this$0.updateFloatingToolbar(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onUp() {
                this.this$0.setDraggingHandle(null);
                this.this$0.m1122setCurrentDragPosition_kEHs6E(null);
                this.this$0.updateFloatingToolbar(true);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDrag-k-4lQ0M */
            public void mo969onDragk4lQ0M(long delta) {
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.dragTotalDistance = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(textFieldSelectionManager.dragTotalDistance, delta);
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                textFieldSelectionManager2.m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, this.this$0.dragTotalDistance)));
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager3 = this.this$0;
                androidx.compose.ui.text.input.TextFieldValue value$foundation_release = textFieldSelectionManager3.getValue$foundation_release();
                androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E = this.this$0.m1126getCurrentDragPosition_m7T9E();
                kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E);
                textFieldSelectionManager3.m1123updateSelection8UEBfa8(value$foundation_release, offsetM1126getCurrentDragPosition_m7T9E.getPackedValue(), false, isStartHandle, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate(), true);
                this.this$0.updateFloatingToolbar(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                this.this$0.setDraggingHandle(null);
                this.this$0.m1122setCurrentDragPosition_kEHs6E(null);
                this.this$0.updateFloatingToolbar(true);
            }
        };
    }

    public final androidx.compose.foundation.text.TextDragObserver cursorDragObserver$foundation_release() {
        return new androidx.compose.foundation.text.TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDown-k-4lQ0M */
            public void mo968onDownk4lQ0M(long point) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onUp() {
                this.this$0.setDraggingHandle(null);
                this.this$0.m1122setCurrentDragPosition_kEHs6E(null);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onStart-k-4lQ0M */
            public void mo970onStartk4lQ0M(long startPoint) {
                androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
                long jM1068getAdjustedCoordinatesk4lQ0M = androidx.compose.foundation.text.selection.SelectionHandlesKt.m1068getAdjustedCoordinatesk4lQ0M(this.this$0.m1128getHandlePositiontuRUvjQ$foundation_release(true));
                androidx.compose.foundation.text.TextFieldState state = this.this$0.getState();
                if (state == null || (layoutResult = state.getLayoutResult()) == null) {
                    return;
                }
                long jM1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release = layoutResult.m1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release(jM1068getAdjustedCoordinatesk4lQ0M);
                this.this$0.dragBeginPosition = jM1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release;
                this.this$0.m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset.m3222boximpl(jM1005translateInnerToDecorationCoordinatesMKHz9U$foundation_release));
                this.this$0.dragTotalDistance = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
                this.this$0.setDraggingHandle(androidx.compose.foundation.text.Handle.Cursor);
                this.this$0.updateFloatingToolbar(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDrag-k-4lQ0M */
            public void mo969onDragk4lQ0M(long delta) {
                androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
                androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.dragTotalDistance = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(textFieldSelectionManager.dragTotalDistance, delta);
                androidx.compose.foundation.text.TextFieldState state = this.this$0.getState();
                if (state == null || (layoutResult = state.getLayoutResult()) == null) {
                    return;
                }
                androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                textFieldSelectionManager2.m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance)));
                androidx.compose.ui.text.input.OffsetMapping offsetMapping = textFieldSelectionManager2.getOffsetMapping();
                androidx.compose.ui.geometry.Offset offsetM1126getCurrentDragPosition_m7T9E = textFieldSelectionManager2.m1126getCurrentDragPosition_m7T9E();
                kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM1126getCurrentDragPosition_m7T9E);
                int iTransformedToOriginal = offsetMapping.transformedToOriginal(androidx.compose.foundation.text.TextLayoutResultProxy.m1001getOffsetForPosition3MmeM6k$default(layoutResult, offsetM1126getCurrentDragPosition_m7T9E.getPackedValue(), false, 2, null));
                long jTextRange = androidx.compose.ui.text.TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal);
                if (androidx.compose.ui.text.TextRange.m5288equalsimpl0(jTextRange, textFieldSelectionManager2.getValue$foundation_release().getSelection())) {
                    return;
                }
                androidx.compose.foundation.text.TextFieldState state2 = textFieldSelectionManager2.getState();
                if ((state2 == null || state2.isInTouchMode()) && (hapticFeedBack = textFieldSelectionManager2.getHapticFeedBack()) != null) {
                    hapticFeedBack.mo4145performHapticFeedbackCdsT49E(androidx.compose.ui.hapticfeedback.HapticFeedbackType.INSTANCE.m4154getTextHandleMove5zf0vsI());
                }
                textFieldSelectionManager2.getOnValueChange$foundation_release().invoke(textFieldSelectionManager2.m1120createTextFieldValueFDrldGo(textFieldSelectionManager2.getValue$foundation_release().getAnnotatedString(), jTextRange));
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                this.this$0.setDraggingHandle(null);
                this.this$0.m1122setCurrentDragPosition_kEHs6E(null);
            }
        };
    }

    public static /* synthetic */ void enterSelectionMode$foundation_release$default(androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        textFieldSelectionManager.enterSelectionMode$foundation_release(z);
    }

    public final void enterSelectionMode$foundation_release(boolean showFloatingToolbar) {
        androidx.compose.ui.focus.FocusRequester focusRequester;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState != null && !textFieldState.getHasFocus() && (focusRequester = this.focusRequester) != null) {
            focusRequester.requestFocus();
        }
        this.oldValue = getValue$foundation_release();
        updateFloatingToolbar(showFloatingToolbar);
        setHandleState(androidx.compose.foundation.text.HandleState.Selection);
    }

    public final void exitSelectionMode$foundation_release() {
        updateFloatingToolbar(false);
        setHandleState(androidx.compose.foundation.text.HandleState.None);
    }

    /* JADX INFO: renamed from: deselect-_kEHs6E$foundation_release$default, reason: not valid java name */
    public static /* synthetic */ void m1121deselect_kEHs6E$foundation_release$default(androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager, androidx.compose.ui.geometry.Offset offset, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            offset = null;
        }
        textFieldSelectionManager.m1125deselect_kEHs6E$foundation_release(offset);
    }

    /* JADX INFO: renamed from: deselect-_kEHs6E$foundation_release, reason: not valid java name */
    public final void m1125deselect_kEHs6E$foundation_release(androidx.compose.ui.geometry.Offset position) {
        androidx.compose.foundation.text.HandleState handleState;
        int iM5292getMaximpl;
        if (!androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(getValue$foundation_release().getSelection())) {
            androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
            androidx.compose.foundation.text.TextLayoutResultProxy layoutResult = textFieldState != null ? textFieldState.getLayoutResult() : null;
            if (position != null && layoutResult != null) {
                iM5292getMaximpl = this.offsetMapping.transformedToOriginal(androidx.compose.foundation.text.TextLayoutResultProxy.m1001getOffsetForPosition3MmeM6k$default(layoutResult, position.getPackedValue(), false, 2, null));
            } else {
                iM5292getMaximpl = androidx.compose.ui.text.TextRange.m5292getMaximpl(getValue$foundation_release().getSelection());
            }
            this.onValueChange.invoke(androidx.compose.ui.text.input.TextFieldValue.m5529copy3r_uNRQ$default(getValue$foundation_release(), (androidx.compose.ui.text.AnnotatedString) null, androidx.compose.ui.text.TextRangeKt.TextRange(iM5292getMaximpl), (androidx.compose.ui.text.TextRange) null, 5, (java.lang.Object) null));
        }
        if (position != null && getValue$foundation_release().getText().length() > 0) {
            handleState = androidx.compose.foundation.text.HandleState.Cursor;
        } else {
            handleState = androidx.compose.foundation.text.HandleState.None;
        }
        setHandleState(handleState);
        updateFloatingToolbar(false);
    }

    public static /* synthetic */ void copy$foundation_release$default(androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        textFieldSelectionManager.copy$foundation_release(z);
    }

    public final void copy$foundation_release(boolean cancelSelection) {
        if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(getValue$foundation_release().getSelection())) {
            return;
        }
        androidx.compose.ui.platform.ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setText(androidx.compose.ui.text.input.TextFieldValueKt.getSelectedText(getValue$foundation_release()));
        }
        if (cancelSelection) {
            int iM5292getMaximpl = androidx.compose.ui.text.TextRange.m5292getMaximpl(getValue$foundation_release().getSelection());
            this.onValueChange.invoke(m1120createTextFieldValueFDrldGo(getValue$foundation_release().getAnnotatedString(), androidx.compose.ui.text.TextRangeKt.TextRange(iM5292getMaximpl, iM5292getMaximpl)));
            setHandleState(androidx.compose.foundation.text.HandleState.None);
        }
    }

    public final void paste$foundation_release() {
        androidx.compose.ui.text.AnnotatedString text;
        androidx.compose.ui.platform.ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (text = clipboardManager.getText()) == null) {
            return;
        }
        androidx.compose.ui.text.AnnotatedString annotatedStringPlus = androidx.compose.ui.text.input.TextFieldValueKt.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()).plus(text).plus(androidx.compose.ui.text.input.TextFieldValueKt.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()));
        int iM5293getMinimpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(getValue$foundation_release().getSelection()) + text.length();
        this.onValueChange.invoke(m1120createTextFieldValueFDrldGo(annotatedStringPlus, androidx.compose.ui.text.TextRangeKt.TextRange(iM5293getMinimpl, iM5293getMinimpl)));
        setHandleState(androidx.compose.foundation.text.HandleState.None);
        androidx.compose.foundation.text.UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.forceNextSnapshot();
        }
    }

    public final void cut$foundation_release() {
        if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(getValue$foundation_release().getSelection())) {
            return;
        }
        androidx.compose.ui.platform.ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setText(androidx.compose.ui.text.input.TextFieldValueKt.getSelectedText(getValue$foundation_release()));
        }
        androidx.compose.ui.text.AnnotatedString annotatedStringPlus = androidx.compose.ui.text.input.TextFieldValueKt.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()).plus(androidx.compose.ui.text.input.TextFieldValueKt.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()));
        int iM5293getMinimpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(getValue$foundation_release().getSelection());
        this.onValueChange.invoke(m1120createTextFieldValueFDrldGo(annotatedStringPlus, androidx.compose.ui.text.TextRangeKt.TextRange(iM5293getMinimpl, iM5293getMinimpl)));
        setHandleState(androidx.compose.foundation.text.HandleState.None);
        androidx.compose.foundation.text.UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.forceNextSnapshot();
        }
    }

    public final void selectAll$foundation_release() {
        androidx.compose.ui.text.input.TextFieldValue textFieldValueM1120createTextFieldValueFDrldGo = m1120createTextFieldValueFDrldGo(getValue$foundation_release().getAnnotatedString(), androidx.compose.ui.text.TextRangeKt.TextRange(0, getValue$foundation_release().getText().length()));
        this.onValueChange.invoke(textFieldValueM1120createTextFieldValueFDrldGo);
        this.oldValue = androidx.compose.ui.text.input.TextFieldValue.m5529copy3r_uNRQ$default(this.oldValue, (androidx.compose.ui.text.AnnotatedString) null, textFieldValueM1120createTextFieldValueFDrldGo.getSelection(), (androidx.compose.ui.text.TextRange) null, 5, (java.lang.Object) null);
        enterSelectionMode$foundation_release(true);
    }

    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ$foundation_release, reason: not valid java name */
    public final long m1128getHandlePositiontuRUvjQ$foundation_release(boolean isStartHandle) {
        androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
        androidx.compose.ui.text.TextLayoutResult value;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState == null || (layoutResult = textFieldState.getLayoutResult()) == null || (value = layoutResult.getValue()) == null) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        }
        androidx.compose.ui.text.AnnotatedString transformedText$foundation_release = getTransformedText$foundation_release();
        if (transformedText$foundation_release == null) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(transformedText$foundation_release.getText(), value.getLayoutInput().getText().getText())) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        }
        long selection = getValue$foundation_release().getSelection();
        return androidx.compose.foundation.text.selection.TextSelectionDelegateKt.getSelectionHandleCoordinates(value, this.offsetMapping.originalToTransformed(isStartHandle ? androidx.compose.ui.text.TextRange.m5295getStartimpl(selection) : androidx.compose.ui.text.TextRange.m5290getEndimpl(selection)), isStartHandle, androidx.compose.ui.text.TextRange.m5294getReversedimpl(getValue$foundation_release().getSelection()));
    }

    /* JADX INFO: renamed from: getCursorPosition-tuRUvjQ$foundation_release, reason: not valid java name */
    public final long m1127getCursorPositiontuRUvjQ$foundation_release(androidx.compose.ui.unit.Density density) {
        int iOriginalToTransformed = this.offsetMapping.originalToTransformed(androidx.compose.ui.text.TextRange.m5295getStartimpl(getValue$foundation_release().getSelection()));
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        androidx.compose.foundation.text.TextLayoutResultProxy layoutResult = textFieldState != null ? textFieldState.getLayoutResult() : null;
        kotlin.jvm.internal.Intrinsics.checkNotNull(layoutResult);
        androidx.compose.ui.text.TextLayoutResult value = layoutResult.getValue();
        androidx.compose.ui.geometry.Rect cursorRect = value.getCursorRect(kotlin.ranges.RangesKt.coerceIn(iOriginalToTransformed, 0, value.getLayoutInput().getText().length()));
        return androidx.compose.ui.geometry.OffsetKt.Offset(cursorRect.getLeft() + (density.mo377toPx0680j_4(androidx.compose.foundation.text.TextFieldCursorKt.getDefaultCursorThickness()) / 2), cursorRect.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFloatingToolbar(boolean show) {
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState != null) {
            textFieldState.setShowFloatingToolbar(show);
        }
        if (show) {
            showSelectionToolbar$foundation_release();
        } else {
            hideSelectionToolbar$foundation_release();
        }
    }

    public final void showSelectionToolbar$foundation_release() {
        androidx.compose.ui.platform.ClipboardManager clipboardManager;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState == null || textFieldState.isInTouchMode()) {
            boolean z = this.visualTransformation instanceof androidx.compose.ui.text.input.PasswordVisualTransformation;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(getValue$foundation_release().getSelection()) || z) ? null : new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    invoke2();
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    androidx.compose.foundation.text.selection.TextFieldSelectionManager.copy$foundation_release$default(this.this$0, false, 1, null);
                    this.this$0.hideSelectionToolbar$foundation_release();
                }
            };
            kotlin.jvm.functions.Function0<kotlin.Unit> function1 = (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(getValue$foundation_release().getSelection()) || !getEditable() || z) ? null : new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    invoke2();
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.cut$foundation_release();
                    this.this$0.hideSelectionToolbar$foundation_release();
                }
            };
            kotlin.jvm.functions.Function0<kotlin.Unit> function2 = (getEditable() && (clipboardManager = this.clipboardManager) != null && clipboardManager.hasText()) ? new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    invoke2();
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.paste$foundation_release();
                    this.this$0.hideSelectionToolbar$foundation_release();
                }
            } : null;
            kotlin.jvm.functions.Function0<kotlin.Unit> function3 = androidx.compose.ui.text.TextRange.m5291getLengthimpl(getValue$foundation_release().getSelection()) != getValue$foundation_release().getText().length() ? new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    invoke2();
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.selectAll$foundation_release();
                }
            } : null;
            androidx.compose.ui.platform.TextToolbar textToolbar = this.textToolbar;
            if (textToolbar != null) {
                textToolbar.showMenu(getContentRect(), function0, function2, function1, function3);
            }
        }
    }

    public final void hideSelectionToolbar$foundation_release() {
        androidx.compose.ui.platform.TextToolbar textToolbar;
        androidx.compose.ui.platform.TextToolbar textToolbar2 = this.textToolbar;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != androidx.compose.ui.platform.TextToolbarStatus.Shown || (textToolbar = this.textToolbar) == null) {
            return;
        }
        textToolbar.hide();
    }

    /* JADX INFO: renamed from: contextMenuOpenAdjustment-k-4lQ0M, reason: not valid java name */
    public final void m1124contextMenuOpenAdjustmentk4lQ0M(long position) {
        androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState == null || (layoutResult = textFieldState.getLayoutResult()) == null) {
            return;
        }
        if (androidx.compose.ui.text.TextRange.m5286containsimpl(getValue$foundation_release().getSelection(), androidx.compose.foundation.text.TextLayoutResultProxy.m1001getOffsetForPosition3MmeM6k$default(layoutResult, position, false, 2, null))) {
            return;
        }
        this.previousRawDragOffset = -1;
        m1123updateSelection8UEBfa8(getValue$foundation_release(), position, true, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getWord(), false);
    }

    public final boolean isTextChanged$foundation_release() {
        return !kotlin.jvm.internal.Intrinsics.areEqual(this.oldValue.getText(), getValue$foundation_release().getText());
    }

    private final androidx.compose.ui.geometry.Rect getContentRect() {
        float fM3234getYimpl;
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates;
        androidx.compose.ui.text.TextLayoutResult value;
        androidx.compose.ui.geometry.Rect cursorRect;
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates2;
        androidx.compose.ui.text.TextLayoutResult value2;
        androidx.compose.ui.geometry.Rect cursorRect2;
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates3;
        androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates4;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState != null) {
            if (!(!textFieldState.getIsLayoutResultStale())) {
                textFieldState = null;
            }
            if (textFieldState != null) {
                int iOriginalToTransformed = this.offsetMapping.originalToTransformed(androidx.compose.ui.text.TextRange.m5295getStartimpl(getValue$foundation_release().getSelection()));
                int iOriginalToTransformed2 = this.offsetMapping.originalToTransformed(androidx.compose.ui.text.TextRange.m5290getEndimpl(getValue$foundation_release().getSelection()));
                androidx.compose.foundation.text.TextFieldState textFieldState2 = this.state;
                long jM3249getZeroF1C5BW0 = (textFieldState2 == null || (layoutCoordinates4 = textFieldState2.getLayoutCoordinates()) == null) ? androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0() : layoutCoordinates4.mo4753localToRootMKHz9U(m1128getHandlePositiontuRUvjQ$foundation_release(true));
                androidx.compose.foundation.text.TextFieldState textFieldState3 = this.state;
                long jM3249getZeroF1C5BW1 = (textFieldState3 == null || (layoutCoordinates3 = textFieldState3.getLayoutCoordinates()) == null) ? androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0() : layoutCoordinates3.mo4753localToRootMKHz9U(m1128getHandlePositiontuRUvjQ$foundation_release(false));
                androidx.compose.foundation.text.TextFieldState textFieldState4 = this.state;
                float fM3234getYimpl2 = 0.0f;
                if (textFieldState4 == null || (layoutCoordinates2 = textFieldState4.getLayoutCoordinates()) == null) {
                    fM3234getYimpl = 0.0f;
                } else {
                    androidx.compose.foundation.text.TextLayoutResultProxy layoutResult = textFieldState.getLayoutResult();
                    fM3234getYimpl = androidx.compose.ui.geometry.Offset.m3234getYimpl(layoutCoordinates2.mo4753localToRootMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, (layoutResult == null || (value2 = layoutResult.getValue()) == null || (cursorRect2 = value2.getCursorRect(iOriginalToTransformed)) == null) ? 0.0f : cursorRect2.getTop())));
                }
                androidx.compose.foundation.text.TextFieldState textFieldState5 = this.state;
                if (textFieldState5 != null && (layoutCoordinates = textFieldState5.getLayoutCoordinates()) != null) {
                    androidx.compose.foundation.text.TextLayoutResultProxy layoutResult2 = textFieldState.getLayoutResult();
                    fM3234getYimpl2 = androidx.compose.ui.geometry.Offset.m3234getYimpl(layoutCoordinates.mo4753localToRootMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, (layoutResult2 == null || (value = layoutResult2.getValue()) == null || (cursorRect = value.getCursorRect(iOriginalToTransformed2)) == null) ? 0.0f : cursorRect.getTop())));
                }
                return new androidx.compose.ui.geometry.Rect(java.lang.Math.min(androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3249getZeroF1C5BW0), androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3249getZeroF1C5BW1)), java.lang.Math.min(fM3234getYimpl, fM3234getYimpl2), java.lang.Math.max(androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3249getZeroF1C5BW0), androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3249getZeroF1C5BW1)), java.lang.Math.max(androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3249getZeroF1C5BW0), androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3249getZeroF1C5BW1)) + (androidx.compose.ui.unit.Dp.m5795constructorimpl(25) * textFieldState.getTextDelegate().getDensity().getDensity()));
            }
        }
        return androidx.compose.ui.geometry.Rect.INSTANCE.getZero();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateSelection-8UEBfa8, reason: not valid java name */
    public final long m1123updateSelection8UEBfa8(androidx.compose.ui.text.input.TextFieldValue value, long currentPosition, boolean isStartOfSelection, boolean isStartHandle, androidx.compose.foundation.text.selection.SelectionAdjustment adjustment, boolean isTouchBasedSelection) {
        androidx.compose.foundation.text.TextLayoutResultProxy layoutResult;
        androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedback;
        int i;
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState == null || (layoutResult = textFieldState.getLayoutResult()) == null) {
            return androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE();
        }
        long jTextRange = androidx.compose.ui.text.TextRangeKt.TextRange(this.offsetMapping.originalToTransformed(androidx.compose.ui.text.TextRange.m5295getStartimpl(value.getSelection())), this.offsetMapping.originalToTransformed(androidx.compose.ui.text.TextRange.m5290getEndimpl(value.getSelection())));
        int iM1002getOffsetForPosition3MmeM6k = layoutResult.m1002getOffsetForPosition3MmeM6k(currentPosition, false);
        int iM5295getStartimpl = (isStartHandle || isStartOfSelection) ? iM1002getOffsetForPosition3MmeM6k : androidx.compose.ui.text.TextRange.m5295getStartimpl(jTextRange);
        int iM5290getEndimpl = (!isStartHandle || isStartOfSelection) ? iM1002getOffsetForPosition3MmeM6k : androidx.compose.ui.text.TextRange.m5290getEndimpl(jTextRange);
        androidx.compose.foundation.text.selection.SelectionLayout selectionLayout = this.previousSelectionLayout;
        int i2 = -1;
        if (!isStartOfSelection && selectionLayout != null && (i = this.previousRawDragOffset) != -1) {
            i2 = i;
        }
        androidx.compose.foundation.text.selection.SelectionLayout selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA = androidx.compose.foundation.text.selection.SelectionLayoutKt.m1071getTextFieldSelectionLayoutRcvTLA(layoutResult.getValue(), iM5295getStartimpl, iM5290getEndimpl, i2, jTextRange, isStartOfSelection, isStartHandle);
        if (!selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(selectionLayout)) {
            return value.getSelection();
        }
        this.previousSelectionLayout = selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA;
        this.previousRawDragOffset = iM1002getOffsetForPosition3MmeM6k;
        androidx.compose.foundation.text.selection.Selection selectionAdjust = adjustment.adjust(selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA);
        long jTextRange2 = androidx.compose.ui.text.TextRangeKt.TextRange(this.offsetMapping.transformedToOriginal(selectionAdjust.getStart().getOffset()), this.offsetMapping.transformedToOriginal(selectionAdjust.getEnd().getOffset()));
        if (androidx.compose.ui.text.TextRange.m5288equalsimpl0(jTextRange2, value.getSelection())) {
            return value.getSelection();
        }
        boolean z = androidx.compose.ui.text.TextRange.m5294getReversedimpl(jTextRange2) != androidx.compose.ui.text.TextRange.m5294getReversedimpl(value.getSelection()) && androidx.compose.ui.text.TextRange.m5288equalsimpl0(androidx.compose.ui.text.TextRangeKt.TextRange(androidx.compose.ui.text.TextRange.m5290getEndimpl(jTextRange2), androidx.compose.ui.text.TextRange.m5295getStartimpl(jTextRange2)), value.getSelection());
        boolean z2 = androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(jTextRange2) && androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(value.getSelection());
        if (isTouchBasedSelection && value.getText().length() > 0 && !z && !z2 && (hapticFeedback = this.hapticFeedBack) != null) {
            hapticFeedback.mo4145performHapticFeedbackCdsT49E(androidx.compose.ui.hapticfeedback.HapticFeedbackType.INSTANCE.m4154getTextHandleMove5zf0vsI());
        }
        androidx.compose.ui.text.input.TextFieldValue textFieldValueM1120createTextFieldValueFDrldGo = m1120createTextFieldValueFDrldGo(value.getAnnotatedString(), jTextRange2);
        this.onValueChange.invoke(textFieldValueM1120createTextFieldValueFDrldGo);
        setHandleState(androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(textFieldValueM1120createTextFieldValueFDrldGo.getSelection()) ? androidx.compose.foundation.text.HandleState.Cursor : androidx.compose.foundation.text.HandleState.Selection);
        androidx.compose.foundation.text.TextFieldState textFieldState2 = this.state;
        if (textFieldState2 != null) {
            textFieldState2.setInTouchMode(isTouchBasedSelection);
        }
        androidx.compose.foundation.text.TextFieldState textFieldState3 = this.state;
        if (textFieldState3 != null) {
            textFieldState3.setShowSelectionHandleStart(androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this, true));
        }
        androidx.compose.foundation.text.TextFieldState textFieldState4 = this.state;
        if (textFieldState4 != null) {
            textFieldState4.setShowSelectionHandleEnd(androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this, false));
        }
        return jTextRange2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHandleState(androidx.compose.foundation.text.HandleState handleState) {
        androidx.compose.foundation.text.TextFieldState textFieldState = this.state;
        if (textFieldState != null) {
            if (textFieldState.getHandleState() == handleState) {
                textFieldState = null;
            }
            if (textFieldState != null) {
                textFieldState.setHandleState(handleState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createTextFieldValue-FDrldGo, reason: not valid java name */
    public final androidx.compose.ui.text.input.TextFieldValue m1120createTextFieldValueFDrldGo(androidx.compose.ui.text.AnnotatedString annotatedString, long selection) {
        return new androidx.compose.ui.text.input.TextFieldValue(annotatedString, selection, (androidx.compose.ui.text.TextRange) null, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    public final void setValue$foundation_release(androidx.compose.ui.text.input.TextFieldValue textFieldValue) {
        this.value.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingHandle(androidx.compose.foundation.text.Handle handle) {
        this.draggingHandle.setValue(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    public final void m1122setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset offset) {
        this.currentDragPosition.setValue(offset);
    }
}
