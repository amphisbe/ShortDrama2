package p262lILiL;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ScaleGestureDetector f33942I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f33943IL1Iii = -1;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33944ILil = 0;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f33945Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public VelocityTracker f20295IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final float f20296IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final float f20297L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f20298iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f20299lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I1I f20300il;

    public class IL1Iii implements ScaleGestureDetector.OnScaleGestureListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public float f33947IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public float f33948ILil = 0.0f;

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }

        public IL1Iii() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
                if (scaleFactor >= 0.0f) {
                    ILil.this.f20300il.mo16956IL(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), scaleGestureDetector.getFocusX() - this.f33947IL1Iii, scaleGestureDetector.getFocusY() - this.f33948ILil);
                    this.f33947IL1Iii = scaleGestureDetector.getFocusX();
                    this.f33948ILil = scaleGestureDetector.getFocusY();
                    return true;
                }
                return true;
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            this.f33947IL1Iii = scaleGestureDetector.getFocusX();
            this.f33948ILil = scaleGestureDetector.getFocusY();
            return true;
        }
    }

    public final float I1I(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f33944ILil);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public final float ILil(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f33944ILil);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public boolean Ilil() {
        return this.f33942I1I.isInProgress();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m16957IL() {
        return this.f33945Ilil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m16959lLi1LL(MotionEvent motionEvent) {
        try {
            this.f33942I1I.onTouchEvent(motionEvent);
            return m16958iILLL1(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public ILil(Context context, I1I i1i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f20297L11I = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f20296IiL = viewConfiguration.getScaledTouchSlop();
        this.f20300il = i1i;
        this.f33942I1I = new ScaleGestureDetector(context, new IL1Iii());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m16958iILLL1(MotionEvent motionEvent) {
        boolean z;
        int i;
        int action = motionEvent.getAction() & 255;
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 6) {
                            int iILil = lIiI.ILil(motionEvent.getAction());
                            if (motionEvent.getPointerId(iILil) == this.f33943IL1Iii) {
                                if (iILil == 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                this.f33943IL1Iii = motionEvent.getPointerId(i);
                                this.f20299lLi1LL = motionEvent.getX(i);
                                this.f20298iILLL1 = motionEvent.getY(i);
                            }
                        }
                    } else {
                        this.f33943IL1Iii = -1;
                        VelocityTracker velocityTracker = this.f20295IL;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f20295IL = null;
                        }
                    }
                } else {
                    float fILil = ILil(motionEvent);
                    float fI1I = I1I(motionEvent);
                    float f = fILil - this.f20299lLi1LL;
                    float f2 = fI1I - this.f20298iILLL1;
                    if (!this.f33945Ilil) {
                        if (Math.sqrt((f * f) + (f2 * f2)) >= this.f20296IiL) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.f33945Ilil = z;
                    }
                    if (this.f33945Ilil) {
                        this.f20300il.ILil(f, f2);
                        this.f20299lLi1LL = fILil;
                        this.f20298iILLL1 = fI1I;
                        VelocityTracker velocityTracker2 = this.f20295IL;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                this.f33943IL1Iii = -1;
                if (this.f33945Ilil && this.f20295IL != null) {
                    this.f20299lLi1LL = ILil(motionEvent);
                    this.f20298iILLL1 = I1I(motionEvent);
                    this.f20295IL.addMovement(motionEvent);
                    this.f20295IL.computeCurrentVelocity(1000);
                    float xVelocity = this.f20295IL.getXVelocity();
                    float yVelocity = this.f20295IL.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f20297L11I) {
                        this.f20300il.IL1Iii(this.f20299lLi1LL, this.f20298iILLL1, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = this.f20295IL;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f20295IL = null;
                }
            }
        } else {
            this.f33943IL1Iii = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f20295IL = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f20299lLi1LL = ILil(motionEvent);
            this.f20298iILLL1 = I1I(motionEvent);
            this.f33945Ilil = false;
        }
        int i3 = this.f33943IL1Iii;
        if (i3 != -1) {
            i2 = i3;
        }
        this.f33944ILil = motionEvent.findPointerIndex(i2);
        return true;
    }
}
