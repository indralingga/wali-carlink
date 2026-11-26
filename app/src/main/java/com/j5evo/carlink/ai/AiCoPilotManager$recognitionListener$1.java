package com.j5evo.carlink.ai;

/* JADX INFO: compiled from: AiCoPilotManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"}, d2 = {"com/j5evo/carlink/ai/AiCoPilotManager$recognitionListener$1", "Landroid/speech/RecognitionListener;", "onBeginningOfSpeech", "", "onBufferReceived", "buffer", "", "onEndOfSpeech", "onError", "error", "", "onEvent", "eventType", "params", "Landroid/os/Bundle;", "onPartialResults", "partialResults", "onReadyForSpeech", "onResults", "results", "onRmsChanged", "rmsdB", "", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AiCoPilotManager$recognitionListener$1 implements android.speech.RecognitionListener {
    final /* synthetic */ com.j5evo.carlink.ai.AiCoPilotManager this$0;

    @Override // android.speech.RecognitionListener
    public void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onBufferReceived(byte[] buffer) {
    }

    @Override // android.speech.RecognitionListener
    public void onEvent(int eventType, android.os.Bundle params) {
    }

    AiCoPilotManager$recognitionListener$1(com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager) {
        this.this$0 = aiCoPilotManager;
    }

    @Override // android.speech.RecognitionListener
    public void onReadyForSpeech(android.os.Bundle params) {
        this.this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.LISTENING);
    }

    @Override // android.speech.RecognitionListener
    public void onRmsChanged(final float rmsdB) {
        android.os.Handler handler = this.this$0.mainHandler;
        final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1.onRmsChanged$lambda$0(aiCoPilotManager, rmsdB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRmsChanged$lambda$0(com.j5evo.carlink.ai.AiCoPilotManager this$0, float f) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener = this$0.getListener();
        if (listener != null) {
            listener.onMicLevel(f);
        }
    }

    @Override // android.speech.RecognitionListener
    public void onEndOfSpeech() {
        this.this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.THINKING);
    }

    @Override // android.speech.RecognitionListener
    public void onError(int error) {
        java.lang.String str;
        if (error == 2) {
            str = "Kendala koneksi internet.";
        } else if (error == 3) {
            str = "Gangguan audio mikrofon.";
        } else if (error == 5) {
            str = "Klien suara menunggu masukan.";
        } else if (error == 6) {
            str = "Waktu bicara habis.";
        } else if (error != 7) {
            str = error != 9 ? "Belum ada suara terdeteksi (" + error + ")." : "Izin mikrofon belum aktif.";
        } else {
            str = "Suara tidak terdengar jelas.";
        }
        android.util.Log.w(this.this$0.TAG, "SpeechRecognizer onError: code=" + error + " -> " + str);
        if (!this.this$0.getIsLiveConversationMode() || (error != 7 && error != 6 && error != 5)) {
            this.this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener = this.this$0.getListener();
            if (listener != null) {
                listener.onError(str);
                return;
            }
            return;
        }
        this.this$0.consecutiveSilences++;
        if (this.this$0.consecutiveSilences < 3) {
            this.this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            android.os.Handler handler = this.this$0.mainHandler;
            final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = this.this$0;
            handler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1.onError$lambda$1(aiCoPilotManager);
                }
            }, 650L);
            return;
        }
        this.this$0.setLiveConversationMode(false);
        this.this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
        this.this$0.speak("Saya standby ya " + com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getOwnerName(this.this$0.context) + ", tap saya kapan saja kalau butuh sesuatu.", new com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1$onError$2(this.this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$1(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getIsLiveConversationMode() && this$0.getCurrentState() == com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE) {
            this$0.startListening();
        }
    }

    @Override // android.speech.RecognitionListener
    public void onResults(android.os.Bundle results) {
        this.this$0.consecutiveSilences = 0;
        java.util.ArrayList<java.lang.String> stringArrayList = results != null ? results.getStringArrayList("results_recognition") : null;
        java.util.ArrayList<java.lang.String> arrayList = stringArrayList;
        if (arrayList != null && !arrayList.isEmpty()) {
            java.lang.String str = stringArrayList.get(0);
            com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = this.this$0;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            aiCoPilotManager.processUserQuery(str);
            return;
        }
        if (this.this$0.getIsLiveConversationMode()) {
            android.os.Handler handler = this.this$0.mainHandler;
            final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager2 = this.this$0;
            handler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1.onResults$lambda$2(aiCoPilotManager2);
                }
            }, 500L);
        } else {
            this.this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener = this.this$0.getListener();
            if (listener != null) {
                listener.onError("Suara tidak terdeteksi.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResults$lambda$2(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getIsLiveConversationMode() && this$0.getCurrentState() == com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE) {
            this$0.startListening();
        }
    }

    @Override // android.speech.RecognitionListener
    public void onPartialResults(android.os.Bundle partialResults) {
        final java.util.ArrayList<java.lang.String> stringArrayList = partialResults != null ? partialResults.getStringArrayList("results_recognition") : null;
        java.util.ArrayList<java.lang.String> arrayList = stringArrayList;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        android.os.Handler handler = this.this$0.mainHandler;
        final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1.onPartialResults$lambda$3(aiCoPilotManager, stringArrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPartialResults$lambda$3(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.util.ArrayList arrayList) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener = this$0.getListener();
        if (listener != null) {
            java.lang.Object obj = arrayList.get(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            listener.onUserQuery((java.lang.String) obj);
        }
    }
}
