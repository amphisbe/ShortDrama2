package p247il;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.L1l;
import iIlLiL.I1I;
import iIlLiL.IL;
import iIlLiL.IL1Iii;
import java.util.Collections;
import p247il.IL1Iii;

/* JADX INFO: renamed from: 丨il.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llL1ii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Matrix f33626I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Matrix f33627IL1Iii = new Matrix();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public IL f33628ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Matrix f33629ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IL1Iii f19847ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final float[] f33630Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Matrix f19848IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IL1Iii f19849IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IL f19850Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f19851L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1Iii f19852iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IL1Iii f19853lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii f19854lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f19855il;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m16412IL() {
        for (int i = 0; i < 9; i++) {
            this.f33630Ilil[i] = 0.0f;
        }
    }

    public boolean I1I(Object obj, I1I i1i) {
        if (obj == L1l.f3603lLi1LL) {
            IL1Iii iL1Iii = this.f19854lLi1LL;
            if (iL1Iii == null) {
                this.f19854lLi1LL = new lIlii(i1i, new PointF());
                return true;
            }
            iL1Iii.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f3596iILLL1) {
            IL1Iii iL1Iii2 = this.f19852iILLL1;
            if (iL1Iii2 == null) {
                this.f19852iILLL1 = new lIlii(i1i, new PointF());
                return true;
            }
            iL1Iii2.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f3588IiL) {
            IL1Iii iL1Iii3 = this.f19852iILLL1;
            if (iL1Iii3 instanceof Lil) {
                ((Lil) iL1Iii3).m16405lIlii(i1i);
                return true;
            }
        }
        if (obj == L1l.f3594L11I) {
            IL1Iii iL1Iii4 = this.f19852iILLL1;
            if (iL1Iii4 instanceof Lil) {
                ((Lil) iL1Iii4).iIi1(i1i);
                return true;
            }
        }
        if (obj == L1l.f24578Lil) {
            IL1Iii iL1Iii5 = this.f19849IiL;
            if (iL1Iii5 == null) {
                this.f19849IiL = new lIlii(i1i, new IL());
                return true;
            }
            iL1Iii5.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f24579LlLI1) {
            IL1Iii iL1Iii6 = this.f19851L11I;
            if (iL1Iii6 == null) {
                this.f19851L11I = new lIlii(i1i, Float.valueOf(0.0f));
                return true;
            }
            iL1Iii6.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f24572I1I) {
            IL1Iii iL1Iii7 = this.f19855il;
            if (iL1Iii7 == null) {
                this.f19855il = new lIlii(i1i, 100);
                return true;
            }
            iL1Iii7.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f24577LL1IL) {
            IL1Iii iL1Iii8 = this.f19853lIiI;
            if (iL1Iii8 == null) {
                this.f19853lIiI = new lIlii(i1i, Float.valueOf(100.0f));
                return true;
            }
            iL1Iii8.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f3590L111) {
            IL1Iii iL1Iii9 = this.f19847ILl;
            if (iL1Iii9 == null) {
                this.f19847ILl = new lIlii(i1i, Float.valueOf(100.0f));
                return true;
            }
            iL1Iii9.m16389ILl(i1i);
            return true;
        }
        if (obj == L1l.f3602llL1ii) {
            if (this.f33628ILL == null) {
                this.f33628ILL = new IL(Collections.singletonList(new IL1Iii(Float.valueOf(0.0f))));
            }
            this.f33628ILL.m16389ILl(i1i);
            return true;
        }
        if (obj != L1l.f3601lIlii) {
            return false;
        }
        if (this.f19850Ll1 == null) {
            this.f19850Ll1 = new IL(Collections.singletonList(new IL1Iii(Float.valueOf(0.0f))));
        }
        this.f19850Ll1.m16389ILl(i1i);
        return true;
    }

    public void IL1Iii(com.airbnb.lottie.model.layer.IL1Iii iL1Iii) {
        iL1Iii.m3713L11I(this.f19855il);
        iL1Iii.m3713L11I(this.f19853lIiI);
        iL1Iii.m3713L11I(this.f19847ILl);
        iL1Iii.m3713L11I(this.f19854lLi1LL);
        iL1Iii.m3713L11I(this.f19852iILLL1);
        iL1Iii.m3713L11I(this.f19849IiL);
        iL1Iii.m3713L11I(this.f19851L11I);
        iL1Iii.m3713L11I(this.f33628ILL);
        iL1Iii.m3713L11I(this.f19850Ll1);
    }

    public void ILil(IL1Iii.ILil iLil) {
        IL1Iii iL1Iii = this.f19855il;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(iLil);
        }
        IL1Iii iL1Iii2 = this.f19853lIiI;
        if (iL1Iii2 != null) {
            iL1Iii2.IL1Iii(iLil);
        }
        IL1Iii iL1Iii3 = this.f19847ILl;
        if (iL1Iii3 != null) {
            iL1Iii3.IL1Iii(iLil);
        }
        IL1Iii iL1Iii4 = this.f19854lLi1LL;
        if (iL1Iii4 != null) {
            iL1Iii4.IL1Iii(iLil);
        }
        IL1Iii iL1Iii5 = this.f19852iILLL1;
        if (iL1Iii5 != null) {
            iL1Iii5.IL1Iii(iLil);
        }
        IL1Iii iL1Iii6 = this.f19849IiL;
        if (iL1Iii6 != null) {
            iL1Iii6.IL1Iii(iLil);
        }
        IL1Iii iL1Iii7 = this.f19851L11I;
        if (iL1Iii7 != null) {
            iL1Iii7.IL1Iii(iLil);
        }
        IL il2 = this.f33628ILL;
        if (il2 != null) {
            il2.IL1Iii(iLil);
        }
        IL il3 = this.f19850Ll1;
        if (il3 != null) {
            il3.IL1Iii(iLil);
        }
    }

    public IL1Iii Ilil() {
        return this.f19847ILl;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IL1Iii m16413IiL() {
        return this.f19855il;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii m16414L11I() {
        return this.f19853lIiI;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Matrix m16415iILLL1(float f) {
        IL1Iii iL1Iii = this.f19852iILLL1;
        PointF pointF = iL1Iii == null ? null : (PointF) iL1Iii.mo16391IiL();
        IL1Iii iL1Iii2 = this.f19849IiL;
        IL il2 = iL1Iii2 == null ? null : (IL) iL1Iii2.mo16391IiL();
        this.f33627IL1Iii.reset();
        if (pointF != null) {
            this.f33627IL1Iii.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (il2 != null) {
            double d = f;
            this.f33627IL1Iii.preScale((float) Math.pow(il2.ILil(), d), (float) Math.pow(il2.I1I(), d));
        }
        IL1Iii iL1Iii3 = this.f19851L11I;
        if (iL1Iii3 != null) {
            float fFloatValue = ((Float) iL1Iii3.mo16391IiL()).floatValue();
            IL1Iii iL1Iii4 = this.f19854lLi1LL;
            PointF pointF2 = iL1Iii4 != null ? (PointF) iL1Iii4.mo16391IiL() : null;
            this.f33627IL1Iii.preRotate(fFloatValue * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.f33627IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Matrix m16416lLi1LL() {
        PointF pointF;
        this.f33627IL1Iii.reset();
        IL1Iii iL1Iii = this.f19852iILLL1;
        if (iL1Iii != null && (pointF = (PointF) iL1Iii.mo16391IiL()) != null) {
            float f = pointF.x;
            if (f != 0.0f || pointF.y != 0.0f) {
                this.f33627IL1Iii.preTranslate(f, pointF.y);
            }
        }
        IL1Iii iL1Iii2 = this.f19851L11I;
        if (iL1Iii2 != null) {
            float fFloatValue = iL1Iii2 instanceof lIlii ? ((Float) iL1Iii2.mo16391IiL()).floatValue() : ((IL) iL1Iii2).LlLI1();
            if (fFloatValue != 0.0f) {
                this.f33627IL1Iii.preRotate(fFloatValue);
            }
        }
        if (this.f33628ILL != null) {
            float fCos = this.f19850Ll1 == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.LlLI1()) + 90.0f));
            float fSin = this.f19850Ll1 == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.LlLI1()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.LlLI1()));
            m16412IL();
            float[] fArr = this.f33630Ilil;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f33629ILil.setValues(fArr);
            m16412IL();
            float[] fArr2 = this.f33630Ilil;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f33626I1I.setValues(fArr2);
            m16412IL();
            float[] fArr3 = this.f33630Ilil;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f19848IL.setValues(fArr3);
            this.f33626I1I.preConcat(this.f33629ILil);
            this.f19848IL.preConcat(this.f33626I1I);
            this.f33627IL1Iii.preConcat(this.f19848IL);
        }
        IL1Iii iL1Iii3 = this.f19849IiL;
        if (iL1Iii3 != null) {
            IL il2 = (IL) iL1Iii3.mo16391IiL();
            if (il2.ILil() != 1.0f || il2.I1I() != 1.0f) {
                this.f33627IL1Iii.preScale(il2.ILil(), il2.I1I());
            }
        }
        IL1Iii iL1Iii4 = this.f19854lLi1LL;
        if (iL1Iii4 != null) {
            PointF pointF2 = (PointF) iL1Iii4.mo16391IiL();
            float f3 = pointF2.x;
            if (f3 != 0.0f || pointF2.y != 0.0f) {
                this.f33627IL1Iii.preTranslate(-f3, -pointF2.y);
            }
        }
        return this.f33627IL1Iii;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m16417il(float f) {
        IL1Iii iL1Iii = this.f19855il;
        if (iL1Iii != null) {
            iL1Iii.mo16395lIiI(f);
        }
        IL1Iii iL1Iii2 = this.f19853lIiI;
        if (iL1Iii2 != null) {
            iL1Iii2.mo16395lIiI(f);
        }
        IL1Iii iL1Iii3 = this.f19847ILl;
        if (iL1Iii3 != null) {
            iL1Iii3.mo16395lIiI(f);
        }
        IL1Iii iL1Iii4 = this.f19854lLi1LL;
        if (iL1Iii4 != null) {
            iL1Iii4.mo16395lIiI(f);
        }
        IL1Iii iL1Iii5 = this.f19852iILLL1;
        if (iL1Iii5 != null) {
            iL1Iii5.mo16395lIiI(f);
        }
        IL1Iii iL1Iii6 = this.f19849IiL;
        if (iL1Iii6 != null) {
            iL1Iii6.mo16395lIiI(f);
        }
        IL1Iii iL1Iii7 = this.f19851L11I;
        if (iL1Iii7 != null) {
            iL1Iii7.mo16395lIiI(f);
        }
        IL il2 = this.f33628ILL;
        if (il2 != null) {
            il2.mo16395lIiI(f);
        }
        IL il3 = this.f19850Ll1;
        if (il3 != null) {
            il3.mo16395lIiI(f);
        }
    }

    public llL1ii(p152lIiI.llL1ii lll1ii) {
        IL1Iii IL1Iii2;
        IL1Iii IL1Iii3;
        IL1Iii IL1Iii4;
        IL1Iii IL1Iii5;
        IL il2;
        IL il3;
        if (lll1ii.I1I() == null) {
            IL1Iii2 = null;
        } else {
            IL1Iii2 = lll1ii.I1I().IL1Iii();
        }
        this.f19854lLi1LL = IL1Iii2;
        if (lll1ii.m12909lLi1LL() == null) {
            IL1Iii3 = null;
        } else {
            IL1Iii3 = lll1ii.m12909lLi1LL().IL1Iii();
        }
        this.f19852iILLL1 = IL1Iii3;
        if (lll1ii.m12906IiL() == null) {
            IL1Iii4 = null;
        } else {
            IL1Iii4 = lll1ii.m12906IiL().IL1Iii();
        }
        this.f19849IiL = IL1Iii4;
        if (lll1ii.m12908iILLL1() == null) {
            IL1Iii5 = null;
        } else {
            IL1Iii5 = lll1ii.m12908iILLL1().IL1Iii();
        }
        this.f19851L11I = IL1Iii5;
        if (lll1ii.m12907L11I() == null) {
            il2 = null;
        } else {
            il2 = (IL) lll1ii.m12907L11I().IL1Iii();
        }
        this.f33628ILL = il2;
        if (il2 != null) {
            this.f33629ILil = new Matrix();
            this.f33626I1I = new Matrix();
            this.f19848IL = new Matrix();
            this.f33630Ilil = new float[9];
        } else {
            this.f33629ILil = null;
            this.f33626I1I = null;
            this.f19848IL = null;
            this.f33630Ilil = null;
        }
        if (lll1ii.m12910il() == null) {
            il3 = null;
        } else {
            il3 = (IL) lll1ii.m12910il().IL1Iii();
        }
        this.f19850Ll1 = il3;
        if (lll1ii.Ilil() != null) {
            this.f19855il = lll1ii.Ilil().IL1Iii();
        }
        if (lll1ii.ILL() != null) {
            this.f19853lIiI = lll1ii.ILL().IL1Iii();
        } else {
            this.f19853lIiI = null;
        }
        if (lll1ii.m12905IL() != null) {
            this.f19847ILl = lll1ii.m12905IL().IL1Iii();
        } else {
            this.f19847ILl = null;
        }
    }
}
