package androidx.compose.foundation.text;

/* JADX INFO: compiled from: KeyMapping.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"platformDefaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getPlatformDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyMapping_androidKt {
    private static final androidx.compose.foundation.text.KeyMapping platformDefaultKeyMapping = new androidx.compose.foundation.text.KeyMapping() { // from class: androidx.compose.foundation.text.KeyMapping_androidKt$platformDefaultKeyMapping$1
        @Override // androidx.compose.foundation.text.KeyMapping
        /* JADX INFO: renamed from: map-ZmokQxo */
        public androidx.compose.foundation.text.KeyCommand mo924mapZmokQxo(android.view.KeyEvent event) {
            androidx.compose.foundation.text.KeyCommand keyCommand = null;
            if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4488isShiftPressedZmokQxo(event) && androidx.compose.ui.input.key.KeyEvent_androidKt.m4485isAltPressedZmokQxo(event)) {
                long jM4482getKeyZmokQxo = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m946getDirectionLeftEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_LEFT;
                } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m947getDirectionRightEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_RIGHT;
                } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m948getDirectionUpEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_HOME;
                } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m945getDirectionDownEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_END;
                }
            } else if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4485isAltPressedZmokQxo(event)) {
                long jM4482getKeyZmokQxo2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m946getDirectionLeftEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.LINE_LEFT;
                } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m947getDirectionRightEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.LINE_RIGHT;
                } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m948getDirectionUpEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.HOME;
                } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m945getDirectionDownEK5gGoQ())) {
                    keyCommand = androidx.compose.foundation.text.KeyCommand.END;
                }
            }
            return keyCommand == null ? androidx.compose.foundation.text.KeyMappingKt.getDefaultKeyMapping().mo924mapZmokQxo(event) : keyCommand;
        }
    };

    public static final androidx.compose.foundation.text.KeyMapping getPlatformDefaultKeyMapping() {
        return platformDefaultKeyMapping;
    }
}
