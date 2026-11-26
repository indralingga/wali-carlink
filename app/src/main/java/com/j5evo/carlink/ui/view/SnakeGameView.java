package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: SnakeGameView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0014\b\u0007\u0018\u00002\u00020\u0001:\u0002>?B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020-H\u0014J\u0010\u0010/\u001a\u00020-2\u0006\u00100\u001a\u000201H\u0014J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\u0006\u00106\u001a\u00020-J\u0006\u00107\u001a\u00020-J\u0006\u00108\u001a\u00020-J\u000e\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020\fJ\b\u0010;\u001a\u00020-H\u0002J\u0006\u0010<\u001a\u00020-J\b\u0010=\u001a\u00020-H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n #*\u0004\u0018\u00010\"0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082D¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/j5evo/carlink/ui/view/SnakeGameView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bgPaint", "Landroid/graphics/Paint;", "currentDirection", "Lcom/j5evo/carlink/ui/view/SnakeGameView$Direction;", "eyePaint", "food", "Landroid/graphics/Point;", "foodPaint", "gameHandler", "Landroid/os/Handler;", "gameRunnable", "com/j5evo/carlink/ui/view/SnakeGameView$gameRunnable$1", "Lcom/j5evo/carlink/ui/view/SnakeGameView$gameRunnable$1;", "gameState", "Lcom/j5evo/carlink/ui/view/SnakeGameView$State;", "gestureDetector", "Landroid/view/GestureDetector;", "gridCols", "gridPaint", "gridRows", "highScore", "hudPaint", "nextDirection", "overlayPaint", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "score", "snake", "", "snakeBodyPaint", "snakeHeadPaint", "textPaint", "tickIntervalMs", "", "gameOver", "", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "pauseGame", "resetGame", "resumeGame", "setDirection", "dir", "spawnFood", "startGame", "updateGame", "Direction", "State", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SnakeGameView extends android.view.View {
    public static final int $stable = 8;
    private final android.graphics.Paint bgPaint;
    private com.j5evo.carlink.ui.view.SnakeGameView.Direction currentDirection;
    private final android.graphics.Paint eyePaint;
    private android.graphics.Point food;
    private final android.graphics.Paint foodPaint;
    private final android.os.Handler gameHandler;
    private final com.j5evo.carlink.ui.view.SnakeGameView$gameRunnable$1 gameRunnable;
    private com.j5evo.carlink.ui.view.SnakeGameView.State gameState;
    private final android.view.GestureDetector gestureDetector;
    private final int gridCols;
    private final android.graphics.Paint gridPaint;
    private final int gridRows;
    private int highScore;
    private final android.graphics.Paint hudPaint;
    private com.j5evo.carlink.ui.view.SnakeGameView.Direction nextDirection;
    private final android.graphics.Paint overlayPaint;
    private final android.content.SharedPreferences prefs;
    private int score;
    private final java.util.List<android.graphics.Point> snake;
    private final android.graphics.Paint snakeBodyPaint;
    private final android.graphics.Paint snakeHeadPaint;
    private final android.graphics.Paint textPaint;
    private final long tickIntervalMs;

    /* JADX INFO: compiled from: SnakeGameView.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/j5evo/carlink/ui/view/SnakeGameView$Direction;", "", "(Ljava/lang/String;I)V", "UP", "DOWN", "LEFT", "RIGHT", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.j5evo.carlink.ui.view.SnakeGameView.Direction> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SnakeGameView.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/j5evo/carlink/ui/view/SnakeGameView$State;", "", "(Ljava/lang/String;I)V", "READY", kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt.RUNNING, "PAUSED", "GAME_OVER", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum State {
        READY,
        RUNNING,
        PAUSED,
        GAME_OVER;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.j5evo.carlink.ui.view.SnakeGameView.State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SnakeGameView.kt */
    @kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.j5evo.carlink.ui.view.SnakeGameView.Direction.values().length];
            try {
                iArr[com.j5evo.carlink.ui.view.SnakeGameView.Direction.UP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.j5evo.carlink.ui.view.SnakeGameView.Direction.DOWN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.j5evo.carlink.ui.view.SnakeGameView.Direction.LEFT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.j5evo.carlink.ui.view.SnakeGameView.State.values().length];
            try {
                iArr2[com.j5evo.carlink.ui.view.SnakeGameView.State.READY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.j5evo.carlink.ui.view.SnakeGameView.State.GAME_OVER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.j5evo.carlink.ui.view.SnakeGameView.State.PAUSED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr2[com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnakeGameView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnakeGameView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SnakeGameView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.j5evo.carlink.ui.view.SnakeGameView$gameRunnable$1] */
    public SnakeGameView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.gridCols = 28;
        this.gridRows = 16;
        this.snake = new java.util.ArrayList();
        this.food = new android.graphics.Point(5, 5);
        this.currentDirection = com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT;
        this.nextDirection = com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT;
        this.gameState = com.j5evo.carlink.ui.view.SnakeGameView.State.READY;
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("j5evo_snake_prefs", 0);
        this.prefs = sharedPreferences;
        this.gameHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.tickIntervalMs = 110L;
        this.gameRunnable = new java.lang.Runnable() { // from class: com.j5evo.carlink.ui.view.SnakeGameView$gameRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.gameState == com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING) {
                    this.this$0.updateGame();
                    this.this$0.invalidate();
                    this.this$0.gameHandler.postDelayed(this, this.this$0.tickIntervalMs);
                }
            }
        };
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#0A0F18"));
        this.bgPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#142230"));
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        this.gridPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint3.setStyle(android.graphics.Paint.Style.FILL);
        this.snakeHeadPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setColor(android.graphics.Color.parseColor("#00B0FF"));
        paint4.setStyle(android.graphics.Paint.Style.FILL);
        this.snakeBodyPaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setColor(android.graphics.Color.parseColor("#001529"));
        paint5.setStyle(android.graphics.Paint.Style.FILL);
        this.eyePaint = paint5;
        android.graphics.Paint paint6 = new android.graphics.Paint(1);
        paint6.setColor(android.graphics.Color.parseColor("#FFD600"));
        paint6.setStyle(android.graphics.Paint.Style.FILL);
        this.foodPaint = paint6;
        android.graphics.Paint paint7 = new android.graphics.Paint(1);
        paint7.setColor(-1);
        paint7.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint7.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        this.textPaint = paint7;
        android.graphics.Paint paint8 = new android.graphics.Paint(1);
        paint8.setColor(android.graphics.Color.parseColor("#80D8FF"));
        paint8.setTextAlign(android.graphics.Paint.Align.LEFT);
        paint8.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.MONOSPACE, 1));
        paint8.setTextSize(28.0f);
        this.hudPaint = paint8;
        android.graphics.Paint paint9 = new android.graphics.Paint();
        paint9.setColor(android.graphics.Color.parseColor("#CC0A0F18"));
        this.overlayPaint = paint9;
        this.highScore = sharedPreferences.getInt("high_score", 0);
        resetGame();
        this.gestureDetector = new android.view.GestureDetector(context, new android.view.GestureDetector.SimpleOnGestureListener() { // from class: com.j5evo.carlink.ui.view.SnakeGameView.1

            /* JADX INFO: renamed from: com.j5evo.carlink.ui.view.SnakeGameView$1$WhenMappings */
            /* JADX INFO: compiled from: SnakeGameView.kt */
            @kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[com.j5evo.carlink.ui.view.SnakeGameView.State.values().length];
                    try {
                        iArr[com.j5evo.carlink.ui.view.SnakeGameView.State.READY.ordinal()] = 1;
                    } catch (java.lang.NoSuchFieldError unused) {
                    }
                    try {
                        iArr[com.j5evo.carlink.ui.view.SnakeGameView.State.GAME_OVER.ordinal()] = 2;
                    } catch (java.lang.NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[com.j5evo.carlink.ui.view.SnakeGameView.State.PAUSED.ordinal()] = 3;
                    } catch (java.lang.NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING.ordinal()] = 4;
                    } catch (java.lang.NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(android.view.MotionEvent e) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(android.view.MotionEvent e1, android.view.MotionEvent e2, float velocityX, float velocityY) {
                com.j5evo.carlink.ui.view.SnakeGameView snakeGameView;
                com.j5evo.carlink.ui.view.SnakeGameView.Direction direction;
                com.j5evo.carlink.ui.view.SnakeGameView snakeGameView2;
                com.j5evo.carlink.ui.view.SnakeGameView.Direction direction2;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e2, "e2");
                if (e1 == null) {
                    return false;
                }
                float x = e2.getX() - e1.getX();
                float y = e2.getY() - e1.getY();
                if (java.lang.Math.abs(x) > java.lang.Math.abs(y)) {
                    if (java.lang.Math.abs(x) > 40.0f) {
                        if (x > 0.0f) {
                            snakeGameView2 = com.j5evo.carlink.ui.view.SnakeGameView.this;
                            direction2 = com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT;
                        } else {
                            snakeGameView2 = com.j5evo.carlink.ui.view.SnakeGameView.this;
                            direction2 = com.j5evo.carlink.ui.view.SnakeGameView.Direction.LEFT;
                        }
                        snakeGameView2.setDirection(direction2);
                        return true;
                    }
                } else if (java.lang.Math.abs(y) > 40.0f) {
                    if (y > 0.0f) {
                        snakeGameView = com.j5evo.carlink.ui.view.SnakeGameView.this;
                        direction = com.j5evo.carlink.ui.view.SnakeGameView.Direction.DOWN;
                    } else {
                        snakeGameView = com.j5evo.carlink.ui.view.SnakeGameView.this;
                        direction = com.j5evo.carlink.ui.view.SnakeGameView.Direction.UP;
                    }
                    snakeGameView.setDirection(direction);
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(android.view.MotionEvent e) {
                com.j5evo.carlink.ui.view.SnakeGameView snakeGameView;
                com.j5evo.carlink.ui.view.SnakeGameView.Direction direction;
                com.j5evo.carlink.ui.view.SnakeGameView snakeGameView2;
                com.j5evo.carlink.ui.view.SnakeGameView.Direction direction2;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(e, "e");
                int i2 = com.j5evo.carlink.ui.view.SnakeGameView.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[com.j5evo.carlink.ui.view.SnakeGameView.this.gameState.ordinal()];
                if (i2 == 1) {
                    com.j5evo.carlink.ui.view.SnakeGameView.this.startGame();
                } else if (i2 == 2) {
                    com.j5evo.carlink.ui.view.SnakeGameView.this.resetGame();
                    com.j5evo.carlink.ui.view.SnakeGameView.this.startGame();
                } else if (i2 == 3) {
                    com.j5evo.carlink.ui.view.SnakeGameView.this.resumeGame();
                } else if (i2 == 4) {
                    float width = com.j5evo.carlink.ui.view.SnakeGameView.this.getWidth() / com.j5evo.carlink.ui.view.SnakeGameView.this.gridCols;
                    android.graphics.Point point = (android.graphics.Point) kotlin.collections.CollectionsKt.firstOrNull(com.j5evo.carlink.ui.view.SnakeGameView.this.snake);
                    if (point == null) {
                        return true;
                    }
                    float f = (point.x * width) + (width / 2);
                    float height = point.y * (com.j5evo.carlink.ui.view.SnakeGameView.this.getHeight() / com.j5evo.carlink.ui.view.SnakeGameView.this.gridRows);
                    float x = e.getX();
                    float y = e.getY();
                    if (java.lang.Math.abs(x - f) > java.lang.Math.abs(y - height)) {
                        if (x > f) {
                            snakeGameView2 = com.j5evo.carlink.ui.view.SnakeGameView.this;
                            direction2 = com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT;
                        } else {
                            snakeGameView2 = com.j5evo.carlink.ui.view.SnakeGameView.this;
                            direction2 = com.j5evo.carlink.ui.view.SnakeGameView.Direction.LEFT;
                        }
                        snakeGameView2.setDirection(direction2);
                    } else {
                        if (y > height) {
                            snakeGameView = com.j5evo.carlink.ui.view.SnakeGameView.this;
                            direction = com.j5evo.carlink.ui.view.SnakeGameView.Direction.DOWN;
                        } else {
                            snakeGameView = com.j5evo.carlink.ui.view.SnakeGameView.this;
                            direction = com.j5evo.carlink.ui.view.SnakeGameView.Direction.UP;
                        }
                        snakeGameView.setDirection(direction);
                    }
                }
                return true;
            }
        });
    }

    public final void setDirection(com.j5evo.carlink.ui.view.SnakeGameView.Direction dir) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dir, "dir");
        if (this.gameState != com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING) {
            if (this.gameState == com.j5evo.carlink.ui.view.SnakeGameView.State.READY || this.gameState == com.j5evo.carlink.ui.view.SnakeGameView.State.GAME_OVER) {
                resetGame();
                startGame();
                return;
            }
            return;
        }
        if ((dir != com.j5evo.carlink.ui.view.SnakeGameView.Direction.UP || this.currentDirection == com.j5evo.carlink.ui.view.SnakeGameView.Direction.DOWN) && ((dir != com.j5evo.carlink.ui.view.SnakeGameView.Direction.DOWN || this.currentDirection == com.j5evo.carlink.ui.view.SnakeGameView.Direction.UP) && ((dir != com.j5evo.carlink.ui.view.SnakeGameView.Direction.LEFT || this.currentDirection == com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT) && (dir != com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT || this.currentDirection == com.j5evo.carlink.ui.view.SnakeGameView.Direction.LEFT)))) {
            return;
        }
        this.nextDirection = dir;
    }

    public final void startGame() {
        this.gameState = com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING;
        this.gameHandler.removeCallbacks(this.gameRunnable);
        this.gameHandler.post(this.gameRunnable);
        invalidate();
    }

    public final void pauseGame() {
        if (this.gameState == com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING) {
            this.gameState = com.j5evo.carlink.ui.view.SnakeGameView.State.PAUSED;
            this.gameHandler.removeCallbacks(this.gameRunnable);
            invalidate();
        }
    }

    public final void resumeGame() {
        if (this.gameState == com.j5evo.carlink.ui.view.SnakeGameView.State.PAUSED) {
            this.gameState = com.j5evo.carlink.ui.view.SnakeGameView.State.RUNNING;
            this.gameHandler.removeCallbacks(this.gameRunnable);
            this.gameHandler.post(this.gameRunnable);
            invalidate();
        }
    }

    public final void resetGame() {
        this.snake.clear();
        int i = this.gridCols / 4;
        int i2 = this.gridRows / 2;
        this.snake.add(new android.graphics.Point(i + 3, i2));
        this.snake.add(new android.graphics.Point(i + 2, i2));
        this.snake.add(new android.graphics.Point(i + 1, i2));
        this.snake.add(new android.graphics.Point(i, i2));
        this.currentDirection = com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT;
        this.nextDirection = com.j5evo.carlink.ui.view.SnakeGameView.Direction.RIGHT;
        this.score = 0;
        this.gameState = com.j5evo.carlink.ui.view.SnakeGameView.State.READY;
        spawnFood();
        invalidate();
    }

    private final void spawnFood() {
        android.graphics.Point point;
        int i = 0;
        do {
            point = new android.graphics.Point(kotlin.random.Random.INSTANCE.nextInt(1, this.gridCols - 1), kotlin.random.Random.INSTANCE.nextInt(1, this.gridRows - 1));
            i++;
            if (!this.snake.contains(point)) {
                break;
            }
        } while (i < 100);
        this.food = point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGame() {
        android.graphics.Point point;
        this.currentDirection = this.nextDirection;
        android.graphics.Point point2 = (android.graphics.Point) kotlin.collections.CollectionsKt.first((java.util.List) this.snake);
        int i = com.j5evo.carlink.ui.view.SnakeGameView.WhenMappings.$EnumSwitchMapping$0[this.currentDirection.ordinal()];
        if (i == 1) {
            point = new android.graphics.Point(point2.x, point2.y - 1);
        } else if (i == 2) {
            point = new android.graphics.Point(point2.x, point2.y + 1);
        } else if (i == 3) {
            point = new android.graphics.Point(point2.x - 1, point2.y);
        } else {
            if (i != 4) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            point = new android.graphics.Point(point2.x + 1, point2.y);
        }
        if (point.x < 0 || point.x >= this.gridCols || point.y < 0 || point.y >= this.gridRows) {
            gameOver();
            return;
        }
        if (this.snake.contains(point)) {
            gameOver();
            return;
        }
        this.snake.add(0, point);
        if (kotlin.jvm.internal.Intrinsics.areEqual(point, this.food)) {
            int i2 = this.score + 10;
            this.score = i2;
            if (i2 > this.highScore) {
                this.highScore = i2;
                this.prefs.edit().putInt("high_score", this.highScore).apply();
            }
            spawnFood();
            return;
        }
        java.util.List<android.graphics.Point> list = this.snake;
        list.remove(list.size() - 1);
    }

    private final void gameOver() {
        this.gameState = com.j5evo.carlink.ui.view.SnakeGameView.State.GAME_OVER;
        this.gameHandler.removeCallbacks(this.gameRunnable);
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        return this.gestureDetector.onTouchEvent(event) || super.onTouchEvent(event);
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        int i;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width / this.gridCols;
        float f2 = height / this.gridRows;
        canvas.drawRect(0.0f, 0.0f, width, height, this.bgPaint);
        int i2 = this.gridCols;
        int i3 = 0;
        if (i2 >= 0) {
            int i4 = 0;
            while (true) {
                float f3 = i4 * f;
                canvas.drawLine(f3, 0.0f, f3, height, this.gridPaint);
                if (i4 == i2) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int i5 = this.gridRows;
        if (i5 >= 0) {
            int i6 = 0;
            while (true) {
                float f4 = i6 * f2;
                canvas.drawLine(0.0f, f4, width, f4, this.gridPaint);
                if (i6 == i5) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        float f5 = 2;
        canvas.drawCircle((this.food.x * f) + (f / f5), (this.food.y * f2) + (f2 / f5), (kotlin.ranges.RangesKt.coerceAtMost(f, f2) / f5) * 0.75f, this.foodPaint);
        int size = this.snake.size();
        while (i3 < size) {
            android.graphics.Point point = this.snake.get(i3);
            float f6 = (point.x * f) + 2.0f;
            float f7 = (point.y * f2) + 2.0f;
            float f8 = ((point.x + 1) * f) - 2.0f;
            float f9 = ((point.y + 1) * f2) - 2.0f;
            android.graphics.RectF rectF = new android.graphics.RectF(f6, f7, f8, f9);
            float f10 = f * 0.35f;
            if (i3 == 0) {
                canvas.drawRoundRect(rectF, f10, f10, this.snakeHeadPaint);
                float f11 = 0.22f * f;
                float f12 = 0.08f * f;
                int i7 = com.j5evo.carlink.ui.view.SnakeGameView.WhenMappings.$EnumSwitchMapping$0[this.currentDirection.ordinal()];
                i = size;
                if (i7 == 1) {
                    float f13 = f7 + f11;
                    canvas.drawCircle(f6 + f11, f13, f12, this.eyePaint);
                    canvas.drawCircle(f8 - f11, f13, f12, this.eyePaint);
                } else if (i7 == 2) {
                    float f14 = f9 - f11;
                    canvas.drawCircle(f6 + f11, f14, f12, this.eyePaint);
                    canvas.drawCircle(f8 - f11, f14, f12, this.eyePaint);
                } else if (i7 == 3) {
                    float f15 = f6 + f11;
                    canvas.drawCircle(f15, f7 + f11, f12, this.eyePaint);
                    canvas.drawCircle(f15, f9 - f11, f12, this.eyePaint);
                } else if (i7 == 4) {
                    float f16 = f8 - f11;
                    canvas.drawCircle(f16, f7 + f11, f12, this.eyePaint);
                    canvas.drawCircle(f16, f9 - f11, f12, this.eyePaint);
                }
            } else {
                i = size;
                float f17 = f10 * 0.8f;
                canvas.drawRoundRect(rectF, f17, f17, this.snakeBodyPaint);
            }
            i3++;
            size = i;
        }
        float f18 = height * 0.055f;
        this.hudPaint.setTextSize(f18);
        canvas.drawText("SCORE: " + this.score + "   BEST: " + this.highScore, 24.0f, this.hudPaint.getTextSize() + 12.0f, this.hudPaint);
        int i8 = com.j5evo.carlink.ui.view.SnakeGameView.WhenMappings.$EnumSwitchMapping$1[this.gameState.ordinal()];
        if (i8 == 1) {
            canvas.drawRect(0.0f, 0.0f, width, height, this.overlayPaint);
            this.textPaint.setTextSize(0.09f * height);
            this.textPaint.setColor(android.graphics.Color.parseColor("#00E5FF"));
            float f19 = width / f5;
            canvas.drawText("CYBER SNAKE", f19, 0.42f * height, this.textPaint);
            this.textPaint.setTextSize(0.05f * height);
            this.textPaint.setColor(-1);
            canvas.drawText("Ketuk Layar untuk Mulai", f19, 0.54f * height, this.textPaint);
            this.textPaint.setTextSize(0.038f * height);
            this.textPaint.setColor(android.graphics.Color.parseColor("#80D8FF"));
            canvas.drawText("Swipe / Geser Jari di layar untuk mengarahkan", f19, height * 0.64f, this.textPaint);
            return;
        }
        if (i8 != 2) {
            if (i8 != 3) {
                return;
            }
            canvas.drawRect(0.0f, 0.0f, width, height, this.overlayPaint);
            this.textPaint.setTextSize(0.08f * height);
            this.textPaint.setColor(android.graphics.Color.parseColor("#FFD600"));
            float f20 = width / f5;
            canvas.drawText("DIJEDA", f20, 0.48f * height, this.textPaint);
            this.textPaint.setTextSize(0.045f * height);
            this.textPaint.setColor(-1);
            canvas.drawText("Ketuk Layar untuk Melanjutkan", f20, height * 0.58f, this.textPaint);
            return;
        }
        canvas.drawRect(0.0f, 0.0f, width, height, this.overlayPaint);
        this.textPaint.setTextSize(0.09f * height);
        this.textPaint.setColor(android.graphics.Color.parseColor("#FF1744"));
        float f21 = width / f5;
        canvas.drawText("GAME OVER", f21, 0.4f * height, this.textPaint);
        this.textPaint.setTextSize(f18);
        this.textPaint.setColor(-1);
        canvas.drawText("Skor Akhir: " + this.score + "  •  Rekor: " + this.highScore, f21, 0.52f * height, this.textPaint);
        this.textPaint.setTextSize(0.045f * height);
        this.textPaint.setColor(android.graphics.Color.parseColor("#FFD600"));
        canvas.drawText("Ketuk Layar untuk Main Lagi", f21, height * 0.65f, this.textPaint);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.gameHandler.removeCallbacks(this.gameRunnable);
    }
}
