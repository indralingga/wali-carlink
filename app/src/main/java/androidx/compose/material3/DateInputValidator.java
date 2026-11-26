package androidx.compose.material3;

/* JADX INFO: compiled from: DateInput.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J.\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\u0010\u001f\u001a\u00060 j\u0002`!ø\u0001\u0000¢\u0006\u0004\b\"\u0010#R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Landroidx/compose/material3/DateInputValidator;", "", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "dateInputFormat", "Landroidx/compose/material3/DateInputFormat;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "errorDatePattern", "", "errorDateOutOfYearRange", "errorInvalidNotAllowed", "errorInvalidRangeInput", "currentStartDateMillis", "", "currentEndDateMillis", "(Lkotlin/ranges/IntRange;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DateInputFormat;Landroidx/compose/material3/DatePickerFormatter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getCurrentEndDateMillis$material3_release", "()Ljava/lang/Long;", "setCurrentEndDateMillis$material3_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCurrentStartDateMillis$material3_release", "setCurrentStartDateMillis$material3_release", "validate", "dateToValidate", "Landroidx/compose/material3/CalendarDate;", "inputIdentifier", "Landroidx/compose/material3/InputIdentifier;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "validate-XivgLIo", "(Landroidx/compose/material3/CalendarDate;ILjava/util/Locale;)Ljava/lang/String;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DateInputValidator {
    public static final int $stable = 0;
    private java.lang.Long currentEndDateMillis;
    private java.lang.Long currentStartDateMillis;
    private final androidx.compose.material3.DatePickerFormatter dateFormatter;
    private final androidx.compose.material3.DateInputFormat dateInputFormat;
    private final java.lang.String errorDateOutOfYearRange;
    private final java.lang.String errorDatePattern;
    private final java.lang.String errorInvalidNotAllowed;
    private final java.lang.String errorInvalidRangeInput;
    private final androidx.compose.material3.SelectableDates selectableDates;
    private final kotlin.ranges.IntRange yearRange;

    /* JADX INFO: renamed from: getCurrentEndDateMillis$material3_release, reason: from getter */
    public final java.lang.Long getCurrentEndDateMillis() {
        return this.currentEndDateMillis;
    }

    /* JADX INFO: renamed from: getCurrentStartDateMillis$material3_release, reason: from getter */
    public final java.lang.Long getCurrentStartDateMillis() {
        return this.currentStartDateMillis;
    }

    public final void setCurrentEndDateMillis$material3_release(java.lang.Long l) {
        this.currentEndDateMillis = l;
    }

    public final void setCurrentStartDateMillis$material3_release(java.lang.Long l) {
        this.currentStartDateMillis = l;
    }

    public DateInputValidator(kotlin.ranges.IntRange intRange, androidx.compose.material3.SelectableDates selectableDates, androidx.compose.material3.DateInputFormat dateInputFormat, androidx.compose.material3.DatePickerFormatter datePickerFormatter, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.Long l, java.lang.Long l2) {
        this.yearRange = intRange;
        this.selectableDates = selectableDates;
        this.dateInputFormat = dateInputFormat;
        this.dateFormatter = datePickerFormatter;
        this.errorDatePattern = str;
        this.errorDateOutOfYearRange = str2;
        this.errorInvalidNotAllowed = str3;
        this.errorInvalidRangeInput = str4;
        this.currentStartDateMillis = l;
        this.currentEndDateMillis = l2;
    }

    public /* synthetic */ DateInputValidator(kotlin.ranges.IntRange intRange, androidx.compose.material3.SelectableDates selectableDates, androidx.compose.material3.DateInputFormat dateInputFormat, androidx.compose.material3.DatePickerFormatter datePickerFormatter, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.Long l, java.lang.Long l2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(intRange, selectableDates, dateInputFormat, datePickerFormatter, str, str2, str3, str4, (i & 256) != 0 ? null : l, (i & 512) != 0 ? null : l2);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: validate-XivgLIo, reason: not valid java name */
    public final java.lang.String m1511validateXivgLIo(androidx.compose.material3.CalendarDate dateToValidate, int inputIdentifier, java.util.Locale locale) {
        long utcTimeMillis;
        java.lang.Long l;
        long jLongValue;
        if (dateToValidate == null) {
            java.lang.String str = this.errorDatePattern;
            java.lang.String upperCase = this.dateInputFormat.getPatternWithDelimiters().toUpperCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            java.lang.String str2 = java.lang.String.format(str, java.util.Arrays.copyOf(new java.lang.Object[]{upperCase}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "format(this, *args)");
            return str2;
        }
        if (!this.yearRange.contains(dateToValidate.getYear())) {
            java.lang.String str3 = java.lang.String.format(this.errorDateOutOfYearRange, java.util.Arrays.copyOf(new java.lang.Object[]{androidx.compose.material3.ActualJvm_jvmKt.toLocalString$default(this.yearRange.getFirst(), 0, 0, false, 7, null), androidx.compose.material3.ActualJvm_jvmKt.toLocalString$default(this.yearRange.getLast(), 0, 0, false, 7, null)}, 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str3, "format(this, *args)");
            return str3;
        }
        androidx.compose.material3.SelectableDates selectableDates = this.selectableDates;
        if (!selectableDates.isSelectableYear(dateToValidate.getYear()) || !selectableDates.isSelectableDate(dateToValidate.getUtcTimeMillis())) {
            java.lang.String str4 = java.lang.String.format(this.errorInvalidNotAllowed, java.util.Arrays.copyOf(new java.lang.Object[]{androidx.compose.material3.DatePickerFormatter.formatDate$default(this.dateFormatter, java.lang.Long.valueOf(dateToValidate.getUtcTimeMillis()), locale, false, 4, null)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str4, "format(this, *args)");
            return str4;
        }
        if (androidx.compose.material3.InputIdentifier.m1679equalsimpl0(inputIdentifier, androidx.compose.material3.InputIdentifier.INSTANCE.m1685getStartDateInputJ2x2o4M())) {
            long utcTimeMillis2 = dateToValidate.getUtcTimeMillis();
            java.lang.Long l2 = this.currentEndDateMillis;
            if (utcTimeMillis2 < (l2 != null ? l2.longValue() : Long.MAX_VALUE)) {
                if (androidx.compose.material3.InputIdentifier.m1679equalsimpl0(inputIdentifier, androidx.compose.material3.InputIdentifier.INSTANCE.m1683getEndDateInputJ2x2o4M())) {
                    return "";
                }
                utcTimeMillis = dateToValidate.getUtcTimeMillis();
                l = this.currentStartDateMillis;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = Long.MIN_VALUE;
                }
                if (utcTimeMillis >= jLongValue) {
                    return "";
                }
            }
        } else {
            if (androidx.compose.material3.InputIdentifier.m1679equalsimpl0(inputIdentifier, androidx.compose.material3.InputIdentifier.INSTANCE.m1683getEndDateInputJ2x2o4M())) {
                return "";
            }
            utcTimeMillis = dateToValidate.getUtcTimeMillis();
            l = this.currentStartDateMillis;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = Long.MIN_VALUE;
            }
            if (utcTimeMillis >= jLongValue) {
                return "";
            }
        }
        return this.errorInvalidRangeInput;
    }
}
