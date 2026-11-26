package com.google.android.apps.auto.sdk.nav.state;

/* JADX INFO: loaded from: classes2.dex */
public class TurnEvent extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.nav.state.TurnEvent> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.nav.state.TurnEvent.class);
    private int a;
    private int c;
    private int d;
    private int e;
    private byte[] f;
    private int j;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private java.lang.CharSequence b = "";

    public static class Builder {
        private com.google.android.apps.auto.sdk.nav.state.TurnEvent a;

        public Builder() {
            this.a = new com.google.android.apps.auto.sdk.nav.state.TurnEvent();
        }

        public Builder(com.google.android.apps.auto.sdk.nav.state.TurnEvent turnEvent) {
            this.a = turnEvent;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent build() {
            return this.a;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setRoundaboutTurnEvent(int i, int i2) throws java.lang.IllegalArgumentException {
            if (i > 360 || i <= 0) {
                throw new java.lang.IllegalArgumentException("Turn angle must be in [1, 360]");
            }
            if (i2 <= 0) {
                throw new java.lang.IllegalArgumentException("Turn number must be > 0");
            }
            this.a.a = 13;
            this.a.d = i;
            this.a.e = i2;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setSecondsUntilTurnEvent(int i) throws java.lang.IllegalArgumentException {
            if (i < 0) {
                throw new java.lang.IllegalArgumentException("turnEtaSeconds must be >= 0");
            }
            this.a.h = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnDisplayDistanceE3(int i) throws java.lang.IllegalArgumentException {
            if (i < 0) {
                throw new java.lang.IllegalArgumentException("displayDistanceE3 must be >= 0");
            }
            this.a.i = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnDistanceMeters(int i) throws java.lang.IllegalArgumentException {
            if (i < 0) {
                throw new java.lang.IllegalArgumentException("distanceMeters must be >= 0");
            }
            this.a.g = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnDistanceUnit(int i) {
            this.a.j = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnEventRoadName(java.lang.CharSequence charSequence) {
            if (charSequence == null) {
                throw new java.lang.IllegalArgumentException("Road name must not be null");
            }
            this.a.b = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnEventType(int i) throws java.lang.IllegalArgumentException {
            if (i <= 0 || i > 19) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(33).append("turnEvent is invalid: ").append(i).toString());
            }
            this.a.a = i;
            this.a.d = -1;
            this.a.e = -1;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnImage(byte[] bArr) {
            this.a.f = bArr;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.TurnEvent.Builder setTurnSide(int i) throws java.lang.IllegalArgumentException {
            if (i < 0 || i > 2) {
                throw new java.lang.IllegalArgumentException("turnSide must be one of TurnSide.LEFT, TurnSide.RIGHT or TurnSide.UNKNOWN");
            }
            this.a.c = i;
            return this;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface DistanceUnit {
        public static final int FEET = 6;
        public static final int KILOMETERS = 2;
        public static final int KILOMETERS_P1 = 3;
        public static final int METERS = 1;
        public static final int MILES = 4;
        public static final int MILES_P1 = 5;
        public static final int UNKNOWN = 0;
        public static final int YARDS = 7;
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TurnEventType {
        public static final int DEPART = 1;
        public static final int DESTINATION = 19;
        public static final int FERRY_BOAT = 16;
        public static final int FERRY_TRAIN = 17;
        public static final int FORK = 9;
        public static final int MERGE = 10;
        public static final int NAME_CHANGE = 2;
        public static final int OFF_RAMP = 8;
        public static final int ON_RAMP = 7;
        public static final int ROUNDABOUT_ENTER = 11;
        public static final int ROUNDABOUT_ENTER_AND_EXIT = 13;
        public static final int ROUNDABOUT_EXIT = 12;
        public static final int SHARP_TURN = 5;
        public static final int SLIGHT_TURN = 3;
        public static final int STRAIGHT = 14;
        public static final int TURN = 4;
        public static final int UNKNOWN = 0;
        public static final int U_TURN = 6;
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TurnSide {
        public static final int LEFT = 1;
        public static final int RIGHT = 2;
        public static final int UNKNOWN = 0;
    }

    public int getSecondsUntilTurnEvent() {
        return this.h;
    }

    public int getTurnAngle() {
        return this.d;
    }

    public int getTurnDisplayDistanceE3() {
        return this.i;
    }

    public int getTurnDistanceMeters() {
        return this.g;
    }

    public int getTurnDistanceUnit() {
        return this.j;
    }

    public java.lang.CharSequence getTurnEventRoadName() {
        return this.b;
    }

    public int getTurnEventType() {
        return this.a;
    }

    public byte[] getTurnImage() {
        return this.f;
    }

    public int getTurnNumber() {
        return this.e;
    }

    public int getTurnSide() {
        return this.c;
    }

    public boolean hasSecondsUntilTurnEvent() {
        return this.h != -1;
    }

    public boolean hasTurnAngle() {
        return this.d > 0;
    }

    public boolean hasTurnDisplayDistanceE3() {
        return this.i != -1;
    }

    public boolean hasTurnDistanceMeters() {
        return this.g != -1;
    }

    public boolean hasTurnNumber() {
        return this.e > 0;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.a = bundle.getInt("turn_event");
        this.b = bundle.getCharSequence("turn_event_road", "");
        this.c = bundle.getInt("turn_event_side");
        this.d = bundle.getInt("turn_angle");
        this.e = bundle.getInt("turn_number");
        this.f = bundle.getByteArray("turn_image");
        this.g = bundle.getInt("turn_distance", -1);
        this.h = bundle.getInt("sec_to_turn", -1);
        this.j = bundle.getInt("turn_unit");
        this.i = bundle.getInt("turn_distance_e3", -1);
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putInt("turn_event", this.a);
        bundle.putCharSequence("turn_event_road", this.b);
        bundle.putInt("turn_event_side", this.c);
        bundle.putInt("turn_angle", this.d);
        bundle.putInt("turn_number", this.e);
        bundle.putByteArray("turn_image", this.f);
        bundle.putInt("turn_distance", this.g);
        bundle.putInt("sec_to_turn", this.h);
        bundle.putInt("turn_unit", this.j);
        bundle.putInt("turn_distance_e3", this.i);
    }
}
