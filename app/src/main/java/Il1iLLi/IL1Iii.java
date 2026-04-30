package Il1iLLi;

import kotlin.text.Typography;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii extends C1192l1L {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f366lLi1LL;

    public final boolean LL1IL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILil[] iLilArr) {
        return m541lIII(lil, null, null, iLilArr);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final boolean m539LlLLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        return m541lIII(lil, lil2, null, null);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final boolean m541lIII(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, ILil[] iLilArr) {
        if (lil != null && lil.m14866i11i()) {
            return true;
        }
        if (lil2 != null && lil2.m14866i11i()) {
            return true;
        }
        int length = iLilArr == null ? 0 : iLilArr.length;
        for (int i = 0; i < length; i++) {
            if (iLilArr[i] != null) {
                return true;
            }
        }
        int length2 = lilArr == null ? 0 : lilArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            if (lilArr[i2].m14866i11i()) {
                return true;
            }
        }
        return false;
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean mo546lL() {
        return true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static ILil[] m536l(ILil[][] iLilArr) {
        if (iLilArr == null || iLilArr.length == 0) {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
        }
        int length = iLilArr.length;
        int length2 = length;
        for (int i = 0; i < length; i++) {
            ILil[] iLilArr2 = iLilArr[i];
            length2 += iLilArr2 == null ? 0 : iLilArr2.length;
        }
        if (length2 == 0) {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
        }
        ILil[] iLilArr3 = new ILil[length2];
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            ILil[] iLilArr4 = iLilArr[i2];
            int length3 = iLilArr4 == null ? 0 : iLilArr4.length;
            if (length3 > 0) {
                System.arraycopy(iLilArr4, 0, iLilArr3, i3, length3);
                i3 += length3;
            }
            iLilArr3[i3] = null;
            i2++;
            i3++;
        }
        if (i3 == length2) {
            return iLilArr3;
        }
        throw new IllegalStateException();
    }

    @Override // Il1iLLi.C1192l1L
    public IliLL1i I11li1(AbstractC3741ILl abstractC3741ILl, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i2, ILil[] iLilArr) {
        int i3;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2;
        int i4;
        IL1Iii iL1Iii;
        if (abstractC3741ILl == null) {
            abstractC3741ILl = AbstractC3741ILl.f18394I;
        }
        AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILl;
        if (abstractC3741ILl2.m14866i11i()) {
            throw new IllegalStateException();
        }
        int i5 = 0;
        boolean z = (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) || ((lil instanceof lIiI) && !(lil instanceof iil1));
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM953Ll1 = m953Ll1(z ? lil : abstractC3741ILl2);
        int length = lilArrM953Ll1.length;
        IliLL1i iliLL1iIIlLiL = null;
        while (i5 < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = lilArrM953Ll1[i5];
            if (lil3 == null) {
                break;
            }
            int i6 = i2;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = lil;
            int i7 = i;
            if (lil3.mo574LllI11() && lil3.llliI() == abstractC3741ILl2 && lil3.mo588IlL1ll1() == i7 && lil3.mo585lIII() == i6 && lil3.mo576LlLLL() == lil4 && LlIII.llI.m2505IiL(lil3.mo596l(), lilArr3)) {
                if (LlIII.llI.m2505IiL(lil3.m14856iILilI(), iLilArr)) {
                    return (IliLL1i) lil3;
                }
                if (!lil3.m14866i11i()) {
                    iliLL1iIIlLiL = (IliLL1i) lil3;
                }
            }
            i5++;
            i = i7;
            lil = lil4;
            lilArr = lilArr3;
            i2 = i6;
        }
        if (iliLL1iIIlLiL == null) {
            i3 = i;
            lil2 = lil;
            lilArr2 = lilArr;
            i4 = i2;
            iliLL1iIIlLiL = super.iIlLiL(abstractC3741ILl2, i3, lil2, lilArr2, i4);
            iL1Iii = this;
        } else {
            i3 = i;
            lil2 = lil;
            lilArr2 = lilArr;
            i4 = i2;
            iL1Iii = this;
        }
        IliLL1i iliLL1i = iliLL1iIIlLiL;
        if (!m541lIII(abstractC3741ILl2, lil2, lilArr2, iLilArr)) {
            return iliLL1i;
        }
        IliLL1i iliLL1i2 = new IliLL1i(abstractC3741ILl2, i3, lil2, lilArr2, i4, iL1Iii.f21710Ilil);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil5 = lil2;
        iliLL1i2.f18423lilIL = iliLL1i.f18423lilIL;
        iliLL1i2.mo587IiIi(iLilArr, iL1Iii.f366lLi1LL);
        if (!z) {
            lil5 = abstractC3741ILl2;
        }
        return (IliLL1i) ILil(lil5, iliLL1i, iliLL1i2);
    }

    @Override // Il1iLLi.C1192l1L
    public lIiI Lil(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2) {
        return LlLI1(abstractC3741ILl, lilArr, abstractC3741ILl2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill);
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii mo538L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i) {
        return mo545il(lil, i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill);
    }

    @Override // Il1iLLi.C1192l1L
    public IliLL1i iIlLiL(AbstractC3741ILl abstractC3741ILl, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i2) {
        return I11li1(abstractC3741ILl, i, lil, lilArr, i2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill);
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public iil1 mo543llL1ii(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        return mo542lIlii(abstractC3741ILl, abstractC3741ILl2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill);
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo544lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILil[][] iLilArr) {
        if (lil == null || !lil.Lil() || iLilArr == null || iLilArr.length == 0) {
            return lil;
        }
        int iMo507llL1ii = lil.mo507llL1ii();
        if (iMo507llL1ii != 4) {
            if (iMo507llL1ii == 68) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil;
                return mo545il(iL1Iii.f32412l1, iL1Iii.f32411iIL, m536l(iLilArr));
            }
            if (iMo507llL1ii != 132 && iMo507llL1ii != 260 && iMo507llL1ii != 516 && iMo507llL1ii != 1028 && iMo507llL1ii != 2052 && iMo507llL1ii != 4100 && iMo507llL1ii != 8196 && iMo507llL1ii != 32772) {
                throw new IllegalStateException();
            }
        }
        if (lil.mo837iLI() && p046LIIi.ILil.LL1IL(Typography.dollar, lil.mo550LIIlL()) > 0) {
            lil = BinaryTypeBinding.m14714iIlI(lil, this.f21710Ilil, true);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lil;
        int iMo840 = lil2.mo840();
        int i = iMo840 + 1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[i];
        lilArr[iMo840] = lil2;
        for (AbstractC3741ILl abstractC3741ILlMo764lliiI1 = lil2.mo764lliiI1(); abstractC3741ILlMo764lliiI1 != null; abstractC3741ILlMo764lliiI1 = abstractC3741ILlMo764lliiI1.mo764lliiI1()) {
            iMo840--;
            lilArr[iMo840] = abstractC3741ILlMo764lliiI1;
        }
        int length = iLilArr.length;
        int i2 = i - length;
        int i3 = 0;
        while (i3 < length) {
            ILil[] iLilArr2 = iLilArr[i3];
            if (iLilArr2 != null && iLilArr2.length > 0) {
                break;
            }
            i3++;
            i2++;
        }
        if (i3 == length || i2 < 0) {
            return lil2;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = null;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM5471 = i2 == 0 ? null : lilArr[i2 - 1];
        while (i3 < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = lilArr[i2];
            ILil[] iLilArrM14856iILilI = iLilArr[i3];
            if (iLilArrM14856iILilI == null || iLilArrM14856iILilI.length <= 0) {
                iLilArrM14856iILilI = lil4.m14856iILilI();
            }
            lilM5471 = m5471(lil4, lilM5471, iLilArrM14856iILilI);
            i3++;
            i2++;
            lil3 = lilM5471;
        }
        return lil3;
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii mo545il(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, ILil[] iLilArr) {
        if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) {
            i += lil.mo14733L11();
            ILil[] iLilArrM14856iILilI = lil.m14856iILilI();
            lil = lil.IL1();
            ILil[] iLilArr2 = new ILil[iLilArrM14856iILilI.length + iLilArr.length + 1];
            System.arraycopy(iLilArr, 0, iLilArr2, 0, iLilArr.length);
            System.arraycopy(iLilArrM14856iILilI, 0, iLilArr2, iLilArr.length + 1, iLilArrM14856iILilI.length);
            iLilArr = iLilArr2;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1IiiMo538L11I = null;
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : m953Ll1(lil)) {
            if (lil2 == null) {
                break;
            }
            if (lil2.I1IILIIL() && lil2.mo14733L11() == i && lil2.IL1() == lil) {
                if (LlIII.llI.m2505IiL(lil2.m14856iILilI(), iLilArr)) {
                    return (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil2;
                }
                if (!lil2.m14866i11i()) {
                    iL1IiiMo538L11I = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil2;
                }
            }
        }
        if (iL1IiiMo538L11I == null) {
            iL1IiiMo538L11I = super.mo538L11I(lil, i);
        }
        if (!LL1IL(lil, iLilArr)) {
            return iL1IiiMo538L11I;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iL1Iii = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii(lil, i, this.f21710Ilil);
        iL1Iii.f18423lilIL = iL1IiiMo538L11I.f18423lilIL;
        iL1Iii.mo587IiIi(iLilArr, this.f366lLi1LL);
        return (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) ILil(lil, iL1IiiMo538L11I, iL1Iii);
    }

    public IL1Iii(C3742il c3742il) {
        super(c3742il);
        this.f21710Ilil = c3742il;
        this.f366lLi1LL = c3742il.f18600i1i.f19117iiIIi11;
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public AbstractC3741ILl mo537ILl(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        if (!m539LlLLL(abstractC3741ILl, abstractC3741ILl2)) {
            return super.mo537ILl(abstractC3741ILl, abstractC3741ILl2);
        }
        return (AbstractC3741ILl) m5471(abstractC3741ILl, abstractC3741ILl2, abstractC3741ILl.m14856iILilI());
    }

    @Override // Il1iLLi.C1192l1L
    public lIiI LlLI1(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, ILil[] iLilArr) {
        if (!abstractC3741ILl.m14866i11i()) {
            lIiI liiiIL1Iii = this.f21707I1I.IL1Iii(abstractC3741ILl, lilArr, abstractC3741ILl2, iLilArr);
            if (liiiIL1Iii != null) {
                return liiiIL1Iii;
            }
            lIiI liiiLil = super.Lil(abstractC3741ILl, lilArr, abstractC3741ILl2);
            if (!m541lIII(abstractC3741ILl, abstractC3741ILl2, lilArr, iLilArr)) {
                return liiiLil;
            }
            lIiI liii = new lIiI(abstractC3741ILl, lilArr, abstractC3741ILl2, this.f21710Ilil);
            liii.f18423lilIL = liiiLil.f18423lilIL;
            liii.mo587IiIi(iLilArr, this.f366lLi1LL);
            this.f21707I1I.ILil(abstractC3741ILl, lilArr, abstractC3741ILl2, liii);
            return (lIiI) ILil(abstractC3741ILl, liiiLil, liii);
        }
        throw new IllegalStateException();
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] mo540iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM953Ll1 = m953Ll1(lil);
        int length = lilArrM953Ll1.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
        int i = 0;
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : lilArrM953Ll1) {
            if (lil2 == null) {
                break;
            }
            if (lil2.m14866i11i() && lil2.f18423lilIL == lil.f18423lilIL) {
                lilArr[i] = lil2;
                i++;
            }
        }
        if (i != length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[i];
            System.arraycopy(lilArr, 0, lilArr2, 0, i);
            return lilArr2;
        }
        return lilArr;
    }

    @Override // Il1iLLi.C1192l1L
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public iil1 mo542lIlii(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, ILil[] iLilArr) {
        if (!abstractC3741ILl.m14866i11i()) {
            if (!abstractC3741ILl.m14772LI1l() && abstractC3741ILl2 != null) {
                abstractC3741ILl2 = (AbstractC3741ILl) abstractC3741ILl2.m14868l1L();
            }
            iil1 iil1VarMo543llL1ii = null;
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : m953Ll1(abstractC3741ILl)) {
                if (lil == null) {
                    break;
                }
                if (lil.m14851IL11L() && lil.llliI() == abstractC3741ILl && lil.mo764lliiI1() == abstractC3741ILl2) {
                    if (LlIII.llI.m2505IiL(lil.m14856iILilI(), iLilArr)) {
                        return (iil1) lil;
                    }
                    if (!lil.m14866i11i()) {
                        iil1VarMo543llL1ii = (iil1) lil;
                    }
                }
            }
            if (iil1VarMo543llL1ii == null) {
                iil1VarMo543llL1ii = super.mo543llL1ii(abstractC3741ILl, abstractC3741ILl2);
            }
            if (!m541lIII(abstractC3741ILl, abstractC3741ILl2, null, iLilArr)) {
                return iil1VarMo543llL1ii;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iil1Var = new iil1(abstractC3741ILl, abstractC3741ILl2, this.f21710Ilil);
            iil1Var.f18423lilIL = iil1VarMo543llL1ii.f18423lilIL;
            iil1Var.mo587IiIi(iLilArr, this.f366lLi1LL);
            return (iil1) ILil(abstractC3741ILl, iil1VarMo543llL1ii, iil1Var);
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0118  */
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m5471(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r13, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r14, Il1iLLi.ILil[] r15) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.IL1Iii.m5471(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.ILil[]):org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil");
    }
}
