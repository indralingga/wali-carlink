package androidx.compose.material3;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(J$\u0010)\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010-J\u008e\u0002\u0010,\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020/2\b\b\u0002\u00103\u001a\u00020/2\b\b\u0002\u00104\u001a\u00020/2\b\b\u0002\u00105\u001a\u00020/2\b\b\u0002\u00106\u001a\u00020/2\b\b\u0002\u00107\u001a\u00020/2\b\b\u0002\u00108\u001a\u00020/2\b\b\u0002\u00109\u001a\u00020/2\b\b\u0002\u0010:\u001a\u00020/2\b\b\u0002\u0010;\u001a\u00020/2\b\b\u0002\u0010<\u001a\u00020/2\b\b\u0002\u0010=\u001a\u00020/2\b\b\u0002\u0010>\u001a\u00020/2\b\b\u0002\u0010?\u001a\u00020/2\b\b\u0002\u0010@\u001a\u00020/2\b\b\u0002\u0010A\u001a\u00020/2\b\b\u0002\u0010B\u001a\u00020/2\b\b\u0002\u0010C\u001a\u00020/2\b\b\u0002\u0010D\u001a\u00020/2\b\b\u0002\u0010E\u001a\u00020/2\b\b\u0002\u0010F\u001a\u00020/2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0007ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ$\u0010#\u001a\u00020$2\b\b\u0002\u0010K\u001a\u00020\r2\b\b\u0002\u0010L\u001a\u00020\r2\b\b\u0002\u0010M\u001a\u00020\rJ'\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u000e\b\u0002\u0010R\u001a\b\u0012\u0004\u0012\u00020T0SH\u0001¢\u0006\u0004\bU\u0010VR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, d2 = {"Landroidx/compose/material3/DatePickerDefaults;", "", "()V", "AllDates", "Landroidx/compose/material3/SelectableDates;", "getAllDates", "()Landroidx/compose/material3/SelectableDates;", "TonalElevation", "Landroidx/compose/ui/unit/Dp;", "getTonalElevation-D9Ej5fM", "()F", "F", "YearAbbrMonthDaySkeleton", "", "YearMonthSkeleton", "YearMonthWeekdayDaySkeleton", "YearRange", "Lkotlin/ranges/IntRange;", "getYearRange", "()Lkotlin/ranges/IntRange;", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultDatePickerColors", "Landroidx/compose/material3/DatePickerColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultDatePickerColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "DatePickerHeadline", "", "selectedDateMillis", "", "displayMode", "Landroidx/compose/material3/DisplayMode;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "modifier", "Landroidx/compose/ui/Modifier;", "DatePickerHeadline-3kbWawI", "(Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DatePickerTitle", "DatePickerTitle-hOD91z4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContentColor", "dayInSelectionRangeContainerColor", "dividerColor", "dateTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "colors-bSRYm20", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)Landroidx/compose/material3/DatePickerColors;", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "rememberSnapFlingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "rememberSnapFlingBehavior$material3_release", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/FlingBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DatePickerDefaults {
    public static final int $stable = 0;
    public static final java.lang.String YearAbbrMonthDaySkeleton = "yMMMd";
    public static final java.lang.String YearMonthSkeleton = "yMMMM";
    public static final java.lang.String YearMonthWeekdayDaySkeleton = "yMMMMEEEEd";
    public static final androidx.compose.material3.DatePickerDefaults INSTANCE = new androidx.compose.material3.DatePickerDefaults();
    private static final kotlin.ranges.IntRange YearRange = new kotlin.ranges.IntRange(1900, 2100);
    private static final float TonalElevation = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.m2504getContainerElevationD9Ej5fM();
    private static final androidx.compose.material3.SelectableDates AllDates = new androidx.compose.material3.SelectableDates() { // from class: androidx.compose.material3.DatePickerDefaults$AllDates$1
    };

    public final androidx.compose.material3.SelectableDates getAllDates() {
        return AllDates;
    }

    /* JADX INFO: renamed from: getTonalElevation-D9Ej5fM, reason: not valid java name */
    public final float m1541getTonalElevationD9Ej5fM() {
        return TonalElevation;
    }

    public final kotlin.ranges.IntRange getYearRange() {
        return YearRange;
    }

    private DatePickerDefaults() {
    }

    public final androidx.compose.material3.DatePickerColors colors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-275219611);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)433@17872L11,433@17884L23:DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-275219611, i, -1, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:433)");
        }
        androidx.compose.material3.DatePickerColors defaultDatePickerColors = getDefaultDatePickerColors(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i << 3) & 112);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultDatePickerColors;
    }

    /* JADX INFO: renamed from: colors-bSRYm20, reason: not valid java name */
    public final androidx.compose.material3.DatePickerColors m1540colorsbSRYm20(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, androidx.compose.material3.TextFieldColors textFieldColors, androidx.compose.runtime.Composer composer, int i, int i2, int i3, int i4) {
        composer.startReplaceableGroup(1991626358);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)P(0:c#ui.graphics.Color,20:c#ui.graphics.Color,13:c#ui.graphics.Color,23:c#ui.graphics.Color,19:c#ui.graphics.Color,14:c#ui.graphics.Color,24:c#ui.graphics.Color,11:c#ui.graphics.Color,1:c#ui.graphics.Color,18:c#ui.graphics.Color,10:c#ui.graphics.Color,17:c#ui.graphics.Color,9:c#ui.graphics.Color,3:c#ui.graphics.Color,6:c#ui.graphics.Color,16:c#ui.graphics.Color,8:c#ui.graphics.Color,15:c#ui.graphics.Color,7:c#ui.graphics.Color,21:c#ui.graphics.Color,22:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color,12:c#ui.graphics.Color)502@22150L11,502@22162L23:DatePicker.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i4 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i4 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i4 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i4 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        long jM3510getUnspecified0d7_KjU5 = (i4 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j5;
        long jM3510getUnspecified0d7_KjU6 = (i4 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j6;
        long jM3510getUnspecified0d7_KjU7 = (i4 & 64) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j7;
        long jM3510getUnspecified0d7_KjU8 = (i4 & 128) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j8;
        long jM3510getUnspecified0d7_KjU9 = (i4 & 256) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j9;
        long jM3510getUnspecified0d7_KjU10 = (i4 & 512) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j10;
        long jM3510getUnspecified0d7_KjU11 = (i4 & 1024) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j11;
        long jM3510getUnspecified0d7_KjU12 = (i4 & 2048) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j12;
        long jM3510getUnspecified0d7_KjU13 = (i4 & 4096) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j13;
        long jM3510getUnspecified0d7_KjU14 = (i4 & 8192) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j14;
        long jM3510getUnspecified0d7_KjU15 = (i4 & 16384) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j15;
        long jM3510getUnspecified0d7_KjU16 = (32768 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j16;
        long jM3510getUnspecified0d7_KjU17 = (65536 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j17;
        long jM3510getUnspecified0d7_KjU18 = (131072 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j18;
        long jM3510getUnspecified0d7_KjU19 = (262144 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j19;
        long jM3510getUnspecified0d7_KjU20 = (524288 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j20;
        long jM3510getUnspecified0d7_KjU21 = (1048576 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j21;
        long jM3510getUnspecified0d7_KjU22 = (2097152 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j22;
        long jM3510getUnspecified0d7_KjU23 = (4194304 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j23;
        long jM3510getUnspecified0d7_KjU24 = (8388608 & i4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j24;
        androidx.compose.material3.TextFieldColors textFieldColors2 = (i4 & 16777216) != 0 ? null : textFieldColors;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1991626358, i, i2, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:502)");
        }
        androidx.compose.material3.DatePickerColors datePickerColorsM1513copytNwlRmA = getDefaultDatePickerColors(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i3 >> 12) & 112).m1513copytNwlRmA(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8, jM3510getUnspecified0d7_KjU9, jM3510getUnspecified0d7_KjU10, jM3510getUnspecified0d7_KjU11, jM3510getUnspecified0d7_KjU12, jM3510getUnspecified0d7_KjU13, jM3510getUnspecified0d7_KjU14, jM3510getUnspecified0d7_KjU15, jM3510getUnspecified0d7_KjU16, jM3510getUnspecified0d7_KjU17, jM3510getUnspecified0d7_KjU18, jM3510getUnspecified0d7_KjU19, jM3510getUnspecified0d7_KjU20, jM3510getUnspecified0d7_KjU21, jM3510getUnspecified0d7_KjU23, jM3510getUnspecified0d7_KjU22, jM3510getUnspecified0d7_KjU24, textFieldColors2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return datePickerColorsM1513copytNwlRmA;
    }

    public final androidx.compose.material3.DatePickerColors getDefaultDatePickerColors(androidx.compose.material3.ColorScheme colorScheme, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1180555308);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C*581@27175L30:DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1180555308, i, -1, "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:532)");
        }
        androidx.compose.material3.DatePickerColors defaultDatePickerColorsCached = colorScheme.getDefaultDatePickerColorsCached();
        if (defaultDatePickerColorsCached == null) {
            defaultDatePickerColorsCached = new androidx.compose.material3.DatePickerColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getHeaderSupportingTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getHeaderHeadlineColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getWeekdaysLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getRangeSelectionMonthSubheadColor()), colorScheme.getOnSurfaceVariant(), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionYearUnselectedLabelTextColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionYearUnselectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateTodayLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionYearSelectedLabelTextColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionYearSelectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionYearSelectedContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionYearSelectedContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateUnselectedLabelTextColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateUnselectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateSelectedLabelTextColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateSelectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateSelectedContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateSelectedContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateTodayLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getDateTodayContainerOutlineColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getRangeSelectionActiveIndicatorContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getSelectionDateInRangeLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.DividerTokens.INSTANCE.getColor()), androidx.compose.material3.OutlinedTextFieldDefaults.INSTANCE.getDefaultOutlinedTextFieldColors(colorScheme, composer, (i & 14) | 48), null);
            colorScheme.setDefaultDatePickerColorsCached$material3_release(defaultDatePickerColorsCached);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultDatePickerColorsCached;
    }

    public static /* synthetic */ androidx.compose.material3.DatePickerFormatter dateFormatter$default(androidx.compose.material3.DatePickerDefaults datePickerDefaults, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = YearMonthSkeleton;
        }
        if ((i & 2) != 0) {
            str2 = YearAbbrMonthDaySkeleton;
        }
        if ((i & 4) != 0) {
            str3 = YearMonthWeekdayDaySkeleton;
        }
        return datePickerDefaults.dateFormatter(str, str2, str3);
    }

    public final androidx.compose.material3.DatePickerFormatter dateFormatter(java.lang.String yearSelectionSkeleton, java.lang.String selectedDateSkeleton, java.lang.String selectedDateDescriptionSkeleton) {
        return new androidx.compose.material3.DatePickerFormatterImpl(yearSelectionSkeleton, selectedDateSkeleton, selectedDateDescriptionSkeleton);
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
    /* JADX INFO: renamed from: DatePickerTitle-hOD91z4, reason: not valid java name */
    public final void m1539DatePickerTitlehOD91z4(final int i, androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        int i5;
        androidx.compose.ui.Modifier modifier3;
        final androidx.compose.ui.Modifier modifier4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(327413563);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DatePickerTitle)P(0:c#material3.DisplayMode):DatePicker.kt#uh7d8r");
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
                    androidx.compose.runtime.ComposerKt.traceEventStart(327413563, i5, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:621)");
                }
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(-2065101749);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "624@29127L43,623@29098L123");
                    androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(-2065101591);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "629@29285L42,628@29256L122");
                    androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-2065101459);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerTitle$1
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
                        this.$tmp0_rcvr.m1539DatePickerTitlehOD91z4(i, modifier4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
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
                androidx.compose.runtime.ComposerKt.traceEventStart(327413563, i5, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:621)");
            }
            if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(-2065101749);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "624@29127L43,623@29098L123");
                androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(-2065101591);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "629@29285L42,628@29256L122");
                androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-2065101459);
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
                androidx.compose.runtime.ComposerKt.traceEventStart(327413563, i5, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:621)");
            }
            if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(-2065101749);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "624@29127L43,623@29098L123");
                androidx.compose.material3.Strings.Companion companion5 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(-2065101591);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "629@29285L42,628@29256L122");
                androidx.compose.material3.Strings.Companion companion6 = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_title), composerStartRestartGroup, 0), modifier3, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composerStartRestartGroup, i5 & 112, 0, 131068);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-2065101459);
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerTitle$1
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
                    this.$tmp0_rcvr.m1539DatePickerTitlehOD91z4(i, modifier4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:67:0x011a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0159  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x0180  */
    /* JADX WARN: Code duplicated, block: B:79:0x0199  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:86:0x020a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0212  */
    /* JADX WARN: Code duplicated, block: B:91:0x025b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0265  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: DatePickerHeadline-3kbWawI, reason: not valid java name */
    public final void m1538DatePickerHeadline3kbWawI(final java.lang.Long l, final int i, final androidx.compose.material3.DatePickerFormatter datePickerFormatter, androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        androidx.compose.ui.Modifier modifier3;
        java.lang.String date$default;
        java.lang.String date;
        java.lang.String strM2032getStringNWtq28;
        final java.lang.String str;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.Composer composer2;
        final androidx.compose.ui.Modifier modifier4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1502835813);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DatePickerHeadline)P(3,1:c#material3.DisplayMode)652@30155L15,681@31348L123,679@31267L240:DatePicker.kt#uh7d8r");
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
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? composerStartRestartGroup.changed(datePickerFormatter) : composerStartRestartGroup.changedInstance(datePickerFormatter) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1502835813, i4, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:651)");
                }
                java.util.Locale localeDefaultLocale = androidx.compose.material3.ActualAndroid_androidKt.defaultLocale(composerStartRestartGroup, 0);
                date$default = androidx.compose.material3.DatePickerFormatter.formatDate$default(datePickerFormatter, l, localeDefaultLocale, false, 4, null);
                date = datePickerFormatter.formatDate(l, localeDefaultLocale, true);
                composerStartRestartGroup.startReplaceableGroup(729793187);
                strM2032getStringNWtq28 = "";
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                if (date == null) {
                    if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                        composerStartRestartGroup.startReplaceableGroup(729793403);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "662@30568L51");
                        androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                        date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_no_selection_description), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                        composerStartRestartGroup.startReplaceableGroup(729793488);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "663@30653L46");
                        androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                        date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_no_input_description), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1148763725);
                        composerStartRestartGroup.endReplaceableGroup();
                        date = "";
                    }
                }
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(729793596);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                if (date$default == null) {
                    if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                        composerStartRestartGroup.startReplaceableGroup(729793668);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "668@30833L37");
                        androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
                        date$default = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_headline), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                        composerStartRestartGroup.startReplaceableGroup(729793739);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "669@30904L36");
                        androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
                        date$default = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_headline), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1148771196);
                        composerStartRestartGroup.endReplaceableGroup();
                        date$default = "";
                    }
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793899);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "674@31064L48");
                    androidx.compose.material3.Strings.Companion companion5 = androidx.compose.material3.Strings.INSTANCE;
                    strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_headline_description), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793981);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "675@31146L47");
                    androidx.compose.material3.Strings.Companion companion6 = androidx.compose.material3.Strings.INSTANCE;
                    strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_headline_description), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1148779039);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                str = java.lang.String.format(strM2032getStringNWtq28, java.util.Arrays.copyOf(new java.lang.Object[]{date}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                composerStartRestartGroup.startReplaceableGroup(729794183);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DatePicker.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(str);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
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
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifier5 = modifier3;
                composer2 = composerStartRestartGroup;
                androidx.compose.material3.TextKt.m2190Text4IGK_g(date$default, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifier3, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 1, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 3072, 122876);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i6) {
                        this.$tmp9_rcvr.m1538DatePickerHeadline3kbWawI(l, i, datePickerFormatter, modifier4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        modifier2 = modifier;
        if ((i4 & 1171) == 1170) {
            if (i5 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1502835813, i4, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:651)");
            }
            java.util.Locale localeDefaultLocale2 = androidx.compose.material3.ActualAndroid_androidKt.defaultLocale(composerStartRestartGroup, 0);
            date$default = androidx.compose.material3.DatePickerFormatter.formatDate$default(datePickerFormatter, l, localeDefaultLocale2, false, 4, null);
            date = datePickerFormatter.formatDate(l, localeDefaultLocale2, true);
            composerStartRestartGroup.startReplaceableGroup(729793187);
            strM2032getStringNWtq28 = "";
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            if (date == null) {
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793403);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "662@30568L51");
                    androidx.compose.material3.Strings.Companion companion7 = androidx.compose.material3.Strings.INSTANCE;
                    date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_no_selection_description), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793488);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "663@30653L46");
                    androidx.compose.material3.Strings.Companion companion8 = androidx.compose.material3.Strings.INSTANCE;
                    date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_no_input_description), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1148763725);
                    composerStartRestartGroup.endReplaceableGroup();
                    date = "";
                }
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(729793596);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            if (date$default == null) {
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793668);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "668@30833L37");
                    androidx.compose.material3.Strings.Companion companion9 = androidx.compose.material3.Strings.INSTANCE;
                    date$default = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_headline), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793739);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "669@30904L36");
                    androidx.compose.material3.Strings.Companion companion10 = androidx.compose.material3.Strings.INSTANCE;
                    date$default = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_headline), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1148771196);
                    composerStartRestartGroup.endReplaceableGroup();
                    date$default = "";
                }
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(729793899);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "674@31064L48");
                androidx.compose.material3.Strings.Companion companion11 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_headline_description), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(729793981);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "675@31146L47");
                androidx.compose.material3.Strings.Companion companion12 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_headline_description), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1148779039);
                composerStartRestartGroup.endReplaceableGroup();
            }
            str = java.lang.String.format(strM2032getStringNWtq28, java.util.Arrays.copyOf(new java.lang.Object[]{date}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
            composerStartRestartGroup.startReplaceableGroup(729794183);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DatePicker.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(str);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifier6 = modifier3;
            composer2 = composerStartRestartGroup;
            androidx.compose.material3.TextKt.m2190Text4IGK_g(date$default, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifier3, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 1, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 3072, 122876);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier6;
        } else {
            if (i5 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1502835813, i4, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:651)");
            }
            java.util.Locale localeDefaultLocale3 = androidx.compose.material3.ActualAndroid_androidKt.defaultLocale(composerStartRestartGroup, 0);
            date$default = androidx.compose.material3.DatePickerFormatter.formatDate$default(datePickerFormatter, l, localeDefaultLocale3, false, 4, null);
            date = datePickerFormatter.formatDate(l, localeDefaultLocale3, true);
            composerStartRestartGroup.startReplaceableGroup(729793187);
            strM2032getStringNWtq28 = "";
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            if (date == null) {
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793403);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "662@30568L51");
                    androidx.compose.material3.Strings.Companion companion13 = androidx.compose.material3.Strings.INSTANCE;
                    date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_no_selection_description), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793488);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "663@30653L46");
                    androidx.compose.material3.Strings.Companion companion14 = androidx.compose.material3.Strings.INSTANCE;
                    date = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_no_input_description), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1148763725);
                    composerStartRestartGroup.endReplaceableGroup();
                    date = "";
                }
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(729793596);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            if (date$default == null) {
                if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793668);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "668@30833L37");
                    androidx.compose.material3.Strings.Companion companion15 = androidx.compose.material3.Strings.INSTANCE;
                    date$default = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_headline), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                    composerStartRestartGroup.startReplaceableGroup(729793739);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "669@30904L36");
                    androidx.compose.material3.Strings.Companion companion16 = androidx.compose.material3.Strings.INSTANCE;
                    date$default = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_headline), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1148771196);
                    composerStartRestartGroup.endReplaceableGroup();
                    date$default = "";
                }
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1586getPickerjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(729793899);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "674@31064L48");
                androidx.compose.material3.Strings.Companion companion17 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_picker_headline_description), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (androidx.compose.material3.DisplayMode.m1581equalsimpl0(i, androidx.compose.material3.DisplayMode.INSTANCE.m1585getInputjFl4v0())) {
                composerStartRestartGroup.startReplaceableGroup(729793981);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "675@31146L47");
                androidx.compose.material3.Strings.Companion companion18 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_date_input_headline_description), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1148779039);
                composerStartRestartGroup.endReplaceableGroup();
            }
            str = java.lang.String.format(strM2032getStringNWtq28, java.util.Arrays.copyOf(new java.lang.Object[]{date}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
            composerStartRestartGroup.startReplaceableGroup(729794183);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DatePicker.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(str);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifier7 = modifier3;
            composer2 = composerStartRestartGroup;
            androidx.compose.material3.TextKt.m2190Text4IGK_g(date$default, androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifier3, false, (kotlin.jvm.functions.Function1) objRememberedValue, 1, null), 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 1, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 3072, 122876);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                    invoke(composer3, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer3, int i6) {
                    this.$tmp9_rcvr.m1538DatePickerHeadline3kbWawI(l, i, datePickerFormatter, modifier4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    public final androidx.compose.foundation.gestures.FlingBehavior rememberSnapFlingBehavior$material3_release(androidx.compose.foundation.lazy.LazyListState lazyListState, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> decayAnimationSpec, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-2036003494);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberSnapFlingBehavior)P(1)701@32015L7,702@32038L295:DatePicker.kt#uh7d8r");
        if ((i2 & 2) != 0) {
            decayAnimationSpec = androidx.compose.animation.core.DecayAnimationSpecKt.exponentialDecay$default(0.0f, 0.0f, 3, null);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2036003494, i, -1, "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:700)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localDensity);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        androidx.compose.ui.unit.Density density = (androidx.compose.ui.unit.Density) objConsume;
        composer.startReplaceableGroup(-1872611444);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):DatePicker.kt#9igjgp");
        boolean zChanged = composer.changed(density);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new androidx.compose.material3.SnapFlingBehavior(lazyListState, decayAnimationSpec, androidx.compose.animation.core.AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null), density);
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.material3.SnapFlingBehavior snapFlingBehavior = (androidx.compose.material3.SnapFlingBehavior) objRememberedValue;
        composer.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return snapFlingBehavior;
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(700927667);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C719@32723L5:DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(700927667, i, -1, "androidx.compose.material3.DatePickerDefaults.<get-shape> (DatePicker.kt:719)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }
}
