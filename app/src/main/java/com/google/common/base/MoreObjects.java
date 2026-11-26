package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public final class MoreObjects {
    public static <T> T firstNonNull(@javax.annotation.CheckForNull T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new java.lang.NullPointerException("Both parameters are null");
    }

    public static com.google.common.base.MoreObjects.ToStringHelper toStringHelper(java.lang.Object obj) {
        return new com.google.common.base.MoreObjects.ToStringHelper(obj.getClass().getSimpleName());
    }

    public static com.google.common.base.MoreObjects.ToStringHelper toStringHelper(java.lang.Class<?> cls) {
        return new com.google.common.base.MoreObjects.ToStringHelper(cls.getSimpleName());
    }

    public static com.google.common.base.MoreObjects.ToStringHelper toStringHelper(java.lang.String str) {
        return new com.google.common.base.MoreObjects.ToStringHelper(str);
    }

    public static final class ToStringHelper {
        private final java.lang.String className;
        private final com.google.common.base.MoreObjects.ToStringHelper.ValueHolder holderHead;
        private com.google.common.base.MoreObjects.ToStringHelper.ValueHolder holderTail;
        private boolean omitEmptyValues;
        private boolean omitNullValues;

        public com.google.common.base.MoreObjects.ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        private ToStringHelper(java.lang.String str) {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = new com.google.common.base.MoreObjects.ToStringHelper.ValueHolder();
            this.holderHead = valueHolder;
            this.holderTail = valueHolder;
            this.omitNullValues = false;
            this.omitEmptyValues = false;
            this.className = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, @javax.annotation.CheckForNull java.lang.Object obj) {
            return addHolder(str, obj);
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, boolean z) {
            return addUnconditionalHolder(str, java.lang.String.valueOf(z));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, char c) {
            return addUnconditionalHolder(str, java.lang.String.valueOf(c));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, double d) {
            return addUnconditionalHolder(str, java.lang.String.valueOf(d));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, float f) {
            return addUnconditionalHolder(str, java.lang.String.valueOf(f));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, int i) {
            return addUnconditionalHolder(str, java.lang.String.valueOf(i));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String str, long j) {
            return addUnconditionalHolder(str, java.lang.String.valueOf(j));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(@javax.annotation.CheckForNull java.lang.Object obj) {
            return addHolder(obj);
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(boolean z) {
            return addUnconditionalHolder(java.lang.String.valueOf(z));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(char c) {
            return addUnconditionalHolder(java.lang.String.valueOf(c));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(double d) {
            return addUnconditionalHolder(java.lang.String.valueOf(d));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(float f) {
            return addUnconditionalHolder(java.lang.String.valueOf(f));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(int i) {
            return addUnconditionalHolder(java.lang.String.valueOf(i));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(long j) {
            return addUnconditionalHolder(java.lang.String.valueOf(j));
        }

        private static boolean isEmpty(java.lang.Object obj) {
            if (obj instanceof java.lang.CharSequence) {
                return ((java.lang.CharSequence) obj).length() == 0;
            }
            if (obj instanceof java.util.Collection) {
                return ((java.util.Collection) obj).isEmpty();
            }
            if (obj instanceof java.util.Map) {
                return ((java.util.Map) obj).isEmpty();
            }
            if (obj instanceof com.google.common.base.Optional) {
                return !((com.google.common.base.Optional) obj).isPresent();
            }
            return obj.getClass().isArray() && java.lang.reflect.Array.getLength(obj) == 0;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0032  */
        /* JADX WARN: Code duplicated, block: B:14:0x0039  */
        /* JADX WARN: Code duplicated, block: B:16:0x0046  */
        /* JADX WARN: Code duplicated, block: B:19:0x0062  */
        public java.lang.String toString() {
            boolean z = this.omitNullValues;
            boolean z2 = this.omitEmptyValues;
            java.lang.StringBuilder sbAppend = new java.lang.StringBuilder(32).append(this.className).append('{');
            java.lang.String str = "";
            for (com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = this.holderHead.next; valueHolder != null; valueHolder = valueHolder.next) {
                java.lang.Object obj = valueHolder.value;
                if (valueHolder instanceof com.google.common.base.MoreObjects.ToStringHelper.UnconditionalValueHolder) {
                    sbAppend.append(str);
                    if (valueHolder.name != null) {
                        sbAppend.append(valueHolder.name).append('=');
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        java.lang.String strDeepToString = java.util.Arrays.deepToString(new java.lang.Object[]{obj});
                        sbAppend.append((java.lang.CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sbAppend.append(obj);
                    }
                    str = ", ";
                } else if (obj == null) {
                    if (!z) {
                        sbAppend.append(str);
                        if (valueHolder.name != null) {
                            sbAppend.append(valueHolder.name).append('=');
                        }
                        if (obj == null) {
                            sbAppend.append(obj);
                        } else {
                            sbAppend.append(obj);
                        }
                        str = ", ";
                    }
                } else if (!z2 || !isEmpty(obj)) {
                    sbAppend.append(str);
                    if (valueHolder.name != null) {
                        sbAppend.append(valueHolder.name).append('=');
                    }
                    if (obj == null) {
                        sbAppend.append(obj);
                    } else {
                        sbAppend.append(obj);
                    }
                    str = ", ";
                }
            }
            return sbAppend.append('}').toString();
        }

        private com.google.common.base.MoreObjects.ToStringHelper.ValueHolder addHolder() {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = new com.google.common.base.MoreObjects.ToStringHelper.ValueHolder();
            this.holderTail.next = valueHolder;
            this.holderTail = valueHolder;
            return valueHolder;
        }

        private com.google.common.base.MoreObjects.ToStringHelper addHolder(@javax.annotation.CheckForNull java.lang.Object obj) {
            addHolder().value = obj;
            return this;
        }

        private com.google.common.base.MoreObjects.ToStringHelper addHolder(java.lang.String str, @javax.annotation.CheckForNull java.lang.Object obj) {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolderAddHolder = addHolder();
            valueHolderAddHolder.value = obj;
            valueHolderAddHolder.name = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
            return this;
        }

        private com.google.common.base.MoreObjects.ToStringHelper.UnconditionalValueHolder addUnconditionalHolder() {
            com.google.common.base.MoreObjects.ToStringHelper.UnconditionalValueHolder unconditionalValueHolder = new com.google.common.base.MoreObjects.ToStringHelper.UnconditionalValueHolder();
            this.holderTail.next = unconditionalValueHolder;
            this.holderTail = unconditionalValueHolder;
            return unconditionalValueHolder;
        }

        private com.google.common.base.MoreObjects.ToStringHelper addUnconditionalHolder(java.lang.Object obj) {
            addUnconditionalHolder().value = obj;
            return this;
        }

        private com.google.common.base.MoreObjects.ToStringHelper addUnconditionalHolder(java.lang.String str, java.lang.Object obj) {
            com.google.common.base.MoreObjects.ToStringHelper.UnconditionalValueHolder unconditionalValueHolderAddUnconditionalHolder = addUnconditionalHolder();
            unconditionalValueHolderAddUnconditionalHolder.value = obj;
            unconditionalValueHolderAddUnconditionalHolder.name = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
            return this;
        }

        private static class ValueHolder {

            @javax.annotation.CheckForNull
            java.lang.String name;

            @javax.annotation.CheckForNull
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder next;

            @javax.annotation.CheckForNull
            java.lang.Object value;

            private ValueHolder() {
            }
        }

        private static final class UnconditionalValueHolder extends com.google.common.base.MoreObjects.ToStringHelper.ValueHolder {
            private UnconditionalValueHolder() {
                super();
            }
        }
    }

    private MoreObjects() {
    }
}
