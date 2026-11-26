package androidx.car.app.serialization;

/* JADX INFO: loaded from: classes.dex */
public final class Bundler {
    private static final int CLASS = 8;
    private static final int ENUM = 7;
    private static final int IBINDER = 9;
    static final java.lang.String ICON_COMPAT_ANDROIDX = "androidx.core.graphics.drawable.IconCompat";
    static final java.lang.String ICON_COMPAT_SUPPORT = "androidx.core.graphics.drawable.IconCompat";
    private static final int IINTERFACE = 1;
    private static final int IMAGE = 6;
    private static final int LIST = 4;
    private static final int MAP = 2;
    private static final int MAX_VALUE_LOG_LENGTH = 32;
    private static final int OBJECT = 5;
    private static final int PERSON = 10;
    private static final int PRIMITIVE = 0;
    private static final boolean REDACT_LOG_VALUES = true;
    private static final int SET = 3;
    private static final java.lang.String TAG_1 = "tag_1";
    private static final java.lang.String TAG_2 = "tag_2";
    private static final java.lang.String TAG_CLASS_NAME = "tag_class_name";
    private static final java.lang.String TAG_CLASS_TYPE = "tag_class_type";
    private static final java.lang.String TAG_VALUE = "tag_value";
    private static final java.util.Map<java.lang.Class<?>, java.lang.String> UNOBFUSCATED_TYPE_NAMES = initUnobfuscatedTypeNames();
    private static final java.util.Map<java.lang.Integer, java.lang.String> BUNDLED_TYPE_NAMES = initBundledTypeNames();

    public static android.os.Bundle toBundle(java.lang.Object obj) throws androidx.car.app.serialization.BundlerException {
        java.lang.String unobfuscatedClassName = getUnobfuscatedClassName(obj.getClass());
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_BUNDLER, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG_BUNDLER, "Bundling " + unobfuscatedClassName);
        }
        return toBundle(obj, unobfuscatedClassName, androidx.car.app.serialization.Bundler.Trace.create());
    }

    private static android.os.Bundle toBundle(java.lang.Object obj, java.lang.String str, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        if (obj != null && trace.find(obj)) {
            throw new androidx.car.app.serialization.Bundler.CycleDetectedBundlerException("Found cycle while bundling type " + obj.getClass().getSimpleName(), trace);
        }
        androidx.car.app.serialization.Bundler.Trace traceFromParent = androidx.car.app.serialization.Bundler.Trace.fromParent(obj, str, trace);
        try {
            if (obj == null) {
                throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundling of null object is not supported", traceFromParent);
            }
            if (obj instanceof androidx.core.graphics.drawable.IconCompat) {
                android.os.Bundle bundleSerializeImage = serializeImage((androidx.core.graphics.drawable.IconCompat) obj);
                if (traceFromParent != null) {
                    traceFromParent.close();
                }
                return bundleSerializeImage;
            }
            if (!isPrimitiveType(obj) && !(obj instanceof android.os.Parcelable)) {
                if (obj instanceof android.os.IInterface) {
                    android.os.Bundle bundleSerializeIInterface = serializeIInterface((android.os.IInterface) obj);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeIInterface;
                }
                if (obj instanceof android.os.IBinder) {
                    android.os.Bundle bundleSerializeIBinder = serializeIBinder((android.os.IBinder) obj);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeIBinder;
                }
                if (obj instanceof java.util.Map) {
                    android.os.Bundle bundleSerializeMap = serializeMap((java.util.Map) obj, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeMap;
                }
                if (obj instanceof java.util.List) {
                    android.os.Bundle bundleSerializeList = serializeList((java.util.List) obj, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeList;
                }
                if (obj instanceof java.util.Set) {
                    android.os.Bundle bundleSerializeSet = serializeSet((java.util.Set) obj, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeSet;
                }
                if (obj.getClass().isEnum()) {
                    android.os.Bundle bundleSerializeEnum = serializeEnum(obj, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeEnum;
                }
                if (obj instanceof java.lang.Class) {
                    android.os.Bundle bundleSerializeClass = serializeClass((java.lang.Class) obj);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializeClass;
                }
                if (obj.getClass().isArray()) {
                    throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Object serializing contains an array, use a list or a set instead", traceFromParent);
                }
                if (obj instanceof androidx.core.app.Person) {
                    android.os.Bundle bundleSerializePerson = serializePerson((androidx.core.app.Person) obj);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return bundleSerializePerson;
                }
                android.os.Bundle bundleSerializeObject = serializeObject(obj, traceFromParent);
                if (traceFromParent != null) {
                    traceFromParent.close();
                }
                return bundleSerializeObject;
            }
            android.os.Bundle bundleSerializePrimitive = serializePrimitive(obj, traceFromParent);
            if (traceFromParent != null) {
                traceFromParent.close();
            }
            return bundleSerializePrimitive;
        } catch (java.lang.Throwable th) {
            if (traceFromParent != null) {
                try {
                    traceFromParent.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static java.lang.Object fromBundle(android.os.Bundle bundle) throws androidx.car.app.serialization.BundlerException {
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_BUNDLER, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG_BUNDLER, "Unbundling " + getBundledTypeName(bundle.getInt(TAG_CLASS_TYPE)));
        }
        return fromBundle(bundle, androidx.car.app.serialization.Bundler.Trace.create());
    }

    private static java.lang.Object fromBundle(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        bundle.setClassLoader((java.lang.ClassLoader) java.util.Objects.requireNonNull(androidx.car.app.serialization.Bundler.class.getClassLoader()));
        int i = bundle.getInt(TAG_CLASS_TYPE);
        androidx.car.app.serialization.Bundler.Trace traceFromParent = androidx.car.app.serialization.Bundler.Trace.fromParent(bundle, androidx.car.app.serialization.Bundler.Trace.bundleToString(bundle), trace);
        try {
            switch (i) {
                case 0:
                    java.lang.Object objDeserializePrimitive = deserializePrimitive(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializePrimitive;
                case 1:
                    java.lang.Object objDeserializeIInterface = deserializeIInterface(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeIInterface;
                case 2:
                    java.lang.Object objDeserializeMap = deserializeMap(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeMap;
                case 3:
                    java.lang.Object objDeserializeSet = deserializeSet(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeSet;
                case 4:
                    java.lang.Object objDeserializeList = deserializeList(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeList;
                case 5:
                    java.lang.Object objDeserializeObject = deserializeObject(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeObject;
                case 6:
                    java.lang.Object objDeserializeImage = deserializeImage(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeImage;
                case 7:
                    java.lang.Object objDeserializeEnum = deserializeEnum(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeEnum;
                case 8:
                    java.lang.Object objDeserializeClass = deserializeClass(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeClass;
                case 9:
                    java.lang.Object objDeserializeIBinder = deserializeIBinder(bundle, traceFromParent);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializeIBinder;
                case 10:
                    java.lang.Object objDeserializePerson = deserializePerson(bundle);
                    if (traceFromParent != null) {
                        traceFromParent.close();
                    }
                    return objDeserializePerson;
                default:
                    throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Unsupported class type in bundle: " + i, traceFromParent);
            }
        } catch (java.lang.Throwable th) {
            if (traceFromParent != null) {
                try {
                    traceFromParent.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static android.os.Bundle serializePrimitive(java.lang.Object obj, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundle = new android.os.Bundle(2);
        bundle.putInt(TAG_CLASS_TYPE, 0);
        if (obj instanceof java.lang.Boolean) {
            bundle.putBoolean(TAG_VALUE, ((java.lang.Boolean) obj).booleanValue());
        } else if (obj instanceof java.lang.Byte) {
            bundle.putByte(TAG_VALUE, ((java.lang.Byte) obj).byteValue());
        } else if (obj instanceof java.lang.Character) {
            bundle.putChar(TAG_VALUE, ((java.lang.Character) obj).charValue());
        } else if (obj instanceof java.lang.Short) {
            bundle.putShort(TAG_VALUE, ((java.lang.Short) obj).shortValue());
        } else if (obj instanceof java.lang.Integer) {
            bundle.putInt(TAG_VALUE, ((java.lang.Integer) obj).intValue());
        } else if (obj instanceof java.lang.Long) {
            bundle.putLong(TAG_VALUE, ((java.lang.Long) obj).longValue());
        } else if (obj instanceof java.lang.Double) {
            bundle.putDouble(TAG_VALUE, ((java.lang.Double) obj).doubleValue());
        } else if (obj instanceof java.lang.Float) {
            bundle.putFloat(TAG_VALUE, ((java.lang.Float) obj).floatValue());
        } else if (obj instanceof java.lang.String) {
            bundle.putString(TAG_VALUE, (java.lang.String) obj);
        } else if (obj instanceof android.os.Parcelable) {
            bundle.putParcelable(TAG_VALUE, (android.os.Parcelable) obj);
        } else {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Unsupported primitive type: " + obj.getClass().getName(), trace);
        }
        return bundle;
    }

    private static android.os.Bundle serializeIInterface(android.os.IInterface iInterface) {
        android.os.Bundle bundle = new android.os.Bundle(3);
        java.lang.String name = iInterface.getClass().getName();
        bundle.putInt(TAG_CLASS_TYPE, 1);
        bundle.putBinder(TAG_VALUE, iInterface.asBinder());
        bundle.putString(TAG_CLASS_NAME, name);
        return bundle;
    }

    private static android.os.Bundle serializeIBinder(android.os.IBinder iBinder) {
        android.os.Bundle bundle = new android.os.Bundle(2);
        bundle.putInt(TAG_CLASS_TYPE, 9);
        bundle.putBinder(TAG_VALUE, iBinder);
        return bundle;
    }

    private static android.os.Bundle serializeMap(java.util.Map<java.lang.Object, java.lang.Object> map, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundle = new android.os.Bundle(2);
        java.util.ArrayList<? extends android.os.Parcelable> arrayList = new java.util.ArrayList<>();
        int i = 0;
        for (java.util.Map.Entry<java.lang.Object, java.lang.Object> entry : map.entrySet()) {
            android.os.Bundle bundle2 = new android.os.Bundle(2);
            bundle2.putBundle(TAG_1, toBundle(entry.getKey(), "<key " + i + ">", trace));
            if (entry.getValue() != null) {
                bundle2.putBundle(TAG_2, toBundle(entry.getValue(), "<value " + i + ">", trace));
            }
            i++;
            arrayList.add(bundle2);
        }
        bundle.putInt(TAG_CLASS_TYPE, 2);
        bundle.putParcelableArrayList(TAG_VALUE, arrayList);
        return bundle;
    }

    private static android.os.Bundle serializeList(java.util.List<java.lang.Object> list, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundleSerializeCollection = serializeCollection(list, trace);
        bundleSerializeCollection.putInt(TAG_CLASS_TYPE, 4);
        return bundleSerializeCollection;
    }

    private static android.os.Bundle serializeSet(java.util.Set<java.lang.Object> set, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundleSerializeCollection = serializeCollection(set, trace);
        bundleSerializeCollection.putInt(TAG_CLASS_TYPE, 3);
        return bundleSerializeCollection;
    }

    private static android.os.Bundle serializeCollection(java.util.Collection<java.lang.Object> collection, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundle = new android.os.Bundle(2);
        java.util.ArrayList<? extends android.os.Parcelable> arrayList = new java.util.ArrayList<>();
        java.util.Iterator<java.lang.Object> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            arrayList.add(toBundle(it.next(), "<item " + i + ">", trace));
            i++;
        }
        bundle.putParcelableArrayList(TAG_VALUE, arrayList);
        return bundle;
    }

    private static android.os.Bundle serializeEnum(java.lang.Object obj, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundle = new android.os.Bundle(3);
        bundle.putInt(TAG_CLASS_TYPE, 7);
        try {
            bundle.putString(TAG_VALUE, (java.lang.String) getClassOrSuperclassMethod(obj.getClass(), androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, trace).invoke(obj, new java.lang.Object[0]));
            bundle.putString(TAG_CLASS_NAME, obj.getClass().getName());
            return bundle;
        } catch (java.lang.ReflectiveOperationException e) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Enum missing name method", trace, e);
        }
    }

    private static android.os.Bundle serializeClass(java.lang.Class<?> cls) {
        android.os.Bundle bundle = new android.os.Bundle(2);
        bundle.putInt(TAG_CLASS_TYPE, 8);
        bundle.putString(TAG_VALUE, cls.getName());
        return bundle;
    }

    private static android.os.Bundle serializeImage(androidx.core.graphics.drawable.IconCompat iconCompat) {
        android.os.Bundle bundle = new android.os.Bundle(2);
        bundle.putInt(TAG_CLASS_TYPE, 6);
        bundle.putBundle(TAG_VALUE, iconCompat.toBundle());
        return bundle;
    }

    private static android.os.Bundle serializePerson(androidx.core.app.Person person) {
        android.os.Bundle bundle = person.toBundle();
        bundle.putInt(TAG_CLASS_TYPE, 10);
        return bundle;
    }

    private static android.os.Bundle serializeObject(java.lang.Object obj, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.lang.String name = obj.getClass().getName();
        try {
            obj.getClass().getDeclaredConstructor(new java.lang.Class[0]);
            java.util.List<java.lang.reflect.Field> fields = getFields(obj.getClass());
            android.os.Bundle bundle = new android.os.Bundle(fields.size() + 2);
            bundle.putInt(TAG_CLASS_TYPE, 5);
            bundle.putString(TAG_CLASS_NAME, name);
            for (java.lang.reflect.Field field : fields) {
                field.setAccessible(true);
                java.lang.String fieldName = getFieldName(field);
                try {
                    java.lang.Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        bundle.putParcelable(fieldName, toBundle(obj2, field.getName(), trace));
                    }
                } catch (java.lang.IllegalAccessException e) {
                    throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Field is not accessible: " + fieldName, trace, e);
                }
            }
            return bundle;
        } catch (java.lang.NoSuchMethodException e2) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Class to deserialize is missing a no args constructor: " + name, trace, e2);
        }
    }

    private static java.lang.Object deserializePrimitive(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.lang.Object obj = bundle.get(TAG_VALUE);
        if (obj != null) {
            return obj;
        }
        throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing the primitive value", trace);
    }

    private static java.lang.Object deserializeIInterface(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.IBinder binder = bundle.getBinder(TAG_VALUE);
        if (binder == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing the binder", trace);
        }
        java.lang.String string = bundle.getString(TAG_CLASS_NAME);
        if (string == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing IInterface class name", trace);
        }
        try {
            java.lang.Object objInvoke = getClassOrSuperclassMethod(java.lang.Class.forName(string), "asInterface", trace).invoke(null, binder);
            if (objInvoke != null) {
                return objInvoke;
            }
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Failed to get interface from binder", trace);
        } catch (java.lang.ClassNotFoundException e) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Binder for unknown IInterface: " + string, trace, e);
        } catch (java.lang.ReflectiveOperationException e2) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Method to create IInterface from a Binder is not accessible for interface: " + string, trace, e2);
        }
    }

    private static java.lang.Object deserializeIBinder(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.IBinder binder = bundle.getBinder(TAG_VALUE);
        if (binder != null) {
            return binder;
        }
        throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing the binder", trace);
    }

    private static java.lang.Object deserializeMap(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.util.ArrayList parcelableArrayList = bundle.getParcelableArrayList(TAG_VALUE);
        if (parcelableArrayList == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing the map", trace);
        }
        java.util.HashMap map = new java.util.HashMap();
        java.util.Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            android.os.Bundle bundle2 = (android.os.Bundle) ((android.os.Parcelable) it.next());
            android.os.Bundle bundle3 = bundle2.getBundle(TAG_1);
            android.os.Bundle bundle4 = bundle2.getBundle(TAG_2);
            if (bundle3 == null) {
                throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing key", trace);
            }
            map.put(fromBundle(bundle3, trace), bundle4 == null ? null : fromBundle(bundle4, trace));
        }
        return map;
    }

    private static java.lang.Object deserializeSet(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        return deserializeCollection(bundle, new java.util.HashSet(), trace);
    }

    private static java.lang.Object deserializeList(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        return deserializeCollection(bundle, new java.util.ArrayList(), trace);
    }

    private static java.lang.Object deserializeCollection(android.os.Bundle bundle, java.util.Collection<java.lang.Object> collection, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.util.ArrayList parcelableArrayList = bundle.getParcelableArrayList(TAG_VALUE);
        if (parcelableArrayList == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing the collection", trace);
        }
        java.util.Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            collection.add(fromBundle((android.os.Bundle) ((android.os.Parcelable) it.next()), trace));
        }
        return collection;
    }

    private static java.lang.Object deserializeEnum(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.lang.String string = bundle.getString(TAG_VALUE);
        if (string == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Missing enum name [" + string + "]", trace);
        }
        java.lang.String string2 = bundle.getString(TAG_CLASS_NAME);
        if (string2 == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Missing enum className [" + string2 + "]", trace);
        }
        try {
            return getClassOrSuperclassMethod(java.lang.Class.forName(string2), "valueOf", trace).invoke(null, string);
        } catch (java.lang.ClassNotFoundException e) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Enum class [" + string2 + "] not found", trace, e);
        } catch (java.lang.IllegalArgumentException e2) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Enum value [" + string + "] does not exist in enum class [" + string2 + "]", trace, e2);
        } catch (java.lang.ReflectiveOperationException e3) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Enum of class [" + string2 + "] missing valueOf method", trace, e3);
        }
    }

    private static java.lang.Object deserializeClass(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.lang.String string = bundle.getString(TAG_VALUE);
        if (string == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Class is missing the class name", trace);
        }
        try {
            return java.lang.Class.forName(string);
        } catch (java.lang.ClassNotFoundException e) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Class name is unknown: " + string, trace, e);
        }
    }

    private static java.lang.Object deserializeImage(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        android.os.Bundle bundle2 = bundle.getBundle(TAG_VALUE);
        if (bundle2 == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("IconCompat bundle is null", trace);
        }
        androidx.core.graphics.drawable.IconCompat iconCompatCreateFromBundle = androidx.core.graphics.drawable.IconCompat.createFromBundle(bundle2);
        if (iconCompatCreateFromBundle != null) {
            return iconCompatCreateFromBundle;
        }
        throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Failed to create IconCompat from bundle", trace);
    }

    private static java.lang.Object deserializePerson(android.os.Bundle bundle) {
        return androidx.core.app.Person.fromBundle(bundle);
    }

    private static java.lang.Object deserializeObject(android.os.Bundle bundle, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.BundlerException {
        java.lang.String string = bundle.getString(TAG_CLASS_NAME);
        if (string == null) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Bundle is missing the class name", trace);
        }
        try {
            java.lang.Class<?> cls = java.lang.Class.forName(string);
            java.lang.reflect.Constructor<?> declaredConstructor = cls.getDeclaredConstructor(new java.lang.Class[0]);
            declaredConstructor.setAccessible(true);
            java.lang.Object objNewInstance = declaredConstructor.newInstance(new java.lang.Object[0]);
            for (java.lang.reflect.Field field : getFields(cls)) {
                field.setAccessible(true);
                java.lang.String fieldName = getFieldName(field);
                java.lang.Object obj = bundle.get(fieldName);
                if (obj == null) {
                    obj = bundle.get(fieldName.replaceAll("androidx.core.graphics.drawable.IconCompat", "androidx.core.graphics.drawable.IconCompat"));
                }
                if (obj instanceof android.os.Bundle) {
                    field.set(objNewInstance, fromBundle((android.os.Bundle) obj, trace));
                } else if (obj == null && android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_BUNDLER, 3)) {
                    android.util.Log.d(androidx.car.app.utils.LogTags.TAG_BUNDLER, "Value is null for field: " + field);
                }
            }
            return objNewInstance;
        } catch (java.lang.ClassNotFoundException e) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Object for unknown class: " + string, trace, e);
        } catch (java.lang.IllegalArgumentException e2) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Failed to deserialize class: " + string, trace, e2);
        } catch (java.lang.NoSuchMethodException e3) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Object missing no args constructor: " + string, trace, e3);
        } catch (java.lang.ReflectiveOperationException e4) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("Constructor or field is not accessible: " + string, trace, e4);
        }
    }

    static java.lang.String getFieldName(java.lang.reflect.Field field) {
        return getFieldName(field.getDeclaringClass().getName(), field.getName());
    }

    static java.lang.String getFieldName(java.lang.String str, java.lang.String str2) {
        return str + str2;
    }

    private static java.util.List<java.lang.reflect.Field> getFields(java.lang.Class<?> cls) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (cls != null && cls != java.lang.Object.class) {
            for (java.lang.reflect.Field field : cls.getDeclaredFields()) {
                if (!java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            arrayList.addAll(getFields(cls.getSuperclass()));
        }
        return arrayList;
    }

    private static java.lang.reflect.Method getClassOrSuperclassMethod(java.lang.Class<?> cls, java.lang.String str, androidx.car.app.serialization.Bundler.Trace trace) throws androidx.car.app.serialization.Bundler.TracedBundlerException {
        if (cls == null || cls == java.lang.Object.class) {
            throw new androidx.car.app.serialization.Bundler.TracedBundlerException("No method " + str + " in class " + cls, trace);
        }
        for (java.lang.reflect.Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return getClassOrSuperclassMethod(cls.getSuperclass(), str, trace);
    }

    static java.lang.String getUnobfuscatedClassName(java.lang.Class<?> cls) {
        java.lang.String str = UNOBFUSCATED_TYPE_NAMES.get(cls);
        if (str == null) {
            if (java.util.List.class.isAssignableFrom(cls)) {
                return "<List>";
            }
            if (java.util.Map.class.isAssignableFrom(cls)) {
                return "<Map>";
            }
            if (java.util.Set.class.isAssignableFrom(cls)) {
                return "<Set>";
            }
        }
        return str == null ? cls.getSimpleName() : str;
    }

    static java.lang.String getBundledTypeName(int i) {
        java.lang.String str = BUNDLED_TYPE_NAMES.get(java.lang.Integer.valueOf(i));
        return str == null ? androidx.core.os.EnvironmentCompat.MEDIA_UNKNOWN : str;
    }

    private static java.util.Map<java.lang.Integer, java.lang.String> initBundledTypeNames() {
        android.util.ArrayMap arrayMap = new android.util.ArrayMap();
        arrayMap.put(0, "primitive");
        arrayMap.put(1, "iInterface");
        arrayMap.put(9, "iBinder");
        arrayMap.put(2, "map");
        arrayMap.put(3, "set");
        arrayMap.put(4, "list");
        arrayMap.put(5, "object");
        arrayMap.put(6, "image");
        return arrayMap;
    }

    private static java.util.Map<java.lang.Class<?>, java.lang.String> initUnobfuscatedTypeNames() {
        android.util.ArrayMap arrayMap = new android.util.ArrayMap();
        arrayMap.put(java.lang.Boolean.class, "bool");
        arrayMap.put(java.lang.Byte.class, "byte");
        arrayMap.put(java.lang.Short.class, "short");
        arrayMap.put(java.lang.Integer.class, "int");
        arrayMap.put(java.lang.Long.class, "long");
        arrayMap.put(java.lang.Double.class, "double");
        arrayMap.put(java.lang.Float.class, androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_FLOAT);
        arrayMap.put(java.lang.String.class, androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING);
        arrayMap.put(android.os.Parcelable.class, "parcelable");
        arrayMap.put(java.util.Map.class, "map");
        arrayMap.put(java.util.List.class, "list");
        arrayMap.put(androidx.core.graphics.drawable.IconCompat.class, "image");
        return arrayMap;
    }

    static java.lang.String ellipsize(java.lang.String str) {
        return str.length() < 32 ? str : str.substring(0, 31) + "...";
    }

    static boolean isPrimitiveType(java.lang.Object obj) {
        return (obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Byte) || (obj instanceof java.lang.Character) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long) || (obj instanceof java.lang.Double) || (obj instanceof java.lang.Float) || (obj instanceof java.lang.String);
    }

    private static class Frame {
        private final java.lang.String mDisplay;
        private final java.lang.Object mObj;

        public java.lang.Object getObj() {
            return this.mObj;
        }

        Frame(java.lang.Object obj, java.lang.String str) {
            this.mObj = obj;
            this.mDisplay = str;
        }

        public java.lang.String toString() {
            return toFlatString();
        }

        java.lang.String toFlatString() {
            return "[" + this.mDisplay + ", " + androidx.car.app.serialization.Bundler.getUnobfuscatedClassName(this.mObj.getClass()) + "]";
        }

        java.lang.String toTraceString() {
            return androidx.car.app.serialization.Bundler.getUnobfuscatedClassName(this.mObj.getClass()) + " " + this.mDisplay;
        }
    }

    private static class Trace implements java.lang.AutoCloseable {
        private static final int MAX_FLAT_FRAMES = 8;
        private static final int MAX_LOG_INDENT = 12;
        private final java.util.ArrayDeque<androidx.car.app.serialization.Bundler.Frame> mFrames;
        private java.lang.String[] mIndents;

        static androidx.car.app.serialization.Bundler.Trace create() {
            return new androidx.car.app.serialization.Bundler.Trace(null, "", new java.util.ArrayDeque());
        }

        static androidx.car.app.serialization.Bundler.Trace fromParent(java.lang.Object obj, java.lang.String str, androidx.car.app.serialization.Bundler.Trace trace) {
            return new androidx.car.app.serialization.Bundler.Trace(obj, str, trace.mFrames);
        }

        static java.lang.String bundleToString(android.os.Bundle bundle) {
            return androidx.car.app.serialization.Bundler.getBundledTypeName(bundle.getInt(androidx.car.app.serialization.Bundler.TAG_CLASS_TYPE));
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.mFrames.removeFirst();
        }

        boolean find(java.lang.Object obj) {
            java.util.Iterator<androidx.car.app.serialization.Bundler.Frame> it = this.mFrames.iterator();
            while (it.hasNext()) {
                if (it.next().getObj() == obj) {
                    return true;
                }
            }
            return false;
        }

        java.lang.String toFlatString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            int iMin = java.lang.Math.min(this.mFrames.size(), 8);
            java.util.Iterator<androidx.car.app.serialization.Bundler.Frame> itDescendingIterator = this.mFrames.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                int i = iMin - 1;
                if (iMin <= 0) {
                    break;
                }
                sb.append(itDescendingIterator.next().toFlatString());
                iMin = i;
            }
            if (itDescendingIterator.hasNext()) {
                sb.append("[...]");
            }
            return sb.toString();
        }

        private java.lang.String getIndent(int i) {
            int iMin = java.lang.Math.min(i, 11);
            if (this.mIndents == null) {
                this.mIndents = new java.lang.String[12];
            }
            java.lang.String strRepeatChar = this.mIndents[iMin];
            if (strRepeatChar == null) {
                strRepeatChar = repeatChar(' ', iMin);
                if (iMin == 11) {
                    strRepeatChar = strRepeatChar + "...";
                }
                this.mIndents[iMin] = strRepeatChar;
            }
            return strRepeatChar;
        }

        private static java.lang.String repeatChar(char c, int i) {
            char[] cArr = new char[i];
            java.util.Arrays.fill(cArr, c);
            return new java.lang.String(cArr);
        }

        private Trace(java.lang.Object obj, java.lang.String str, java.util.ArrayDeque<androidx.car.app.serialization.Bundler.Frame> arrayDeque) {
            this.mFrames = arrayDeque;
            if (obj != null) {
                androidx.car.app.serialization.Bundler.Frame frame = new androidx.car.app.serialization.Bundler.Frame(obj, str);
                arrayDeque.addFirst(frame);
                if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_BUNDLER, 2)) {
                    android.util.Log.v(androidx.car.app.utils.LogTags.TAG_BUNDLER, getIndent(arrayDeque.size()) + frame.toTraceString());
                }
            }
        }
    }

    static class TracedBundlerException extends androidx.car.app.serialization.BundlerException {
        TracedBundlerException(java.lang.String str, androidx.car.app.serialization.Bundler.Trace trace) {
            super(str + ", frames: " + trace.toFlatString());
        }

        TracedBundlerException(java.lang.String str, androidx.car.app.serialization.Bundler.Trace trace, java.lang.Throwable th) {
            super(str + ", frames: " + trace.toFlatString(), th);
        }
    }

    static class CycleDetectedBundlerException extends androidx.car.app.serialization.Bundler.TracedBundlerException {
        CycleDetectedBundlerException(java.lang.String str, androidx.car.app.serialization.Bundler.Trace trace) {
            super(str, trace);
        }
    }

    private Bundler() {
    }
}
