package com.google.j2objc.annotations;

/* JADX INFO: loaded from: classes2.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.LOCAL_VARIABLE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
public @interface LoopTranslation {

    public enum LoopStyle {
        JAVA_ITERATOR,
        FAST_ENUMERATION
    }

    com.google.j2objc.annotations.LoopTranslation.LoopStyle value();
}
