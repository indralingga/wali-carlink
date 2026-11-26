package androidx.car.app.validation;

/* JADX INFO: loaded from: classes.dex */
public final class HostValidator {
    public static final androidx.car.app.validation.HostValidator ALLOW_ALL_HOSTS_VALIDATOR = new androidx.car.app.validation.HostValidator(null, new java.util.HashMap(), true);
    public static final java.lang.String TEMPLATE_RENDERER_PERMISSION = "android.car.permission.TEMPLATE_RENDERER";
    private final boolean mAllowAllHosts;
    private final java.util.Map<java.lang.String, java.util.List<java.lang.String>> mAllowedHosts;
    private final java.util.Map<java.lang.String, android.util.Pair<java.lang.Integer, java.lang.Boolean>> mCallerChecked = new java.util.HashMap();
    private final android.content.pm.PackageManager mPackageManager;

    HostValidator(android.content.pm.PackageManager packageManager, java.util.Map<java.lang.String, java.util.List<java.lang.String>> map, boolean z) {
        this.mPackageManager = packageManager;
        this.mAllowedHosts = map;
        this.mAllowAllHosts = z;
    }

    public boolean isValidHost(androidx.car.app.HostInfo hostInfo) {
        java.util.Objects.requireNonNull(hostInfo);
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Evaluating " + hostInfo);
        }
        if (this.mAllowAllHosts) {
            if (!android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, 3)) {
                return true;
            }
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Accepted - Validator disabled, all hosts allowed");
            return true;
        }
        java.lang.Boolean boolCheckCache = checkCache(hostInfo);
        if (boolCheckCache != null) {
            return boolCheckCache.booleanValue();
        }
        boolean zValidateHost = validateHost(hostInfo);
        updateCache(hostInfo, zValidateHost);
        return zValidateHost;
    }

    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getAllowedHosts() {
        return java.util.Collections.unmodifiableMap(this.mAllowedHosts);
    }

    private android.content.pm.PackageInfo getPackageInfo(java.lang.String str) {
        try {
            if (this.mPackageManager == null) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "PackageManager is null. Package info cannot be found for package " + str);
                return null;
            }
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                return androidx.car.app.validation.HostValidator.Api28Impl.getPackageInfo(this.mPackageManager, str);
            }
            return this.mPackageManager.getPackageInfo(str, 4160);
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            android.util.Log.w(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Package " + str + " not found", e);
            return null;
        }
    }

    private boolean validateHost(androidx.car.app.HostInfo hostInfo) {
        java.lang.String packageName = hostInfo.getPackageName();
        android.content.pm.PackageInfo packageInfo = getPackageInfo(packageName);
        if (packageInfo == null) {
            android.util.Log.w(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Rejected - package name " + packageName + " not found");
            return false;
        }
        android.content.pm.Signature[] signatures = getSignatures(packageInfo);
        if (signatures == null || signatures.length == 0) {
            android.util.Log.w(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Package " + packageName + " is not signed or it has more than one signature");
            return false;
        }
        int i = packageInfo.applicationInfo.uid;
        if (i != hostInfo.getUid()) {
            throw new java.lang.IllegalStateException("Host " + hostInfo + " doesn't match caller's actual UID " + i);
        }
        boolean zHasPermissionGranted = hasPermissionGranted(packageInfo, TEMPLATE_RENDERER_PERMISSION);
        boolean zIsAllowListed = isAllowListed(packageName, signatures);
        if (i == android.os.Process.myUid()) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Accepted - Local service call");
            }
            return true;
        }
        if (zIsAllowListed) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Accepted - Host in allow-list");
            }
            return true;
        }
        if (i == 1000) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Accepted - System binding");
            }
            return true;
        }
        if (zHasPermissionGranted) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Accepted - Host has android.car.permission.TEMPLATE_RENDERER");
            }
            return true;
        }
        android.util.Log.e(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, java.lang.String.format("Unrecognized host.\nIf this is a valid caller, please add the following to your CarAppService#createHostValidator() implementation:\nreturn new HostValidator.Builder(context)\n\t.addAllowedHost(\"%s\", \"%s\");\n\t.build()", packageName, getDigest(signatures[0])));
        return false;
    }

    private boolean isAllowListed(java.lang.String str, android.content.pm.Signature[] signatureArr) {
        java.util.List<java.lang.String> list = this.mAllowedHosts.get(str);
        if (list == null) {
            return false;
        }
        for (android.content.pm.Signature signature : signatureArr) {
            if (list.contains(getDigest(signature))) {
                return true;
            }
        }
        return false;
    }

    private java.lang.Boolean checkCache(androidx.car.app.HostInfo hostInfo) {
        android.util.Pair<java.lang.Integer, java.lang.Boolean> pair = this.mCallerChecked.get(hostInfo.getPackageName());
        if (pair != null && ((java.lang.Integer) pair.first).intValue() == hostInfo.getUid()) {
            return (java.lang.Boolean) pair.second;
        }
        return null;
    }

    private void updateCache(androidx.car.app.HostInfo hostInfo, boolean z) {
        this.mCallerChecked.put(hostInfo.getPackageName(), android.util.Pair.create(java.lang.Integer.valueOf(hostInfo.getUid()), java.lang.Boolean.valueOf(z)));
    }

    private static java.security.MessageDigest getMessageDigest() {
        try {
            return java.security.MessageDigest.getInstance("SHA256");
        } catch (java.security.NoSuchAlgorithmException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG_HOST_VALIDATION, "Could not find SHA256 hash algorithm", e);
            return null;
        }
    }

    private android.content.pm.Signature[] getSignatures(android.content.pm.PackageInfo packageInfo) {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return androidx.car.app.validation.HostValidator.Api28Impl.getSignatures(packageInfo);
        }
        if (packageInfo.signatures == null || packageInfo.signatures.length != 1) {
            return null;
        }
        return packageInfo.signatures;
    }

    private java.lang.String getDigest(android.content.pm.Signature signature) {
        byte[] byteArray = signature.toByteArray();
        java.security.MessageDigest messageDigest = getMessageDigest();
        if (messageDigest == null) {
            return null;
        }
        messageDigest.update(byteArray);
        byte[] bArrDigest = messageDigest.digest();
        java.lang.StringBuilder sb = new java.lang.StringBuilder((bArrDigest.length * 3) - 1);
        for (byte b : bArrDigest) {
            sb.append(java.lang.String.format("%02x", java.lang.Byte.valueOf(b)));
        }
        return sb.toString();
    }

    private static boolean hasPermissionGranted(android.content.pm.PackageInfo packageInfo, java.lang.String str) {
        if (packageInfo.requestedPermissionsFlags != null && packageInfo.requestedPermissions != null) {
            for (int i = 0; i < packageInfo.requestedPermissionsFlags.length; i++) {
                if ((packageInfo.requestedPermissionsFlags[i] & 2) != 0 && i < packageInfo.requestedPermissions.length && str.equals(packageInfo.requestedPermissions[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final class Api28Impl {
        private Api28Impl() {
        }

        static android.content.pm.Signature[] getSignatures(android.content.pm.PackageInfo packageInfo) {
            if (packageInfo.signingInfo == null) {
                return null;
            }
            return packageInfo.signingInfo.getSigningCertificateHistory();
        }

        static android.content.pm.PackageInfo getPackageInfo(android.content.pm.PackageManager packageManager, java.lang.String str) throws android.content.pm.PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 134221824);
        }
    }

    public static final class Builder {
        private final java.util.Map<java.lang.String, java.util.List<java.lang.String>> mAllowedHosts = new java.util.HashMap();
        private final android.content.Context mContext;

        public Builder(android.content.Context context) {
            this.mContext = context;
        }

        public androidx.car.app.validation.HostValidator.Builder addAllowedHost(java.lang.String str, java.lang.String str2) {
            java.util.Objects.requireNonNull(str);
            java.util.Objects.requireNonNull(str2);
            java.util.List<java.lang.String> arrayList = this.mAllowedHosts.get(str);
            if (arrayList == null) {
                arrayList = new java.util.ArrayList<>();
                this.mAllowedHosts.put(str, arrayList);
            }
            arrayList.add(str2);
            return this;
        }

        public androidx.car.app.validation.HostValidator.Builder addAllowedHosts(int i) {
            java.lang.String[] stringArray = this.mContext.getResources().getStringArray(i);
            if (stringArray == null) {
                throw new java.lang.IllegalArgumentException("Invalid allowlist res id: " + i);
            }
            for (java.lang.String str : stringArray) {
                java.lang.String[] strArrSplit = str.split(",", -1);
                if (strArrSplit.length != 2) {
                    throw new java.lang.IllegalArgumentException("Invalid allowed host entry: '" + str + "'");
                }
                addAllowedHost(cleanUp(strArrSplit[1]), cleanUp(strArrSplit[0]));
            }
            return this;
        }

        public androidx.car.app.validation.HostValidator build() {
            return new androidx.car.app.validation.HostValidator(this.mContext.getPackageManager(), this.mAllowedHosts, false);
        }

        private java.lang.String cleanUp(java.lang.String str) {
            return str.toLowerCase(java.util.Locale.US).replace(" ", "");
        }
    }
}
