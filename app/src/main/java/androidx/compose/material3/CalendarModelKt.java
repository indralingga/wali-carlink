package androidx.compose.material3;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DaysInWeek", "", "MillisecondsIn24Hours", "", "datePatternAsInputFormat", "Landroidx/compose/material3/DateInputFormat;", "localeFormat", "", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CalendarModelKt {
    public static final int DaysInWeek = 7;
    public static final long MillisecondsIn24Hours = 86400000;

    public static final androidx.compose.material3.DateInputFormat datePatternAsInputFormat(java.lang.String str) {
        java.lang.String strRemoveSuffix = kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.replace$default(new kotlin.text.Regex("y{1,4}").replace(new kotlin.text.Regex("M{1,2}").replace(new kotlin.text.Regex("d{1,2}").replace(new kotlin.text.Regex("[^dMy/\\-.]").replace(str, ""), "dd"), "MM"), "yyyy"), "My", "M/y", false, 4, (java.lang.Object) null), (java.lang.CharSequence) ".");
        kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(new kotlin.text.Regex("[/\\-.]"), strRemoveSuffix, 0, 2, null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(matchResultFind$default);
        kotlin.text.MatchGroup matchGroup = matchResultFind$default.getGroups().get(0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(matchGroup);
        int first = matchGroup.getRange().getFirst();
        java.lang.String strSubstring = strRemoveSuffix.substring(first, first + 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new androidx.compose.material3.DateInputFormat(strRemoveSuffix, strSubstring.charAt(0));
    }
}
