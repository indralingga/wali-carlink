package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(6)
public class TabContentsConstraints {
    private java.util.HashSet<java.lang.Class<? extends androidx.car.app.model.Template>> mAllowedTemplateTypes;
    public static final androidx.car.app.model.constraints.TabContentsConstraints DEFAULT = new androidx.car.app.model.constraints.TabContentsConstraints(java.util.Arrays.asList(androidx.car.app.model.ListTemplate.class, androidx.car.app.model.PaneTemplate.class, androidx.car.app.model.GridTemplate.class, androidx.car.app.model.MessageTemplate.class, androidx.car.app.model.SearchTemplate.class));
    public static final androidx.car.app.model.constraints.TabContentsConstraints API_7 = new androidx.car.app.model.constraints.TabContentsConstraints(java.util.Arrays.asList(androidx.car.app.model.ListTemplate.class, androidx.car.app.model.PaneTemplate.class, androidx.car.app.model.GridTemplate.class, androidx.car.app.model.MessageTemplate.class, androidx.car.app.model.SearchTemplate.class, androidx.car.app.navigation.model.NavigationTemplate.class));

    public void validateOrThrow(androidx.car.app.model.Template template) {
        if (!this.mAllowedTemplateTypes.contains(template.getClass())) {
            throw new java.lang.IllegalArgumentException("Type is not allowed in tabs: " + template.getClass().getSimpleName());
        }
    }

    private TabContentsConstraints(java.util.List<java.lang.Class<? extends androidx.car.app.model.Template>> list) {
        this.mAllowedTemplateTypes = new java.util.HashSet<>(list);
    }
}
