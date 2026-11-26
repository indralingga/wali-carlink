package androidx.compose.material3;

/* JADX INFO: compiled from: DateRangePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0087\u0001\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u0015H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/DateRangePickerDefaults;", "", "()V", "DateRangePickerHeadline", "", "selectedStartDateMillis", "", "selectedEndDateMillis", "displayMode", "Landroidx/compose/material3/DisplayMode;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "modifier", "Landroidx/compose/ui/Modifier;", "DateRangePickerHeadline-v84Udv0", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "startDateText", "", "endDateText", "startDatePlaceholder", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "endDatePlaceholder", "datesDelimiter", "DateRangePickerHeadline-0YIUgSQ", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DateRangePickerTitle", "DateRangePickerTitle-hOD91z4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DateRangePickerDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.DateRangePickerDefaults INSTANCE = new androidx.compose.material3.DateRangePickerDefaults();

    private DateRangePickerDefaults() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x0110  */
    /* JADX WARN: Code duplicated, block: B:45:0x011f  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: DateRangePickerTitle-hOD91z4, reason: not valid java name */
    public final void m1559DateRangePickerTitlehOD91z4(final int i, androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        int i5;
        androidx.compose.ui.Modifier modifier3;
        final androidx.compose.ui.Modifier modifier4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1412719908);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DateRangePickerTitle)P(0:c#material3.DisplayMode):DateRangePicker.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i5 = i4;
            if ((i5 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1412719908, i5, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:339)");
                }
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(585816325);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "342@15160L48,341@15138L121");
                    androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(585816481);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "347@15316L47,346@15294L120");
                    androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_input_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(585816611);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                        this.$tmp0_rcvr.m1559DateRangePickerTitlehOD91z4(i, modifier4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        i5 = i4;
        if ((i5 & 19) == 18) {
            if (i6 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1412719908, i5, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:339)");
            }
            if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(585816325);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "342@15160L48,341@15138L121");
                androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(585816481);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "347@15316L47,346@15294L120");
                androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_input_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(585816611);
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i6 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1412719908, i5, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:339)");
            }
            if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(585816325);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "342@15160L48,341@15138L121");
                androidx.compose.material3.Strings.Companion companion5 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(585816481);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "347@15316L47,346@15294L120");
                androidx.compose.material3.Strings.Companion companion6 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_input_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(585816611);
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    this.$tmp0_rcvr.m1559DateRangePickerTitlehOD91z4(i, modifier4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: DateRangePickerHeadline-v84Udv0, reason: not valid java name */
    public final void m1558DateRangePickerHeadlinev84Udv0(final java.lang.Long l, final java.lang.Long l2, final int i, final androidx.compose.material3.DatePickerFormatter datePickerFormatter, androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        int i5;
        androidx.compose.ui.Modifier modifier3;
        final androidx.compose.ui.Modifier modifier4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1611069472);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DateRangePickerHeadline)P(4,3,1:c#material3.DisplayMode)373@16430L47,374@16504L45,375@16558L534:DateRangePicker.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(l) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(l2) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? composerStartRestartGroup.changed(datePickerFormatter) : composerStartRestartGroup.changedInstance(datePickerFormatter) ? 2048 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((i3 & 32) != 0) {
                i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i4 |= i5;
            }
            if ((74899 & i4) == 74898 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1611069472, i4, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:372)");
                }
                androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                final java.lang.String strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_start_headline), composerStartRestartGroup, 0);
                androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                final java.lang.String strM2032getStringNWtq29 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_end_headline), composerStartRestartGroup, 0);
                m1556DateRangePickerHeadline0YIUgSQ(l, l2, i, datePickerFormatter, modifier3, strM2032getStringNWtq28, strM2032getStringNWtq29, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 482821121, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C383@16939L26:DateRangePicker.kt#uh7d8r");
                        if ((i7 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(482821121, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:383)");
                        }
                        androidx.compose.material3.TextKt.m2190Text4IGK_g(strM2032getStringNWtq28, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1522669758, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C384@17004L24:DateRangePicker.kt#uh7d8r");
                        if ((i7 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1522669758, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:384)");
                        }
                        androidx.compose.material3.TextKt.m2190Text4IGK_g(strM2032getStringNWtq29, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), androidx.compose.material3.ComposableSingletons$DateRangePickerKt.INSTANCE.m1485getLambda1$material3_release(), composerStartRestartGroup, (i4 & 14) | 918552576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4), (i4 >> 15) & 14);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                        this.$tmp0_rcvr.m1558DateRangePickerHeadlinev84Udv0(l, l2, i, datePickerFormatter, modifier4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        modifier2 = modifier;
        if ((i3 & 32) != 0) {
            i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i4 |= i5;
        }
        if ((74899 & i4) == 74898) {
            if (i6 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1611069472, i4, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:372)");
            }
            androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
            final java.lang.String strM2032getStringNWtq210 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_start_headline), composerStartRestartGroup, 0);
            androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
            final java.lang.String strM2032getStringNWtq211 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_end_headline), composerStartRestartGroup, 0);
            m1556DateRangePickerHeadline0YIUgSQ(l, l2, i, datePickerFormatter, modifier3, strM2032getStringNWtq210, strM2032getStringNWtq211, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 482821121, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C383@16939L26:DateRangePicker.kt#uh7d8r");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(482821121, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:383)");
                    }
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(strM2032getStringNWtq210, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1522669758, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C384@17004L24:DateRangePicker.kt#uh7d8r");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1522669758, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:384)");
                    }
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(strM2032getStringNWtq211, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), androidx.compose.material3.ComposableSingletons$DateRangePickerKt.INSTANCE.m1485getLambda1$material3_release(), composerStartRestartGroup, (i4 & 14) | 918552576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4), (i4 >> 15) & 14);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i6 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1611069472, i4, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:372)");
            }
            androidx.compose.material3.Strings.Companion companion5 = androidx.compose.material3.Strings.INSTANCE;
            final java.lang.String strM2032getStringNWtq212 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_start_headline), composerStartRestartGroup, 0);
            androidx.compose.material3.Strings.Companion companion6 = androidx.compose.material3.Strings.INSTANCE;
            final java.lang.String strM2032getStringNWtq213 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_range_picker_end_headline), composerStartRestartGroup, 0);
            m1556DateRangePickerHeadline0YIUgSQ(l, l2, i, datePickerFormatter, modifier3, strM2032getStringNWtq212, strM2032getStringNWtq213, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 482821121, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C383@16939L26:DateRangePicker.kt#uh7d8r");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(482821121, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:383)");
                    }
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(strM2032getStringNWtq212, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1522669758, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C384@17004L24:DateRangePicker.kt#uh7d8r");
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1522669758, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:384)");
                    }
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(strM2032getStringNWtq213, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), androidx.compose.material3.ComposableSingletons$DateRangePickerKt.INSTANCE.m1485getLambda1$material3_release(), composerStartRestartGroup, (i4 & 14) | 918552576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4), (i4 >> 15) & 14);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    this.$tmp0_rcvr.m1558DateRangePickerHeadlinev84Udv0(l, l2, i, datePickerFormatter, modifier4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DateRangePickerHeadline-0YIUgSQ, reason: not valid java name */
    public final void m1556DateRangePickerHeadline0YIUgSQ(final java.lang.Long l, final java.lang.Long l2, final int i, final androidx.compose.material3.DatePickerFormatter datePickerFormatter, final androidx.compose.ui.Modifier modifier, final java.lang.String str, final java.lang.String str2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.runtime.Composer composer2;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-820363420);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DateRangePickerHeadline)P(7,6,2:c#material3.DisplayMode!1,5,9,4,8,3)426@19095L15,461@20504L156,460@20446L720:DateRangePicker.kt#uh7d8r");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(l) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(l2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? composerStartRestartGroup.changed(datePickerFormatter) : composerStartRestartGroup.changedInstance(datePickerFormatter) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function3) ? androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function4) ? 536870912 : 268435456;
        }
        int i5 = i4;
        if ((306783379 & i5) != 306783378 || (i3 & 1) != 0 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-820363420, i5, i3, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:425)");
            }
            java.util.Locale localeDefaultLocale = androidx.compose.material3.ActualAndroid_androidKt.defaultLocale(composerStartRestartGroup, 0);
            java.lang.String date$default = androidx.compose.material3.DatePickerFormatter.formatDate$default(datePickerFormatter, l, localeDefaultLocale, false, 4, null);
            java.lang.String date$default2 = androidx.compose.material3.DatePickerFormatter.formatDate$default(datePickerFormatter, l2, localeDefaultLocale, false, 4, null);
            java.lang.String date = datePickerFormatter.formatDate(l, localeDefaultLocale, true);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1212631660);
            java.lang.String strM2032getStringNWtq28 = "";
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "");
            if (date == null) {
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composer2.startReplaceableGroup(-1212631439);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "442@19680L51");
                    androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                    date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_no_selection_description), composer2, 0);
                    composer2.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composer2.startReplaceableGroup(-1212631354);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "443@19765L46");
                    androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                    date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_no_input_description), composer2, 0);
                    composer2.endReplaceableGroup();
                } else {
                    composer2.startReplaceableGroup(1063135767);
                    composer2.endReplaceableGroup();
                    date = "";
                }
            }
            composer2.endReplaceableGroup();
            java.lang.String date2 = datePickerFormatter.formatDate(l2, localeDefaultLocale, true);
            composer2.startReplaceableGroup(-1212631233);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "");
            if (date2 != null) {
                strM2032getStringNWtq28 = date2;
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composer2.startReplaceableGroup(-1212631014);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "452@20105L51");
                androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_no_selection_description), composer2, 0);
                composer2.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composer2.startReplaceableGroup(-1212630929);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "453@20190L46");
                androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_no_input_description), composer2, 0);
                composer2.endReplaceableGroup();
            } else {
                composer2.startReplaceableGroup(1063148942);
                composer2.endReplaceableGroup();
            }
            composer2.endReplaceableGroup();
            final java.lang.String str3 = str + ": " + date;
            final java.lang.String str4 = str2 + ": " + strM2032getStringNWtq28;
            composer2.startReplaceableGroup(-1212630615);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):DateRangePicker.kt#9igjgp");
            boolean zChanged = composer2.changed(str3) | composer2.changed(str4);
            java.lang.Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.m5138setLiveRegionhR3wRGc(semanticsPropertyReceiver, androidx.compose.ui.semantics.LiveRegionMode.INSTANCE.m5115getPolite0phEisY());
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str3 + ", " + str4);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierClearAndSetSemantics = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(modifier, (kotlin.jvm.functions.Function1) objRememberedValue);
            androidx.compose.ui.Alignment.Vertical centerVertically = androidx.compose.ui.Alignment.INSTANCE.getCenterVertically();
            androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(4));
            composer2.startReplaceableGroup(693286680);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRowMeasurePolicy = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerVertically, composer2, 54);
            composer2.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierClearAndSetSemantics);
            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRowMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            androidx.compose.foundation.layout.RowScopeInstance rowScopeInstance = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1922100092, "C473@20978L16:DateRangePicker.kt#uh7d8r");
            if (date$default != null) {
                composer2.startReplaceableGroup(1922100124);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "469@20860L31");
                androidx.compose.material3.TextKt.m2190Text4IGK_g(date$default, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                composer2.endReplaceableGroup();
            } else {
                composer2.startReplaceableGroup(1922100193);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "471@20929L22");
                function2.invoke(composer2, java.lang.Integer.valueOf((i5 >> 21) & 14));
                composer2.endReplaceableGroup();
            }
            function4.invoke(composer2, java.lang.Integer.valueOf((i5 >> 27) & 14));
            if (date$default2 != null) {
                composer2.startReplaceableGroup(1922100319);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "475@21055L29");
                androidx.compose.material3.TextKt.m2190Text4IGK_g(date$default2, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                composer2.endReplaceableGroup();
            } else {
                composer2.startReplaceableGroup(1922100386);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "477@21122L20");
                function3.invoke(composer2, java.lang.Integer.valueOf((i5 >> 24) & 14));
                composer2.endReplaceableGroup();
            }
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                    invoke(composer3, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer3, int i6) {
                    this.$tmp7_rcvr.m1556DateRangePickerHeadline0YIUgSQ(l, l2, i, datePickerFormatter, modifier, str, str2, function2, function3, function4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3));
                }
            });
        }
    }
}
