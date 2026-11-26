package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.google.android.gms.car.CarMessageManager.CarMessageListener {
    private android.util.SparseArray<java.util.List<android.support.car.CarAppFocusManager.OnAppFocusChangedListener>> a = new android.util.SparseArray<>();
    private java.util.Map<java.lang.Integer, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback> b = new android.util.ArrayMap();
    private com.google.android.apps.auto.sdk.service.a.a c;

    b(com.google.android.apps.auto.sdk.service.a.a aVar) {
        this.c = aVar;
    }

    public final android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback a(int i) {
        android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback;
        synchronized (this) {
            onAppFocusOwnershipCallback = this.b.get(java.lang.Integer.valueOf(i));
        }
        return onAppFocusOwnershipCallback;
    }

    public final java.util.Set<java.lang.Integer> a(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) {
        java.util.HashSet hashSet;
        synchronized (this) {
            hashSet = new java.util.HashSet();
            for (java.lang.Integer num : new java.util.HashSet(this.b.keySet())) {
                if (b(num.intValue(), onAppFocusOwnershipCallback)) {
                    hashSet.add(num);
                }
            }
        }
        return hashSet;
    }

    public final void a(int i, android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener) {
        synchronized (this) {
            java.util.List<android.support.car.CarAppFocusManager.OnAppFocusChangedListener> list = this.a.get(i);
            if (list != null) {
                list.remove(onAppFocusChangedListener);
            }
        }
    }

    public final void a(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) {
        synchronized (this) {
            this.b.put(java.lang.Integer.valueOf(i), onAppFocusOwnershipCallback);
        }
    }

    public final void a(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener) {
        synchronized (this) {
            a(1, onAppFocusChangedListener);
            a(0, onAppFocusChangedListener);
        }
    }

    public final boolean a(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback, int i) {
        boolean z;
        synchronized (this) {
            z = onAppFocusOwnershipCallback == a(i);
        }
        return z;
    }

    public final void b(int i, android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener) {
        synchronized (this) {
            java.util.List<android.support.car.CarAppFocusManager.OnAppFocusChangedListener> list = this.a.get(i);
            if (list == null) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                arrayList.add(onAppFocusChangedListener);
                this.a.put(i, arrayList);
            } else if (!list.contains(onAppFocusChangedListener)) {
                list.add(onAppFocusChangedListener);
            }
        }
    }

    public final boolean b(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) {
        boolean z;
        synchronized (this) {
            if (this.b.get(java.lang.Integer.valueOf(i)) == onAppFocusOwnershipCallback) {
                this.b.remove(java.lang.Integer.valueOf(i));
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    @Override // com.google.android.gms.car.CarMessageManager.CarMessageListener
    public final void onIntegerMessage(int i, int i2, int i3) {
        synchronized (this) {
            java.util.List<android.support.car.CarAppFocusManager.OnAppFocusChangedListener> list = this.a.get(i);
            if (list != null && !list.isEmpty()) {
                boolean z = false;
                if (i != 0) {
                    if (i == 1 && i3 == 1) {
                        z = true;
                    }
                } else if (i3 == 1) {
                    z = true;
                }
                int iA = com.google.android.apps.auto.sdk.service.a.a.a(i);
                java.util.Iterator<android.support.car.CarAppFocusManager.OnAppFocusChangedListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onAppFocusChanged(this.c, iA, z);
                }
            }
        }
    }

    @Override // com.google.android.gms.car.CarMessageManager.CarMessageListener
    public final void onOwnershipLost(int i) {
        synchronized (this) {
            android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallbackA = a(i);
            if (onAppFocusOwnershipCallbackA != null) {
                onAppFocusOwnershipCallbackA.onAppFocusOwnershipLost(this.c, com.google.android.apps.auto.sdk.service.a.a.a(i));
                this.b.remove(java.lang.Integer.valueOf(i));
            }
        }
    }
}
