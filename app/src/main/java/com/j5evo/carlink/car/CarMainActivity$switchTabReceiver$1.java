package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/j5evo/carlink/car/CarMainActivity$switchTabReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarMainActivity$switchTabReceiver$1 extends android.content.BroadcastReceiver {
    final /* synthetic */ com.j5evo.carlink.car.CarMainActivity this$0;

    CarMainActivity$switchTabReceiver$1(com.j5evo.carlink.car.CarMainActivity carMainActivity) {
        this.this$0 = carMainActivity;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        java.lang.String stringExtra;
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent != null ? intent.getAction() : null, com.j5evo.carlink.utils.CarSettingsManager.ACTION_SETTINGS_UPDATED)) {
            android.util.Log.i("USER_PREFS_DUMP", "PREFS: " + this.this$0.getSharedPreferences("j5evo_carlink_prefs", 0).getAll());
            android.os.Handler handler = this.this$0.clockHandler;
            final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
            handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$switchTabReceiver$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.car.CarMainActivity$switchTabReceiver$1.onReceive$lambda$0(carMainActivity);
                }
            });
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.j5evo.carlink.ACTION_LICENSE_UPDATED")) {
            this.this$0.checkAccessLock();
            return;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.j5evo.carlink.ACTION_MEDIA_CONTROL")) {
            if (intent == null || (stringExtra = intent.getStringExtra("TARGET_ACTION")) == null) {
                return;
            }
            int iHashCode = stringExtra.hashCode();
            if (iHashCode == -1764771297) {
                if (stringExtra.equals("action_browser")) {
                    this.this$0.switchMode(com.j5evo.carlink.car.CarMainActivity.Mode.BROWSER);
                    return;
                }
                return;
            } else if (iHashCode == -974597570) {
                if (stringExtra.equals("action_cockpit")) {
                    this.this$0.switchMode(com.j5evo.carlink.car.CarMainActivity.Mode.HUB);
                    return;
                }
                return;
            } else {
                if (iHashCode == 1387510298 && stringExtra.equals("action_youtube")) {
                    this.this$0.switchMode(com.j5evo.carlink.car.CarMainActivity.Mode.YOUTUBE);
                    return;
                }
                return;
            }
        }
        java.lang.String stringExtra2 = intent.getStringExtra("COMMAND");
        if (stringExtra2 == null) {
            return;
        }
        switch (stringExtra2.hashCode()) {
            case -971121397:
                if (stringExtra2.equals("PLAY_PAUSE")) {
                    this.this$0.triggerPlayPause();
                    break;
                }
                break;
            case 2392819:
                if (stringExtra2.equals("NEXT")) {
                    this.this$0.triggerNext();
                }
                break;
            case 2458420:
                if (stringExtra2.equals("PLAY")) {
                    this.this$0.triggerPlay();
                    break;
                }
                break;
            case 2464307:
                if (stringExtra2.equals("PREV")) {
                    this.this$0.triggerPrev();
                    break;
                }
                break;
            case 75902422:
                if (stringExtra2.equals("PAUSE")) {
                    this.this$0.triggerPause();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.applyUserSettings();
        this$0.applyAppTheme();
    }
}
