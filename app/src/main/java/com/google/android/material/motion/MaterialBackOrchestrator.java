package com.google.android.material.motion;

/* JADX INFO: loaded from: classes2.dex */
public final class MaterialBackOrchestrator {
    private final com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate backCallbackDelegate;
    private final com.google.android.material.motion.MaterialBackHandler backHandler;
    private final android.view.View view;

    private interface BackCallbackDelegate {
        void startListeningForBackCallbacks(com.google.android.material.motion.MaterialBackHandler materialBackHandler, android.view.View view, boolean z);

        void stopListeningForBackCallbacks(android.view.View view);
    }

    public boolean shouldListenForBackCallbacks() {
        return this.backCallbackDelegate != null;
    }

    public <T extends android.view.View & com.google.android.material.motion.MaterialBackHandler> MaterialBackOrchestrator(T t) {
        this(t, t);
    }

    public MaterialBackOrchestrator(com.google.android.material.motion.MaterialBackHandler materialBackHandler, android.view.View view) {
        this.backCallbackDelegate = createBackCallbackDelegate();
        this.backHandler = materialBackHandler;
        this.view = view;
    }

    public void startListeningForBackCallbacksWithPriorityOverlay() {
        startListeningForBackCallbacks(true);
    }

    public void startListeningForBackCallbacks() {
        startListeningForBackCallbacks(false);
    }

    private void startListeningForBackCallbacks(boolean z) {
        com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate backCallbackDelegate = this.backCallbackDelegate;
        if (backCallbackDelegate != null) {
            backCallbackDelegate.startListeningForBackCallbacks(this.backHandler, this.view, z);
        }
    }

    public void stopListeningForBackCallbacks() {
        com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate backCallbackDelegate = this.backCallbackDelegate;
        if (backCallbackDelegate != null) {
            backCallbackDelegate.stopListeningForBackCallbacks(this.view);
        }
    }

    private static com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate createBackCallbackDelegate() {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return new com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate();
        }
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return new com.google.android.material.motion.MaterialBackOrchestrator.Api33BackCallbackDelegate();
        }
        return null;
    }

    private static class Api34BackCallbackDelegate extends com.google.android.material.motion.MaterialBackOrchestrator.Api33BackCallbackDelegate {
        private Api34BackCallbackDelegate() {
            super();
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.Api33BackCallbackDelegate
        android.window.OnBackInvokedCallback createOnBackInvokedCallback(final com.google.android.material.motion.MaterialBackHandler materialBackHandler) {
            return new android.window.OnBackAnimationCallback() { // from class: com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate.1
                @Override // android.window.OnBackAnimationCallback
                public void onBackStarted(android.window.BackEvent backEvent) {
                    if (com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate.this.isListeningForBackCallbacks()) {
                        materialBackHandler.startBackProgress(new androidx.activity.BackEventCompat(backEvent));
                    }
                }

                @Override // android.window.OnBackAnimationCallback
                public void onBackProgressed(android.window.BackEvent backEvent) {
                    if (com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate.this.isListeningForBackCallbacks()) {
                        materialBackHandler.updateBackProgress(new androidx.activity.BackEventCompat(backEvent));
                    }
                }

                @Override // android.window.OnBackInvokedCallback
                public void onBackInvoked() {
                    materialBackHandler.handleBackInvoked();
                }

                @Override // android.window.OnBackAnimationCallback
                public void onBackCancelled() {
                    if (com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate.this.isListeningForBackCallbacks()) {
                        materialBackHandler.cancelBackProgress();
                    }
                }
            };
        }
    }

    private static class Api33BackCallbackDelegate implements com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate {
        private android.window.OnBackInvokedCallback onBackInvokedCallback;

        boolean isListeningForBackCallbacks() {
            return this.onBackInvokedCallback != null;
        }

        private Api33BackCallbackDelegate() {
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate
        public void startListeningForBackCallbacks(com.google.android.material.motion.MaterialBackHandler materialBackHandler, android.view.View view, boolean z) {
            android.window.OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.onBackInvokedCallback == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                android.window.OnBackInvokedCallback onBackInvokedCallbackCreateOnBackInvokedCallback = createOnBackInvokedCallback(materialBackHandler);
                this.onBackInvokedCallback = onBackInvokedCallbackCreateOnBackInvokedCallback;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z ? kotlin.time.DurationKt.NANOS_IN_MILLIS : 0, onBackInvokedCallbackCreateOnBackInvokedCallback);
            }
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.BackCallbackDelegate
        public void stopListeningForBackCallbacks(android.view.View view) {
            android.window.OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.onBackInvokedCallback);
            this.onBackInvokedCallback = null;
        }

        android.window.OnBackInvokedCallback createOnBackInvokedCallback(final com.google.android.material.motion.MaterialBackHandler materialBackHandler) {
            java.util.Objects.requireNonNull(materialBackHandler);
            return new android.window.OnBackInvokedCallback() { // from class: com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate$$ExternalSyntheticLambda0
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    materialBackHandler.handleBackInvoked();
                }
            };
        }
    }
}
