package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.support.car.CarAppFocusManager {
    private com.google.android.gms.car.CarMessageManager a;
    private com.google.android.apps.auto.sdk.service.a.b b;

    public a(com.google.android.gms.car.CarMessageManager carMessageManager) {
        this.a = carMessageManager;
        com.google.android.apps.auto.sdk.service.a.b bVar = new com.google.android.apps.auto.sdk.service.a.b(this);
        this.b = bVar;
        this.a.registerMessageListener(bVar);
    }

    protected static int a(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        android.util.Log.d("CarAppFocusManagerGms", new java.lang.StringBuilder(28).append("Unknown category ").append(i).toString());
        throw new java.lang.IllegalArgumentException("invalid category type");
    }

    private final void a(int i, boolean z) throws com.google.android.gms.car.CarNotConnectedException {
        com.google.android.gms.car.CarMessageManager carMessageManager = this.a;
        int i2 = 1;
        if (i != 0 && i != 1) {
            android.util.Log.d("CarAppFocusManagerGms", new java.lang.StringBuilder(27).append("Unknown appType ").append(i).toString());
            throw new java.lang.IllegalArgumentException("invalid category");
        }
        if (i != 0) {
            if (i != 1) {
                android.util.Log.d("CarAppFocusManagerGms", new java.lang.StringBuilder(28).append("Unknown category ").append(i).toString());
                throw new java.lang.IllegalArgumentException("invalid category");
            }
            if (!z) {
                i2 = 0;
            }
        } else if (!z) {
            i2 = 2;
        }
        carMessageManager.sendIntegerMessage(i, 0, i2);
    }

    private static int b(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 0;
        }
        android.util.Log.d("CarAppFocusManagerGms", new java.lang.StringBuilder(27).append("Unknown appType ").append(i).toString());
        throw new java.lang.IllegalArgumentException("invalid app type");
    }

    @Override // android.support.car.CarAppFocusManager
    public final void abandonAppFocus(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) {
        java.lang.String str;
        java.lang.String str2;
        synchronized (this.b) {
            for (java.lang.Integer num : this.b.a(onAppFocusOwnershipCallback)) {
                try {
                    a(num.intValue(), false);
                    this.a.releaseCategory(num.intValue());
                } catch (com.google.android.gms.car.CarNotConnectedException e) {
                    e = e;
                    str = "CarAppFocusManagerGms";
                    str2 = "Abandoned app focus but car is not connected";
                    android.util.Log.d(str, str2, e);
                } catch (java.lang.IllegalStateException e2) {
                    e = e2;
                    str = "CarAppFocusManagerGms";
                    str2 = "Abandoned app focus but caller isn't the owner.  Ignoring.";
                    android.util.Log.d(str, str2, e);
                }
            }
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public final void abandonAppFocus(android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback, int i) {
        java.lang.String str;
        java.lang.String str2;
        int iB = b(i);
        synchronized (this.b) {
            if (this.b.a(iB) == onAppFocusOwnershipCallback) {
                this.b.b(iB, onAppFocusOwnershipCallback);
                try {
                    a(iB, false);
                    this.a.releaseCategory(iB);
                } catch (com.google.android.gms.car.CarNotConnectedException e) {
                    e = e;
                    str = "CarAppFocusManagerGms";
                    str2 = "Abandoned app focus but car is not connected";
                    android.util.Log.d(str, str2, e);
                } catch (java.lang.IllegalStateException e2) {
                    e = e2;
                    str = "CarAppFocusManagerGms";
                    str2 = "Abandoned app focus but caller isn't the owner.  Ignoring.";
                    android.util.Log.d(str, str2, e);
                }
            }
        }
    }

    @Override // android.support.car.CarAppFocusManager
    public final void addFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener, int i) throws android.support.car.CarNotConnectedException {
        this.b.b(b(i), onAppFocusChangedListener);
    }

    @Override // android.support.car.CarAppFocusManager
    public final boolean isOwningFocus(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) throws android.support.car.CarNotConnectedException {
        return this.b.a(onAppFocusOwnershipCallback, b(i));
    }

    @Override // android.support.car.CarManagerBase
    public final void onCarDisconnected() {
    }

    @Override // android.support.car.CarAppFocusManager
    public final void removeFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener) {
        this.b.a(onAppFocusChangedListener);
    }

    @Override // android.support.car.CarAppFocusManager
    public final void removeFocusListener(android.support.car.CarAppFocusManager.OnAppFocusChangedListener onAppFocusChangedListener, int i) {
        this.b.a(b(i), onAppFocusChangedListener);
    }

    @Override // android.support.car.CarAppFocusManager
    public final int requestAppFocus(int i, android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallback) throws java.lang.IllegalStateException, java.lang.SecurityException, android.support.car.CarNotConnectedException {
        if (onAppFocusOwnershipCallback == null) {
            throw new java.lang.IllegalArgumentException("null listener");
        }
        synchronized (this.b) {
            int iB = b(i);
            android.support.car.CarAppFocusManager.OnAppFocusOwnershipCallback onAppFocusOwnershipCallbackA = this.b.a(iB);
            if (onAppFocusOwnershipCallbackA == onAppFocusOwnershipCallback) {
                return 1;
            }
            if (onAppFocusOwnershipCallbackA != null) {
                onAppFocusOwnershipCallbackA.onAppFocusOwnershipLost(this, i);
                this.b.a(iB, onAppFocusOwnershipCallback);
                return 1;
            }
            try {
                boolean zAcquireCategory = this.a.acquireCategory(iB);
                if (zAcquireCategory) {
                    this.b.a(iB, onAppFocusOwnershipCallback);
                    a(iB, true);
                    onAppFocusOwnershipCallback.onAppFocusOwnershipGranted(this, i);
                }
                return zAcquireCategory ? 1 : 0;
            } catch (com.google.android.gms.car.CarNotConnectedException e) {
                throw new android.support.car.CarNotConnectedException(e);
            }
        }
    }
}
