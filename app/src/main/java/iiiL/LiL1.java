package iiiL;

import iiiL.ILLIi;
import java.util.Enumeration;
import p172ll1lLI.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class LiL1 extends IiL {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public double f15583I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f30220LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f15584iI1iI;

    public LiL1(int i) {
        this(i, 0);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public abstract IiL mo10381L111(int i, int i2);

    @Override // p172ll1lLI.IiL
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void mo10385lIiI(IiL.IL1Iii iL1Iii, boolean z) {
        m10389(iL1Iii, z, true);
    }

    public abstract boolean llliI(IiL.IL1Iii iL1Iii);

    public LiL1(int i, int i2) {
        super(i);
        this.f15584iI1iI = true;
        this.f15583I1L11L = 0.333d;
        this.f30220LLL = i2;
    }

    @Override // p172ll1lLI.IiL
    /* JADX INFO: renamed from: I11L, reason: merged with bridge method [inline-methods] */
    public LiL1 clone() {
        LiL1 liL1 = (LiL1) mo10381L111(this.f17448, this.f30220LLL);
        for (IiL.IL1Iii iL1Iii = this.f17447lliiI1; iL1Iii != null; iL1Iii = iL1Iii.f31623Ilil) {
            liL1.m13626L11I(iL1Iii.f31621IL1Iii, iL1Iii.f31622ILil, iL1Iii.f17449IL);
        }
        return liL1;
    }

    @Override // p172ll1lLI.IiL
    public double I1I() {
        return (((double) (this.f17446ill + this.f30220LLL)) * 100.0d) / ((double) this.f17448);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m10383LlLLL(int i) {
        int i2;
        int i3 = this.f17448;
        if (this.f30220LLL == 0 && this.f17446ill + i <= i3) {
            return true;
        }
        int i4 = (int) ((1.0d - this.f15583I1L11L) * ((double) i3));
        if (i4 <= i) {
            i4 = i;
        }
        IiL.IL1Iii iL1Iii = this.f17447lliiI1;
        try {
            this.f15584iI1iI = false;
            while (true) {
                i2 = this.f17446ill;
                if (i2 + i4 <= i3 || iL1Iii == null) {
                    break;
                }
                m10389(iL1Iii, false, false);
                iL1Iii = iL1Iii.f31623Ilil;
            }
            this.f15584iI1iI = true;
            if (i2 + i <= i3) {
                this.f30220LLL = 0;
                return true;
            }
            this.f30220LLL = (i2 + i) - i3;
            return false;
        } catch (Throwable th) {
            this.f15584iI1iI = true;
            throw th;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public Object m10384l1IIi1(Object obj, Object obj2) {
        if (this.f30220LLL > 0) {
            m10386iILLl();
        }
        int iM13627llL1ii = m13627llL1ii(obj2);
        IiL.IL1Iii iL1Iii = (IiL.IL1Iii) this.f17445LlIl.get(obj);
        if (iL1Iii != null) {
            int i = (this.f17446ill - iL1Iii.f17449IL) + iM13627llL1ii;
            if (i <= this.f17448) {
                mo10387lL(iL1Iii);
                iL1Iii.f31622ILil = obj2;
                iL1Iii.f17449IL = iM13627llL1ii;
                this.f17446ill = i;
                this.f30220LLL = 0;
                return obj2;
            }
            m10389(iL1Iii, false, false);
        }
        m10383LlLLL(iM13627llL1ii);
        m13626L11I(obj, obj2, iM13627llL1ii);
        return obj2;
    }

    @Override // p172ll1lLI.IiL
    public String toString() {
        return String.valueOf(I11li1("OverflowingLRUCache ")) + iIi1();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m10386iILLl() {
        if (this.f30220LLL > 0) {
            return m10383LlLLL(0);
        }
        return true;
    }

    @Override // p172ll1lLI.IiL
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void mo10387lL(IiL.IL1Iii iL1Iii) {
        if (this.f15584iI1iI) {
            int i = this.f17444L11;
            this.f17444L11 = i + 1;
            iL1Iii.f31620I1I = i;
            if (this.f17443IIiI != iL1Iii) {
                mo10385lIiI(iL1Iii, true);
                m13629il(iL1Iii, true);
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Enumeration m10388l() {
        IiL.IL1Iii iL1Iii = this.f17443IIiI;
        if (iL1Iii == null) {
            return new ILLIi(null);
        }
        ILLIi.IL1Iii iL1Iii2 = new ILLIi.IL1Iii(iL1Iii.f31622ILil);
        IiL.IL1Iii iL1Iii3 = this.f17443IIiI.f17450lLi1LL;
        ILLIi.IL1Iii iL1Iii4 = iL1Iii2;
        while (iL1Iii3 != null) {
            ILLIi.IL1Iii iL1Iii5 = new ILLIi.IL1Iii(iL1Iii3.f31622ILil);
            iL1Iii4.f30205ILil = iL1Iii5;
            iL1Iii3 = iL1Iii3.f17450lLi1LL;
            iL1Iii4 = iL1Iii5;
        }
        return new ILLIi(iL1Iii2);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m10389(IiL.IL1Iii iL1Iii, boolean z, boolean z2) {
        if (!z) {
            if (z2) {
                this.f17445LlIl.remove(iL1Iii.f31621IL1Iii);
                this.f17446ill -= iL1Iii.f17449IL;
            } else {
                if (!llliI(iL1Iii) || this.f17445LlIl.get(iL1Iii.f31621IL1Iii) == null) {
                    return;
                }
                this.f17445LlIl.remove(iL1Iii.f31621IL1Iii);
                this.f17446ill -= iL1Iii.f17449IL;
            }
        }
        IiL.IL1Iii iL1Iii2 = iL1Iii.f31623Ilil;
        IiL.IL1Iii iL1Iii3 = iL1Iii.f17450lLi1LL;
        if (iL1Iii2 == null) {
            this.f17443IIiI = iL1Iii3;
        } else {
            iL1Iii2.f17450lLi1LL = iL1Iii3;
        }
        if (iL1Iii3 == null) {
            this.f17447lliiI1 = iL1Iii2;
        } else {
            iL1Iii3.f31623Ilil = iL1Iii2;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public Object m10382L1l(Object obj) {
        return Lil(obj);
    }
}
