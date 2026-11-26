package androidx.compose.runtime.collection;

/* JADX INFO: compiled from: ScopeMap.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\rJ\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0086\u0002J4\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\r0\u0017H\u0086\bJ\u001b\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u001dJ.\u0010\u001e\u001a\u00020\r2#\b\u0004\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00130\u0017H\u0086\bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006 "}, d2 = {"Landroidx/compose/runtime/collection/ScopeMap;", "T", "", "()V", "map", "Landroidx/collection/MutableScatterMap;", "getMap", "()Landroidx/collection/MutableScatterMap;", "size", "", "getSize", "()I", "add", "", "key", "scope", "(Ljava/lang/Object;Ljava/lang/Object;)V", "clear", "contains", "", "element", "forEachScopeOf", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeScope", "(Ljava/lang/Object;)V", "removeScopeIf", "predicate", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScopeMap<T> {
    public static final int $stable = 8;
    private final androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> map = androidx.collection.ScatterMapKt.mutableScatterMapOf();

    public final androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> getMap() {
        return this.map;
    }

    public final int getSize() {
        return this.map.get_size();
    }

    public final boolean contains(java.lang.Object element) {
        return this.map.containsKey(element);
    }

    public final void forEachScopeOf(java.lang.Object key, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> block) {
        java.lang.Object obj = getMap().get(key);
        if (obj == null) {
            return;
        }
        if (obj instanceof androidx.collection.MutableScatterSet) {
            androidx.collection.MutableScatterSet mutableScatterSet = (androidx.collection.MutableScatterSet) obj;
            java.lang.Object[] objArr = mutableScatterSet.elements;
            long[] jArr = mutableScatterSet.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            block.invoke(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        } else {
            block.invoke(obj);
        }
    }

    public final void clear() {
        this.map.clear();
    }

    public final boolean remove(java.lang.Object key, T scope) {
        java.lang.Object obj = this.map.get(key);
        if (obj == null) {
            return false;
        }
        if (obj instanceof androidx.collection.MutableScatterSet) {
            androidx.collection.MutableScatterSet mutableScatterSet = (androidx.collection.MutableScatterSet) obj;
            boolean zRemove = mutableScatterSet.remove(scope);
            if (zRemove && mutableScatterSet.isEmpty()) {
                this.map.remove(key);
            }
            return zRemove;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(obj, scope)) {
            return false;
        }
        this.map.remove(key);
        return true;
    }

    public final void removeScopeIf(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> predicate) {
        long[] jArr;
        int i;
        int i2;
        int i3;
        long j;
        int i4;
        boolean zBooleanValue;
        int i5;
        androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> map = getMap();
        long[] jArr2 = map.metadata;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j2 = jArr2[i6];
            char c = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((j2 & 255) < 128) {
                        int i10 = (i6 << 3) + i9;
                        java.lang.Object obj = map.keys[i10];
                        java.lang.Object obj2 = map.values[i10];
                        if (obj2 instanceof androidx.collection.MutableScatterSet) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1>");
                            androidx.collection.MutableScatterSet mutableScatterSet = (androidx.collection.MutableScatterSet) obj2;
                            java.lang.Object[] objArr = mutableScatterSet.elements;
                            long[] jArr3 = mutableScatterSet.metadata;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j4 = jArr3[i11];
                                    i3 = i8;
                                    long[] jArr4 = jArr3;
                                    j = -9187201950435737472L;
                                    if ((((~j4) << c) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j4 & 255) < 128) {
                                                int i14 = (i11 << 3) + i13;
                                                i5 = i6;
                                                if (predicate.invoke(objArr[i14]).booleanValue()) {
                                                    mutableScatterSet.removeElementAt(i14);
                                                }
                                            } else {
                                                i5 = i6;
                                            }
                                            j4 >>= 8;
                                            i13++;
                                            i6 = i5;
                                        }
                                        i2 = i6;
                                        if (i12 != 8) {
                                            break;
                                        }
                                    } else {
                                        i2 = i6;
                                    }
                                    if (i11 == length2) {
                                        break;
                                    }
                                    i11++;
                                    i8 = i3;
                                    jArr3 = jArr4;
                                    i6 = i2;
                                    c = 7;
                                }
                            } else {
                                i2 = i6;
                                i3 = i8;
                                j = -9187201950435737472L;
                            }
                            zBooleanValue = mutableScatterSet.isEmpty();
                        } else {
                            i2 = i6;
                            i3 = i8;
                            j = j3;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                            zBooleanValue = predicate.invoke(obj2).booleanValue();
                        }
                        if (zBooleanValue) {
                            map.removeValueAt(i10);
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr2;
                        length = length;
                        i2 = i6;
                        i3 = i8;
                        j = j3;
                        i4 = i7;
                    }
                    j2 >>= i4;
                    i9++;
                    i7 = i4;
                    j3 = j;
                    jArr2 = jArr2;
                    length = length;
                    i8 = i3;
                    i6 = i2;
                    c = 7;
                }
                jArr = jArr2;
                int i15 = length;
                int i16 = i6;
                if (i8 != i7) {
                    return;
                }
                length = i15;
                i = i16;
            } else {
                jArr = jArr2;
                i = i6;
            }
            if (i == length) {
                return;
            }
            i6 = i + 1;
            jArr2 = jArr;
        }
    }

    public final void add(java.lang.Object key, T scope) {
        androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> mutableScatterMap = this.map;
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(key);
        boolean z = iFindInsertIndex < 0;
        java.lang.Object obj = z ? null : mutableScatterMap.values[iFindInsertIndex];
        if (obj != null) {
            if (obj instanceof androidx.collection.MutableScatterSet) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<T of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>");
                ((androidx.collection.MutableScatterSet) obj).add(scope);
            } else if (obj != scope) {
                androidx.collection.MutableScatterSet mutableScatterSet = new androidx.collection.MutableScatterSet(0, 1, null);
                kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.add$lambda$0");
                mutableScatterSet.add(obj);
                mutableScatterSet.add(scope);
                scope = (T) mutableScatterSet;
            }
            scope = (T) obj;
        }
        if (z) {
            int i = ~iFindInsertIndex;
            mutableScatterMap.keys[i] = key;
            mutableScatterMap.values[i] = scope;
            return;
        }
        mutableScatterMap.values[iFindInsertIndex] = scope;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00da A[PHI: r22 r24 r25 r26 r28
  0x00da: PHI (r22v3 long) = (r22v2 long), (r22v6 long) binds: [B:38:0x00d8, B:35:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r24v6 long[]) = (r24v5 long[]), (r24v8 long[]) binds: [B:38:0x00d8, B:35:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r25v4 int) = (r25v3 int), (r25v6 int) binds: [B:38:0x00d8, B:35:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r26v3 int) = (r26v2 int), (r26v6 int) binds: [B:38:0x00d8, B:35:0x00c6] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r28v4 int) = (r28v3 int), (r28v7 int) binds: [B:38:0x00d8, B:35:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    public final void removeScope(T scope) {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> map = getMap();
        long[] jArr3 = map.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j2 = jArr3[i7];
            char c = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8;
                int i9 = 8 - ((~(i7 - length)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j2 & 255) < 128) {
                        int i11 = (i7 << 3) + i10;
                        java.lang.Object obj = map.keys[i11];
                        java.lang.Object obj2 = map.values[i11];
                        if (obj2 instanceof androidx.collection.MutableScatterSet) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1>");
                            androidx.collection.MutableScatterSet mutableScatterSet = (androidx.collection.MutableScatterSet) obj2;
                            java.lang.Object[] objArr = mutableScatterSet.elements;
                            long[] jArr4 = mutableScatterSet.metadata;
                            int length2 = jArr4.length - 2;
                            jArr2 = jArr3;
                            i2 = length;
                            if (length2 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j4 = jArr4[i12];
                                    i4 = i9;
                                    long[] jArr5 = jArr4;
                                    j = -9187201950435737472L;
                                    if ((((~j4) << c) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j4 & 255) < 128) {
                                                int i15 = (i12 << 3) + i14;
                                                i6 = i7;
                                                if (objArr[i15] == scope) {
                                                    mutableScatterSet.removeElementAt(i15);
                                                }
                                            } else {
                                                i6 = i7;
                                            }
                                            j4 >>= 8;
                                            i14++;
                                            i7 = i6;
                                        }
                                        i3 = i7;
                                        if (i13 != 8) {
                                            break;
                                        }
                                    } else {
                                        i3 = i7;
                                    }
                                    if (i12 == length2) {
                                        break;
                                    }
                                    i12++;
                                    i9 = i4;
                                    jArr4 = jArr5;
                                    i7 = i3;
                                    c = 7;
                                }
                            } else {
                                i3 = i7;
                                i4 = i9;
                                j = -9187201950435737472L;
                            }
                            if (mutableScatterSet.isEmpty()) {
                                map.removeValueAt(i11);
                            }
                        } else {
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i7;
                            i4 = i9;
                            j = j3;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                            if (obj2 == scope) {
                                map.removeValueAt(i11);
                            }
                        }
                        i5 = 8;
                    } else {
                        jArr2 = jArr3;
                        i2 = length;
                        i3 = i7;
                        i4 = i9;
                        j = j3;
                        i5 = i8;
                    }
                    j2 >>= i5;
                    i10++;
                    i8 = i5;
                    j3 = j;
                    jArr3 = jArr2;
                    length = i2;
                    i9 = i4;
                    i7 = i3;
                    c = 7;
                }
                jArr = jArr3;
                int i16 = length;
                int i17 = i7;
                if (i9 != i8) {
                    return;
                }
                length = i16;
                i = i17;
            } else {
                jArr = jArr3;
                i = i7;
            }
            if (i == length) {
                return;
            }
            i7 = i + 1;
            jArr3 = jArr;
        }
    }
}
