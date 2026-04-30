package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.lxj.xpopup.enums.DragOrientation;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class PositionPopupContainer extends FrameLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f8337I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f8338IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f8339ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f8340L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f27765LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public ILil f8341LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f8342iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ViewDragHelper f8343ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public DragOrientation f8344lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ViewDragHelper.Callback f8345li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f8346;

    public class IL1Iii extends ViewDragHelper.Callback {
        public IL1Iii() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            DragOrientation dragOrientation = PositionPopupContainer.this.f8344lliiI1;
            if (dragOrientation == DragOrientation.DragToLeft) {
                if (i2 >= 0) {
                    return 0;
                }
            } else if (dragOrientation != DragOrientation.DragToRight || i2 <= 0) {
                return 0;
            }
            return i;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            DragOrientation dragOrientation = PositionPopupContainer.this.f8344lliiI1;
            if (dragOrientation == DragOrientation.DragToUp) {
                if (i2 >= 0) {
                    return 0;
                }
            } else if (dragOrientation != DragOrientation.DragToBottom || i2 <= 0) {
                return 0;
            }
            return i;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            DragOrientation dragOrientation = PositionPopupContainer.this.f8344lliiI1;
            return (dragOrientation == DragOrientation.DragToLeft || dragOrientation == DragOrientation.DragToRight) ? 1 : 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            DragOrientation dragOrientation = PositionPopupContainer.this.f8344lliiI1;
            return (dragOrientation == DragOrientation.DragToUp || dragOrientation == DragOrientation.DragToBottom) ? 1 : 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            PositionPopupContainer positionPopupContainer = PositionPopupContainer.this;
            return view == positionPopupContainer.f8346 && positionPopupContainer.f8338IIiI;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            super.onViewPositionChanged(view, i, i2, i3, i4);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            float measuredWidth = view.getMeasuredWidth() * PositionPopupContainer.this.f8340L11;
            float measuredHeight = view.getMeasuredHeight();
            PositionPopupContainer positionPopupContainer = PositionPopupContainer.this;
            float f3 = measuredHeight * positionPopupContainer.f8340L11;
            if ((positionPopupContainer.f8344lliiI1 == DragOrientation.DragToLeft && view.getLeft() < (-measuredWidth)) || ((PositionPopupContainer.this.f8344lliiI1 == DragOrientation.DragToRight && view.getRight() > view.getMeasuredWidth() + measuredWidth) || ((PositionPopupContainer.this.f8344lliiI1 == DragOrientation.DragToUp && view.getTop() < (-f3)) || (PositionPopupContainer.this.f8344lliiI1 == DragOrientation.DragToBottom && view.getBottom() > view.getMeasuredHeight() + f3)))) {
                PositionPopupContainer.this.f8341LlIl.onDismiss();
            } else {
                PositionPopupContainer.this.f8343ill.smoothSlideViewTo(view, 0, 0);
                ViewCompat.postInvalidateOnAnimation(PositionPopupContainer.this);
            }
        }
    }

    public interface ILil {
        void onDismiss();
    }

    public PositionPopupContainer(@NonNull Context context) {
        this(context, null);
    }

    public PositionPopupContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void I1I() {
        this.f8343ill = ViewDragHelper.create(this, this.f8345li11);
        this.f27765LLL = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f8338IIiI) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.f8343ill.shouldInterceptTouchEvent(motionEvent);
        return this.f8343ill.shouldInterceptTouchEvent(motionEvent) || this.f8339ILLIi;
    }

    public void setOnPositionDragChangeListener(ILil iLil) {
        this.f8341LlIl = iLil;
    }

    public PositionPopupContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8340L11 = 0.2f;
        this.f8338IIiI = false;
        this.f8344lliiI1 = DragOrientation.DragToUp;
        this.f8339ILLIi = false;
        this.f8345li11 = new IL1Iii();
        I1I();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f8343ill.continueSettling(false)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x000c, B:15:0x001b, B:19:0x0043, B:20:0x0052, B:21:0x0058), top: B:28:0x000c }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r10.getPointerCount()
            r1 = 1
            if (r0 > r1) goto L69
            boolean r0 = r9.f8338IIiI
            if (r0 != 0) goto Lc
            goto L69
        Lc:
            int r0 = r10.getAction()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L58
            if (r0 == r1) goto L52
            r2 = 2
            if (r0 == r2) goto L1b
            r1 = 3
            if (r0 == r1) goto L52
            goto L64
        L1b:
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            float r2 = r9.f8342iI1iI     // Catch: java.lang.Exception -> L64
            float r0 = r0 - r2
            float r2 = r10.getY()     // Catch: java.lang.Exception -> L64
            float r3 = r9.f8337I1L11L     // Catch: java.lang.Exception -> L64
            float r2 = r2 - r3
            double r3 = (double) r0     // Catch: java.lang.Exception -> L64
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)     // Catch: java.lang.Exception -> L64
            double r7 = (double) r2     // Catch: java.lang.Exception -> L64
            double r5 = java.lang.Math.pow(r7, r5)     // Catch: java.lang.Exception -> L64
            double r3 = r3 + r5
            double r2 = java.lang.Math.sqrt(r3)     // Catch: java.lang.Exception -> L64
            int r0 = r9.f27765LLL     // Catch: java.lang.Exception -> L64
            double r4 = (double) r0     // Catch: java.lang.Exception -> L64
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L42
            goto L43
        L42:
            r1 = 0
        L43:
            r9.f8339ILLIi = r1     // Catch: java.lang.Exception -> L64
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            r9.f8342iI1iI = r0     // Catch: java.lang.Exception -> L64
            float r0 = r10.getY()     // Catch: java.lang.Exception -> L64
            r9.f8337I1L11L = r0     // Catch: java.lang.Exception -> L64
            goto L64
        L52:
            r0 = 0
            r9.f8342iI1iI = r0     // Catch: java.lang.Exception -> L64
            r9.f8337I1L11L = r0     // Catch: java.lang.Exception -> L64
            goto L64
        L58:
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            r9.f8342iI1iI = r0     // Catch: java.lang.Exception -> L64
            float r0 = r10.getY()     // Catch: java.lang.Exception -> L64
            r9.f8337I1L11L = r0     // Catch: java.lang.Exception -> L64
        L64:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        L69:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PositionPopupContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8346 = getChildAt(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() <= 1 && this.f8338IIiI) {
            try {
                this.f8343ill.processTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
            return true;
        }
        return false;
    }
}
