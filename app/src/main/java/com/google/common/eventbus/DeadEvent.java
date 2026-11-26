package com.google.common.eventbus;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.eventbus.ElementTypesAreNonnullByDefault
public class DeadEvent {
    private final java.lang.Object event;
    private final java.lang.Object source;

    public java.lang.Object getEvent() {
        return this.event;
    }

    public java.lang.Object getSource() {
        return this.source;
    }

    public DeadEvent(java.lang.Object obj, java.lang.Object obj2) {
        this.source = com.google.common.base.Preconditions.checkNotNull(obj);
        this.event = com.google.common.base.Preconditions.checkNotNull(obj2);
    }

    public java.lang.String toString() {
        return com.google.common.base.MoreObjects.toStringHelper(this).add("source", this.source).add(androidx.core.app.NotificationCompat.CATEGORY_EVENT, this.event).toString();
    }
}
