package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class DateTimeWithZone {
    private static final long MAX_ZONE_OFFSET_SECONDS = java.util.concurrent.TimeUnit.HOURS.toSeconds(1) * 18;
    private final long mTimeSinceEpochMillis;
    private final int mZoneOffsetSeconds;
    private final java.lang.String mZoneShortName;

    public long getTimeSinceEpochMillis() {
        return this.mTimeSinceEpochMillis;
    }

    public int getZoneOffsetSeconds() {
        return this.mZoneOffsetSeconds;
    }

    public java.lang.String getZoneShortName() {
        return this.mZoneShortName;
    }

    public java.lang.String toString() {
        return "[time since epoch (ms): " + this.mTimeSinceEpochMillis + "( " + new java.util.Date(this.mTimeSinceEpochMillis) + ")  zone offset (s): " + this.mZoneOffsetSeconds + ", zone: " + this.mZoneShortName + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Long.valueOf(this.mTimeSinceEpochMillis), java.lang.Integer.valueOf(this.mZoneOffsetSeconds), this.mZoneShortName);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.DateTimeWithZone)) {
            return false;
        }
        androidx.car.app.model.DateTimeWithZone dateTimeWithZone = (androidx.car.app.model.DateTimeWithZone) obj;
        return this.mTimeSinceEpochMillis == dateTimeWithZone.mTimeSinceEpochMillis && this.mZoneOffsetSeconds == dateTimeWithZone.mZoneOffsetSeconds && java.util.Objects.equals(this.mZoneShortName, dateTimeWithZone.mZoneShortName);
    }

    public static androidx.car.app.model.DateTimeWithZone create(long j, int i, java.lang.String str) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("Time since epoch must be greater than or equal to zero");
        }
        if (java.lang.Math.abs(i) > MAX_ZONE_OFFSET_SECONDS) {
            throw new java.lang.IllegalArgumentException("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (((java.lang.String) java.util.Objects.requireNonNull(str)).isEmpty()) {
            throw new java.lang.IllegalArgumentException("The time zone short name can not be null or empty");
        }
        return new androidx.car.app.model.DateTimeWithZone(j, i, str);
    }

    public static androidx.car.app.model.DateTimeWithZone create(long j, java.util.TimeZone timeZone) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("timeSinceEpochMillis must be greater than or equal to zero");
        }
        return create(j, (int) java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(((java.util.TimeZone) java.util.Objects.requireNonNull(timeZone)).getOffset(j)), timeZone.getDisplayName(false, 0));
    }

    public static androidx.car.app.model.DateTimeWithZone create(java.time.ZonedDateTime zonedDateTime) {
        return androidx.car.app.model.DateTimeWithZone.Api26Impl.create(zonedDateTime);
    }

    private DateTimeWithZone() {
        this.mTimeSinceEpochMillis = 0L;
        this.mZoneOffsetSeconds = 0;
        this.mZoneShortName = null;
    }

    private DateTimeWithZone(long j, int i, java.lang.String str) {
        this.mTimeSinceEpochMillis = j;
        this.mZoneOffsetSeconds = i;
        this.mZoneShortName = str;
    }

    private static final class Api26Impl {
        private Api26Impl() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.time.LocalDateTime] */
        public static androidx.car.app.model.DateTimeWithZone create(java.time.ZonedDateTime zonedDateTime) {
            ?? localDateTime = ((java.time.ZonedDateTime) java.util.Objects.requireNonNull(zonedDateTime)).toLocalDateTime();
            java.time.ZoneId zone = zonedDateTime.getZone();
            java.time.ZoneOffset offset = zone.getRules().getOffset((java.time.LocalDateTime) localDateTime);
            return androidx.car.app.model.DateTimeWithZone.create(java.util.concurrent.TimeUnit.SECONDS.toMillis(localDateTime.toEpochSecond(offset)), offset.getTotalSeconds(), zone.getDisplayName(java.time.format.TextStyle.SHORT, java.util.Locale.getDefault()));
        }
    }
}
