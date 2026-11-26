package androidx.car.app.hardware.common;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class CarUnit {
    public static final int IMPERIAL_GALLON = 204;
    public static final int KILOMETER = 3;
    public static final int KILOMETERS_PER_HOUR = 102;
    public static final int LITER = 202;
    public static final int METER = 2;
    public static final int METERS_PER_SEC = 101;
    public static final int MILE = 4;
    public static final int MILES_PER_HOUR = 103;
    public static final int MILLILITER = 201;
    public static final int MILLIMETER = 1;
    public static final int US_GALLON = 203;

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarDistanceUnit {
    }

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarSpeedUnit {
    }

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarVolumeUnit {
    }

    public static java.lang.String toString(int i) {
        if (i == 1) {
            return "MILLIMETER";
        }
        if (i == 2) {
            return "METER";
        }
        if (i == 3) {
            return "KILOMETER";
        }
        if (i == 4) {
            return "MILE";
        }
        switch (i) {
            case 101:
                return "METERS_PER_SEC";
            case 102:
                return "KILOMETERS_PER_HOUR";
            case MILES_PER_HOUR /* 103 */:
                return "MILES_PER_HOUR ";
            default:
                switch (i) {
                    case 201:
                        return "MILLILITER";
                    case 202:
                        return "LITER";
                    case 203:
                        return "US_GALLON ";
                    case 204:
                        return "IMPERIAL_GALLON";
                    default:
                        return "UNKNOWN";
                }
        }
    }

    private CarUnit() {
    }
}
