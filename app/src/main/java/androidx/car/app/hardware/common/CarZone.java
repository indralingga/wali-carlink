package androidx.car.app.hardware.common;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class CarZone {
    public static final int CAR_ZONE_COLUMN_ALL = 16;
    public static final int CAR_ZONE_COLUMN_CENTER = 48;
    public static final int CAR_ZONE_COLUMN_DRIVER = 80;
    public static final int CAR_ZONE_COLUMN_LEFT = 32;
    public static final int CAR_ZONE_COLUMN_PASSENGER = 96;
    public static final int CAR_ZONE_COLUMN_RIGHT = 64;
    public static final androidx.car.app.hardware.common.CarZone CAR_ZONE_GLOBAL = new androidx.car.app.hardware.common.CarZone.Builder().build();
    public static final int CAR_ZONE_ROW_ALL = 0;
    public static final int CAR_ZONE_ROW_EXCLUDE_FIRST = 4;
    public static final int CAR_ZONE_ROW_FIRST = 1;
    public static final int CAR_ZONE_ROW_SECOND = 2;
    public static final int CAR_ZONE_ROW_THIRD = 3;
    private final int mColumn;
    private final int mRow;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarZoneColumn {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarZoneRow {
    }

    public int getColumn() {
        return this.mColumn;
    }

    public int getRow() {
        return this.mRow;
    }

    CarZone(androidx.car.app.hardware.common.CarZone.Builder builder) {
        this.mRow = builder.mRow;
        this.mColumn = builder.mColumn;
    }

    public java.lang.String toString() {
        java.lang.String str;
        int i = this.mRow;
        java.lang.String str2 = "UNKNOWN";
        if (i == 0) {
            str = "CAR_ZONE_ROW_ALL";
        } else if (i == 1) {
            str = "CAR_ZONE_ROW_FIRST";
        } else if (i == 2) {
            str = "CAR_ZONE_ROW_SECOND";
        } else if (i != 3) {
            str = i != 4 ? "UNKNOWN" : "CAR_ZONE_ROW_EXCLUDE_FIRST";
        } else {
            str = "CAR_ZONE_ROW_THIRD";
        }
        int i2 = this.mColumn;
        if (i2 == 16) {
            str2 = "CAR_ZONE_COLUMN_ALL";
        } else if (i2 == 32) {
            str2 = "CAR_ZONE_COLUMN_LEFT";
        } else if (i2 == 48) {
            str2 = "CAR_ZONE_COLUMN_CENTER";
        } else if (i2 == 64) {
            str2 = "CAR_ZONE_COLUMN_RIGHT";
        } else if (i2 == 80) {
            str2 = "CAR_ZONE_COLUMN_DRIVER";
        } else if (i2 == 96) {
            str2 = "CAR_ZONE_COLUMN_PASSENGER";
        }
        return "[CarZone row value: " + str + ", column value: " + str2 + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(this.mRow), java.lang.Integer.valueOf(this.mColumn));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.common.CarZone)) {
            return false;
        }
        androidx.car.app.hardware.common.CarZone carZone = (androidx.car.app.hardware.common.CarZone) obj;
        return java.util.Objects.equals(java.lang.Integer.valueOf(this.mColumn), java.lang.Integer.valueOf(carZone.getColumn())) && java.util.Objects.equals(java.lang.Integer.valueOf(this.mRow), java.lang.Integer.valueOf(carZone.getRow()));
    }

    private CarZone() {
        this.mRow = 0;
        this.mColumn = 0;
    }

    public static final class Builder {
        int mRow = 0;
        int mColumn = 16;

        public androidx.car.app.hardware.common.CarZone.Builder setColumn(int i) {
            this.mColumn = i;
            return this;
        }

        public androidx.car.app.hardware.common.CarZone.Builder setRow(int i) {
            this.mRow = i;
            return this;
        }

        public androidx.car.app.hardware.common.CarZone build() {
            return new androidx.car.app.hardware.common.CarZone(this);
        }
    }
}
