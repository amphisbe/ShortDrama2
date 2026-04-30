package p112iilIl;

import android.view.MotionEvent;

/* JADX INFO: renamed from: iilI丨l丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3387il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public float f30300I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public float f30301IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public float f30302ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float f15675IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f15676IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f15677L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f15678iILLL1;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f30303Ilil = -1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f15679lLi1LL = -1;

    /* JADX INFO: renamed from: iilI丨l丨.丨il$IL1Iii */
    public interface IL1Iii {
        boolean IL1Iii(C3387il c3387il);
    }

    /* JADX INFO: renamed from: iilI丨l丨.丨il$ILil */
    public static class ILil implements IL1Iii {
    }

    public final float IL1Iii(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return ILil((float) Math.toDegrees((float) Math.atan2(f2 - f4, f - f3)), (float) Math.toDegrees((float) Math.atan2(f6 - f8, f5 - f7)));
    }

    public float I1I() {
        return this.f15678iILLL1;
    }

    public final float ILil(float f, float f2) {
        float f3 = (f2 % 360.0f) - (f % 360.0f);
        this.f15678iILLL1 = f3;
        if (f3 < -180.0f) {
            this.f15678iILLL1 = f3 + 360.0f;
        } else if (f3 > 180.0f) {
            this.f15678iILLL1 = f3 - 360.0f;
        }
        return this.f15678iILLL1;
    }

    public C3387il(IL1Iii iL1Iii) {
        this.f15677L11I = iL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m10548IL(MotionEvent motionEvent) {
        C3387il c3387il;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            this.f15679lLi1LL = -1;
                        }
                    } else {
                        this.f30301IL1Iii = motionEvent.getX();
                        this.f30302ILil = motionEvent.getY();
                        this.f15679lLi1LL = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                        this.f15678iILLL1 = 0.0f;
                        this.f15676IiL = true;
                    }
                } else if (this.f30303Ilil != -1 && this.f15679lLi1LL != -1 && motionEvent.getPointerCount() > this.f15679lLi1LL) {
                    float x = motionEvent.getX(this.f30303Ilil);
                    float y = motionEvent.getY(this.f30303Ilil);
                    float x2 = motionEvent.getX(this.f15679lLi1LL);
                    float y2 = motionEvent.getY(this.f15679lLi1LL);
                    if (this.f15676IiL) {
                        this.f15678iILLL1 = 0.0f;
                        this.f15676IiL = false;
                        c3387il = this;
                    } else {
                        IL1Iii(this.f30301IL1Iii, this.f30302ILil, this.f30300I1I, this.f15675IL, x2, y2, x, y);
                        c3387il = this;
                    }
                    IL1Iii iL1Iii = c3387il.f15677L11I;
                    if (iL1Iii != null) {
                        iL1Iii.IL1Iii(this);
                    }
                    c3387il.f30301IL1Iii = x2;
                    c3387il.f30302ILil = y2;
                    c3387il.f30300I1I = x;
                    c3387il.f15675IL = y;
                }
            } else {
                this.f30303Ilil = -1;
            }
        } else {
            this.f30300I1I = motionEvent.getX();
            this.f15675IL = motionEvent.getY();
            this.f30303Ilil = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            this.f15678iILLL1 = 0.0f;
            this.f15676IiL = true;
        }
        return true;
    }
}
