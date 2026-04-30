package com.lxj.xpopup.widget;

import LIL.Ll1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.photoview.PhotoView;
import p131iI1II.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PhotoViewContainer extends FrameLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f8311I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f8312IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ViewDragHelper.Callback f8313ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f8314L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f27758LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f8315LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f8316iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ViewDragHelper f8317ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f8318lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ViewPager f8319;

    public class IL1Iii extends ViewDragHelper.Callback {
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return 1;
        }

        public IL1Iii() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            int top2 = PhotoViewContainer.this.f8319.getTop() + (i2 / 2);
            return top2 >= 0 ? Math.min(top2, PhotoViewContainer.this.f8315LlIl) : -Math.min(-top2, PhotoViewContainer.this.f8315LlIl);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            return !PhotoViewContainer.this.f8318lliiI1;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            super.onViewPositionChanged(view, i, i2, i3, i4);
            ViewPager viewPager = PhotoViewContainer.this.f8319;
            if (view != viewPager) {
                viewPager.offsetTopAndBottom(i4);
            }
            float fAbs = (Math.abs(i2) * 1.0f) / PhotoViewContainer.this.f8315LlIl;
            float f = 1.0f - (0.2f * fAbs);
            PhotoViewContainer.this.f8319.setScaleX(f);
            PhotoViewContainer.this.f8319.setScaleY(f);
            view.setScaleX(f);
            view.setScaleY(f);
            if (PhotoViewContainer.this.f8312IIiI != null) {
                PhotoViewContainer.this.f8312IIiI.IL1Iii(i4, f, fAbs);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            if (Math.abs(view.getTop()) > PhotoViewContainer.this.f8314L11) {
                if (PhotoViewContainer.this.f8312IIiI != null) {
                    PhotoViewContainer.this.f8312IIiI.onRelease();
                }
            } else {
                PhotoViewContainer.this.f8317ill.smoothSlideViewTo(PhotoViewContainer.this.f8319, 0, 0);
                PhotoViewContainer.this.f8317ill.smoothSlideViewTo(view, 0, 0);
                ViewCompat.postInvalidateOnAnimation(PhotoViewContainer.this);
            }
        }
    }

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private View getCurrentImageView() {
        ViewPager viewPager = this.f8319;
        FrameLayout frameLayout = (FrameLayout) viewPager.getChildAt(viewPager.getCurrentItem());
        if (frameLayout == null) {
            return null;
        }
        return frameLayout.getChildAt(0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m7393lLi1LL() {
        this.f8314L11 = Ilil(this.f8314L11);
        this.f8317ill = ViewDragHelper.create(this, this.f8313ILLIi);
        setBackgroundColor(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zShouldInterceptTouchEvent = this.f8317ill.shouldInterceptTouchEvent(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (m7392iILLL1() && this.f27758LLL) {
            return true;
        }
        return zShouldInterceptTouchEvent && this.f27758LLL;
    }

    public void setOnDragChangeListener(ILil iLil) {
        this.f8312IIiI = iLil;
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8314L11 = 80;
        this.f8318lliiI1 = false;
        this.f27758LLL = false;
        this.f8313ILLIi = new IL1Iii();
        m7393lLi1LL();
    }

    public int Ilil(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f8317ill.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:6:0x000c, B:15:0x001c, B:19:0x003d, B:20:0x004c, B:21:0x0054), top: B:26:0x000c }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getPointerCount()
            r1 = 1
            if (r0 <= r1) goto Lc
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        Lc:
            int r0 = r6.getAction()     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L54
            r2 = 0
            if (r0 == r1) goto L4c
            r3 = 2
            if (r0 == r3) goto L1c
            r1 = 3
            if (r0 == r1) goto L4c
            goto L60
        L1c:
            float r0 = r6.getX()     // Catch: java.lang.Exception -> L60
            float r3 = r5.f8316iI1iI     // Catch: java.lang.Exception -> L60
            float r0 = r0 - r3
            float r3 = r6.getY()     // Catch: java.lang.Exception -> L60
            float r4 = r5.f8311I1L11L     // Catch: java.lang.Exception -> L60
            float r3 = r3 - r4
            androidx.viewpager.widget.ViewPager r4 = r5.f8319     // Catch: java.lang.Exception -> L60
            r4.dispatchTouchEvent(r6)     // Catch: java.lang.Exception -> L60
            float r3 = java.lang.Math.abs(r3)     // Catch: java.lang.Exception -> L60
            float r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L60
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3c
            goto L3d
        L3c:
            r1 = r2
        L3d:
            r5.f27758LLL = r1     // Catch: java.lang.Exception -> L60
            float r0 = r6.getX()     // Catch: java.lang.Exception -> L60
            r5.f8316iI1iI = r0     // Catch: java.lang.Exception -> L60
            float r0 = r6.getY()     // Catch: java.lang.Exception -> L60
            r5.f8311I1L11L = r0     // Catch: java.lang.Exception -> L60
            goto L60
        L4c:
            r0 = 0
            r5.f8316iI1iI = r0     // Catch: java.lang.Exception -> L60
            r5.f8311I1L11L = r0     // Catch: java.lang.Exception -> L60
            r5.f27758LLL = r2     // Catch: java.lang.Exception -> L60
            goto L60
        L54:
            float r0 = r6.getX()     // Catch: java.lang.Exception -> L60
            r5.f8316iI1iI = r0     // Catch: java.lang.Exception -> L60
            float r0 = r6.getY()     // Catch: java.lang.Exception -> L60
            r5.f8311I1L11L = r0     // Catch: java.lang.Exception -> L60
        L60:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PhotoViewContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m7392iILLL1() {
        View currentImageView = getCurrentImageView();
        if (!(currentImageView instanceof PhotoView)) {
            return false;
        }
        Ll1 ll1 = ((PhotoView) currentImageView).f8227ill;
        if (!ll1.f1353i11i && !ll1.f22462L1iI1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8318lliiI1 = false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f8319 = (ViewPager) getChildAt(0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8315LlIl = getHeight() / 3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.f8317ill.processTouchEvent(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }
}
