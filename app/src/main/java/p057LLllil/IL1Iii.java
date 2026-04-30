package p057LLllil;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.api.RefreshContent;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.kernel.R$id;
import java.util.LinkedList;
import p001I1ILII1.ILL;
import p118ilI1ILI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements RefreshContent, p001I1ILII1.IL1Iii, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public View f1679IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public View f1680L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View f1681LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public View f1683ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f1685;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f1684lliiI1 = 0;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f22852LLL = true;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f1682iI1iI = true;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public p004I1IL.IL1Iii f1678I1L11L = new p004I1IL.IL1Iii();

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public void moveSpinner(int i, int i2, int i3) {
        boolean z;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z2 = true;
        if (i2 == -1 || (viewFindViewById2 = this.f1685.findViewById(i2)) == null) {
            z = false;
        } else if (i > 0) {
            viewFindViewById2.setTranslationY(i);
            z = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z = false;
        }
        if (i3 == -1 || (viewFindViewById = this.f1685.findViewById(i3)) == null) {
            z2 = z;
        } else if (i < 0) {
            viewFindViewById.setTranslationY(i);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z2 = z;
        }
        if (z2) {
            this.f1685.setTranslationY(0.0f);
        } else {
            this.f1685.setTranslationY(i);
        }
        View view = this.f1681LlIl;
        if (view != null) {
            view.setTranslationY(Math.max(0, i));
        }
        View view2 = this.f1679IIiI;
        if (view2 != null) {
            view2.setTranslationY(Math.min(0, i));
        }
    }

    public View I1I(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (ILil.m10678iILLL1(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && ILil.Ilil(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewI1I = I1I(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewI1I;
                }
            }
        }
        return view2;
    }

    @Override // p001I1ILII1.IL1Iii
    public void IL1Iii(boolean z, boolean z2) {
        this.f22852LLL = z;
        this.f1682iI1iI = z2;
    }

    public void ILil(View view, RefreshKernel refreshKernel) {
        boolean zIsInEditMode = this.f1683ill.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m2290IL(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                p118ilI1ILI.IL1Iii.IL1Iii(view, refreshKernel, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f1680L11 = view2;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public View m2290IL(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && ILil.Ilil(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public boolean canLoadMore() {
        return this.f1682iI1iI && this.f1678I1L11L.canLoadMore(this.f1683ill);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public boolean canRefresh() {
        return this.f22852LLL && this.f1678I1L11L.canRefresh(this.f1683ill);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public View getScrollableView() {
        return this.f1680L11;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public View getView() {
        return this.f1683ill;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public void onActionDown(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f1683ill.getLeft(), -this.f1683ill.getTop());
        View view = this.f1680L11;
        View view2 = this.f1683ill;
        if (view != view2) {
            this.f1680L11 = I1I(view2, pointF, view);
        }
        if (this.f1680L11 == this.f1683ill) {
            this.f1678I1L11L.mActionEvent = null;
        } else {
            this.f1678I1L11L.mActionEvent = pointF;
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i) {
        View view = this.f1680L11;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.f1680L11.canScrollVertically(-1))) {
            return null;
        }
        this.f1684lliiI1 = i;
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public void setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.f1678I1L11L.mEnableLoadMoreWhenContentNotFull = z;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public void setScrollBoundaryDecider(ILL ill) {
        if (ill instanceof p004I1IL.IL1Iii) {
            this.f1678I1L11L = (p004I1IL.IL1Iii) ill;
        } else {
            this.f1678I1L11L.boundary = ill;
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshContent
    public void setUpComponent(RefreshKernel refreshKernel, View view, View view2) {
        ILil(this.f1683ill, refreshKernel);
        if (view == null && view2 == null) {
            return;
        }
        this.f1681LlIl = view;
        this.f1679IIiI = view2;
        FrameLayout frameLayout = new FrameLayout(this.f1683ill.getContext());
        int iIndexOfChild = refreshKernel.getRefreshLayout().getLayout().indexOfChild(this.f1683ill);
        refreshKernel.getRefreshLayout().getLayout().removeView(this.f1683ill);
        frameLayout.addView(this.f1683ill, 0, new ViewGroup.LayoutParams(-1, -1));
        refreshKernel.getRefreshLayout().getLayout().addView(frameLayout, iIndexOfChild, this.f1683ill.getLayoutParams());
        this.f1683ill = frameLayout;
        if (view != null) {
            view.setTag(R$id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = ILil.m10676IiL(view);
            viewGroup.addView(new Space(this.f1683ill.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(R$id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = ILil.m10676IiL(view2);
            viewGroup2.addView(new Space(this.f1683ill.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    public IL1Iii(View view) {
        this.f1680L11 = view;
        this.f1685 = view;
        this.f1683ill = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f1684lliiI1) * this.f1680L11.getScaleY();
            View view = this.f1680L11;
            if (view instanceof AbsListView) {
                ILil.m10680il((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f1684lliiI1 = iIntValue;
    }
}
