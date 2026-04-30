package i11lLl;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f29831I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public SparseBooleanArray f29832IL1Iii = new SparseBooleanArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public SparseArray f29833ILil = new SparseArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f29834Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f15133IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f15134IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f15135L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15136iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f15137lLi1LL;

    public interface IL1Iii {
        void I1I(int i, int i2);

        void IL1Iii(int i, int i2, float f, boolean z);

        void ILil(int i, int i2);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        void mo9982IL(int i, int i2, float f, boolean z);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m9978L11I(int i, float f, int i2) {
        boolean z;
        float f2 = i + f;
        float f3 = this.f15137lLi1LL;
        boolean z2 = f3 <= f2;
        if (this.f15136iILLL1 == 0) {
            for (int i3 = 0; i3 < this.f29831I1I; i3++) {
                if (i3 != this.f15133IL) {
                    if (!this.f29832IL1Iii.get(i3)) {
                        IL1Iii(i3);
                    }
                    if (((Float) this.f29833ILil.get(i3, Float.valueOf(0.0f))).floatValue() != 1.0f) {
                        I1I(i3, 1.0f, false, true);
                    }
                }
            }
            ILil(this.f15133IL, 1.0f, false, true);
            m9975IL(this.f15133IL);
        } else {
            if (f2 == f3) {
                return;
            }
            int i4 = i + 1;
            if (f == 0.0f && z2) {
                i4 = i - 1;
                z = false;
            } else {
                z = true;
            }
            for (int i5 = 0; i5 < this.f29831I1I; i5++) {
                if (i5 != i && i5 != i4 && ((Float) this.f29833ILil.get(i5, Float.valueOf(0.0f))).floatValue() != 1.0f) {
                    I1I(i5, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f4 = 1.0f - f;
                I1I(i4, f4, true, false);
                ILil(i, f4, true, false);
            } else if (z2) {
                I1I(i, f, true, false);
                ILil(i4, f, true, false);
            } else {
                float f5 = 1.0f - f;
                I1I(i4, f5, false, false);
                ILil(i, f5, false, false);
            }
        }
        this.f15137lLi1LL = f2;
    }

    public final void I1I(int i, float f, boolean z, boolean z2) {
        if (!this.f15134IiL && i != this.f29834Ilil && this.f15136iILLL1 != 1) {
            int i2 = this.f15133IL;
            if (((i != i2 - 1 && i != i2 + 1) || ((Float) this.f29833ILil.get(i, Float.valueOf(0.0f))).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        IL1Iii iL1Iii = this.f15135L11I;
        if (iL1Iii != null) {
            iL1Iii.mo9982IL(i, this.f29831I1I, f, z);
        }
        this.f29833ILil.put(i, Float.valueOf(f));
    }

    public final void IL1Iii(int i) {
        IL1Iii iL1Iii = this.f15135L11I;
        if (iL1Iii != null) {
            iL1Iii.ILil(i, this.f29831I1I);
        }
        this.f29832IL1Iii.put(i, true);
    }

    public void ILL(boolean z) {
        this.f15134IiL = z;
    }

    public final void ILil(int i, float f, boolean z, boolean z2) {
        if (this.f15134IiL || i == this.f15133IL || this.f15136iILLL1 == 1 || z2) {
            IL1Iii iL1Iii = this.f15135L11I;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii(i, this.f29831I1I, f, z);
            }
            this.f29833ILil.put(i, Float.valueOf(1.0f - f));
        }
    }

    public int Ilil() {
        return this.f15133IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m9975IL(int i) {
        IL1Iii iL1Iii = this.f15135L11I;
        if (iL1Iii != null) {
            iL1Iii.I1I(i, this.f29831I1I);
        }
        this.f29832IL1Iii.put(i, false);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m9976IiL(int i) {
        this.f15136iILLL1 = i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m9977Ll1(int i) {
        this.f29831I1I = i;
        this.f29832IL1Iii.clear();
        this.f29833ILil.clear();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m9979iILLL1() {
        return this.f29831I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m9980lLi1LL() {
        return this.f15136iILLL1;
    }

    public void setNavigatorScrollListener(IL1Iii iL1Iii) {
        this.f15135L11I = iL1Iii;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m9981il(int i) {
        this.f29834Ilil = this.f15133IL;
        this.f15133IL = i;
        m9975IL(i);
        for (int i2 = 0; i2 < this.f29831I1I; i2++) {
            if (i2 != this.f15133IL && !this.f29832IL1Iii.get(i2)) {
                IL1Iii(i2);
            }
        }
    }
}
