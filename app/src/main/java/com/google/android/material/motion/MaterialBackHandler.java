package com.google.android.material.motion;

/* JADX INFO: loaded from: classes2.dex */
public interface MaterialBackHandler {
    void cancelBackProgress();

    void handleBackInvoked();

    void startBackProgress(androidx.activity.BackEventCompat backEventCompat);

    void updateBackProgress(androidx.activity.BackEventCompat backEventCompat);
}
