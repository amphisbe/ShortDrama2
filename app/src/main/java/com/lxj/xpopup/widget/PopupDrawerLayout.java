package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class PopupDrawerLayout extends FrameLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f8320I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public PopupPosition f8321IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f8322ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f8323I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public View f8324L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f8325LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f27760LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View f8326LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public ViewDragHelper.Callback f8327LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f27761i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f27762iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f8328iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f27763iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public IL f8329iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f8330ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LayoutStatus f8331ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f8332lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f8333li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ViewDragHelper f8334;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout.this.f8334.abort();
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            ViewDragHelper viewDragHelper = popupDrawerLayout.f8334;
            View view = popupDrawerLayout.f8326LlIl;
            viewDragHelper.smoothSlideViewTo(view, popupDrawerLayout.f8321IIiI == PopupPosition.Left ? -view.getMeasuredWidth() : popupDrawerLayout.getMeasuredWidth(), 0);
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    public class IL1Iii extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return 1;
        }

        public IL1Iii() {
        }

        public final void IL1Iii(int i, int i2) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            PopupPosition popupPosition = popupDrawerLayout.f8321IIiI;
            if (popupPosition == PopupPosition.Left) {
                popupDrawerLayout.f8332lliiI1 = ((popupDrawerLayout.f8326LlIl.getMeasuredWidth() + i) * 1.0f) / PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth();
                if (i == (-PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth()) && PopupDrawerLayout.this.f8329iiIIi11 != null) {
                    PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus = popupDrawerLayout2.f8331ill;
                    LayoutStatus layoutStatus2 = LayoutStatus.Close;
                    if (layoutStatus != layoutStatus2) {
                        popupDrawerLayout2.f8331ill = layoutStatus2;
                        popupDrawerLayout2.f8329iiIIi11.onClose();
                    }
                }
            } else if (popupPosition == PopupPosition.Right) {
                popupDrawerLayout.f8332lliiI1 = ((popupDrawerLayout.getMeasuredWidth() - i) * 1.0f) / PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth();
                if (i == PopupDrawerLayout.this.getMeasuredWidth() && PopupDrawerLayout.this.f8329iiIIi11 != null) {
                    PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                    LayoutStatus layoutStatus3 = popupDrawerLayout3.f8331ill;
                    LayoutStatus layoutStatus4 = LayoutStatus.Close;
                    if (layoutStatus3 != layoutStatus4) {
                        popupDrawerLayout3.f8331ill = layoutStatus4;
                        popupDrawerLayout3.f8329iiIIi11.onClose();
                    }
                }
            }
            if (PopupDrawerLayout.this.f8329iiIIi11 != null) {
                PopupDrawerLayout.this.f8329iiIIi11.IL1Iii(i, PopupDrawerLayout.this.f8332lliiI1, i2 < 0);
                PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
                if (popupDrawerLayout4.f8332lliiI1 == 1.0f) {
                    LayoutStatus layoutStatus5 = popupDrawerLayout4.f8331ill;
                    LayoutStatus layoutStatus6 = LayoutStatus.Open;
                    if (layoutStatus5 != layoutStatus6) {
                        popupDrawerLayout4.f8331ill = layoutStatus6;
                        popupDrawerLayout4.f8329iiIIi11.ILil();
                    }
                }
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            return view == popupDrawerLayout.f8324L11 ? i : popupDrawerLayout.m7396lLi1LL(i);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            return (!popupDrawerLayout.f27760LLL || popupDrawerLayout.f8334.continueSettling(true) || PopupDrawerLayout.this.f8331ill == LayoutStatus.Close) ? false : true;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            super.onViewPositionChanged(view, i, i2, i3, i4);
            View view2 = PopupDrawerLayout.this.f8324L11;
            if (view == view2) {
                view2.layout(0, 0, view2.getMeasuredWidth(), PopupDrawerLayout.this.f8324L11.getMeasuredHeight());
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                int iM7396lLi1LL = popupDrawerLayout.m7396lLi1LL(popupDrawerLayout.f8326LlIl.getLeft() + i3);
                View view3 = PopupDrawerLayout.this.f8326LlIl;
                view3.layout(iM7396lLi1LL, view3.getTop(), PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth() + iM7396lLi1LL, PopupDrawerLayout.this.f8326LlIl.getBottom());
                IL1Iii(iM7396lLi1LL, i3);
                return;
            }
            IL1Iii(i, i3);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            int measuredWidth;
            int measuredWidth2;
            super.onViewReleased(view, f, f2);
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            if (view == popupDrawerLayout.f8324L11 && f == 0.0f) {
                if (popupDrawerLayout.f8323I) {
                    popupDrawerLayout.Ilil();
                    return;
                }
                return;
            }
            View view2 = popupDrawerLayout.f8326LlIl;
            if (view == view2 && popupDrawerLayout.f8325LIl && !popupDrawerLayout.f27762iI && f < -500.0f) {
                popupDrawerLayout.Ilil();
                return;
            }
            if (popupDrawerLayout.f8321IIiI == PopupPosition.Left) {
                if (f < -1000.0f) {
                    measuredWidth2 = view2.getMeasuredWidth();
                } else {
                    if (PopupDrawerLayout.this.f8326LlIl.getLeft() < (-view2.getMeasuredWidth()) / 2) {
                        measuredWidth2 = PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                }
                measuredWidth = -measuredWidth2;
            } else if (f > 1000.0f) {
                measuredWidth = popupDrawerLayout.getMeasuredWidth();
            } else {
                if (view.getLeft() < popupDrawerLayout.getMeasuredWidth() - (PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth() / 2)) {
                    measuredWidth = PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth();
                } else {
                    measuredWidth = PopupDrawerLayout.this.getMeasuredWidth();
                }
            }
            PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
            popupDrawerLayout2.f8334.smoothSlideViewTo(popupDrawerLayout2.f8326LlIl, measuredWidth, view.getTop());
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
            ViewDragHelper viewDragHelper = popupDrawerLayout.f8334;
            View view = popupDrawerLayout.f8326LlIl;
            viewDragHelper.smoothSlideViewTo(view, popupDrawerLayout.f8321IIiI == PopupPosition.Left ? 0 : view.getLeft() - PopupDrawerLayout.this.f8326LlIl.getMeasuredWidth(), 0);
            ViewCompat.postInvalidateOnAnimation(PopupDrawerLayout.this);
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.widget.PopupDrawerLayout$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii(int i, float f, boolean z);

        void ILil();

        void onClose();
    }

    public PopupDrawerLayout(Context context) {
        this(context, null);
    }

    public final boolean I1I(ViewGroup viewGroup, float f, float f2) {
        return m7394IL(viewGroup, f, f2, 0);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m7394IL(ViewGroup viewGroup, float f, float f2, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            int i3 = iArr[0];
            if (lLi1LL.I11li1(f, f2, new Rect(i3, iArr[1], childAt.getWidth() + i3, iArr[1] + childAt.getHeight()))) {
                if (childAt instanceof ViewGroup) {
                    if (childAt instanceof ViewPager) {
                        ViewPager viewPager = (ViewPager) childAt;
                        if (i != 0) {
                            return viewPager.canScrollHorizontally(i);
                        }
                        if (!viewPager.canScrollHorizontally(-1)) {
                            viewPager.canScrollHorizontally(1);
                        }
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    if (childAt instanceof HorizontalScrollView) {
                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) childAt;
                        return i == 0 ? horizontalScrollView.canScrollHorizontally(-1) || horizontalScrollView.canScrollHorizontally(1) : horizontalScrollView.canScrollHorizontally(i);
                    }
                    if (!(childAt instanceof ViewPager2)) {
                        return m7394IL((ViewGroup) childAt, f, f2, i);
                    }
                    RecyclerView recyclerView = (RecyclerView) ((ViewPager2) childAt).getChildAt(0);
                    return recyclerView.canScrollHorizontally(-1) || recyclerView.canScrollHorizontally(1);
                }
                if ((childAt instanceof AbsSeekBar) && childAt.isEnabled()) {
                    return true;
                }
            }
        }
        return false;
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void Ilil() {
        post(new I1I());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7395iILLL1() {
        post(new ILil());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m7396lLi1LL(int i) {
        PopupPosition popupPosition = this.f8321IIiI;
        if (popupPosition == PopupPosition.Left) {
            if (i < (-this.f8326LlIl.getMeasuredWidth())) {
                i = -this.f8326LlIl.getMeasuredWidth();
            }
            if (i > 0) {
                return 0;
            }
            return i;
        }
        if (popupPosition != PopupPosition.Right) {
            return i;
        }
        if (i < getMeasuredWidth() - this.f8326LlIl.getMeasuredWidth()) {
            i = getMeasuredWidth() - this.f8326LlIl.getMeasuredWidth();
        }
        return i > getMeasuredWidth() ? getMeasuredWidth() : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.f27760LLL
            if (r0 != 0) goto L9
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L9:
            androidx.customview.widget.ViewDragHelper r0 = r5.f8334
            r1 = 1
            boolean r0 = r0.continueSettling(r1)
            if (r0 != 0) goto La3
            com.lxj.xpopup.enums.LayoutStatus r0 = r5.f8331ill
            com.lxj.xpopup.enums.LayoutStatus r2 = com.lxj.xpopup.enums.LayoutStatus.Close
            if (r0 != r2) goto L1a
            goto La3
        L1a:
            float r0 = r6.getX()
            float r2 = r5.f8333li11
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = 0
            if (r0 >= 0) goto L27
            r0 = r1
            goto L28
        L27:
            r0 = r2
        L28:
            r5.f8325LIl = r0
            float r0 = r6.getX()
            r5.f8333li11 = r0
            float r0 = r6.getY()
            r5.f27763iIilII1 = r0
            int r0 = r6.getAction()
            if (r0 == 0) goto L62
            if (r0 == r1) goto L5c
            r3 = 2
            if (r0 == r3) goto L45
            r2 = 3
            if (r0 == r2) goto L5c
            goto L6e
        L45:
            float r0 = r5.f8333li11
            float r3 = r5.f27761i1
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            float r3 = r5.f27763iIilII1
            float r4 = r5.f8330ili11
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6e
            return r2
        L5c:
            r0 = 0
            r5.f8333li11 = r0
            r5.f27763iIilII1 = r0
            goto L6e
        L62:
            float r0 = r6.getX()
            r5.f27761i1 = r0
            float r0 = r6.getY()
            r5.f8330ili11 = r0
        L6e:
            float r0 = r6.getX()
            float r2 = r6.getY()
            boolean r0 = r5.m7394IL(r5, r0, r2, r1)
            r5.f27762iI = r0
            androidx.customview.widget.ViewDragHelper r0 = r5.f8334
            boolean r0 = r0.shouldInterceptTouchEvent(r6)
            r5.f8322ILLIi = r0
            boolean r1 = r5.f8325LIl
            if (r1 == 0) goto L8d
            boolean r1 = r5.f27762iI
            if (r1 != 0) goto L8d
            return r0
        L8d:
            float r0 = r6.getX()
            float r1 = r6.getY()
            boolean r0 = r5.I1I(r5, r0, r1)
            if (r0 != 0) goto L9e
            boolean r6 = r5.f8322ILLIi
            return r6
        L9e:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PopupDrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f8324L11.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        if (this.f8320I1L11L) {
            View view = this.f8326LlIl;
            view.layout(view.getLeft(), this.f8326LlIl.getTop(), this.f8326LlIl.getRight(), this.f8326LlIl.getMeasuredHeight());
            return;
        }
        if (this.f8321IIiI == PopupPosition.Left) {
            View view2 = this.f8326LlIl;
            view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
        } else {
            this.f8326LlIl.layout(getMeasuredWidth(), 0, getMeasuredWidth() + this.f8326LlIl.getMeasuredWidth(), getMeasuredHeight());
        }
        this.f8320I1L11L = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f27760LLL) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.f8334.continueSettling(true)) {
            return true;
        }
        this.f8334.processTouchEvent(motionEvent);
        return true;
    }

    public void setDrawerPosition(PopupPosition popupPosition) {
        this.f8321IIiI = popupPosition;
    }

    public void setOnCloseListener(IL il2) {
        this.f8329iiIIi11 = il2;
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8331ill = null;
        this.f8321IIiI = PopupPosition.Left;
        this.f8332lliiI1 = 0.0f;
        this.f27760LLL = true;
        this.f8320I1L11L = false;
        this.f8322ILLIi = false;
        IL1Iii iL1Iii = new IL1Iii();
        this.f8327LlLiLL = iL1Iii;
        this.f8323I = true;
        this.f8334 = ViewDragHelper.create(this, iL1Iii);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f8334.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8328iI1iI = getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f8324L11 = getChildAt(0);
        this.f8326LlIl = getChildAt(1);
    }
}
