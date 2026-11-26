package androidx.compose.material3;

/* JADX INFO: compiled from: TimePicker.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0000\u001a\u00020\u00018AX\u0080\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"defaultTimePickerLayoutType", "Landroidx/compose/material3/TimePickerLayoutType;", "getDefaultTimePickerLayoutType$annotations", "()V", "getDefaultTimePickerLayoutType", "(Landroidx/compose/runtime/Composer;I)I", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimePicker_androidKt {
    public static /* synthetic */ void getDefaultTimePickerLayoutType$annotations() {
    }

    public static final int getDefaultTimePickerLayoutType(androidx.compose.runtime.Composer composer, int i) {
        int iM2236getVerticalQJTpgSE;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, -1979410629, "C*25@985L7:TimePicker.android.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1979410629, i, -1, "androidx.compose.material3.<get-defaultTimePickerLayoutType> (TimePicker.android.kt:25)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localConfiguration);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        android.content.res.Configuration configuration = (android.content.res.Configuration) objConsume;
        if (configuration.screenHeightDp < configuration.screenWidthDp) {
            iM2236getVerticalQJTpgSE = androidx.compose.material3.TimePickerLayoutType.INSTANCE.m2235getHorizontalQJTpgSE();
        } else {
            iM2236getVerticalQJTpgSE = androidx.compose.material3.TimePickerLayoutType.INSTANCE.m2236getVerticalQJTpgSE();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return iM2236getVerticalQJTpgSE;
    }
}
