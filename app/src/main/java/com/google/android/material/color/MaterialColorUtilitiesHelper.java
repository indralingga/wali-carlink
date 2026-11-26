package com.google.android.material.color;

/* JADX INFO: loaded from: classes2.dex */
public final class MaterialColorUtilitiesHelper {
    private static final java.util.Map<java.lang.Integer, com.google.android.material.color.utilities.DynamicColor> colorResourceIdToColorValue;
    private static final com.google.android.material.color.utilities.MaterialDynamicColors dynamicColors;

    private MaterialColorUtilitiesHelper() {
    }

    static {
        com.google.android.material.color.utilities.MaterialDynamicColors materialDynamicColors = new com.google.android.material.color.utilities.MaterialDynamicColors();
        dynamicColors = materialDynamicColors;
        java.util.HashMap map = new java.util.HashMap();
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_primary), materialDynamicColors.primary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_primary), materialDynamicColors.onPrimary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_primary_inverse), materialDynamicColors.inversePrimary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_primary_container), materialDynamicColors.primaryContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_primary_container), materialDynamicColors.onPrimaryContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_secondary), materialDynamicColors.secondary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_secondary), materialDynamicColors.onSecondary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_secondary_container), materialDynamicColors.secondaryContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_secondary_container), materialDynamicColors.onSecondaryContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_tertiary), materialDynamicColors.tertiary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_tertiary), materialDynamicColors.onTertiary());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_tertiary_container), materialDynamicColors.tertiaryContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_tertiary_container), materialDynamicColors.onTertiaryContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_background), materialDynamicColors.background());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_background), materialDynamicColors.onBackground());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface), materialDynamicColors.surface());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_surface), materialDynamicColors.onSurface());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_variant), materialDynamicColors.surfaceVariant());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_surface_variant), materialDynamicColors.onSurfaceVariant());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_inverse), materialDynamicColors.inverseSurface());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_surface_inverse), materialDynamicColors.inverseOnSurface());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_bright), materialDynamicColors.surfaceBright());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_dim), materialDynamicColors.surfaceDim());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_container), materialDynamicColors.surfaceContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_container_low), materialDynamicColors.surfaceContainerLow());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_container_high), materialDynamicColors.surfaceContainerHigh());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_container_lowest), materialDynamicColors.surfaceContainerLowest());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_surface_container_highest), materialDynamicColors.surfaceContainerHighest());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_outline), materialDynamicColors.outline());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_outline_variant), materialDynamicColors.outlineVariant());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_error), materialDynamicColors.error());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_error), materialDynamicColors.onError());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_error_container), materialDynamicColors.errorContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_on_error_container), materialDynamicColors.onErrorContainer());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_control_activated), materialDynamicColors.controlActivated());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_control_normal), materialDynamicColors.controlNormal());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_control_highlight), materialDynamicColors.controlHighlight());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_text_primary_inverse), materialDynamicColors.textPrimaryInverse());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_text_secondary_and_tertiary_inverse), materialDynamicColors.textSecondaryAndTertiaryInverse());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_text_secondary_and_tertiary_inverse_disabled), materialDynamicColors.textSecondaryAndTertiaryInverseDisabled());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_text_primary_inverse_disable_only), materialDynamicColors.textPrimaryInverseDisableOnly());
        map.put(java.lang.Integer.valueOf(com.google.android.material.R.color.material_personalized_color_text_hint_foreground_inverse), materialDynamicColors.textHintInverse());
        colorResourceIdToColorValue = java.util.Collections.unmodifiableMap(map);
    }

    public static java.util.Map<java.lang.Integer, java.lang.Integer> createColorResourcesIdsToColorValues(com.google.android.material.color.utilities.DynamicScheme dynamicScheme) {
        java.util.HashMap map = new java.util.HashMap();
        for (java.util.Map.Entry<java.lang.Integer, com.google.android.material.color.utilities.DynamicColor> entry : colorResourceIdToColorValue.entrySet()) {
            map.put(entry.getKey(), java.lang.Integer.valueOf(entry.getValue().getArgb(dynamicScheme)));
        }
        return java.util.Collections.unmodifiableMap(map);
    }
}
