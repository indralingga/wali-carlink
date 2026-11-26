package androidx.compose.material3;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/material3/CheckDrawingCache;", "", "checkPath", "Landroidx/compose/ui/graphics/Path;", "pathMeasure", "Landroidx/compose/ui/graphics/PathMeasure;", "pathToDraw", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/PathMeasure;Landroidx/compose/ui/graphics/Path;)V", "getCheckPath", "()Landroidx/compose/ui/graphics/Path;", "getPathMeasure", "()Landroidx/compose/ui/graphics/PathMeasure;", "getPathToDraw", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CheckDrawingCache {
    private final androidx.compose.ui.graphics.Path checkPath;
    private final androidx.compose.ui.graphics.PathMeasure pathMeasure;
    private final androidx.compose.ui.graphics.Path pathToDraw;

    public CheckDrawingCache() {
        this(null, null, null, 7, null);
    }

    public final androidx.compose.ui.graphics.Path getCheckPath() {
        return this.checkPath;
    }

    public final androidx.compose.ui.graphics.PathMeasure getPathMeasure() {
        return this.pathMeasure;
    }

    public final androidx.compose.ui.graphics.Path getPathToDraw() {
        return this.pathToDraw;
    }

    public CheckDrawingCache(androidx.compose.ui.graphics.Path path, androidx.compose.ui.graphics.PathMeasure pathMeasure, androidx.compose.ui.graphics.Path path2) {
        this.checkPath = path;
        this.pathMeasure = pathMeasure;
        this.pathToDraw = path2;
    }

    public /* synthetic */ CheckDrawingCache(androidx.compose.ui.graphics.Path path, androidx.compose.ui.graphics.PathMeasure pathMeasure, androidx.compose.ui.graphics.Path path2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? androidx.compose.ui.graphics.AndroidPath_androidKt.Path() : path, (i & 2) != 0 ? androidx.compose.ui.graphics.AndroidPathMeasure_androidKt.PathMeasure() : pathMeasure, (i & 4) != 0 ? androidx.compose.ui.graphics.AndroidPath_androidKt.Path() : path2);
    }
}
