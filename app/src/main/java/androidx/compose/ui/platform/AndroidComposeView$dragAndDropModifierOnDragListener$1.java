package androidx.compose.ui.platform;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* synthetic */ class AndroidComposeView$dragAndDropModifierOnDragListener$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<androidx.compose.ui.draganddrop.DragAndDropTransferData, androidx.compose.ui.geometry.Size, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? extends kotlin.Unit>, java.lang.Boolean> {
    AndroidComposeView$dragAndDropModifierOnDragListener$1(java.lang.Object obj) {
        super(3, obj, androidx.compose.ui.platform.AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(androidx.compose.ui.draganddrop.DragAndDropTransferData dragAndDropTransferData, androidx.compose.ui.geometry.Size size, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? extends kotlin.Unit> function1) {
        return m5034invoke12SF9DM(dragAndDropTransferData, size.getPackedValue(), function1);
    }

    /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
    public final java.lang.Boolean m5034invoke12SF9DM(androidx.compose.ui.draganddrop.DragAndDropTransferData dragAndDropTransferData, long j, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> function1) {
        return java.lang.Boolean.valueOf(((androidx.compose.ui.platform.AndroidComposeView) this.receiver).m5032startDrag12SF9DM(dragAndDropTransferData, j, function1));
    }
}
