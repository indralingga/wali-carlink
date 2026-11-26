package androidx.compose.runtime;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\bA\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 ¯\u00012\u00020\u0001:\u0002¯\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\nJ\u0010\u00109\u001a\u00020\u00072\b\b\u0002\u0010:\u001a\u00020\nJ\u000e\u0010;\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0007J\u0006\u0010<\u001a\u000207J\u0006\u0010=\u001a\u000207J\u0010\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\nH\u0002J\b\u0010@\u001a\u000207H\u0002J\u0006\u0010A\u001a\u000207J\u0010\u0010B\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\nH\u0002J\u0010\u0010C\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\nH\u0002J \u0010D\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u0010E\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010F\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0002J\u0010\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020\nH\u0002J(\u0010H\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n2\u0006\u0010E\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010J\u001a\u00020\nJ\u0006\u0010K\u001a\u000207J\u000e\u0010L\u001a\u0002072\u0006\u00109\u001a\u00020\u0007J\u000e\u0010L\u001a\u0002072\u0006\u0010:\u001a\u00020\nJ \u0010M\u001a\u0002072\u0006\u0010#\u001a\u00020\n2\u0006\u0010J\u001a\u00020\n2\u0006\u0010N\u001a\u00020\nH\u0002JK\u0010O\u001a\u0002072\u0006\u0010?\u001a\u00020\n28\u0010P\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\bR\u0012\b\bS\u0012\u0004\b\b(:\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\bR\u0012\b\bS\u0012\u0004\b\b(T\u0012\u0004\u0012\u0002070QH\u0086\bJ\u0010\u0010U\u001a\u0004\u0018\u00010\u00012\u0006\u0010:\u001a\u00020\nJ\u0010\u0010V\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0002J\u000e\u0010W\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nJ\u0010\u0010X\u001a\u0004\u0018\u00010\u00012\u0006\u0010:\u001a\u00020\nJ\u000e\u0010Y\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nJ\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010[J\u001a\u0010\\\u001a\u0002012\u0006\u0010#\u001a\u00020\n2\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0006\u0010_\u001a\u00020^J\u000e\u0010`\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\nJ\u0016\u0010a\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nJ\u000e\u0010b\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\nJ\u0010\u0010c\u001a\u0002072\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u0010\u0010e\u001a\u0002072\u0006\u0010'\u001a\u00020\nH\u0002J\u0018\u0010f\u001a\u0002072\u0006\u0010'\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nH\u0002J\u000e\u0010 \u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\nJ\u000e\u0010g\u001a\b\u0012\u0004\u0012\u00020\n0hH\u0002J\u0010\u0010i\u001a\u0002072\b\b\u0002\u0010?\u001a\u00020\nJ \u0010j\u001a\u0002072\u0006\u0010k\u001a\u00020\n2\u0006\u0010l\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0002J&\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00070h2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\n2\b\b\u0002\u0010n\u001a\u00020\u000eJ\u000e\u0010o\u001a\u0002072\u0006\u0010p\u001a\u00020\nJ\u0010\u0010q\u001a\u0002072\u0006\u0010:\u001a\u00020\nH\u0002J$\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00070h2\u0006\u0010p\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\nJ\u0018\u0010s\u001a\u0002072\u0006\u0010:\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nH\u0002J$\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00070h2\u0006\u00109\u001a\u00020\u00072\u0006\u0010p\u001a\u00020\n2\u0006\u0010u\u001a\u00020\u0000J\u0010\u0010v\u001a\u0004\u0018\u00010\u00012\u0006\u00109\u001a\u00020\u0007J\u0010\u0010v\u001a\u0004\u0018\u00010\u00012\u0006\u0010:\u001a\u00020\nJ\u000e\u0010!\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nJ\u0010\u0010w\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0002J\u0018\u0010x\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH\u0002J\b\u0010y\u001a\u000207H\u0002J\u000e\u0010z\u001a\u0002072\u0006\u0010]\u001a\u00020^J\u0006\u0010{\u001a\u000207J\u0016\u0010|\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\u0006\u0010d\u001a\u00020^J@\u0010~\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2&\u0010/\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000201\u0018\u000100j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000201\u0018\u0001`2H\u0002J\u0006\u0010\u007f\u001a\u00020\u000eJ\u001b\u0010\u0080\u0001\u001a\u00020\u000e2\u0007\u0010\u0081\u0001\u001a\u00020\n2\u0007\u0010\u0082\u0001\u001a\u00020\nH\u0002J#\u0010\u0083\u0001\u001a\u0002072\u0007\u0010\u0081\u0001\u001a\u00020\n2\u0007\u0010\u0082\u0001\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nH\u0002J\u0007\u0010\u0084\u0001\u001a\u000207J\t\u0010\u0085\u0001\u001a\u00020\nH\u0002J\t\u0010\u0086\u0001\u001a\u000207H\u0002J\u000f\u0010\u0087\u0001\u001a\u0002072\u0006\u00109\u001a\u00020\u0007J\u0011\u0010\u0088\u0001\u001a\u0002072\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010:\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010\u0001J#\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010?\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010\u0001J\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0001J\u0007\u0010\u008a\u0001\u001a\u00020\nJ\u0007\u0010\u008b\u0001\u001a\u000207J\u0019\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\nJ\u001a\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u008d\u0001\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nJ\u0013\u0010\u008e\u0001\u001a\u0004\u0018\u0001012\u0006\u0010?\u001a\u00020\nH\u0002J\u001a\u0010\u008f\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001J%\u0010\u008f\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00012\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001J\u0007\u0010\u0092\u0001\u001a\u000207J\u000f\u0010\u0092\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\nJ\u001a\u0010\u0092\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0001J/\u0010\u0092\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\u000e2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001H\u0002J\u001a\u0010\u0094\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0001J$\u0010\u0094\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\n2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010v\u001a\u0004\u0018\u00010\u0001J\t\u0010\u0095\u0001\u001a\u00020^H\u0016J\u0019\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00072\u0006\u0010?\u001a\u00020\nH\u0000¢\u0006\u0003\b\u0097\u0001J\u0013\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u001b\u0010\u0099\u0001\u001a\u0002072\u0007\u0010\u009a\u0001\u001a\u00020\n2\u0007\u0010\u009b\u0001\u001a\u00020\nH\u0002J\u0011\u0010\u009c\u0001\u001a\u0002072\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u0011\u0010\u009d\u0001\u001a\u0002072\u0006\u0010?\u001a\u00020\nH\u0002J\u001a\u0010\u009e\u0001\u001a\u0002072\u0006\u0010?\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020&H\u0002J\u0019\u0010\u009f\u0001\u001a\u0002072\u0006\u00109\u001a\u00020\u00072\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u0011\u0010\u009f\u0001\u001a\u0002072\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u001b\u0010 \u0001\u001a\u0002072\u0006\u0010:\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010\u0001H\u0002J\u0011\u0010¡\u0001\u001a\u0002072\b\u0010d\u001a\u0004\u0018\u00010\u0001J\u000f\u0010¢\u0001\u001a\u000207H\u0000¢\u0006\u0003\b£\u0001J\u000f\u0010¤\u0001\u001a\u000207H\u0000¢\u0006\u0003\b¥\u0001J\u0016\u0010¦\u0001\u001a\u00020\n*\u00020\u001d2\u0007\u0010§\u0001\u001a\u00020\nH\u0002J\u0015\u0010F\u001a\u00020\n*\u00020\u001d2\u0007\u0010§\u0001\u001a\u00020\nH\u0002J\u0013\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\n0h*\u00020\u001dH\u0002J\u001b\u0010©\u0001\u001a\u000207*\b0ª\u0001j\u0003`«\u00012\u0006\u0010:\u001a\u00020\nH\u0002J\u0016\u0010¬\u0001\u001a\u00020\n*\u00020\u001d2\u0007\u0010§\u0001\u001a\u00020\nH\u0002J\u0014\u0010#\u001a\u00020\n*\u00020\u001d2\u0006\u0010:\u001a\u00020\nH\u0002J\u0016\u0010\u00ad\u0001\u001a\u00020\n*\u00020\u001d2\u0007\u0010§\u0001\u001a\u00020\nH\u0002J\u001e\u0010®\u0001\u001a\u000207*\u00020\u001d2\u0007\u0010§\u0001\u001a\u00020\n2\u0006\u0010F\u001a\u00020\nH\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fR\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010 \u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010\u0011R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\fR\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\fR\u0018\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010*X\u0082\u000e¢\u0006\u0004\n\u0002\u0010+R\u000e\u0010,\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010/\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000201\u0018\u000100j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000201\u0018\u0001`2X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006°\u0001"}, d2 = {"Landroidx/compose/runtime/SlotWriter;", "", "table", "Landroidx/compose/runtime/SlotTable;", "(Landroidx/compose/runtime/SlotTable;)V", "anchors", "Ljava/util/ArrayList;", "Landroidx/compose/runtime/Anchor;", "Lkotlin/collections/ArrayList;", "capacity", "", "getCapacity", "()I", "<set-?>", "", "closed", "getClosed", "()Z", "currentGroup", "getCurrentGroup", "currentGroupEnd", "getCurrentGroupEnd", "currentSlot", "currentSlotEnd", "endStack", "Landroidx/compose/runtime/IntStack;", "groupGapLen", "groupGapStart", "groups", "", "insertCount", "isGroupEnd", "isNode", "nodeCount", "nodeCountStack", "parent", "getParent", "pendingRecalculateMarks", "Landroidx/compose/runtime/PrioritySet;", "size", "getSize$runtime_release", "slots", "", "[Ljava/lang/Object;", "slotsGapLen", "slotsGapOwner", "slotsGapStart", "sourceInformationMap", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/HashMap;", "startStack", "getTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "advanceBy", "", "amount", "anchor", "index", "anchorIndex", "bashCurrentGroup", "beginInsert", "childContainsAnyMarks", "group", "clearSlotGap", "close", "containsAnyGroupMarks", "containsGroupMark", "dataAnchorToDataIndex", "gapLen", "dataIndex", "dataIndexToDataAddress", "dataIndexToDataAnchor", "gapStart", "endGroup", "endInsert", "ensureStarted", "fixParentAnchorsFor", "firstChild", "forEachData", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "data", "groupAux", "groupIndexToAddress", "groupKey", "groupObjectKey", "groupSize", "groupSlots", "", "groupSourceInformationFor", "sourceInformation", "", "groupsAsString", "indexInCurrentGroup", "indexInGroup", "indexInParent", "insertAux", "value", "insertGroups", "insertSlots", "keys", "", "markGroup", "moveAnchors", "originalLocation", "newLocation", "moveFrom", "removeSourceGroup", "moveGroup", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "moveGroupGapTo", "moveIntoGroupFrom", "moveSlotGapTo", "moveTo", "writer", "node", "parentAnchorToIndex", "parentIndexToAnchor", "recalculateMarks", "recordGroupSourceInformation", "recordGrouplessCallSourceInformationEnd", "recordGrouplessCallSourceInformationStart", "key", "removeAnchors", "removeGroup", "removeGroups", "start", "len", "removeSlots", "reset", "restoreCurrentGroupEnd", "saveCurrentGroupEnd", "seek", "set", "skip", "skipGroup", "skipToGroupEnd", "slot", "groupIndex", "sourceInformationOf", "startData", "aux", "objectKey", "startGroup", "dataKey", "startNode", "toString", "tryAnchor", "tryAnchor$runtime_release", "update", "updateAnchors", "previousGapStart", "newGapStart", "updateAux", "updateContainsMark", "updateContainsMarkNow", "updateNode", "updateNodeOfGroup", "updateParentNode", "verifyDataAnchors", "verifyDataAnchors$runtime_release", "verifyParentAnchors", "verifyParentAnchors$runtime_release", "auxIndex", "address", "dataIndexes", "groupAsString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "nodeIndex", "slotIndex", "updateDataIndex", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SlotWriter {
    private java.util.ArrayList<androidx.compose.runtime.Anchor> anchors;
    private boolean closed;
    private int currentGroup;
    private int currentGroupEnd;
    private int currentSlot;
    private int currentSlotEnd;
    private int groupGapLen;
    private int groupGapStart;
    private int[] groups;
    private int insertCount;
    private int nodeCount;
    private androidx.compose.runtime.PrioritySet pendingRecalculateMarks;
    private java.lang.Object[] slots;
    private int slotsGapLen;
    private int slotsGapOwner;
    private int slotsGapStart;
    private java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> sourceInformationMap;
    private final androidx.compose.runtime.SlotTable table;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.runtime.SlotWriter.Companion INSTANCE = new androidx.compose.runtime.SlotWriter.Companion(null);
    public static final int $stable = 8;
    private final androidx.compose.runtime.IntStack startStack = new androidx.compose.runtime.IntStack();
    private final androidx.compose.runtime.IntStack endStack = new androidx.compose.runtime.IntStack();
    private final androidx.compose.runtime.IntStack nodeCountStack = new androidx.compose.runtime.IntStack();
    private int parent = -1;

    private final int dataAnchorToDataIndex(int anchor, int gapLen, int capacity) {
        return anchor < 0 ? (capacity - gapLen) + anchor + 1 : anchor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dataIndexToDataAddress(int dataIndex) {
        return dataIndex < this.slotsGapStart ? dataIndex : dataIndex + this.slotsGapLen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dataIndexToDataAnchor(int index, int gapStart, int gapLen, int capacity) {
        return index > gapStart ? -(((capacity - gapLen) - index) + 1) : index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int groupIndexToAddress(int index) {
        return index < this.groupGapStart ? index : index + this.groupGapLen;
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final int getCurrentGroup() {
        return this.currentGroup;
    }

    public final int getCurrentGroupEnd() {
        return this.currentGroupEnd;
    }

    public final int getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: getTable$runtime_release, reason: from getter */
    public final androidx.compose.runtime.SlotTable getTable() {
        return this.table;
    }

    public final boolean indexInParent(int index) {
        int i = this.parent;
        return (index > i && index < this.currentGroupEnd) || (i == 0 && index == 0);
    }

    public final boolean isGroupEnd() {
        return this.currentGroup == this.currentGroupEnd;
    }

    public SlotWriter(androidx.compose.runtime.SlotTable slotTable) {
        this.table = slotTable;
        this.groups = slotTable.getGroups();
        this.slots = slotTable.getSlots();
        this.anchors = slotTable.getAnchors$runtime_release();
        this.sourceInformationMap = slotTable.getSourceInformationMap$runtime_release();
        this.groupGapStart = slotTable.getGroupsSize();
        this.groupGapLen = (this.groups.length / 5) - slotTable.getGroupsSize();
        this.slotsGapStart = slotTable.getSlotsSize();
        this.slotsGapLen = this.slots.length - slotTable.getSlotsSize();
        this.slotsGapOwner = slotTable.getGroupsSize();
        this.currentGroupEnd = slotTable.getGroupsSize();
    }

    public final boolean isNode() {
        int i = this.currentGroup;
        return i < this.currentGroupEnd && androidx.compose.runtime.SlotTableKt.isNode(this.groups, groupIndexToAddress(i));
    }

    public final boolean isNode(int index) {
        return androidx.compose.runtime.SlotTableKt.isNode(this.groups, groupIndexToAddress(index));
    }

    public final int nodeCount(int index) {
        return androidx.compose.runtime.SlotTableKt.nodeCount(this.groups, groupIndexToAddress(index));
    }

    public final int groupKey(int index) {
        return androidx.compose.runtime.SlotTableKt.key(this.groups, groupIndexToAddress(index));
    }

    public final java.lang.Object groupObjectKey(int index) {
        int iGroupIndexToAddress = groupIndexToAddress(index);
        if (androidx.compose.runtime.SlotTableKt.hasObjectKey(this.groups, iGroupIndexToAddress)) {
            return this.slots[androidx.compose.runtime.SlotTableKt.objectKeyIndex(this.groups, iGroupIndexToAddress)];
        }
        return null;
    }

    public final int groupSize(int index) {
        return androidx.compose.runtime.SlotTableKt.groupSize(this.groups, groupIndexToAddress(index));
    }

    public final java.lang.Object groupAux(int index) {
        int iGroupIndexToAddress = groupIndexToAddress(index);
        return androidx.compose.runtime.SlotTableKt.hasAux(this.groups, iGroupIndexToAddress) ? this.slots[auxIndex(this.groups, iGroupIndexToAddress)] : androidx.compose.runtime.Composer.INSTANCE.getEmpty();
    }

    public final boolean indexInCurrentGroup(int index) {
        return indexInGroup(index, this.currentGroup);
    }

    public final boolean indexInGroup(int index, int group) {
        int iIndexOf;
        int capacity;
        if (group == this.parent) {
            capacity = this.currentGroupEnd;
        } else if (group > this.startStack.peekOr(0) || (iIndexOf = this.startStack.indexOf(group)) < 0) {
            int iGroupSize = groupSize(group);
            capacity = iGroupSize + group;
        } else {
            capacity = (getCapacity() - this.groupGapLen) - this.endStack.peek(iIndexOf);
        }
        return index > group && index < capacity;
    }

    public final java.lang.Object node(int index) {
        int iGroupIndexToAddress = groupIndexToAddress(index);
        if (androidx.compose.runtime.SlotTableKt.isNode(this.groups, iGroupIndexToAddress)) {
            return this.slots[dataIndexToDataAddress(nodeIndex(this.groups, iGroupIndexToAddress))];
        }
        return null;
    }

    public final java.lang.Object node(androidx.compose.runtime.Anchor anchor) {
        return node(anchor.toIndexFor(this));
    }

    public final int parent(int index) {
        return parent(this.groups, index);
    }

    public final int parent(androidx.compose.runtime.Anchor anchor) {
        if (anchor.getValid()) {
            return parent(this.groups, anchorIndex(anchor));
        }
        return -1;
    }

    public final void close() {
        this.closed = true;
        if (this.startStack.isEmpty()) {
            moveGroupGapTo(getSize$runtime_release());
            moveSlotGapTo(this.slots.length - this.slotsGapLen, this.groupGapStart);
            clearSlotGap();
            recalculateMarks();
        }
        this.table.close$runtime_release(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap);
    }

    public final void reset() {
        if (this.insertCount == 0) {
            recalculateMarks();
            this.currentGroup = 0;
            this.currentGroupEnd = getCapacity() - this.groupGapLen;
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
            this.nodeCount = 0;
            return;
        }
        androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot reset when inserting".toString());
        throw new kotlin.KotlinNothingValueException();
    }

    public final java.lang.Object update(java.lang.Object value) {
        java.lang.Object objSkip = skip();
        set(value);
        return objSkip;
    }

    public final void updateAux(java.lang.Object value) {
        int iGroupIndexToAddress = groupIndexToAddress(this.currentGroup);
        if (androidx.compose.runtime.SlotTableKt.hasAux(this.groups, iGroupIndexToAddress)) {
            this.slots[dataIndexToDataAddress(auxIndex(this.groups, iGroupIndexToAddress))] = value;
        } else {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Updating the data of a group that was not created with a data slot".toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final void insertAux(java.lang.Object value) {
        if (this.insertCount >= 0) {
            int i = this.parent;
            int iGroupIndexToAddress = groupIndexToAddress(i);
            if (!androidx.compose.runtime.SlotTableKt.hasAux(this.groups, iGroupIndexToAddress)) {
                insertSlots(1, i);
                int iAuxIndex = auxIndex(this.groups, iGroupIndexToAddress);
                int iDataIndexToDataAddress = dataIndexToDataAddress(iAuxIndex);
                int i2 = this.currentSlot;
                if (i2 > iAuxIndex) {
                    int i3 = i2 - iAuxIndex;
                    if (i3 >= 3) {
                        throw new java.lang.IllegalStateException("Moving more than two slot not supported".toString());
                    }
                    if (i3 > 1) {
                        java.lang.Object[] objArr = this.slots;
                        objArr[iDataIndexToDataAddress + 2] = objArr[iDataIndexToDataAddress + 1];
                    }
                    java.lang.Object[] objArr2 = this.slots;
                    objArr2[iDataIndexToDataAddress + 1] = objArr2[iDataIndexToDataAddress];
                }
                androidx.compose.runtime.SlotTableKt.addAux(this.groups, iGroupIndexToAddress);
                this.slots[iDataIndexToDataAddress] = value;
                this.currentSlot++;
                return;
            }
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Group already has auxiliary data".toString());
            throw new kotlin.KotlinNothingValueException();
        }
        androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot insert auxiliary data when not inserting".toString());
        throw new kotlin.KotlinNothingValueException();
    }

    public final void recordGroupSourceInformation(java.lang.String sourceInformation) {
        if (this.insertCount > 0) {
            groupSourceInformationFor(this.parent, sourceInformation);
        }
    }

    public final void recordGrouplessCallSourceInformationStart(int key, java.lang.String value) {
        if (this.insertCount > 0) {
            groupSourceInformationFor(this.parent, null).startGrouplessCall(key, value);
        }
    }

    public final void recordGrouplessCallSourceInformationEnd() {
        if (this.insertCount > 0) {
            groupSourceInformationFor(this.parent, null).endGrouplessCall();
        }
    }

    private final androidx.compose.runtime.GroupSourceInformation groupSourceInformationFor(int parent, java.lang.String sourceInformation) {
        java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> map = this.sourceInformationMap;
        if (map == null) {
            map = new java.util.HashMap<>();
        }
        this.sourceInformationMap = map;
        java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> map2 = map;
        androidx.compose.runtime.Anchor anchor = anchor(parent);
        androidx.compose.runtime.GroupSourceInformation groupSourceInformation = map2.get(anchor);
        if (groupSourceInformation == null) {
            groupSourceInformation = new androidx.compose.runtime.GroupSourceInformation(0, sourceInformation);
            if (sourceInformation == null) {
                int iGroupSize = parent + 1;
                int i = this.currentGroup;
                while (iGroupSize < i) {
                    groupSourceInformation.reportGroup(this, iGroupSize);
                    iGroupSize += androidx.compose.runtime.SlotTableKt.groupSize(this.groups, iGroupSize);
                }
            }
            map2.put(anchor, groupSourceInformation);
        }
        return groupSourceInformation;
    }

    public final void updateNode(java.lang.Object value) {
        updateNodeOfGroup(this.currentGroup, value);
    }

    public final void updateNode(androidx.compose.runtime.Anchor anchor, java.lang.Object value) {
        updateNodeOfGroup(anchor.toIndexFor(this), value);
    }

    public final void updateParentNode(java.lang.Object value) {
        updateNodeOfGroup(this.parent, value);
    }

    public final void set(java.lang.Object value) {
        int i = this.currentSlot;
        if (i <= this.currentSlotEnd) {
            this.slots[dataIndexToDataAddress(i - 1)] = value;
        } else {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Writing to an invalid slot".toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final java.lang.Object set(int index, java.lang.Object value) {
        return set(this.currentGroup, index, value);
    }

    public final java.lang.Object set(int group, int index, java.lang.Object value) {
        int iSlotIndex = slotIndex(this.groups, groupIndexToAddress(group));
        int i = iSlotIndex + index;
        if (i >= iSlotIndex && i < dataIndex(this.groups, groupIndexToAddress(group + 1))) {
            int iDataIndexToDataAddress = dataIndexToDataAddress(i);
            java.lang.Object[] objArr = this.slots;
            java.lang.Object obj = objArr[iDataIndexToDataAddress];
            objArr[iDataIndexToDataAddress] = value;
            return obj;
        }
        androidx.compose.runtime.ComposerKt.composeRuntimeError(("Write to an invalid slot index " + index + " for group " + group).toString());
        throw new kotlin.KotlinNothingValueException();
    }

    public final java.lang.Object skip() {
        if (this.insertCount > 0) {
            insertSlots(1, this.parent);
        }
        java.lang.Object[] objArr = this.slots;
        int i = this.currentSlot;
        this.currentSlot = i + 1;
        return objArr[dataIndexToDataAddress(i)];
    }

    public final java.lang.Object slot(androidx.compose.runtime.Anchor anchor, int index) {
        return slot(anchorIndex(anchor), index);
    }

    public final java.lang.Object slot(int groupIndex, int index) {
        int iSlotIndex = slotIndex(this.groups, groupIndexToAddress(groupIndex));
        int iDataIndex = dataIndex(this.groups, groupIndexToAddress(groupIndex + 1));
        int i = index + iSlotIndex;
        if (iSlotIndex > i || i >= iDataIndex) {
            return androidx.compose.runtime.Composer.INSTANCE.getEmpty();
        }
        return this.slots[dataIndexToDataAddress(i)];
    }

    public final void advanceBy(int amount) {
        if (!(amount >= 0)) {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot seek backwards".toString());
            throw new kotlin.KotlinNothingValueException();
        }
        if (this.insertCount > 0) {
            throw new java.lang.IllegalStateException("Cannot call seek() while inserting".toString());
        }
        if (amount == 0) {
            return;
        }
        int i = this.currentGroup + amount;
        if (i >= this.parent && i <= this.currentGroupEnd) {
            this.currentGroup = i;
            int iDataIndex = dataIndex(this.groups, groupIndexToAddress(i));
            this.currentSlot = iDataIndex;
            this.currentSlotEnd = iDataIndex;
            return;
        }
        androidx.compose.runtime.ComposerKt.composeRuntimeError(("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')').toString());
        throw new kotlin.KotlinNothingValueException();
    }

    public final void seek(androidx.compose.runtime.Anchor anchor) {
        advanceBy(anchor.toIndexFor(this) - this.currentGroup);
    }

    public final void skipToGroupEnd() {
        int i = this.currentGroupEnd;
        this.currentGroup = i;
        this.currentSlot = dataIndex(this.groups, groupIndexToAddress(i));
    }

    public final void beginInsert() {
        int i = this.insertCount;
        this.insertCount = i + 1;
        if (i == 0) {
            saveCurrentGroupEnd();
        }
    }

    public final void endInsert() {
        int i = this.insertCount;
        if (i <= 0) {
            throw new java.lang.IllegalStateException("Unbalanced begin/end insert".toString());
        }
        int i2 = i - 1;
        this.insertCount = i2;
        if (i2 == 0) {
            if (this.nodeCountStack.getTos() == this.startStack.getTos()) {
                restoreCurrentGroupEnd();
            } else {
                androidx.compose.runtime.ComposerKt.composeRuntimeError("startGroup/endGroup mismatch while inserting".toString());
                throw new kotlin.KotlinNothingValueException();
            }
        }
    }

    public final void startGroup() {
        if (this.insertCount == 0) {
            startGroup(0, androidx.compose.runtime.Composer.INSTANCE.getEmpty(), false, androidx.compose.runtime.Composer.INSTANCE.getEmpty());
        } else {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Key must be supplied when inserting".toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final void startGroup(int key) {
        startGroup(key, androidx.compose.runtime.Composer.INSTANCE.getEmpty(), false, androidx.compose.runtime.Composer.INSTANCE.getEmpty());
    }

    public final void startGroup(int key, java.lang.Object dataKey) {
        startGroup(key, dataKey, false, androidx.compose.runtime.Composer.INSTANCE.getEmpty());
    }

    public final void startNode(int key, java.lang.Object objectKey) {
        startGroup(key, objectKey, true, androidx.compose.runtime.Composer.INSTANCE.getEmpty());
    }

    public final void startNode(int key, java.lang.Object objectKey, java.lang.Object node) {
        startGroup(key, objectKey, true, node);
    }

    public final void startData(int key, java.lang.Object objectKey, java.lang.Object aux) {
        startGroup(key, objectKey, false, aux);
    }

    public final void startData(int key, java.lang.Object aux) {
        startGroup(key, androidx.compose.runtime.Composer.INSTANCE.getEmpty(), false, aux);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startGroup(int key, java.lang.Object objectKey, boolean isNode, java.lang.Object aux) {
        int iGroupSize;
        androidx.compose.runtime.GroupSourceInformation groupSourceInformationSourceInformationOf;
        int i = this.parent;
        java.lang.Object[] objArr = this.insertCount > 0;
        this.nodeCountStack.push(this.nodeCount);
        if (objArr != false) {
            insertGroups(1);
            int i2 = this.currentGroup;
            int iGroupIndexToAddress = groupIndexToAddress(i2);
            int i3 = objectKey != androidx.compose.runtime.Composer.INSTANCE.getEmpty() ? 1 : 0;
            int i4 = (isNode || aux == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) ? 0 : 1;
            androidx.compose.runtime.SlotTableKt.initGroup(this.groups, iGroupIndexToAddress, key, isNode, i3, i4, this.parent, this.currentSlot);
            this.currentSlotEnd = this.currentSlot;
            int i5 = (isNode ? 1 : 0) + i3 + i4;
            if (i5 > 0) {
                insertSlots(i5, i2);
                java.lang.Object[] objArr2 = this.slots;
                int i6 = this.currentSlot;
                if (isNode) {
                    objArr2[i6] = aux;
                    i6++;
                }
                if (i3 != 0) {
                    objArr2[i6] = objectKey;
                    i6++;
                }
                if (i4 != 0) {
                    objArr2[i6] = aux;
                    i6++;
                }
                this.currentSlot = i6;
            }
            this.nodeCount = 0;
            iGroupSize = i2 + 1;
            this.parent = i2;
            this.currentGroup = iGroupSize;
            if (i >= 0 && (groupSourceInformationSourceInformationOf = sourceInformationOf(i)) != null) {
                groupSourceInformationSourceInformationOf.reportGroup(this, i2);
            }
        } else {
            this.startStack.push(i);
            saveCurrentGroupEnd();
            int i7 = this.currentGroup;
            int iGroupIndexToAddress2 = groupIndexToAddress(i7);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(aux, androidx.compose.runtime.Composer.INSTANCE.getEmpty())) {
                if (isNode) {
                    updateNode(aux);
                } else {
                    updateAux(aux);
                }
            }
            this.currentSlot = slotIndex(this.groups, iGroupIndexToAddress2);
            this.currentSlotEnd = dataIndex(this.groups, groupIndexToAddress(this.currentGroup + 1));
            this.nodeCount = androidx.compose.runtime.SlotTableKt.nodeCount(this.groups, iGroupIndexToAddress2);
            this.parent = i7;
            this.currentGroup = i7 + 1;
            iGroupSize = i7 + androidx.compose.runtime.SlotTableKt.groupSize(this.groups, iGroupIndexToAddress2);
        }
        this.currentGroupEnd = iGroupSize;
    }

    public final int endGroup() {
        boolean z = this.insertCount > 0;
        int i = this.currentGroup;
        int i2 = this.currentGroupEnd;
        int i3 = this.parent;
        int iGroupIndexToAddress = groupIndexToAddress(i3);
        int i4 = this.nodeCount;
        int i5 = i - i3;
        boolean zIsNode = androidx.compose.runtime.SlotTableKt.isNode(this.groups, iGroupIndexToAddress);
        if (z) {
            androidx.compose.runtime.SlotTableKt.updateGroupSize(this.groups, iGroupIndexToAddress, i5);
            androidx.compose.runtime.SlotTableKt.updateNodeCount(this.groups, iGroupIndexToAddress, i4);
            this.nodeCount = this.nodeCountStack.pop() + (zIsNode ? 1 : i4);
            this.parent = parent(this.groups, i3);
        } else {
            if ((i != i2 ? 0 : 1) != 0) {
                int iGroupSize = androidx.compose.runtime.SlotTableKt.groupSize(this.groups, iGroupIndexToAddress);
                int iNodeCount = androidx.compose.runtime.SlotTableKt.nodeCount(this.groups, iGroupIndexToAddress);
                androidx.compose.runtime.SlotTableKt.updateGroupSize(this.groups, iGroupIndexToAddress, i5);
                androidx.compose.runtime.SlotTableKt.updateNodeCount(this.groups, iGroupIndexToAddress, i4);
                int iPop = this.startStack.pop();
                restoreCurrentGroupEnd();
                this.parent = iPop;
                int iParent = parent(this.groups, i3);
                int iPop2 = this.nodeCountStack.pop();
                this.nodeCount = iPop2;
                if (iParent == iPop) {
                    this.nodeCount = iPop2 + (zIsNode ? 0 : i4 - iNodeCount);
                } else {
                    int i6 = i5 - iGroupSize;
                    int i7 = zIsNode ? 0 : i4 - iNodeCount;
                    if (i6 != 0 || i7 != 0) {
                        while (iParent != 0 && iParent != iPop && (i7 != 0 || i6 != 0)) {
                            int iGroupIndexToAddress2 = groupIndexToAddress(iParent);
                            if (i6 != 0) {
                                androidx.compose.runtime.SlotTableKt.updateGroupSize(this.groups, iGroupIndexToAddress2, androidx.compose.runtime.SlotTableKt.groupSize(this.groups, iGroupIndexToAddress2) + i6);
                            }
                            if (i7 != 0) {
                                int[] iArr = this.groups;
                                androidx.compose.runtime.SlotTableKt.updateNodeCount(iArr, iGroupIndexToAddress2, androidx.compose.runtime.SlotTableKt.nodeCount(iArr, iGroupIndexToAddress2) + i7);
                            }
                            if (androidx.compose.runtime.SlotTableKt.isNode(this.groups, iGroupIndexToAddress2)) {
                                i7 = 0;
                            }
                            iParent = parent(this.groups, iParent);
                        }
                    }
                    this.nodeCount += i7;
                }
            } else {
                androidx.compose.runtime.ComposerKt.composeRuntimeError("Expected to be at the end of a group".toString());
                throw new kotlin.KotlinNothingValueException();
            }
        }
        return i4;
    }

    public final void ensureStarted(int index) {
        if (!(this.insertCount <= 0)) {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot call ensureStarted() while inserting".toString());
            throw new kotlin.KotlinNothingValueException();
        }
        int i = this.parent;
        if (i != index) {
            if (index >= i && index < this.currentGroupEnd) {
                int i2 = this.currentGroup;
                int i3 = this.currentSlot;
                int i4 = this.currentSlotEnd;
                this.currentGroup = index;
                startGroup();
                this.currentGroup = i2;
                this.currentSlot = i3;
                this.currentSlotEnd = i4;
                return;
            }
            androidx.compose.runtime.ComposerKt.composeRuntimeError(("Started group at " + index + " must be a subgroup of the group at " + i).toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final void ensureStarted(androidx.compose.runtime.Anchor anchor) {
        ensureStarted(anchor.toIndexFor(this));
    }

    public final int skipGroup() {
        int iGroupIndexToAddress = groupIndexToAddress(this.currentGroup);
        int iGroupSize = this.currentGroup + androidx.compose.runtime.SlotTableKt.groupSize(this.groups, iGroupIndexToAddress);
        this.currentGroup = iGroupSize;
        this.currentSlot = dataIndex(this.groups, groupIndexToAddress(iGroupSize));
        if (androidx.compose.runtime.SlotTableKt.isNode(this.groups, iGroupIndexToAddress)) {
            return 1;
        }
        return androidx.compose.runtime.SlotTableKt.nodeCount(this.groups, iGroupIndexToAddress);
    }

    public final boolean removeGroup() {
        androidx.compose.runtime.Anchor anchorTryAnchor$runtime_release;
        if (this.insertCount == 0) {
            int i = this.currentGroup;
            int i2 = this.currentSlot;
            int iSkipGroup = skipGroup();
            androidx.compose.runtime.GroupSourceInformation groupSourceInformationSourceInformationOf = sourceInformationOf(this.parent);
            if (groupSourceInformationSourceInformationOf != null && (anchorTryAnchor$runtime_release = tryAnchor$runtime_release(i)) != null) {
                groupSourceInformationSourceInformationOf.removeAnchor(anchorTryAnchor$runtime_release);
            }
            androidx.compose.runtime.PrioritySet prioritySet = this.pendingRecalculateMarks;
            if (prioritySet != null) {
                while (prioritySet.isNotEmpty() && prioritySet.peek() >= i) {
                    prioritySet.takeMax();
                }
            }
            boolean zRemoveGroups = removeGroups(i, this.currentGroup - i);
            removeSlots(i2, this.currentSlot - i2, i - 1);
            this.currentGroup = i;
            this.currentSlot = i2;
            this.nodeCount -= iSkipGroup;
            return zRemoveGroups;
        }
        androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot remove group while inserting".toString());
        throw new kotlin.KotlinNothingValueException();
    }

    public final java.util.Iterator<java.lang.Object> groupSlots() {
        int iDataIndex = dataIndex(this.groups, groupIndexToAddress(this.currentGroup));
        int[] iArr = this.groups;
        int i = this.currentGroup;
        return new androidx.compose.runtime.SlotWriter.AnonymousClass1(iDataIndex, dataIndex(iArr, groupIndexToAddress(i + groupSize(i))), this);
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.SlotWriter$groupSlots$1, reason: invalid class name */
    /* JADX INFO: compiled from: SlotTable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\t\u0010\t\u001a\u00020\nH\u0096\u0002J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"androidx/compose/runtime/SlotWriter$groupSlots$1", "", "", "current", "", "getCurrent", "()I", "setCurrent", "(I)V", "hasNext", "", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements java.util.Iterator<java.lang.Object>, kotlin.jvm.internal.markers.KMappedMarker {
        final /* synthetic */ int $end;
        private int current;
        final /* synthetic */ androidx.compose.runtime.SlotWriter this$0;

        public final int getCurrent() {
            return this.current;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current < this.$end;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCurrent(int i) {
            this.current = i;
        }

        AnonymousClass1(int i, int i2, androidx.compose.runtime.SlotWriter slotWriter) {
            this.$end = i2;
            this.this$0 = slotWriter;
            this.current = i;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            if (!hasNext()) {
                return null;
            }
            java.lang.Object[] objArr = this.this$0.slots;
            androidx.compose.runtime.SlotWriter slotWriter = this.this$0;
            int i = this.current;
            this.current = i + 1;
            return objArr[slotWriter.dataIndexToDataAddress(i)];
        }
    }

    public final void forEachData(int group, kotlin.jvm.functions.Function2<? super java.lang.Integer, java.lang.Object, kotlin.Unit> block) {
        int iSlotIndex = slotIndex(this.groups, groupIndexToAddress(group));
        int iDataIndex = dataIndex(this.groups, groupIndexToAddress(group + 1));
        for (int i = iSlotIndex; i < iDataIndex; i++) {
            block.invoke(java.lang.Integer.valueOf(i - iSlotIndex), this.slots[dataIndexToDataAddress(i)]);
        }
    }

    public final void moveGroup(int offset) {
        if (!(this.insertCount == 0)) {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Cannot move a group while inserting".toString());
            throw new kotlin.KotlinNothingValueException();
        }
        if (!(offset >= 0)) {
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Parameter offset is out of bounds".toString());
            throw new kotlin.KotlinNothingValueException();
        }
        if (offset == 0) {
            return;
        }
        int i = this.currentGroup;
        int i2 = this.parent;
        int i3 = this.currentGroupEnd;
        int iGroupSize = i;
        for (int i4 = offset; i4 > 0; i4--) {
            iGroupSize += androidx.compose.runtime.SlotTableKt.groupSize(this.groups, groupIndexToAddress(iGroupSize));
            if (!(iGroupSize <= i3)) {
                androidx.compose.runtime.ComposerKt.composeRuntimeError("Parameter offset is out of bounds".toString());
                throw new kotlin.KotlinNothingValueException();
            }
        }
        int iGroupSize2 = androidx.compose.runtime.SlotTableKt.groupSize(this.groups, groupIndexToAddress(iGroupSize));
        int i5 = this.currentSlot;
        int iDataIndex = dataIndex(this.groups, groupIndexToAddress(iGroupSize));
        int i6 = iGroupSize + iGroupSize2;
        int iDataIndex2 = dataIndex(this.groups, groupIndexToAddress(i6));
        int i7 = iDataIndex2 - iDataIndex;
        insertSlots(i7, java.lang.Math.max(this.currentGroup - 1, 0));
        insertGroups(iGroupSize2);
        int[] iArr = this.groups;
        int iGroupIndexToAddress = groupIndexToAddress(i6) * 5;
        kotlin.collections.ArraysKt.copyInto(iArr, iArr, groupIndexToAddress(i) * 5, iGroupIndexToAddress, (iGroupSize2 * 5) + iGroupIndexToAddress);
        if (i7 > 0) {
            java.lang.Object[] objArr = this.slots;
            kotlin.collections.ArraysKt.copyInto(objArr, objArr, i5, dataIndexToDataAddress(iDataIndex + i7), dataIndexToDataAddress(iDataIndex2 + i7));
        }
        int i8 = iDataIndex + i7;
        int i9 = i8 - i5;
        int i10 = this.slotsGapStart;
        int i11 = this.slotsGapLen;
        int length = this.slots.length;
        int i12 = this.slotsGapOwner;
        int i13 = i + iGroupSize2;
        int i14 = i;
        while (i14 < i13) {
            int iGroupIndexToAddress2 = groupIndexToAddress(i14);
            int i15 = i10;
            int i16 = i9;
            updateDataIndex(iArr, iGroupIndexToAddress2, dataIndexToDataAnchor(dataIndex(iArr, iGroupIndexToAddress2) - i9, i12 < iGroupIndexToAddress2 ? 0 : i15, i11, length));
            i14++;
            i10 = i15;
            i9 = i16;
        }
        moveAnchors(i6, i, iGroupSize2);
        if (!removeGroups(i6, iGroupSize2)) {
            fixParentAnchorsFor(i2, this.currentGroupEnd, i);
            if (i7 > 0) {
                removeSlots(i8, i7, i6 - 1);
                return;
            }
            return;
        }
        androidx.compose.runtime.ComposerKt.composeRuntimeError("Unexpectedly removed anchors".toString());
        throw new kotlin.KotlinNothingValueException();
    }

    /* JADX INFO: compiled from: SlotTable.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0002¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/SlotWriter$Companion;", "", "()V", "moveGroup", "", "Landroidx/compose/runtime/Anchor;", "fromWriter", "Landroidx/compose/runtime/SlotWriter;", "fromIndex", "", "toWriter", "updateFromCursor", "", "updateToCursor", "removeSourceGroup", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static /* synthetic */ java.util.List moveGroup$default(androidx.compose.runtime.SlotWriter.Companion companion, androidx.compose.runtime.SlotWriter slotWriter, int i, androidx.compose.runtime.SlotWriter slotWriter2, boolean z, boolean z2, boolean z3, int i2, java.lang.Object obj) {
            if ((i2 & 32) != 0) {
                z3 = true;
            }
            return companion.moveGroup(slotWriter, i, slotWriter2, z, z2, z3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final java.util.List<androidx.compose.runtime.Anchor> moveGroup(androidx.compose.runtime.SlotWriter fromWriter, int fromIndex, androidx.compose.runtime.SlotWriter toWriter, boolean updateFromCursor, boolean updateToCursor, boolean removeSourceGroup) {
            boolean z;
            java.util.ArrayList arrayListEmptyList;
            int i;
            boolean z2;
            java.util.HashMap map;
            int iGroupSize = fromWriter.groupSize(fromIndex);
            int i2 = fromIndex + iGroupSize;
            int iDataIndex = fromWriter.dataIndex(fromIndex);
            int iDataIndex2 = fromWriter.dataIndex(i2);
            int i3 = iDataIndex2 - iDataIndex;
            boolean zContainsAnyGroupMarks = fromWriter.containsAnyGroupMarks(fromIndex);
            toWriter.insertGroups(iGroupSize);
            toWriter.insertSlots(i3, toWriter.getCurrentGroup());
            if (fromWriter.groupGapStart < i2) {
                fromWriter.moveGroupGapTo(i2);
            }
            if (fromWriter.slotsGapStart < iDataIndex2) {
                fromWriter.moveSlotGapTo(iDataIndex2, i2);
            }
            int[] iArr = toWriter.groups;
            int currentGroup = toWriter.getCurrentGroup();
            kotlin.collections.ArraysKt.copyInto(fromWriter.groups, iArr, currentGroup * 5, fromIndex * 5, i2 * 5);
            java.lang.Object[] objArr = toWriter.slots;
            int i4 = toWriter.currentSlot;
            kotlin.collections.ArraysKt.copyInto(fromWriter.slots, objArr, i4, iDataIndex, iDataIndex2);
            int parent = toWriter.getParent();
            androidx.compose.runtime.SlotTableKt.updateParentAnchor(iArr, currentGroup, parent);
            int i5 = currentGroup - fromIndex;
            int i6 = currentGroup + iGroupSize;
            int iDataIndex3 = i4 - toWriter.dataIndex(iArr, currentGroup);
            int i7 = toWriter.slotsGapOwner;
            int i8 = toWriter.slotsGapLen;
            int length = objArr.length;
            int i9 = i7;
            int i10 = currentGroup;
            while (true) {
                z = false;
                if (i10 >= i6) {
                    break;
                }
                if (i10 != currentGroup) {
                    androidx.compose.runtime.SlotTableKt.updateParentAnchor(iArr, i10, androidx.compose.runtime.SlotTableKt.parentAnchor(iArr, i10) + i5);
                }
                int i11 = iDataIndex3;
                androidx.compose.runtime.SlotTableKt.updateDataAnchor(iArr, i10, toWriter.dataIndexToDataAnchor(toWriter.dataIndex(iArr, i10) + iDataIndex3, i9 >= i10 ? toWriter.slotsGapStart : 0, i8, length));
                if (i10 == i9) {
                    i9++;
                }
                i10++;
                iDataIndex3 = i11;
                i6 = i6;
            }
            int i12 = i6;
            toWriter.slotsGapOwner = i9;
            int iLocationOf = androidx.compose.runtime.SlotTableKt.locationOf(fromWriter.anchors, fromIndex, fromWriter.getSize$runtime_release());
            int iLocationOf2 = androidx.compose.runtime.SlotTableKt.locationOf(fromWriter.anchors, i2, fromWriter.getSize$runtime_release());
            if (iLocationOf < iLocationOf2) {
                java.util.ArrayList arrayList = fromWriter.anchors;
                java.util.ArrayList arrayList2 = new java.util.ArrayList(iLocationOf2 - iLocationOf);
                for (int i13 = iLocationOf; i13 < iLocationOf2; i13++) {
                    androidx.compose.runtime.Anchor anchor = (androidx.compose.runtime.Anchor) arrayList.get(i13);
                    anchor.setLocation$runtime_release(anchor.getLocation() + i5);
                    arrayList2.add(anchor);
                }
                toWriter.anchors.addAll(androidx.compose.runtime.SlotTableKt.locationOf(toWriter.anchors, toWriter.getCurrentGroup(), toWriter.getSize$runtime_release()), arrayList2);
                arrayList.subList(iLocationOf, iLocationOf2).clear();
                arrayListEmptyList = arrayList2;
            } else {
                arrayListEmptyList = kotlin.collections.CollectionsKt.emptyList();
            }
            if ((!arrayListEmptyList.isEmpty()) && (map = fromWriter.sourceInformationMap) != null) {
                java.util.HashMap map2 = toWriter.sourceInformationMap;
                int size = arrayListEmptyList.size();
                for (int i14 = 0; i14 < size; i14++) {
                    androidx.compose.runtime.Anchor anchor2 = arrayListEmptyList.get(i14);
                    androidx.compose.runtime.GroupSourceInformation groupSourceInformation = (androidx.compose.runtime.GroupSourceInformation) map.get(anchor2);
                    if (groupSourceInformation != null) {
                        map.remove(anchor2);
                        if (map2 == null) {
                            androidx.compose.runtime.SlotWriter.Companion companion = androidx.compose.runtime.SlotWriter.INSTANCE;
                            map2 = new java.util.HashMap();
                            toWriter.sourceInformationMap = map2;
                        }
                        map2.put(anchor2, groupSourceInformation);
                    }
                }
                if (map.isEmpty()) {
                    fromWriter.sourceInformationMap = null;
                }
            }
            int parent2 = toWriter.getParent();
            androidx.compose.runtime.GroupSourceInformation groupSourceInformationSourceInformationOf = toWriter.sourceInformationOf(parent);
            if (groupSourceInformationSourceInformationOf != null) {
                int iGroupSize2 = parent2 + 1;
                int currentGroup2 = toWriter.getCurrentGroup();
                int i15 = -1;
                while (iGroupSize2 < currentGroup2) {
                    i15 = iGroupSize2;
                    iGroupSize2 = androidx.compose.runtime.SlotTableKt.groupSize(toWriter.groups, iGroupSize2) + iGroupSize2;
                }
                groupSourceInformationSourceInformationOf.addGroupAfter(toWriter, i15, currentGroup2);
            }
            int iParent = fromWriter.parent(fromIndex);
            if (!removeSourceGroup) {
                i = 1;
                z2 = z;
            } else if (!updateFromCursor) {
                boolean zRemoveGroups = fromWriter.removeGroups(fromIndex, iGroupSize);
                i = 1;
                fromWriter.removeSlots(iDataIndex, i3, fromIndex - 1);
                z2 = zRemoveGroups;
            } else {
                boolean z3 = iParent >= 0;
                if (z3) {
                    fromWriter.startGroup();
                    fromWriter.advanceBy(iParent - fromWriter.getCurrentGroup());
                    fromWriter.startGroup();
                }
                fromWriter.advanceBy(fromIndex - fromWriter.getCurrentGroup());
                boolean zRemoveGroup = fromWriter.removeGroup();
                if (z3) {
                    fromWriter.skipToGroupEnd();
                    fromWriter.endGroup();
                    fromWriter.skipToGroupEnd();
                    fromWriter.endGroup();
                }
                z = zRemoveGroup;
                i = 1;
                z2 = z;
            }
            if ((!z2) != 0) {
                toWriter.nodeCount += androidx.compose.runtime.SlotTableKt.isNode(iArr, currentGroup) ? i : androidx.compose.runtime.SlotTableKt.nodeCount(iArr, currentGroup);
                if (updateToCursor) {
                    toWriter.currentGroup = i12;
                    toWriter.currentSlot = i4 + i3;
                }
                if (zContainsAnyGroupMarks) {
                    toWriter.updateContainsMark(parent);
                }
                return arrayListEmptyList;
            }
            androidx.compose.runtime.ComposerKt.composeRuntimeError("Unexpectedly removed anchors".toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    public final java.util.List<androidx.compose.runtime.Anchor> moveTo(androidx.compose.runtime.Anchor anchor, int offset, androidx.compose.runtime.SlotWriter writer) {
        androidx.compose.runtime.ComposerKt.runtimeCheck(writer.insertCount > 0);
        androidx.compose.runtime.ComposerKt.runtimeCheck(this.insertCount == 0);
        androidx.compose.runtime.ComposerKt.runtimeCheck(anchor.getValid());
        int iAnchorIndex = anchorIndex(anchor) + offset;
        int i = this.currentGroup;
        androidx.compose.runtime.ComposerKt.runtimeCheck(i <= iAnchorIndex && iAnchorIndex < this.currentGroupEnd);
        int iParent = parent(iAnchorIndex);
        int iGroupSize = groupSize(iAnchorIndex);
        int iNodeCount = isNode(iAnchorIndex) ? 1 : nodeCount(iAnchorIndex);
        java.util.List<androidx.compose.runtime.Anchor> listMoveGroup$default = androidx.compose.runtime.SlotWriter.Companion.moveGroup$default(INSTANCE, this, iAnchorIndex, writer, false, false, false, 32, null);
        updateContainsMark(iParent);
        boolean z = iNodeCount > 0;
        while (iParent >= i) {
            int iGroupIndexToAddress = groupIndexToAddress(iParent);
            int[] iArr = this.groups;
            androidx.compose.runtime.SlotTableKt.updateGroupSize(iArr, iGroupIndexToAddress, androidx.compose.runtime.SlotTableKt.groupSize(iArr, iGroupIndexToAddress) - iGroupSize);
            if (z) {
                if (androidx.compose.runtime.SlotTableKt.isNode(this.groups, iGroupIndexToAddress)) {
                    z = false;
                } else {
                    int[] iArr2 = this.groups;
                    androidx.compose.runtime.SlotTableKt.updateNodeCount(iArr2, iGroupIndexToAddress, androidx.compose.runtime.SlotTableKt.nodeCount(iArr2, iGroupIndexToAddress) - iNodeCount);
                }
            }
            iParent = parent(iParent);
        }
        if (z) {
            androidx.compose.runtime.ComposerKt.runtimeCheck(this.nodeCount >= iNodeCount);
            this.nodeCount -= iNodeCount;
        }
        return listMoveGroup$default;
    }

    public static /* synthetic */ java.util.List moveFrom$default(androidx.compose.runtime.SlotWriter slotWriter, androidx.compose.runtime.SlotTable slotTable, int i, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return slotWriter.moveFrom(slotTable, i, z);
    }

    public final java.util.List<androidx.compose.runtime.Anchor> moveFrom(androidx.compose.runtime.SlotTable table, int index, boolean removeSourceGroup) {
        androidx.compose.runtime.ComposerKt.runtimeCheck(this.insertCount > 0);
        if (index == 0 && this.currentGroup == 0 && this.table.getGroupsSize() == 0 && androidx.compose.runtime.SlotTableKt.groupSize(table.getGroups(), index) == table.getGroupsSize()) {
            int[] iArr = this.groups;
            java.lang.Object[] objArr = this.slots;
            java.util.ArrayList<androidx.compose.runtime.Anchor> arrayList = this.anchors;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> map = this.sourceInformationMap;
            int[] groups = table.getGroups();
            int groupsSize = table.getGroupsSize();
            java.lang.Object[] slots = table.getSlots();
            int slotsSize = table.getSlotsSize();
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> sourceInformationMap$runtime_release = table.getSourceInformationMap$runtime_release();
            this.groups = groups;
            this.slots = slots;
            this.anchors = table.getAnchors$runtime_release();
            this.groupGapStart = groupsSize;
            this.groupGapLen = (groups.length / 5) - groupsSize;
            this.slotsGapStart = slotsSize;
            this.slotsGapLen = slots.length - slotsSize;
            this.slotsGapOwner = groupsSize;
            this.sourceInformationMap = sourceInformationMap$runtime_release;
            table.setTo$runtime_release(iArr, 0, objArr, 0, arrayList, map);
            return this.anchors;
        }
        androidx.compose.runtime.SlotWriter slotWriterOpenWriter = table.openWriter();
        try {
            return INSTANCE.moveGroup(slotWriterOpenWriter, index, this, true, true, removeSourceGroup);
        } finally {
            slotWriterOpenWriter.close();
        }
    }

    public final void bashCurrentGroup() {
        androidx.compose.runtime.SlotTableKt.updateGroupKey(this.groups, this.currentGroup, -3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public final java.util.List<androidx.compose.runtime.Anchor> moveIntoGroupFrom(int offset, androidx.compose.runtime.SlotTable table, int index) {
        boolean z;
        if (this.insertCount <= 0) {
            z = groupSize(this.currentGroup + offset) == 1;
        }
        androidx.compose.runtime.ComposerKt.runtimeCheck(z);
        int i = this.currentGroup;
        int i2 = this.currentSlot;
        int i3 = this.currentSlotEnd;
        advanceBy(offset);
        startGroup();
        beginInsert();
        androidx.compose.runtime.SlotWriter slotWriterOpenWriter = table.openWriter();
        try {
            java.util.List<androidx.compose.runtime.Anchor> listMoveGroup$default = androidx.compose.runtime.SlotWriter.Companion.moveGroup$default(INSTANCE, slotWriterOpenWriter, index, this, false, true, false, 32, null);
            slotWriterOpenWriter.close();
            endInsert();
            endGroup();
            this.currentGroup = i;
            this.currentSlot = i2;
            this.currentSlotEnd = i3;
            return listMoveGroup$default;
        } catch (java.lang.Throwable th) {
            slotWriterOpenWriter.close();
            throw th;
        }
    }

    public static /* synthetic */ androidx.compose.runtime.Anchor anchor$default(androidx.compose.runtime.SlotWriter slotWriter, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = slotWriter.currentGroup;
        }
        return slotWriter.anchor(i);
    }

    public final androidx.compose.runtime.Anchor anchor(int index) {
        java.util.ArrayList<androidx.compose.runtime.Anchor> arrayList = this.anchors;
        int iSearch = androidx.compose.runtime.SlotTableKt.search(arrayList, index, getSize$runtime_release());
        if (iSearch < 0) {
            if (index > this.groupGapStart) {
                index = -(getSize$runtime_release() - index);
            }
            androidx.compose.runtime.Anchor anchor = new androidx.compose.runtime.Anchor(index);
            arrayList.add(-(iSearch + 1), anchor);
            return anchor;
        }
        return arrayList.get(iSearch);
    }

    public static /* synthetic */ void markGroup$default(androidx.compose.runtime.SlotWriter slotWriter, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = slotWriter.parent;
        }
        slotWriter.markGroup(i);
    }

    public final void markGroup(int group) {
        int iGroupIndexToAddress = groupIndexToAddress(group);
        if (androidx.compose.runtime.SlotTableKt.hasMark(this.groups, iGroupIndexToAddress)) {
            return;
        }
        androidx.compose.runtime.SlotTableKt.updateMark(this.groups, iGroupIndexToAddress, true);
        if (androidx.compose.runtime.SlotTableKt.containsMark(this.groups, iGroupIndexToAddress)) {
            return;
        }
        updateContainsMark(parent(group));
    }

    private final boolean containsGroupMark(int group) {
        return group >= 0 && androidx.compose.runtime.SlotTableKt.containsMark(this.groups, groupIndexToAddress(group));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean containsAnyGroupMarks(int group) {
        return group >= 0 && androidx.compose.runtime.SlotTableKt.containsAnyMark(this.groups, groupIndexToAddress(group));
    }

    private final void recalculateMarks() {
        androidx.compose.runtime.PrioritySet prioritySet = this.pendingRecalculateMarks;
        if (prioritySet != null) {
            while (prioritySet.isNotEmpty()) {
                updateContainsMarkNow(prioritySet.takeMax(), prioritySet);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateContainsMark(int group) {
        if (group >= 0) {
            androidx.compose.runtime.PrioritySet prioritySet = this.pendingRecalculateMarks;
            if (prioritySet == null) {
                prioritySet = new androidx.compose.runtime.PrioritySet(null, 1, 0 == true ? 1 : 0);
                this.pendingRecalculateMarks = prioritySet;
            }
            prioritySet.add(group);
        }
    }

    private final void updateContainsMarkNow(int group, androidx.compose.runtime.PrioritySet set) {
        int iGroupIndexToAddress = groupIndexToAddress(group);
        boolean zChildContainsAnyMarks = childContainsAnyMarks(group);
        if (androidx.compose.runtime.SlotTableKt.containsMark(this.groups, iGroupIndexToAddress) != zChildContainsAnyMarks) {
            androidx.compose.runtime.SlotTableKt.updateContainsMark(this.groups, iGroupIndexToAddress, zChildContainsAnyMarks);
            int iParent = parent(group);
            if (iParent >= 0) {
                set.add(iParent);
            }
        }
    }

    private final boolean childContainsAnyMarks(int group) {
        int iGroupSize = group + 1;
        int iGroupSize2 = group + groupSize(group);
        while (iGroupSize < iGroupSize2) {
            if (androidx.compose.runtime.SlotTableKt.containsAnyMark(this.groups, groupIndexToAddress(iGroupSize))) {
                return true;
            }
            iGroupSize += groupSize(iGroupSize);
        }
        return false;
    }

    public final int anchorIndex(androidx.compose.runtime.Anchor anchor) {
        int location$runtime_release = anchor.getLocation();
        return location$runtime_release < 0 ? location$runtime_release + getSize$runtime_release() : location$runtime_release;
    }

    public java.lang.String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + getSize$runtime_release() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    private final void saveCurrentGroupEnd() {
        this.endStack.push((getCapacity() - this.groupGapLen) - this.currentGroupEnd);
    }

    private final int restoreCurrentGroupEnd() {
        int capacity = (getCapacity() - this.groupGapLen) - this.endStack.pop();
        this.currentGroupEnd = capacity;
        return capacity;
    }

    private final void fixParentAnchorsFor(int parent, int endGroup, int firstChild) {
        int iParentIndexToAnchor = parentIndexToAnchor(parent, this.groupGapStart);
        while (firstChild < endGroup) {
            androidx.compose.runtime.SlotTableKt.updateParentAnchor(this.groups, groupIndexToAddress(firstChild), iParentIndexToAnchor);
            int iGroupSize = androidx.compose.runtime.SlotTableKt.groupSize(this.groups, groupIndexToAddress(firstChild)) + firstChild;
            fixParentAnchorsFor(firstChild, iGroupSize, firstChild + 1);
            firstChild = iGroupSize;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveGroupGapTo(int index) {
        int i = this.groupGapLen;
        int i2 = this.groupGapStart;
        if (i2 != index) {
            if (!this.anchors.isEmpty()) {
                updateAnchors(i2, index);
            }
            if (i > 0) {
                int[] iArr = this.groups;
                int i3 = index * 5;
                int i4 = i * 5;
                int i5 = i2 * 5;
                if (index < i2) {
                    kotlin.collections.ArraysKt.copyInto(iArr, iArr, i4 + i3, i3, i5);
                } else {
                    kotlin.collections.ArraysKt.copyInto(iArr, iArr, i5, i5 + i4, i3 + i4);
                }
            }
            if (index < i2) {
                i2 = index + i;
            }
            int capacity = getCapacity();
            androidx.compose.runtime.ComposerKt.runtimeCheck(i2 < capacity);
            while (i2 < capacity) {
                int iParentAnchor = androidx.compose.runtime.SlotTableKt.parentAnchor(this.groups, i2);
                int iParentIndexToAnchor = parentIndexToAnchor(parentAnchorToIndex(iParentAnchor), index);
                if (iParentIndexToAnchor != iParentAnchor) {
                    androidx.compose.runtime.SlotTableKt.updateParentAnchor(this.groups, i2, iParentIndexToAnchor);
                }
                i2++;
                if (i2 == index) {
                    i2 += i;
                }
            }
        }
        this.groupGapStart = index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveSlotGapTo(int index, int group) {
        int i = this.slotsGapLen;
        int i2 = this.slotsGapStart;
        int i3 = this.slotsGapOwner;
        if (i2 != index) {
            java.lang.Object[] objArr = this.slots;
            if (index < i2) {
                kotlin.collections.ArraysKt.copyInto(objArr, objArr, index + i, index, i2);
            } else {
                kotlin.collections.ArraysKt.copyInto(objArr, objArr, i2, i2 + i, index + i);
            }
        }
        int iMin = java.lang.Math.min(group + 1, getSize$runtime_release());
        if (i3 != iMin) {
            int length = this.slots.length - i;
            if (iMin < i3) {
                int iGroupIndexToAddress = groupIndexToAddress(iMin);
                int iGroupIndexToAddress2 = groupIndexToAddress(i3);
                int i4 = this.groupGapStart;
                while (iGroupIndexToAddress < iGroupIndexToAddress2) {
                    int iDataAnchor = androidx.compose.runtime.SlotTableKt.dataAnchor(this.groups, iGroupIndexToAddress);
                    if (iDataAnchor >= 0) {
                        androidx.compose.runtime.SlotTableKt.updateDataAnchor(this.groups, iGroupIndexToAddress, -((length - iDataAnchor) + 1));
                        iGroupIndexToAddress++;
                        if (iGroupIndexToAddress == i4) {
                            iGroupIndexToAddress += this.groupGapLen;
                        }
                    } else {
                        androidx.compose.runtime.ComposerKt.composeRuntimeError("Unexpected anchor value, expected a positive anchor".toString());
                        throw new kotlin.KotlinNothingValueException();
                    }
                }
            } else {
                int iGroupIndexToAddress3 = groupIndexToAddress(i3);
                int iGroupIndexToAddress4 = groupIndexToAddress(iMin);
                while (iGroupIndexToAddress3 < iGroupIndexToAddress4) {
                    int iDataAnchor2 = androidx.compose.runtime.SlotTableKt.dataAnchor(this.groups, iGroupIndexToAddress3);
                    if (iDataAnchor2 < 0) {
                        androidx.compose.runtime.SlotTableKt.updateDataAnchor(this.groups, iGroupIndexToAddress3, iDataAnchor2 + length + 1);
                        iGroupIndexToAddress3++;
                        if (iGroupIndexToAddress3 == this.groupGapStart) {
                            iGroupIndexToAddress3 += this.groupGapLen;
                        }
                    } else {
                        androidx.compose.runtime.ComposerKt.composeRuntimeError("Unexpected anchor value, expected a negative anchor".toString());
                        throw new kotlin.KotlinNothingValueException();
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = index;
    }

    private final void clearSlotGap() {
        int i = this.slotsGapStart;
        kotlin.collections.ArraysKt.fill(this.slots, (java.lang.Object) null, i, this.slotsGapLen + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertGroups(int size) {
        if (size > 0) {
            int i = this.currentGroup;
            moveGroupGapTo(i);
            int i2 = this.groupGapStart;
            int i3 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i4 = length - i3;
            if (i3 < size) {
                int iMax = java.lang.Math.max(java.lang.Math.max(length * 2, i4 + size), 32);
                int[] iArr2 = new int[iMax * 5];
                int i5 = iMax - i4;
                kotlin.collections.ArraysKt.copyInto(iArr, iArr2, 0, 0, i2 * 5);
                kotlin.collections.ArraysKt.copyInto(iArr, iArr2, (i2 + i5) * 5, (i3 + i2) * 5, length * 5);
                this.groups = iArr2;
                i3 = i5;
            }
            int i6 = this.currentGroupEnd;
            if (i6 >= i2) {
                this.currentGroupEnd = i6 + size;
            }
            int i7 = i2 + size;
            this.groupGapStart = i7;
            this.groupGapLen = i3 - size;
            int iDataIndexToDataAnchor = dataIndexToDataAnchor(i4 > 0 ? dataIndex(i + size) : 0, this.slotsGapOwner >= i2 ? this.slotsGapStart : 0, this.slotsGapLen, this.slots.length);
            for (int i8 = i2; i8 < i7; i8++) {
                androidx.compose.runtime.SlotTableKt.updateDataAnchor(this.groups, i8, iDataIndexToDataAnchor);
            }
            int i9 = this.slotsGapOwner;
            if (i9 >= i2) {
                this.slotsGapOwner = i9 + size;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertSlots(int size, int group) {
        if (size > 0) {
            moveSlotGapTo(this.currentSlot, group);
            int i = this.slotsGapStart;
            int i2 = this.slotsGapLen;
            if (i2 < size) {
                java.lang.Object[] objArr = this.slots;
                int length = objArr.length;
                int i3 = length - i2;
                int iMax = java.lang.Math.max(java.lang.Math.max(length * 2, i3 + size), 32);
                java.lang.Object[] objArr2 = new java.lang.Object[iMax];
                for (int i4 = 0; i4 < iMax; i4++) {
                    objArr2[i4] = null;
                }
                int i5 = iMax - i3;
                kotlin.collections.ArraysKt.copyInto(objArr, objArr2, 0, 0, i);
                kotlin.collections.ArraysKt.copyInto(objArr, objArr2, i + i5, i2 + i, length);
                this.slots = objArr2;
                i2 = i5;
            }
            int i6 = this.currentSlotEnd;
            if (i6 >= i) {
                this.currentSlotEnd = i6 + size;
            }
            this.slotsGapStart = i + size;
            this.slotsGapLen = i2 - size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean removeGroups(int start, int len) {
        boolean zRemoveAnchors = false;
        if (len > 0) {
            java.util.ArrayList<androidx.compose.runtime.Anchor> arrayList = this.anchors;
            moveGroupGapTo(start);
            zRemoveAnchors = arrayList.isEmpty() ^ true ? removeAnchors(start, len, this.sourceInformationMap) : false;
            this.groupGapStart = start;
            this.groupGapLen += len;
            int i = this.slotsGapOwner;
            if (i > start) {
                this.slotsGapOwner = java.lang.Math.max(start, i - len);
            }
            int i2 = this.currentGroupEnd;
            if (i2 >= this.groupGapStart) {
                this.currentGroupEnd = i2 - len;
            }
            int i3 = this.parent;
            if (containsGroupMark(i3)) {
                updateContainsMark(i3);
            }
        }
        return zRemoveAnchors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.runtime.GroupSourceInformation sourceInformationOf(int group) {
        androidx.compose.runtime.Anchor anchorTryAnchor$runtime_release;
        java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> map = this.sourceInformationMap;
        if (map == null || (anchorTryAnchor$runtime_release = tryAnchor$runtime_release(group)) == null) {
            return null;
        }
        return map.get(anchorTryAnchor$runtime_release);
    }

    public final androidx.compose.runtime.Anchor tryAnchor$runtime_release(int group) {
        if (group < 0 || group >= getSize$runtime_release()) {
            return null;
        }
        return androidx.compose.runtime.SlotTableKt.find(this.anchors, group, getSize$runtime_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeSlots(int start, int len, int group) {
        if (len > 0) {
            int i = this.slotsGapLen;
            int i2 = start + len;
            moveSlotGapTo(i2, group);
            this.slotsGapStart = start;
            this.slotsGapLen = i + len;
            kotlin.collections.ArraysKt.fill(this.slots, (java.lang.Object) null, start, i2);
            int i3 = this.currentSlotEnd;
            if (i3 >= start) {
                this.currentSlotEnd = i3 - len;
            }
        }
    }

    private final void updateNodeOfGroup(int index, java.lang.Object value) {
        int iGroupIndexToAddress = groupIndexToAddress(index);
        int[] iArr = this.groups;
        if (iGroupIndexToAddress < iArr.length && androidx.compose.runtime.SlotTableKt.isNode(iArr, iGroupIndexToAddress)) {
            this.slots[dataIndexToDataAddress(nodeIndex(this.groups, iGroupIndexToAddress))] = value;
        } else {
            androidx.compose.runtime.ComposerKt.composeRuntimeError(("Updating the node of a group at " + index + " that was not created with as a node group").toString());
            throw new kotlin.KotlinNothingValueException();
        }
    }

    private final void updateAnchors(int previousGapStart, int newGapStart) {
        androidx.compose.runtime.Anchor anchor;
        int location$runtime_release;
        androidx.compose.runtime.Anchor anchor2;
        int location$runtime_release2;
        int i;
        int capacity = getCapacity() - this.groupGapLen;
        if (previousGapStart < newGapStart) {
            for (int iLocationOf = androidx.compose.runtime.SlotTableKt.locationOf(this.anchors, previousGapStart, capacity); iLocationOf < this.anchors.size() && (location$runtime_release2 = (anchor2 = this.anchors.get(iLocationOf)).getLocation()) < 0 && (i = location$runtime_release2 + capacity) < newGapStart; iLocationOf++) {
                anchor2.setLocation$runtime_release(i);
            }
            return;
        }
        for (int iLocationOf2 = androidx.compose.runtime.SlotTableKt.locationOf(this.anchors, newGapStart, capacity); iLocationOf2 < this.anchors.size() && (location$runtime_release = (anchor = this.anchors.get(iLocationOf2)).getLocation()) >= 0; iLocationOf2++) {
            anchor.setLocation$runtime_release(-(capacity - location$runtime_release));
        }
    }

    private final boolean removeAnchors(int gapStart, int size, java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> sourceInformationMap) {
        int i = size + gapStart;
        int iLocationOf = androidx.compose.runtime.SlotTableKt.locationOf(this.anchors, i, getCapacity() - this.groupGapLen);
        if (iLocationOf >= this.anchors.size()) {
            iLocationOf--;
        }
        int i2 = iLocationOf + 1;
        int i3 = 0;
        while (iLocationOf >= 0) {
            androidx.compose.runtime.Anchor anchor = this.anchors.get(iLocationOf);
            int iAnchorIndex = anchorIndex(anchor);
            if (iAnchorIndex < gapStart) {
                break;
            }
            if (iAnchorIndex < i) {
                anchor.setLocation$runtime_release(Integer.MIN_VALUE);
                if (sourceInformationMap != null) {
                    sourceInformationMap.remove(anchor);
                }
                if (i3 == 0) {
                    i3 = iLocationOf + 1;
                }
                i2 = iLocationOf;
            }
            iLocationOf--;
        }
        boolean z = i2 < i3;
        if (z) {
            this.anchors.subList(i2, i3).clear();
        }
        return z;
    }

    private final void moveAnchors(int originalLocation, int newLocation, int size) {
        androidx.compose.runtime.Anchor anchor;
        int iAnchorIndex;
        int i = size + originalLocation;
        int size$runtime_release = getSize$runtime_release();
        int iLocationOf = androidx.compose.runtime.SlotTableKt.locationOf(this.anchors, originalLocation, size$runtime_release);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (iLocationOf >= 0) {
            while (iLocationOf < this.anchors.size() && (iAnchorIndex = anchorIndex((anchor = this.anchors.get(iLocationOf)))) >= originalLocation && iAnchorIndex < i) {
                arrayList.add(anchor);
                this.anchors.remove(iLocationOf);
            }
        }
        int i2 = newLocation - originalLocation;
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            androidx.compose.runtime.Anchor anchor2 = (androidx.compose.runtime.Anchor) arrayList.get(i3);
            int iAnchorIndex2 = anchorIndex(anchor2) + i2;
            if (iAnchorIndex2 >= this.groupGapStart) {
                anchor2.setLocation$runtime_release(-(size$runtime_release - iAnchorIndex2));
            } else {
                anchor2.setLocation$runtime_release(iAnchorIndex2);
            }
            this.anchors.add(androidx.compose.runtime.SlotTableKt.locationOf(this.anchors, iAnchorIndex2, size$runtime_release), anchor2);
        }
    }

    public final java.lang.String groupsAsString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int size$runtime_release = getSize$runtime_release();
        for (int i = 0; i < size$runtime_release; i++) {
            groupAsString(sb, i);
            sb.append('\n');
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private final void groupAsString(java.lang.StringBuilder sb, int i) {
        int iGroupIndexToAddress = groupIndexToAddress(i);
        sb.append("Group(");
        if (i < 10) {
            sb.append(' ');
        }
        if (i < 100) {
            sb.append(' ');
        }
        if (i < 1000) {
            sb.append(' ');
        }
        sb.append(i);
        if (iGroupIndexToAddress != i) {
            sb.append("(");
            sb.append(iGroupIndexToAddress);
            sb.append(")");
        }
        sb.append('#');
        sb.append(androidx.compose.runtime.SlotTableKt.groupSize(this.groups, iGroupIndexToAddress));
        boolean zGroupAsString$isStarted = groupAsString$isStarted(this, i);
        if (zGroupAsString$isStarted) {
            sb.append('?');
        }
        sb.append('^');
        sb.append(parentAnchorToIndex(androidx.compose.runtime.SlotTableKt.parentAnchor(this.groups, iGroupIndexToAddress)));
        sb.append(": key=");
        sb.append(androidx.compose.runtime.SlotTableKt.key(this.groups, iGroupIndexToAddress));
        sb.append(", nodes=");
        sb.append(androidx.compose.runtime.SlotTableKt.nodeCount(this.groups, iGroupIndexToAddress));
        if (zGroupAsString$isStarted) {
            sb.append('?');
        }
        sb.append(", dataAnchor=");
        sb.append(androidx.compose.runtime.SlotTableKt.dataAnchor(this.groups, iGroupIndexToAddress));
        sb.append(", parentAnchor=");
        sb.append(androidx.compose.runtime.SlotTableKt.parentAnchor(this.groups, iGroupIndexToAddress));
        if (androidx.compose.runtime.SlotTableKt.isNode(this.groups, iGroupIndexToAddress)) {
            sb.append(", node=" + this.slots[dataIndexToDataAddress(nodeIndex(this.groups, iGroupIndexToAddress))]);
        }
        int iSlotIndex = slotIndex(this.groups, iGroupIndexToAddress);
        int iDataIndex = dataIndex(this.groups, iGroupIndexToAddress + 1);
        if (iDataIndex > iSlotIndex) {
            sb.append(", [");
            for (int i2 = iSlotIndex; i2 < iDataIndex; i2++) {
                if (i2 != iSlotIndex) {
                    sb.append(", ");
                }
                sb.append(java.lang.String.valueOf(this.slots[dataIndexToDataAddress(i2)]));
            }
            sb.append(']');
        }
        sb.append(")");
    }

    private static final boolean groupAsString$isStarted(androidx.compose.runtime.SlotWriter slotWriter, int i) {
        return i < slotWriter.currentGroup && (i == slotWriter.parent || slotWriter.startStack.indexOf(i) >= 0 || groupAsString$isStarted(slotWriter, slotWriter.parent(i)));
    }

    public final void verifyDataAnchors$runtime_release() {
        int i = this.slotsGapOwner;
        int length = this.slots.length - this.slotsGapLen;
        int size$runtime_release = getSize$runtime_release();
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i2 < size$runtime_release) {
            int iGroupIndexToAddress = groupIndexToAddress(i2);
            int iDataAnchor = androidx.compose.runtime.SlotTableKt.dataAnchor(this.groups, iGroupIndexToAddress);
            int iDataIndex = dataIndex(this.groups, iGroupIndexToAddress);
            if (iDataIndex < i3) {
                throw new java.lang.IllegalStateException(("Data index out of order at " + i2 + ", previous = " + i3 + ", current = " + iDataIndex).toString());
            }
            if (iDataIndex > length) {
                throw new java.lang.IllegalStateException(("Data index, " + iDataIndex + ", out of bound at " + i2).toString());
            }
            if (iDataAnchor < 0 && !z) {
                if (i != i2) {
                    throw new java.lang.IllegalStateException(("Expected the slot gap owner to be " + i + " found gap at " + i2).toString());
                }
                z = true;
            }
            i2++;
            i3 = iDataIndex;
        }
    }

    public final void verifyParentAnchors$runtime_release() {
        int i = this.groupGapStart;
        int i2 = this.groupGapLen;
        int capacity = getCapacity();
        for (int i3 = 0; i3 < i; i3++) {
            if (androidx.compose.runtime.SlotTableKt.parentAnchor(this.groups, i3) <= -2) {
                throw new java.lang.IllegalStateException(("Expected a start relative anchor at " + i3).toString());
            }
        }
        for (int i4 = i2 + i; i4 < capacity; i4++) {
            int iParentAnchor = androidx.compose.runtime.SlotTableKt.parentAnchor(this.groups, i4);
            if (parentAnchorToIndex(iParentAnchor) < i) {
                if (iParentAnchor <= -2) {
                    throw new java.lang.IllegalStateException(("Expected a start relative anchor at " + i4).toString());
                }
            } else if (iParentAnchor > -2) {
                throw new java.lang.IllegalStateException(("Expected an end relative anchor at " + i4).toString());
            }
        }
    }

    public final int getSize$runtime_release() {
        return getCapacity() - this.groupGapLen;
    }

    private final int getCapacity() {
        return this.groups.length / 5;
    }

    private final int parent(int[] iArr, int i) {
        return parentAnchorToIndex(androidx.compose.runtime.SlotTableKt.parentAnchor(iArr, groupIndexToAddress(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dataIndex(int index) {
        return dataIndex(this.groups, groupIndexToAddress(index));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dataIndex(int[] iArr, int i) {
        return i >= getCapacity() ? this.slots.length - this.slotsGapLen : dataAnchorToDataIndex(androidx.compose.runtime.SlotTableKt.dataAnchor(iArr, i), this.slotsGapLen, this.slots.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int slotIndex(int[] iArr, int i) {
        return i >= getCapacity() ? this.slots.length - this.slotsGapLen : dataAnchorToDataIndex(androidx.compose.runtime.SlotTableKt.slotAnchor(iArr, i), this.slotsGapLen, this.slots.length);
    }

    private final void updateDataIndex(int[] iArr, int i, int i2) {
        androidx.compose.runtime.SlotTableKt.updateDataAnchor(iArr, i, dataIndexToDataAnchor(i2, this.slotsGapStart, this.slotsGapLen, this.slots.length));
    }

    private final int nodeIndex(int[] iArr, int i) {
        return dataIndex(iArr, i);
    }

    private final int auxIndex(int[] iArr, int i) {
        return dataIndex(iArr, i) + androidx.compose.runtime.SlotTableKt.countOneBits(androidx.compose.runtime.SlotTableKt.groupInfo(iArr, i) >> 29);
    }

    private final java.util.List<java.lang.Integer> dataIndexes(int[] iArr) {
        java.util.List listDataAnchors$default = androidx.compose.runtime.SlotTableKt.dataAnchors$default(this.groups, 0, 1, null);
        java.util.List listPlus = kotlin.collections.CollectionsKt.plus((java.util.Collection) kotlin.collections.CollectionsKt.slice(listDataAnchors$default, kotlin.ranges.RangesKt.until(0, this.groupGapStart)), (java.lang.Iterable) kotlin.collections.CollectionsKt.slice(listDataAnchors$default, kotlin.ranges.RangesKt.until(this.groupGapStart + this.groupGapLen, iArr.length / 5)));
        java.util.ArrayList arrayList = new java.util.ArrayList(listPlus.size());
        int size = listPlus.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(java.lang.Integer.valueOf(dataAnchorToDataIndex(((java.lang.Number) listPlus.get(i)).intValue(), this.slotsGapLen, this.slots.length)));
        }
        return arrayList;
    }

    private final java.util.List<java.lang.Integer> keys() {
        java.util.List listKeys$default = androidx.compose.runtime.SlotTableKt.keys$default(this.groups, 0, 1, null);
        java.util.ArrayList arrayList = new java.util.ArrayList(listKeys$default.size());
        int size = listKeys$default.size();
        for (int i = 0; i < size; i++) {
            java.lang.Object obj = listKeys$default.get(i);
            ((java.lang.Number) obj).intValue();
            int i2 = this.groupGapStart;
            if (i < i2 || i >= i2 + this.groupGapLen) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final int parentIndexToAnchor(int index, int gapStart) {
        return index < gapStart ? index : -((getSize$runtime_release() - index) + 2);
    }

    private final int parentAnchorToIndex(int index) {
        return index > -2 ? index : getSize$runtime_release() + index + 2;
    }
}
