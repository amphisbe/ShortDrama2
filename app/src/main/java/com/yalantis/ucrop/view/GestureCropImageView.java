package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import p112iilIl.C3387il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class GestureCropImageView extends CropImageView {

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public C3387il f29403LI11;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public float f29404LL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public GestureDetector f29405LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public float f29406Liil1L1l;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public ScaleGestureDetector f14378iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public boolean f14379iI1LI;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean f14380i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public int f14381iILiiLl;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public boolean f143821;

    public class I1I extends C3387il.ILil {
        public I1I() {
        }

        @Override // p112iilIl.C3387il.IL1Iii
        public boolean IL1Iii(C3387il c3387il) {
            GestureCropImageView.this.m9277lLi1LL(c3387il.I1I(), GestureCropImageView.this.f29406Liil1L1l, GestureCropImageView.this.f29404LL);
            return true;
        }
    }

    public class ILil extends GestureDetector.SimpleOnGestureListener {
        public ILil() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.m92601(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.m9273IiL(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.GestureCropImageView$I丨L, reason: invalid class name */
    public class IL extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public IL() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo9254iILLL1(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f29406Liil1L1l, GestureCropImageView.this.f29404LL);
            return true;
        }
    }

    public GestureCropImageView(Context context) {
        super(context);
        this.f14380i1I1I1l = true;
        this.f14379iI1LI = true;
        this.f143821 = true;
        this.f14381iILiiLl = 5;
    }

    public int getDoubleTapScaleSteps() {
        return this.f14381iILiiLl;
    }

    public final void llI() {
        this.f29405LiL1 = new GestureDetector(getContext(), new ILil(), null, true);
        this.f14378iIl1il = new ScaleGestureDetector(getContext(), new IL());
        this.f29403LI11 = new C3387il(new I1I());
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f14381iILiiLl = i;
    }

    public void setGestureEnabled(boolean z) {
        this.f143821 = z;
    }

    public void setRotateEnabled(boolean z) {
        this.f14380i1I1I1l = z;
    }

    public void setScaleEnabled(boolean z) {
        this.f14379iI1LI = z;
    }

    public float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f14381iILiiLl));
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void init() {
        super.init();
        llI();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            m9256lIlii();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f29406Liil1L1l = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f29404LL = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        if (this.f143821) {
            this.f29405LiL1.onTouchEvent(motionEvent);
        }
        if (this.f14379iI1LI) {
            this.f14378iIl1il.onTouchEvent(motionEvent);
        }
        if (this.f14380i1I1I1l) {
            this.f29403LI11.m10548IL(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            llliI();
        }
        return true;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14380i1I1I1l = true;
        this.f14379iI1LI = true;
        this.f143821 = true;
        this.f14381iILiiLl = 5;
    }
}
