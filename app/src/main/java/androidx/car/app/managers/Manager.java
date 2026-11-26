package androidx.car.app.managers;

/* JADX INFO: loaded from: classes.dex */
public interface Manager {
    static <U extends androidx.car.app.managers.Manager> U create(java.lang.Class<U> cls, java.lang.String str, java.lang.Object... objArr) {
        try {
            java.lang.Class<?> cls2 = java.lang.Class.forName(str);
            java.lang.Class<?>[] clsArr = new java.lang.Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = objArr[i].getClass();
            }
            return cls.cast(cls2.getConstructor(clsArr).newInstance(objArr));
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        } catch (java.lang.ReflectiveOperationException e) {
            throw new java.lang.IllegalStateException("Mismatch with artifact", e);
        }
    }
}
