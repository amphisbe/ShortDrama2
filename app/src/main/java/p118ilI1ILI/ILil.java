package p118ilI1ILI;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.kernel.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil implements Interpolator {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static int f30423I1I = 1;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static int f30424ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final float f30425Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static float f15803IL = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final float f15804lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f30426IL1Iii;

    public static boolean IL1Iii(View view, PointF pointF, boolean z) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !m10679lLi1LL(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (m10678iILLL1(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(R$id.srl_tag);
                    if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zIL1Iii = IL1Iii(childAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zIL1Iii;
                }
            }
        }
        return z || view.canScrollVertically(-1);
    }

    public static boolean ILil(View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (m10678iILLL1(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(R$id.srl_tag);
                if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zILil = ILil(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zILil;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static float m10677L11I(int i) {
        return i / f15803IL;
    }

    public static int I1I(float f) {
        return (int) ((f * f15803IL) + 0.5f);
    }

    public static float ILL(float f) {
        float f2 = f * 8.0f;
        return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
    }

    public static boolean Ilil(View view) {
        if (view instanceof RefreshComponent) {
            return false;
        }
        return m10679lLi1LL(view) || (view instanceof ViewPager) || (view instanceof NestedScrollingParent);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m10675IL(View view, int i) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i);
            return;
        }
        if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i);
            return;
        }
        if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).fling(i);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m10679lLi1LL(View view) {
        if (view instanceof RefreshComponent) {
            return false;
        }
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof ScrollingView) || (view instanceof WebView) || (view instanceof NestedScrollingChild);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.f30426IL1Iii == f30423I1I) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float fILL = f30425Ilil * ILL(f);
        return fILL > 0.0f ? fILL + f15804lLi1LL : fILL;
    }

    static {
        float fILL = 1.0f / ILL(1.0f);
        f30425Ilil = fILL;
        f15804lLi1LL = 1.0f - (fILL * ILL(1.0f));
    }

    public ILil(int i) {
        this.f30426IL1Iii = i;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m10676IiL(View view) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        if (i > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, iMakeMeasureSpec);
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m10678iILLL1(View view, View view2, float f, float f2, PointF pointF) {
        boolean z;
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f, f2};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f3 = fArr[0];
        if (f3 >= 0.0f && scrollY >= 0.0f && f3 < view2.getWidth() && fArr[1] < view2.getHeight()) {
            z = true;
        } else {
            z = false;
        }
        if (z && pointF != null) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
        }
        return z;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m10680il(AbsListView absListView, int i) {
        absListView.scrollListBy(i);
    }
}
