package Il1iLLi;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p185lil.InterfaceC1111;

/* JADX INFO: renamed from: Il1iLLi.丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1190l extends llliI {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f514IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f515iILLL1;

    public C1190l(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, int i, boolean z) {
        this.f515iILLL1 = lil;
        this.f21626IL1Iii = lil2;
        this.f21627ILil = i;
        this.f514IiL = z;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Object m946ILl(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1IiiM948Ll1;
        AbstractC3741ILl[] abstractC3741ILlArrII;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3;
        AbstractC3741ILl[] abstractC3741ILlArrII2;
        if (lil.mo579iliiL(true) && lil2.mo579iliiL(true)) {
            return lil.mo769I11IIi(lil2, true) ? iIlL1.f21625I1I : iIlL1.f447IL;
        }
        if (lil.f18423lilIL == 12) {
            return iIlL1.f21625I1I;
        }
        if (lil2.f18423lilIL == 12) {
            return iIlL1.f447IL;
        }
        if (lil instanceof LIll) {
            return new iIIi1((LIll) lil, lil2, 2, this.f514IiL);
        }
        if (lil2 instanceof LIll) {
            return new iIIi1((LIll) lil2, lil, 3, this.f514IiL);
        }
        int iMo507llL1ii = lil2.mo507llL1ii();
        if (iMo507llL1ii != 4) {
            if (iMo507llL1ii == 68) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil2).m14732IlLLl();
                int iMo507llL1ii2 = lil.mo507llL1ii();
                if (iMo507llL1ii2 == 68) {
                    iL1IiiM948Ll1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil;
                } else if (iMo507llL1ii2 == 4100) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil;
                    iL1IiiM948Ll1 = m948Ll1(llLI1.f18430Lilil, llLI1.m14874iiIiiL(), llLI1);
                } else {
                    if (iMo507llL1ii2 != 8196) {
                        return iIlL1.f447IL;
                    }
                    IliLL1i iliLL1i = (IliLL1i) lil;
                    iL1IiiM948Ll1 = m948Ll1(iliLL1i.f381Lilil, iliLL1i.f380LLi1, iliLL1i);
                }
                if (iL1IiiM948Ll1 == null) {
                    return iIlL1.f447IL;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14732IlLLl2 = iL1IiiM948Ll1.m14732IlLLl();
                return (lilM14732IlLLl.m14854Li1IL1() || lilM14732IlLLl2.m14854Li1IL1()) ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilM14732IlLLl, lilM14732IlLLl2) ? iIlL1.f21625I1I : iIlL1.f447IL : m945il(lilM14732IlLLl2, lilM14732IlLLl, 2, this.f514IiL);
            }
            int i = 0;
            if (iMo507llL1ii == 260) {
                List arrayList = new ArrayList();
                boolean z = true;
                while (lil2 != null && lil2.mo507llL1ii() == 260 && lil != null) {
                    if (!m949iILLL1(lil, (lIiI) lil2, arrayList) && z) {
                        return iIlL1.f447IL;
                    }
                    lil2 = lil2.mo764lliiI1();
                    lil = lil.mo764lliiI1();
                    z = false;
                }
                int size = arrayList.size();
                return size != 0 ? size != 1 ? arrayList.toArray(new llliI[arrayList.size()]) : arrayList.get(0) : iIlL1.f21625I1I;
            }
            if (iMo507llL1ii == 516) {
                if (lil.mo507llL1ii() == 8196 && (abstractC3741ILlArrII = lil.iI()) != null) {
                    while (i < abstractC3741ILlArrII.length) {
                        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlArrII[i], lil2)) {
                            return Boolean.TRUE;
                        }
                        i++;
                    }
                }
                IliLL1i iliLL1i2 = (IliLL1i) lil2;
                return iliLL1i2.f378LLil1iI == 2 ? m945il(lil, iliLL1i2.f381Lilil, 2, this.f514IiL) : iIlL1.f447IL;
            }
            if (iMo507llL1ii != 1028 && iMo507llL1ii != 2052) {
                if (iMo507llL1ii == 4100) {
                    if (lil.mo507llL1ii() == 8196 && (abstractC3741ILlArrII2 = lil.iI()) != null) {
                        while (i < abstractC3741ILlArrII2.length) {
                            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILlArrII2[i], lil2)) {
                                return Boolean.TRUE;
                            }
                            i++;
                        }
                    }
                    return (!(lil2 instanceof iIi1) || (lil3 = ((iIi1) lil2).f439LL1L11) == null) ? iIlL1.f447IL : m945il(lil, lil3, 2, this.f514IiL);
                }
                if (iMo507llL1ii == 8196) {
                    lil2 = ((IliLL1i) lil2).m5861ILLL1();
                } else if (iMo507llL1ii != 32772) {
                    if (iMo507llL1ii != 65540) {
                        throw new IllegalStateException("Unexpected RHS " + lil2);
                    }
                    InterfaceC1111 interfaceC1111 = (InterfaceC1111) ((ILI1Ll) lil2).f21562l1;
                    I1L11L i1l11lMo14041il = interfaceC1111.mo14041il();
                    if (i1l11lMo14041il == null || !i1l11lMo14041il.Lil()) {
                        return iIlL1.f447IL;
                    }
                    return m946ILl(abstractC1188ili, lil, (i1l11lMo14041il.i1() ? i1l11lMo14041il.f21552lili : i1l11lMo14041il.f361II).mo773LLlI1(abstractC1188ili, interfaceC1111.I1I(), interfaceC1111.mo7031()));
                }
                AbstractC3741ILl[] abstractC3741ILlArr = ((C0018) lil2).f526IIL;
                llliI[] llliiArr = new llliI[abstractC3741ILlArr.length];
                while (i < abstractC3741ILlArr.length) {
                    llliiArr[i] = m945il(lil, abstractC3741ILlArr[i], 2, this.f514IiL);
                    i++;
                }
                return llliiArr;
            }
        }
        return lil.mo769I11IIi(lil2, true) ? iIlL1.f21625I1I : iIlL1.f447IL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii m948Ll1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        int i;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii;
        if (lil == null || !lil.I1IILIIL()) {
            i = 0;
            iL1Iii = null;
        } else {
            iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil;
            i = 1;
        }
        for (int i2 = 0; i2 < lilArr.length; i2++) {
            if (lilArr[i2].I1IILIIL()) {
                iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilArr[i2];
                i++;
            }
        }
        if (i == 0) {
            return null;
        }
        if (i == 1) {
            return iL1Iii;
        }
        IiL.m14803LIl("Extracting array from intersection is not defined");
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static C1190l m944L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, int i) {
        return (lil == null || lil2 == null) ? iIlL1.f447IL : new C1190l(lil, lil2, i, false);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static C1190l m945il(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, int i, boolean z) {
        return (lil == null || lil2 == null) ? iIlL1.f447IL : new C1190l(lil, lil2, i, z);
    }

    public boolean ILL(C1190l c1190l) {
        return c1190l != null && this.f21627ILil == c1190l.f21627ILil && this.f514IiL == c1190l.f514IiL && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f515iILLL1, c1190l.f515iILLL1) && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f21626IL1Iii, c1190l.f21626IL1Iii);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m947IiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        if (!(lil instanceof LIll) || !lil2.mo14863IL1iLI() || (lil2.f18424ILlLl & 108086391056891904L) != 0) {
            return false;
        }
        ((LIll) lil).f399I1IL = 108086391056891904L;
        return true;
    }

    public final Object Lil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, IiL iiL) {
        if (this.f515iILLL1.mo507llL1ii() == 516) {
            if (this.f21626IL1Iii.mo507llL1ii() == 516) {
                IliLL1i iliLL1i = (IliLL1i) this.f515iILLL1;
                IliLL1i iliLL1i2 = (IliLL1i) this.f21626IL1Iii;
                int i = iliLL1i.f378LLil1iI;
                if (i == 0 && iliLL1i2.f378LLil1iI == 0) {
                    return iIlL1.f21625I1I;
                }
                if (i == 0 && iliLL1i2.f378LLil1iI == 1) {
                    return m945il(lil, iliLL1i2.f381Lilil, 4, this.f514IiL);
                }
                if (i == 1 && iliLL1i2.f378LLil1iI == 0) {
                    return m945il(iliLL1i.f381Lilil, lil, 4, this.f514IiL);
                }
                if ((i == 1 && iliLL1i2.f378LLil1iI == 1) || (i == 2 && iliLL1i2.f378LLil1iI == 2)) {
                    return m945il(iliLL1i.f381Lilil, iliLL1i2.f381Lilil, 4, this.f514IiL);
                }
            }
        } else if (this.f21626IL1Iii.mo507llL1ii() != 516) {
            if (this.f515iILLL1.mo579iliiL(true) && this.f21626IL1Iii.mo579iliiL(true)) {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f515iILLL1, this.f21626IL1Iii) ? iIlL1.f21625I1I : iIlL1.f447IL;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f515iILLL1;
            if (lil2.f18423lilIL != 12) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = this.f21626IL1Iii;
                if (lil3.f18423lilIL != 12) {
                    if ((lil2 instanceof LIll) && !lil3.m14854Li1IL1()) {
                        return new iIIi1((LIll) this.f515iILLL1, this.f21626IL1Iii, 4, this.f514IiL);
                    }
                    if ((this.f21626IL1Iii instanceof LIll) && !this.f515iILLL1.m14854Li1IL1()) {
                        return new iIIi1((LIll) this.f21626IL1Iii, this.f515iILLL1, 4, this.f514IiL);
                    }
                    if ((this.f515iILLL1.LiL1() || this.f515iILLL1.LII()) && ((this.f21626IL1Iii.LiL1() || this.f21626IL1Iii.LII()) && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f515iILLL1.mo569I1L11L(), this.f21626IL1Iii.mo569I1L11L()))) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo14858ii1 = this.f515iILLL1.mo14858ii1();
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo14858ii12 = this.f21626IL1Iii.mo14858ii1();
                        if (lilArrMo14858ii1 == null || lilArrMo14858ii12 == null) {
                            return lilArrMo14858ii1 == lilArrMo14858ii12 ? iIlL1.f21625I1I : iIlL1.f447IL;
                        }
                        if (lilArrMo14858ii1.length != lilArrMo14858ii12.length) {
                            return iIlL1.f447IL;
                        }
                        int length = lilArrMo14858ii1.length;
                        llliI[] llliiArr = new llliI[length];
                        for (int i2 = 0; i2 < length; i2++) {
                            llliiArr[i2] = m945il(lilArrMo14858ii1[i2], lilArrMo14858ii12[i2], 4, this.f514IiL);
                        }
                        return llliiArr;
                    }
                    if (this.f515iILLL1.I1IILIIL() && this.f21626IL1Iii.I1IILIIL()) {
                        if (this.f515iILLL1.mo14733L11() == this.f21626IL1Iii.mo14733L11()) {
                            return m945il(this.f515iILLL1.IL1(), this.f21626IL1Iii.IL1(), 4, this.f514IiL);
                        }
                        if (this.f515iILLL1.mo14733L11() > 0 && this.f21626IL1Iii.mo14733L11() > 0) {
                            return m945il(m950lIiI(this.f515iILLL1, iiL.f18405ILl), m950lIiI(this.f21626IL1Iii, iiL.f18405ILl), 4, this.f514IiL);
                        }
                    }
                }
            }
            return iIlL1.f447IL;
        }
        return iIlL1.f447IL;
    }

    @Override // Il1iLLi.llliI
    /* JADX INFO: renamed from: l丨Li1LL */
    public Object mo474lLi1LL(IiL iiL) {
        int i = this.f21627ILil;
        if (i == 1) {
            if (this.f515iILLL1.mo579iliiL(true) && this.f21626IL1Iii.mo579iliiL(true)) {
                return (this.f515iILLL1.LL(this.f21626IL1Iii, iiL.f18411lIiI) || this.f515iILLL1.m14855iIl1il(this.f21626IL1Iii, iiL.f18411lIiI)) ? iIlL1.f21625I1I : iIlL1.f447IL;
            }
            if (this.f515iILLL1.m14854Li1IL1()) {
                return m945il(iiL.f18405ILl.m14940lIiI(this.f515iILLL1), this.f21626IL1Iii, 1, this.f514IiL);
            }
            if (this.f21626IL1Iii.m14854Li1IL1()) {
                return m945il(this.f515iILLL1, iiL.f18405ILl.m14940lIiI(this.f21626IL1Iii), 4, this.f514IiL);
            }
            int iMo507llL1ii = this.f21626IL1Iii.mo507llL1ii();
            if (iMo507llL1ii == 68 ? this.f21626IL1Iii.IL1().mo507llL1ii() == 260 : iMo507llL1ii == 260) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIilII1 = this.f515iILLL1.iIilII1(this.f21626IL1Iii);
                if (lilIIilII1 != null && lilIIilII1.IL1().m14851IL11L()) {
                    iiL.m14840i11i(this);
                    return iIlL1.f21625I1I;
                }
            }
            return m945il(this.f515iILLL1, this.f21626IL1Iii, 2, this.f514IiL);
        }
        if (i == 2) {
            return m946ILl(iiL.f18411lIiI, this.f515iILLL1, this.f21626IL1Iii);
        }
        if (i == 3) {
            return m946ILl(iiL.f18411lIiI, this.f21626IL1Iii, this.f515iILLL1);
        }
        if (i == 4) {
            if (iiL.f18405ILl.f18600i1i.f19117iiIIi11 && !m947IiL(this.f515iILLL1, this.f21626IL1Iii)) {
                m947IiL(this.f21626IL1Iii, this.f515iILLL1);
            }
            return Lil(iiL.f32442Lil, iiL);
        }
        if (i != 5) {
            throw new IllegalStateException("Unexpected relation kind " + this.f21627ILil);
        }
        if (this.f21626IL1Iii.mo507llL1ii() != 516) {
            if (this.f515iILLL1.mo507llL1ii() != 516) {
                return m945il(this.f515iILLL1, this.f21626IL1Iii, 4, this.f514IiL);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f21626IL1Iii;
            return lil instanceof LIll ? new iIIi1((LIll) lil, this.f515iILLL1, 4, this.f514IiL) : iIlL1.f447IL;
        }
        IliLL1i iliLL1i = (IliLL1i) this.f21626IL1Iii;
        int i2 = iliLL1i.f378LLil1iI;
        if (i2 == 0) {
            return iIlL1.f21625I1I;
        }
        if (i2 != 1) {
            if (this.f515iILLL1.mo507llL1ii() != 516) {
                return m945il(iliLL1i.f381Lilil, this.f515iILLL1, 2, this.f514IiL);
            }
            IliLL1i iliLL1i2 = (IliLL1i) this.f515iILLL1;
            return iliLL1i2.f378LLil1iI == 2 ? m945il(iliLL1i.f381Lilil, iliLL1i2.f381Lilil, 2, this.f514IiL) : iIlL1.f447IL;
        }
        if (this.f515iILLL1.mo507llL1ii() != 516) {
            return m945il(this.f515iILLL1, iliLL1i.f381Lilil, 2, this.f514IiL);
        }
        IliLL1i iliLL1i3 = (IliLL1i) this.f515iILLL1;
        int i3 = iliLL1i3.f378LLil1iI;
        if (i3 == 0) {
            return m945il(iiL.f32442Lil, iliLL1i.f381Lilil, 2, this.f514IiL);
        }
        if (i3 == 1) {
            return m945il(iliLL1i3.f381Lilil, iliLL1i.f381Lilil, 2, this.f514IiL);
        }
        if (i3 == 2) {
            return m945il(iiL.f32442Lil, iliLL1i.f381Lilil, 4, this.f514IiL);
        }
        throw new IllegalArgumentException("Unexpected boundKind " + iliLL1i3.f378LLil1iI);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("Type Constraint:\n");
        stringBuffer.append('\t');
        stringBuffer.append((char) 10216);
        ILil(stringBuffer, this.f515iILLL1);
        stringBuffer.append(iIlL1.IL1Iii(this.f21627ILil));
        ILil(stringBuffer, this.f21626IL1Iii);
        stringBuffer.append((char) 10217);
        return stringBuffer.toString();
    }

    @Override // Il1iLLi.llliI
    public boolean I1I(llL1ii lll1ii, LIll[] lIllArr) {
        super.I1I(lll1ii, lIllArr);
        for (LIll lIll : lIllArr) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLL1IL = lll1ii.LL1IL(lIll, null);
            if (lilLL1IL == null) {
                return false;
            }
            this.f515iILLL1 = this.f515iILLL1.mo571IliLL1i(lIll, lilLL1IL);
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m949iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, lIiI liii, List list) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIilII1 = lil.iIilII1(liii);
        if (lilIIilII1 == null) {
            return false;
        }
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(liii, lilIIilII1)) {
            return true;
        }
        if (!(lilIIilII1 instanceof lIiI)) {
            return liii.lLIL1();
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = ((lIiI) lilIIilII1).f18586LlI1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = liii.f18586LlI1;
        if (lilArr2 == null) {
            return true;
        }
        if (!lilIIilII1.m14851IL11L() && lilArr != null && lilArr.length != 0) {
            for (int i = 0; i < lilArr2.length; i++) {
                list.add(m945il(lilArr[i], lilArr2[i], 5, this.f514IiL));
            }
            return true;
        }
        return this.f514IiL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m950lIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, C3742il c3742il) {
        if (lil.mo14733L11() == 1) {
            return lil.IL1();
        }
        return c3742il.m14958l(lil.IL1(), lil.mo14733L11() - 1);
    }

    public C1190l() {
    }
}
