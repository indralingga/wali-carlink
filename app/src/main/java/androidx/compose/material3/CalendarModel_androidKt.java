package androidx.compose.material3;

/* JADX INFO: compiled from: CalendarModel.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0001\u001a8\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000bH\u0007¨\u0006\r"}, d2 = {"createCalendarModel", "Landroidx/compose/material3/CalendarModel;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "formatWithSkeleton", "", "utcTimeMillis", "", "skeleton", "cache", "", "", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CalendarModel_androidKt {
    public static final androidx.compose.material3.CalendarModel createCalendarModel(java.util.Locale locale) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return new androidx.compose.material3.CalendarModelImpl(locale);
        }
        return new androidx.compose.material3.LegacyCalendarModelImpl(locale);
    }

    public static final java.lang.String formatWithSkeleton(long j, java.lang.String str, java.util.Locale locale, java.util.Map<java.lang.String, java.lang.Object> map) {
        java.lang.String str2 = "S:" + str + locale.toLanguageTag();
        java.lang.Object bestDateTimePattern = map.get(str2);
        if (bestDateTimePattern == null) {
            bestDateTimePattern = android.text.format.DateFormat.getBestDateTimePattern(locale, str);
            map.put(str2, bestDateTimePattern);
        }
        java.lang.String string = bestDateTimePattern.toString();
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return androidx.compose.material3.CalendarModelImpl.INSTANCE.formatWithPattern(j, string, locale, map);
        }
        return androidx.compose.material3.LegacyCalendarModelImpl.INSTANCE.formatWithPattern(j, string, locale, map);
    }
}
