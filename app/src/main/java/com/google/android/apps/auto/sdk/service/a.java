package com.google.android.apps.auto.sdk.service;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public java.lang.Object a(com.google.android.gms.car.CarApi carApi, java.lang.String str) throws com.google.android.gms.car.CarNotSupportedException, com.google.android.gms.car.CarNotConnectedException {
        if (str.equals(com.google.android.apps.auto.sdk.service.CarFirstPartyManager.SERVICE_NAME)) {
            return new com.google.android.apps.auto.sdk.service.a.c((com.google.android.gms.car.CarFirstPartyManager) carApi.getCarManager(com.google.android.apps.auto.sdk.service.CarFirstPartyManager.SERVICE_NAME));
        }
        return null;
    }
}
