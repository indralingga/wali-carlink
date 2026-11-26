package androidx.compose.ui.platform;

/* JADX INFO: compiled from: InspectableValue.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectableValue;", "", "inspectableElements", "Lkotlin/sequences/Sequence;", "Landroidx/compose/ui/platform/ValueElement;", "getInspectableElements", "()Lkotlin/sequences/Sequence;", "nameFallback", "", "getNameFallback", "()Ljava/lang/String;", "valueOverride", "getValueOverride", "()Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface InspectableValue {
    default java.lang.String getNameFallback() {
        return null;
    }

    default java.lang.Object getValueOverride() {
        return null;
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static kotlin.sequences.Sequence<androidx.compose.ui.platform.ValueElement> getInspectableElements(androidx.compose.ui.platform.InspectableValue inspectableValue) {
            return androidx.compose.ui.platform.InspectableValue.super.getInspectableElements();
        }

        @java.lang.Deprecated
        public static java.lang.String getNameFallback(androidx.compose.ui.platform.InspectableValue inspectableValue) {
            return androidx.compose.ui.platform.InspectableValue.super.getNameFallback();
        }

        @java.lang.Deprecated
        public static java.lang.Object getValueOverride(androidx.compose.ui.platform.InspectableValue inspectableValue) {
            return androidx.compose.ui.platform.InspectableValue.super.getValueOverride();
        }
    }

    default kotlin.sequences.Sequence<androidx.compose.ui.platform.ValueElement> getInspectableElements() {
        return kotlin.sequences.SequencesKt.emptySequence();
    }
}
