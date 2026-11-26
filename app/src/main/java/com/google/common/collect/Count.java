package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.collect.ElementTypesAreNonnullByDefault
final class Count implements java.io.Serializable {
    private int value;

    public void add(int i) {
        this.value += i;
    }

    public int addAndGet(int i) {
        int i2 = this.value + i;
        this.value = i2;
        return i2;
    }

    public int get() {
        return this.value;
    }

    public int getAndSet(int i) {
        int i2 = this.value;
        this.value = i;
        return i2;
    }

    public int hashCode() {
        return this.value;
    }

    public void set(int i) {
        this.value = i;
    }

    Count(int i) {
        this.value = i;
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        return (obj instanceof com.google.common.collect.Count) && ((com.google.common.collect.Count) obj).value == this.value;
    }

    public java.lang.String toString() {
        return java.lang.Integer.toString(this.value);
    }
}
