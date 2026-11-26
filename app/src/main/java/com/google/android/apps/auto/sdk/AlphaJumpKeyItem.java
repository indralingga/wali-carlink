package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class AlphaJumpKeyItem extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.AlphaJumpKeyItem> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.AlphaJumpKeyItem.class);
    private char a;
    private boolean b;
    private int c = -1;

    public static class Builder {
        private com.google.android.apps.auto.sdk.AlphaJumpKeyItem a = new com.google.android.apps.auto.sdk.AlphaJumpKeyItem();

        public com.google.android.apps.auto.sdk.AlphaJumpKeyItem build() {
            if (this.a.a == 0) {
                throw new java.lang.IllegalArgumentException("The character must be non-null.");
            }
            if (!com.google.android.apps.auto.sdk.AlphaJumpMenuAdapter.SUPPORTED_CHARACTER_SET.contains(java.lang.Character.valueOf(this.a.a))) {
                throw new java.lang.IllegalArgumentException("The character is not supported.");
            }
            if (this.a.b && this.a.c == -1) {
                throw new java.lang.IllegalArgumentException("The character is enabled but there is not a jump position.");
            }
            return this.a;
        }

        public com.google.android.apps.auto.sdk.AlphaJumpKeyItem.Builder setCharacter(char c) {
            this.a.a = c;
            return this;
        }

        public com.google.android.apps.auto.sdk.AlphaJumpKeyItem.Builder setEnabled(boolean z) {
            this.a.b = z;
            return this;
        }

        public com.google.android.apps.auto.sdk.AlphaJumpKeyItem.Builder setJumpPosition(int i) {
            this.a.c = i;
            return this;
        }
    }

    AlphaJumpKeyItem() {
    }

    public char getCharacter() {
        return this.a;
    }

    public int getJumpPosition() {
        return this.c;
    }

    public boolean isEnabled() {
        return this.b;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.a = bundle.getChar("character");
        this.b = bundle.getBoolean("is_enabled");
        this.c = bundle.getInt("jump_position");
    }

    @Override // com.google.android.apps.auto.sdk.a
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[AlphaJumpKeyItem , character ");
        sb.append(this.a).append(", isEnabled ").append(this.b).append(", jumpPosition ").append(this.c).append("]");
        return sb.toString();
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putChar("character", this.a);
        bundle.putBoolean("is_enabled", this.b);
        bundle.putInt("jump_position", this.c);
    }
}
