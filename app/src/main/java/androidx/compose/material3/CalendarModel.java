package androidx.compose.material3;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b!\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\f2\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H&J$\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\f2\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004J$\u0010\u001e\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010 \u001a\u00020\f2\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u001cH&J\u0016\u0010%\u001a\u00020&2\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H&J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0012H&J\u0010\u0010(\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0012H&J\u0018\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H&J\u0010\u0010(\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001cH&J\u0018\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0007H&J\u001a\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH&J\u0018\u0010.\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u0007H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00170\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Landroidx/compose/material3/CalendarModel;", "", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/util/Locale;)V", "firstDayOfWeek", "", "getFirstDayOfWeek", "()I", "formatterCache", "", "", "getFormatterCache$material3_release", "()Ljava/util/Map;", "getLocale", "()Ljava/util/Locale;", "today", "Landroidx/compose/material3/CalendarDate;", "getToday", "()Landroidx/compose/material3/CalendarDate;", "weekdayNames", "", "Lkotlin/Pair;", "getWeekdayNames", "()Ljava/util/List;", "formatWithPattern", "utcTimeMillis", "", "pattern", "formatWithSkeleton", "date", "skeleton", "month", "Landroidx/compose/material3/CalendarMonth;", "getCanonicalDate", "timeInMillis", "getDateInputFormat", "Landroidx/compose/material3/DateInputFormat;", "getDayOfWeek", "getMonth", "year", "minusMonths", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_FROM, "subtractedMonthsCount", "parse", "plusMonths", "addedMonthsCount", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CalendarModel {
    public static final int $stable = 8;
    private final java.util.Map<java.lang.String, java.lang.Object> formatterCache = new java.util.LinkedHashMap();
    private final java.util.Locale locale;

    public abstract java.lang.String formatWithPattern(long utcTimeMillis, java.lang.String pattern, java.util.Locale locale);

    public abstract androidx.compose.material3.CalendarDate getCanonicalDate(long timeInMillis);

    public abstract androidx.compose.material3.DateInputFormat getDateInputFormat(java.util.Locale locale);

    public abstract int getDayOfWeek(androidx.compose.material3.CalendarDate date);

    public abstract int getFirstDayOfWeek();

    public final java.util.Map<java.lang.String, java.lang.Object> getFormatterCache$material3_release() {
        return this.formatterCache;
    }

    public final java.util.Locale getLocale() {
        return this.locale;
    }

    public abstract androidx.compose.material3.CalendarMonth getMonth(int year, int month);

    public abstract androidx.compose.material3.CalendarMonth getMonth(long timeInMillis);

    public abstract androidx.compose.material3.CalendarMonth getMonth(androidx.compose.material3.CalendarDate date);

    public abstract androidx.compose.material3.CalendarDate getToday();

    public abstract java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getWeekdayNames();

    public abstract androidx.compose.material3.CalendarMonth minusMonths(androidx.compose.material3.CalendarMonth from, int subtractedMonthsCount);

    public abstract androidx.compose.material3.CalendarDate parse(java.lang.String date, java.lang.String pattern);

    public abstract androidx.compose.material3.CalendarMonth plusMonths(androidx.compose.material3.CalendarMonth from, int addedMonthsCount);

    public CalendarModel(java.util.Locale locale) {
        this.locale = locale;
    }

    public static /* synthetic */ androidx.compose.material3.DateInputFormat getDateInputFormat$default(androidx.compose.material3.CalendarModel calendarModel, java.util.Locale locale, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDateInputFormat");
        }
        if ((i & 1) != 0) {
            locale = calendarModel.locale;
        }
        return calendarModel.getDateInputFormat(locale);
    }

    public static /* synthetic */ java.lang.String formatWithSkeleton$default(androidx.compose.material3.CalendarModel calendarModel, androidx.compose.material3.CalendarMonth calendarMonth, java.lang.String str, java.util.Locale locale, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if ((i & 4) != 0) {
            locale = calendarModel.locale;
        }
        return calendarModel.formatWithSkeleton(calendarMonth, str, locale);
    }

    public final java.lang.String formatWithSkeleton(androidx.compose.material3.CalendarMonth month, java.lang.String skeleton, java.util.Locale locale) {
        return androidx.compose.material3.CalendarModel_androidKt.formatWithSkeleton(month.getStartUtcTimeMillis(), skeleton, locale, this.formatterCache);
    }

    public static /* synthetic */ java.lang.String formatWithSkeleton$default(androidx.compose.material3.CalendarModel calendarModel, androidx.compose.material3.CalendarDate calendarDate, java.lang.String str, java.util.Locale locale, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if ((i & 4) != 0) {
            locale = calendarModel.locale;
        }
        return calendarModel.formatWithSkeleton(calendarDate, str, locale);
    }

    public final java.lang.String formatWithSkeleton(androidx.compose.material3.CalendarDate date, java.lang.String skeleton, java.util.Locale locale) {
        return androidx.compose.material3.CalendarModel_androidKt.formatWithSkeleton(date.getUtcTimeMillis(), skeleton, locale, this.formatterCache);
    }
}
