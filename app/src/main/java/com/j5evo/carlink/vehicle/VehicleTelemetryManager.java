package com.j5evo.carlink.vehicle;

/* JADX INFO: compiled from: VehicleTelemetryManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b*\u0003\u0011EK\b\u0007\u0018\u0000 w2\u00020\u0001:\u0003wxyB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010V\u001a\u00020WH\u0002J\b\u0010X\u001a\u00020WH\u0002J\b\u0010Y\u001a\u00020WH\u0002J\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[J\u0014\u0010]\u001a\u00020W2\n\u0010^\u001a\u0006\u0012\u0002\b\u00030_H\u0002J\u0006\u0010`\u001a\u00020WJ\b\u0010a\u001a\u00020WH\u0002J)\u0010b\u001a\u0004\u0018\u00010#2\u0006\u0010c\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u001d2\b\b\u0002\u0010e\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010fJ)\u0010g\u001a\u0004\u0018\u0001042\u0006\u0010c\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u001d2\b\b\u0002\u0010e\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010hJ\b\u0010i\u001a\u00020WH\u0002J)\u0010j\u001a\u0004\u0018\u00010\u001d2\u0006\u0010c\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u001d2\b\b\u0002\u0010e\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010kJ\b\u0010l\u001a\u00020WH\u0002J\u0010\u0010m\u001a\u00020W2\b\u0010A\u001a\u0004\u0018\u00010BJ\u0006\u0010n\u001a\u00020WJ\u0006\u0010o\u001a\u00020WJ\u0010\u0010p\u001a\u00020W2\u0006\u0010q\u001a\u00020\u001dH\u0002J\u0010\u0010r\u001a\u00020W2\u0006\u0010s\u001a\u00020\nH\u0002J\u0010\u0010t\u001a\u00020W2\u0006\u0010u\u001a\u00020\u001dH\u0002J\b\u0010v\u001a\u00020WH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u001e\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u001e\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u001e\u0010'\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u001e\u0010(\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u001e\u0010)\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u001e\u0010*\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u001e\u0010+\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u000e\u0010,\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u001e\u0010/\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u001e\u00100\u001a\u00020#2\u0006\u0010\t\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0012\u00101\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0004\n\u0002\u00102R\u0012\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0004\n\u0002\u00105R\u000e\u00106\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u00108R\u000e\u00109\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0004\n\u0002\u00105R\u000e\u0010<\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0004\n\u0002\u0010FR\u000e\u0010G\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010H\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\rR\u0010\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0004\n\u0002\u0010LR\u001e\u0010M\u001a\u0002042\u0006\u0010\t\u001a\u000204@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u001e\u0010P\u001a\u0002042\u0006\u0010\t\u001a\u000204@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010OR\u001e\u0010R\u001a\u0002042\u0006\u0010\t\u001a\u000204@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bS\u0010OR\u001e\u0010T\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\r¨\u0006z"}, d2 = {"Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "backgroundHandler", "Landroid/os/Handler;", "backgroundThread", "Landroid/os/HandlerThread;", "<set-?>", "", "brakePedalFeel", "getBrakePedalFeel", "()Ljava/lang/String;", androidx.car.app.CarContext.CAR_SERVICE, "Landroid/car/Car;", "carPropertyCallback", "com/j5evo/carlink/vehicle/VehicleTelemetryManager$carPropertyCallback$1", "Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$carPropertyCallback$1;", "carPropertyManager", "Landroid/car/hardware/property/CarPropertyManager;", "currentAutoHold", "getCurrentAutoHold", "currentDriveMode", "getCurrentDriveMode", "currentGearName", "currentRegenLevel", "getCurrentRegenLevel", "currentSpeedKmh", "", "fastChargingStatus", "getFastChargingStatus", "headlampMode", "getHeadlampMode", "isConnected", "", "isDoorFlOpen", "()Z", "isDoorFrOpen", "isDoorRlOpen", "isDoorRrOpen", "isHazardLightOn", "isHoodOpen", "isLeftTurnSignalOn", "isNightModeOn", "isParkingBrakeOn", "isRightTurnSignalOn", "isTrunkOpen", "isV2lActive", "lastAcOn", "Ljava/lang/Boolean;", "lastCabinTemp", "", "Ljava/lang/Float;", "lastCapacityKwh", "lastFanSpeed", "Ljava/lang/Integer;", "lastFlPsi", "lastFrPsi", "lastHvacSetTemp", "lastRangeKm", "lastRlPsi", "lastRrPsi", "lastSocPercent", "lastSohPercent", "listener", "Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$VehicleTelemetryListener;", "mainHandler", "periodicPollingRunnable", "com/j5evo/carlink/vehicle/VehicleTelemetryManager$periodicPollingRunnable$1", "Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$periodicPollingRunnable$1;", "rawTurnSignalVal", "steeringFeel", "getSteeringFeel", "telemetryReceiver", "com/j5evo/carlink/vehicle/VehicleTelemetryManager$telemetryReceiver$1", "Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$telemetryReceiver$1;", "totalOdometerKm", "getTotalOdometerKm", "()F", "tripAKm", "getTripAKm", "tripBKm", "getTripBKm", "turnSignalState", "getTurnSignalState", "dispatchBattery", "", "dispatchHvac", "dispatchTpms", "getFullVehicleDiagnostics", "", "Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$VehicleDiagnosticItem;", "handlePropertyEvent", "value", "Landroid/car/hardware/CarPropertyValue;", "loadMockTelemetryFromAssets", "pollVehicleTelemetry", "readBooleanSafe", "manager", "propId", "defaultArea", "(Landroid/car/hardware/property/CarPropertyManager;II)Ljava/lang/Boolean;", "readFloatSafe", "(Landroid/car/hardware/property/CarPropertyManager;II)Ljava/lang/Float;", "readInitialProperties", "readIntSafe", "(Landroid/car/hardware/property/CarPropertyManager;II)Ljava/lang/Integer;", "registerProperties", "setListener", "start", "stop", "updateGear", "gearInt", "updateGearByName", "gearName", "updateGearFromChery", "cheryGear", "updateTurnSignalState", "Companion", "VehicleDiagnosticItem", "VehicleTelemetryListener", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VehicleTelemetryManager {
    public static final java.lang.String ACTION_VEHICLE_TELEMETRY = "com.j5evo.carlink.VEHICLE_TELEMETRY";
    public static final int CHERY_ZONE_DEFAULT = 16777216;
    public static final int GEAR_DRIVE = 8;
    public static final int GEAR_NEUTRAL = 1;
    public static final int GEAR_PARK = 4;
    public static final int GEAR_REVERSE = 2;
    public static final int PROP_CHERY_AC_ON = 557847213;
    public static final int PROP_CHERY_AIR_DIR = 557847220;
    public static final int PROP_CHERY_AUTO_HOLD = 557846992;
    public static final int PROP_CHERY_BRAKE_FEEL = 557847510;
    public static final int PROP_CHERY_DRIVE_MODE = 557846923;
    public static final int PROP_CHERY_FAN_SPEED = 557847208;
    public static final int PROP_CHERY_FAST_CHARGING = 557847256;
    public static final int PROP_CHERY_GEAR = 557846597;
    public static final int PROP_CHERY_RECIRC = 557847228;
    public static final int PROP_CHERY_REGEN_LEVEL = 557847253;
    public static final int PROP_CHERY_STEERING_FEEL = 557847511;
    public static final int PROP_CHERY_TEMP_CABIN = 557847079;
    public static final int PROP_CHERY_TEMP_DRIVER = 557847065;
    public static final int PROP_CHERY_TEMP_PASS = 557847069;
    public static final int PROP_CHERY_TRIP_A = 557847318;
    public static final int PROP_CHERY_TRIP_B = 557847320;
    public static final int PROP_CHERY_V2L = 557847257;
    public static final int PROP_HAZARD_LIGHTS_STATE = 289410563;
    public static final int PROP_HAZARD_LIGHTS_SWITCH = 289410579;
    public static final int PROP_ODOMETER = 557846595;
    public static final int PROP_ODOMETER_AOSP = 291504644;
    public static final int PROP_RANGE_RATED = 557846608;
    public static final int PROP_RANGE_REMAINING = 557846607;
    public static final int PROP_SOC_INT = 557847155;
    public static final int PROP_SOC_PRECISE = 557847234;
    public static final int PROP_SOC_PRECISE_ALT = 557847244;
    public static final int PROP_SOH_PERCENT = 557847243;
    public static final int PROP_TIRE_PRESSURE = 392168201;
    public static final int PROP_TURN_SIGNAL_STATE_ALT = 289410568;
    public static final int PROP_TURN_SIGNAL_STATE_AOSP = 289408008;
    private static final java.lang.String TAG = "VehicleTelemetry";
    private android.os.Handler backgroundHandler;
    private android.os.HandlerThread backgroundThread;
    private java.lang.String brakePedalFeel;
    private android.car.Car car;
    private android.location.LocationManager locationManager;
    private android.location.LocationListener locationListener;
    private final com.j5evo.carlink.vehicle.VehicleTelemetryManager$carPropertyCallback$1 carPropertyCallback;
    private android.car.hardware.property.CarPropertyManager carPropertyManager;
    private final android.content.Context context;
    private java.lang.String currentAutoHold;
    private java.lang.String currentDriveMode;
    private java.lang.String currentGearName;
    private java.lang.String currentRegenLevel;
    private int currentSpeedKmh;
    private java.lang.String fastChargingStatus;
    private java.lang.String headlampMode;
    private boolean isConnected;
    private boolean isDoorFlOpen;
    private boolean isDoorFrOpen;
    private boolean isDoorRlOpen;
    private boolean isDoorRrOpen;
    private boolean isHazardLightOn;
    private boolean isHoodOpen;
    private boolean isLeftTurnSignalOn;
    private boolean isNightModeOn;
    private boolean isParkingBrakeOn;
    private boolean isRightTurnSignalOn;
    private boolean isTrunkOpen;
    private boolean isV2lActive;
    private java.lang.Boolean lastAcOn;
    private java.lang.Float lastCabinTemp;
    private float lastCapacityKwh;
    private java.lang.Integer lastFanSpeed;
    private float lastFlPsi;
    private float lastFrPsi;
    private java.lang.Float lastHvacSetTemp;
    private int lastRangeKm;
    private float lastRlPsi;
    private float lastRrPsi;
    private float lastSocPercent;
    private int lastSohPercent;
    private com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener listener;
    private final android.os.Handler mainHandler;
    private final com.j5evo.carlink.vehicle.VehicleTelemetryManager$periodicPollingRunnable$1 periodicPollingRunnable;
    private int rawTurnSignalVal;
    private java.lang.String steeringFeel;
    private final com.j5evo.carlink.vehicle.VehicleTelemetryManager$telemetryReceiver$1 telemetryReceiver;
    private float totalOdometerKm;
    private float tripAKm;
    private float tripBKm;
    private java.lang.String turnSignalState;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VehicleTelemetryManager.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J0\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H&J5\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0010H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0010H&J0\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0010H&J(\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0010H\u0016J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0005H&¨\u0006+"}, d2 = {"Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$VehicleTelemetryListener;", "", "onBatteryChanged", "", "socPercent", "", "sohPercent", "rangeKm", "capacityKwh", "", "onDriveModeChanged", "driveMode", "", "onGearChanged", "gearName", "isPark", "", "isReverse", "isNeutral", "isDrive", "onHvacChanged", "setTempC", "cabinTempC", "fanSpeed", "isAcOn", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "onNightModeChanged", "isNightMode", "onParkingBrakeChanged", "isEngaged", "onTpmsChanged", "flPsi", "frPsi", "rlPsi", "rrPsi", "isNormal", "onTurnSignalChanged", "turnSignal", "isLeft", "isRight", "isHazard", "onVehicleSpeedChanged", "speedKmh", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface VehicleTelemetryListener {

        /* JADX INFO: compiled from: VehicleTelemetryManager.kt */
        @kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onDriveModeChanged(com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener, java.lang.String driveMode) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(driveMode, "driveMode");
            }

            public static void onTurnSignalChanged(com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener, java.lang.String turnSignal, boolean z, boolean z2, boolean z3) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(turnSignal, "turnSignal");
            }
        }

        void onBatteryChanged(int socPercent, int sohPercent, int rangeKm, float capacityKwh);

        void onDriveModeChanged(java.lang.String driveMode);

        void onGearChanged(java.lang.String gearName, boolean isPark, boolean isReverse, boolean isNeutral, boolean isDrive);

        void onHvacChanged(java.lang.Float setTempC, java.lang.Float cabinTempC, java.lang.Integer fanSpeed, java.lang.Boolean isAcOn);

        void onNightModeChanged(boolean isNightMode);

        void onParkingBrakeChanged(boolean isEngaged);

        void onTpmsChanged(float flPsi, float frPsi, float rlPsi, float rrPsi, boolean isNormal);

        void onTurnSignalChanged(java.lang.String turnSignal, boolean isLeft, boolean isRight, boolean isHazard);

        void onVehicleSpeedChanged(int speedKmh);
    }

    private static final float readInitialProperties$toPsi(float f) {
        float f2;
        if (f > 50.0f) {
            f2 = 0.145038f;
        } else {
            if (1.0f > f || f > 5.0f) {
                return f;
            }
            f2 = 14.5038f;
        }
        return f * f2;
    }

    public final java.lang.String getBrakePedalFeel() {
        return this.brakePedalFeel;
    }

    public final java.lang.String getCurrentAutoHold() {
        return this.currentAutoHold;
    }

    public final java.lang.String getCurrentDriveMode() {
        return this.currentDriveMode;
    }

    public final java.lang.String getCurrentRegenLevel() {
        return this.currentRegenLevel;
    }

    public final java.lang.String getFastChargingStatus() {
        return this.fastChargingStatus;
    }

    public final java.lang.String getHeadlampMode() {
        return this.headlampMode;
    }

    public final java.lang.String getSteeringFeel() {
        return this.steeringFeel;
    }

    public final float getTotalOdometerKm() {
        return this.totalOdometerKm;
    }

    public final float getTripAKm() {
        return this.tripAKm;
    }

    public final float getTripBKm() {
        return this.tripBKm;
    }

    public final java.lang.String getTurnSignalState() {
        return this.turnSignalState;
    }

    /* JADX INFO: renamed from: isDoorFlOpen, reason: from getter */
    public final boolean getIsDoorFlOpen() {
        return this.isDoorFlOpen;
    }

    /* JADX INFO: renamed from: isDoorFrOpen, reason: from getter */
    public final boolean getIsDoorFrOpen() {
        return this.isDoorFrOpen;
    }

    /* JADX INFO: renamed from: isDoorRlOpen, reason: from getter */
    public final boolean getIsDoorRlOpen() {
        return this.isDoorRlOpen;
    }

    /* JADX INFO: renamed from: isDoorRrOpen, reason: from getter */
    public final boolean getIsDoorRrOpen() {
        return this.isDoorRrOpen;
    }

    /* JADX INFO: renamed from: isHazardLightOn, reason: from getter */
    public final boolean getIsHazardLightOn() {
        return this.isHazardLightOn;
    }

    /* JADX INFO: renamed from: isHoodOpen, reason: from getter */
    public final boolean getIsHoodOpen() {
        return this.isHoodOpen;
    }

    /* JADX INFO: renamed from: isLeftTurnSignalOn, reason: from getter */
    public final boolean getIsLeftTurnSignalOn() {
        return this.isLeftTurnSignalOn;
    }

    /* JADX INFO: renamed from: isRightTurnSignalOn, reason: from getter */
    public final boolean getIsRightTurnSignalOn() {
        return this.isRightTurnSignalOn;
    }

    /* JADX INFO: renamed from: isTrunkOpen, reason: from getter */
    public final boolean getIsTrunkOpen() {
        return this.isTrunkOpen;
    }

    /* JADX INFO: renamed from: isV2lActive, reason: from getter */
    public final boolean getIsV2lActive() {
        return this.isV2lActive;
    }

    /* JADX WARN: Type inference failed for: r2v26, types: [com.j5evo.carlink.vehicle.VehicleTelemetryManager$telemetryReceiver$1] */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.j5evo.carlink.vehicle.VehicleTelemetryManager$periodicPollingRunnable$1] */
    public VehicleTelemetryManager(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.currentGearName = "P";
        this.isParkingBrakeOn = true;
        this.lastHvacSetTemp = java.lang.Float.valueOf(25.0f);
        this.lastCabinTemp = java.lang.Float.valueOf(26.0f);
        this.lastFanSpeed = 0;
        this.lastAcOn = false;
        this.lastSocPercent = 59.0f;
        this.lastSohPercent = 100;
        this.lastRangeKm = 272;
        this.lastCapacityKwh = 62.0f;
        this.lastFlPsi = 29.0f;
        this.lastFrPsi = 29.0f;
        this.lastRlPsi = 29.0f;
        this.lastRrPsi = 29.0f;
        this.currentDriveMode = "NORMAL";
        this.currentRegenLevel = "MEDIUM";
        this.currentAutoHold = "STANDBY";
        this.brakePedalFeel = "COMFORT";
        this.steeringFeel = "LIGHT";
        this.totalOdometerKm = 1842.0f;
        this.tripAKm = 124.5f;
        this.tripBKm = 450.2f;
        this.fastChargingStatus = "NO_CHARGING";
        this.headlampMode = "AUTO";
        this.turnSignalState = "NONE";
        this.telemetryReceiver = new android.content.BroadcastReceiver() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$telemetryReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context ctx, android.content.Intent intent) {
                if (intent == null) {
                    return;
                }
                if (intent.hasExtra("gear")) {
                    java.lang.String stringExtra = intent.getStringExtra("gear");
                    if (stringExtra == null) {
                        int intExtra = intent.getIntExtra("gear", 4);
                        if (intExtra == 1) {
                            stringExtra = "N";
                        } else if (intExtra != 2) {
                            stringExtra = (intExtra == 4 || intExtra != 8) ? "P" : "D";
                        } else {
                            stringExtra = "R";
                        }
                    }
                    this.this$0.updateGearByName(stringExtra);
                }
                if (intent.hasExtra("soc")) {
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager = this.this$0;
                    vehicleTelemetryManager.lastSocPercent = intent.getIntExtra("soc", (int) vehicleTelemetryManager.lastSocPercent);
                }
                if (intent.hasExtra("soh")) {
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager2 = this.this$0;
                    vehicleTelemetryManager2.lastSohPercent = intent.getIntExtra("soh", vehicleTelemetryManager2.lastSohPercent);
                }
                if (intent.hasExtra("range")) {
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager3 = this.this$0;
                    vehicleTelemetryManager3.lastRangeKm = intent.getIntExtra("range", vehicleTelemetryManager3.lastRangeKm);
                }
                if (intent.hasExtra("capacity")) {
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager4 = this.this$0;
                    vehicleTelemetryManager4.lastCapacityKwh = intent.getFloatExtra("capacity", vehicleTelemetryManager4.lastCapacityKwh);
                }
                this.this$0.dispatchBattery();
                if (intent.hasExtra("fl") || intent.hasExtra("fr") || intent.hasExtra("fl_psi")) {
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager5 = this.this$0;
                    vehicleTelemetryManager5.lastFlPsi = intent.getFloatExtra("fl_psi", intent.getFloatExtra("fl", vehicleTelemetryManager5.lastFlPsi));
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager6 = this.this$0;
                    vehicleTelemetryManager6.lastFrPsi = intent.getFloatExtra("fr_psi", intent.getFloatExtra("fr", vehicleTelemetryManager6.lastFrPsi));
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager7 = this.this$0;
                    vehicleTelemetryManager7.lastRlPsi = intent.getFloatExtra("rl_psi", intent.getFloatExtra("rl", vehicleTelemetryManager7.lastRlPsi));
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager8 = this.this$0;
                    vehicleTelemetryManager8.lastRrPsi = intent.getFloatExtra("rr_psi", intent.getFloatExtra("rr", vehicleTelemetryManager8.lastRrPsi));
                    this.this$0.dispatchTpms();
                }
                if (intent.hasExtra("ac_temp")) {
                    this.this$0.lastHvacSetTemp = java.lang.Float.valueOf(intent.getFloatExtra("ac_temp", 25.0f));
                    this.this$0.lastFanSpeed = java.lang.Integer.valueOf(intent.getIntExtra("fan", 1));
                    this.this$0.lastAcOn = java.lang.Boolean.valueOf(intent.getBooleanExtra("ac_on", true));
                    this.this$0.dispatchHvac();
                }
            }
        };
        this.periodicPollingRunnable = new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$periodicPollingRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.isConnected) {
                    this.this$0.pollVehicleTelemetry();
                }
                android.os.Handler handler = this.this$0.backgroundHandler;
                if (handler != null) {
                    handler.postDelayed(this, 1000L);
                }
            }
        };
        this.carPropertyCallback = new com.j5evo.carlink.vehicle.VehicleTelemetryManager$carPropertyCallback$1(this);
    }

    public final void setListener(com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener listener) {
        this.listener = listener;
        if (listener != null) {
            java.lang.String str = this.currentGearName;
            listener.onGearChanged(str, kotlin.jvm.internal.Intrinsics.areEqual(str, "P"), kotlin.jvm.internal.Intrinsics.areEqual(this.currentGearName, "R"), kotlin.jvm.internal.Intrinsics.areEqual(this.currentGearName, "N"), kotlin.jvm.internal.Intrinsics.areEqual(this.currentGearName, "D"));
            listener.onParkingBrakeChanged(this.isParkingBrakeOn);
            listener.onNightModeChanged(this.isNightModeOn);
            listener.onHvacChanged(this.lastHvacSetTemp, this.lastCabinTemp, this.lastFanSpeed, this.lastAcOn);
            listener.onBatteryChanged(java.lang.Math.round(this.lastSocPercent), this.lastSohPercent, this.lastRangeKm, this.lastCapacityKwh);
            listener.onTpmsChanged(this.lastFlPsi, this.lastFrPsi, this.lastRlPsi, this.lastRrPsi, true);
            listener.onVehicleSpeedChanged(this.currentSpeedKmh);
            listener.onTurnSignalChanged(this.turnSignalState, this.isLeftTurnSignalOn, this.isRightTurnSignalOn, this.isHazardLightOn);
            listener.onDriveModeChanged(this.currentDriveMode);
        }
    }

    public final void start() {
        android.content.Context applicationContext;
        if (this.isConnected) {
            return;
        }
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("VehicleTelemetryWorker");
        handlerThread.start();
        this.backgroundThread = handlerThread;
        android.os.HandlerThread handlerThread2 = this.backgroundThread;
        kotlin.jvm.internal.Intrinsics.checkNotNull(handlerThread2);
        this.backgroundHandler = new android.os.Handler(handlerThread2.getLooper());
        try {
            android.content.IntentFilter intentFilter = new android.content.IntentFilter(ACTION_VEHICLE_TELEMETRY);
            if (android.os.Build.VERSION.SDK_INT >= 33) {
                this.context.registerReceiver(this.telemetryReceiver, intentFilter, 2);
            } else {
                this.context.registerReceiver(this.telemetryReceiver, intentFilter);
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "Could not register telemetry receiver: " + th.getMessage());
        }
        try {
            try {
                applicationContext = this.context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = this.context;
                }
            } catch (java.lang.Throwable unused) {
                applicationContext = this.context;
            }
            this.car = android.car.Car.createCar(applicationContext, null, 0L, new android.car.Car.CarServiceLifecycleListener() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda7
                @Override // android.car.Car.CarServiceLifecycleListener
                public final void onLifecycleChanged(android.car.Car car, boolean z) {
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager.start$lambda$3(this.f$0, car, z);
                }
            });
        } catch (java.lang.Throwable th2) {
            android.util.Log.w(TAG, "Car service not available on this device: " + th2.getMessage());
            loadMockTelemetryFromAssets();
        }
        this.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager.start$lambda$4(this.f$0);
            }
        }, 2500L);
        try {
            java.lang.Object locService = this.context.getSystemService("location");
            if (locService instanceof android.location.LocationManager) {
                this.locationManager = (android.location.LocationManager) locService;
                this.locationListener = new android.location.LocationListener() {
                    @Override
                    public void onLocationChanged(android.location.Location location) {
                        if (location != null && location.hasSpeed()) {
                            final int speedKmh = java.lang.Math.round(location.getSpeed() * 3.6f);
                            if (VehicleTelemetryManager.this.currentSpeedKmh != speedKmh) {
                                VehicleTelemetryManager.this.currentSpeedKmh = speedKmh;
                                VehicleTelemetryManager.this.mainHandler.post(new java.lang.Runnable() {
                                    @Override
                                    public void run() {
                                        VehicleTelemetryManager.VehicleTelemetryListener l = VehicleTelemetryManager.this.listener;
                                        if (l != null) {
                                            l.onVehicleSpeedChanged(speedKmh);
                                        }
                                    }
                                });
                            }
                        }
                    }
                    @Override
                    public void onStatusChanged(java.lang.String provider, int status, android.os.Bundle extras) {}
                    @Override
                    public void onProviderEnabled(java.lang.String provider) {}
                    @Override
                    public void onProviderDisabled(java.lang.String provider) {}
                };
                if (androidx.core.content.ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_FINE_LOCATION") == 0 ||
                    androidx.core.content.ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    if (this.locationManager.isProviderEnabled(android.location.LocationManager.GPS_PROVIDER)) {
                        this.locationManager.requestLocationUpdates(android.location.LocationManager.GPS_PROVIDER, 1000L, 0.5f, this.locationListener, android.os.Looper.getMainLooper());
                        android.util.Log.i(TAG, "GPS speed telemetry active on Wuling Almaz Head Unit.");
                    } else if (this.locationManager.isProviderEnabled(android.location.LocationManager.NETWORK_PROVIDER)) {
                        this.locationManager.requestLocationUpdates(android.location.LocationManager.NETWORK_PROVIDER, 1000L, 0.5f, this.locationListener, android.os.Looper.getMainLooper());
                    }
                }
            }
        } catch (java.lang.Throwable locEx) {
            android.util.Log.w(TAG, "Location/GPS speed provider initialization: " + locEx.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$3(final com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0, android.car.Car car, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            try {
                java.lang.Object carManager = car.getCarManager("property");
                this$0.carPropertyManager = carManager instanceof android.car.hardware.property.CarPropertyManager ? (android.car.hardware.property.CarPropertyManager) carManager : null;
                this$0.isConnected = true;
                android.util.Log.i(TAG, "Car service connected. Registering property listeners...");
                this$0.registerProperties();
                android.os.Handler handler = this$0.backgroundHandler;
                if (handler != null) {
                    handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.start$lambda$3$lambda$2(this.f$0);
                        }
                    });
                }
                android.os.Handler handler2 = this$0.backgroundHandler;
                if (handler2 != null) {
                    handler2.post(this$0.periodicPollingRunnable);
                }
            } catch (java.lang.Throwable th) {
                android.util.Log.e(TAG, "Failed to get CarPropertyManager", th);
                this$0.loadMockTelemetryFromAssets();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$3$lambda$2(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.readInitialProperties();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$4(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isConnected) {
            return;
        }
        android.util.Log.i(TAG, "Car service not connected after timeout. Loading mock telemetry profile for emulator.");
        this$0.loadMockTelemetryFromAssets();
    }

    static /* synthetic */ void registerProperties$safeRegister$default(android.car.hardware.property.CarPropertyManager carPropertyManager, com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager, int i, float f, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            f = 1.0f;
        }
        registerProperties$safeRegister(carPropertyManager, vehicleTelemetryManager, i, f);
    }

    private static final void registerProperties$safeRegister(android.car.hardware.property.CarPropertyManager carPropertyManager, com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager, int i, float f) {
        try {
            carPropertyManager.registerCallback(vehicleTelemetryManager.carPropertyCallback, i, f);
            android.util.Log.d(TAG, "Registered property 0x" + java.lang.Integer.toHexString(i));
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "Could not register property 0x" + java.lang.Integer.toHexString(i) + ": " + th.getMessage());
        }
    }

    private final void registerProperties() {
        android.car.hardware.property.CarPropertyManager carPropertyManager = this.carPropertyManager;
        if (carPropertyManager == null) {
            return;
        }
        registerProperties$safeRegister(carPropertyManager, this, 291504647, 5.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_GEAR, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 289408000, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 289408001, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 287310850, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 287310855, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_AC_ON, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_FAN_SPEED, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_TEMP_DRIVER, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_TEMP_PASS, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_TEMP_CABIN, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_AIR_DIR, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_CHERY_RECIRC, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 358614275, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 358614274, 1.0f);
        registerProperties$safeRegister(carPropertyManager, this, 356517120, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, 354419973, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_SOC_PRECISE, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_SOC_PRECISE_ALT, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_SOC_INT, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_RANGE_REMAINING, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_RANGE_RATED, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_SOH_PERCENT, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_TIRE_PRESSURE, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_HAZARD_LIGHTS_STATE, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_HAZARD_LIGHTS_SWITCH, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_TURN_SIGNAL_STATE_AOSP, 0.0f);
        registerProperties$safeRegister(carPropertyManager, this, PROP_TURN_SIGNAL_STATE_ALT, 0.0f);
    }

    static /* synthetic */ java.lang.Integer readIntSafe$default(com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager, android.car.hardware.property.CarPropertyManager carPropertyManager, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 16777216;
        }
        return vehicleTelemetryManager.readIntSafe(carPropertyManager, i, i2);
    }

    private final java.lang.Integer readIntSafe(android.car.hardware.property.CarPropertyManager manager, int propId, int defaultArea) {
        try {
            return java.lang.Integer.valueOf(manager.getIntProperty(propId, defaultArea));
        } catch (java.lang.Throwable unused) {
            try {
                return java.lang.Integer.valueOf(manager.getIntProperty(propId, 0));
            } catch (java.lang.Throwable unused2) {
                return null;
            }
        }
    }

    static /* synthetic */ java.lang.Float readFloatSafe$default(com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager, android.car.hardware.property.CarPropertyManager carPropertyManager, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 16777216;
        }
        return vehicleTelemetryManager.readFloatSafe(carPropertyManager, i, i2);
    }

    private final java.lang.Float readFloatSafe(android.car.hardware.property.CarPropertyManager manager, int propId, int defaultArea) {
        try {
            return java.lang.Float.valueOf(manager.getFloatProperty(propId, defaultArea));
        } catch (java.lang.Throwable unused) {
            try {
                return java.lang.Float.valueOf(manager.getFloatProperty(propId, 0));
            } catch (java.lang.Throwable unused2) {
                return null;
            }
        }
    }

    static /* synthetic */ java.lang.Boolean readBooleanSafe$default(com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager, android.car.hardware.property.CarPropertyManager carPropertyManager, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 16777216;
        }
        return vehicleTelemetryManager.readBooleanSafe(carPropertyManager, i, i2);
    }

    private final java.lang.Boolean readBooleanSafe(android.car.hardware.property.CarPropertyManager manager, int propId, int defaultArea) {
        try {
            return java.lang.Boolean.valueOf(manager.getBooleanProperty(propId, defaultArea));
        } catch (java.lang.Throwable unused) {
            try {
                return java.lang.Boolean.valueOf(manager.getBooleanProperty(propId, 0));
            } catch (java.lang.Throwable unused2) {
                return null;
            }
        }
    }

    private final void readInitialProperties() {
        android.car.hardware.property.CarPropertyManager carPropertyManager = this.carPropertyManager;
        if (carPropertyManager == null) {
            return;
        }
        try {
            java.lang.Float floatSafe = readFloatSafe(carPropertyManager, 291504647, 0);
            float fFloatValue = floatSafe != null ? floatSafe.floatValue() : -1.0f;
            if (fFloatValue >= 0.0f) {
                final int i = (int) (fFloatValue * 3.6f);
                this.currentSpeedKmh = i;
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$5(this.f$0, i);
                    }
                });
            }
        } catch (java.lang.Throwable unused) {
        }
        boolean z = true;
        try {
            final java.lang.Integer intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
            if (intSafe$default != null && new kotlin.ranges.IntRange(1, 4).contains(intSafe$default.intValue())) {
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$6(this.f$0, intSafe$default);
                    }
                });
            } else {
                final java.lang.Integer intSafe = readIntSafe(carPropertyManager, 289408000, 0);
                if (intSafe == null) {
                    intSafe = readIntSafe(carPropertyManager, 289408001, 0);
                }
                if (intSafe != null) {
                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$7(this.f$0, intSafe);
                        }
                    });
                }
            }
        } catch (java.lang.Throwable unused2) {
        }
        try {
            java.lang.Boolean booleanSafe = readBooleanSafe(carPropertyManager, 287310850, 0);
            if (booleanSafe != null) {
                this.isParkingBrakeOn = booleanSafe.booleanValue();
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$8(this.f$0);
                    }
                });
            }
        } catch (java.lang.Throwable unused3) {
        }
        try {
            java.lang.Boolean booleanSafe2 = readBooleanSafe(carPropertyManager, 287310855, 0);
            if (booleanSafe2 != null) {
                this.isNightModeOn = booleanSafe2.booleanValue();
                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$9(this.f$0);
                    }
                });
            }
        } catch (java.lang.Throwable unused4) {
        }
        try {
            java.lang.Integer intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AC_ON, 0, 4, null);
            if (intSafe$default2 != null) {
                this.lastAcOn = java.lang.Boolean.valueOf(intSafe$default2.intValue() == 1);
            } else {
                java.lang.Boolean booleanSafe3 = readBooleanSafe(carPropertyManager, 354419973, 0);
                if (booleanSafe3 != null) {
                    this.lastAcOn = booleanSafe3;
                }
            }
        } catch (java.lang.Throwable unused5) {
        }
        try {
            java.lang.Integer intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAN_SPEED, 0, 4, null);
            if (intSafe$default3 == null || !new kotlin.ranges.IntRange(0, 10).contains(intSafe$default3.intValue())) {
                java.lang.Integer intSafe2 = readIntSafe(carPropertyManager, 356517120, 117);
                if (intSafe2 != null && new kotlin.ranges.IntRange(0, 10).contains(intSafe2.intValue())) {
                    this.lastFanSpeed = intSafe2;
                }
            } else {
                this.lastFanSpeed = intSafe$default3;
            }
        } catch (java.lang.Throwable unused6) {
        }
        try {
            java.lang.Integer intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TEMP_DRIVER, 0, 4, null);
            if (intSafe$default4 != null && intSafe$default4.intValue() > 0) {
                this.lastHvacSetTemp = intSafe$default4.intValue() > 50 ? java.lang.Float.valueOf(intSafe$default4.intValue() / 10.0f) : java.lang.Float.valueOf(intSafe$default4.intValue());
            } else {
                java.lang.Float floatSafe2 = readFloatSafe(carPropertyManager, 358614275, 49);
                if (floatSafe2 != null && kotlin.ranges.RangesKt.rangeTo(10.0f, 40.0f).contains(floatSafe2)) {
                    this.lastHvacSetTemp = floatSafe2;
                }
            }
        } catch (java.lang.Throwable unused7) {
        }
        try {
            java.lang.Integer intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TEMP_CABIN, 0, 4, null);
            if (intSafe$default5 != null && intSafe$default5.intValue() > 0) {
                this.lastCabinTemp = intSafe$default5.intValue() > 50 ? java.lang.Float.valueOf(intSafe$default5.intValue() / 10.0f) : java.lang.Float.valueOf(intSafe$default5.intValue());
            } else {
                java.lang.Float floatSafe3 = readFloatSafe(carPropertyManager, 358614274, 0);
                if (floatSafe3 != null && kotlin.ranges.RangesKt.rangeTo(-20.0f, 60.0f).contains(floatSafe3)) {
                    this.lastCabinTemp = floatSafe3;
                }
            }
        } catch (java.lang.Throwable unused8) {
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$10(this.f$0);
            }
        });
        try {
            float floatProperty = carPropertyManager.getFloatProperty(PROP_TIRE_PRESSURE, 1);
            float floatProperty2 = carPropertyManager.getFloatProperty(PROP_TIRE_PRESSURE, 2);
            float floatProperty3 = carPropertyManager.getFloatProperty(PROP_TIRE_PRESSURE, 4);
            float floatProperty4 = carPropertyManager.getFloatProperty(PROP_TIRE_PRESSURE, 8);
            if (floatProperty > 0.0f) {
                this.lastFlPsi = readInitialProperties$toPsi(floatProperty);
            }
            if (floatProperty2 > 0.0f) {
                this.lastFrPsi = readInitialProperties$toPsi(floatProperty2);
            }
            if (floatProperty3 > 0.0f) {
                this.lastRlPsi = readInitialProperties$toPsi(floatProperty3);
            }
            if (floatProperty4 > 0.0f) {
                this.lastRrPsi = readInitialProperties$toPsi(floatProperty4);
            }
        } catch (java.lang.Throwable unused9) {
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$11(this.f$0);
            }
        });
        try {
            java.lang.Integer intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_RANGE_REMAINING, 0, 4, null);
            if (intSafe$default6 != null && intSafe$default6.intValue() > 0) {
                this.lastRangeKm = intSafe$default6.intValue();
            } else {
                java.lang.Float floatSafe4 = readFloatSafe(carPropertyManager, 291504904, 0);
                if (floatSafe4 != null && floatSafe4.floatValue() > 0.0f) {
                    this.lastRangeKm = (int) (floatSafe4.floatValue() / 1000.0f);
                }
            }
            java.lang.Integer intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE, 0, 4, null);
            if (intSafe$default7 == null) {
                intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE_ALT, 0, 4, null);
            }
            if (intSafe$default7 != null && intSafe$default7.intValue() > 0) {
                this.lastSocPercent = intSafe$default7.intValue() > 100 ? intSafe$default7.intValue() / 100.0f : intSafe$default7.intValue();
            } else {
                java.lang.Integer intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_SOC_INT, 0, 4, null);
                if (intSafe$default8 == null) {
                    intSafe$default8 = readIntSafe$default(this, carPropertyManager, 557846828, 0, 4, null);
                }
                if (intSafe$default8 != null && new kotlin.ranges.IntRange(1, 100).contains(intSafe$default8.intValue())) {
                    this.lastSocPercent = intSafe$default8.intValue();
                }
            }
            java.lang.Integer intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_SOH_PERCENT, 0, 4, null);
            if (intSafe$default9 != null && new kotlin.ranges.IntRange(1, 100).contains(intSafe$default9.intValue())) {
                this.lastSohPercent = intSafe$default9.intValue();
            }
        } catch (java.lang.Throwable unused10) {
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager.readInitialProperties$lambda$12(this.f$0);
            }
        });
        try {
            java.lang.Integer intSafe3 = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
            if (intSafe3 == null) {
                intSafe3 = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
            }
            if (intSafe3 != null) {
                if (intSafe3.intValue() != 1) {
                    z = false;
                }
                this.isHazardLightOn = z;
            }
            java.lang.Integer intSafe4 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
            if (intSafe4 == null) {
                intSafe4 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
            }
            if (intSafe4 != null) {
                this.rawTurnSignalVal = intSafe4.intValue();
            }
            updateTurnSignalState();
        } catch (java.lang.Throwable unused11) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$5(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this$0.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onVehicleSpeedChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$6(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0, java.lang.Integer num) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateGearFromChery(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$7(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0, java.lang.Integer num) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateGear(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$8(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this$0.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onParkingBrakeChanged(this$0.isParkingBrakeOn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$9(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this$0.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onNightModeChanged(this$0.isNightModeOn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$10(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dispatchHvac();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$11(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dispatchTpms();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readInitialProperties$lambda$12(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dispatchBattery();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:119:0x0195  */
    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:123:0x019b  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a9  */
    public final void handlePropertyEvent(android.car.hardware.CarPropertyValue<?> value) {
        int areaId;
        float f;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        boolean zBooleanValue = false;
        switch (value.getPropertyId()) {
            case 287310850:
                java.lang.Object value2 = value.getValue();
                if (value2 instanceof java.lang.Boolean) {
                    zBooleanValue = ((java.lang.Boolean) value2).booleanValue();
                } else if ((value2 instanceof java.lang.Number) && ((java.lang.Number) value2).intValue() == 1) {
                    zBooleanValue = true;
                }
                if (this.isParkingBrakeOn != zBooleanValue) {
                    this.isParkingBrakeOn = zBooleanValue;
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this.listener;
                    if (vehicleTelemetryListener != null) {
                        vehicleTelemetryListener.onParkingBrakeChanged(zBooleanValue);
                    }
                }
                break;
            case 287310855:
                java.lang.Object value3 = value.getValue();
                if (value3 instanceof java.lang.Boolean) {
                    zBooleanValue = ((java.lang.Boolean) value3).booleanValue();
                } else if ((value3 instanceof java.lang.Number) && ((java.lang.Number) value3).intValue() == 1) {
                    zBooleanValue = true;
                }
                if (this.isNightModeOn != zBooleanValue) {
                    this.isNightModeOn = zBooleanValue;
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener2 = this.listener;
                    if (vehicleTelemetryListener2 != null) {
                        vehicleTelemetryListener2.onNightModeChanged(zBooleanValue);
                    }
                }
                break;
            case 289408000:
            case 289408001:
                java.lang.Object value4 = value.getValue();
                java.lang.Number number = value4 instanceof java.lang.Number ? (java.lang.Number) value4 : null;
                if (number != null) {
                    updateGear(number.intValue());
                }
                break;
            case PROP_TURN_SIGNAL_STATE_AOSP /* 289408008 */:
            case PROP_TURN_SIGNAL_STATE_ALT /* 289410568 */:
                java.lang.Object value5 = value.getValue();
                java.lang.Number number2 = value5 instanceof java.lang.Number ? (java.lang.Number) value5 : null;
                if (number2 != null) {
                    this.rawTurnSignalVal = number2.intValue();
                    updateTurnSignalState();
                }
                break;
            case PROP_HAZARD_LIGHTS_STATE /* 289410563 */:
            case PROP_HAZARD_LIGHTS_SWITCH /* 289410579 */:
                java.lang.Object value6 = value.getValue();
                java.lang.Number number3 = value6 instanceof java.lang.Number ? (java.lang.Number) value6 : null;
                if (number3 != null) {
                    this.isHazardLightOn = number3.intValue() == 1;
                    updateTurnSignalState();
                }
                break;
            case 291504647:
                java.lang.Object value7 = value.getValue();
                java.lang.Number number4 = value7 instanceof java.lang.Number ? (java.lang.Number) value7 : null;
                int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) ((number4 != null ? number4.floatValue() : 0.0f) * 3.6f), 0);
                if (this.currentSpeedKmh != iCoerceAtLeast) {
                    this.currentSpeedKmh = iCoerceAtLeast;
                    com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener3 = this.listener;
                    if (vehicleTelemetryListener3 != null) {
                        vehicleTelemetryListener3.onVehicleSpeedChanged(iCoerceAtLeast);
                    }
                }
                break;
            case 291504904:
                java.lang.Object value8 = value.getValue();
                java.lang.Number number5 = value8 instanceof java.lang.Number ? (java.lang.Number) value8 : null;
                if (number5 != null) {
                    float fFloatValue = number5.floatValue();
                    if (fFloatValue > 0.0f) {
                        this.lastRangeKm = (int) (fFloatValue / 1000.0f);
                        dispatchBattery();
                    }
                }
                break;
            case 354419973:
                java.lang.Object value9 = value.getValue();
                if (value9 instanceof java.lang.Boolean) {
                    zBooleanValue = ((java.lang.Boolean) value9).booleanValue();
                } else if ((value9 instanceof java.lang.Number) && ((java.lang.Number) value9).intValue() == 1) {
                    zBooleanValue = true;
                }
                this.lastAcOn = java.lang.Boolean.valueOf(zBooleanValue);
                dispatchHvac();
                break;
            case 356517120:
                java.lang.Object value10 = value.getValue();
                java.lang.Number number6 = value10 instanceof java.lang.Number ? (java.lang.Number) value10 : null;
                java.lang.Integer numValueOf = number6 != null ? java.lang.Integer.valueOf(number6.intValue()) : null;
                if (numValueOf != null && new kotlin.ranges.IntRange(0, 10).contains(numValueOf.intValue())) {
                    this.lastFanSpeed = numValueOf;
                    dispatchHvac();
                    break;
                }
                break;
            case 358614274:
                java.lang.Object value11 = value.getValue();
                java.lang.Number number7 = value11 instanceof java.lang.Number ? (java.lang.Number) value11 : null;
                java.lang.Float fValueOf = number7 != null ? java.lang.Float.valueOf(number7.floatValue()) : null;
                if (fValueOf != null && kotlin.ranges.RangesKt.rangeTo(-20.0f, 60.0f).contains(fValueOf)) {
                    this.lastCabinTemp = fValueOf;
                    dispatchHvac();
                    break;
                }
                break;
            case 358614275:
                java.lang.Object value12 = value.getValue();
                java.lang.Number number8 = value12 instanceof java.lang.Number ? (java.lang.Number) value12 : null;
                java.lang.Float fValueOf2 = number8 != null ? java.lang.Float.valueOf(number8.floatValue()) : null;
                if (fValueOf2 != null && kotlin.ranges.RangesKt.rangeTo(10.0f, 40.0f).contains(fValueOf2)) {
                    this.lastHvacSetTemp = fValueOf2;
                    dispatchHvac();
                    break;
                }
                break;
            case PROP_TIRE_PRESSURE /* 392168201 */:
                java.lang.Object value13 = value.getValue();
                java.lang.Number number9 = value13 instanceof java.lang.Number ? (java.lang.Number) value13 : null;
                if (number9 != null) {
                    float fFloatValue2 = number9.floatValue();
                    if (fFloatValue2 <= 50.0f) {
                        f = (1.0f <= fFloatValue2 && fFloatValue2 <= 5.0f) ? 14.5038f : 0.145038f;
                        areaId = value.getAreaId();
                        if (areaId != 1) {
                            this.lastFlPsi = fFloatValue2;
                        } else if (areaId != 2) {
                            this.lastFrPsi = fFloatValue2;
                        } else if (areaId != 4) {
                            this.lastRlPsi = fFloatValue2;
                        } else if (areaId == 8) {
                            this.lastRrPsi = fFloatValue2;
                        }
                        dispatchTpms();
                        break;
                    }
                    fFloatValue2 *= f;
                    areaId = value.getAreaId();
                    if (areaId != 1) {
                        this.lastFlPsi = fFloatValue2;
                    } else if (areaId != 2) {
                        this.lastFrPsi = fFloatValue2;
                    } else if (areaId != 4) {
                        this.lastRlPsi = fFloatValue2;
                    } else if (areaId == 8) {
                        this.lastRrPsi = fFloatValue2;
                    }
                    dispatchTpms();
                }
                break;
            case PROP_CHERY_GEAR /* 557846597 */:
                java.lang.Object value14 = value.getValue();
                java.lang.Number number10 = value14 instanceof java.lang.Number ? (java.lang.Number) value14 : null;
                if (number10 != null) {
                    updateGearFromChery(number10.intValue());
                }
                break;
            case PROP_RANGE_REMAINING /* 557846607 */:
                java.lang.Object value15 = value.getValue();
                java.lang.Number number11 = value15 instanceof java.lang.Number ? (java.lang.Number) value15 : null;
                if (number11 != null && (iIntValue = number11.intValue()) > 0) {
                    this.lastRangeKm = iIntValue;
                    dispatchBattery();
                    break;
                }
                break;
            case PROP_RANGE_RATED /* 557846608 */:
                java.lang.Object value16 = value.getValue();
                java.lang.Number number12 = value16 instanceof java.lang.Number ? (java.lang.Number) value16 : null;
                if (number12 != null && (iIntValue2 = number12.intValue()) > 0 && this.lastRangeKm == 0) {
                    this.lastRangeKm = iIntValue2;
                    dispatchBattery();
                    break;
                }
                break;
            case PROP_CHERY_TEMP_DRIVER /* 557847065 */:
                java.lang.Object value17 = value.getValue();
                java.lang.Number number13 = value17 instanceof java.lang.Number ? (java.lang.Number) value17 : null;
                if (number13 != null) {
                    float fFloatValue3 = number13.floatValue();
                    if (fFloatValue3 > 0.0f) {
                        if (fFloatValue3 > 50.0f) {
                            fFloatValue3 /= 10.0f;
                        }
                        this.lastHvacSetTemp = java.lang.Float.valueOf(fFloatValue3);
                        dispatchHvac();
                    }
                }
                break;
            case PROP_CHERY_TEMP_CABIN /* 557847079 */:
                java.lang.Object value18 = value.getValue();
                java.lang.Number number14 = value18 instanceof java.lang.Number ? (java.lang.Number) value18 : null;
                if (number14 != null) {
                    float fFloatValue4 = number14.floatValue();
                    if (fFloatValue4 > 0.0f) {
                        if (fFloatValue4 > 50.0f) {
                            fFloatValue4 /= 10.0f;
                        }
                        this.lastCabinTemp = java.lang.Float.valueOf(fFloatValue4);
                        dispatchHvac();
                    }
                }
                break;
            case PROP_SOC_INT /* 557847155 */:
                java.lang.Object value19 = value.getValue();
                java.lang.Number number15 = value19 instanceof java.lang.Number ? (java.lang.Number) value19 : null;
                if (number15 != null && 1 <= (iIntValue3 = number15.intValue()) && iIntValue3 < 101) {
                    float f2 = this.lastSocPercent;
                    if (f2 == 0.0f || java.lang.Math.abs(f2 - iIntValue3) > 2.0f) {
                        this.lastSocPercent = iIntValue3;
                        dispatchBattery();
                        break;
                    }
                }
                break;
            case PROP_CHERY_FAN_SPEED /* 557847208 */:
                java.lang.Object value20 = value.getValue();
                java.lang.Number number16 = value20 instanceof java.lang.Number ? (java.lang.Number) value20 : null;
                if (number16 != null && (iIntValue4 = number16.intValue()) >= 0 && iIntValue4 < 11) {
                    this.lastFanSpeed = java.lang.Integer.valueOf(iIntValue4);
                    dispatchHvac();
                    break;
                }
                break;
            case PROP_CHERY_AC_ON /* 557847213 */:
                java.lang.Object value21 = value.getValue();
                java.lang.Number number17 = value21 instanceof java.lang.Number ? (java.lang.Number) value21 : null;
                if (number17 != null) {
                    this.lastAcOn = java.lang.Boolean.valueOf(number17.intValue() == 1);
                    dispatchHvac();
                }
                break;
            case PROP_SOC_PRECISE /* 557847234 */:
            case PROP_SOC_PRECISE_ALT /* 557847244 */:
                java.lang.Object value22 = value.getValue();
                java.lang.Number number18 = value22 instanceof java.lang.Number ? (java.lang.Number) value22 : null;
                if (number18 != null) {
                    float fFloatValue5 = number18.floatValue();
                    if (fFloatValue5 > 0.0f) {
                        if (fFloatValue5 > 100.0f) {
                            fFloatValue5 /= 100.0f;
                        }
                        this.lastSocPercent = fFloatValue5;
                        dispatchBattery();
                    }
                }
                break;
            case PROP_SOH_PERCENT /* 557847243 */:
                java.lang.Object value23 = value.getValue();
                java.lang.Number number19 = value23 instanceof java.lang.Number ? (java.lang.Number) value23 : null;
                if (number19 != null && 1 <= (iIntValue5 = number19.intValue()) && iIntValue5 < 101) {
                    this.lastSohPercent = iIntValue5;
                    dispatchBattery();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x01e3 A[DONT_INVERT, PHI: r10
  0x01e3: PHI (r10v5 boolean) = (r10v4 boolean), (r10v6 boolean), (r10v6 boolean), (r10v6 boolean) binds: [B:227:0x01e3, B:97:0x01c3, B:99:0x01d2, B:101:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fe A[Catch: all -> 0x0214, TryCatch #5 {all -> 0x0214, blocks: (B:107:0x01f8, B:109:0x01fe, B:111:0x020d), top: B:245:0x01f8 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0224 A[Catch: all -> 0x024e, TRY_LEAVE, TryCatch #9 {all -> 0x024e, blocks: (B:113:0x021e, B:115:0x0224, B:133:0x024c), top: B:253:0x021e }] */
    /* JADX WARN: Code duplicated, block: B:117:0x022a  */
    /* JADX WARN: Code duplicated, block: B:119:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0230 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0232 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0234  */
    /* JADX WARN: Code duplicated, block: B:124:0x0237  */
    /* JADX WARN: Code duplicated, block: B:127:0x023b  */
    /* JADX WARN: Code duplicated, block: B:128:0x023e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0241  */
    /* JADX WARN: Code duplicated, block: B:130:0x0244  */
    /* JADX WARN: Code duplicated, block: B:131:0x0247  */
    /* JADX WARN: Code duplicated, block: B:132:0x024a  */
    /* JADX WARN: Code duplicated, block: B:137:0x025c A[Catch: all -> 0x0270, TRY_LEAVE, TryCatch #0 {all -> 0x0270, blocks: (B:135:0x0256, B:137:0x025c, B:145:0x026e), top: B:236:0x0256 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0262  */
    /* JADX WARN: Code duplicated, block: B:141:0x0266 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x026c  */
    /* JADX WARN: Code duplicated, block: B:149:0x027e A[Catch: all -> 0x0292, TRY_LEAVE, TryCatch #3 {all -> 0x0292, blocks: (B:147:0x0278, B:149:0x027e, B:157:0x0290), top: B:241:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0284  */
    /* JADX WARN: Code duplicated, block: B:153:0x0288 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x028e  */
    /* JADX WARN: Code duplicated, block: B:161:0x029b A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02ae A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02bc A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x02d9 A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02e5 A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x02ec A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0301 A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x030d A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0314 A[Catch: all -> 0x031b, TryCatch #8 {all -> 0x031b, blocks: (B:159:0x0295, B:161:0x029b, B:163:0x02a4, B:169:0x02c9, B:171:0x02d9, B:173:0x02df, B:175:0x02e5, B:177:0x02f1, B:176:0x02ec, B:178:0x02f3, B:180:0x0301, B:182:0x0307, B:184:0x030d, B:186:0x0319, B:185:0x0314, B:164:0x02ae, B:166:0x02bc, B:168:0x02c2), top: B:251:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0329 A[Catch: all -> 0x035b, TRY_LEAVE, TryCatch #7 {all -> 0x035b, blocks: (B:188:0x0323, B:190:0x0329, B:200:0x0340, B:201:0x0342, B:203:0x0350, B:207:0x0359), top: B:249:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0331 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x0333 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0335 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0338  */
    /* JADX WARN: Code duplicated, block: B:198:0x033b  */
    /* JADX WARN: Code duplicated, block: B:199:0x033e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0350 A[Catch: all -> 0x035b, TryCatch #7 {all -> 0x035b, blocks: (B:188:0x0323, B:190:0x0329, B:200:0x0340, B:201:0x0342, B:203:0x0350, B:207:0x0359), top: B:249:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0356  */
    /* JADX WARN: Code duplicated, block: B:206:0x0358  */
    /* JADX WARN: Code duplicated, block: B:211:0x0364 A[Catch: all -> 0x0392, TryCatch #2 {all -> 0x0392, blocks: (B:209:0x035e, B:211:0x0364, B:213:0x036d, B:217:0x0375, B:218:0x0377, B:220:0x0380, B:222:0x0389, B:223:0x038f), top: B:239:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:213:0x036d A[Catch: all -> 0x0392, TryCatch #2 {all -> 0x0392, blocks: (B:209:0x035e, B:211:0x0364, B:213:0x036d, B:217:0x0375, B:218:0x0377, B:220:0x0380, B:222:0x0389, B:223:0x038f), top: B:239:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0373  */
    /* JADX WARN: Code duplicated, block: B:216:0x0374  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:220:0x0380 A[Catch: all -> 0x0392, TryCatch #2 {all -> 0x0392, blocks: (B:209:0x035e, B:211:0x0364, B:213:0x036d, B:217:0x0375, B:218:0x0377, B:220:0x0380, B:222:0x0389, B:223:0x038f), top: B:239:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0389 A[Catch: all -> 0x0392, TryCatch #2 {all -> 0x0392, blocks: (B:209:0x035e, B:211:0x0364, B:213:0x036d, B:217:0x0375, B:218:0x0377, B:220:0x0380, B:222:0x0389, B:223:0x038f), top: B:239:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0105 A[DONT_INVERT, PHI: r10
  0x0105: PHI (r10v12 boolean) = (r10v11 boolean), (r10v14 boolean), (r10v14 boolean), (r10v14 boolean) binds: [B:225:0x0105, B:50:0x00dc, B:52:0x00e2, B:58:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x011f A[Catch: all -> 0x01ef, TryCatch #10 {all -> 0x01ef, blocks: (B:64:0x0119, B:66:0x011f, B:68:0x0125, B:70:0x012d), top: B:255:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144 A[Catch: all -> 0x01e3, TryCatch #4 {all -> 0x01e3, blocks: (B:74:0x013e, B:76:0x0144, B:79:0x0154, B:81:0x015a, B:83:0x0160, B:85:0x016e, B:87:0x017c, B:96:0x01b7, B:98:0x01c5, B:100:0x01d4, B:102:0x01dc, B:84:0x0169, B:89:0x0180, B:91:0x018e, B:93:0x019d, B:95:0x01af), top: B:243:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0154 A[Catch: all -> 0x01e3, TryCatch #4 {all -> 0x01e3, blocks: (B:74:0x013e, B:76:0x0144, B:79:0x0154, B:81:0x015a, B:83:0x0160, B:85:0x016e, B:87:0x017c, B:96:0x01b7, B:98:0x01c5, B:100:0x01d4, B:102:0x01dc, B:84:0x0169, B:89:0x0180, B:91:0x018e, B:93:0x019d, B:95:0x01af), top: B:243:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0180 A[Catch: all -> 0x01e3, TryCatch #4 {all -> 0x01e3, blocks: (B:74:0x013e, B:76:0x0144, B:79:0x0154, B:81:0x015a, B:83:0x0160, B:85:0x016e, B:87:0x017c, B:96:0x01b7, B:98:0x01c5, B:100:0x01d4, B:102:0x01dc, B:84:0x0169, B:89:0x0180, B:91:0x018e, B:93:0x019d, B:95:0x01af), top: B:243:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:91:0x018e A[Catch: all -> 0x01e3, TryCatch #4 {all -> 0x01e3, blocks: (B:74:0x013e, B:76:0x0144, B:79:0x0154, B:81:0x015a, B:83:0x0160, B:85:0x016e, B:87:0x017c, B:96:0x01b7, B:98:0x01c5, B:100:0x01d4, B:102:0x01dc, B:84:0x0169, B:89:0x0180, B:91:0x018e, B:93:0x019d, B:95:0x01af), top: B:243:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01c5 A[Catch: all -> 0x01e3, TryCatch #4 {all -> 0x01e3, blocks: (B:74:0x013e, B:76:0x0144, B:79:0x0154, B:81:0x015a, B:83:0x0160, B:85:0x016e, B:87:0x017c, B:96:0x01b7, B:98:0x01c5, B:100:0x01d4, B:102:0x01dc, B:84:0x0169, B:89:0x0180, B:91:0x018e, B:93:0x019d, B:95:0x01af), top: B:243:0x013e }] */
    public final void pollVehicleTelemetry() {
        java.lang.Integer intSafe;
        java.lang.Integer intSafe2;
        java.lang.Integer intSafe$default;
        java.lang.Integer intSafe$default2;
        boolean z;
        int iIntValue;
        java.lang.String str;
        java.lang.Float floatSafe;
        java.lang.Integer intSafe$default3;
        java.lang.Integer intSafe$default4;
        java.lang.Integer intSafe$default5;
        float fIntValue;
        float fIntValue2;
        java.lang.Integer intSafe$default6;
        int iIntValue2;
        java.lang.String str2;
        java.lang.Integer intSafe$default7;
        int iIntValue3;
        java.lang.String str3;
        java.lang.Integer intSafe$default8;
        int iIntValue4;
        java.lang.String str4;
        java.lang.Integer intSafe$default9;
        java.lang.Integer intSafe$default10;
        boolean z2;
        java.lang.Integer intSafe$default11;
        java.lang.Integer intSafe$default12;
        java.lang.Integer intSafe$default13;
        boolean z3;
        android.car.hardware.property.CarPropertyManager carPropertyManager = this.carPropertyManager;
        if (carPropertyManager == null) {
            return;
        }
        boolean z4 = true;
        try {
            try {
                java.lang.Integer intSafe$default14 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AC_ON, 0, 4, null);
                if (intSafe$default14 != null) {
                    boolean z5 = intSafe$default14.intValue() == 1;
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastAcOn, java.lang.Boolean.valueOf(z5))) {
                        z3 = false;
                    } else {
                        this.lastAcOn = java.lang.Boolean.valueOf(z5);
                        z3 = true;
                    }
                } else {
                    java.lang.Boolean booleanSafe = readBooleanSafe(carPropertyManager, 354419973, 0);
                    if (booleanSafe == null || kotlin.jvm.internal.Intrinsics.areEqual(this.lastAcOn, booleanSafe)) {
                        z3 = false;
                    } else {
                        this.lastAcOn = booleanSafe;
                        z3 = true;
                    }
                }
                try {
                    try {
                        try {
                            try {
                                java.lang.Integer intSafe$default15 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAN_SPEED, 0, 4, null);
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (intSafe$default15 != null && new kotlin.ranges.IntRange(0, 10).contains(intSafe$default15.intValue())) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.lastFanSpeed, intSafe$default15)) {
                                                            this.lastFanSpeed = intSafe$default15;
                                                            z3 = true;
                                                        }
                                                        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda11
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$13(this.f$0);
                                                            }
                                                        });
                                                        intSafe$default10 = readIntSafe$default(this, carPropertyManager, PROP_RANGE_REMAINING, 0, 4, null);
                                                        if (intSafe$default10 != null) {
                                                            z2 = false;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        intSafe$default11 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE, 0, 4, null);
                                                        if (intSafe$default11 == null) {
                                                            intSafe$default11 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE_ALT, 0, 4, null);
                                                        }
                                                        if (intSafe$default11 == null) {
                                                            intSafe$default12 = readIntSafe$default(this, carPropertyManager, PROP_SOC_INT, 0, 4, null);
                                                            if (intSafe$default12 == null) {
                                                            }
                                                        } else {
                                                            intSafe$default12 = readIntSafe$default(this, carPropertyManager, PROP_SOC_INT, 0, 4, null);
                                                            if (intSafe$default12 == null) {
                                                            }
                                                        }
                                                        intSafe$default13 = readIntSafe$default(this, carPropertyManager, PROP_SOH_PERCENT, 0, 4, null);
                                                        if (intSafe$default13 == null) {
                                                            if (z2) {
                                                                this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                                    }
                                                                });
                                                            }
                                                        } else if (z2) {
                                                            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                                }
                                                            });
                                                        }
                                                        intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
                                                        if (intSafe$default9 != null) {
                                                            updateGearFromChery(intSafe$default9.intValue());
                                                        }
                                                        intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_DRIVE_MODE, 0, 4, null);
                                                        if (intSafe$default8 != null) {
                                                            iIntValue4 = intSafe$default8.intValue();
                                                            if (iIntValue4 != 0) {
                                                                str4 = "NORMAL";
                                                                if (iIntValue4 != 1) {
                                                                    if (iIntValue4 != 2) {
                                                                        str4 = "SPORT";
                                                                    } else if (iIntValue4 != 3) {
                                                                        str4 = "SNOW";
                                                                    } else if (iIntValue4 != 4) {
                                                                        str4 = "MUD";
                                                                    } else if (iIntValue4 != 5) {
                                                                        str4 = "OFF_ROAD";
                                                                    } else if (iIntValue4 == 7) {
                                                                        str4 = "SAND";
                                                                    }
                                                                }
                                                            } else {
                                                                str4 = "ECO";
                                                            }
                                                            this.currentDriveMode = str4;
                                                        }
                                                        intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_REGEN_LEVEL, 0, 4, null);
                                                        if (intSafe$default7 != null) {
                                                            iIntValue3 = intSafe$default7.intValue();
                                                            if (iIntValue3 != 1) {
                                                                str3 = "MEDIUM";
                                                                if (iIntValue3 != 2) {
                                                                    str3 = "HIGH";
                                                                }
                                                            } else {
                                                                str3 = "LOW";
                                                            }
                                                            this.currentRegenLevel = str3;
                                                        }
                                                        intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AUTO_HOLD, 0, 4, null);
                                                        if (intSafe$default6 != null) {
                                                            iIntValue2 = intSafe$default6.intValue();
                                                            if (iIntValue2 != 0) {
                                                                str2 = "STANDBY";
                                                                if (iIntValue2 != 1) {
                                                                    str2 = "ACTIVE";
                                                                }
                                                            } else {
                                                                str2 = "OFF";
                                                            }
                                                            this.currentAutoHold = str2;
                                                        }
                                                        floatSafe = readFloatSafe(carPropertyManager, PROP_ODOMETER_AOSP, 0);
                                                        if (floatSafe == null) {
                                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                            if (intSafe$default3 != null) {
                                                                this.totalOdometerKm = intSafe$default3.intValue();
                                                            }
                                                        } else {
                                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                            if (intSafe$default3 != null) {
                                                                this.totalOdometerKm = intSafe$default3.intValue();
                                                            }
                                                        }
                                                        intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_A, 0, 4, null);
                                                        if (intSafe$default4 != null) {
                                                            if (intSafe$default4.intValue() > 10000) {
                                                                fIntValue2 = intSafe$default4.intValue() / 10.0f;
                                                            } else {
                                                                fIntValue2 = intSafe$default4.intValue();
                                                            }
                                                            this.tripAKm = fIntValue2;
                                                        }
                                                        intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_B, 0, 4, null);
                                                        if (intSafe$default5 != null) {
                                                            if (intSafe$default5.intValue() > 10000) {
                                                                fIntValue = intSafe$default5.intValue() / 10.0f;
                                                            } else {
                                                                fIntValue = intSafe$default5.intValue();
                                                            }
                                                            this.tripBKm = fIntValue;
                                                        }
                                                        intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAST_CHARGING, 0, 4, null);
                                                        if (intSafe$default != null) {
                                                            iIntValue = intSafe$default.intValue();
                                                            str = "NO_CHARGING";
                                                            if (iIntValue != 0) {
                                                                if (iIntValue != 1) {
                                                                    str = "PARKING_CHARGING";
                                                                } else if (iIntValue != 2) {
                                                                    str = "CHARGE_COMPLETE";
                                                                } else if (iIntValue == 3) {
                                                                    str = "CHARGE_ABORT";
                                                                }
                                                            }
                                                            this.fastChargingStatus = str;
                                                        }
                                                        intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_V2L, 0, 4, null);
                                                        if (intSafe$default2 != null) {
                                                            if (intSafe$default2.intValue() == 1) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            this.isV2lActive = z;
                                                        }
                                                        intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
                                                        if (intSafe == null) {
                                                            intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
                                                        }
                                                        if (intSafe != null) {
                                                            if (intSafe.intValue() == 1) {
                                                                z4 = false;
                                                            }
                                                            this.isHazardLightOn = z4;
                                                        }
                                                        intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
                                                        if (intSafe2 == null) {
                                                            intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
                                                        }
                                                        if (intSafe2 != null) {
                                                            this.rawTurnSignalVal = intSafe2.intValue();
                                                        }
                                                        updateTurnSignalState();
                                                        return;
                                                    }
                                                    java.lang.Integer intSafe3 = readIntSafe(carPropertyManager, 356517120, 117);
                                                    if (intSafe3 != null && new kotlin.ranges.IntRange(0, 10).contains(intSafe3.intValue()) && !kotlin.jvm.internal.Intrinsics.areEqual(this.lastFanSpeed, intSafe3)) {
                                                        this.lastFanSpeed = intSafe3;
                                                        z3 = true;
                                                    }
                                                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda11
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$13(this.f$0);
                                                        }
                                                    });
                                                    intSafe$default10 = readIntSafe$default(this, carPropertyManager, PROP_RANGE_REMAINING, 0, 4, null);
                                                    if (intSafe$default10 != null || intSafe$default10.intValue() <= 0 || this.lastRangeKm == intSafe$default10.intValue()) {
                                                        z2 = false;
                                                    } else {
                                                        this.lastRangeKm = intSafe$default10.intValue();
                                                        z2 = true;
                                                    }
                                                    intSafe$default11 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE, 0, 4, null);
                                                    if (intSafe$default11 == null) {
                                                        intSafe$default11 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE_ALT, 0, 4, null);
                                                    }
                                                    if (intSafe$default11 == null && intSafe$default11.intValue() > 0) {
                                                        float fIntValue3 = intSafe$default11.intValue() > 100 ? intSafe$default11.intValue() / 100.0f : intSafe$default11.intValue();
                                                        if (java.lang.Math.abs(this.lastSocPercent - fIntValue3) >= 0.05f) {
                                                            this.lastSocPercent = fIntValue3;
                                                            z2 = true;
                                                        }
                                                        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                            }
                                                        });
                                                        intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
                                                        if (intSafe$default9 != null) {
                                                            updateGearFromChery(intSafe$default9.intValue());
                                                        }
                                                        intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_DRIVE_MODE, 0, 4, null);
                                                        if (intSafe$default8 != null) {
                                                            iIntValue4 = intSafe$default8.intValue();
                                                            if (iIntValue4 != 0) {
                                                                str4 = "NORMAL";
                                                                if (iIntValue4 != 1) {
                                                                    if (iIntValue4 != 2) {
                                                                        str4 = "SPORT";
                                                                    } else if (iIntValue4 != 3) {
                                                                        str4 = "SNOW";
                                                                    } else if (iIntValue4 != 4) {
                                                                        str4 = "MUD";
                                                                    } else if (iIntValue4 != 5) {
                                                                        str4 = "OFF_ROAD";
                                                                    } else if (iIntValue4 == 7) {
                                                                        str4 = "SAND";
                                                                    }
                                                                }
                                                            } else {
                                                                str4 = "ECO";
                                                            }
                                                            this.currentDriveMode = str4;
                                                        }
                                                        intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_REGEN_LEVEL, 0, 4, null);
                                                        if (intSafe$default7 != null) {
                                                            iIntValue3 = intSafe$default7.intValue();
                                                            if (iIntValue3 != 1) {
                                                                str3 = "MEDIUM";
                                                                if (iIntValue3 != 2) {
                                                                    str3 = "HIGH";
                                                                }
                                                            } else {
                                                                str3 = "LOW";
                                                            }
                                                            this.currentRegenLevel = str3;
                                                        }
                                                        intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AUTO_HOLD, 0, 4, null);
                                                        if (intSafe$default6 != null) {
                                                            iIntValue2 = intSafe$default6.intValue();
                                                            if (iIntValue2 != 0) {
                                                                str2 = "STANDBY";
                                                                if (iIntValue2 != 1) {
                                                                    str2 = "ACTIVE";
                                                                }
                                                            } else {
                                                                str2 = "OFF";
                                                            }
                                                            this.currentAutoHold = str2;
                                                        }
                                                        floatSafe = readFloatSafe(carPropertyManager, PROP_ODOMETER_AOSP, 0);
                                                        if (floatSafe == null) {
                                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                            if (intSafe$default3 != null) {
                                                                this.totalOdometerKm = intSafe$default3.intValue();
                                                            }
                                                        } else {
                                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                            if (intSafe$default3 != null) {
                                                                this.totalOdometerKm = intSafe$default3.intValue();
                                                            }
                                                        }
                                                        intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_A, 0, 4, null);
                                                        if (intSafe$default4 != null) {
                                                            if (intSafe$default4.intValue() > 10000) {
                                                                fIntValue2 = intSafe$default4.intValue() / 10.0f;
                                                            } else {
                                                                fIntValue2 = intSafe$default4.intValue();
                                                            }
                                                            this.tripAKm = fIntValue2;
                                                        }
                                                        intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_B, 0, 4, null);
                                                        if (intSafe$default5 != null) {
                                                            if (intSafe$default5.intValue() > 10000) {
                                                                fIntValue = intSafe$default5.intValue() / 10.0f;
                                                            } else {
                                                                fIntValue = intSafe$default5.intValue();
                                                            }
                                                            this.tripBKm = fIntValue;
                                                        }
                                                        intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAST_CHARGING, 0, 4, null);
                                                        if (intSafe$default != null) {
                                                            iIntValue = intSafe$default.intValue();
                                                            str = "NO_CHARGING";
                                                            if (iIntValue != 0) {
                                                                if (iIntValue != 1) {
                                                                    str = "PARKING_CHARGING";
                                                                } else if (iIntValue != 2) {
                                                                    str = "CHARGE_COMPLETE";
                                                                } else if (iIntValue == 3) {
                                                                    str = "CHARGE_ABORT";
                                                                }
                                                            }
                                                            this.fastChargingStatus = str;
                                                        }
                                                        intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_V2L, 0, 4, null);
                                                        if (intSafe$default2 != null) {
                                                            if (intSafe$default2.intValue() == 1) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            this.isV2lActive = z;
                                                        }
                                                        intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
                                                        if (intSafe == null) {
                                                            intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
                                                        }
                                                        if (intSafe != null) {
                                                            if (intSafe.intValue() == 1) {
                                                                z4 = false;
                                                            }
                                                            this.isHazardLightOn = z4;
                                                        }
                                                        intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
                                                        if (intSafe2 == null) {
                                                            intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
                                                        }
                                                        if (intSafe2 != null) {
                                                            this.rawTurnSignalVal = intSafe2.intValue();
                                                        }
                                                        updateTurnSignalState();
                                                        return;
                                                    }
                                                    intSafe$default12 = readIntSafe$default(this, carPropertyManager, PROP_SOC_INT, 0, 4, null);
                                                    if (intSafe$default12 == null && new kotlin.ranges.IntRange(1, 100).contains(intSafe$default12.intValue()) && java.lang.Math.abs(this.lastSocPercent - intSafe$default12.intValue()) >= 1.0f) {
                                                        this.lastSocPercent = intSafe$default12.intValue();
                                                        z2 = true;
                                                    }
                                                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                        }
                                                    });
                                                    intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
                                                    if (intSafe$default9 != null && new kotlin.ranges.IntRange(1, 4).contains(intSafe$default9.intValue())) {
                                                        updateGearFromChery(intSafe$default9.intValue());
                                                    }
                                                    intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_DRIVE_MODE, 0, 4, null);
                                                    if (intSafe$default8 != null) {
                                                        iIntValue4 = intSafe$default8.intValue();
                                                        if (iIntValue4 != 0) {
                                                            str4 = "NORMAL";
                                                            if (iIntValue4 != 1) {
                                                                if (iIntValue4 != 2) {
                                                                    str4 = "SPORT";
                                                                } else if (iIntValue4 != 3) {
                                                                    str4 = "SNOW";
                                                                } else if (iIntValue4 != 4) {
                                                                    str4 = "MUD";
                                                                } else if (iIntValue4 != 5) {
                                                                    str4 = "OFF_ROAD";
                                                                } else if (iIntValue4 == 7) {
                                                                    str4 = "SAND";
                                                                }
                                                            }
                                                        } else {
                                                            str4 = "ECO";
                                                        }
                                                        this.currentDriveMode = str4;
                                                    }
                                                    intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_REGEN_LEVEL, 0, 4, null);
                                                    if (intSafe$default7 != null) {
                                                        iIntValue3 = intSafe$default7.intValue();
                                                        if (iIntValue3 != 1) {
                                                            str3 = "MEDIUM";
                                                            if (iIntValue3 != 2 && iIntValue3 == 3) {
                                                                str3 = "HIGH";
                                                            }
                                                        } else {
                                                            str3 = "LOW";
                                                        }
                                                        this.currentRegenLevel = str3;
                                                    }
                                                    intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AUTO_HOLD, 0, 4, null);
                                                    if (intSafe$default6 != null) {
                                                        iIntValue2 = intSafe$default6.intValue();
                                                        if (iIntValue2 != 0) {
                                                            str2 = "STANDBY";
                                                            if (iIntValue2 != 1 && iIntValue2 == 2) {
                                                                str2 = "ACTIVE";
                                                            }
                                                        } else {
                                                            str2 = "OFF";
                                                        }
                                                        this.currentAutoHold = str2;
                                                    }
                                                    floatSafe = readFloatSafe(carPropertyManager, PROP_ODOMETER_AOSP, 0);
                                                    if (floatSafe == null && floatSafe.floatValue() > 0.0f) {
                                                        this.totalOdometerKm = floatSafe.floatValue() / 1000.0f;
                                                    } else {
                                                        intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                        if (intSafe$default3 != null && intSafe$default3.intValue() > 0) {
                                                            this.totalOdometerKm = intSafe$default3.intValue();
                                                        }
                                                    }
                                                    intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_A, 0, 4, null);
                                                    if (intSafe$default4 != null && intSafe$default4.intValue() > 0) {
                                                        if (intSafe$default4.intValue() > 10000) {
                                                            fIntValue2 = intSafe$default4.intValue() / 10.0f;
                                                        } else {
                                                            fIntValue2 = intSafe$default4.intValue();
                                                        }
                                                        this.tripAKm = fIntValue2;
                                                    }
                                                    intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_B, 0, 4, null);
                                                    if (intSafe$default5 != null && intSafe$default5.intValue() > 0) {
                                                        if (intSafe$default5.intValue() > 10000) {
                                                            fIntValue = intSafe$default5.intValue() / 10.0f;
                                                        } else {
                                                            fIntValue = intSafe$default5.intValue();
                                                        }
                                                        this.tripBKm = fIntValue;
                                                    }
                                                    intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAST_CHARGING, 0, 4, null);
                                                    if (intSafe$default != null) {
                                                        iIntValue = intSafe$default.intValue();
                                                        str = "NO_CHARGING";
                                                        if (iIntValue != 0) {
                                                            if (iIntValue != 1) {
                                                                str = "PARKING_CHARGING";
                                                            } else if (iIntValue != 2) {
                                                                str = "CHARGE_COMPLETE";
                                                            } else if (iIntValue == 3) {
                                                                str = "CHARGE_ABORT";
                                                            }
                                                        }
                                                        this.fastChargingStatus = str;
                                                    }
                                                    intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_V2L, 0, 4, null);
                                                    if (intSafe$default2 != null) {
                                                        if (intSafe$default2.intValue() == 1) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        this.isV2lActive = z;
                                                    }
                                                    intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
                                                    if (intSafe == null) {
                                                        intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
                                                    }
                                                    if (intSafe != null) {
                                                        if (intSafe.intValue() == 1) {
                                                            z4 = false;
                                                        }
                                                        this.isHazardLightOn = z4;
                                                    }
                                                    intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
                                                    if (intSafe2 == null) {
                                                        intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
                                                    }
                                                    if (intSafe2 != null) {
                                                        this.rawTurnSignalVal = intSafe2.intValue();
                                                    }
                                                    updateTurnSignalState();
                                                    return;
                                                    intSafe$default13 = readIntSafe$default(this, carPropertyManager, PROP_SOH_PERCENT, 0, 4, null);
                                                    if (intSafe$default13 == null && new kotlin.ranges.IntRange(1, 100).contains(intSafe$default13.intValue()) && this.lastSohPercent != intSafe$default13.intValue()) {
                                                        this.lastSohPercent = intSafe$default13.intValue();
                                                    } else {
                                                        if (z2) {
                                                        }
                                                        intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
                                                        if (intSafe$default9 != null) {
                                                            updateGearFromChery(intSafe$default9.intValue());
                                                        }
                                                        intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_DRIVE_MODE, 0, 4, null);
                                                        if (intSafe$default8 != null) {
                                                            iIntValue4 = intSafe$default8.intValue();
                                                            if (iIntValue4 != 0) {
                                                                str4 = "NORMAL";
                                                                if (iIntValue4 != 1) {
                                                                    if (iIntValue4 != 2) {
                                                                        str4 = "SPORT";
                                                                    } else if (iIntValue4 != 3) {
                                                                        str4 = "SNOW";
                                                                    } else if (iIntValue4 != 4) {
                                                                        str4 = "MUD";
                                                                    } else if (iIntValue4 != 5) {
                                                                        str4 = "OFF_ROAD";
                                                                    } else if (iIntValue4 == 7) {
                                                                        str4 = "SAND";
                                                                    }
                                                                }
                                                            } else {
                                                                str4 = "ECO";
                                                            }
                                                            this.currentDriveMode = str4;
                                                        }
                                                        intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_REGEN_LEVEL, 0, 4, null);
                                                        if (intSafe$default7 != null) {
                                                            iIntValue3 = intSafe$default7.intValue();
                                                            if (iIntValue3 != 1) {
                                                                str3 = "MEDIUM";
                                                                if (iIntValue3 != 2) {
                                                                    str3 = "HIGH";
                                                                }
                                                            } else {
                                                                str3 = "LOW";
                                                            }
                                                            this.currentRegenLevel = str3;
                                                        }
                                                        intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AUTO_HOLD, 0, 4, null);
                                                        if (intSafe$default6 != null) {
                                                            iIntValue2 = intSafe$default6.intValue();
                                                            if (iIntValue2 != 0) {
                                                                str2 = "STANDBY";
                                                                if (iIntValue2 != 1) {
                                                                    str2 = "ACTIVE";
                                                                }
                                                            } else {
                                                                str2 = "OFF";
                                                            }
                                                            this.currentAutoHold = str2;
                                                        }
                                                        floatSafe = readFloatSafe(carPropertyManager, PROP_ODOMETER_AOSP, 0);
                                                        if (floatSafe == null) {
                                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                            if (intSafe$default3 != null) {
                                                                this.totalOdometerKm = intSafe$default3.intValue();
                                                            }
                                                        } else {
                                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                            if (intSafe$default3 != null) {
                                                                this.totalOdometerKm = intSafe$default3.intValue();
                                                            }
                                                        }
                                                        intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_A, 0, 4, null);
                                                        if (intSafe$default4 != null) {
                                                            if (intSafe$default4.intValue() > 10000) {
                                                                fIntValue2 = intSafe$default4.intValue() / 10.0f;
                                                            } else {
                                                                fIntValue2 = intSafe$default4.intValue();
                                                            }
                                                            this.tripAKm = fIntValue2;
                                                        }
                                                        intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_B, 0, 4, null);
                                                        if (intSafe$default5 != null) {
                                                            if (intSafe$default5.intValue() > 10000) {
                                                                fIntValue = intSafe$default5.intValue() / 10.0f;
                                                            } else {
                                                                fIntValue = intSafe$default5.intValue();
                                                            }
                                                            this.tripBKm = fIntValue;
                                                        }
                                                        intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAST_CHARGING, 0, 4, null);
                                                        if (intSafe$default != null) {
                                                            iIntValue = intSafe$default.intValue();
                                                            str = "NO_CHARGING";
                                                            if (iIntValue != 0) {
                                                                if (iIntValue != 1) {
                                                                    str = "PARKING_CHARGING";
                                                                } else if (iIntValue != 2) {
                                                                    str = "CHARGE_COMPLETE";
                                                                } else if (iIntValue == 3) {
                                                                    str = "CHARGE_ABORT";
                                                                }
                                                            }
                                                            this.fastChargingStatus = str;
                                                        }
                                                        intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_V2L, 0, 4, null);
                                                        if (intSafe$default2 != null) {
                                                            if (intSafe$default2.intValue() == 1) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            this.isV2lActive = z;
                                                        }
                                                        intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
                                                        if (intSafe == null) {
                                                            intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
                                                        }
                                                        if (intSafe != null) {
                                                            if (intSafe.intValue() == 1) {
                                                                z4 = false;
                                                            }
                                                            this.isHazardLightOn = z4;
                                                        }
                                                        intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
                                                        if (intSafe2 == null) {
                                                            intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
                                                        }
                                                        if (intSafe2 != null) {
                                                            this.rawTurnSignalVal = intSafe2.intValue();
                                                        }
                                                        updateTurnSignalState();
                                                        return;
                                                    }
                                                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                        }
                                                    });
                                                    intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
                                                    if (intSafe$default9 != null) {
                                                        updateGearFromChery(intSafe$default9.intValue());
                                                    }
                                                    intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_DRIVE_MODE, 0, 4, null);
                                                    if (intSafe$default8 != null) {
                                                        iIntValue4 = intSafe$default8.intValue();
                                                        if (iIntValue4 != 0) {
                                                            str4 = "NORMAL";
                                                            if (iIntValue4 != 1) {
                                                                if (iIntValue4 != 2) {
                                                                    str4 = "SPORT";
                                                                } else if (iIntValue4 != 3) {
                                                                    str4 = "SNOW";
                                                                } else if (iIntValue4 != 4) {
                                                                    str4 = "MUD";
                                                                } else if (iIntValue4 != 5) {
                                                                    str4 = "OFF_ROAD";
                                                                } else if (iIntValue4 == 7) {
                                                                    str4 = "SAND";
                                                                }
                                                            }
                                                        } else {
                                                            str4 = "ECO";
                                                        }
                                                        this.currentDriveMode = str4;
                                                    }
                                                    intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_REGEN_LEVEL, 0, 4, null);
                                                    if (intSafe$default7 != null) {
                                                        iIntValue3 = intSafe$default7.intValue();
                                                        if (iIntValue3 != 1) {
                                                            str3 = "MEDIUM";
                                                            if (iIntValue3 != 2) {
                                                                str3 = "HIGH";
                                                            }
                                                        } else {
                                                            str3 = "LOW";
                                                        }
                                                        this.currentRegenLevel = str3;
                                                    }
                                                    intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AUTO_HOLD, 0, 4, null);
                                                    if (intSafe$default6 != null) {
                                                        iIntValue2 = intSafe$default6.intValue();
                                                        if (iIntValue2 != 0) {
                                                            str2 = "STANDBY";
                                                            if (iIntValue2 != 1) {
                                                                str2 = "ACTIVE";
                                                            }
                                                        } else {
                                                            str2 = "OFF";
                                                        }
                                                        this.currentAutoHold = str2;
                                                    }
                                                    floatSafe = readFloatSafe(carPropertyManager, PROP_ODOMETER_AOSP, 0);
                                                    if (floatSafe == null) {
                                                        intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                        if (intSafe$default3 != null) {
                                                            this.totalOdometerKm = intSafe$default3.intValue();
                                                        }
                                                    } else {
                                                        intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                                        if (intSafe$default3 != null) {
                                                            this.totalOdometerKm = intSafe$default3.intValue();
                                                        }
                                                    }
                                                    intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_A, 0, 4, null);
                                                    if (intSafe$default4 != null) {
                                                        if (intSafe$default4.intValue() > 10000) {
                                                            fIntValue2 = intSafe$default4.intValue() / 10.0f;
                                                        } else {
                                                            fIntValue2 = intSafe$default4.intValue();
                                                        }
                                                        this.tripAKm = fIntValue2;
                                                    }
                                                    intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_B, 0, 4, null);
                                                    if (intSafe$default5 != null) {
                                                        if (intSafe$default5.intValue() > 10000) {
                                                            fIntValue = intSafe$default5.intValue() / 10.0f;
                                                        } else {
                                                            fIntValue = intSafe$default5.intValue();
                                                        }
                                                        this.tripBKm = fIntValue;
                                                    }
                                                    intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAST_CHARGING, 0, 4, null);
                                                    if (intSafe$default != null) {
                                                        iIntValue = intSafe$default.intValue();
                                                        str = "NO_CHARGING";
                                                        if (iIntValue != 0) {
                                                            if (iIntValue != 1) {
                                                                str = "PARKING_CHARGING";
                                                            } else if (iIntValue != 2) {
                                                                str = "CHARGE_COMPLETE";
                                                            } else if (iIntValue == 3) {
                                                                str = "CHARGE_ABORT";
                                                            }
                                                        }
                                                        this.fastChargingStatus = str;
                                                    }
                                                    intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_V2L, 0, 4, null);
                                                    if (intSafe$default2 != null) {
                                                        if (intSafe$default2.intValue() == 1) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        this.isV2lActive = z;
                                                    }
                                                    intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
                                                    if (intSafe == null) {
                                                        intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
                                                    }
                                                    if (intSafe != null) {
                                                        if (intSafe.intValue() == 1) {
                                                            z4 = false;
                                                        }
                                                        this.isHazardLightOn = z4;
                                                    }
                                                    intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
                                                    if (intSafe2 == null) {
                                                        intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
                                                    }
                                                    if (intSafe2 != null) {
                                                        this.rawTurnSignalVal = intSafe2.intValue();
                                                    }
                                                    updateTurnSignalState();
                                                    return;
                                                    intSafe$default11 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE, 0, 4, null);
                                                    if (intSafe$default11 == null) {
                                                        intSafe$default11 = readIntSafe$default(this, carPropertyManager, PROP_SOC_PRECISE_ALT, 0, 4, null);
                                                    }
                                                    if (intSafe$default11 == null) {
                                                        intSafe$default12 = readIntSafe$default(this, carPropertyManager, PROP_SOC_INT, 0, 4, null);
                                                        if (intSafe$default12 == null) {
                                                        }
                                                    } else {
                                                        intSafe$default12 = readIntSafe$default(this, carPropertyManager, PROP_SOC_INT, 0, 4, null);
                                                        if (intSafe$default12 == null) {
                                                        }
                                                    }
                                                    intSafe$default13 = readIntSafe$default(this, carPropertyManager, PROP_SOH_PERCENT, 0, 4, null);
                                                    if (intSafe$default13 == null) {
                                                        if (z2) {
                                                            this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                                }
                                                            });
                                                        }
                                                    } else if (z2) {
                                                        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda12
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$14(this.f$0);
                                                            }
                                                        });
                                                    }
                                                } catch (java.lang.Throwable unused) {
                                                }
                                                intSafe$default10 = readIntSafe$default(this, carPropertyManager, PROP_RANGE_REMAINING, 0, 4, null);
                                                if (intSafe$default10 != null) {
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                }
                                            } catch (java.lang.Throwable unused2) {
                                            }
                                            intSafe$default8 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_DRIVE_MODE, 0, 4, null);
                                            if (intSafe$default8 != null) {
                                                iIntValue4 = intSafe$default8.intValue();
                                                if (iIntValue4 != 0) {
                                                    str4 = "NORMAL";
                                                    if (iIntValue4 != 1) {
                                                        if (iIntValue4 != 2) {
                                                            str4 = "SPORT";
                                                        } else if (iIntValue4 != 3) {
                                                            str4 = "SNOW";
                                                        } else if (iIntValue4 != 4) {
                                                            str4 = "MUD";
                                                        } else if (iIntValue4 != 5) {
                                                            str4 = "OFF_ROAD";
                                                        } else if (iIntValue4 == 7) {
                                                            str4 = "SAND";
                                                        }
                                                    }
                                                } else {
                                                    str4 = "ECO";
                                                }
                                                this.currentDriveMode = str4;
                                            }
                                        } catch (java.lang.Throwable unused3) {
                                        }
                                        floatSafe = readFloatSafe(carPropertyManager, PROP_ODOMETER_AOSP, 0);
                                        if (floatSafe == null) {
                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                            if (intSafe$default3 != null) {
                                                this.totalOdometerKm = intSafe$default3.intValue();
                                            }
                                        } else {
                                            intSafe$default3 = readIntSafe$default(this, carPropertyManager, PROP_ODOMETER, 0, 4, null);
                                            if (intSafe$default3 != null) {
                                                this.totalOdometerKm = intSafe$default3.intValue();
                                            }
                                        }
                                        intSafe$default4 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_A, 0, 4, null);
                                        if (intSafe$default4 != null) {
                                            if (intSafe$default4.intValue() > 10000) {
                                                fIntValue2 = intSafe$default4.intValue() / 10.0f;
                                            } else {
                                                fIntValue2 = intSafe$default4.intValue();
                                            }
                                            this.tripAKm = fIntValue2;
                                        }
                                        intSafe$default5 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TRIP_B, 0, 4, null);
                                        if (intSafe$default5 != null) {
                                            if (intSafe$default5.intValue() > 10000) {
                                                fIntValue = intSafe$default5.intValue() / 10.0f;
                                            } else {
                                                fIntValue = intSafe$default5.intValue();
                                            }
                                            this.tripBKm = fIntValue;
                                        }
                                    } catch (java.lang.Throwable unused4) {
                                    }
                                    intSafe$default = readIntSafe$default(this, carPropertyManager, PROP_CHERY_FAST_CHARGING, 0, 4, null);
                                    if (intSafe$default != null) {
                                        iIntValue = intSafe$default.intValue();
                                        str = "NO_CHARGING";
                                        if (iIntValue != 0) {
                                            if (iIntValue != 1) {
                                                str = "PARKING_CHARGING";
                                            } else if (iIntValue != 2) {
                                                str = "CHARGE_COMPLETE";
                                            } else if (iIntValue == 3) {
                                                str = "CHARGE_ABORT";
                                            }
                                        }
                                        this.fastChargingStatus = str;
                                    }
                                    intSafe$default2 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_V2L, 0, 4, null);
                                    if (intSafe$default2 != null) {
                                        if (intSafe$default2.intValue() == 1) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        this.isV2lActive = z;
                                    }
                                } catch (java.lang.Throwable unused5) {
                                }
                                java.lang.Integer intSafe$default16 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TEMP_DRIVER, 0, 4, null);
                                if (intSafe$default16 != null && intSafe$default16.intValue() > 0) {
                                    float fIntValue4 = intSafe$default16.intValue() > 50 ? intSafe$default16.intValue() / 10.0f : intSafe$default16.intValue();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.lastHvacSetTemp, fIntValue4)) {
                                        this.lastHvacSetTemp = java.lang.Float.valueOf(fIntValue4);
                                        z3 = true;
                                    }
                                }
                                java.lang.Integer intSafe$default17 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_TEMP_CABIN, 0, 4, null);
                                if (intSafe$default17 != null && intSafe$default17.intValue() > 0) {
                                    float fIntValue5 = intSafe$default17.intValue() > 50 ? intSafe$default17.intValue() / 10.0f : intSafe$default17.intValue();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.lastCabinTemp, fIntValue5)) {
                                        this.lastCabinTemp = java.lang.Float.valueOf(fIntValue5);
                                    } else if (z3) {
                                    }
                                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda11
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$13(this.f$0);
                                        }
                                    });
                                } else if (z3) {
                                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda11
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.pollVehicleTelemetry$lambda$13(this.f$0);
                                        }
                                    });
                                }
                            } catch (java.lang.Throwable unused6) {
                            }
                            intSafe$default9 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_GEAR, 0, 4, null);
                            if (intSafe$default9 != null) {
                                updateGearFromChery(intSafe$default9.intValue());
                            }
                        } catch (java.lang.Throwable unused7) {
                        }
                        intSafe$default6 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_AUTO_HOLD, 0, 4, null);
                        if (intSafe$default6 != null) {
                            iIntValue2 = intSafe$default6.intValue();
                            if (iIntValue2 != 0) {
                                str2 = "STANDBY";
                                if (iIntValue2 != 1) {
                                    str2 = "ACTIVE";
                                }
                            } else {
                                str2 = "OFF";
                            }
                            this.currentAutoHold = str2;
                        }
                    } catch (java.lang.Throwable unused8) {
                    }
                    intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_STATE, 0);
                    if (intSafe == null) {
                        intSafe = readIntSafe(carPropertyManager, PROP_HAZARD_LIGHTS_SWITCH, 0);
                    }
                    if (intSafe != null) {
                        if (intSafe.intValue() == 1) {
                            z4 = false;
                        }
                        this.isHazardLightOn = z4;
                    }
                    intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_AOSP, 0);
                    if (intSafe2 == null) {
                        intSafe2 = readIntSafe(carPropertyManager, PROP_TURN_SIGNAL_STATE_ALT, 0);
                    }
                    if (intSafe2 != null) {
                        this.rawTurnSignalVal = intSafe2.intValue();
                    }
                    updateTurnSignalState();
                    return;
                } catch (java.lang.Throwable unused9) {
                    return;
                }
            } catch (java.lang.Throwable unused10) {
            }
            intSafe$default7 = readIntSafe$default(this, carPropertyManager, PROP_CHERY_REGEN_LEVEL, 0, 4, null);
            if (intSafe$default7 != null) {
                iIntValue3 = intSafe$default7.intValue();
                if (iIntValue3 != 1) {
                    str3 = "MEDIUM";
                    if (iIntValue3 != 2) {
                        str3 = "HIGH";
                    }
                } else {
                    str3 = "LOW";
                }
                this.currentRegenLevel = str3;
            }
        } catch (java.lang.Throwable unused11) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pollVehicleTelemetry$lambda$13(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dispatchHvac();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pollVehicleTelemetry$lambda$14(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dispatchBattery();
    }

    private final void updateTurnSignalState() {
        if (this.isHazardLightOn) {
            this.turnSignalState = "HAZARD";
            this.isLeftTurnSignalOn = true;
            this.isRightTurnSignalOn = true;
        } else {
            int i = this.rawTurnSignalVal;
            if (i == 1) {
                this.turnSignalState = "RIGHT";
                this.isLeftTurnSignalOn = false;
                this.isRightTurnSignalOn = true;
            } else if (i != 2) {
                this.turnSignalState = "NONE";
                this.isLeftTurnSignalOn = false;
                this.isRightTurnSignalOn = false;
            } else {
                this.turnSignalState = "LEFT";
                this.isLeftTurnSignalOn = true;
                this.isRightTurnSignalOn = false;
            }
        }
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager.updateTurnSignalState$lambda$15(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateTurnSignalState$lambda$15(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this$0.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onTurnSignalChanged(this$0.turnSignalState, this$0.isLeftTurnSignalOn, this$0.isRightTurnSignalOn, this$0.isHazardLightOn);
        }
    }

    private final void updateGearFromChery(int cheryGear) {
        java.lang.String str = "P";
        if (cheryGear != 1) {
            if (cheryGear == 2) {
                str = "R";
            } else if (cheryGear == 3) {
                str = "N";
            } else if (cheryGear == 4) {
                str = "D";
            }
        }
        updateGearByName(str);
    }

    private final void updateGear(int gearInt) {
        java.lang.String str;
        if (gearInt == 1) {
            str = "N";
        } else if (gearInt != 2) {
            str = "P";
            if (gearInt != 4 && (gearInt == 8 || gearInt > 0)) {
                str = "D";
            }
        } else {
            str = "R";
        }
        updateGearByName(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGearByName(final java.lang.String gearName) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.currentGearName, gearName)) {
            return;
        }
        this.currentGearName = gearName;
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager.updateGearByName$lambda$16(this.f$0, gearName);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateGearByName$lambda$16(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0, java.lang.String gearName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(gearName, "$gearName");
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this$0.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onGearChanged(gearName, kotlin.jvm.internal.Intrinsics.areEqual(this$0.currentGearName, "P"), kotlin.jvm.internal.Intrinsics.areEqual(this$0.currentGearName, "R"), kotlin.jvm.internal.Intrinsics.areEqual(this$0.currentGearName, "N"), kotlin.jvm.internal.Intrinsics.areEqual(this$0.currentGearName, "D"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchHvac() {
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onHvacChanged(this.lastHvacSetTemp, this.lastCabinTemp, this.lastFanSpeed, this.lastAcOn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchBattery() {
        int iRound = java.lang.Math.round(this.lastSocPercent);
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onBatteryChanged(iRound, this.lastSohPercent, this.lastRangeKm, this.lastCapacityKwh);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchTpms() {
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onTpmsChanged(this.lastFlPsi, this.lastFrPsi, this.lastRlPsi, this.lastRrPsi, true);
        }
    }

    public final void loadMockTelemetryFromAssets() {
        java.lang.String str;
        try {
            java.io.InputStream inputStreamOpen;
            try {
                inputStreamOpen = this.context.getAssets().open("wuling_almaz_vehicle_data.json");
            } catch (java.lang.Throwable unusedAssetEx) {
                inputStreamOpen = this.context.getAssets().open("chery_jaecoo_j5_vehicle_data.json");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            java.io.Reader inputStreamReader = new java.io.InputStreamReader(inputStreamOpen, kotlin.text.Charsets.UTF_8);
            java.io.BufferedReader bufferedReader = inputStreamReader instanceof java.io.BufferedReader ? (java.io.BufferedReader) inputStreamReader : new java.io.BufferedReader(inputStreamReader, 8192);
            try {
                java.lang.String text = kotlin.io.TextStreamsKt.readText(bufferedReader);
                kotlin.io.CloseableKt.closeFinally(bufferedReader, null);
                org.json.JSONObject jSONObjectOptJSONObject = new org.json.JSONObject(text).optJSONObject("emulator_mock_profile");
                if (jSONObjectOptJSONObject != null) {
                    updateGearFromChery(jSONObjectOptJSONObject.optInt("default_gear", 1));
                    this.lastSocPercent = (float) jSONObjectOptJSONObject.optDouble("default_soc_percent", 59.0d);
                    this.lastRangeKm = jSONObjectOptJSONObject.optInt("default_range_km", 272);
                    this.totalOdometerKm = (float) jSONObjectOptJSONObject.optDouble("default_odometer_km", 1842.0d);
                    org.json.JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("default_tpms_psi");
                    if (jSONObjectOptJSONObject2 != null) {
                        this.lastFlPsi = (float) jSONObjectOptJSONObject2.optDouble("fl", 29.0d);
                        this.lastFrPsi = (float) jSONObjectOptJSONObject2.optDouble("fr", 29.0d);
                        this.lastRlPsi = (float) jSONObjectOptJSONObject2.optDouble("rl", 29.0d);
                        this.lastRrPsi = (float) jSONObjectOptJSONObject2.optDouble("rr", 29.0d);
                    }
                    org.json.JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("default_hvac");
                    if (jSONObjectOptJSONObject3 != null) {
                        this.lastAcOn = java.lang.Boolean.valueOf(jSONObjectOptJSONObject3.optBoolean("is_ac_on", false));
                        this.lastFanSpeed = java.lang.Integer.valueOf(jSONObjectOptJSONObject3.optInt("fan_speed", 0));
                        this.lastHvacSetTemp = java.lang.Float.valueOf((float) jSONObjectOptJSONObject3.optDouble("set_temp_c", 25.0d));
                        this.lastCabinTemp = java.lang.Float.valueOf((float) jSONObjectOptJSONObject3.optDouble("cabin_temp_c", 26.0d));
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("default_drive_mode", 1);
                    if (iOptInt != 0) {
                        str = "NORMAL";
                        if (iOptInt != 1) {
                            if (iOptInt == 2) {
                                str = "SPORT";
                            } else if (iOptInt == 3) {
                                str = "SNOW";
                            } else if (iOptInt == 4) {
                                str = "MUD";
                            } else if (iOptInt == 5) {
                                str = "OFF_ROAD";
                            } else if (iOptInt == 7) {
                                str = "SAND";
                            }
                        }
                    } else {
                        str = "ECO";
                    }
                    this.currentDriveMode = str;
                    java.lang.String strOptString = jSONObjectOptJSONObject.optString("default_turn_signal", "NONE");
                    kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
                    this.turnSignalState = strOptString;
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("default_hazard_lights", false);
                    this.isHazardLightOn = zOptBoolean;
                    if (zOptBoolean) {
                        this.isLeftTurnSignalOn = true;
                        this.isRightTurnSignalOn = true;
                    } else {
                        this.isLeftTurnSignalOn = kotlin.jvm.internal.Intrinsics.areEqual(strOptString, "LEFT");
                        this.isRightTurnSignalOn = kotlin.jvm.internal.Intrinsics.areEqual(strOptString, "RIGHT");
                    }
                    this.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$$ExternalSyntheticLambda9
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.j5evo.carlink.vehicle.VehicleTelemetryManager.loadMockTelemetryFromAssets$lambda$18(this.f$0);
                        }
                    });
                    android.util.Log.i(TAG, "Successfully loaded mock telemetry from assets for emulator mode.");
                }
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            android.util.Log.w(TAG, "Could not load mock telemetry: " + th3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadMockTelemetryFromAssets$lambda$18(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dispatchBattery();
        this$0.dispatchTpms();
        this$0.dispatchHvac();
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener = this$0.listener;
        if (vehicleTelemetryListener != null) {
            vehicleTelemetryListener.onParkingBrakeChanged(this$0.isParkingBrakeOn);
        }
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener2 = this$0.listener;
        if (vehicleTelemetryListener2 != null) {
            vehicleTelemetryListener2.onTurnSignalChanged(this$0.turnSignalState, this$0.isLeftTurnSignalOn, this$0.isRightTurnSignalOn, this$0.isHazardLightOn);
        }
        com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleTelemetryListener vehicleTelemetryListener3 = this$0.listener;
        if (vehicleTelemetryListener3 != null) {
            vehicleTelemetryListener3.onDriveModeChanged(this$0.currentDriveMode);
        }
    }

    /* JADX INFO: compiled from: VehicleTelemetryManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/j5evo/carlink/vehicle/VehicleTelemetryManager$VehicleDiagnosticItem;", "", "category", "", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "value", "isRealtime", "", "detail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getDetail", "()Z", "getName", "getValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class VehicleDiagnosticItem {
        public static final int $stable = 0;
        private final java.lang.String category;
        private final java.lang.String detail;
        private final boolean isRealtime;
        private final java.lang.String name;
        private final java.lang.String value;

        public static /* synthetic */ com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem copy$default(com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem vehicleDiagnosticItem, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z, java.lang.String str4, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = vehicleDiagnosticItem.category;
            }
            if ((i & 2) != 0) {
                str2 = vehicleDiagnosticItem.name;
            }
            java.lang.String str5 = str2;
            if ((i & 4) != 0) {
                str3 = vehicleDiagnosticItem.value;
            }
            java.lang.String str6 = str3;
            if ((i & 8) != 0) {
                z = vehicleDiagnosticItem.isRealtime;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                str4 = vehicleDiagnosticItem.detail;
            }
            return vehicleDiagnosticItem.copy(str, str5, str6, z2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsRealtime() {
            return this.isRealtime;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getDetail() {
            return this.detail;
        }

        public final com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem copy(java.lang.String category, java.lang.String name, java.lang.String value, boolean isRealtime, java.lang.String detail) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(category, "category");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detail, "detail");
            return new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem(category, name, value, isRealtime, detail);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem)) {
                return false;
            }
            com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem vehicleDiagnosticItem = (com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.category, vehicleDiagnosticItem.category) && kotlin.jvm.internal.Intrinsics.areEqual(this.name, vehicleDiagnosticItem.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.value, vehicleDiagnosticItem.value) && this.isRealtime == vehicleDiagnosticItem.isRealtime && kotlin.jvm.internal.Intrinsics.areEqual(this.detail, vehicleDiagnosticItem.detail);
        }

        public final java.lang.String getCategory() {
            return this.category;
        }

        public final java.lang.String getDetail() {
            return this.detail;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (((((((this.category.hashCode() * 31) + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + java.lang.Boolean.hashCode(this.isRealtime)) * 31) + this.detail.hashCode();
        }

        public final boolean isRealtime() {
            return this.isRealtime;
        }

        public java.lang.String toString() {
            return "VehicleDiagnosticItem(category=" + this.category + ", name=" + this.name + ", value=" + this.value + ", isRealtime=" + this.isRealtime + ", detail=" + this.detail + ")";
        }

        public VehicleDiagnosticItem(java.lang.String category, java.lang.String name, java.lang.String value, boolean z, java.lang.String detail) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(category, "category");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detail, "detail");
            this.category = category;
            this.name = name;
            this.value = value;
            this.isRealtime = z;
            this.detail = detail;
        }
    }

    public final java.util.List<com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem> getFullVehicleDiagnostics() {
        java.lang.String str;
        java.util.List<android.car.hardware.CarPropertyConfig> propertyList;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str2 = java.lang.String.format(java.util.Locale.US, "%.1f %%", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.lastSocPercent)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Kapasitas Sisa (SOC)", str2, true, "VHAL CAN: 0x214012c2 (Realtime Live Stream 0 - 100%)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Perkiraan Jarak Tempuh", this.lastRangeKm + " km", true, "VHAL CAN: 0x2140104f (Realtime Dynamic Adaptif)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Kesehatan Baterai (SOH)", this.lastSohPercent + " %", true, "VHAL CAN: 0x214012cb (State of Health Sel Baterai)"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject2 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str3 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.lastCapacityKwh)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Kapasitas Total Pack", str3 + " kWh", false, "Spesifikasi Baterai Jaecoo J5 (LFP Pack)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Tipe Kimia Sel Baterai", "LFP (Lithium Iron Phosphate)", false, "Spesifikasi Pabrik Jaecoo J5 EV"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Arsitektur Tegangan", "High-Voltage EV (350V - 400V)", false, "High Voltage Powertrain Sistem Traksi"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Status DC Fast Charging", this.fastChargingStatus, true, "VHAL: 0x214012d8 (Pilihan: NO_CHARGING, PARKING_CHARGING, COMPLETE, ABORT)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BATERAI & RANGE", "Fitur V2L (Vehicle to Load)", this.isV2lActive ? "AKTIF (220V AC)" : "STANDBY / OFF", true, "VHAL: 0x214012d9 (Pilihan: OFF, ON / 3.3 kW)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("DRIVETRAIN & TRANSMISI", "Kecepatan Roda (Wheel Speed)", this.currentSpeedKmh + " km/h", true, "VHAL: PERF_VEHICLE_SPEED (Sensor Roda ECU 5 Hz)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("DRIVETRAIN & TRANSMISI", "Posisi Gigi (Gear)", "Gigi " + this.currentGearName, true, "VHAL CAN: 0x21401045 (Pilihan: P, R, N, D)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("DRIVETRAIN & TRANSMISI", "Rem Parkir Elektrik (EPB)", this.isParkingBrakeOn ? "AKTIF (Engaged)" : "RILIS (Disengaged)", true, "VHAL: PARKING_BRAKE_ON (Pilihan: RELEASE, APPLIED)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("DRIVETRAIN & TRANSMISI", "Sensor Cahaya / Night Mode", this.isNightModeOn ? "Malam (Night ON)" : "Siang (Day OFF)", true, "VHAL: NIGHT_MODE (Pilihan: Siang / Malam)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("MODE BERKENDARA & DINAMIKA", "Mode Berkendara (Drive Mode)", this.currentDriveMode, true, "VHAL: 0x2140118b (Pilihan: ECO, NORMAL, SPORT, SNOW, MUD, OFF_ROAD, SAND)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("MODE BERKENDARA & DINAMIKA", "Pengereman Regeneratif (Regen)", this.currentRegenLevel, true, "VHAL: 0x214012d5 (Pilihan: LOW, MEDIUM, HIGH)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("MODE BERKENDARA & DINAMIKA", "Auto Hold (Tahan Rem Otomatis)", this.currentAutoHold, true, "VHAL: 0x214011d0 (Pilihan: OFF, STANDBY, ACTIVE)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("MODE BERKENDARA & DINAMIKA", "Sensasi Pedal Rem", this.brakePedalFeel, false, "VHAL: 0x214013d6 (Pilihan: COMFORT, SPORT)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("MODE BERKENDARA & DINAMIKA", "Bobot Kemudi (EPS Steering)", this.steeringFeel, false, "VHAL: 0x214013d7 (Pilihan: LIGHT / Comfort, HEAVY / Sport)"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject3 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str4 = java.lang.String.format(java.util.Locale.US, "%,.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.totalOdometerKm)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("ODOMETER & PERJALANAN", "Odometer Total", str4 + " km", true, "VHAL: PERF_ODOMETER / Chery CAN Frame 0x430"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject4 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str5 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.tripAKm)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("ODOMETER & PERJALANAN", "Jarak Tempuh Trip A", str5 + " km", true, "VHAL CAN: 0x21401316 (Trip Meter A)"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject5 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str6 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.tripBKm)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("ODOMETER & PERJALANAN", "Jarak Tempuh Trip B", str6 + " km", true, "VHAL CAN: 0x21401318 (Trip Meter B)"));
        float f = this.lastFlPsi * 6.89476f;
        float f2 = this.lastFrPsi * 6.89476f;
        float f3 = this.lastRlPsi * 6.89476f;
        float f4 = this.lastRrPsi * 6.89476f;
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject6 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str7 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.lastFlPsi)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("TPMS (TEKANAN BAN)", "Depan Kiri (FL)", str7 + " PSI (" + ((int) f) + " kPa)", true, "VHAL CAN: 0x17600309 Area 1"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject7 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str8 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.lastFrPsi)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("TPMS (TEKANAN BAN)", "Depan Kanan (FR)", str8 + " PSI (" + ((int) f2) + " kPa)", true, "VHAL CAN: 0x17600309 Area 2"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject8 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str9 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.lastRlPsi)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("TPMS (TEKANAN BAN)", "Belakang Kiri (RL)", str9 + " PSI (" + ((int) f3) + " kPa)", true, "VHAL CAN: 0x17600309 Area 4"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject9 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str10 = java.lang.String.format(java.util.Locale.US, "%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(this.lastRrPsi)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("TPMS (TEKANAN BAN)", "Belakang Kanan (RR)", str10 + " PSI (" + ((int) f4) + " kPa)", true, "VHAL CAN: 0x17600309 Area 8"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("TPMS (TEKANAN BAN)", "Status Monitor Tekanan", "NORMAL (Optimal 30 - 33 PSI)", true, "VHAL CAN: 0x2140131a (Pilihan: NORMAL, WARNING, CRITICAL_PUNCTURE)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("KABIN & AC (HVAC)", "Kompresor AC", kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) this.lastAcOn, (java.lang.Object) true) ? "HIDUP (ON)" : "MATI (OFF)", true, "VHAL CAN: 0x214012ad (Pilihan: MATI / 0, HIDUP / 1)"));
        java.lang.Integer num = this.lastFanSpeed;
        int size = 0;
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("KABIN & AC (HVAC)", "Kecepatan Kipas Blower", "Level " + (num != null ? num.intValue() : 0), true, "VHAL CAN: 0x214012a8 (Pilihan: Level 0 s/d 10)"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject10 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.util.Locale locale = java.util.Locale.US;
        java.lang.Object[] objArr = new java.lang.Object[1];
        java.lang.Float f5 = this.lastHvacSetTemp;
        objArr[0] = java.lang.Float.valueOf(f5 != null ? f5.floatValue() : 25.0f);
        java.lang.String str11 = java.lang.String.format(locale, "%.1f", java.util.Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("KABIN & AC (HVAC)", "Set Temperatur Pengemudi", str11 + " °C", true, "VHAL CAN: 0x21401219 (Rentang: 16.0°C - 32.0°C)"));
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject11 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.util.Locale locale2 = java.util.Locale.US;
        java.lang.Object[] objArr2 = new java.lang.Object[1];
        java.lang.Float f6 = this.lastCabinTemp;
        objArr2[0] = java.lang.Float.valueOf(f6 != null ? f6.floatValue() : 26.0f);
        java.lang.String str12 = java.lang.String.format(locale2, "%.1f", java.util.Arrays.copyOf(objArr2, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("KABIN & AC (HVAC)", "Suhu Aktual Kabin", str12 + " °C", true, "VHAL CAN: 0x21401227 (Sensor Interior Kabin)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("KABIN & AC (HVAC)", "Pemanas & Ventilasi Jok", "Tersedia", false, "VHAL CAN: 0x21401282 / 0x21401283 (Pilihan: OFF, Level 1, 2, 3)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BODY & PINTU", "Pintu Depan (FL / FR)", (this.isDoorFlOpen || this.isDoorFrOpen) ? "TERBUKA" : "Tertutup Rapat (CLOSED)", true, "VHAL: DOOR_POS Area 1 & 2 (Pilihan: CLOSED, OPEN)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BODY & PINTU", "Pintu Belakang (RL / RR)", (this.isDoorRlOpen || this.isDoorRrOpen) ? "TERBUKA" : "Tertutup Rapat (CLOSED)", true, "VHAL: DOOR_POS Area 4 & 8 (Pilihan: CLOSED, OPEN)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BODY & PINTU", "Pintu Bagasi Belakang (Trunk)", this.isTrunkOpen ? "TERBUKA" : "Tertutup Rapat (CLOSED)", true, "VHAL: DOOR_POS Area 16 (Pilihan: CLOSED, OPEN)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("BODY & PINTU", "Kap Mesin Depan (Hood)", this.isHoodOpen ? "TERBUKA" : "Terkunci Rapat (LOCKED)", true, "VHAL: DOOR_POS Area 32 (Pilihan: LOCKED, OPEN)"));
        if (this.isHazardLightOn) {
            str = "HAZARD (Kiri & Kanan Berkedip)";
        } else if (this.isLeftTurnSignalOn) {
            str = "SEN KIRI AKTIF (Panah Kiri Berkedip)";
        } else {
            str = this.isRightTurnSignalOn ? "SEN KANAN AKTIF (Panah Kanan Berkedip)" : "MATI (OFF / Posisi Netral)";
        }
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("PENCAHAYAAN & INDIKATOR", "Sinyal Belok (Turn Signal)", str, true, "VHAL: 0x11400408 / CAN 0x48F (Pilihan: NONE, LEFT, RIGHT, HAZARD)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("PENCAHAYAAN & INDIKATOR", "Lampu Peringatan Bahaya (Hazard)", this.isHazardLightOn ? "AKTIF (ON)" : "MATI (OFF)", true, "VHAL: 0x11400e03 / CAN 0x391 (Pilihan: OFF / 0, ON / 1)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("PENCAHAYAAN & INDIKATOR", "Mode Lampu Utama (Headlamp)", this.headlampMode, true, "VHAL CAN: 0x21401340 (Pilihan: OFF, AUTO, PARKING, LOW_BEAM, HIGH_BEAM)"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("PENCAHAYAAN & INDIKATOR", "Lampu Suasana Kabin (Ambient Light)", "64 Warna (Level 3)", false, "VHAL CAN: 0x21401341 / 0x21401343 (64 Warna LED, Kecerahan 1-5)"));
        try {
            android.car.hardware.property.CarPropertyManager carPropertyManager = this.carPropertyManager;
            if (carPropertyManager != null && (propertyList = carPropertyManager.getPropertyList()) != null) {
                size = propertyList.size();
            }
        } catch (java.lang.Throwable unused) {
        }
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Prosesor / SoC", "AutoChips AC8257 / NXP i.MX6 Quad-Core Cortex-A53", false, "Chipset Smart Multimedia Wuling Almaz Pateo"));
        java.lang.String[] SUPPORTED_ABIS = android.os.Build.SUPPORTED_ABIS;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Arsitektur CPU", kotlin.collections.ArraysKt.joinToString$default(SUPPORTED_ABIS, ", ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null), false, "Spesifikasi Platform Android"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Kapasitas RAM", "2 GB LPDDR3 (Pateo Smart Multimedia OS)", false, "Konfigurasi Memori HeadUnit"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Resolusi Layar Cockpit", "768 × 1024 / 960 × 1280, Vertical 10.4-inch (160 DPI)", false, "Layar Sentuh Vertikal 10.4\" Wuling Almaz RS"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Sistem Operasi", "Android " + android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ")", false, "Android Automotive OS"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Status Koneksi VHAL", this.isConnected ? "ONLINE (Terhubung ke Car Service Mobil)" : "STANDALONE / SIMULASI EMULATOR", false, "android.car.Car Service"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Sensor VHAL Terdaftar", size + " Properties Terdeteksi", false, "Total Register Telemetri Wuling Almaz"));
        arrayList.add(new com.j5evo.carlink.vehicle.VehicleTelemetryManager.VehicleDiagnosticItem("HARDWARE & SISTEM", "Status Garansi Pabrik", "100% AMAN (Non-Root, Read-Only User Space)", false, "Tidak memodifikasi partisi mobil"));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void stop() {
        android.car.Car car;
        try {
            try {
                if (this.locationManager != null && this.locationListener != null) {
                    this.locationManager.removeUpdates(this.locationListener);
                    this.locationManager = null;
                    this.locationListener = null;
                }
            } catch (java.lang.Throwable ignoredLoc) {}
            android.os.Handler handler = this.backgroundHandler;
            if (handler != null) {
                handler.removeCallbacks(this.periodicPollingRunnable);
            }
            android.os.HandlerThread handlerThread = this.backgroundThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            this.backgroundThread = null;
            this.backgroundHandler = null;
            try {
                this.context.unregisterReceiver(this.telemetryReceiver);
            } catch (java.lang.Throwable unused) {
            }
            android.car.hardware.property.CarPropertyManager carPropertyManager = this.carPropertyManager;
            if (carPropertyManager != null) {
                carPropertyManager.unregisterCallback(this.carPropertyCallback);
            }
            android.car.Car car2 = this.car;
            if (car2 != null && car2.isConnected() && (car = this.car) != null) {
                car.disconnect();
            }
        } catch (java.lang.Throwable th) {
            try {
                android.util.Log.w(TAG, "Error disconnecting car service: " + th.getMessage());
            } finally {
                this.car = null;
                this.carPropertyManager = null;
                this.isConnected = false;
            }
        }
    }
}
