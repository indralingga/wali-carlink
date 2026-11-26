package androidx.compose.foundation.text2.input.internal.selection;

/* JADX INFO: compiled from: TextFieldSelectionState.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\b\u0010Z\u001a\u00020[H\u0002J\u0010\u0010\\\u001a\u00020[2\b\b\u0002\u0010]\u001a\u00020\tJ\u0006\u0010^\u001a\u00020[J\u0006\u0010_\u001a\u00020[J\u0006\u0010`\u001a\u00020[J\b\u0010a\u001a\u00020\u001eH\u0002J\u001d\u0010b\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\tH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bd\u0010eJ\u0010\u0010f\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\tH\u0002J<\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020:2\u0006\u0010j\u001a\u00020:2\b\u0010k\u001a\u0004\u0018\u00010h2\u0006\u0010c\u001a\u00020\t2\u0006\u0010l\u001a\u00020mH\u0002ø\u0001\u0000¢\u0006\u0004\bn\u0010oJ\b\u0010p\u001a\u00020[H\u0002J\b\u0010q\u001a\u00020[H\u0002J\u000e\u0010r\u001a\u00020[H\u0086@¢\u0006\u0002\u0010sJ\u000e\u0010t\u001a\u00020[H\u0082@¢\u0006\u0002\u0010sJ\u000e\u0010u\u001a\u00020[H\u0082@¢\u0006\u0002\u0010sJ\u0006\u0010v\u001a\u00020[J\u0010\u0010w\u001a\u00020[2\u0006\u0010x\u001a\u00020\u001eH\u0002J6\u0010y\u001a\u00020[2\u0006\u00102\u001a\u0002032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020R2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\"\u0010z\u001a\u00020[2\u0006\u0010{\u001a\u00020#2\u0006\u0010|\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b}\u0010~JN\u0010\u007f\u001a\u00020h2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0082\u0001\u001a\u00020:2\u0007\u0010\u0083\u0001\u001a\u00020:2\u0006\u0010c\u001a\u00020\t2\u0006\u0010l\u001a\u00020m2\t\b\u0002\u0010\u0084\u0001\u001a\u00020\tH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020[2\u0006\u0010T\u001a\u00020SJ\u0015\u0010\u0088\u0001\u001a\u00020[*\u00030\u0089\u0001H\u0086@¢\u0006\u0003\u0010\u008a\u0001J\u0015\u0010\u008b\u0001\u001a\u00020[*\u00030\u0089\u0001H\u0082@¢\u0006\u0003\u0010\u008a\u0001J\u001d\u0010\u008c\u0001\u001a\u00020[*\u00030\u0089\u00012\u0006\u0010c\u001a\u00020\tH\u0082@¢\u0006\u0003\u0010\u008d\u0001J%\u0010\u008e\u0001\u001a\u00020[*\u00030\u0089\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u0001H\u0082@¢\u0006\u0003\u0010\u0091\u0001J5\u0010\u0092\u0001\u001a\u00020[*\u00030\u0089\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u00012\u000e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u0001H\u0082@¢\u0006\u0003\u0010\u0094\u0001J\u0015\u0010\u0095\u0001\u001a\u00020[*\u00030\u0089\u0001H\u0082@¢\u0006\u0003\u0010\u008a\u0001J\u001d\u0010\u0096\u0001\u001a\u00020[*\u00030\u0089\u00012\u0006\u0010c\u001a\u00020\tH\u0086@¢\u0006\u0003\u0010\u008d\u0001J5\u0010\u0097\u0001\u001a\u00020[*\u00030\u0089\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u00012\u000e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u0001H\u0086@¢\u0006\u0003\u0010\u0094\u0001R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010#8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0018\u001a\u0004\b.\u0010\u0016R\u0017\u00100\u001a\u00020\u00108Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b1\u0010\u0012R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001b\"\u0004\b4\u00105R+\u00106\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010*\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u00105R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010=\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bA\u0010*\u001a\u0004\b>\u0010\u0012\"\u0004\b?\u0010@R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010B\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010*\u001a\u0004\bC\u0010\u001b\"\u0004\bD\u00105R1\u0010F\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bI\u0010*\u001a\u0004\bG\u0010\u0012\"\u0004\bH\u0010@R\u001b\u0010J\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0018\u001a\u0004\bK\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010M\u001a\u0004\u0018\u00010N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010T\u001a\u00020S2\u0006\u0010\"\u001a\u00020S8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010*\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0098\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "", "textFieldState", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "density", "Landroidx/compose/ui/unit/Density;", "enabled", "", "readOnly", "isFocused", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/ui/unit/Density;ZZZ)V", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "currentContentVisibleOffset", "Landroidx/compose/ui/geometry/Offset;", "getCurrentContentVisibleOffset-F1C5BW0", "()J", "cursorHandle", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldHandleState;", "getCursorHandle", "()Landroidx/compose/foundation/text2/input/internal/selection/TextFieldHandleState;", "cursorHandle$delegate", "Landroidx/compose/runtime/State;", "cursorHandleInBounds", "getCursorHandleInBounds", "()Z", "cursorHandleInBounds$delegate", "cursorRect", "Landroidx/compose/ui/geometry/Rect;", "getCursorRect", "()Landroidx/compose/ui/geometry/Rect;", "cursorRect$delegate", "<set-?>", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "Landroidx/compose/runtime/MutableState;", "editable", "getEditable", "endSelectionHandle", "getEndSelectionHandle", "endSelectionHandle$delegate", "handleDragPosition", "getHandleDragPosition-F1C5BW0", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setFocused", "(Z)V", "isInTouchMode", "setInTouchMode", "isInTouchMode$delegate", "previousRawDragOffset", "", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "rawHandleDragPosition", "getRawHandleDragPosition-F1C5BW0", "setRawHandleDragPosition-k-4lQ0M", "(J)V", "rawHandleDragPosition$delegate", "showCursorHandle", "getShowCursorHandle", "setShowCursorHandle", "showCursorHandle$delegate", "startContentVisibleOffset", "getStartContentVisibleOffset-F1C5BW0", "setStartContentVisibleOffset-k-4lQ0M", "startContentVisibleOffset$delegate", "startSelectionHandle", "getStartSelectionHandle", "startSelectionHandle$delegate", "textLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getTextLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;", "textToolbarState", "getTextToolbarState", "()Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;", "setTextToolbarState", "(Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;)V", "textToolbarState$delegate", "clearHandleDragging", "", "copy", "cancelSelection", "cut", "deselect", "dispose", "getContentRect", "getHandlePosition", "isStartHandle", "getHandlePosition-tuRUvjQ", "(Z)J", "getSelectionHandleState", "getTextFieldSelection", "Landroidx/compose/ui/text/TextRange;", "rawStartOffset", "rawEndOffset", "previousSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "getTextFieldSelection-qeG_v_k", "(IILandroidx/compose/ui/text/TextRange;ZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)J", "hideTextToolbar", "markStartContentVisibleOffset", "observeChanges", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeTextChanges", "observeTextToolbarVisibility", "paste", "showTextToolbar", "contentRect", "update", "updateHandleDragging", "handle", "position", "updateHandleDragging-Uv8p0NA", "(Landroidx/compose/foundation/text/Handle;J)V", "updateSelection", "textFieldCharSequence", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "startOffset", "endOffset", "allowPreviousSelectionCollapsed", "updateSelection-QNhciaU", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;IIZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "updateTextToolbarState", "cursorHandleGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectCursorHandleDragGestures", "detectSelectionHandleDragGestures", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTextFieldLongPressAndAfterDrag", "requestFocus", "Lkotlin/Function0;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTextFieldTapGestures", "showKeyboard", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTouchMode", "selectionHandleGestures", "textFieldGestures", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldSelectionState {
    public static final int $stable = 8;
    private androidx.compose.ui.platform.ClipboardManager clipboardManager;
    private androidx.compose.ui.unit.Density density;
    private boolean enabled;
    private androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
    private boolean isFocused;
    private androidx.compose.foundation.text.selection.SelectionLayout previousSelectionLayout;
    private boolean readOnly;
    private final androidx.compose.foundation.text2.input.internal.TransformedTextFieldState textFieldState;
    private final androidx.compose.foundation.text2.input.internal.TextLayoutState textLayoutState;
    private androidx.compose.ui.platform.TextToolbar textToolbar;

    /* JADX INFO: renamed from: isInTouchMode$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState isInTouchMode = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: startContentVisibleOffset$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState startContentVisibleOffset = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0()), null, 2, null);

    /* JADX INFO: renamed from: rawHandleDragPosition$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState rawHandleDragPosition = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0()), null, 2, null);

    /* JADX INFO: renamed from: draggingHandle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState draggingHandle = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: showCursorHandle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState showCursorHandle = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: textToolbarState$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState textToolbarState = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None, null, 2, null);
    private int previousRawDragOffset = -1;

    /* JADX INFO: renamed from: cursorHandle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State cursorHandle = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState invoke() {
            androidx.compose.foundation.text2.input.TextFieldCharSequence text = this.this$0.textFieldState.getText();
            if (!this.this$0.getShowCursorHandle() || !androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(text.getSelectionInChars()) || text.length() <= 0 || (this.this$0.getDraggingHandle() != androidx.compose.foundation.text.Handle.Cursor && !this.this$0.getCursorHandleInBounds())) {
                return androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState.INSTANCE.getHidden();
            }
            return new androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState(true, this.this$0.getCursorRect().m3260getBottomCenterF1C5BW0(), androidx.compose.ui.text.style.ResolvedTextDirection.Ltr, false, null);
        }
    });

    /* JADX INFO: renamed from: cursorHandleInBounds$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State cursorHandleInBounds = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy(), new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleInBounds$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final java.lang.Boolean invoke() {
            androidx.compose.ui.geometry.Rect rectVisibleBounds;
            androidx.compose.runtime.snapshots.Snapshot.Companion companion = androidx.compose.runtime.snapshots.Snapshot.INSTANCE;
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState = this.this$0;
            androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = companion.createNonObservableSnapshot();
            try {
                androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                try {
                    long jM3260getBottomCenterF1C5BW0 = textFieldSelectionState.getCursorRect().m3260getBottomCenterF1C5BW0();
                    snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    snapshotCreateNonObservableSnapshot.dispose();
                    androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates = this.this$0.getTextLayoutCoordinates();
                    return java.lang.Boolean.valueOf((textLayoutCoordinates == null || (rectVisibleBounds = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(textLayoutCoordinates)) == null) ? false : androidx.compose.foundation.text.selection.SelectionManagerKt.m1105containsInclusiveUv8p0NA(rectVisibleBounds, jM3260getBottomCenterF1C5BW0));
                } catch (java.lang.Throwable th) {
                    snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                snapshotCreateNonObservableSnapshot.dispose();
                throw th2;
            }
        }
    });

    /* JADX INFO: renamed from: cursorRect$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State cursorRect = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorRect$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.geometry.Rect invoke() {
            float right;
            androidx.compose.ui.text.TextLayoutResult layoutResult = this.this$0.textLayoutState.getLayoutResult();
            if (layoutResult == null) {
                return androidx.compose.ui.geometry.Rect.INSTANCE.getZero();
            }
            androidx.compose.foundation.text2.input.TextFieldCharSequence text = this.this$0.textFieldState.getText();
            if (!androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(text.getSelectionInChars())) {
                return androidx.compose.ui.geometry.Rect.INSTANCE.getZero();
            }
            androidx.compose.ui.geometry.Rect cursorRect = layoutResult.getCursorRect(androidx.compose.ui.text.TextRange.m5295getStartimpl(text.getSelectionInChars()));
            float fMo377toPx0680j_4 = this.this$0.density.mo377toPx0680j_4(androidx.compose.foundation.text.TextFieldCursorKt.getDefaultCursorThickness());
            if (layoutResult.getLayoutInput().getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Ltr) {
                right = cursorRect.getLeft() + (fMo377toPx0680j_4 / 2);
            } else {
                right = cursorRect.getRight() - (fMo377toPx0680j_4 / 2);
            }
            float f = fMo377toPx0680j_4 / 2;
            float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.ranges.RangesKt.coerceAtMost(right, androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutResult.getSize()) - f), f);
            return new androidx.compose.ui.geometry.Rect(fCoerceAtLeast - f, cursorRect.getTop(), fCoerceAtLeast + f, cursorRect.getBottom());
        }
    });

    /* JADX INFO: renamed from: startSelectionHandle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State startSelectionHandle = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$startSelectionHandle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState invoke() {
            return this.this$0.getSelectionHandleState(true);
        }
    });

    /* JADX INFO: renamed from: endSelectionHandle$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.State endSelectionHandle = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$endSelectionHandle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState invoke() {
            return this.this$0.getSelectionHandleState(false);
        }
    });

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0}, l = {498}, m = "detectCursorHandleDragGestures", n = {"this", "cursorDragStart", "cursorDragDelta"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.detectCursorHandleDragGestures(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0, 0}, l = {740}, m = "detectSelectionHandleDragGestures", n = {"this", "dragBeginPosition", "dragTotalDistance", "handle"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C03431 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;

        C03431(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.detectSelectionHandleDragGestures(null, false, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0}, l = {393}, m = "observeChanges", n = {"this"}, s = {"L$0"})
    static final class C03551 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        C03551(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.observeChanges(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getEditable() {
        return this.enabled && !this.readOnly;
    }

    /* JADX INFO: renamed from: isFocused, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    public final void setFocused(boolean z) {
        this.isFocused = z;
    }

    public TextFieldSelectionState(androidx.compose.foundation.text2.input.internal.TransformedTextFieldState transformedTextFieldState, androidx.compose.foundation.text2.input.internal.TextLayoutState textLayoutState, androidx.compose.ui.unit.Density density, boolean z, boolean z2, boolean z3) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.density = density;
        this.enabled = z;
        this.readOnly = z2;
        this.isFocused = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInTouchMode(boolean z) {
        this.isInTouchMode.setValue(java.lang.Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInTouchMode() {
        return ((java.lang.Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getStartContentVisibleOffset-F1C5BW0, reason: not valid java name */
    private final long m1247getStartContentVisibleOffsetF1C5BW0() {
        return ((androidx.compose.ui.geometry.Offset) this.startContentVisibleOffset.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setStartContentVisibleOffset-k-4lQ0M, reason: not valid java name */
    private final void m1250setStartContentVisibleOffsetk4lQ0M(long j) {
        this.startContentVisibleOffset.setValue(androidx.compose.ui.geometry.Offset.m3222boximpl(j));
    }

    /* JADX INFO: renamed from: getCurrentContentVisibleOffset-F1C5BW0, reason: not valid java name */
    private final long m1244getCurrentContentVisibleOffsetF1C5BW0() {
        androidx.compose.ui.geometry.Rect rectVisibleBounds;
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
        return (textLayoutCoordinates == null || (rectVisibleBounds = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(textLayoutCoordinates)) == null) ? androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0() : rectVisibleBounds.m3268getTopLeftF1C5BW0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getRawHandleDragPosition-F1C5BW0, reason: not valid java name */
    private final long m1246getRawHandleDragPositionF1C5BW0() {
        return ((androidx.compose.ui.geometry.Offset) this.rawHandleDragPosition.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: setRawHandleDragPosition-k-4lQ0M, reason: not valid java name */
    private final void m1249setRawHandleDragPositionk4lQ0M(long j) {
        this.rawHandleDragPosition.setValue(androidx.compose.ui.geometry.Offset.m3222boximpl(j));
    }

    /* JADX INFO: renamed from: getHandleDragPosition-F1C5BW0, reason: not valid java name */
    public final long m1254getHandleDragPositionF1C5BW0() {
        if (androidx.compose.ui.geometry.OffsetKt.m3254isUnspecifiedk4lQ0M(m1246getRawHandleDragPositionF1C5BW0())) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        }
        if (androidx.compose.ui.geometry.OffsetKt.m3254isUnspecifiedk4lQ0M(m1247getStartContentVisibleOffsetF1C5BW0())) {
            return androidx.compose.foundation.text2.input.internal.TextLayoutStateKt.m1212fromDecorationToTextLayoutUv8p0NA(this.textLayoutState, m1246getRawHandleDragPositionF1C5BW0());
        }
        return androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(m1246getRawHandleDragPositionF1C5BW0(), m1244getCurrentContentVisibleOffsetF1C5BW0()), m1247getStartContentVisibleOffsetF1C5BW0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.compose.foundation.text.Handle getDraggingHandle() {
        return (androidx.compose.foundation.text.Handle) this.draggingHandle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getShowCursorHandle() {
        return ((java.lang.Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowCursorHandle(boolean z) {
        this.showCursorHandle.setValue(java.lang.Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.compose.foundation.text2.input.internal.selection.TextToolbarState getTextToolbarState() {
        return (androidx.compose.foundation.text2.input.internal.selection.TextToolbarState) this.textToolbarState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.layout.LayoutCoordinates getTextLayoutCoordinates() {
        androidx.compose.ui.layout.LayoutCoordinates textLayoutNodeCoordinates = this.textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null || !textLayoutNodeCoordinates.isAttached()) {
            return null;
        }
        return textLayoutNodeCoordinates;
    }

    public final void update(androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack, androidx.compose.ui.platform.ClipboardManager clipboardManager, androidx.compose.ui.platform.TextToolbar textToolbar, androidx.compose.ui.unit.Density density, boolean enabled, boolean readOnly) {
        if (!enabled) {
            hideTextToolbar();
        }
        this.hapticFeedBack = hapticFeedBack;
        this.clipboardManager = clipboardManager;
        this.textToolbar = textToolbar;
        this.density = density;
        this.enabled = enabled;
        this.readOnly = readOnly;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_cursorHandleGestures;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_cursorHandleGestures = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2 anonymousClass2 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.new AnonymousClass2(this.$this_cursorHandleGestures, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.TYPE_PIVOT_TARGET}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_cursorHandleGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass1(this.this$0, this.$this_cursorHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectTouchMode(this.$this_cursorHandleGestures, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1, null);
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.C00742(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1, null);
                return kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass3(this.$this_cursorHandleGestures, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, null), 1, null);
            }
            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
        static final class C00742 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00742(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.C00742> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_cursorHandleGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.C00742(this.this$0, this.$this_cursorHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.C00742) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectCursorHandleDragGestures(this.$this_cursorHandleGestures, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", f = "TextFieldSelectionState.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass3> continuation) {
                super(2, continuation);
                this.$this_cursorHandleGestures = pointerInputScope;
                this.this$0 = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass3(this.$this_cursorHandleGestures, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2.AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    final androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState = this.this$0;
                    this.label = 1;
                    if (androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.3.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.geometry.Offset offset) {
                            m1255invokek4lQ0M(offset.getPackedValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                        public final void m1255invokek4lQ0M(long j) {
                            androidx.compose.foundation.text2.input.internal.selection.TextToolbarState textToolbarState;
                            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                            if (textFieldSelectionState2.getTextToolbarState() == androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Cursor) {
                                textToolbarState = androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None;
                            } else {
                                textToolbarState = androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Cursor;
                            }
                            textFieldSelectionState2.setTextToolbarState(textToolbarState);
                        }
                    }, this, 7, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    public final java.lang.Object cursorHandleGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCoroutineScope = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass2(pointerInputScope, null), continuation);
        return objCoroutineScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C03632 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $requestFocus;
        final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $showKeyboard;
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_textFieldGestures;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03632(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632> continuation) {
            super(2, continuation);
            this.$this_textFieldGestures = pointerInputScope;
            this.$requestFocus = function0;
            this.$showKeyboard = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632 c03632 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.new C03632(this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, continuation);
            c03632.L$0 = obj;
            return c03632;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_textFieldGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_textFieldGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass1(this.this$0, this.$this_textFieldGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectTouchMode(this.$this_textFieldGestures, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_textFieldGestures, null), 1, null);
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.C00782(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, null), 1, null);
                return kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass3(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_textFieldGestures, this.$requestFocus, null), 1, null);
            }
            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {347}, m = "invokeSuspend", n = {}, s = {})
        static final class C00782 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $requestFocus;
            final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $showKeyboard;
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_textFieldGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00782(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.C00782> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_textFieldGestures = pointerInputScope;
                this.$requestFocus = function0;
                this.$showKeyboard = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.C00782(this.this$0, this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.C00782) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectTextFieldTapGestures(this.$this_textFieldGestures, this.$requestFocus, this.$showKeyboard, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$3", f = "TextFieldSelectionState.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $requestFocus;
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_textFieldGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_textFieldGestures = pointerInputScope;
                this.$requestFocus = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass3(this.this$0, this.$this_textFieldGestures, this.$requestFocus, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632.AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectTextFieldLongPressAndAfterDrag(this.$this_textFieldGestures, this.$requestFocus, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    public final java.lang.Object textFieldGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCoroutineScope = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03632(pointerInputScope, function0, function1, null), continuation);
        return objCoroutineScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C03622 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job>, java.lang.Object> {
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_selectionHandleGestures;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03622(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, boolean z, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622> continuation) {
            super(2, continuation);
            this.$this_selectionHandleGestures = pointerInputScope;
            this.$isStartHandle = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622 c03622 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.new C03622(this.$this_selectionHandleGestures, this.$isStartHandle, continuation);
            c03622.L$0 = obj;
            return c03622;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_selectionHandleGestures = pointerInputScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass1(this.this$0, this.$this_selectionHandleGestures, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectTouchMode(this.$this_selectionHandleGestures, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_selectionHandleGestures, null), 1, null);
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.C00762(this.$this_selectionHandleGestures, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$isStartHandle, null), 1, null);
                return kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, kotlinx.coroutines.CoroutineStart.UNDISPATCHED, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass3(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, this.$this_selectionHandleGestures, this.$isStartHandle, null), 1, null);
            }
            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
        static final class C00762 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ boolean $isStartHandle;
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00762(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, boolean z, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.C00762> continuation) {
                super(2, continuation);
                this.$this_selectionHandleGestures = pointerInputScope;
                this.this$0 = textFieldSelectionState;
                this.$isStartHandle = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.C00762(this.$this_selectionHandleGestures, this.this$0, this.$isStartHandle, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.C00762) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    final androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState = this.this$0;
                    final boolean z = this.$isStartHandle;
                    androidx.compose.foundation.text2.input.internal.selection.TapOnPosition tapOnPosition = new androidx.compose.foundation.text2.input.internal.selection.TapOnPosition() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.1
                        @Override // androidx.compose.foundation.text2.input.internal.selection.TapOnPosition
                        /* JADX INFO: renamed from: onEvent-k-4lQ0M */
                        public final void mo1227onEventk4lQ0M(long j) {
                            androidx.compose.foundation.text.Handle handle;
                            textFieldSelectionState.markStartContentVisibleOffset();
                            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                            if (z) {
                                handle = androidx.compose.foundation.text.Handle.SelectionStart;
                            } else {
                                handle = androidx.compose.foundation.text.Handle.SelectionEnd;
                            }
                            textFieldSelectionState2.m1251updateHandleDraggingUv8p0NA(handle, androidx.compose.foundation.text.selection.SelectionHandlesKt.m1068getAdjustedCoordinatesk4lQ0M(textFieldSelectionState.m1245getHandlePositiontuRUvjQ(z)));
                        }
                    };
                    final androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState2 = this.this$0;
                    this.label = 1;
                    if (androidx.compose.foundation.text2.input.internal.selection.PressDownGestureKt.detectPressDownGesture(pointerInputScope, tapOnPosition, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.2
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
                            textFieldSelectionState2.clearHandleDragging();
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
                return kotlin.Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3", f = "TextFieldSelectionState.kt", i = {}, l = {382}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ boolean $isStartHandle;
            final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, boolean z, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
                this.$this_selectionHandleGestures = pointerInputScope;
                this.$isStartHandle = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass3(this.this$0, this.$this_selectionHandleGestures, this.$isStartHandle, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622.AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.detectSelectionHandleDragGestures(this.$this_selectionHandleGestures, this.$isStartHandle, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    public final java.lang.Object selectionHandleGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, boolean z, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCoroutineScope = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03622(pointerInputScope, z, null), continuation);
        return objCoroutineScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object observeChanges(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) throws java.lang.Throwable {
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03551 c03551;
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
        if (continuation instanceof androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03551) {
            c03551 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03551) continuation;
            if ((c03551.label & Integer.MIN_VALUE) != 0) {
                c03551.label -= Integer.MIN_VALUE;
            } else {
                c03551 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03551(continuation);
            }
        } else {
            c03551 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03551(continuation);
        }
        java.lang.Object obj = c03551.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03551.label;
        if (i != 0) {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textFieldSelectionState = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState) c03551.L$0;
            try {
                kotlin.ResultKt.throwOnFailure(obj);
                textFieldSelectionState.setShowCursorHandle(false);
                if (textFieldSelectionState.getTextToolbarState() != androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None) {
                    textFieldSelectionState.hideTextToolbar();
                }
                return kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th) {
                th = th;
                textFieldSelectionState.setShowCursorHandle(false);
                if (textFieldSelectionState.getTextToolbarState() != androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None) {
                    textFieldSelectionState.hideTextToolbar();
                }
                throw th;
            }
        }
        kotlin.ResultKt.throwOnFailure(obj);
        try {
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562 c03562 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562(null);
            c03551.L$0 = this;
            c03551.label = 1;
            if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(c03562, c03551) == coroutine_suspended) {
                return coroutine_suspended;
            }
            textFieldSelectionState = this;
            textFieldSelectionState.setShowCursorHandle(false);
            if (textFieldSelectionState.getTextToolbarState() != androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None) {
                textFieldSelectionState.hideTextToolbar();
            }
            return kotlin.Unit.INSTANCE;
        } catch (java.lang.Throwable th2) {
            th = th2;
            textFieldSelectionState = this;
            textFieldSelectionState.setShowCursorHandle(false);
            if (textFieldSelectionState.getTextToolbarState() != androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None) {
                textFieldSelectionState.hideTextToolbar();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2", f = "TextFieldSelectionState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C03562 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;

        C03562(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562 c03562 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.new C03562(continuation);
            c03562.L$0 = obj;
            return c03562;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$1", f = "TextFieldSelectionState.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.observeTextChanges(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.AnonymousClass1(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, null), 3, null);
                return kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.C00752(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this, null), 3, null);
            }
            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$2", f = "TextFieldSelectionState.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, s = {})
        static final class C00752 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            int label;
            final /* synthetic */ androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00752(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.C00752> continuation) {
                super(2, continuation);
                this.this$0 = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                return new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.C00752(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03562.C00752) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.observeTextToolbarVisibility(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    public final void updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState textToolbarState) {
        setTextToolbarState(textToolbarState);
    }

    public final void dispose() {
        hideTextToolbar();
        this.textToolbar = null;
        this.clipboardManager = null;
        this.hapticFeedBack = null;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTouchMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", f = "TextFieldSelectionState.kt", i = {0}, l = {androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.TYPE_WAVE_PHASE}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
    static final class C03542 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;

        C03542(kotlin.coroutines.Continuation<? super androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03542> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03542 c03542 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.new C03542(continuation);
            c03542.L$0 = obj;
            return c03542;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03542) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0036 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:12:0x0037  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:13:0x003c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r1 = r6.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                r3 = r1
                r1 = r0
                r0 = r6
                goto L3c
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r7
                r1 = r7
                r7 = r6
            L27:
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r3 = r1.awaitPointerEvent(r3, r4)
                if (r3 != r0) goto L37
                return r0
            L37:
                r5 = r0
                r0 = r7
                r7 = r3
                r3 = r1
                r1 = r5
            L3c:
                androidx.compose.ui.input.pointer.PointerEvent r7 = (androidx.compose.ui.input.pointer.PointerEvent) r7
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r4 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this
                boolean r7 = androidx.compose.foundation.text.selection.SelectionGesturesKt.isPrecisePointer(r7)
                r7 = r7 ^ r2
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.access$setInTouchMode(r4, r7)
                r7 = r0
                r0 = r1
                r1 = r3
                goto L27
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03542.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object detectTouchMode(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03542(null), continuation);
        return objAwaitPointerEventScope == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object detectTextFieldTapGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, final kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objDetectTapAndDoubleTap = androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt.detectTapAndDoubleTap(pointerInputScope, new androidx.compose.foundation.text2.input.internal.selection.TapOnPosition() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2
            @Override // androidx.compose.foundation.text2.input.internal.selection.TapOnPosition
            /* JADX INFO: renamed from: onEvent-k-4lQ0M */
            public final void mo1227onEventk4lQ0M(long j) {
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2.1
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "onTapTextField";
                    }
                });
                function0.invoke();
                if (this.getEditable() && this.getIsFocused()) {
                    function1.invoke();
                    if (this.textFieldState.getText().length() > 0) {
                        this.setShowCursorHandle(true);
                    }
                    this.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None);
                    int iM1205getOffsetForPosition3MmeM6k$default = androidx.compose.foundation.text2.input.internal.TextLayoutState.m1205getOffsetForPosition3MmeM6k$default(this.textLayoutState, j, false, 2, null);
                    if (iM1205getOffsetForPosition3MmeM6k$default >= 0) {
                        this.textFieldState.placeCursorBeforeCharAt(iM1205getOffsetForPosition3MmeM6k$default);
                    }
                }
            }
        }, new androidx.compose.foundation.text2.input.internal.selection.TapOnPosition() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3
            @Override // androidx.compose.foundation.text2.input.internal.selection.TapOnPosition
            /* JADX INFO: renamed from: onEvent-k-4lQ0M */
            public final void mo1227onEventk4lQ0M(long j) {
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3.1
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "onDoubleTapTextField";
                    }
                });
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.setShowCursorHandle(false);
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Selection);
                int iM1205getOffsetForPosition3MmeM6k$default = androidx.compose.foundation.text2.input.internal.TextLayoutState.m1205getOffsetForPosition3MmeM6k$default(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textLayoutState, j, false, 2, null);
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this;
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textFieldState.m1221selectCharsIn5zctL8(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.m1253updateSelectionQNhciaU$default(textFieldSelectionState, androidx.compose.foundation.text2.input.TextFieldCharSequenceKt.m1153TextFieldCharSequence3r_uNRQ$default(textFieldSelectionState.textFieldState.getText(), androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE(), null, 4, null), iM1205getOffsetForPosition3MmeM6k$default, iM1205getOffsetForPosition3MmeM6k$default, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getWord(), false, 32, null));
            }
        }, continuation);
        return objDetectTapAndDoubleTap == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapAndDoubleTap : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object detectCursorHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) throws java.lang.Throwable {
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1 anonymousClass1;
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
        kotlin.jvm.internal.Ref.LongRef longRef;
        java.lang.Throwable th;
        kotlin.jvm.internal.Ref.LongRef longRef2;
        if (continuation instanceof androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1(continuation);
        }
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.AnonymousClass1 anonymousClass2 = anonymousClass1;
        java.lang.Object obj = anonymousClass2.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i != 0) {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef2 = (kotlin.jvm.internal.Ref.LongRef) anonymousClass2.L$2;
            longRef = (kotlin.jvm.internal.Ref.LongRef) anonymousClass2.L$1;
            textFieldSelectionState = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState) anonymousClass2.L$0;
            try {
                kotlin.ResultKt.throwOnFailure(obj);
                detectCursorHandleDragGestures$onDragStop(longRef, longRef2, textFieldSelectionState);
                return kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th2) {
                th = th2;
                detectCursorHandleDragGestures$onDragStop(longRef, longRef2, textFieldSelectionState);
                throw th;
            }
        }
        kotlin.ResultKt.throwOnFailure(obj);
        final kotlin.jvm.internal.Ref.LongRef longRef3 = new kotlin.jvm.internal.Ref.LongRef();
        longRef3.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        final kotlin.jvm.internal.Ref.LongRef longRef4 = new kotlin.jvm.internal.Ref.LongRef();
        longRef4.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        try {
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.geometry.Offset offset) {
                    m1256invokek4lQ0M(offset.getPackedValue());
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m1256invokek4lQ0M(long j) {
                    longRef3.element = androidx.compose.foundation.text.selection.SelectionHandlesKt.m1068getAdjustedCoordinatesk4lQ0M(this.getCursorRect().m3260getBottomCenterF1C5BW0());
                    longRef4.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
                    this.setInTouchMode(true);
                    this.markStartContentVisibleOffset();
                    this.m1251updateHandleDraggingUv8p0NA(androidx.compose.foundation.text.Handle.Cursor, longRef3.element);
                }
            };
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures$onDragStop(longRef3, longRef4, this);
                }
            };
            kotlin.jvm.functions.Function0<kotlin.Unit> function2 = new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures$onDragStop(longRef3, longRef4, this);
                }
            };
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> function3 = new kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, androidx.compose.ui.geometry.Offset offset) {
                    m1257invokeUv8p0NA(pointerInputChange, offset.getPackedValue());
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m1257invokeUv8p0NA(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, long j) {
                    kotlin.jvm.internal.Ref.LongRef longRef5 = longRef4;
                    longRef5.element = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(longRef5.element, j);
                    this.m1251updateHandleDraggingUv8p0NA(androidx.compose.foundation.text.Handle.Cursor, androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(longRef3.element, longRef4.element));
                    androidx.compose.ui.text.TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
                    if (layoutResult == null) {
                        return;
                    }
                    long jTextRange = androidx.compose.ui.text.TextRangeKt.TextRange(layoutResult.m5267getOffsetForPositionk4lQ0M(this.m1254getHandleDragPositionF1C5BW0()));
                    if (androidx.compose.ui.text.TextRange.m5288equalsimpl0(jTextRange, this.textFieldState.getText().getSelectionInChars())) {
                        return;
                    }
                    pointerInputChange.consume();
                    androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedback = this.hapticFeedBack;
                    if (hapticFeedback != null) {
                        hapticFeedback.mo4145performHapticFeedbackCdsT49E(androidx.compose.ui.hapticfeedback.HapticFeedbackType.INSTANCE.m4154getTextHandleMove5zf0vsI());
                    }
                    this.textFieldState.m1221selectCharsIn5zctL8(jTextRange);
                }
            };
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = longRef3;
            anonymousClass2.L$2 = longRef4;
            anonymousClass2.label = 1;
            if (androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function0, function2, function3, anonymousClass2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            textFieldSelectionState = this;
            longRef = longRef3;
            longRef2 = longRef4;
            detectCursorHandleDragGestures$onDragStop(longRef, longRef2, textFieldSelectionState);
            return kotlin.Unit.INSTANCE;
        } catch (java.lang.Throwable th3) {
            textFieldSelectionState = this;
            longRef = longRef3;
            th = th3;
            longRef2 = longRef4;
            detectCursorHandleDragGestures$onDragStop(longRef, longRef2, textFieldSelectionState);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectCursorHandleDragGestures$onDragStop(kotlin.jvm.internal.Ref.LongRef longRef, kotlin.jvm.internal.Ref.LongRef longRef2, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState) {
        if (androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(longRef.element)) {
            longRef.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
            longRef2.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
            textFieldSelectionState.clearHandleDragging();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, androidx.compose.foundation.text.Handle] */
    public final java.lang.Object detectTextFieldLongPressAndAfterDrag(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        final kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        intRef.element = -1;
        final kotlin.jvm.internal.Ref.LongRef longRef = new kotlin.jvm.internal.Ref.LongRef();
        longRef.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        final kotlin.jvm.internal.Ref.LongRef longRef2 = new kotlin.jvm.internal.Ref.LongRef();
        longRef2.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        final kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        objectRef.element = androidx.compose.foundation.text.Handle.SelectionEnd;
        java.lang.Object objDetectDragGesturesAfterLongPress = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress(pointerInputScope, new kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.geometry.Offset offset) {
                m1260invokek4lQ0M(offset.getPackedValue());
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m1260invokek4lQ0M(final long j) {
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "onDragStart after longPress " + ((java.lang.Object) androidx.compose.ui.geometry.Offset.m3241toStringimpl(j));
                    }
                });
                function0.invoke();
                this.m1251updateHandleDraggingUv8p0NA(objectRef.element, j);
                longRef.element = j;
                longRef2.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
                this.previousRawDragOffset = -1;
                if (!this.textLayoutState.m1208isPositionOnTextk4lQ0M(j)) {
                    int iM1205getOffsetForPosition3MmeM6k$default = androidx.compose.foundation.text2.input.internal.TextLayoutState.m1205getOffsetForPosition3MmeM6k$default(this.textLayoutState, j, false, 2, null);
                    androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedback = this.hapticFeedBack;
                    if (hapticFeedback != null) {
                        hapticFeedback.mo4145performHapticFeedbackCdsT49E(androidx.compose.ui.hapticfeedback.HapticFeedbackType.INSTANCE.m4154getTextHandleMove5zf0vsI());
                    }
                    this.textFieldState.placeCursorBeforeCharAt(iM1205getOffsetForPosition3MmeM6k$default);
                    this.setShowCursorHandle(true);
                    this.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Cursor);
                    return;
                }
                if (this.textFieldState.getText().length() == 0) {
                    return;
                }
                int iM1205getOffsetForPosition3MmeM6k$default2 = androidx.compose.foundation.text2.input.internal.TextLayoutState.m1205getOffsetForPosition3MmeM6k$default(this.textLayoutState, j, false, 2, null);
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState = this;
                long jM1253updateSelectionQNhciaU$default = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.m1253updateSelectionQNhciaU$default(textFieldSelectionState, androidx.compose.foundation.text2.input.TextFieldCharSequenceKt.m1153TextFieldCharSequence3r_uNRQ$default(textFieldSelectionState.textFieldState.getText(), androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE(), null, 4, null), iM1205getOffsetForPosition3MmeM6k$default2, iM1205getOffsetForPosition3MmeM6k$default2, false, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate(), false, 32, null);
                this.textFieldState.m1221selectCharsIn5zctL8(jM1253updateSelectionQNhciaU$default);
                this.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Selection);
                intRef.element = androidx.compose.ui.text.TextRange.m5295getStartimpl(jM1253updateSelectionQNhciaU$default);
            }
        }, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag$onDragStop$1(longRef, this, intRef, longRef2);
            }
        }, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag$onDragStop$1(longRef, this, intRef, longRef2);
            }
        }, new kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, androidx.compose.ui.geometry.Offset offset) {
                m1261invokeUv8p0NA(pointerInputChange, offset.getPackedValue());
                return kotlin.Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final void m1261invokeUv8p0NA(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, long j) {
                int iIntValue;
                int iM1207getOffsetForPosition3MmeM6k;
                androidx.compose.foundation.text.selection.SelectionAdjustment word;
                T t;
                if (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textFieldState.getText().length() == 0) {
                    return;
                }
                kotlin.jvm.internal.Ref.LongRef longRef3 = longRef2;
                longRef3.element = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(longRef3.element, j);
                final long jM3238plusMKHz9U = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(longRef.element, longRef2.element);
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectTextFieldLongPressAndAfterDrag.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "onDrag after longPress " + ((java.lang.Object) androidx.compose.ui.geometry.Offset.m3241toStringimpl(jM3238plusMKHz9U));
                    }
                });
                if (intRef.element < 0 && !androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textLayoutState.m1208isPositionOnTextk4lQ0M(jM3238plusMKHz9U)) {
                    iIntValue = androidx.compose.foundation.text2.input.internal.TextLayoutState.m1205getOffsetForPosition3MmeM6k$default(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textLayoutState, longRef.element, false, 2, null);
                    iM1207getOffsetForPosition3MmeM6k = androidx.compose.foundation.text2.input.internal.TextLayoutState.m1205getOffsetForPosition3MmeM6k$default(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textLayoutState, jM3238plusMKHz9U, false, 2, null);
                    if (iIntValue == iM1207getOffsetForPosition3MmeM6k) {
                        word = androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getNone();
                    } else {
                        word = androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getWord();
                    }
                } else {
                    java.lang.Integer numValueOf = java.lang.Integer.valueOf(intRef.element);
                    if (numValueOf.intValue() < 0) {
                        numValueOf = null;
                    }
                    iIntValue = numValueOf != null ? numValueOf.intValue() : androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textLayoutState.m1207getOffsetForPosition3MmeM6k(longRef.element, false);
                    iM1207getOffsetForPosition3MmeM6k = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textLayoutState.m1207getOffsetForPosition3MmeM6k(jM3238plusMKHz9U, false);
                    if (intRef.element < 0 && iIntValue == iM1207getOffsetForPosition3MmeM6k) {
                        return;
                    } else {
                        word = androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getWord();
                    }
                }
                int i = iIntValue;
                int i2 = iM1207getOffsetForPosition3MmeM6k;
                androidx.compose.foundation.text.selection.SelectionAdjustment selectionAdjustment = word;
                long selectionInChars = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textFieldState.getText().getSelectionInChars();
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this;
                long jM1252updateSelectionQNhciaU = textFieldSelectionState.m1252updateSelectionQNhciaU(textFieldSelectionState.textFieldState.getText(), i, i2, false, selectionAdjustment, false);
                if (androidx.compose.ui.text.TextRange.m5294getReversedimpl(jM1252updateSelectionQNhciaU)) {
                    jM1252updateSelectionQNhciaU = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.m1263reverse5zctL8(jM1252updateSelectionQNhciaU);
                }
                if (intRef.element == -1 && !androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(jM1252updateSelectionQNhciaU)) {
                    intRef.element = androidx.compose.ui.text.TextRange.m5295getStartimpl(jM1252updateSelectionQNhciaU);
                }
                if (!androidx.compose.ui.text.TextRange.m5288equalsimpl0(jM1252updateSelectionQNhciaU, selectionInChars)) {
                    kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.text.Handle> objectRef2 = objectRef;
                    if (androidx.compose.ui.text.TextRange.m5295getStartimpl(jM1252updateSelectionQNhciaU) != androidx.compose.ui.text.TextRange.m5295getStartimpl(selectionInChars) && androidx.compose.ui.text.TextRange.m5290getEndimpl(jM1252updateSelectionQNhciaU) == androidx.compose.ui.text.TextRange.m5290getEndimpl(selectionInChars)) {
                        t = androidx.compose.foundation.text.Handle.SelectionStart;
                    } else if ((androidx.compose.ui.text.TextRange.m5295getStartimpl(jM1252updateSelectionQNhciaU) == androidx.compose.ui.text.TextRange.m5295getStartimpl(selectionInChars) && androidx.compose.ui.text.TextRange.m5290getEndimpl(jM1252updateSelectionQNhciaU) != androidx.compose.ui.text.TextRange.m5290getEndimpl(selectionInChars)) || (androidx.compose.ui.text.TextRange.m5295getStartimpl(jM1252updateSelectionQNhciaU) + androidx.compose.ui.text.TextRange.m5290getEndimpl(jM1252updateSelectionQNhciaU)) / 2.0f > (androidx.compose.ui.text.TextRange.m5295getStartimpl(selectionInChars) + androidx.compose.ui.text.TextRange.m5290getEndimpl(selectionInChars)) / 2.0f) {
                        t = androidx.compose.foundation.text.Handle.SelectionEnd;
                    } else {
                        t = androidx.compose.foundation.text.Handle.SelectionStart;
                    }
                    objectRef2.element = t;
                }
                if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(selectionInChars) || !androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(jM1252updateSelectionQNhciaU)) {
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textFieldState.m1221selectCharsIn5zctL8(jM1252updateSelectionQNhciaU);
                }
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.m1251updateHandleDraggingUv8p0NA(objectRef.element, jM3238plusMKHz9U);
            }
        }, continuation);
        return objDetectDragGesturesAfterLongPress == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGesturesAfterLongPress : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectTextFieldLongPressAndAfterDrag$onDragStop$1(kotlin.jvm.internal.Ref.LongRef longRef, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.LongRef longRef2) {
        if (androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(longRef.element)) {
            textFieldSelectionState.clearHandleDragging();
            intRef.element = -1;
            longRef.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
            longRef2.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
            textFieldSelectionState.previousRawDragOffset = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final java.lang.Object detectSelectionHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, final boolean z, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) throws java.lang.Throwable {
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431 c03431;
        androidx.compose.foundation.text.Handle handle;
        kotlin.jvm.internal.Ref.LongRef longRef;
        final androidx.compose.foundation.text.Handle handle2;
        kotlin.jvm.internal.Ref.LongRef longRef2;
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
        kotlin.jvm.internal.Ref.LongRef longRef3;
        if (continuation instanceof androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431) {
            c03431 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431) continuation;
            if ((c03431.label & Integer.MIN_VALUE) != 0) {
                c03431.label -= Integer.MIN_VALUE;
            } else {
                c03431 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431(continuation);
            }
        } else {
            c03431 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431(continuation);
        }
        androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03431 c03432 = c03431;
        java.lang.Object obj = c03432.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03432.label;
        if (i != 0) {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            handle2 = (androidx.compose.foundation.text.Handle) c03432.L$3;
            longRef2 = (kotlin.jvm.internal.Ref.LongRef) c03432.L$2;
            longRef3 = (kotlin.jvm.internal.Ref.LongRef) c03432.L$1;
            textFieldSelectionState = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState) c03432.L$0;
            try {
                kotlin.ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getDraggingHandle() + " definedOn: " + handle2;
                    }
                });
                if (textFieldSelectionState.getDraggingHandle() == handle2) {
                    detectSelectionHandleDragGestures$onDragStop$2(longRef3, textFieldSelectionState, longRef2);
                }
                return kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th) {
                th = th;
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getDraggingHandle() + " definedOn: " + handle2;
                    }
                });
                if (textFieldSelectionState.getDraggingHandle() == handle2) {
                    detectSelectionHandleDragGestures$onDragStop$2(longRef3, textFieldSelectionState, longRef2);
                }
                throw th;
            }
        }
        kotlin.ResultKt.throwOnFailure(obj);
        final kotlin.jvm.internal.Ref.LongRef longRef4 = new kotlin.jvm.internal.Ref.LongRef();
        longRef4.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
        final kotlin.jvm.internal.Ref.LongRef longRef5 = new kotlin.jvm.internal.Ref.LongRef();
        longRef5.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        final androidx.compose.foundation.text.Handle handle3 = z ? androidx.compose.foundation.text.Handle.SelectionStart : androidx.compose.foundation.text.Handle.SelectionEnd;
        try {
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.geometry.Offset offset) {
                    m1258invokek4lQ0M(offset.getPackedValue());
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m1258invokek4lQ0M(long j) {
                    longRef4.element = androidx.compose.foundation.text.selection.SelectionHandlesKt.m1068getAdjustedCoordinatesk4lQ0M(this.m1245getHandlePositiontuRUvjQ(z));
                    this.m1251updateHandleDraggingUv8p0NA(handle3, longRef4.element);
                    longRef5.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
                    this.previousRawDragOffset = -1;
                }
            };
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures$onDragStop$2(longRef4, this, longRef5);
                }
            };
            kotlin.jvm.functions.Function0<kotlin.Unit> function2 = new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures$onDragStop$2(longRef4, this, longRef5);
                }
            };
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> function3 = new kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, androidx.compose.ui.geometry.Offset offset) {
                    m1259invokeUv8p0NA(pointerInputChange, offset.getPackedValue());
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m1259invokeUv8p0NA(androidx.compose.ui.input.pointer.PointerInputChange pointerInputChange, long j) {
                    int iM5295getStartimpl;
                    int iM5267getOffsetForPositionk4lQ0M;
                    kotlin.jvm.internal.Ref.LongRef longRef6 = longRef5;
                    longRef6.element = androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(longRef6.element, j);
                    androidx.compose.ui.text.TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
                    if (layoutResult == null) {
                        return;
                    }
                    this.m1251updateHandleDraggingUv8p0NA(handle3, androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(longRef4.element, longRef5.element));
                    if (!z) {
                        iM5295getStartimpl = androidx.compose.ui.text.TextRange.m5295getStartimpl(this.textFieldState.getText().getSelectionInChars());
                    } else {
                        iM5295getStartimpl = layoutResult.m5267getOffsetForPositionk4lQ0M(this.m1254getHandleDragPositionF1C5BW0());
                    }
                    int i2 = iM5295getStartimpl;
                    if (z) {
                        iM5267getOffsetForPositionk4lQ0M = androidx.compose.ui.text.TextRange.m5290getEndimpl(this.textFieldState.getText().getSelectionInChars());
                    } else {
                        iM5267getOffsetForPositionk4lQ0M = layoutResult.m5267getOffsetForPositionk4lQ0M(this.m1254getHandleDragPositionF1C5BW0());
                    }
                    int i3 = iM5267getOffsetForPositionk4lQ0M;
                    long selectionInChars = this.textFieldState.getText().getSelectionInChars();
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState2 = this;
                    long jM1253updateSelectionQNhciaU$default = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.m1253updateSelectionQNhciaU$default(textFieldSelectionState2, textFieldSelectionState2.textFieldState.getText(), i2, i3, z, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacterWithWordAccelerate(), false, 32, null);
                    if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(selectionInChars) || !androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(jM1253updateSelectionQNhciaU$default)) {
                        this.textFieldState.m1221selectCharsIn5zctL8(jM1253updateSelectionQNhciaU$default);
                    }
                }
            };
            c03432.L$0 = this;
            c03432.L$1 = longRef4;
            c03432.L$2 = longRef5;
            c03432.L$3 = handle3;
            c03432.label = 1;
            handle = handle3;
            longRef = longRef5;
            try {
                if (androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function0, function2, function3, c03432) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                handle2 = handle;
                longRef2 = longRef;
                textFieldSelectionState = this;
                longRef3 = longRef4;
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getDraggingHandle() + " definedOn: " + handle2;
                    }
                });
                if (textFieldSelectionState.getDraggingHandle() == handle2) {
                    detectSelectionHandleDragGestures$onDragStop$2(longRef3, textFieldSelectionState, longRef2);
                }
                return kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th2) {
                th = th2;
                handle2 = handle;
                longRef2 = longRef;
                textFieldSelectionState = this;
                longRef3 = longRef4;
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionStateKt.logDebug(new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getDraggingHandle() + " definedOn: " + handle2;
                    }
                });
                if (textFieldSelectionState.getDraggingHandle() == handle2) {
                    detectSelectionHandleDragGestures$onDragStop$2(longRef3, textFieldSelectionState, longRef2);
                }
                throw th;
            }
        } catch (java.lang.Throwable th3) {
            th = th3;
            handle = handle3;
            longRef = longRef5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectSelectionHandleDragGestures$onDragStop$2(kotlin.jvm.internal.Ref.LongRef longRef, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, kotlin.jvm.internal.Ref.LongRef longRef2) {
        if (androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(longRef.element)) {
            textFieldSelectionState.clearHandleDragging();
            longRef.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0();
            longRef2.element = androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
            textFieldSelectionState.previousRawDragOffset = -1;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextChanges$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class C03583 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<androidx.compose.foundation.text2.input.TextFieldCharSequence, java.lang.CharSequence, java.lang.Boolean> {
        public static final androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03583 INSTANCE = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03583();

        C03583() {
            super(2, androidx.compose.foundation.text2.input.TextFieldCharSequence.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Boolean invoke(androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, java.lang.CharSequence charSequence) {
            return java.lang.Boolean.valueOf(textFieldCharSequence.contentEquals(charSequence));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object observeTextChanges(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCollect = kotlinx.coroutines.flow.FlowKt.drop(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new kotlin.jvm.functions.Function0<androidx.compose.foundation.text2.input.TextFieldCharSequence>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.observeTextChanges.2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.foundation.text2.input.TextFieldCharSequence invoke() {
                return androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textFieldState.getText();
            }
        }), androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.C03583.INSTANCE), 1).collect(new kotlinx.coroutines.flow.FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.observeTextChanges.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object obj, kotlin.coroutines.Continuation continuation2) {
                return emit((androidx.compose.foundation.text2.input.TextFieldCharSequence) obj, (kotlin.coroutines.Continuation<? super kotlin.Unit>) continuation2);
            }

            public final java.lang.Object emit(androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation2) {
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.setShowCursorHandle(false);
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None);
                return kotlin.Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object observeTextToolbarVisibility(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objCollect = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.observeTextToolbarVisibility.2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.ui.geometry.Rect invoke() {
                androidx.compose.ui.geometry.Rect rectIntersect;
                boolean zM5289getCollapsedimpl = androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.textFieldState.getText().getSelectionInChars());
                if (((zM5289getCollapsedimpl && androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getTextToolbarState() == androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Cursor) || (!zM5289getCollapsedimpl && androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getTextToolbarState() == androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Selection)) && androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getDraggingHandle() == null && androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.isInTouchMode()) {
                    androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getTextLayoutCoordinates();
                    androidx.compose.ui.geometry.Rect rectVisibleBounds = textLayoutCoordinates != null ? androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(textLayoutCoordinates) : null;
                    if (rectVisibleBounds != null) {
                        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates2 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getTextLayoutCoordinates();
                        androidx.compose.ui.geometry.Offset offsetM3222boximpl = textLayoutCoordinates2 != null ? androidx.compose.ui.geometry.Offset.m3222boximpl(textLayoutCoordinates2.mo4753localToRootMKHz9U(rectVisibleBounds.m3268getTopLeftF1C5BW0())) : null;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(offsetM3222boximpl);
                        androidx.compose.ui.geometry.Rect rectM3273Recttz77jQw = androidx.compose.ui.geometry.RectKt.m3273Recttz77jQw(offsetM3222boximpl.getPackedValue(), rectVisibleBounds.m3266getSizeNHjbRc());
                        androidx.compose.ui.geometry.Rect contentRect = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.getContentRect();
                        androidx.compose.ui.geometry.Rect rect = rectM3273Recttz77jQw.overlaps(contentRect) ? contentRect : null;
                        return (rect == null || (rectIntersect = rect.intersect(rectM3273Recttz77jQw)) == null) ? androidx.compose.ui.geometry.Rect.INSTANCE.getZero() : rectIntersect;
                    }
                    return androidx.compose.ui.geometry.Rect.INSTANCE.getZero();
                }
                return androidx.compose.ui.geometry.Rect.INSTANCE.getZero();
            }
        }).collect(new kotlinx.coroutines.flow.FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.observeTextToolbarVisibility.3
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object obj, kotlin.coroutines.Continuation continuation2) {
                return emit((androidx.compose.ui.geometry.Rect) obj, (kotlin.coroutines.Continuation<? super kotlin.Unit>) continuation2);
            }

            public final java.lang.Object emit(androidx.compose.ui.geometry.Rect rect, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation2) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(rect, androidx.compose.ui.geometry.Rect.INSTANCE.getZero())) {
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.hideTextToolbar();
                } else {
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.this.showTextToolbar(rect);
                }
                return kotlin.Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.geometry.Rect getContentRect() {
        float fM3234getYimpl;
        androidx.compose.ui.geometry.Rect cursorRect;
        androidx.compose.ui.geometry.Rect cursorRect2;
        androidx.compose.foundation.text2.input.TextFieldCharSequence text = this.textFieldState.getText();
        if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(text.getSelectionInChars())) {
            androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
            return androidx.compose.ui.geometry.RectKt.m3273Recttz77jQw(textLayoutCoordinates != null ? textLayoutCoordinates.mo4753localToRootMKHz9U(getCursorRect().m3268getTopLeftF1C5BW0()) : androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0(), getCursorRect().m3266getSizeNHjbRc());
        }
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates2 = getTextLayoutCoordinates();
        long jMo4753localToRootMKHz9U = textLayoutCoordinates2 != null ? textLayoutCoordinates2.mo4753localToRootMKHz9U(m1245getHandlePositiontuRUvjQ(true)) : androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates3 = getTextLayoutCoordinates();
        long jMo4753localToRootMKHz9U2 = textLayoutCoordinates3 != null ? textLayoutCoordinates3.mo4753localToRootMKHz9U(m1245getHandlePositiontuRUvjQ(false)) : androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates4 = getTextLayoutCoordinates();
        float fM3234getYimpl2 = 0.0f;
        if (textLayoutCoordinates4 != null) {
            androidx.compose.ui.text.TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
            fM3234getYimpl = androidx.compose.ui.geometry.Offset.m3234getYimpl(textLayoutCoordinates4.mo4753localToRootMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, (layoutResult == null || (cursorRect2 = layoutResult.getCursorRect(androidx.compose.ui.text.TextRange.m5295getStartimpl(text.getSelectionInChars()))) == null) ? 0.0f : cursorRect2.getTop())));
        } else {
            fM3234getYimpl = 0.0f;
        }
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates5 = getTextLayoutCoordinates();
        if (textLayoutCoordinates5 != null) {
            androidx.compose.ui.text.TextLayoutResult layoutResult2 = this.textLayoutState.getLayoutResult();
            fM3234getYimpl2 = androidx.compose.ui.geometry.Offset.m3234getYimpl(textLayoutCoordinates5.mo4753localToRootMKHz9U(androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, (layoutResult2 == null || (cursorRect = layoutResult2.getCursorRect(androidx.compose.ui.text.TextRange.m5290getEndimpl(text.getSelectionInChars()))) == null) ? 0.0f : cursorRect.getTop())));
        }
        return new androidx.compose.ui.geometry.Rect(java.lang.Math.min(androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4753localToRootMKHz9U), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4753localToRootMKHz9U2)), java.lang.Math.min(fM3234getYimpl, fM3234getYimpl2), java.lang.Math.max(androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4753localToRootMKHz9U), androidx.compose.ui.geometry.Offset.m3233getXimpl(jMo4753localToRootMKHz9U2)), java.lang.Math.max(androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4753localToRootMKHz9U), androidx.compose.ui.geometry.Offset.m3234getYimpl(jMo4753localToRootMKHz9U2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState getSelectionHandleState(boolean isStartHandle) {
        androidx.compose.ui.geometry.Rect rectVisibleBounds;
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates;
        androidx.compose.ui.geometry.Rect rectVisibleBounds2;
        androidx.compose.foundation.text.Handle handle = isStartHandle ? androidx.compose.foundation.text.Handle.SelectionStart : androidx.compose.foundation.text.Handle.SelectionEnd;
        androidx.compose.ui.text.TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState.INSTANCE.getHidden();
        }
        long selectionInChars = this.textFieldState.getText().getSelectionInChars();
        if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(selectionInChars)) {
            return androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState.INSTANCE.getHidden();
        }
        long jM1245getHandlePositiontuRUvjQ = m1245getHandlePositiontuRUvjQ(isStartHandle);
        if (getDraggingHandle() != handle && ((textLayoutCoordinates = getTextLayoutCoordinates()) == null || (rectVisibleBounds2 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(textLayoutCoordinates)) == null || !androidx.compose.foundation.text.selection.SelectionManagerKt.m1105containsInclusiveUv8p0NA(rectVisibleBounds2, jM1245getHandlePositiontuRUvjQ))) {
            return androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState.INSTANCE.getHidden();
        }
        androidx.compose.ui.text.style.ResolvedTextDirection bidiRunDirection = layoutResult.getBidiRunDirection(isStartHandle ? androidx.compose.ui.text.TextRange.m5295getStartimpl(selectionInChars) : java.lang.Math.max(androidx.compose.ui.text.TextRange.m5290getEndimpl(selectionInChars) - 1, 0));
        boolean zM5294getReversedimpl = androidx.compose.ui.text.TextRange.m5294getReversedimpl(selectionInChars);
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates2 = getTextLayoutCoordinates();
        if (textLayoutCoordinates2 != null && (rectVisibleBounds = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(textLayoutCoordinates2)) != null) {
            jM1245getHandlePositiontuRUvjQ = androidx.compose.foundation.text2.input.internal.TextLayoutStateKt.m1211coerceIn3MmeM6k(jM1245getHandlePositiontuRUvjQ, rectVisibleBounds);
        }
        return new androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState(true, jM1245getHandlePositiontuRUvjQ, bidiRunDirection, zM5294getReversedimpl, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ, reason: not valid java name */
    public final long m1245getHandlePositiontuRUvjQ(boolean isStartHandle) {
        int iM5290getEndimpl;
        androidx.compose.ui.text.TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        }
        long selectionInChars = this.textFieldState.getText().getSelectionInChars();
        if (isStartHandle) {
            iM5290getEndimpl = androidx.compose.ui.text.TextRange.m5295getStartimpl(selectionInChars);
        } else {
            iM5290getEndimpl = androidx.compose.ui.text.TextRange.m5290getEndimpl(selectionInChars);
        }
        return androidx.compose.foundation.text.selection.TextSelectionDelegateKt.getSelectionHandleCoordinates(layoutResult, iM5290getEndimpl, isStartHandle, androidx.compose.ui.text.TextRange.m5294getReversedimpl(selectionInChars));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateHandleDragging-Uv8p0NA, reason: not valid java name */
    public final void m1251updateHandleDraggingUv8p0NA(androidx.compose.foundation.text.Handle handle, long position) {
        setDraggingHandle(handle);
        m1249setRawHandleDragPositionk4lQ0M(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markStartContentVisibleOffset() {
        androidx.compose.ui.geometry.Rect rectVisibleBounds;
        androidx.compose.ui.layout.LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
        m1250setStartContentVisibleOffsetk4lQ0M((textLayoutCoordinates == null || (rectVisibleBounds = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(textLayoutCoordinates)) == null) ? androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0() : rectVisibleBounds.m3268getTopLeftF1C5BW0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearHandleDragging() {
        setDraggingHandle(null);
        m1249setRawHandleDragPositionk4lQ0M(androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0());
        m1250setStartContentVisibleOffsetk4lQ0M(androidx.compose.ui.geometry.Offset.INSTANCE.m3248getUnspecifiedF1C5BW0());
    }

    public final void cut() {
        androidx.compose.foundation.text2.input.TextFieldCharSequence text = this.textFieldState.getText();
        if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(text.getSelectionInChars())) {
            return;
        }
        androidx.compose.ui.platform.ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setText(new androidx.compose.ui.text.AnnotatedString(androidx.compose.foundation.text2.input.TextFieldCharSequenceKt.getSelectedText(text).toString(), null, null, 6, null));
        }
        this.textFieldState.deleteSelectedText();
    }

    public static /* synthetic */ void copy$default(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        textFieldSelectionState.copy(z);
    }

    public final void copy(boolean cancelSelection) {
        androidx.compose.foundation.text2.input.TextFieldCharSequence text = this.textFieldState.getText();
        if (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(text.getSelectionInChars())) {
            return;
        }
        androidx.compose.ui.platform.ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setText(new androidx.compose.ui.text.AnnotatedString(androidx.compose.foundation.text2.input.TextFieldCharSequenceKt.getSelectedText(text).toString(), null, null, 6, null));
        }
        if (cancelSelection) {
            this.textFieldState.collapseSelectionToMax();
        }
    }

    public final void paste() {
        androidx.compose.ui.text.AnnotatedString text;
        java.lang.String text2;
        androidx.compose.ui.platform.ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (text = clipboardManager.getText()) == null || (text2 = text.getText()) == null) {
            return;
        }
        androidx.compose.foundation.text2.input.internal.TransformedTextFieldState.replaceSelectedText$default(this.textFieldState, text2, false, androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTextToolbar(androidx.compose.ui.geometry.Rect contentRect) {
        androidx.compose.ui.platform.ClipboardManager clipboardManager;
        long selectionInChars = this.textFieldState.getText().getSelectionInChars();
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = (getEditable() && (clipboardManager = this.clipboardManager) != null && clipboardManager.hasText()) ? new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$paste$1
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
                this.this$0.paste();
                this.this$0.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None);
            }
        } : null;
        kotlin.jvm.functions.Function0<kotlin.Unit> function1 = !androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(selectionInChars) ? new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$copy$1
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
                androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.copy$default(this.this$0, false, 1, null);
                this.this$0.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None);
            }
        } : null;
        kotlin.jvm.functions.Function0<kotlin.Unit> function2 = (androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(selectionInChars) || !getEditable()) ? null : new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$cut$1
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
                this.this$0.cut();
                this.this$0.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None);
            }
        };
        kotlin.jvm.functions.Function0<kotlin.Unit> function3 = androidx.compose.ui.text.TextRange.m5291getLengthimpl(selectionInChars) != this.textFieldState.getText().length() ? new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$selectAll$1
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
                this.this$0.textFieldState.selectAll();
                this.this$0.updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Selection);
            }
        } : null;
        androidx.compose.ui.platform.TextToolbar textToolbar = this.textToolbar;
        if (textToolbar != null) {
            textToolbar.showMenu(contentRect, function1, function0, function2, function3);
        }
    }

    public final void deselect() {
        if (!androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(this.textFieldState.getText().getSelectionInChars())) {
            this.textFieldState.collapseSelectionToEnd();
        }
        setShowCursorHandle(false);
        updateTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideTextToolbar() {
        androidx.compose.ui.platform.TextToolbar textToolbar;
        androidx.compose.ui.platform.TextToolbar textToolbar2 = this.textToolbar;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != androidx.compose.ui.platform.TextToolbarStatus.Shown || (textToolbar = this.textToolbar) == null) {
            return;
        }
        textToolbar.hide();
    }

    /* JADX INFO: renamed from: updateSelection-QNhciaU$default, reason: not valid java name */
    static /* synthetic */ long m1253updateSelectionQNhciaU$default(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState textFieldSelectionState, androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, int i, int i2, boolean z, androidx.compose.foundation.text.selection.SelectionAdjustment selectionAdjustment, boolean z2, int i3, java.lang.Object obj) {
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        return textFieldSelectionState.m1252updateSelectionQNhciaU(textFieldCharSequence, i, i2, z, selectionAdjustment, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateSelection-QNhciaU, reason: not valid java name */
    public final long m1252updateSelectionQNhciaU(androidx.compose.foundation.text2.input.TextFieldCharSequence textFieldCharSequence, int startOffset, int endOffset, boolean isStartHandle, androidx.compose.foundation.text.selection.SelectionAdjustment adjustment, boolean allowPreviousSelectionCollapsed) {
        androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedback;
        androidx.compose.ui.text.TextRange textRangeM5283boximpl = androidx.compose.ui.text.TextRange.m5283boximpl(textFieldCharSequence.getSelectionInChars());
        long packedValue = textRangeM5283boximpl.getPackedValue();
        if (!allowPreviousSelectionCollapsed && androidx.compose.ui.text.TextRange.m5289getCollapsedimpl(packedValue)) {
            textRangeM5283boximpl = null;
        }
        long jM1248getTextFieldSelectionqeG_v_k = m1248getTextFieldSelectionqeG_v_k(startOffset, endOffset, textRangeM5283boximpl, isStartHandle, adjustment);
        if (androidx.compose.ui.text.TextRange.m5288equalsimpl0(jM1248getTextFieldSelectionqeG_v_k, textFieldCharSequence.getSelectionInChars())) {
            return jM1248getTextFieldSelectionqeG_v_k;
        }
        boolean z = androidx.compose.ui.text.TextRange.m5294getReversedimpl(jM1248getTextFieldSelectionqeG_v_k) != androidx.compose.ui.text.TextRange.m5294getReversedimpl(textFieldCharSequence.getSelectionInChars()) && androidx.compose.ui.text.TextRange.m5288equalsimpl0(androidx.compose.ui.text.TextRangeKt.TextRange(androidx.compose.ui.text.TextRange.m5290getEndimpl(jM1248getTextFieldSelectionqeG_v_k), androidx.compose.ui.text.TextRange.m5295getStartimpl(jM1248getTextFieldSelectionqeG_v_k)), textFieldCharSequence.getSelectionInChars());
        if (isInTouchMode() && !z && (hapticFeedback = this.hapticFeedBack) != null) {
            hapticFeedback.mo4145performHapticFeedbackCdsT49E(androidx.compose.ui.hapticfeedback.HapticFeedbackType.INSTANCE.m4154getTextHandleMove5zf0vsI());
        }
        return jM1248getTextFieldSelectionqeG_v_k;
    }

    /* JADX INFO: renamed from: getTextFieldSelection-qeG_v_k, reason: not valid java name */
    private final long m1248getTextFieldSelectionqeG_v_k(int rawStartOffset, int rawEndOffset, androidx.compose.ui.text.TextRange previousSelection, boolean isStartHandle, androidx.compose.foundation.text.selection.SelectionAdjustment adjustment) {
        androidx.compose.ui.text.TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE();
        }
        if (previousSelection == null && kotlin.jvm.internal.Intrinsics.areEqual(adjustment, androidx.compose.foundation.text.selection.SelectionAdjustment.INSTANCE.getCharacter())) {
            return androidx.compose.ui.text.TextRangeKt.TextRange(rawStartOffset, rawEndOffset);
        }
        androidx.compose.foundation.text.selection.SelectionLayout selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA = androidx.compose.foundation.text.selection.SelectionLayoutKt.m1071getTextFieldSelectionLayoutRcvTLA(layoutResult, rawStartOffset, rawEndOffset, this.previousRawDragOffset, previousSelection != null ? previousSelection.getPackedValue() : androidx.compose.ui.text.TextRange.INSTANCE.m5300getZerod9O1mEE(), previousSelection == null, isStartHandle);
        if (previousSelection != null && !selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(this.previousSelectionLayout)) {
            return previousSelection.getPackedValue();
        }
        long jM1059toTextRanged9O1mEE = adjustment.adjust(selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA).m1059toTextRanged9O1mEE();
        this.previousSelectionLayout = selectionLayoutM1071getTextFieldSelectionLayoutRcvTLA;
        if (!isStartHandle) {
            rawStartOffset = rawEndOffset;
        }
        this.previousRawDragOffset = rawStartOffset;
        return jM1059toTextRanged9O1mEE;
    }

    public final void setDraggingHandle(androidx.compose.foundation.text.Handle handle) {
        this.draggingHandle.setValue(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextToolbarState(androidx.compose.foundation.text2.input.internal.selection.TextToolbarState textToolbarState) {
        this.textToolbarState.setValue(textToolbarState);
    }

    public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState getCursorHandle() {
        return (androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState) this.cursorHandle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getCursorHandleInBounds() {
        return ((java.lang.Boolean) this.cursorHandleInBounds.getValue()).booleanValue();
    }

    public final androidx.compose.ui.geometry.Rect getCursorRect() {
        return (androidx.compose.ui.geometry.Rect) this.cursorRect.getValue();
    }

    public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState getStartSelectionHandle() {
        return (androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState) this.startSelectionHandle.getValue();
    }

    public final androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState getEndSelectionHandle() {
        return (androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState) this.endSelectionHandle.getValue();
    }
}
