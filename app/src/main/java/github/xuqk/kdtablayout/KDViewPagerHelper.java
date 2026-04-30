package github.xuqk.kdtablayout;

import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lgithub/xuqk/kdtablayout/KDViewPagerHelper;", "", "()V", "prevTotalPositionOffset", "", "stateListener", "Lgithub/xuqk/kdtablayout/KDViewPagerHelper$ViewPageStateListener;", "getStateListener", "()Lgithub/xuqk/kdtablayout/KDViewPagerHelper$ViewPageStateListener;", "setStateListener", "(Lgithub/xuqk/kdtablayout/KDViewPagerHelper$ViewPageStateListener;)V", "bindViewPager", "", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "bindViewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "onPageScrollStateChanged", "state", "", "onPageScrolled", b.b0, "positionOffset", "positionOffsetPixels", "onPageSelected", "ViewPageStateListener", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class KDViewPagerHelper {
    private float prevTotalPositionOffset;

    @Nullable
    private ViewPageStateListener stateListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&¨\u0006\r"}, d2 = {"Lgithub/xuqk/kdtablayout/KDViewPagerHelper$ViewPageStateListener;", "", "onScrollStateChanged", "", "state", "", "onScrolling", "scrollFraction", "", "startItem", "endItem", "onTabSelected", b.b0, "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface ViewPageStateListener {
        void onScrollStateChanged(int state);

        void onScrolling(float scrollFraction, int startItem, int endItem);

        void onTabSelected(int position);
    }

    public final void bindViewPager(@NotNull ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: github.xuqk.kdtablayout.KDViewPagerHelper.bindViewPager.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
                KDViewPagerHelper.this.onPageScrollStateChanged(state);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                KDViewPagerHelper.this.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                KDViewPagerHelper.this.onPageSelected(position);
            }
        });
    }

    public final void bindViewPager2(@NotNull ViewPager2 viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: github.xuqk.kdtablayout.KDViewPagerHelper.bindViewPager2.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                KDViewPagerHelper.this.onPageScrollStateChanged(state);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                KDViewPagerHelper.this.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                KDViewPagerHelper.this.onPageSelected(position);
            }
        });
    }

    @Nullable
    public final ViewPageStateListener getStateListener() {
        return this.stateListener;
    }

    public final void onPageScrollStateChanged(int state) {
        ViewPageStateListener viewPageStateListener = this.stateListener;
        if (viewPageStateListener == null) {
            return;
        }
        viewPageStateListener.onScrollStateChanged(state);
    }

    public final void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        ViewPageStateListener viewPageStateListener;
        float f = this.prevTotalPositionOffset;
        float f2 = position + positionOffset;
        if (f < f2) {
            if (positionOffset != 0.0f || position <= ((int) f)) {
                ViewPageStateListener viewPageStateListener2 = this.stateListener;
                if (viewPageStateListener2 != null) {
                    viewPageStateListener2.onScrolling(positionOffset, position, position + 1);
                }
            } else {
                ViewPageStateListener viewPageStateListener3 = this.stateListener;
                if (viewPageStateListener3 != null) {
                    viewPageStateListener3.onScrolling(1.0f, position - 1, position);
                }
            }
        } else if (f > f2 && (viewPageStateListener = this.stateListener) != null) {
            viewPageStateListener.onScrolling(1 - positionOffset, position + 1, position);
        }
        this.prevTotalPositionOffset = f2;
    }

    public final void onPageSelected(int position) {
        ViewPageStateListener viewPageStateListener = this.stateListener;
        if (viewPageStateListener == null) {
            return;
        }
        viewPageStateListener.onTabSelected(position);
    }

    public final void setStateListener(@Nullable ViewPageStateListener viewPageStateListener) {
        this.stateListener = viewPageStateListener;
    }
}
