package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class ActionStrip {
    private final java.util.List<androidx.car.app.model.Action> mActions;

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mActions);
    }

    public androidx.car.app.model.Action getFirstActionOfType(int i) {
        for (androidx.car.app.model.Action action : this.mActions) {
            if (action instanceof androidx.car.app.model.Action) {
                androidx.car.app.model.Action action2 = action;
                if (action2.getType() == i) {
                    return action2;
                }
            }
        }
        return null;
    }

    public java.lang.String toString() {
        return "[action count: " + this.mActions.size() + "]";
    }

    public int hashCode() {
        return java.util.Objects.hashCode(this.mActions);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.ActionStrip) {
            return java.util.Objects.equals(this.mActions, ((androidx.car.app.model.ActionStrip) obj).mActions);
        }
        return false;
    }

    ActionStrip(androidx.car.app.model.ActionStrip.Builder builder) {
        this.mActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActions);
    }

    private ActionStrip() {
        this.mActions = java.util.Collections.emptyList();
    }

    public static final class Builder {
        final java.util.List<androidx.car.app.model.Action> mActions = new java.util.ArrayList();
        final java.util.Set<java.lang.Integer> mAddedActionTypes = new java.util.HashSet();

        public androidx.car.app.model.ActionStrip.Builder addAction(androidx.car.app.model.Action action) {
            int type = ((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)).getType();
            if (type != 1 && this.mAddedActionTypes.contains(java.lang.Integer.valueOf(type))) {
                throw new java.lang.IllegalArgumentException("Duplicated action types are disallowed: " + action);
            }
            androidx.car.app.model.CarText title = action.getTitle();
            if (title != null) {
                androidx.car.app.model.constraints.CarTextConstraints.CONSERVATIVE.validateOrThrow(title);
            }
            this.mAddedActionTypes.add(java.lang.Integer.valueOf(type));
            this.mActions.add(action);
            return this;
        }

        public androidx.car.app.model.ActionStrip build() {
            if (this.mActions.isEmpty()) {
                throw new java.lang.IllegalStateException("Action strip must contain at least one action");
            }
            return new androidx.car.app.model.ActionStrip(this);
        }
    }
}
