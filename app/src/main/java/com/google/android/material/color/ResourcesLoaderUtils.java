package com.google.android.material.color;

/* JADX INFO: loaded from: classes2.dex */
final class ResourcesLoaderUtils {
    static boolean isColorResource(int i) {
        return 28 <= i && i <= 31;
    }

    private ResourcesLoaderUtils() {
    }

    static boolean addResourcesLoaderToContext(android.content.Context context, java.util.Map<java.lang.Integer, java.lang.Integer> map) throws java.lang.Throwable {
        android.content.res.loader.ResourcesLoader resourcesLoaderCreate = com.google.android.material.color.ColorResourcesLoaderCreator.create(context, map);
        if (resourcesLoaderCreate == null) {
            return false;
        }
        context.getResources().addLoaders(resourcesLoaderCreate);
        return true;
    }
}
