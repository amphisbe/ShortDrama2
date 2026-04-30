package p118ilI1ILI;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smart.refresh.layout.api.RefreshKernel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: ilI丨1ILI.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1062IL1Iii implements AppBarLayout.OnOffsetChangedListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ p001I1ILII1.IL1Iii f30422IL1Iii;

        public C1062IL1Iii(p001I1ILII1.IL1Iii iL1Iii) {
            this.f30422IL1Iii = iL1Iii;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            this.f30422IL1Iii.IL1Iii(i >= 0, appBarLayout.getTotalScrollRange() + i <= 0);
        }
    }

    public static void IL1Iii(View view, RefreshKernel refreshKernel, p001I1ILII1.IL1Iii iL1Iii) {
        try {
            if (view instanceof CoordinatorLayout) {
                refreshKernel.getRefreshLayout().setEnableNestedScroll(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C1062IL1Iii(iL1Iii));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
