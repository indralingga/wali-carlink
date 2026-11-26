package androidx.compose.material3;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ\u008c\u0002\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cø\u0001\u0000¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@H\u0001¢\u0006\u0004\bC\u0010DJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010E\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010F\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bG\u0010HJ\u0013\u0010I\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010K\u001a\u00020LH\u0016J%\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bN\u0010OJ-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010P\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bQ\u0010DJ!\u0010R\u001a\u00020\u001c*\u0004\u0018\u00010\u001c2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001c0TH\u0000¢\u0006\u0002\bUR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b$\u0010\u001fR\u0019\u0010\u0018\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b%\u0010\u001fR\u0019\u0010\u0019\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001fR\u0019\u0010\u0011\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b'\u0010\u001fR\u0019\u0010\u0015\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b(\u0010\u001fR\u0019\u0010\u0013\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b)\u0010\u001fR\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b*\u0010\u001fR\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b+\u0010\u001fR\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b,\u0010\u001fR\u0019\u0010\u001a\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b-\u0010\u001fR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b.\u0010\u001fR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b/\u0010\u001fR\u0019\u0010\u0014\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b0\u0010\u001fR\u0019\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b1\u0010\u001fR\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b2\u0010\u001fR\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b3\u0010\u001fR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b4\u0010\u001fR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b5\u0010\u001fR\u0019\u0010\u0016\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b6\u0010\u001fR\u0019\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b7\u0010\u001fR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b8\u0010\u001fR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b9\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, d2 = {"Landroidx/compose/material3/DatePickerColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContainerColor", "dayInSelectionRangeContentColor", "dividerColor", "dateTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContainerColor-0d7_KjU", "()J", "J", "getCurrentYearContentColor-0d7_KjU", "getDateTextFieldColors", "()Landroidx/compose/material3/TextFieldColors;", "getDayContentColor-0d7_KjU", "getDayInSelectionRangeContainerColor-0d7_KjU", "getDayInSelectionRangeContentColor-0d7_KjU", "getDisabledDayContentColor-0d7_KjU", "getDisabledSelectedDayContainerColor-0d7_KjU", "getDisabledSelectedDayContentColor-0d7_KjU", "getDisabledSelectedYearContainerColor-0d7_KjU", "getDisabledSelectedYearContentColor-0d7_KjU", "getDisabledYearContentColor-0d7_KjU", "getDividerColor-0d7_KjU", "getHeadlineContentColor-0d7_KjU", "getNavigationContentColor-0d7_KjU", "getSelectedDayContainerColor-0d7_KjU", "getSelectedDayContentColor-0d7_KjU", "getSelectedYearContainerColor-0d7_KjU", "getSelectedYearContentColor-0d7_KjU", "getSubheadContentColor-0d7_KjU", "getTitleContentColor-0d7_KjU", "getTodayContentColor-0d7_KjU", "getTodayDateBorderColor-0d7_KjU", "getWeekdayContentColor-0d7_KjU", "getYearContentColor-0d7_KjU", "copy", "copy-tNwlRmA", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;)Landroidx/compose/material3/DatePickerColors;", "dayContainerColor", "Landroidx/compose/runtime/State;", "selected", "", "enabled", "animate", "dayContainerColor$material3_release", "(ZZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "isToday", "inRange", "dayContentColor$material3_release", "(ZZZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "yearContainerColor", "yearContainerColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "currentYear", "yearContentColor$material3_release", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DatePickerColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long currentYearContentColor;
    private final androidx.compose.material3.TextFieldColors dateTextFieldColors;
    private final long dayContentColor;
    private final long dayInSelectionRangeContainerColor;
    private final long dayInSelectionRangeContentColor;
    private final long disabledDayContentColor;
    private final long disabledSelectedDayContainerColor;
    private final long disabledSelectedDayContentColor;
    private final long disabledSelectedYearContainerColor;
    private final long disabledSelectedYearContentColor;
    private final long disabledYearContentColor;
    private final long dividerColor;
    private final long headlineContentColor;
    private final long navigationContentColor;
    private final long selectedDayContainerColor;
    private final long selectedDayContentColor;
    private final long selectedYearContainerColor;
    private final long selectedYearContentColor;
    private final long subheadContentColor;
    private final long titleContentColor;
    private final long todayContentColor;
    private final long todayDateBorderColor;
    private final long weekdayContentColor;
    private final long yearContentColor;

    public /* synthetic */ DatePickerColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, androidx.compose.material3.TextFieldColors textFieldColors, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, textFieldColors);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getCurrentYearContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getCurrentYearContentColor() {
        return this.currentYearContentColor;
    }

    public final androidx.compose.material3.TextFieldColors getDateTextFieldColors() {
        return this.dateTextFieldColors;
    }

    /* JADX INFO: renamed from: getDayContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDayContentColor() {
        return this.dayContentColor;
    }

    /* JADX INFO: renamed from: getDayInSelectionRangeContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDayInSelectionRangeContainerColor() {
        return this.dayInSelectionRangeContainerColor;
    }

    /* JADX INFO: renamed from: getDayInSelectionRangeContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDayInSelectionRangeContentColor() {
        return this.dayInSelectionRangeContentColor;
    }

    /* JADX INFO: renamed from: getDisabledDayContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledDayContentColor() {
        return this.disabledDayContentColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedDayContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledSelectedDayContainerColor() {
        return this.disabledSelectedDayContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedDayContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledSelectedDayContentColor() {
        return this.disabledSelectedDayContentColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedYearContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledSelectedYearContainerColor() {
        return this.disabledSelectedYearContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledSelectedYearContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledSelectedYearContentColor() {
        return this.disabledSelectedYearContentColor;
    }

    /* JADX INFO: renamed from: getDisabledYearContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledYearContentColor() {
        return this.disabledYearContentColor;
    }

    /* JADX INFO: renamed from: getDividerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getDividerColor() {
        return this.dividerColor;
    }

    /* JADX INFO: renamed from: getHeadlineContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getHeadlineContentColor() {
        return this.headlineContentColor;
    }

    /* JADX INFO: renamed from: getNavigationContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationContentColor() {
        return this.navigationContentColor;
    }

    /* JADX INFO: renamed from: getSelectedDayContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedDayContainerColor() {
        return this.selectedDayContainerColor;
    }

    /* JADX INFO: renamed from: getSelectedDayContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedDayContentColor() {
        return this.selectedDayContentColor;
    }

    /* JADX INFO: renamed from: getSelectedYearContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedYearContainerColor() {
        return this.selectedYearContainerColor;
    }

    /* JADX INFO: renamed from: getSelectedYearContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSelectedYearContentColor() {
        return this.selectedYearContentColor;
    }

    /* JADX INFO: renamed from: getSubheadContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getSubheadContentColor() {
        return this.subheadContentColor;
    }

    /* JADX INFO: renamed from: getTitleContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getTitleContentColor() {
        return this.titleContentColor;
    }

    /* JADX INFO: renamed from: getTodayContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getTodayContentColor() {
        return this.todayContentColor;
    }

    /* JADX INFO: renamed from: getTodayDateBorderColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getTodayDateBorderColor() {
        return this.todayDateBorderColor;
    }

    /* JADX INFO: renamed from: getWeekdayContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getWeekdayContentColor() {
        return this.weekdayContentColor;
    }

    /* JADX INFO: renamed from: getYearContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getYearContentColor() {
        return this.yearContentColor;
    }

    private DatePickerColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, androidx.compose.material3.TextFieldColors textFieldColors) {
        this.containerColor = j;
        this.titleContentColor = j2;
        this.headlineContentColor = j3;
        this.weekdayContentColor = j4;
        this.subheadContentColor = j5;
        this.navigationContentColor = j6;
        this.yearContentColor = j7;
        this.disabledYearContentColor = j8;
        this.currentYearContentColor = j9;
        this.selectedYearContentColor = j10;
        this.disabledSelectedYearContentColor = j11;
        this.selectedYearContainerColor = j12;
        this.disabledSelectedYearContainerColor = j13;
        this.dayContentColor = j14;
        this.disabledDayContentColor = j15;
        this.selectedDayContentColor = j16;
        this.disabledSelectedDayContentColor = j17;
        this.selectedDayContainerColor = j18;
        this.disabledSelectedDayContainerColor = j19;
        this.todayContentColor = j20;
        this.todayDateBorderColor = j21;
        this.dayInSelectionRangeContainerColor = j22;
        this.dayInSelectionRangeContentColor = j23;
        this.dividerColor = j24;
        this.dateTextFieldColors = textFieldColors;
    }

    public final androidx.compose.material3.TextFieldColors takeOrElse$material3_release(androidx.compose.material3.TextFieldColors textFieldColors, kotlin.jvm.functions.Function0<androidx.compose.material3.TextFieldColors> function0) {
        return textFieldColors == null ? function0.invoke() : textFieldColors;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> dayContentColor$material3_release(boolean z, boolean z2, boolean z3, boolean z4, androidx.compose.runtime.Composer composer, int i) {
        long j;
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateM165animateColorAsStateeuL9pac;
        composer.startReplaceableGroup(-1233694918);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(dayContentColor)P(2,3,1):DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1233694918, i, -1, "androidx.compose.material3.DatePickerColors.dayContentColor (DatePicker.kt:890)");
        }
        if (z2 && z4) {
            j = this.selectedDayContentColor;
        } else if (z2 && !z4) {
            j = this.disabledSelectedDayContentColor;
        } else if (z3 && z4) {
            j = this.dayInSelectionRangeContentColor;
        } else if (z3 && !z4) {
            j = this.disabledDayContentColor;
        } else if (z) {
            j = this.todayContentColor;
        } else {
            j = z4 ? this.dayContentColor : this.disabledDayContentColor;
        }
        long j2 = j;
        if (z3) {
            composer.startReplaceableGroup(379022200);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "902@42285L28");
            stateM165animateColorAsStateeuL9pac = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(androidx.compose.ui.graphics.Color.m3464boximpl(j2), composer, 0);
            composer.endReplaceableGroup();
        } else {
            composer.startReplaceableGroup(379022258);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "905@42421L134");
            stateM165animateColorAsStateeuL9pac = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(j2, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
            composer.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateM165animateColorAsStateeuL9pac;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> dayContainerColor$material3_release(boolean z, boolean z2, boolean z3, androidx.compose.runtime.Composer composer, int i) {
        long jM3509getTransparent0d7_KjU;
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateRememberUpdatedState;
        composer.startReplaceableGroup(-1240482658);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(dayContainerColor)P(2,1):DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1240482658, i, -1, "androidx.compose.material3.DatePickerColors.dayContainerColor (DatePicker.kt:924)");
        }
        if (z) {
            jM3509getTransparent0d7_KjU = z2 ? this.selectedDayContainerColor : this.disabledSelectedDayContainerColor;
        } else {
            jM3509getTransparent0d7_KjU = androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU();
        }
        long j = jM3509getTransparent0d7_KjU;
        if (z3) {
            composer.startReplaceableGroup(1577421952);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "931@43245L134");
            stateRememberUpdatedState = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(j, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
            composer.endReplaceableGroup();
        } else {
            composer.startReplaceableGroup(1577422116);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "936@43409L28");
            stateRememberUpdatedState = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(androidx.compose.ui.graphics.Color.m3464boximpl(j), composer, 0);
            composer.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateRememberUpdatedState;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> yearContentColor$material3_release(boolean z, boolean z2, boolean z3, androidx.compose.runtime.Composer composer, int i) {
        long j;
        composer.startReplaceableGroup(874111097);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(yearContentColor)P(!1,2)961@44249L122:DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(874111097, i, -1, "androidx.compose.material3.DatePickerColors.yearContentColor (DatePicker.kt:952)");
        }
        if (z2 && z3) {
            j = this.selectedYearContentColor;
        } else if (z2 && !z3) {
            j = this.disabledSelectedYearContentColor;
        } else if (z) {
            j = this.currentYearContentColor;
        } else {
            j = z3 ? this.yearContentColor : this.disabledYearContentColor;
        }
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateM165animateColorAsStateeuL9pac = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(j, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateM165animateColorAsStateeuL9pac;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> yearContainerColor$material3_release(boolean z, boolean z2, androidx.compose.runtime.Composer composer, int i) {
        long jM3509getTransparent0d7_KjU;
        composer.startReplaceableGroup(-1306331107);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(yearContainerColor)P(1)980@44908L122:DatePicker.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1306331107, i, -1, "androidx.compose.material3.DatePickerColors.yearContainerColor (DatePicker.kt:974)");
        }
        if (z) {
            jM3509getTransparent0d7_KjU = z2 ? this.selectedYearContainerColor : this.disabledSelectedYearContainerColor;
        } else {
            jM3509getTransparent0d7_KjU = androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU();
        }
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateM165animateColorAsStateeuL9pac = androidx.compose.animation.SingleValueAnimationKt.m165animateColorAsStateeuL9pac(jM3509getTransparent0d7_KjU, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composer, 0, 12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateM165animateColorAsStateeuL9pac;
    }

    public boolean equals(java.lang.Object other) {
        if (!(other instanceof androidx.compose.material3.DatePickerColors)) {
            return false;
        }
        androidx.compose.material3.DatePickerColors datePickerColors = (androidx.compose.material3.DatePickerColors) other;
        return androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.containerColor, datePickerColors.containerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.titleContentColor, datePickerColors.titleContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.headlineContentColor, datePickerColors.headlineContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.weekdayContentColor, datePickerColors.weekdayContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.subheadContentColor, datePickerColors.subheadContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.yearContentColor, datePickerColors.yearContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledYearContentColor, datePickerColors.disabledYearContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.currentYearContentColor, datePickerColors.currentYearContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedYearContentColor, datePickerColors.selectedYearContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledSelectedYearContentColor, datePickerColors.disabledSelectedYearContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedYearContainerColor, datePickerColors.selectedYearContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledSelectedYearContainerColor, datePickerColors.disabledSelectedYearContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.dayContentColor, datePickerColors.dayContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledDayContentColor, datePickerColors.disabledDayContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedDayContentColor, datePickerColors.selectedDayContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledSelectedDayContentColor, datePickerColors.disabledSelectedDayContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.selectedDayContainerColor, datePickerColors.selectedDayContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.disabledSelectedDayContainerColor, datePickerColors.disabledSelectedDayContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.todayContentColor, datePickerColors.todayContentColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.todayDateBorderColor, datePickerColors.todayDateBorderColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.dayInSelectionRangeContainerColor, datePickerColors.dayInSelectionRangeContainerColor) && androidx.compose.ui.graphics.Color.m3475equalsimpl0(this.dayInSelectionRangeContentColor, datePickerColors.dayInSelectionRangeContentColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.containerColor) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.titleContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.headlineContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.weekdayContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.subheadContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.yearContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledYearContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.currentYearContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedYearContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledSelectedYearContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedYearContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledSelectedYearContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.dayContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledDayContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedDayContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledSelectedDayContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.selectedDayContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.disabledSelectedDayContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.todayContentColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.todayDateBorderColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.dayInSelectionRangeContainerColor)) * 31) + androidx.compose.ui.graphics.Color.m3481hashCodeimpl(this.dayInSelectionRangeContentColor);
    }

    /* JADX INFO: renamed from: copy-tNwlRmA, reason: not valid java name */
    public final androidx.compose.material3.DatePickerColors m1513copytNwlRmA(long containerColor, long titleContentColor, long headlineContentColor, long weekdayContentColor, long subheadContentColor, long navigationContentColor, long yearContentColor, long disabledYearContentColor, long currentYearContentColor, long selectedYearContentColor, long disabledSelectedYearContentColor, long selectedYearContainerColor, long disabledSelectedYearContainerColor, long dayContentColor, long disabledDayContentColor, long selectedDayContentColor, long disabledSelectedDayContentColor, long selectedDayContainerColor, long disabledSelectedDayContainerColor, long todayContentColor, long todayDateBorderColor, long dayInSelectionRangeContainerColor, long dayInSelectionRangeContentColor, long dividerColor, androidx.compose.material3.TextFieldColors dateTextFieldColors) {
        return new androidx.compose.material3.DatePickerColors(containerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? containerColor : this.containerColor, titleContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? titleContentColor : this.titleContentColor, headlineContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? headlineContentColor : this.headlineContentColor, weekdayContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? weekdayContentColor : this.weekdayContentColor, subheadContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? subheadContentColor : this.subheadContentColor, navigationContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? navigationContentColor : this.navigationContentColor, yearContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? yearContentColor : this.yearContentColor, disabledYearContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledYearContentColor : this.disabledYearContentColor, currentYearContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? currentYearContentColor : this.currentYearContentColor, selectedYearContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedYearContentColor : this.selectedYearContentColor, disabledSelectedYearContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledSelectedYearContentColor : this.disabledSelectedYearContentColor, selectedYearContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedYearContainerColor : this.selectedYearContainerColor, disabledSelectedYearContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledSelectedYearContainerColor : this.disabledSelectedYearContainerColor, dayContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? dayContentColor : this.dayContentColor, disabledDayContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledDayContentColor : this.disabledDayContentColor, selectedDayContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedDayContentColor : this.selectedDayContentColor, disabledSelectedDayContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledSelectedDayContentColor : this.disabledSelectedDayContentColor, selectedDayContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? selectedDayContainerColor : this.selectedDayContainerColor, disabledSelectedDayContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? disabledSelectedDayContainerColor : this.disabledSelectedDayContainerColor, todayContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? todayContentColor : this.todayContentColor, todayDateBorderColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? todayDateBorderColor : this.todayDateBorderColor, dayInSelectionRangeContainerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? dayInSelectionRangeContainerColor : this.dayInSelectionRangeContainerColor, dayInSelectionRangeContentColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? dayInSelectionRangeContentColor : this.dayInSelectionRangeContentColor, dividerColor != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? dividerColor : this.dividerColor, takeOrElse$material3_release(dateTextFieldColors, new kotlin.jvm.functions.Function0<androidx.compose.material3.TextFieldColors>() { // from class: androidx.compose.material3.DatePickerColors$copy$25
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.material3.TextFieldColors invoke() {
                return this.this$0.getDateTextFieldColors();
            }
        }), null);
    }
}
