package github.xuqk.kdtablayout.widget;

import android.graphics.Canvas;
import github.xuqk.kdtablayout.KDTabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\bH&J \u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0006\u0010\u0014\u001a\u00020\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/KDTabIndicator;", "", "tabLayout", "Lgithub/xuqk/kdtablayout/KDTabLayout;", "(Lgithub/xuqk/kdtablayout/KDTabLayout;)V", "getTabLayout", "()Lgithub/xuqk/kdtablayout/KDTabLayout;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getHeight", "", "getWidth", "init", "onTabScrolled", "startItem", "endItem", "scrolledFraction", "", "postInvalidate", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class KDTabIndicator {

    @NotNull
    private final KDTabLayout tabLayout;

    public abstract void draw(@NotNull Canvas canvas);

    public int getHeight() {
        return 0;
    }

    public int getWidth() {
        return 0;
    }

    public abstract void init();

    public abstract void onTabScrolled(int startItem, int endItem, float scrolledFraction);

    public KDTabIndicator(@NotNull KDTabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.tabLayout = tabLayout;
    }

    @NotNull
    public final KDTabLayout getTabLayout() {
        return this.tabLayout;
    }

    public final void postInvalidate() {
        this.tabLayout.postInvalidate();
    }
}
