package androidx.car.app.navigation.model.constraints;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
public class ContentTemplateConstraints {
    public static final androidx.car.app.navigation.model.constraints.ContentTemplateConstraints MAP_WITH_CONTENT_TEMPLATE_CONSTRAINTS = new androidx.car.app.navigation.model.constraints.ContentTemplateConstraints(com.google.common.collect.ImmutableSet.of(androidx.car.app.model.GridTemplate.class, androidx.car.app.model.MessageTemplate.class, androidx.car.app.model.ListTemplate.class, androidx.car.app.model.PaneTemplate.class));
    public static final androidx.car.app.navigation.model.constraints.ContentTemplateConstraints TAB_CONTENTS_CONSTRAINTS = new androidx.car.app.navigation.model.constraints.ContentTemplateConstraints(com.google.common.collect.ImmutableSet.of(androidx.car.app.model.ListTemplate.class, androidx.car.app.model.PaneTemplate.class, androidx.car.app.model.GridTemplate.class, androidx.car.app.model.MessageTemplate.class, androidx.car.app.model.SearchTemplate.class));
    private com.google.common.collect.ImmutableSet<java.lang.Class<? extends androidx.car.app.model.Template>> mAllowedTemplateTypes;

    public void validateOrThrow(androidx.car.app.model.Template template) {
        if (!this.mAllowedTemplateTypes.contains(template.getClass())) {
            throw new java.lang.IllegalArgumentException(template.getClass().getSimpleName() + " is not allowed as content within the parent template");
        }
    }

    private ContentTemplateConstraints(com.google.common.collect.ImmutableSet<java.lang.Class<? extends androidx.car.app.model.Template>> immutableSet) {
        this.mAllowedTemplateTypes = immutableSet;
    }
}
