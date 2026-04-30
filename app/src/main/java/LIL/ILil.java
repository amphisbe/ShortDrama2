package LIL;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ScaleGestureDetector f22454I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f22455IL1Iii = -1;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f22456ILil = 0;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f22457Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public VelocityTracker f1327IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final float f1328IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final float f1329L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f1330iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f1331lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I1I f1332il;

    public class IL1Iii implements ScaleGestureDetector.OnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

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
                    ILil.this.f1332il.I1I(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    return true;
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1986lLi1LL(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f22454I1I.onTouchEvent(motionEvent);
            }
            return m1985iILLL1(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public final float I1I(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f22456ILil);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public final float ILil(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f22456ILil);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public boolean Ilil() {
        return this.f22454I1I.isInProgress();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m1984IL() {
        return this.f22457Ilil;
    }

    public ILil(Context context, I1I i1i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1329L11I = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1328IiL = viewConfiguration.getScaledTouchSlop();
        this.f1332il = i1i;
        this.f22454I1I = new ScaleGestureDetector(context, new IL1Iii());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m1985iILLL1(MotionEvent motionEvent) {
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
                            if (motionEvent.getPointerId(iILil) == this.f22455IL1Iii) {
                                if (iILil == 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                this.f22455IL1Iii = motionEvent.getPointerId(i);
                                this.f1331lLi1LL = motionEvent.getX(i);
                                this.f1330iILLL1 = motionEvent.getY(i);
                            }
                        }
                    } else {
                        this.f22455IL1Iii = -1;
                        VelocityTracker velocityTracker = this.f1327IL;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f1327IL = null;
                        }
                    }
                } else {
                    float fILil = ILil(motionEvent);
                    float fI1I = I1I(motionEvent);
                    float f = fILil - this.f1331lLi1LL;
                    float f2 = fI1I - this.f1330iILLL1;
                    if (!this.f22457Ilil) {
                        if (Math.sqrt((f * f) + (f2 * f2)) >= this.f1328IiL) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.f22457Ilil = z;
                    }
                    if (this.f22457Ilil) {
                        this.f1332il.ILil(f, f2);
                        this.f1331lLi1LL = fILil;
                        this.f1330iILLL1 = fI1I;
                        VelocityTracker velocityTracker2 = this.f1327IL;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                this.f22455IL1Iii = -1;
                if (this.f22457Ilil && this.f1327IL != null) {
                    this.f1331lLi1LL = ILil(motionEvent);
                    this.f1330iILLL1 = I1I(motionEvent);
                    this.f1327IL.addMovement(motionEvent);
                    this.f1327IL.computeCurrentVelocity(1000);
                    float xVelocity = this.f1327IL.getXVelocity();
                    float yVelocity = this.f1327IL.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f1329L11I) {
                        this.f1332il.IL1Iii(this.f1331lLi1LL, this.f1330iILLL1, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = this.f1327IL;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f1327IL = null;
                }
            }
        } else {
            this.f22455IL1Iii = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f1327IL = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f1331lLi1LL = ILil(motionEvent);
            this.f1330iILLL1 = I1I(motionEvent);
            this.f22457Ilil = false;
        }
        int i3 = this.f22455IL1Iii;
        if (i3 != -1) {
            i2 = i3;
        }
        this.f22456ILil = motionEvent.findPointerIndex(i2);
        return true;
    }
}
