package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public class Joiner {
    private final java.lang.String separator;

    public static com.google.common.base.Joiner on(java.lang.String str) {
        return new com.google.common.base.Joiner(str);
    }

    public static com.google.common.base.Joiner on(char c) {
        return new com.google.common.base.Joiner(java.lang.String.valueOf(c));
    }

    private Joiner(java.lang.String str) {
        this.separator = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
    }

    private Joiner(com.google.common.base.Joiner joiner) {
        this.separator = joiner.separator;
    }

    public <A extends java.lang.Appendable> A appendTo(A a, java.lang.Iterable<? extends java.lang.Object> iterable) throws java.io.IOException {
        return (A) appendTo(a, iterable.iterator());
    }

    public <A extends java.lang.Appendable> A appendTo(A a, java.util.Iterator<? extends java.lang.Object> it) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(a);
        if (it.hasNext()) {
            a.append(toString(it.next()));
            while (it.hasNext()) {
                a.append(this.separator);
                a.append(toString(it.next()));
            }
        }
        return a;
    }

    public final <A extends java.lang.Appendable> A appendTo(A a, java.lang.Object[] objArr) throws java.io.IOException {
        return (A) appendTo(a, java.util.Arrays.asList(objArr));
    }

    public final <A extends java.lang.Appendable> A appendTo(A a, @javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2, java.lang.Object... objArr) throws java.io.IOException {
        return (A) appendTo(a, iterable(obj, obj2, objArr));
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, java.lang.Iterable<? extends java.lang.Object> iterable) {
        return appendTo(sb, iterable.iterator());
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, java.util.Iterator<? extends java.lang.Object> it) {
        try {
            appendTo(sb, it);
            return sb;
        } catch (java.io.IOException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, java.lang.Object[] objArr) {
        return appendTo(sb, (java.lang.Iterable<? extends java.lang.Object>) java.util.Arrays.asList(objArr));
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, @javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2, java.lang.Object... objArr) {
        return appendTo(sb, iterable(obj, obj2, objArr));
    }

    public final java.lang.String join(java.lang.Iterable<? extends java.lang.Object> iterable) {
        return join(iterable.iterator());
    }

    public final java.lang.String join(java.util.Iterator<? extends java.lang.Object> it) {
        return appendTo(new java.lang.StringBuilder(), it).toString();
    }

    public final java.lang.String join(java.lang.Object[] objArr) {
        return join(java.util.Arrays.asList(objArr));
    }

    public final java.lang.String join(@javax.annotation.CheckForNull java.lang.Object obj, @javax.annotation.CheckForNull java.lang.Object obj2, java.lang.Object... objArr) {
        return join(iterable(obj, obj2, objArr));
    }

    public com.google.common.base.Joiner useForNull(final java.lang.String str) {
        com.google.common.base.Preconditions.checkNotNull(str);
        return new com.google.common.base.Joiner(this) { // from class: com.google.common.base.Joiner.1
            @Override // com.google.common.base.Joiner
            java.lang.CharSequence toString(@javax.annotation.CheckForNull java.lang.Object obj) {
                return obj == null ? str : com.google.common.base.Joiner.this.toString(obj);
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner useForNull(java.lang.String str2) {
                throw new java.lang.UnsupportedOperationException("already specified useForNull");
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner skipNulls() {
                throw new java.lang.UnsupportedOperationException("already specified useForNull");
            }
        };
    }

    public com.google.common.base.Joiner skipNulls() {
        return new com.google.common.base.Joiner(this) { // from class: com.google.common.base.Joiner.2
            @Override // com.google.common.base.Joiner
            public <A extends java.lang.Appendable> A appendTo(A a, java.util.Iterator<? extends java.lang.Object> it) throws java.io.IOException {
                com.google.common.base.Preconditions.checkNotNull(a, "appendable");
                com.google.common.base.Preconditions.checkNotNull(it, "parts");
                while (it.hasNext()) {
                    java.lang.Object next = it.next();
                    if (next != null) {
                        a.append(com.google.common.base.Joiner.this.toString(next));
                        break;
                    }
                }
                while (it.hasNext()) {
                    java.lang.Object next2 = it.next();
                    if (next2 != null) {
                        a.append(com.google.common.base.Joiner.this.separator);
                        a.append(com.google.common.base.Joiner.this.toString(next2));
                    }
                }
                return a;
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner useForNull(java.lang.String str) {
                throw new java.lang.UnsupportedOperationException("already specified skipNulls");
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner.MapJoiner withKeyValueSeparator(java.lang.String str) {
                throw new java.lang.UnsupportedOperationException("can't use .skipNulls() with maps");
            }
        };
    }

    public com.google.common.base.Joiner.MapJoiner withKeyValueSeparator(char c) {
        return withKeyValueSeparator(java.lang.String.valueOf(c));
    }

    public com.google.common.base.Joiner.MapJoiner withKeyValueSeparator(java.lang.String str) {
        return new com.google.common.base.Joiner.MapJoiner(str);
    }

    public static final class MapJoiner {
        private final com.google.common.base.Joiner joiner;
        private final java.lang.String keyValueSeparator;

        private MapJoiner(com.google.common.base.Joiner joiner, java.lang.String str) {
            this.joiner = joiner;
            this.keyValueSeparator = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(str);
        }

        public <A extends java.lang.Appendable> A appendTo(A a, java.util.Map<?, ?> map) throws java.io.IOException {
            return (A) appendTo(a, map.entrySet());
        }

        public java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, java.util.Map<?, ?> map) {
            return appendTo(sb, (java.lang.Iterable<? extends java.util.Map.Entry<?, ?>>) map.entrySet());
        }

        public <A extends java.lang.Appendable> A appendTo(A a, java.lang.Iterable<? extends java.util.Map.Entry<?, ?>> iterable) throws java.io.IOException {
            return (A) appendTo(a, iterable.iterator());
        }

        public <A extends java.lang.Appendable> A appendTo(A a, java.util.Iterator<? extends java.util.Map.Entry<?, ?>> it) throws java.io.IOException {
            com.google.common.base.Preconditions.checkNotNull(a);
            if (it.hasNext()) {
                java.util.Map.Entry<?, ?> next = it.next();
                a.append(this.joiner.toString(next.getKey()));
                a.append(this.keyValueSeparator);
                a.append(this.joiner.toString(next.getValue()));
                while (it.hasNext()) {
                    a.append(this.joiner.separator);
                    java.util.Map.Entry<?, ?> next2 = it.next();
                    a.append(this.joiner.toString(next2.getKey()));
                    a.append(this.keyValueSeparator);
                    a.append(this.joiner.toString(next2.getValue()));
                }
            }
            return a;
        }

        public java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, java.lang.Iterable<? extends java.util.Map.Entry<?, ?>> iterable) {
            return appendTo(sb, iterable.iterator());
        }

        public java.lang.StringBuilder appendTo(java.lang.StringBuilder sb, java.util.Iterator<? extends java.util.Map.Entry<?, ?>> it) {
            try {
                appendTo(sb, it);
                return sb;
            } catch (java.io.IOException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        public java.lang.String join(java.util.Map<?, ?> map) {
            return join(map.entrySet());
        }

        public java.lang.String join(java.lang.Iterable<? extends java.util.Map.Entry<?, ?>> iterable) {
            return join(iterable.iterator());
        }

        public java.lang.String join(java.util.Iterator<? extends java.util.Map.Entry<?, ?>> it) {
            return appendTo(new java.lang.StringBuilder(), it).toString();
        }

        public com.google.common.base.Joiner.MapJoiner useForNull(java.lang.String str) {
            return new com.google.common.base.Joiner.MapJoiner(this.joiner.useForNull(str), this.keyValueSeparator);
        }
    }

    java.lang.CharSequence toString(@javax.annotation.CheckForNull java.lang.Object obj) {
        java.util.Objects.requireNonNull(obj);
        return obj instanceof java.lang.CharSequence ? (java.lang.CharSequence) obj : obj.toString();
    }

    private static java.lang.Iterable<java.lang.Object> iterable(@javax.annotation.CheckForNull final java.lang.Object obj, @javax.annotation.CheckForNull final java.lang.Object obj2, final java.lang.Object[] objArr) {
        com.google.common.base.Preconditions.checkNotNull(objArr);
        return new java.util.AbstractList<java.lang.Object>() { // from class: com.google.common.base.Joiner.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return objArr.length + 2;
            }

            @Override // java.util.AbstractList, java.util.List
            @javax.annotation.CheckForNull
            public java.lang.Object get(int i) {
                if (i != 0) {
                    return i != 1 ? objArr[i - 2] : obj2;
                }
                return obj;
            }
        };
    }
}
