package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class Lane {
    private final java.util.List<androidx.car.app.navigation.model.LaneDirection> mDirections;

    public java.util.List<androidx.car.app.navigation.model.LaneDirection> getDirections() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mDirections);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[direction count: ");
        java.util.List<androidx.car.app.navigation.model.LaneDirection> list = this.mDirections;
        return sb.append(list != null ? list.size() : 0).append("]").toString();
    }

    public int hashCode() {
        return java.util.Objects.hashCode(this.mDirections);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.navigation.model.Lane) {
            return java.util.Objects.equals(this.mDirections, ((androidx.car.app.navigation.model.Lane) obj).mDirections);
        }
        return false;
    }

    Lane(java.util.List<androidx.car.app.navigation.model.LaneDirection> list) {
        this.mDirections = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(list);
    }

    private Lane() {
        this.mDirections = java.util.Collections.emptyList();
    }

    public static final class Builder {
        private final java.util.List<androidx.car.app.navigation.model.LaneDirection> mDirections = new java.util.ArrayList();

        public androidx.car.app.navigation.model.Lane.Builder addDirection(androidx.car.app.navigation.model.LaneDirection laneDirection) {
            this.mDirections.add((androidx.car.app.navigation.model.LaneDirection) java.util.Objects.requireNonNull(laneDirection));
            return this;
        }

        public androidx.car.app.navigation.model.Lane build() {
            return new androidx.car.app.navigation.model.Lane(this.mDirections);
        }
    }
}
