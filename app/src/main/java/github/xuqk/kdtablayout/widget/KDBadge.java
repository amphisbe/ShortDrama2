package github.xuqk.kdtablayout.widget;

import android.graphics.Canvas;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0005\u001a\u00020\u000eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/KDBadge;", "", "tab", "Lgithub/xuqk/kdtablayout/widget/KDTab;", "(Lgithub/xuqk/kdtablayout/widget/KDTab;)V", "show", "", "getShow", "()Z", "setShow", "(Z)V", "getTab", "()Lgithub/xuqk/kdtablayout/widget/KDTab;", "dismiss", "", "draw", "canvas", "Landroid/graphics/Canvas;", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class KDBadge {
    private boolean show;

    @NotNull
    private final KDTab tab;

    public abstract void draw(@NotNull Canvas canvas);

    public void show() {
        this.show = true;
        this.tab.invalidate();
    }

    public KDBadge(@NotNull KDTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tab = tab;
        this.show = true;
    }

    public void dismiss() {
        if (this.show) {
            this.show = false;
        }
    }

    public final boolean getShow() {
        return this.show;
    }

    @NotNull
    public final KDTab getTab() {
        return this.tab;
    }

    public final void setShow(boolean z) {
        this.show = z;
    }
}
