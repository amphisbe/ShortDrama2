package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ViewCompat;
import com.lxj.xpopup.enums.LayoutStatus;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SmartDragLayout extends LinearLayout implements NestedScrollingParent {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f8348I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f8349IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f8350ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public VelocityTracker f8351L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f8352LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f27770LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f8353LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f27771i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public I1I f27772iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public LayoutStatus f8354iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f27773iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f8355ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public View f8356ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f8357lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f8358li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public OverScroller f8359;

    public interface I1I {
        void IL1Iii(int i, float f, boolean z);

        void ILil();

        void onClose();
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            int scrollY = smartDragLayout.f8350ILLIi - smartDragLayout.getScrollY();
            SmartDragLayout smartDragLayout2 = SmartDragLayout.this;
            if (smartDragLayout2.f8353LlIl && smartDragLayout2.f27770LLL) {
                scrollY /= 3;
            }
            smartDragLayout2.m7398IiL(scrollY, true);
            SmartDragLayout.this.f8354iI1iI = LayoutStatus.Opening;
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartDragLayout.this.f8359.abortAnimation();
            SmartDragLayout smartDragLayout = SmartDragLayout.this;
            smartDragLayout.m7398IiL(smartDragLayout.f8358li11 - smartDragLayout.getScrollY(), false);
            SmartDragLayout.this.f8354iI1iI = LayoutStatus.Closing;
        }
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    public void ILil() {
        this.f8357lliiI1 = true;
        post(new ILil());
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f8357lliiI1 = true;
        LayoutStatus layoutStatus = this.f8354iI1iI;
        if (layoutStatus == LayoutStatus.Closing || layoutStatus == LayoutStatus.Opening) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return i == 2 && this.f8353LlIl;
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void I1I(boolean z) {
        this.f8349IIiI = z;
    }

    public final void Ilil() {
        int scrollY;
        if (this.f8353LlIl) {
            int scrollY2 = (getScrollY() > (this.f8352LIl ? this.f8350ILLIi - this.f8358li11 : (this.f8350ILLIi - this.f8358li11) * 2) / 3 ? this.f8350ILLIi : this.f8358li11) - getScrollY();
            if (this.f27770LLL) {
                int i = this.f8350ILLIi / 3;
                float f = i;
                float f2 = 2.5f * f;
                if (getScrollY() > f2) {
                    i = this.f8350ILLIi;
                    scrollY = getScrollY();
                } else if (getScrollY() <= f2 && getScrollY() > f * 1.5f) {
                    i *= 2;
                    scrollY = getScrollY();
                } else if (getScrollY() > i) {
                    scrollY = getScrollY();
                } else {
                    i = this.f8358li11;
                    scrollY = getScrollY();
                }
                scrollY2 = i - scrollY;
            }
            this.f8359.startScroll(getScrollX(), getScrollY(), 0, scrollY2, this.f8348I1L11L);
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m7397IL(boolean z) {
        this.f8353LlIl = z;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m7398IiL(int i, boolean z) {
        this.f8359.startScroll(getScrollX(), getScrollY(), 0, i, (int) (z ? this.f8348I1L11L : this.f8348I1L11L * 0.8f));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7399iILLL1() {
        post(new IL1Iii());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m7400lLi1LL(boolean z) {
        this.f27770LLL = z;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.f8353LlIl) {
            int measuredWidth = (getMeasuredWidth() / 2) - (this.f8356ill.getMeasuredWidth() / 2);
            this.f8356ill.layout(measuredWidth, getMeasuredHeight() - this.f8356ill.getMeasuredHeight(), this.f8356ill.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
            return;
        }
        View view = this.f8356ill;
        if (view == null) {
            return;
        }
        this.f8350ILLIi = view.getMeasuredHeight();
        this.f8358li11 = 0;
        int measuredWidth2 = (getMeasuredWidth() / 2) - (this.f8356ill.getMeasuredWidth() / 2);
        this.f8356ill.layout(measuredWidth2, getMeasuredHeight(), this.f8356ill.getMeasuredWidth() + measuredWidth2, getMeasuredHeight() + this.f8350ILLIi);
        if (this.f8354iI1iI == LayoutStatus.Open) {
            if (this.f27770LLL) {
                scrollTo(getScrollX(), getScrollY() - (this.f27773iIilII1 - this.f8350ILLIi));
            } else {
                scrollTo(getScrollX(), getScrollY() - (this.f27773iIilII1 - this.f8350ILLIi));
            }
        }
        this.f27773iIilII1 = this.f8350ILLIi;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            int scrollY = getScrollY() + i2;
            if (scrollY < this.f8350ILLIi) {
                iArr[1] = i2;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f8359.abortAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void scrollTo(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.f8350ILLIi
            if (r7 <= r0) goto L5
            r7 = r0
        L5:
            int r1 = r5.f8358li11
            if (r7 >= r1) goto La
            r7 = r1
        La:
            int r2 = r7 - r1
            float r2 = (float) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r3
            int r0 = r0 - r1
            float r0 = (float) r0
            float r2 = r2 / r0
            int r0 = r5.getScrollY()
            if (r7 <= r0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r5.f8352LIl = r0
            com.lxj.xpopup.widget.SmartDragLayout$I1I r0 = r5.f27772iI
            if (r0 == 0) goto L4d
            boolean r1 = r5.f8357lliiI1
            if (r1 == 0) goto L37
            r1 = 0
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L37
            com.lxj.xpopup.enums.LayoutStatus r1 = r5.f8354iI1iI
            com.lxj.xpopup.enums.LayoutStatus r4 = com.lxj.xpopup.enums.LayoutStatus.Close
            if (r1 == r4) goto L37
            r5.f8354iI1iI = r4
            r0.onClose()
            goto L46
        L37:
            int r1 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r1 != 0) goto L46
            com.lxj.xpopup.enums.LayoutStatus r1 = r5.f8354iI1iI
            com.lxj.xpopup.enums.LayoutStatus r3 = com.lxj.xpopup.enums.LayoutStatus.Open
            if (r1 == r3) goto L46
            r5.f8354iI1iI = r3
            r0.ILil()
        L46:
            com.lxj.xpopup.widget.SmartDragLayout$I1I r0 = r5.f27772iI
            boolean r1 = r5.f8352LIl
            r0.IL1Iii(r7, r2, r1)
        L4d:
            super.scrollTo(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.scrollTo(int, int):void");
    }

    public void setDuration(int i) {
        this.f8348I1L11L = i;
    }

    public void setOnCloseListener(I1I i1i) {
        this.f27772iI = i1i;
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8353LlIl = true;
        this.f8349IIiI = true;
        this.f8357lliiI1 = false;
        this.f27770LLL = false;
        this.f8354iI1iI = LayoutStatus.Close;
        this.f8348I1L11L = 400;
        this.f8359 = new OverScroller(context);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f8359.computeScrollOffset()) {
            scrollTo(this.f8359.getCurrX(), this.f8359.getCurrY());
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8352LIl = false;
        this.f8357lliiI1 = false;
        setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (getScrollY() > this.f8358li11 && getScrollY() < this.f8350ILLIi && f2 < -1500.0f && !this.f27770LLL) {
            ILil();
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollTo(getScrollX(), getScrollY() + i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        Ilil();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f8356ill = view;
    }
}
