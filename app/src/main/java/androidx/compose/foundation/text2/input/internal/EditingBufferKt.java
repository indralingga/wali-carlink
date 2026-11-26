package androidx.compose.foundation.text2.input.internal;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET, "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m1171updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM5291getLengthimpl;
        int iM5293getMinimpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(j);
        int iM5292getMaximpl = androidx.compose.ui.text.TextRange.m5292getMaximpl(j);
        if (androidx.compose.ui.text.TextRange.m5297intersects5zctL8(j2, j)) {
            if (androidx.compose.ui.text.TextRange.m5285contains5zctL8(j2, j)) {
                iM5293getMinimpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(j2);
                iM5292getMaximpl = iM5293getMinimpl;
            } else {
                if (androidx.compose.ui.text.TextRange.m5285contains5zctL8(j, j2)) {
                    iM5291getLengthimpl = androidx.compose.ui.text.TextRange.m5291getLengthimpl(j2);
                } else if (androidx.compose.ui.text.TextRange.m5286containsimpl(j2, iM5293getMinimpl)) {
                    iM5293getMinimpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(j2);
                    iM5291getLengthimpl = androidx.compose.ui.text.TextRange.m5291getLengthimpl(j2);
                } else {
                    iM5292getMaximpl = androidx.compose.ui.text.TextRange.m5293getMinimpl(j2);
                }
                iM5292getMaximpl -= iM5291getLengthimpl;
            }
        } else if (iM5292getMaximpl > androidx.compose.ui.text.TextRange.m5293getMinimpl(j2)) {
            iM5293getMinimpl -= androidx.compose.ui.text.TextRange.m5291getLengthimpl(j2);
            iM5291getLengthimpl = androidx.compose.ui.text.TextRange.m5291getLengthimpl(j2);
            iM5292getMaximpl -= iM5291getLengthimpl;
        }
        return androidx.compose.ui.text.TextRangeKt.TextRange(iM5293getMinimpl, iM5292getMaximpl);
    }
}
