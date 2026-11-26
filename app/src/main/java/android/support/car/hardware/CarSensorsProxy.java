package android.support.car.hardware;

/* JADX INFO: loaded from: classes.dex */
class CarSensorsProxy {
    private static final int MSG_SENSORT_EVENT = 1;
    private static final java.lang.String TAG = "CarSensorsProxy";
    private final android.hardware.Sensor mAccelerometerSensor;
    private final android.support.car.hardware.CarSensorManager mCarSensorManager;
    private final android.hardware.Sensor mGyroscopeSensor;
    private long mLastAccelerometerDataTime;
    private android.location.GpsStatus mLastGpsStatus;
    private long mLastGpsStatusTime;
    private long mLastGyroscopeDataTime;
    private android.location.Location mLastLocation;
    private long mLastLocationTime;
    private long mLastMagneticFieldDataTime;
    private final java.util.Map<java.lang.Integer, java.util.Set<android.support.car.hardware.CarSensorManager.OnSensorChangedListener>> mListenersMultiMap;
    private final android.location.LocationManager mLocationManager;
    private final android.hardware.Sensor mMagneticFieldSensor;
    private final android.hardware.SensorManager mSensorManager;
    private final int[] mSupportedSensors;
    private float[] mLastAccelerometerData = new float[3];
    private float[] mLastMagneticFieldData = new float[3];
    private float[] mLastGyroscopeData = new float[3];
    private float[] mR = new float[16];
    private float[] mI = new float[16];
    private float[] mOrientation = new float[3];
    private final android.location.GpsStatus.Listener mGpsStatusListener = new android.location.GpsStatus.Listener() { // from class: android.support.car.hardware.CarSensorsProxy.1
        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) throws java.lang.Throwable {
            if (i == 4) {
                synchronized (android.support.car.hardware.CarSensorsProxy.this) {
                    android.support.car.hardware.CarSensorsProxy carSensorsProxy = android.support.car.hardware.CarSensorsProxy.this;
                    carSensorsProxy.mLastGpsStatus = carSensorsProxy.mLocationManager.getGpsStatus(android.support.car.hardware.CarSensorsProxy.this.mLastGpsStatus);
                    android.support.car.hardware.CarSensorsProxy.this.mLastGpsStatusTime = java.lang.System.nanoTime();
                }
                android.support.car.hardware.CarSensorsProxy.this.pushSensorChanges(17);
            }
        }
    };
    private final android.location.LocationListener mLocationListener = new android.location.LocationListener() { // from class: android.support.car.hardware.CarSensorsProxy.2
        @Override // android.location.LocationListener
        public void onLocationChanged(android.location.Location location) throws java.lang.Throwable {
            synchronized (android.support.car.hardware.CarSensorsProxy.this) {
                android.support.car.hardware.CarSensorsProxy.this.mLastLocation = location;
                android.support.car.hardware.CarSensorsProxy.this.mLastLocationTime = java.lang.System.nanoTime();
            }
            android.support.car.hardware.CarSensorsProxy.this.pushSensorChanges(10);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(java.lang.String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(java.lang.String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(java.lang.String str, int i, android.os.Bundle bundle) {
        }
    };
    private final android.hardware.SensorEventListener mSensorListener = new android.hardware.SensorEventListener() { // from class: android.support.car.hardware.CarSensorsProxy.3
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(android.hardware.Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(android.hardware.SensorEvent sensorEvent) {
            android.support.car.hardware.CarSensorsProxy carSensorsProxy;
            int type = sensorEvent.sensor.getType();
            synchronized (android.support.car.hardware.CarSensorsProxy.this) {
                try {
                    if (type != 1) {
                        if (type == 2) {
                            java.lang.System.arraycopy(sensorEvent.values, 0, android.support.car.hardware.CarSensorsProxy.this.mLastMagneticFieldData, 0, 3);
                            android.support.car.hardware.CarSensorsProxy.this.mLastMagneticFieldDataTime = java.lang.System.nanoTime();
                            carSensorsProxy = android.support.car.hardware.CarSensorsProxy.this;
                        } else {
                            if (type != 4) {
                                android.util.Log.w(android.support.car.hardware.CarSensorsProxy.TAG, "Unexpected sensor event type: " + type);
                                return;
                            }
                            java.lang.System.arraycopy(sensorEvent.values, 0, android.support.car.hardware.CarSensorsProxy.this.mLastGyroscopeData, 0, 3);
                            android.support.car.hardware.CarSensorsProxy.this.mLastGyroscopeDataTime = java.lang.System.nanoTime();
                            android.support.car.hardware.CarSensorsProxy.this.pushSensorChanges(18);
                        }
                    }
                    java.lang.System.arraycopy(sensorEvent.values, 0, android.support.car.hardware.CarSensorsProxy.this.mLastAccelerometerData, 0, 3);
                    android.support.car.hardware.CarSensorsProxy.this.mLastAccelerometerDataTime = java.lang.System.nanoTime();
                    android.support.car.hardware.CarSensorsProxy.this.pushSensorChanges(14);
                    carSensorsProxy = android.support.car.hardware.CarSensorsProxy.this;
                    carSensorsProxy.pushSensorChanges(1);
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    };
    private final android.os.Handler mHandler = new android.os.Handler() { // from class: android.support.car.hardware.CarSensorsProxy.4
        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            java.util.Collection collection;
            if (message.what != 1) {
                android.util.Log.w(android.support.car.hardware.CarSensorsProxy.TAG, "Unexpected msg dispatched. msg: " + message);
                super.handleMessage(message);
                return;
            }
            int i = message.arg1;
            synchronized (android.support.car.hardware.CarSensorsProxy.this) {
                collection = (java.util.Collection) android.support.car.hardware.CarSensorsProxy.this.mListenersMultiMap.get(java.lang.Integer.valueOf(i));
            }
            android.support.car.hardware.CarSensorEvent carSensorEvent = (android.support.car.hardware.CarSensorEvent) message.obj;
            if (carSensorEvent != null) {
                java.util.Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((android.support.car.hardware.CarSensorManager.OnSensorChangedListener) it.next()).onSensorChanged(android.support.car.hardware.CarSensorsProxy.this.mCarSensorManager, carSensorEvent);
                }
            }
        }
    };

    CarSensorsProxy(android.support.car.hardware.CarSensorManager carSensorManager, android.content.Context context) {
        this.mLocationManager = (android.location.LocationManager) context.getSystemService("location");
        android.hardware.SensorManager sensorManager = (android.hardware.SensorManager) context.getSystemService(android.support.car.Car.SENSOR_SERVICE);
        this.mSensorManager = sensorManager;
        this.mAccelerometerSensor = sensorManager.getDefaultSensor(1);
        this.mMagneticFieldSensor = sensorManager.getDefaultSensor(2);
        this.mGyroscopeSensor = sensorManager.getDefaultSensor(4);
        this.mListenersMultiMap = new java.util.HashMap();
        this.mSupportedSensors = initSupportedSensors(context);
        this.mCarSensorManager = carSensorManager;
    }

    private android.support.car.hardware.CarSensorEvent createGpsStatusCarSensorEvent(android.location.GpsStatus gpsStatus) {
        if (gpsStatus == null) {
            return null;
        }
        java.util.Iterator<android.location.GpsSatellite> it = gpsStatus.getSatellites().iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            i2++;
            if (it.next().usedInFix()) {
                i3++;
            }
        }
        android.support.car.hardware.CarSensorEvent carSensorEvent = new android.support.car.hardware.CarSensorEvent(17, this.mLastGpsStatusTime, i2 * 4, i2 + 2, 0);
        carSensorEvent.intValues[0] = i3;
        carSensorEvent.intValues[1] = i2;
        for (android.location.GpsSatellite gpsSatellite : gpsStatus.getSatellites()) {
            int i4 = i * 4;
            carSensorEvent.floatValues[i4] = gpsSatellite.getPrn();
            carSensorEvent.floatValues[i4 + 1] = gpsSatellite.getSnr();
            carSensorEvent.floatValues[i4 + 2] = gpsSatellite.getAzimuth();
            carSensorEvent.floatValues[i4 + 3] = gpsSatellite.getElevation();
            carSensorEvent.intValues[i + 2] = gpsSatellite.usedInFix() ? 1 : 0;
            i++;
        }
        return carSensorEvent;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x010d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private android.support.car.hardware.CarSensorEvent getSensorEvent(int i) throws java.lang.Throwable {
        synchronized (this) {
            android.support.car.hardware.CarSensorEvent carSensorEvent = null;
            try {
                if (i != 1) {
                    if (i != 10) {
                        if (i != 14) {
                            if (i != 17) {
                                if (i != 18) {
                                    android.util.Log.w(TAG, "[getSensorEvent]: Unsupported sensor type:" + i);
                                    return null;
                                }
                                if (this.mLastGyroscopeDataTime != 0) {
                                    carSensorEvent = new android.support.car.hardware.CarSensorEvent(i, this.mLastGyroscopeDataTime, 3, 0, 0);
                                    carSensorEvent.floatValues[0] = this.mLastGyroscopeData[0];
                                    carSensorEvent.floatValues[1] = this.mLastGyroscopeData[1];
                                    carSensorEvent.floatValues[2] = this.mLastGyroscopeData[2];
                                }
                            } else if (this.mLastGpsStatusTime != 0) {
                                carSensorEvent = createGpsStatusCarSensorEvent(this.mLastGpsStatus);
                            }
                        } else if (this.mLastAccelerometerDataTime != 0) {
                            carSensorEvent = new android.support.car.hardware.CarSensorEvent(i, this.mLastAccelerometerDataTime, 3, 0, 0);
                            carSensorEvent.floatValues[0] = this.mLastAccelerometerData[0];
                            carSensorEvent.floatValues[1] = this.mLastAccelerometerData[1];
                            carSensorEvent.floatValues[2] = this.mLastAccelerometerData[2];
                        }
                    } else if (this.mLastLocationTime != 0) {
                        carSensorEvent = new android.support.car.hardware.CarSensorEvent(i, this.mLastLocationTime, 6, 3, 0);
                        populateLocationCarSensorEvent(carSensorEvent, this.mLastLocation);
                    }
                } else if (this.mLastMagneticFieldDataTime != 0 && this.mLastAccelerometerDataTime != 0) {
                    carSensorEvent = new android.support.car.hardware.CarSensorEvent(i, java.lang.Math.max(this.mLastMagneticFieldDataTime, this.mLastAccelerometerDataTime), 3, 0, 0);
                    android.hardware.SensorManager.getRotationMatrix(this.mR, this.mI, this.mLastAccelerometerData, this.mLastMagneticFieldData);
                    android.hardware.SensorManager.getOrientation(this.mR, this.mOrientation);
                    carSensorEvent.floatValues[0] = (float) java.lang.Math.toDegrees(this.mOrientation[0]);
                    carSensorEvent.floatValues[1] = (float) java.lang.Math.toDegrees(this.mOrientation[1]);
                    carSensorEvent.floatValues[2] = (float) java.lang.Math.toDegrees(this.mOrientation[2]);
                }
                return carSensorEvent;
            } catch (java.lang.Throwable th) {
                th = th;
                while (true) {
                    throw th;
                }
            }
        }
    }

    private int[] initSupportedSensors(android.content.Context context) {
        java.util.HashSet hashSet = new java.util.HashSet();
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature("android.hardware.sensor.compass") && packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
            hashSet.add(1);
        }
        if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
            hashSet.add(14);
        }
        if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
            hashSet.add(18);
        }
        if (packageManager.hasSystemFeature("android.hardware.location")) {
            hashSet.add(10);
            hashSet.add(17);
        }
        return toIntArray(hashSet);
    }

    private void populateLocationCarSensorEvent(android.support.car.hardware.CarSensorEvent carSensorEvent, android.location.Location location) {
        int i;
        if (location == null) {
            return;
        }
        carSensorEvent.intValues[1] = (int) (location.getLongitude() * 1.0E7d);
        carSensorEvent.intValues[1] = (int) (location.getLatitude() * 1.0E7d);
        if (location.hasAccuracy()) {
            carSensorEvent.floatValues[2] = location.getAccuracy();
            i = 7;
        } else {
            i = 3;
        }
        if (location.hasAltitude()) {
            i |= 8;
            carSensorEvent.floatValues[3] = (float) location.getAltitude();
        }
        if (location.hasSpeed()) {
            i |= 16;
            carSensorEvent.floatValues[4] = location.getSpeed();
        }
        if (location.hasBearing()) {
            i |= 32;
            carSensorEvent.floatValues[5] = location.getBearing();
        }
        carSensorEvent.intValues[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushSensorChanges(int i) throws java.lang.Throwable {
        android.support.car.hardware.CarSensorEvent sensorEvent = getSensorEvent(i);
        if (sensorEvent == null) {
            return;
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, i, 0, sensorEvent));
    }

    private static int[] toIntArray(java.util.Collection<java.lang.Integer> collection) {
        int[] iArr = new int[collection.size()];
        java.util.Iterator<java.lang.Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    private void updateSensorListeners() {
        java.util.Set<java.lang.Integer> setKeySet;
        synchronized (this) {
            setKeySet = this.mListenersMultiMap.keySet();
        }
        if (setKeySet.contains(10) && this.mLocationManager.isProviderEnabled("gps")) {
            this.mLocationManager.requestLocationUpdates("gps", 0L, 0.0f, this.mLocationListener);
        } else {
            this.mLocationManager.removeUpdates(this.mLocationListener);
        }
        if (setKeySet.contains(17)) {
            this.mLocationManager.addGpsStatusListener(this.mGpsStatusListener);
        } else {
            this.mLocationManager.removeGpsStatusListener(this.mGpsStatusListener);
        }
        if (setKeySet.contains(14) || setKeySet.contains(1)) {
            this.mSensorManager.registerListener(this.mSensorListener, this.mAccelerometerSensor, 0);
        } else {
            this.mSensorManager.unregisterListener(this.mSensorListener, this.mAccelerometerSensor);
        }
        if (setKeySet.contains(1)) {
            this.mSensorManager.registerListener(this.mSensorListener, this.mMagneticFieldSensor, 0);
        } else {
            this.mSensorManager.unregisterListener(this.mSensorListener, this.mMagneticFieldSensor);
        }
        if (setKeySet.contains(18)) {
            this.mSensorManager.registerListener(this.mSensorListener, this.mGyroscopeSensor, 0);
        } else {
            this.mSensorManager.unregisterListener(this.mSensorListener, this.mGyroscopeSensor);
        }
    }

    public android.support.car.hardware.CarSensorEvent getLatestSensorEvent(int i) {
        return getSensorEvent(i);
    }

    public int[] getSupportedSensors() {
        return this.mSupportedSensors;
    }

    public boolean isSensorSupported(int i) {
        for (int i2 : this.mSupportedSensors) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public boolean registerSensorListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i, int i2) throws java.lang.Throwable {
        boolean z;
        synchronized (this) {
            if (this.mListenersMultiMap.get(java.lang.Integer.valueOf(i)) == null) {
                this.mListenersMultiMap.put(java.lang.Integer.valueOf(i), new java.util.HashSet());
                z = true;
            } else {
                z = false;
            }
            this.mListenersMultiMap.get(java.lang.Integer.valueOf(i)).add(onSensorChangedListener);
        }
        pushSensorChanges(i);
        if (z) {
            updateSensorListeners();
        }
        return true;
    }

    public void unregisterSensorListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener) {
        if (onSensorChangedListener == null) {
            return;
        }
        java.util.HashSet hashSet = new java.util.HashSet();
        synchronized (this) {
            for (java.util.Map.Entry<java.lang.Integer, java.util.Set<android.support.car.hardware.CarSensorManager.OnSensorChangedListener>> entry : this.mListenersMultiMap.entrySet()) {
                if (entry.getValue().contains(onSensorChangedListener)) {
                    entry.getValue().remove(onSensorChangedListener);
                }
                if (entry.getValue().isEmpty()) {
                    hashSet.add(entry.getKey());
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        java.util.Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.mListenersMultiMap.remove((java.lang.Integer) it.next());
        }
        updateSensorListeners();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    public void unregisterSensorListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i) {
        boolean z;
        if (onSensorChangedListener == null) {
            return;
        }
        synchronized (this) {
            java.util.Set<android.support.car.hardware.CarSensorManager.OnSensorChangedListener> set = this.mListenersMultiMap.get(java.lang.Integer.valueOf(i));
            if (set != null) {
                set.remove(onSensorChangedListener);
                if (set.isEmpty()) {
                    this.mListenersMultiMap.remove(java.lang.Integer.valueOf(i));
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        if (z) {
            updateSensorListeners();
        }
    }
}
