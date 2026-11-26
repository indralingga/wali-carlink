package com.j5evo.carlink.ai;

/* JADX INFO: compiled from: AiCoPilotManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\"*\u0001)\b\u0007\u0018\u00002\u00020\u0001:\u0003XYZB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u00101\u001a\u00020&J\u0010\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u0006H\u0002J\u0006\u00104\u001a\u00020&J\u0010\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u000207H\u0002J\"\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0002J\u0018\u0010=\u001a\u0002072\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0006H\u0002J\b\u0010>\u001a\u00020.H\u0002J\u0010\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020\rH\u0016J \u0010A\u001a\u00020&2\u0006\u00106\u001a\u0002072\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002J \u0010C\u001a\u00020&2\u0006\u0010D\u001a\u0002092\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002J\u0006\u0010E\u001a\u00020&J\u000e\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\u0006J\u0018\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0002J\u0006\u0010J\u001a\u00020&J \u0010K\u001a\u00020&2\u0006\u0010:\u001a\u00020\u00062\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%J \u0010L\u001a\u00020&2\u0006\u0010M\u001a\u00020\u00062\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002J\u0006\u0010N\u001a\u00020&J\u0006\u0010O\u001a\u00020&J\u0006\u0010P\u001a\u00020&J\u0010\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020\u000fH\u0002J.\u0010S\u001a\u0002092\u0006\u0010T\u001a\u0002092\b\b\u0002\u0010U\u001a\u00020\r2\b\b\u0002\u0010V\u001a\u00020\r2\b\b\u0002\u0010W\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010*R \u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/j5evo/carlink/ai/AiCoPilotManager;", "Landroid/speech/tts/TextToSpeech$OnInitListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "TAG", "", "activeMediaPlayer", "Landroid/media/MediaPlayer;", "chatHistory", "", "Lcom/j5evo/carlink/ai/AiCoPilotManager$ChatMessage;", "consecutiveSilences", "", "<set-?>", "Lcom/j5evo/carlink/ai/AiCoPilotManager$State;", "currentState", "getCurrentState", "()Lcom/j5evo/carlink/ai/AiCoPilotManager$State;", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "isLiveConversationMode", "", "()Z", "setLiveConversationMode", "(Z)V", "isTtsReady", "listener", "Lcom/j5evo/carlink/ai/AiCoPilotManager$AiListener;", "getListener", "()Lcom/j5evo/carlink/ai/AiCoPilotManager$AiListener;", "setListener", "(Lcom/j5evo/carlink/ai/AiCoPilotManager$AiListener;)V", "mainHandler", "Landroid/os/Handler;", "pendingSpeechCallback", "Lkotlin/Function0;", "", "pendingSpeechText", "recognitionListener", "com/j5evo/carlink/ai/AiCoPilotManager$recognitionListener$1", "Lcom/j5evo/carlink/ai/AiCoPilotManager$recognitionListener$1;", "speechCompletionCallbacks", "Ljava/util/concurrent/ConcurrentHashMap;", "speechRecognizer", "Landroid/speech/SpeechRecognizer;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "applyConfiguredVoice", "cleanTextForSpeech", "raw", "destroy", "ensureWavFile", "file", "Ljava/io/File;", "fetchGeminiNeuralAudio", "", "text", "voiceName", "apiKey", "getCacheFile", "getOrCreateSpeechRecognizer", "onInit", androidx.core.app.NotificationCompat.CATEGORY_STATUS, "playAudioFile", "onDone", "playWavAudio", "wavBytes", "prewarmVoiceCache", "processUserQuery", "query", "queryGeminiApi", "prompt", "resetConversation", "speak", "speakViaSystemTts", "cleanSpeech", "startListening", "stopListening", "stopSpeaking", "updateState", "newState", "wrapPcmWithWavHeader", "rawPcmBytes", "sampleRate", "channels", "bitsPerSample", "AiListener", "ChatMessage", "State", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AiCoPilotManager implements android.speech.tts.TextToSpeech.OnInitListener {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private android.media.MediaPlayer activeMediaPlayer;
    private final java.util.List<com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage> chatHistory;
    private int consecutiveSilences;
    private final android.content.Context context;
    private com.j5evo.carlink.ai.AiCoPilotManager.State currentState;
    private final java.util.concurrent.ExecutorService executor;
    private boolean isLiveConversationMode;
    private boolean isTtsReady;
    private com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener;
    private final android.os.Handler mainHandler;
    private kotlin.jvm.functions.Function0<kotlin.Unit> pendingSpeechCallback;
    private java.lang.String pendingSpeechText;
    private final com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1 recognitionListener;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlin.jvm.functions.Function0<kotlin.Unit>> speechCompletionCallbacks;
    private android.speech.SpeechRecognizer speechRecognizer;
    private android.speech.tts.TextToSpeech textToSpeech;

    /* JADX INFO: compiled from: AiCoPilotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&¨\u0006\u0019"}, d2 = {"Lcom/j5evo/carlink/ai/AiCoPilotManager$AiListener;", "", "onAiResponse", "", "response", "", "onCommandCloseAi", "onCommandOpenBrowser", "onCommandOpenSettings", "onCommandOpenYoutube", "onCommandPauseMusic", "onCommandPlayMusic", "query", "onCommandResumeMusic", "onCommandShowSpklu", "onCommandWeather", "onError", "message", "onMicLevel", "rmsDb", "", "onStateChanged", "state", "Lcom/j5evo/carlink/ai/AiCoPilotManager$State;", "onUserQuery", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface AiListener {
        void onAiResponse(java.lang.String response);

        void onCommandCloseAi();

        void onCommandOpenBrowser();

        void onCommandOpenSettings();

        void onCommandOpenYoutube();

        void onCommandPauseMusic();

        void onCommandPlayMusic(java.lang.String query);

        void onCommandResumeMusic();

        void onCommandShowSpklu();

        void onCommandWeather();

        void onError(java.lang.String message);

        void onMicLevel(float rmsDb);

        void onStateChanged(com.j5evo.carlink.ai.AiCoPilotManager.State state);

        void onUserQuery(java.lang.String query);
    }

    /* JADX INFO: compiled from: AiCoPilotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/j5evo/carlink/ai/AiCoPilotManager$State;", "", "(Ljava/lang/String;I)V", "IDLE", "LISTENING", "THINKING", "SPEAKING", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum State {
        IDLE,
        LISTENING,
        THINKING,
        SPEAKING;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.j5evo.carlink.ai.AiCoPilotManager.State> getEntries() {
            return $ENTRIES;
        }
    }

    public final com.j5evo.carlink.ai.AiCoPilotManager.State getCurrentState() {
        return this.currentState;
    }

    public final com.j5evo.carlink.ai.AiCoPilotManager.AiListener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: isLiveConversationMode, reason: from getter */
    public final boolean getIsLiveConversationMode() {
        return this.isLiveConversationMode;
    }

    public final void setListener(com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener) {
        this.listener = aiListener;
    }

    public final void setLiveConversationMode(boolean z) {
        this.isLiveConversationMode = z;
    }

    public AiCoPilotManager(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "AiCoPilotManager";
        this.chatHistory = new java.util.ArrayList();
        this.speechCompletionCallbacks = new java.util.concurrent.ConcurrentHashMap<>();
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.executor = java.util.concurrent.Executors.newSingleThreadExecutor();
        this.currentState = com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE;
        this.textToSpeech = new android.speech.tts.TextToSpeech(context.getApplicationContext(), this, "com.google.android.tts");
        prewarmVoiceCache();
        this.recognitionListener = new com.j5evo.carlink.ai.AiCoPilotManager$recognitionListener$1(this);
    }

    /* JADX INFO: compiled from: AiCoPilotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/j5evo/carlink/ai/AiCoPilotManager$ChatMessage;", "", "role", "", "text", "(Ljava/lang/String;Ljava/lang/String;)V", "getRole", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ChatMessage {
        public static final int $stable = 0;
        private final java.lang.String role;
        private final java.lang.String text;

        public static /* synthetic */ com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage copy$default(com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage chatMessage, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = chatMessage.role;
            }
            if ((i & 2) != 0) {
                str2 = chatMessage.text;
            }
            return chatMessage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getText() {
            return this.text;
        }

        public final com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage copy(java.lang.String role, java.lang.String text) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(role, "role");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            return new com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage(role, text);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage)) {
                return false;
            }
            com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage chatMessage = (com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.role, chatMessage.role) && kotlin.jvm.internal.Intrinsics.areEqual(this.text, chatMessage.text);
        }

        public final java.lang.String getRole() {
            return this.role;
        }

        public final java.lang.String getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.role.hashCode() * 31) + this.text.hashCode();
        }

        public java.lang.String toString() {
            return "ChatMessage(role=" + this.role + ", text=" + this.text + ")";
        }

        public ChatMessage(java.lang.String role, java.lang.String text) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(role, "role");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
            this.role = role;
            this.text = text;
        }
    }

    public final void resetConversation() {
        this.chatHistory.clear();
        this.consecutiveSilences = 0;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int status) {
        android.speech.tts.TextToSpeech textToSpeech;
        if (status == 0) {
            android.speech.tts.TextToSpeech textToSpeech2 = this.textToSpeech;
            java.lang.Integer numValueOf = textToSpeech2 != null ? java.lang.Integer.valueOf(textToSpeech2.setLanguage(new java.util.Locale("id", "ID"))) : null;
            if (((numValueOf != null && numValueOf.intValue() == -1) || (numValueOf != null && numValueOf.intValue() == -2)) && (textToSpeech = this.textToSpeech) != null) {
                textToSpeech.setLanguage(java.util.Locale.getDefault());
            }
            android.speech.tts.TextToSpeech textToSpeech3 = this.textToSpeech;
            if (textToSpeech3 != null) {
                textToSpeech3.setPitch(1.0f);
            }
            android.speech.tts.TextToSpeech textToSpeech4 = this.textToSpeech;
            if (textToSpeech4 != null) {
                textToSpeech4.setSpeechRate(1.0f);
            }
            android.speech.tts.TextToSpeech textToSpeech5 = this.textToSpeech;
            if (textToSpeech5 != null) {
                textToSpeech5.setOnUtteranceProgressListener(new com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass1());
            }
            this.isTtsReady = true;
            android.util.Log.d(this.TAG, "TextToSpeech initialized successfully!");
            applyConfiguredVoice();
            java.lang.String str = this.pendingSpeechText;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.pendingSpeechCallback;
            java.lang.String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            this.pendingSpeechText = null;
            this.pendingSpeechCallback = null;
            speak(str, function0);
            return;
        }
        android.util.Log.e(this.TAG, "TextToSpeech initialization failed with status " + status);
    }

    /* JADX INFO: renamed from: com.j5evo.carlink.ai.AiCoPilotManager$onInit$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiCoPilotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/j5evo/carlink/ai/AiCoPilotManager$onInit$1", "Landroid/speech/tts/UtteranceProgressListener;", "onDone", "", "utteranceId", "", "onError", "onStart", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends android.speech.tts.UtteranceProgressListener {
        AnonymousClass1() {
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onStart(java.lang.String utteranceId) {
            com.j5evo.carlink.ai.AiCoPilotManager.this.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.SPEAKING);
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onDone(java.lang.String utteranceId) {
            com.j5evo.carlink.ai.AiCoPilotManager.this.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            final kotlin.jvm.functions.Function0 function0 = utteranceId != null ? (kotlin.jvm.functions.Function0) com.j5evo.carlink.ai.AiCoPilotManager.this.speechCompletionCallbacks.remove(utteranceId) : null;
            if (function0 != null) {
                android.os.Handler handler = com.j5evo.carlink.ai.AiCoPilotManager.this.mainHandler;
                final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = com.j5evo.carlink.ai.AiCoPilotManager.this;
                handler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$onInit$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass1.onDone$lambda$1(aiCoPilotManager, function0);
                    }
                }, 350L);
            } else if (com.j5evo.carlink.ai.AiCoPilotManager.this.getIsLiveConversationMode()) {
                android.os.Handler handler2 = com.j5evo.carlink.ai.AiCoPilotManager.this.mainHandler;
                final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager2 = com.j5evo.carlink.ai.AiCoPilotManager.this;
                handler2.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$onInit$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass1.onDone$lambda$2(aiCoPilotManager2);
                    }
                }, 400L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDone$lambda$1(com.j5evo.carlink.ai.AiCoPilotManager this$0, kotlin.jvm.functions.Function0 function0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.getIsLiveConversationMode()) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDone$lambda$2(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.getIsLiveConversationMode() && this$0.getCurrentState() == com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE) {
                this$0.startListening();
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(java.lang.String utteranceId) {
            com.j5evo.carlink.ai.AiCoPilotManager.this.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            final kotlin.jvm.functions.Function0 function0 = utteranceId != null ? (kotlin.jvm.functions.Function0) com.j5evo.carlink.ai.AiCoPilotManager.this.speechCompletionCallbacks.remove(utteranceId) : null;
            if (function0 != null) {
                com.j5evo.carlink.ai.AiCoPilotManager.this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$onInit$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        }
    }

    public final void applyConfiguredVoice() {
        if (!this.isTtsReady || this.textToSpeech == null) {
            return;
        }
        final java.lang.String aiVoiceGender = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getAiVoiceGender(this.context);
        try {
            android.speech.tts.TextToSpeech textToSpeech = this.textToSpeech;
            java.util.Set<android.speech.tts.Voice> voices = textToSpeech != null ? textToSpeech.getVoices() : null;
            java.util.Set<android.speech.tts.Voice> set = voices;
            if (set != null && !set.isEmpty()) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (java.lang.Object obj : voices) {
                    android.speech.tts.Voice voice = (android.speech.tts.Voice) obj;
                    if (!kotlin.text.StringsKt.equals(voice.getLocale().getLanguage(), "id", true)) {
                        java.lang.String string = voice.getLocale().toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (kotlin.text.StringsKt.contains((java.lang.CharSequence) string, (java.lang.CharSequence) "id", true)) {
                        }
                    }
                    arrayList.add(obj);
                }
                java.util.ArrayList arrayList2 = arrayList;
                java.util.ArrayList arrayList3 = new java.util.ArrayList();
                for (java.lang.Object obj2 : arrayList2) {
                    java.lang.String name = ((android.speech.tts.Voice) obj2).getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    java.util.Locale ROOT = java.util.Locale.ROOT;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    java.lang.String lowerCase = name.toLowerCase(ROOT);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    boolean z = kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "idd", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "ide", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "male", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "#male", false, 2, (java.lang.Object) null);
                    boolean z2 = kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "dfz", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "idc", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "female", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) lowerCase, (java.lang.CharSequence) "#female", false, 2, (java.lang.Object) null);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(aiVoiceGender, "MALE")) {
                        z = z2;
                    }
                    if (z) {
                        arrayList3.add(obj2);
                    }
                }
                final java.util.Comparator comparator = new java.util.Comparator() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$applyConfiguredVoice$$inlined$compareByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        java.lang.Boolean boolValueOf;
                        java.lang.Boolean boolValueOf2;
                        android.speech.tts.Voice voice2 = (android.speech.tts.Voice) t2;
                        if (kotlin.jvm.internal.Intrinsics.areEqual(aiVoiceGender, "FEMALE")) {
                            java.lang.String name2 = voice2.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            boolValueOf = java.lang.Boolean.valueOf(kotlin.text.StringsKt.contains((java.lang.CharSequence) name2, (java.lang.CharSequence) "dfz", true));
                        } else {
                            java.lang.String name3 = voice2.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            boolValueOf = java.lang.Boolean.valueOf(kotlin.text.StringsKt.contains((java.lang.CharSequence) name3, (java.lang.CharSequence) "idd", true));
                        }
                        android.speech.tts.Voice voice3 = (android.speech.tts.Voice) t;
                        if (kotlin.jvm.internal.Intrinsics.areEqual(aiVoiceGender, "FEMALE")) {
                            java.lang.String name4 = voice3.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                            boolValueOf2 = java.lang.Boolean.valueOf(kotlin.text.StringsKt.contains((java.lang.CharSequence) name4, (java.lang.CharSequence) "dfz", true));
                        } else {
                            java.lang.String name5 = voice3.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                            boolValueOf2 = java.lang.Boolean.valueOf(kotlin.text.StringsKt.contains((java.lang.CharSequence) name5, (java.lang.CharSequence) "idd", true));
                        }
                        return kotlin.comparisons.ComparisonsKt.compareValues(boolValueOf, boolValueOf2);
                    }
                };
                final java.util.Comparator comparator2 = new java.util.Comparator() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$applyConfiguredVoice$$inlined$thenByDescending$1
                    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        boolean z3;
                        int iCompare = comparator.compare(t, t2);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        android.speech.tts.Voice voice2 = (android.speech.tts.Voice) t2;
                        java.lang.String name2 = voice2.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        boolean z4 = true;
                        if (kotlin.text.StringsKt.contains((java.lang.CharSequence) name2, (java.lang.CharSequence) "network", true)) {
                            z3 = true;
                        } else {
                            java.lang.String name3 = voice2.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (kotlin.text.StringsKt.contains((java.lang.CharSequence) name3, (java.lang.CharSequence) "neural", true)) {
                                z3 = true;
                            } else {
                                java.lang.String name4 = voice2.getName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                if (kotlin.text.StringsKt.contains((java.lang.CharSequence) name4, (java.lang.CharSequence) "wavenet", true)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        }
                        java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(z3);
                        android.speech.tts.Voice voice3 = (android.speech.tts.Voice) t;
                        java.lang.String name5 = voice3.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                        if (!kotlin.text.StringsKt.contains((java.lang.CharSequence) name5, (java.lang.CharSequence) "network", true)) {
                            java.lang.String name6 = voice3.getName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                            if (!kotlin.text.StringsKt.contains((java.lang.CharSequence) name6, (java.lang.CharSequence) "neural", true)) {
                                java.lang.String name7 = voice3.getName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name7, "getName(...)");
                                if (!kotlin.text.StringsKt.contains((java.lang.CharSequence) name7, (java.lang.CharSequence) "wavenet", true)) {
                                    z4 = false;
                                }
                            }
                        }
                        return kotlin.comparisons.ComparisonsKt.compareValues(boolValueOf, java.lang.Boolean.valueOf(z4));
                    }
                };
                android.speech.tts.Voice voice2 = (android.speech.tts.Voice) kotlin.collections.CollectionsKt.firstOrNull(kotlin.collections.CollectionsKt.sortedWith(arrayList3, new java.util.Comparator() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$applyConfiguredVoice$$inlined$thenByDescending$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator2.compare(t, t2);
                        return iCompare != 0 ? iCompare : kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(((android.speech.tts.Voice) t2).getQuality()), java.lang.Integer.valueOf(((android.speech.tts.Voice) t).getQuality()));
                    }
                }));
                if (voice2 == null) {
                    voice2 = (android.speech.tts.Voice) kotlin.collections.CollectionsKt.firstOrNull((java.util.List) arrayList2);
                }
                if (voice2 != null) {
                    android.speech.tts.TextToSpeech textToSpeech2 = this.textToSpeech;
                    if (textToSpeech2 != null) {
                        textToSpeech2.setVoice(voice2);
                    }
                    android.util.Log.d(this.TAG, "Applied natural TTS voice (" + aiVoiceGender + "): " + voice2.getName());
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(aiVoiceGender, "FEMALE")) {
                    android.speech.tts.TextToSpeech textToSpeech3 = this.textToSpeech;
                    if (textToSpeech3 != null) {
                        textToSpeech3.setPitch(1.18f);
                    }
                    android.speech.tts.TextToSpeech textToSpeech4 = this.textToSpeech;
                    if (textToSpeech4 != null) {
                        textToSpeech4.setSpeechRate(1.08f);
                        return;
                    }
                    return;
                }
                android.speech.tts.TextToSpeech textToSpeech5 = this.textToSpeech;
                if (textToSpeech5 != null) {
                    textToSpeech5.setPitch(1.06f);
                }
                android.speech.tts.TextToSpeech textToSpeech6 = this.textToSpeech;
                if (textToSpeech6 != null) {
                    textToSpeech6.setSpeechRate(1.06f);
                }
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Could not set natural voice: " + e.getMessage());
        }
    }

    private final android.speech.SpeechRecognizer getOrCreateSpeechRecognizer() {
        android.speech.SpeechRecognizer speechRecognizerCreateSpeechRecognizer;
        android.speech.SpeechRecognizer speechRecognizer = this.speechRecognizer;
        if (speechRecognizer != null) {
            return speechRecognizer;
        }
        android.content.ComponentName componentName = new android.content.ComponentName("com.google.android.tts", "com.google.android.apps.speech.tts.googletts.service.GoogleTTSRecognitionService");
        try {
            android.util.Log.d(this.TAG, "Creating SpeechRecognizer with GoogleTTSRecognitionService component...");
            speechRecognizerCreateSpeechRecognizer = android.speech.SpeechRecognizer.createSpeechRecognizer(this.context.getApplicationContext(), componentName);
        } catch (java.lang.Exception e) {
            android.util.Log.w(this.TAG, "Fallback createSpeechRecognizer: " + e.getMessage());
            try {
                speechRecognizerCreateSpeechRecognizer = android.speech.SpeechRecognizer.createSpeechRecognizer(this.context.getApplicationContext());
            } catch (java.lang.Exception unused) {
                speechRecognizerCreateSpeechRecognizer = android.speech.SpeechRecognizer.createSpeechRecognizer(this.context);
            }
        }
        speechRecognizerCreateSpeechRecognizer.setRecognitionListener(this.recognitionListener);
        this.speechRecognizer = speechRecognizerCreateSpeechRecognizer;
        kotlin.jvm.internal.Intrinsics.checkNotNull(speechRecognizerCreateSpeechRecognizer);
        return speechRecognizerCreateSpeechRecognizer;
    }

    public final void startListening() {
        if (!this.isLiveConversationMode) {
            android.util.Log.d(this.TAG, "startListening ignored: isLiveConversationMode is false");
            updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            return;
        }
        if (this.currentState == com.j5evo.carlink.ai.AiCoPilotManager.State.SPEAKING) {
            stopSpeaking();
        }
        boolean z = android.speech.SpeechRecognizer.isRecognitionAvailable(this.context) || android.speech.SpeechRecognizer.isRecognitionAvailable(this.context.getApplicationContext());
        android.util.Log.d(this.TAG, "startListening: isRecognitionAvailable = " + z);
        if (!z) {
            updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this.listener;
            if (aiListener != null) {
                aiListener.onError("Voice recognition tidak tersedia di perangkat ini. Anda bisa gunakan tombol cepat / ketik di bawah.");
                return;
            }
            return;
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.startListening$lambda$7(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startListening$lambda$7(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            android.speech.SpeechRecognizer orCreateSpeechRecognizer = this$0.getOrCreateSpeechRecognizer();
            try {
                orCreateSpeechRecognizer.cancel();
            } catch (java.lang.Exception unused) {
            }
            android.content.Intent intent = new android.content.Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", "id-ID");
            intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", "id-ID");
            intent.putExtra("android.speech.extra.ONLY_RETURN_LANGUAGE_PREFERENCE", "id-ID");
            intent.putExtra("android.speech.extra.EXTRA_ADDITIONAL_LANGUAGES", new java.lang.String[]{"id-ID", "in-ID"});
            intent.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 500L);
            intent.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", 700L);
            intent.putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", 700L);
            intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
            intent.putExtra("android.speech.extra.MAX_RESULTS", 1);
            orCreateSpeechRecognizer.startListening(intent);
            this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.LISTENING);
            android.util.Log.d(this$0.TAG, "SpeechRecognizer started listening with snappy silence threshold (700ms)...");
        } catch (java.lang.Exception e) {
            android.util.Log.e(this$0.TAG, "Error starting SpeechRecognizer: " + e.getMessage(), e);
            this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
            if (aiListener != null) {
                aiListener.onError("Gagal memulai mic (" + e.getMessage() + "). Gunakan tombol di bawah.");
            }
        }
    }

    public final void stopListening() {
        this.isLiveConversationMode = false;
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.stopListening$lambda$8(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopListening$lambda$8(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            android.speech.SpeechRecognizer speechRecognizer = this$0.speechRecognizer;
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
            }
            android.speech.SpeechRecognizer speechRecognizer2 = this$0.speechRecognizer;
            if (speechRecognizer2 != null) {
                speechRecognizer2.stopListening();
            }
        } catch (java.lang.Exception unused) {
        }
        if (this$0.currentState == com.j5evo.carlink.ai.AiCoPilotManager.State.LISTENING) {
            this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
        }
    }

    public final void stopSpeaking() {
        this.speechCompletionCallbacks.clear();
        this.pendingSpeechText = null;
        this.pendingSpeechCallback = null;
        try {
            android.media.MediaPlayer mediaPlayer = this.activeMediaPlayer;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
            this.activeMediaPlayer = null;
        } catch (java.lang.Exception unused) {
        }
        if (this.isTtsReady) {
            try {
                android.speech.tts.TextToSpeech textToSpeech = this.textToSpeech;
                if (textToSpeech != null) {
                    textToSpeech.stop();
                }
            } catch (java.lang.Exception unused2) {
            }
        }
        if (this.currentState == com.j5evo.carlink.ai.AiCoPilotManager.State.SPEAKING) {
            updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateState(final com.j5evo.carlink.ai.AiCoPilotManager.State newState) {
        this.currentState = newState;
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.updateState$lambda$10(this.f$0, newState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateState$lambda$10(com.j5evo.carlink.ai.AiCoPilotManager this$0, com.j5evo.carlink.ai.AiCoPilotManager.State newState) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newState, "$newState");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onStateChanged(newState);
        }
    }

    public final void processUserQuery(java.lang.String query) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        final java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) query).toString();
        if (string.length() == 0) {
            updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            return;
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$11(this.f$0, string);
            }
        });
        java.lang.String ownerName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getOwnerName(this.context);
        java.lang.String carName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getCarName(this.context);
        java.util.Locale ROOT = java.util.Locale.ROOT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        java.lang.String lowerCase = string.toLowerCase(ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.util.List<java.lang.String> listListOf = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.String[]{"selesai", "tutup", "cukup", "stop", "sudah", "kembali", "keluar", "makasih", "terima kasih", "dadah", "goodbye"});
        if (!(listListOf instanceof java.util.Collection) || !listListOf.isEmpty()) {
            for (java.lang.String str : listListOf) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, str) || kotlin.text.StringsKt.startsWith$default(lowerCase, str + " ", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.endsWith$default(lowerCase, " " + str, false, 2, (java.lang.Object) null)) {
                    this.isLiveConversationMode = false;
                    final java.lang.String str2 = "Siap " + ownerName + ", sampai jumpa lagi!";
                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$13(this.f$0, str2);
                        }
                    });
                    speak(str2, new com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass4());
                    return;
                }
            }
        }
        for (java.lang.String str3 : kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.String[]{"putar lagu ", "play lagu ", "putar musik ", "play musik ", "putar ", "play "})) {
            if (kotlin.text.StringsKt.startsWith$default(lowerCase, str3, false, 2, (java.lang.Object) null) && lowerCase.length() > str3.length()) {
                java.lang.String strSubstring = string.substring(str3.length());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                final java.lang.String string2 = kotlin.text.StringsKt.trim((java.lang.CharSequence) strSubstring).toString();
                final java.lang.String str4 = "Siap " + ownerName + "! Memutarkan lagu " + string2 + " di YouTube.";
                this.isLiveConversationMode = false;
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$14(this.f$0, string2, str4);
                    }
                });
                speak(str4, new com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass6());
                return;
            }
        }
        java.lang.String str5 = lowerCase;
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "jeda", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "pause", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "stop musik", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "berhenti", false, 2, (java.lang.Object) null)) {
            final java.lang.String str6 = "Musik dijeda, " + ownerName + ".";
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$15(this.f$0, str6);
                }
            });
            speak$default(this, str6, null, 2, null);
            return;
        }
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "lanjut", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "resume", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "play lagi", false, 2, (java.lang.Object) null)) {
            final java.lang.String str7 = "Melanjutkan musik, " + ownerName + ".";
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$16(this.f$0, str7);
                }
            });
            speak$default(this, str7, null, 2, null);
            return;
        }
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "spklu", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "charging", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "cas mobil", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "ngecas", false, 2, (java.lang.Object) null)) {
            final java.lang.String str8 = "Siap " + ownerName + ", membuka daftar charging station SPKLU terdekat untuk Anda.";
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$17(this.f$0, str8);
                }
            });
            speak$default(this, str8, null, 2, null);
            return;
        }
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "cuaca", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "hujan", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "panas hari ini", false, 2, (java.lang.Object) null)) {
            final java.lang.String str9 = "Menampilkan informasi cuaca di dashboard, " + ownerName + ".";
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$18(this.f$0, str9);
                }
            });
            speak$default(this, str9, null, 2, null);
            return;
        }
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "buka youtube", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "youtube", false, 2, (java.lang.Object) null)) {
            final java.lang.String str10 = "Membuka YouTube Player.";
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$19(this.f$0, str10);
                }
            });
            speak$default(this, "Membuka YouTube Player.", null, 2, null);
            return;
        }
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "buka browser", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "browser", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "web", false, 2, (java.lang.Object) null)) {
            final java.lang.String str11 = "Membuka browser internet.";
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$20(this.f$0, str11);
                }
            });
            speak$default(this, "Membuka browser internet.", null, 2, null);
        } else {
            if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "pengaturan", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "setting", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str5, (java.lang.CharSequence) "config", false, 2, (java.lang.Object) null)) {
                final java.lang.String str12 = "Membuka menu pengaturan dashboard.";
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$21(this.f$0, str12);
                    }
                });
                speak$default(this, "Membuka menu pengaturan dashboard.", null, 2, null);
                return;
            }
            final java.lang.String strRemoveSurrounding = kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.trim((java.lang.CharSequence) com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getGeminiApiKey(this.context)).toString(), (java.lang.CharSequence) "\"", (java.lang.CharSequence) "\""), (java.lang.CharSequence) "'", (java.lang.CharSequence) "'");
            if (strRemoveSurrounding.length() == 0) {
                final java.lang.String str13 = "Halo " + ownerName + "! " + carName + " AI Co-Pilot siap menemani. Masukkan Gemini API Key di menu Pengaturan ya biar kita bisa ngobrol bebas!";
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda27
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$22(this.f$0, str13);
                    }
                });
                speak$default(this, str13, null, 2, null);
                return;
            }
            this.executor.execute(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws org.json.JSONException {
                    com.j5evo.carlink.ai.AiCoPilotManager.processUserQuery$lambda$23(this.f$0, string, strRemoveSurrounding);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$11(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String cleanQuery) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanQuery, "$cleanQuery");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onUserQuery(cleanQuery);
        }
        this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.THINKING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$13(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onAiResponse(reply);
        }
    }

    /* JADX INFO: renamed from: com.j5evo.carlink.ai.AiCoPilotManager$processUserQuery$4, reason: invalid class name */
    /* JADX INFO: compiled from: AiCoPilotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    static final class AnonymousClass4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0<kotlin.Unit> {
        AnonymousClass4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
            invoke2();
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            android.os.Handler handler = com.j5evo.carlink.ai.AiCoPilotManager.this.mainHandler;
            final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = com.j5evo.carlink.ai.AiCoPilotManager.this;
            handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$processUserQuery$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass4.invoke$lambda$0(aiCoPilotManager);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
            com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener = this$0.getListener();
            if (listener != null) {
                listener.onCommandCloseAi();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$14(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String songName, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(songName, "$songName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandPlayMusic(songName);
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: renamed from: com.j5evo.carlink.ai.AiCoPilotManager$processUserQuery$6, reason: invalid class name */
    /* JADX INFO: compiled from: AiCoPilotManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    static final class AnonymousClass6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0<kotlin.Unit> {
        AnonymousClass6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
            invoke2();
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            android.os.Handler handler = com.j5evo.carlink.ai.AiCoPilotManager.this.mainHandler;
            final com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager = com.j5evo.carlink.ai.AiCoPilotManager.this;
            handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$processUserQuery$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.AnonymousClass6.invoke$lambda$0(aiCoPilotManager);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
            com.j5evo.carlink.ai.AiCoPilotManager.AiListener listener = this$0.getListener();
            if (listener != null) {
                listener.onCommandCloseAi();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$15(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandPauseMusic();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$16(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandResumeMusic();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$17(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandShowSpklu();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$18(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandWeather();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$19(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandOpenYoutube();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$20(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandOpenBrowser();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$21(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onCommandOpenSettings();
        }
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener2 = this$0.listener;
        if (aiListener2 != null) {
            aiListener2.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$22(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String reply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reply, "$reply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onAiResponse(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processUserQuery$lambda$23(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String cleanQuery, java.lang.String apiKey) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanQuery, "$cleanQuery");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apiKey, "$apiKey");
        this$0.queryGeminiApi(cleanQuery, apiKey);
    }

    private final void queryGeminiApi(java.lang.String prompt, java.lang.String apiKey) throws org.json.JSONException {
        int i;
        final java.lang.String str;
        java.lang.String string;
        org.json.JSONObject jSONObjectOptJSONObject;
        java.lang.String strOptString;
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.String[]{"gemini-3.5-flash-lite", "gemini-3.8-flash", "gemini-flash-latest", "gemini-3.1-flash-lite"});
        java.lang.String ownerName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getOwnerName(this.context);
        java.lang.String carName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getCarName(this.context);
        java.lang.String str2 = "Kamu adalah " + carName + ", asisten AI sekaligus sahabat akrab bagi " + ownerName + " di mobil " + carName + ". Karaktermu asik, hangat, ramah, dan pintar layaknya teman dekat yang duduk di sampingnya saat menyetir. Gaya bicaramu mengalir luwes, santai, dan kasual sehari-hari (boleh pakai kata seperti 'Wah', 'Nah', 'Yuk', 'Gini', 'Bisa banget', 'Gass'). HINDARI gaya bahasa kaku, formal, atau berlagak seperti robot/customer service. Jawabanmu harus singkat dan to the point (cukup 1 sampai 2 kalimat pendek yang enak didengar telinga). PENTING: DILARANG menggunakan tanda format apapun seperti tanda bintang (*) atau pagar (#) karena jawabanmu akan dibacakan langsung lewat suara.";
        synchronized (this.chatHistory) {
            this.chatHistory.add(new com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage("user", prompt));
            if (this.chatHistory.size() > 20) {
                this.chatHistory.remove(0);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        synchronized (this.chatHistory) {
            for (com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage chatMessage : kotlin.collections.CollectionsKt.takeLast(this.chatHistory, 10)) {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put("role", chatMessage.getRole());
                org.json.JSONArray jSONArray2 = new org.json.JSONArray();
                jSONArray2.put(new org.json.JSONObject().put("text", chatMessage.getText()));
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                jSONObject.put("parts", jSONArray2);
                jSONArray.put(jSONObject);
            }
            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
        }
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        org.json.JSONObject jSONObject3 = new org.json.JSONObject();
        org.json.JSONArray jSONArray3 = new org.json.JSONArray();
        jSONArray3.put(new org.json.JSONObject().put("text", str2));
        kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
        jSONObject3.put("parts", jSONArray3);
        kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
        jSONObject2.put("systemInstruction", jSONObject3);
        jSONObject2.put("contents", jSONArray);
        org.json.JSONObject jSONObject4 = new org.json.JSONObject();
        jSONObject4.put("temperature", 0.7d);
        jSONObject4.put("maxOutputTokens", 350);
        kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
        jSONObject2.put("generationConfig", jSONObject4);
        java.lang.String string2 = jSONObject2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        java.util.Iterator it = listListOf.iterator();
        java.lang.String text = null;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i = 400;
                break;
            }
            java.lang.String str3 = (java.lang.String) it.next();
            try {
                try {
                    java.net.URLConnection uRLConnectionOpenConnection = new java.net.URL("https://generativelanguage.googleapis.com/v1beta/models/" + str3 + ":generateContent?key=" + apiKey).openConnection();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty(com.google.common.net.HttpHeaders.CONTENT_TYPE, "application/json; charset=UTF-8");
                    httpURLConnection.setConnectTimeout(7000);
                    httpURLConnection.setReadTimeout(12000);
                    httpURLConnection.setDoOutput(true);
                    java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
                    try {
                        java.io.OutputStreamWriter outputStreamWriter2 = outputStreamWriter;
                        outputStreamWriter2.write(string2);
                        outputStreamWriter2.flush();
                        kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(outputStreamWriter, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode == 200) {
                            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                            try {
                                java.lang.String text2 = kotlin.io.TextStreamsKt.readText(bufferedReader);
                                kotlin.io.CloseableKt.closeFinally(bufferedReader, null);
                                org.json.JSONArray jSONArrayOptJSONArray = new org.json.JSONObject(text2).optJSONArray("candidates");
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    org.json.JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.getJSONObject(0).optJSONObject("content");
                                    org.json.JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("parts") : null;
                                    if (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (strOptString = jSONObjectOptJSONObject.optString("text")) == null || (string = kotlin.text.StringsKt.trim((java.lang.CharSequence) strOptString).toString()) == null) {
                                        string = "Siap Bos, ada yang bisa dibantu lagi?";
                                    }
                                    final java.lang.String strCleanTextForSpeech = cleanTextForSpeech(string);
                                    synchronized (this.chatHistory) {
                                        this.chatHistory.add(new com.j5evo.carlink.ai.AiCoPilotManager.ChatMessage("model", strCleanTextForSpeech));
                                        if (this.chatHistory.size() > 20) {
                                            this.chatHistory.remove(0);
                                        }
                                        kotlin.Unit unit8 = kotlin.Unit.INSTANCE;
                                    }
                                    android.util.Log.d(this.TAG, "Gemini (" + str3 + ") success reply: " + strCleanTextForSpeech);
                                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda18
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.j5evo.carlink.ai.AiCoPilotManager.queryGeminiApi$lambda$35(this.f$0, strCleanTextForSpeech);
                                        }
                                    });
                                    speak$default(this, strCleanTextForSpeech, null, 2, null);
                                    return;
                                }
                            } catch (java.lang.Throwable th) {
                                try {
                                    throw th;
                                } catch (java.lang.Throwable th2) {
                                    kotlin.io.CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } else {
                            try {
                                java.io.InputStream errorStream = httpURLConnection.getErrorStream();
                                text = errorStream != null ? kotlin.io.TextStreamsKt.readText(new java.io.BufferedReader(new java.io.InputStreamReader(errorStream, "UTF-8"))) : null;
                                android.util.Log.w(this.TAG, "Gemini model " + str3 + " returned code " + responseCode + ": " + text);
                                if (responseCode != 404 && responseCode != 429 && responseCode != 503) {
                                    i = 400;
                                    if (responseCode == 400) {
                                        i2 = responseCode;
                                        break;
                                    }
                                }
                                i2 = responseCode;
                            } catch (java.lang.Exception e) {
                                e = e;
                                i2 = responseCode;
                                android.util.Log.w(this.TAG, "Exception querying Gemini model " + str3 + ": " + e.getMessage());
                            }
                        }
                    } catch (java.lang.Throwable th3) {
                        try {
                            throw th3;
                        } catch (java.lang.Throwable th4) {
                            kotlin.io.CloseableKt.closeFinally(outputStreamWriter, th3);
                            throw th4;
                        }
                    }
                } catch (java.lang.Exception e2) {
                    e = e2;
                    android.util.Log.w(this.TAG, "Exception querying Gemini model " + str3 + ": " + e.getMessage());
                }
            } catch (java.lang.Exception e3) {
                e = e3;
            }
        }
        if (i2 == i && text != null && kotlin.text.StringsKt.contains$default((java.lang.CharSequence) text, (java.lang.CharSequence) "API_KEY_INVALID", false, 2, (java.lang.Object) null)) {
            str = "API Key Gemini tidak valid. Cek kembali key di menu Pengaturan ya Bos.";
        } else if (i2 == 429) {
            str = "Batas kuota Gemini tercapai. Coba beberapa saat lagi ya Bos.";
        } else {
            str = i2 != 0 ? "Maaf Bos, ada kendala koneksi ke Gemini (" + i2 + ")." : "Koneksi terputus Bos, pastikan ada internet ya.";
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.queryGeminiApi$lambda$37(this.f$0, str);
            }
        });
        speak$default(this, str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryGeminiApi$lambda$35(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String cleanAiReply) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanAiReply, "$cleanAiReply");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onAiResponse(cleanAiReply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryGeminiApi$lambda$37(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String userErrMsg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userErrMsg, "$userErrMsg");
        com.j5evo.carlink.ai.AiCoPilotManager.AiListener aiListener = this$0.listener;
        if (aiListener != null) {
            aiListener.onAiResponse(userErrMsg);
        }
    }

    private final java.lang.String cleanTextForSpeech(java.lang.String raw) {
        return kotlin.text.StringsKt.trim((java.lang.CharSequence) new kotlin.text.Regex("\\s+").replace(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(new kotlin.text.Regex("^[\\*\\-]\\s+", kotlin.text.RegexOption.MULTILINE).replace(new kotlin.text.Regex("`{1,3}([^`]+)`{1,3}").replace(new kotlin.text.Regex("^#{1,6}\\s+", kotlin.text.RegexOption.MULTILINE).replace(new kotlin.text.Regex("_([^_]+)_").replace(new kotlin.text.Regex("__([^_]+)__").replace(new kotlin.text.Regex("\\*([^*]+)\\*").replace(new kotlin.text.Regex("\\*\\*([^*]+)\\*\\*").replace(raw, "$1"), "$1"), "$1"), "$1"), ""), "$1"), ""), androidx.webkit.ProxyConfig.MATCH_ALL_SCHEMES, "", false, 4, (java.lang.Object) null), "#", "", false, 4, (java.lang.Object) null), "~", "", false, 4, (java.lang.Object) null), "_", " ", false, 4, (java.lang.Object) null), " ")).toString();
    }

    private final java.io.File getCacheFile(java.lang.String text, java.lang.String voiceName) {
        java.lang.String strJoinToString$default;
        java.io.File file = new java.io.File(this.context.getCacheDir(), "gemini_voice_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
            byte[] bytes = (voiceName + ":" + kotlin.text.StringsKt.trim((java.lang.CharSequence) text).toString()).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDigest);
            strJoinToString$default = kotlin.collections.ArraysKt.joinToString$default(bArrDigest, (java.lang.CharSequence) "", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<java.lang.Byte, java.lang.CharSequence>() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$getCacheFile$hash$1
                public final java.lang.CharSequence invoke(byte b) {
                    java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b)}, 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.CharSequence invoke(java.lang.Byte b) {
                    return invoke(b.byteValue());
                }
            }, 30, (java.lang.Object) null);
        } catch (java.lang.Exception unused) {
            strJoinToString$default = voiceName + "_" + kotlin.UInt.m6516toStringimpl(kotlin.UInt.m6470constructorimpl(text.hashCode()));
        }
        java.io.File file2 = new java.io.File(file, "tts_" + strJoinToString$default + ".wav");
        if (!file2.exists() || file2.length() < 100) {
            try {
                java.io.InputStream inputStreamOpen = this.context.getAssets().open("voice/tts_" + strJoinToString$default + ".wav");
                try {
                    java.io.InputStream inputStream = inputStreamOpen;
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file2);
                    try {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(inputStream);
                        kotlin.io.ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, null);
                        kotlin.io.CloseableKt.closeFinally(inputStreamOpen, null);
                        android.util.Log.d(this.TAG, "Loaded pre-packaged Gemini Aoede voice from assets: " + file2.getName());
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (java.lang.Throwable th3) {
                    try {
                        throw th3;
                    } catch (java.lang.Throwable th4) {
                        kotlin.io.CloseableKt.closeFinally(inputStreamOpen, th3);
                        throw th4;
                    }
                }
            } catch (java.lang.Exception unused2) {
            }
        }
        return file2;
    }

    public final void prewarmVoiceCache() {
        final java.lang.String strRemoveSurrounding = kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.trim((java.lang.CharSequence) com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getGeminiApiKey(this.context)).toString(), (java.lang.CharSequence) "\"", (java.lang.CharSequence) "\""), (java.lang.CharSequence) "'", (java.lang.CharSequence) "'");
        if (strRemoveSurrounding.length() == 0) {
            return;
        }
        this.executor.execute(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.prewarmVoiceCache$lambda$42(this.f$0, strRemoveSurrounding);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prewarmVoiceCache$lambda$42(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String apiKey) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apiKey, "$apiKey");
        java.lang.String ownerName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getOwnerName(this$0.context);
        java.lang.String carName = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getCarName(this$0.context);
        java.lang.String str = kotlin.jvm.internal.Intrinsics.areEqual(com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getAiVoiceGender(this$0.context), "MALE") ? "Puck" : "Aoede";
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add("Halo " + ownerName + "! " + carName + " siap nemenin perjalananmu nih. Mau ngobrolin apa sekarang?");
        arrayList.add("Halo " + ownerName + ", karakter suara perempuan telah aktif. Siap mendampingi perjalanan Anda bersama " + carName + ".");
        arrayList.add("Halo " + ownerName + ", karakter suara laki-laki telah aktif. Siap mendampingi perjalanan Anda bersama " + carName + ".");
        arrayList.addAll(com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getAllWelcomeGreetings(this$0.context));
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            java.lang.String strCleanTextForSpeech = this$0.cleanTextForSpeech((java.lang.String) it.next());
            if (strCleanTextForSpeech.length() != 0) {
                java.io.File cacheFile = this$0.getCacheFile(strCleanTextForSpeech, str);
                if (!cacheFile.exists() || cacheFile.length() < 1000) {
                    try {
                        android.util.Log.d(this$0.TAG, "Prewarming Gemini Neural Audio (" + str + "): " + kotlin.text.StringsKt.take(strCleanTextForSpeech, 35) + "...");
                        byte[] bArrFetchGeminiNeuralAudio = this$0.fetchGeminiNeuralAudio(strCleanTextForSpeech, str, apiKey);
                        if (bArrFetchGeminiNeuralAudio != null) {
                            if (!(bArrFetchGeminiNeuralAudio.length == 0)) {
                                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(cacheFile);
                                try {
                                    fileOutputStream.write(bArrFetchGeminiNeuralAudio);
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.io.CloseableKt.closeFinally(fileOutputStream, null);
                                    android.util.Log.d(this$0.TAG, "Prewarmed & cached Gemini voice: " + cacheFile.getName() + " (" + bArrFetchGeminiNeuralAudio.length + " bytes)");
                                } catch (java.lang.Throwable th) {
                                    try {
                                        throw th;
                                    } catch (java.lang.Throwable th2) {
                                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (java.lang.Exception e) {
                        android.util.Log.w(this$0.TAG, "Error during voice prewarm: " + e.getMessage());
                    }
                    try {
                        java.lang.Thread.sleep(250L);
                    } catch (java.lang.Exception unused) {
                    }
                }
            }
        }
    }

    static /* synthetic */ byte[] wrapPcmWithWavHeader$default(com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager, byte[] bArr, int i, int i2, int i3, int i4, java.lang.Object obj) {
        if ((i4 & 2) != 0) {
            i = 24000;
        }
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = 16;
        }
        return aiCoPilotManager.wrapPcmWithWavHeader(bArr, i, i2, i3);
    }

    private final byte[] wrapPcmWithWavHeader(byte[] rawPcmBytes, int sampleRate, int channels, int bitsPerSample) {
        byte[] bArrCopyOf = rawPcmBytes;
        if (bArrCopyOf.length >= 4 && bArrCopyOf[0] == 82 && bArrCopyOf[1] == 73 && bArrCopyOf[2] == 70 && bArrCopyOf[3] == 70) {
            return bArrCopyOf;
        }
        if (bArrCopyOf.length > 12000) {
            bArrCopyOf = java.util.Arrays.copyOf(bArrCopyOf, bArrCopyOf.length - 7200);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        }
        int length = bArrCopyOf.length;
        int i = length + 36;
        int i2 = bitsPerSample / 8;
        int i3 = sampleRate * channels * i2;
        byte[] bArr = new byte[length + 44];
        java.lang.System.arraycopy(new byte[]{82, 73, 70, 70, (byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, com.google.common.base.Ascii.DLE, 0, 0, 0, 1, 0, (byte) channels, 0, (byte) (sampleRate & 255), (byte) ((sampleRate >> 8) & 255), (byte) ((sampleRate >> 16) & 255), (byte) ((sampleRate >> 24) & 255), (byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255), (byte) (i2 * channels), 0, (byte) bitsPerSample, 0, 100, 97, 116, 97, (byte) (length & 255), (byte) ((length >> 8) & 255), (byte) ((length >> 16) & 255), (byte) ((length >> 24) & 255)}, 0, bArr, 0, 44);
        java.lang.System.arraycopy(bArrCopyOf, 0, bArr, 44, length);
        return bArr;
    }

    private final boolean ensureWavFile(java.io.File file) {
        if (file.exists() && file.length() >= 100) {
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    byte[] bArr = new byte[4];
                    boolean z = fileInputStream.read(bArr) == 4 && bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70;
                    kotlin.io.CloseableKt.closeFinally(fileInputStream, null);
                    if (z) {
                        return true;
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (java.lang.Exception unused) {
            }
            try {
                android.util.Log.d(this.TAG, "Wrapping raw PCM file " + file.getName() + " with standard 44-byte WAV RIFF header...");
                byte[] bArrWrapPcmWithWavHeader$default = wrapPcmWithWavHeader$default(this, kotlin.io.FilesKt.readBytes(file), 0, 0, 0, 14, null);
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
                try {
                    fileOutputStream.write(bArrWrapPcmWithWavHeader$default);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(fileOutputStream, null);
                    return true;
                } catch (java.lang.Throwable th3) {
                    try {
                        throw th3;
                    } catch (java.lang.Throwable th4) {
                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, th3);
                        throw th4;
                    }
                }
            } catch (java.lang.Exception e) {
                android.util.Log.w(this.TAG, "Failed converting raw file " + file.getName() + " to WAV: " + e.getMessage());
                file.delete();
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void speak$default(com.j5evo.carlink.ai.AiCoPilotManager aiCoPilotManager, java.lang.String str, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        aiCoPilotManager.speak(str, function0);
    }

    public final void speak(java.lang.String text, final kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        final java.lang.String strCleanTextForSpeech = cleanTextForSpeech(text);
        if (strCleanTextForSpeech.length() == 0) {
            if (onDone != null) {
                onDone.invoke();
                return;
            }
            return;
        }
        this.pendingSpeechText = strCleanTextForSpeech;
        this.pendingSpeechCallback = onDone;
        final java.lang.String strRemoveSurrounding = kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.trim((java.lang.CharSequence) com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getGeminiApiKey(this.context)).toString(), (java.lang.CharSequence) "\"", (java.lang.CharSequence) "\""), (java.lang.CharSequence) "'", (java.lang.CharSequence) "'");
        final java.lang.String str = kotlin.jvm.internal.Intrinsics.areEqual(com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getAiVoiceGender(this.context), "MALE") ? "Puck" : "Aoede";
        final java.io.File cacheFile = getCacheFile(strCleanTextForSpeech, str);
        if (cacheFile.exists() && cacheFile.length() > 500 && ensureWavFile(cacheFile)) {
            android.util.Log.d(this.TAG, "Playing cached Gemini Neural Audio (" + str + ") instantly (0ms delay)!");
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.speak$lambda$45(this.f$0, cacheFile, onDone);
                }
            });
        } else if (strRemoveSurrounding.length() > 0) {
            this.executor.execute(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.speak$lambda$49(this.f$0, strCleanTextForSpeech, str, strRemoveSurrounding, cacheFile, onDone);
                }
            });
        } else {
            speakViaSystemTts(strCleanTextForSpeech, onDone);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speak$lambda$45(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.io.File cacheFile, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cacheFile, "$cacheFile");
        this$0.playAudioFile(cacheFile, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speak$lambda$49(final com.j5evo.carlink.ai.AiCoPilotManager this$0, final java.lang.String cleanSpeech, java.lang.String cloudVoiceName, java.lang.String apiKey, final java.io.File cacheFile, final kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanSpeech, "$cleanSpeech");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cloudVoiceName, "$cloudVoiceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apiKey, "$apiKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cacheFile, "$cacheFile");
        byte[] bArrFetchGeminiNeuralAudio = this$0.fetchGeminiNeuralAudio(cleanSpeech, cloudVoiceName, apiKey);
        if (bArrFetchGeminiNeuralAudio != null) {
            if (!(bArrFetchGeminiNeuralAudio.length == 0)) {
                try {
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(cacheFile);
                    try {
                        fileOutputStream.write(bArrFetchGeminiNeuralAudio);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, null);
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (java.lang.Exception e) {
                    android.util.Log.w(this$0.TAG, "Failed caching WAV: " + e.getMessage());
                }
                this$0.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda22
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.ai.AiCoPilotManager.speak$lambda$49$lambda$47(this.f$0, cacheFile, function0);
                    }
                });
                return;
            }
        }
        this$0.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.speak$lambda$49$lambda$48(this.f$0, cleanSpeech, function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speak$lambda$49$lambda$47(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.io.File cacheFile, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cacheFile, "$cacheFile");
        this$0.playAudioFile(cacheFile, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speak$lambda$49$lambda$48(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String cleanSpeech, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanSpeech, "$cleanSpeech");
        this$0.speakViaSystemTts(cleanSpeech, function0);
    }

    private final byte[] fetchGeminiNeuralAudio(java.lang.String text, java.lang.String voiceName, java.lang.String apiKey) {
        java.util.Iterator it;
        java.util.Iterator it2 = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.String[]{"gemini-2.5-flash-preview-tts", "gemini-3.1-flash-tts-preview", "gemini-3.8-flash-lite-tts", "gemini-3.8-flash-tts", "gemini-2.5-pro-preview-tts"}).iterator();
        while (it2.hasNext()) {
            java.lang.String str = (java.lang.String) it2.next();
            try {
                java.net.URLConnection uRLConnectionOpenConnection = new java.net.URL("https://generativelanguage.googleapis.com/v1beta/models/" + str + ":generateContent?key=" + apiKey).openConnection();
                kotlin.jvm.internal.Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty(com.google.common.net.HttpHeaders.CONTENT_TYPE, "application/json; charset=UTF-8");
                httpURLConnection.setConnectTimeout(7000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setDoOutput(true);
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                org.json.JSONArray jSONArray = new org.json.JSONArray();
                org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                org.json.JSONArray jSONArray2 = new org.json.JSONArray();
                jSONArray2.put(new org.json.JSONObject().put("text", text));
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                jSONObject2.put("parts", jSONArray2);
                jSONArray.put(jSONObject2);
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                jSONObject.put("contents", jSONArray);
                org.json.JSONObject jSONObject3 = new org.json.JSONObject();
                org.json.JSONArray jSONArray3 = new org.json.JSONArray();
                jSONArray3.put("AUDIO");
                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                jSONObject3.put("responseModalities", jSONArray3);
                org.json.JSONObject jSONObject4 = new org.json.JSONObject();
                org.json.JSONObject jSONObject5 = new org.json.JSONObject();
                it = it2;
                try {
                    org.json.JSONObject jSONObject6 = new org.json.JSONObject();
                    jSONObject6.put("voiceName", voiceName);
                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                    jSONObject5.put("prebuiltVoiceConfig", jSONObject6);
                    kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                    jSONObject4.put("voiceConfig", jSONObject5);
                    kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
                    jSONObject3.put("speechConfig", jSONObject4);
                    kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
                    jSONObject.put("generationConfig", jSONObject3);
                    java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
                    try {
                        java.io.OutputStreamWriter outputStreamWriter2 = outputStreamWriter;
                        outputStreamWriter2.write(jSONObject.toString());
                        outputStreamWriter2.flush();
                        kotlin.Unit unit8 = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(outputStreamWriter, null);
                        if (httpURLConnection.getResponseCode() == 200) {
                            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                            try {
                                java.lang.String text2 = kotlin.io.TextStreamsKt.readText(bufferedReader);
                                kotlin.io.CloseableKt.closeFinally(bufferedReader, null);
                                org.json.JSONArray jSONArrayOptJSONArray = new org.json.JSONObject(text2).optJSONArray("candidates");
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    org.json.JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.getJSONObject(0).optJSONObject("content");
                                    org.json.JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("parts") : null;
                                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                        org.json.JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.getJSONObject(0).optJSONObject("inlineData");
                                        java.lang.String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("data") : null;
                                        java.lang.String str2 = strOptString;
                                        if (str2 != null && str2.length() != 0) {
                                            android.util.Log.d(this.TAG, "Gemini Studio Neural Audio (" + str + ", " + voiceName + ") generated successfully!");
                                            byte[] bArrDecode = android.util.Base64.decode(strOptString, 0);
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDecode);
                                            return wrapPcmWithWavHeader$default(this, bArrDecode, 0, 0, 0, 14, null);
                                        }
                                    }
                                }
                            } catch (java.lang.Throwable th) {
                                try {
                                    throw th;
                                } catch (java.lang.Throwable th2) {
                                    kotlin.io.CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } else {
                            android.util.Log.w(this.TAG, "Gemini TTS " + str + " returned code: " + httpURLConnection.getResponseCode());
                        }
                    } catch (java.lang.Throwable th3) {
                        try {
                            throw th3;
                        } catch (java.lang.Throwable th4) {
                            kotlin.io.CloseableKt.closeFinally(outputStreamWriter, th3);
                            throw th4;
                        }
                    }
                } catch (java.lang.Exception e) {
                    e = e;
                    android.util.Log.w(this.TAG, "Exception generating Gemini TTS (" + str + "): " + e.getMessage());
                    it2 = it;
                }
            } catch (java.lang.Exception e2) {
                e = e2;
                it = it2;
            }
            it2 = it;
        }
        return null;
    }

    private final void playAudioFile(java.io.File file, final kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
        try {
            stopSpeaking();
            updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.SPEAKING);
            if (!ensureWavFile(file)) {
                android.util.Log.w(this.TAG, "Audio file is not a valid WAV: " + file.getName() + ", falling back to system TTS");
                java.lang.String str = this.pendingSpeechText;
                if (str == null) {
                    str = "";
                }
                speakViaSystemTts(str, onDone);
                return;
            }
            android.media.MediaPlayer mediaPlayer = new android.media.MediaPlayer();
            mediaPlayer.setAudioAttributes(new android.media.AudioAttributes.Builder().setContentType(1).setUsage(1).build());
            mediaPlayer.setDataSource(file.getAbsolutePath());
            mediaPlayer.setOnCompletionListener(new android.media.MediaPlayer.OnCompletionListener() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda12
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(android.media.MediaPlayer mediaPlayer2) {
                    com.j5evo.carlink.ai.AiCoPilotManager.playAudioFile$lambda$65$lambda$63(this.f$0, onDone, mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new android.media.MediaPlayer.OnErrorListener() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda13
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(android.media.MediaPlayer mediaPlayer2, int i, int i2) {
                    return com.j5evo.carlink.ai.AiCoPilotManager.playAudioFile$lambda$65$lambda$64(this.f$0, onDone, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.prepare();
            mediaPlayer.start();
            this.activeMediaPlayer = mediaPlayer;
        } catch (java.lang.Exception e) {
            android.util.Log.e(this.TAG, "Error playing audio file " + file.getName() + ": " + e.getMessage());
            java.lang.String str2 = this.pendingSpeechText;
            speakViaSystemTts(str2 != null ? str2 : "", onDone);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playAudioFile$lambda$65$lambda$63(final com.j5evo.carlink.ai.AiCoPilotManager this$0, final kotlin.jvm.functions.Function0 function0, android.media.MediaPlayer mediaPlayer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            mediaPlayer.release();
        } catch (java.lang.Exception unused) {
        }
        this$0.activeMediaPlayer = null;
        this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
        if (function0 != null) {
            this$0.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.playAudioFile$lambda$65$lambda$63$lambda$61(this.f$0, function0);
                }
            }, 350L);
        } else if (this$0.isLiveConversationMode) {
            this$0.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.playAudioFile$lambda$65$lambda$63$lambda$62(this.f$0);
                }
            }, 400L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playAudioFile$lambda$65$lambda$63$lambda$61(com.j5evo.carlink.ai.AiCoPilotManager this$0, kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isLiveConversationMode) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playAudioFile$lambda$65$lambda$63$lambda$62(com.j5evo.carlink.ai.AiCoPilotManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isLiveConversationMode && this$0.currentState == com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE) {
            this$0.startListening();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playAudioFile$lambda$65$lambda$64(com.j5evo.carlink.ai.AiCoPilotManager this$0, kotlin.jvm.functions.Function0 function0, android.media.MediaPlayer mediaPlayer, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            mediaPlayer.release();
        } catch (java.lang.Exception unused) {
        }
        this$0.activeMediaPlayer = null;
        this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    private final void playWavAudio(byte[] wavBytes, kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
        try {
            java.io.File fileCreateTempFile = java.io.File.createTempFile("j5evo_voice_", ".wav", this.context.getCacheDir());
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(wavBytes);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.io.CloseableKt.closeFinally(fileOutputStream, null);
                kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
                playAudioFile(fileCreateTempFile, onDone);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (java.lang.Exception e) {
            android.util.Log.e(this.TAG, "Error playing WAV audio: " + e.getMessage());
            java.lang.String str = this.pendingSpeechText;
            if (str == null) {
                str = "";
            }
            speakViaSystemTts(str, onDone);
        }
    }

    private final void speakViaSystemTts(final java.lang.String cleanSpeech, final kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
        if (!this.isTtsReady) {
            android.util.Log.d(this.TAG, "TTS belum siap, antrekan ucapan: " + cleanSpeech);
            this.pendingSpeechText = cleanSpeech;
            this.pendingSpeechCallback = onDone;
            return;
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ai.AiCoPilotManager.speakViaSystemTts$lambda$69(this.f$0, onDone, cleanSpeech);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speakViaSystemTts$lambda$69(final com.j5evo.carlink.ai.AiCoPilotManager this$0, kotlin.jvm.functions.Function0 function0, java.lang.String cleanSpeech) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cleanSpeech, "$cleanSpeech");
        this$0.applyConfiguredVoice();
        this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.SPEAKING);
        final java.lang.String str = "j5evo_ai_" + java.lang.System.currentTimeMillis();
        if (function0 != null) {
            this$0.speechCompletionCallbacks.put(str, function0);
            this$0.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.ai.AiCoPilotManager$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.ai.AiCoPilotManager.speakViaSystemTts$lambda$69$lambda$67(this.f$0, str);
                }
            }, 60000L);
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("utteranceId", str);
        bundle.putInt("streamType", 3);
        android.speech.tts.TextToSpeech textToSpeech = this$0.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(cleanSpeech, 0, bundle, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speakViaSystemTts$lambda$69$lambda$67(com.j5evo.carlink.ai.AiCoPilotManager this$0, java.lang.String utteranceId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(utteranceId, "$utteranceId");
        kotlin.jvm.functions.Function0<kotlin.Unit> function0Remove = this$0.speechCompletionCallbacks.remove(utteranceId);
        if (function0Remove != null) {
            android.util.Log.d(this$0.TAG, "TTS safety fallback triggered after 60s");
            this$0.updateState(com.j5evo.carlink.ai.AiCoPilotManager.State.IDLE);
            function0Remove.invoke();
        }
    }

    public final void destroy() {
        this.mainHandler.removeCallbacksAndMessages(null);
        try {
            android.media.MediaPlayer mediaPlayer = this.activeMediaPlayer;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
            this.activeMediaPlayer = null;
        } catch (java.lang.Exception unused) {
        }
        try {
            android.speech.SpeechRecognizer speechRecognizer = this.speechRecognizer;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
            this.speechRecognizer = null;
        } catch (java.lang.Exception unused2) {
        }
        try {
            android.speech.tts.TextToSpeech textToSpeech = this.textToSpeech;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            android.speech.tts.TextToSpeech textToSpeech2 = this.textToSpeech;
            if (textToSpeech2 != null) {
                textToSpeech2.shutdown();
            }
            this.textToSpeech = null;
        } catch (java.lang.Exception unused3) {
        }
        this.executor.shutdown();
    }
}
