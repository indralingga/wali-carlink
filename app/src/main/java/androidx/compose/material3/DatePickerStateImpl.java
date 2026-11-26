package androidx.compose.material3;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0003\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\u0010\f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/material3/DatePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DatePickerState;", "initialSelectedDateMillis", "", "initialDisplayedMonthMillis", "yearRange", "Lkotlin/ranges/IntRange;", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "_displayMode", "Landroidx/compose/runtime/MutableState;", "_selectedDate", "Landroidx/compose/material3/CalendarDate;", "displayMode", "getDisplayMode-jFl-4v0", "()I", "setDisplayMode-vCnGnXg", "(I)V", "dateMillis", "selectedDateMillis", "getSelectedDateMillis", "()Ljava/lang/Long;", "setSelectedDateMillis", "(Ljava/lang/Long;)V", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DatePickerStateImpl extends androidx.compose.material3.BaseDatePickerStateImpl implements androidx.compose.material3.DatePickerState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.material3.DatePickerStateImpl.Companion INSTANCE = new androidx.compose.material3.DatePickerStateImpl.Companion(null);
    private androidx.compose.runtime.MutableState<androidx.compose.material3.DisplayMode> _displayMode;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.CalendarDate> _selectedDate;

    public /* synthetic */ DatePickerStateImpl(java.lang.Long l, java.lang.Long l2, kotlin.ranges.IntRange intRange, int i, androidx.compose.material3.SelectableDates selectableDates, java.util.Locale locale, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2, intRange, i, selectableDates, locale);
    }

    private DatePickerStateImpl(java.lang.Long l, java.lang.Long l2, kotlin.ranges.IntRange intRange, int i, androidx.compose.material3.SelectableDates selectableDates, java.util.Locale locale) {
        androidx.compose.material3.CalendarDate canonicalDate;
        super(l2, intRange, selectableDates, locale);
        if (l != null) {
            canonicalDate = getCalendarModel().getCanonicalDate(l.longValue());
            if (!intRange.contains(canonicalDate.getYear())) {
                throw new java.lang.IllegalArgumentException(("The provided initial date's year (" + canonicalDate.getYear() + ") is out of the years range of " + intRange + '.').toString());
            }
        } else {
            canonicalDate = null;
        }
        this._selectedDate = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(canonicalDate, null, 2, null);
        this._displayMode = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.material3.DisplayMode.m1578boximpl(i), null, 2, null);
    }

    @Override // androidx.compose.material3.DatePickerState
    public java.lang.Long getSelectedDateMillis() {
        androidx.compose.material3.CalendarDate value = this._selectedDate.getValue();
        if (value != null) {
            return java.lang.Long.valueOf(value.getUtcTimeMillis());
        }
        return null;
    }

    @Override // androidx.compose.material3.DatePickerState
    public void setSelectedDateMillis(java.lang.Long l) {
        if (l != null) {
            androidx.compose.material3.CalendarDate canonicalDate = getCalendarModel().getCanonicalDate(l.longValue());
            if (!getYearRange().contains(canonicalDate.getYear())) {
                throw new java.lang.IllegalArgumentException(("The provided date's year (" + canonicalDate.getYear() + ") is out of the years range of " + getYearRange() + '.').toString());
            }
            this._selectedDate.setValue(canonicalDate);
            return;
        }
        this._selectedDate.setValue(null);
    }

    @Override // androidx.compose.material3.DatePickerState
    /* JADX INFO: renamed from: getDisplayMode-jFl-4v0 */
    public int mo1554getDisplayModejFl4v0() {
        return this._displayMode.getValue().getValue();
    }

    @Override // androidx.compose.material3.DatePickerState
    /* JADX INFO: renamed from: setDisplayMode-vCnGnXg */
    public void mo1555setDisplayModevCnGnXg(int i) {
        java.lang.Long selectedDateMillis = getSelectedDateMillis();
        if (selectedDateMillis != null) {
            setDisplayedMonthMillis(getCalendarModel().getMonth(selectedDateMillis.longValue()).getStartUtcTimeMillis());
        }
        this._displayMode.setValue(androidx.compose.material3.DisplayMode.m1578boximpl(i));
    }

    /* JADX INFO: compiled from: DatePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/DatePickerStateImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/DatePickerStateImpl;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.DatePickerStateImpl, java.lang.Object> Saver(final androidx.compose.material3.SelectableDates selectableDates, final java.util.Locale locale) {
            return androidx.compose.runtime.saveable.ListSaverKt.listSaver(new kotlin.jvm.functions.Function2<androidx.compose.runtime.saveable.SaverScope, androidx.compose.material3.DatePickerStateImpl, java.util.List<? extends java.lang.Object>>() { // from class: androidx.compose.material3.DatePickerStateImpl$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                public final java.util.List<java.lang.Object> invoke(androidx.compose.runtime.saveable.SaverScope saverScope, androidx.compose.material3.DatePickerStateImpl datePickerStateImpl) {
                    return kotlin.collections.CollectionsKt.listOf(datePickerStateImpl.getSelectedDateMillis(), java.lang.Long.valueOf(datePickerStateImpl.getDisplayedMonthMillis()), java.lang.Integer.valueOf(datePickerStateImpl.getYearRange().getFirst()), java.lang.Integer.valueOf(datePickerStateImpl.getYearRange().getLast()), java.lang.Integer.valueOf(datePickerStateImpl.mo1554getDisplayModejFl4v0()));
                }
            }, new kotlin.jvm.functions.Function1<java.util.List, androidx.compose.material3.DatePickerStateImpl>() { // from class: androidx.compose.material3.DatePickerStateImpl$Companion$Saver$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ androidx.compose.material3.DatePickerStateImpl invoke(java.util.List list) {
                    return invoke2((java.util.List<? extends java.lang.Object>) list);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final androidx.compose.material3.DatePickerStateImpl invoke2(java.util.List<? extends java.lang.Object> list) {
                    java.lang.Long l = (java.lang.Long) list.get(0);
                    java.lang.Long l2 = (java.lang.Long) list.get(1);
                    java.lang.Object obj = list.get(2);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((java.lang.Integer) obj).intValue();
                    java.lang.Object obj2 = list.get(3);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    kotlin.ranges.IntRange intRange = new kotlin.ranges.IntRange(iIntValue, ((java.lang.Integer) obj2).intValue());
                    java.lang.Object obj3 = list.get(4);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    return new androidx.compose.material3.DatePickerStateImpl(l, l2, intRange, androidx.compose.material3.DisplayMode.m1579constructorimpl(((java.lang.Integer) obj3).intValue()), selectableDates, locale, null);
                }
            });
        }
    }
}
