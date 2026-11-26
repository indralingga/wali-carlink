package android.support.car.hardware;

/* JADX INFO: loaded from: classes.dex */
public class CarSensorConfig {
    private static final int RAW_BUNDLE_SIZE = 4;
    private static final int WHEEL_TICK_DISTANCE_BUNDLE_SIZE = 6;
    public static final java.lang.String WHEEL_TICK_DISTANCE_FRONT_LEFT_UM_PER_TICK = "android.car.wheelTickDistanceFrontLeftUmPerTick";
    public static final java.lang.String WHEEL_TICK_DISTANCE_FRONT_RIGHT_UM_PER_TICK = "android.car.wheelTickDistanceFrontRightUmPerTick";
    public static final java.lang.String WHEEL_TICK_DISTANCE_REAR_LEFT_UM_PER_TICK = "android.car.wheelTickDistanceRearLeftUmPerTick";
    public static final java.lang.String WHEEL_TICK_DISTANCE_REAR_RIGHT_UM_PER_TICK = "android.car.wheelTickDistanceRearRightUmPerTick";
    public static final java.lang.String WHEEL_TICK_DISTANCE_SUPPORTED_WHEELS = "android.car.wheelTickDistanceSupportedWhheels";
    private final android.os.Bundle mConfig;
    private final int mType;

    public CarSensorConfig(int i, android.os.Bundle bundle) {
        this.mType = i;
        this.mConfig = bundle.deepCopy();
    }

    private void checkType(int i) {
        if (this.mType != i) {
            throw new java.lang.UnsupportedOperationException(java.lang.String.format("Invalid sensor type: expected %d, got %d", java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(this.mType)));
        }
    }

    public int getInt(java.lang.String str) {
        if (this.mConfig.containsKey(str)) {
            return this.mConfig.getInt(str);
        }
        throw new java.lang.IllegalArgumentException("SensorType " + this.mType + " does not contain key: " + str);
    }

    public int getType() {
        return this.mType;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(getClass().getName() + "[");
        sb.append("mConfig: " + this.mConfig.toString());
        sb.append("mType: " + this.mType);
        sb.append("]");
        return sb.toString();
    }
}
