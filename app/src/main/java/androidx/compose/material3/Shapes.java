package androidx.compose.material3;

/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ8\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/Shapes;", "", "extraSmall", "Landroidx/compose/foundation/shape/CornerBasedShape;", "small", "medium", "large", "extraLarge", "(Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;)V", "getExtraLarge", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "getExtraSmall", "getLarge", "getMedium", "getSmall", "copy", "equals", "", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Shapes {
    public static final int $stable = 0;
    private final androidx.compose.foundation.shape.CornerBasedShape extraLarge;
    private final androidx.compose.foundation.shape.CornerBasedShape extraSmall;
    private final androidx.compose.foundation.shape.CornerBasedShape large;
    private final androidx.compose.foundation.shape.CornerBasedShape medium;
    private final androidx.compose.foundation.shape.CornerBasedShape small;

    public Shapes() {
        this(null, null, null, null, null, 31, null);
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getExtraLarge() {
        return this.extraLarge;
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getExtraSmall() {
        return this.extraSmall;
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getLarge() {
        return this.large;
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getMedium() {
        return this.medium;
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getSmall() {
        return this.small;
    }

    public Shapes(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape2, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape3, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape4, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape5) {
        this.extraSmall = cornerBasedShape;
        this.small = cornerBasedShape2;
        this.medium = cornerBasedShape3;
        this.large = cornerBasedShape4;
        this.extraLarge = cornerBasedShape5;
    }

    public /* synthetic */ Shapes(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape2, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape3, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape4, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape5, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? androidx.compose.material3.ShapeDefaults.INSTANCE.getExtraSmall() : cornerBasedShape, (i & 2) != 0 ? androidx.compose.material3.ShapeDefaults.INSTANCE.getSmall() : cornerBasedShape2, (i & 4) != 0 ? androidx.compose.material3.ShapeDefaults.INSTANCE.getMedium() : cornerBasedShape3, (i & 8) != 0 ? androidx.compose.material3.ShapeDefaults.INSTANCE.getLarge() : cornerBasedShape4, (i & 16) != 0 ? androidx.compose.material3.ShapeDefaults.INSTANCE.getExtraLarge() : cornerBasedShape5);
    }

    public static /* synthetic */ androidx.compose.material3.Shapes copy$default(androidx.compose.material3.Shapes shapes, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape2, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape3, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape4, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape5, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            cornerBasedShape = shapes.extraSmall;
        }
        if ((i & 2) != 0) {
            cornerBasedShape2 = shapes.small;
        }
        androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape6 = cornerBasedShape2;
        if ((i & 4) != 0) {
            cornerBasedShape3 = shapes.medium;
        }
        androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape7 = cornerBasedShape3;
        if ((i & 8) != 0) {
            cornerBasedShape4 = shapes.large;
        }
        androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape8 = cornerBasedShape4;
        if ((i & 16) != 0) {
            cornerBasedShape5 = shapes.extraLarge;
        }
        return shapes.copy(cornerBasedShape, cornerBasedShape6, cornerBasedShape7, cornerBasedShape8, cornerBasedShape5);
    }

    public final androidx.compose.material3.Shapes copy(androidx.compose.foundation.shape.CornerBasedShape extraSmall, androidx.compose.foundation.shape.CornerBasedShape small, androidx.compose.foundation.shape.CornerBasedShape medium, androidx.compose.foundation.shape.CornerBasedShape large, androidx.compose.foundation.shape.CornerBasedShape extraLarge) {
        return new androidx.compose.material3.Shapes(extraSmall, small, medium, large, extraLarge);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.material3.Shapes)) {
            return false;
        }
        androidx.compose.material3.Shapes shapes = (androidx.compose.material3.Shapes) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.extraSmall, shapes.extraSmall) && kotlin.jvm.internal.Intrinsics.areEqual(this.small, shapes.small) && kotlin.jvm.internal.Intrinsics.areEqual(this.medium, shapes.medium) && kotlin.jvm.internal.Intrinsics.areEqual(this.large, shapes.large) && kotlin.jvm.internal.Intrinsics.areEqual(this.extraLarge, shapes.extraLarge);
    }

    public int hashCode() {
        return (((((((this.extraSmall.hashCode() * 31) + this.small.hashCode()) * 31) + this.medium.hashCode()) * 31) + this.large.hashCode()) * 31) + this.extraLarge.hashCode();
    }

    public java.lang.String toString() {
        return "Shapes(extraSmall=" + this.extraSmall + ", small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ", extraLarge=" + this.extraLarge + ')';
    }
}
