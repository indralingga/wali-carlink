package androidx.compose.foundation.text;

/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"defaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "commonKeyMapping", "shortcutModifier", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeyMappingKt {
    private static final androidx.compose.foundation.text.KeyMapping defaultKeyMapping;

    public static final androidx.compose.foundation.text.KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }

    public static final androidx.compose.foundation.text.KeyMapping commonKeyMapping(final kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.key.KeyEvent, java.lang.Boolean> function1) {
        return new androidx.compose.foundation.text.KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt.commonKeyMapping.1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public androidx.compose.foundation.text.KeyCommand mo924mapZmokQxo(android.view.KeyEvent event) {
                if (function1.invoke(androidx.compose.ui.input.key.KeyEvent.m4465boximpl(event)).booleanValue() && androidx.compose.ui.input.key.KeyEvent_androidKt.m4488isShiftPressedZmokQxo(event)) {
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event), androidx.compose.foundation.text.MappedKeys.INSTANCE.m961getZEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.REDO;
                    }
                    return null;
                }
                if (function1.invoke(androidx.compose.ui.input.key.KeyEvent.m4465boximpl(event)).booleanValue()) {
                    long jM4482getKeyZmokQxo = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m941getCEK5gGoQ()) || androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m951getInsertEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.COPY;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m958getVEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.PASTE;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m959getXEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.CUT;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m938getAEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_ALL;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m960getYEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.REDO;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m961getZEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.UNDO;
                    }
                    return null;
                }
                if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4486isCtrlPressedZmokQxo(event)) {
                    return null;
                }
                if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4488isShiftPressedZmokQxo(event)) {
                    long jM4482getKeyZmokQxo2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m946getDirectionLeftEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m947getDirectionRightEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m948getDirectionUpEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_UP;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m945getDirectionDownEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_DOWN;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m955getPageUpEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_UP;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m954getPageDownEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m953getMoveHomeEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_LINE_START;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m952getMoveEndEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.SELECT_LINE_END;
                    }
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m951getInsertEK5gGoQ())) {
                        return androidx.compose.foundation.text.KeyCommand.PASTE;
                    }
                    return null;
                }
                long jM4482getKeyZmokQxo3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m946getDirectionLeftEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.LEFT_CHAR;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m947getDirectionRightEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.RIGHT_CHAR;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m948getDirectionUpEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.UP;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m945getDirectionDownEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.DOWN;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m955getPageUpEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.PAGE_UP;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m954getPageDownEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.PAGE_DOWN;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m953getMoveHomeEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.LINE_START;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m952getMoveEndEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.LINE_END;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m949getEnterEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.NEW_LINE;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m940getBackspaceEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.DELETE_PREV_CHAR;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m944getDeleteEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_CHAR;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m956getPasteEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.PASTE;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m943getCutEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.CUT;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m942getCopyEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.COPY;
                }
                if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m957getTabEK5gGoQ())) {
                    return androidx.compose.foundation.text.KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    static {
        final androidx.compose.foundation.text.KeyMapping keyMappingCommonKeyMapping = commonKeyMapping(new kotlin.jvm.internal.PropertyReference1Impl() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public java.lang.Object get(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(androidx.compose.ui.input.key.KeyEvent_androidKt.m4486isCtrlPressedZmokQxo(((androidx.compose.ui.input.key.KeyEvent) obj).m4471unboximpl()));
            }
        });
        defaultKeyMapping = new androidx.compose.foundation.text.KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public androidx.compose.foundation.text.KeyCommand mo924mapZmokQxo(android.view.KeyEvent event) {
                androidx.compose.foundation.text.KeyCommand keyCommand = null;
                if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4488isShiftPressedZmokQxo(event) && androidx.compose.ui.input.key.KeyEvent_androidKt.m4486isCtrlPressedZmokQxo(event)) {
                    long jM4482getKeyZmokQxo = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m946getDirectionLeftEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_WORD;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m947getDirectionRightEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_WORD;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m948getDirectionUpEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo, androidx.compose.foundation.text.MappedKeys.INSTANCE.m945getDirectionDownEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4486isCtrlPressedZmokQxo(event)) {
                    long jM4482getKeyZmokQxo2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m946getDirectionLeftEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.LEFT_WORD;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m947getDirectionRightEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.RIGHT_WORD;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m948getDirectionUpEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.PREV_PARAGRAPH;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m945getDirectionDownEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.NEXT_PARAGRAPH;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m950getHEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.DELETE_PREV_CHAR;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m944getDeleteEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_WORD;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m940getBackspaceEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.DELETE_PREV_WORD;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo2, androidx.compose.foundation.text.MappedKeys.INSTANCE.m939getBackslashEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.DESELECT;
                    }
                } else if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4488isShiftPressedZmokQxo(event)) {
                    long jM4482getKeyZmokQxo3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m953getMoveHomeEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_LEFT;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo3, androidx.compose.foundation.text.MappedKeys.INSTANCE.m952getMoveEndEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_RIGHT;
                    }
                } else if (androidx.compose.ui.input.key.KeyEvent_androidKt.m4485isAltPressedZmokQxo(event)) {
                    long jM4482getKeyZmokQxo4 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4482getKeyZmokQxo(event);
                    if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo4, androidx.compose.foundation.text.MappedKeys.INSTANCE.m940getBackspaceEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.DELETE_FROM_LINE_START;
                    } else if (androidx.compose.ui.input.key.Key.m4174equalsimpl0(jM4482getKeyZmokQxo4, androidx.compose.foundation.text.MappedKeys.INSTANCE.m944getDeleteEK5gGoQ())) {
                        keyCommand = androidx.compose.foundation.text.KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? keyMappingCommonKeyMapping.mo924mapZmokQxo(event) : keyCommand;
            }
        };
    }
}
