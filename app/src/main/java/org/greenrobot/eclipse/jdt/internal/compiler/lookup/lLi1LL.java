package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.C1187il;
import Il1iLLi.C1190l;
import Il1iLLi.I1L11L;
import Il1iLLi.IliLL1i;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.LIIlL;
import Il1iLLi.LIll;
import Il1iLLi.iI1LI;
import Il1iLLi.iIIi1;
import Il1iLLi.iIlL1;
import Il1iLLi.llL1ii;
import Il1iLLi.llliI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3736LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import p185lil.C3715lL;
import p185lil.InterfaceC1111;
import p185lil.iILilI;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL extends llliI {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f18588IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL f18589iILLL1;

    public lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, Lil lil, int i) {
        this.f18589iILLL1 = ill;
        this.f21626IL1Iii = lil;
        this.f21627ILil = i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m14900Ll1(IiL iiL, InterfaceC1178LlIl interfaceC1178LlIl, Lil lil, I1L11L i1l11l) {
        Lil[] lilArr;
        if (interfaceC1178LlIl.mo699lIlii() == null) {
            Lil lil2 = i1l11l.i1() ? i1l11l.f21552lili : i1l11l.f361II;
            if (lil2 == Lil.f18419Il1Ll1) {
                throw new InferenceFailureException("expression has no value");
            }
            if (iiL.f18415il) {
                return iiL.lL(C1190l.m944L11I(m14902il(lil2, iiL.f18405ILl), lil, 1));
            }
            Lil lilM14825iI1LI = iiL.m14825iI1LI(lil2);
            lIiI liiiM14804LlLiLL = IiL.m14804LlLiLL(lilM14825iI1LI);
            if (liiiM14804LlLiLL != null && (lilArr = liiiM14804LlLiLL.f18586LlI1) != null) {
                LIll[] lIllArrM14811ILl = iiL.m14811ILl(lilArr);
                lIiI liiiM14935ill = iiL.f18405ILl.m14935ill(liiiM14804LlLiLL.ilii(), lIllArrM14811ILl, liiiM14804LlLiLL.mo764lliiI1(), liiiM14804LlLiLL.m14856iILilI());
                iiL.f18414lLi1LL.f21659ILil.put(liiiM14935ill, liiiM14804LlLiLL);
                int length = lilArr.length;
                for (int i = 0; i < length; i++) {
                    if (lilArr[i].mo574LllI11()) {
                        IliLL1i iliLL1i = (IliLL1i) lilArr[i];
                        int i2 = iliLL1i.f378LLil1iI;
                        if (i2 == 1) {
                            iiL.f18414lLi1LL.Ilil(new iIIi1(lIllArrM14811ILl[i], iliLL1i.mo576LlLLL(), 2), iiL.f18405ILl);
                        } else if (i2 == 2) {
                            iiL.f18414lLi1LL.Ilil(new iIIi1(lIllArrM14811ILl[i], iliLL1i.mo576LlLLL(), 3), iiL.f18405ILl);
                        }
                    }
                }
                return iiL.lL(C1190l.m944L11I(liiiM14935ill, lil, 1));
            }
            if (lilM14825iI1LI.IL1() instanceof LIll) {
                LIll lIll = (LIll) lilM14825iI1LI.IL1();
                Lil lilIL1 = lil.IL1();
                if (iiL.f18414lLi1LL.iIi1(lIll, lilIL1) || iiL.f18414lLi1LL.iIlLiL(lIll, lilIL1, iiL) || (lilIL1.m14854Li1IL1() && iiL.f18414lLi1LL.llliI(lIll) != null)) {
                    llL1ii lll1iiLL = iiL.LL(new LIll[]{lIll});
                    if (lll1iiLL == null) {
                        return false;
                    }
                    Lil lilMo773LLlI1 = lll1iiLL.LL1IL(lIll, null).mo773LLlI1(iiL.f18411lIiI, interfaceC1178LlIl.I1I(), interfaceC1178LlIl.mo7031());
                    if (lilM14825iI1LI.mo14733L11() != 0) {
                        lilMo773LLlI1 = iiL.f18405ILl.m14958l(lilMo773LLlI1, lilM14825iI1LI.mo14733L11());
                    }
                    return iiL.lL(C1190l.m944L11I(lilMo773LLlI1, lil, 1));
                }
            }
            if (!iiL.lL(C1190l.m944L11I(lilM14825iI1LI, lil, 1))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Il1iLLi.llliI
    /* JADX INFO: renamed from: l丨Li1LL */
    public Object mo474lLi1LL(IiL iiL) throws Throwable {
        Lil lil;
        Lil[] lilArr;
        IiL iiLI11li1;
        z = false;
        boolean z = false;
        int i = 0;
        if (this.f21627ILil == 8) {
            return this.f18589iILLL1.lI11lLL(this.f21626IL1Iii, iiL.f18411lIiI) ? iIlL1.f21625I1I : iIlL1.f447IL;
        }
        if (this.f21626IL1Iii.mo579iliiL(true)) {
            if (!this.f18589iILLL1.mo14027IL11L(this.f21626IL1Iii, iiL.f18411lIiI) && !this.f18589iILLL1.mo14039i(this.f21626IL1Iii, iiL.f18411lIiI)) {
                return iIlL1.f447IL;
            }
            Lil lil2 = this.f18589iILLL1.f32223LlIILI;
            if (lil2 != null && lil2.LIiiILi(this.f21626IL1Iii)) {
                iiL.f18415il = true;
            }
            return iIlL1.f21625I1I;
        }
        IiL iiL2 = 0;
        if (!m14905iILLL1(this.f18589iILLL1)) {
            Lil lil3 = this.f18589iILLL1.f32223LlIILI;
            if (lil3 != null && lil3.Lil()) {
                return C1190l.m945il(lil3, this.f21626IL1Iii, 1, this.f18588IiL);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = this.f18589iILLL1;
            if ((ill instanceof iILilI) && (((iILilI) ill).f17912Lii instanceof LIll)) {
                return null;
            }
            return iIlL1.f447IL;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = this.f18589iILLL1;
        if (ill2 instanceof InterfaceC1111) {
            InterfaceC1111 interfaceC1111 = (InterfaceC1111) ill2;
            I1L11L i1l11lMo14041il = interfaceC1111.mo14041il();
            if (i1l11lMo14041il == null) {
                return null;
            }
            I1L11L i1l11lLi = i1l11lMo14041il.li();
            IiL.lLi1LL lli1llLL1IL = iiL.LL1IL(interfaceC1111, interfaceC1111.LlLI1());
            try {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrLlLI1 = interfaceC1111.LlLI1();
                lilArr = illArrLlLI1 == null ? I1I.f32409liliiL1 : new Lil[illArrLlLI1.length];
                for (int i2 = 0; i2 < lilArr.length; i2++) {
                    lilArr[i2] = illArrLlLI1[i2].f32223LlIILI;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (i1l11lMo14041il instanceof Ll1) {
                    iiLI11li1 = interfaceC1111.I11li1((Ll1) i1l11lMo14041il);
                    if (iiLI11li1 == null) {
                        Lil lil4 = this.f18589iILLL1.f32223LlIILI;
                        if (lil4 != null && lil4.Lil()) {
                            C1190l c1190lM945il = C1190l.m945il(lil4, this.f21626IL1Iii, 1, this.f18588IiL);
                            iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                            return c1190lM945il;
                        }
                        C1190l c1190l = iIlL1.f447IL;
                        iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                        return c1190l;
                    }
                    if (iiLI11li1.f18407IiL < 1) {
                        C1190l c1190l2 = iIlL1.f447IL;
                        iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                        return c1190l2;
                    }
                    iiL.m14838lliiI1(iiLI11li1);
                } else {
                    iiL.f18410iILLL1 = iiL.m14820L1l(i1l11lMo14041il, lilArr);
                    if (i1l11lLi.i1() && this.f18589iILLL1.mo14042li1Ii1i(i1l11lLi)) {
                        z = true;
                    }
                    ILL(iiL, i1l11lLi, lilArr, z, iiL.f18410iILLL1);
                    iiLI11li1 = null;
                }
                if (iiL.I11li1(interfaceC1111, this.f21626IL1Iii, i1l11lLi)) {
                    iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                    return null;
                }
                C1190l c1190l3 = iIlL1.f447IL;
                iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                return c1190l3;
            } catch (Throwable th2) {
                iiL2 = i1l11lMo14041il;
                th = th2;
                iiL.m14832lIIiIlL(lli1llLL1IL, iiL2);
                throw th;
            }
        }
        if (ill2 instanceof C3715lL) {
            C3715lL c3715lL = (C3715lL) ill2;
            return new llliI[]{new lLi1LL(c3715lL.f32124LIL, this.f21626IL1Iii, this.f21627ILil, this.f18588IiL), new lLi1LL(c3715lL.f17958i1i, this.f21626IL1Iii, this.f21627ILil, this.f18588IiL)};
        }
        if (ill2 instanceof C3736LLlI1) {
            C3736LLlI1 c3736LLlI1 = (C3736LLlI1) ill2;
            llliI[] llliiArr = new llliI[c3736LLlI1.f32368iIL.size()];
            Iterator it = c3736LLlI1.f32368iIL.iterator();
            while (it.hasNext()) {
                llliiArr[i] = new lLi1LL((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) it.next(), this.f21626IL1Iii, this.f21627ILil, this.f18588IiL);
                i++;
            }
            return llliiArr;
        }
        if (!(ill2 instanceof iIlLiL)) {
            return ill2 instanceof LL1IL ? m14903ILl((LL1IL) ill2, iiL) : iIlL1.f447IL;
        }
        iIlLiL iillil = (iIlLiL) ill2;
        C1187il c1187il = iillil.f18198Lii;
        Lil lil5 = this.f21626IL1Iii;
        if (lil5 instanceof LIll) {
            return iIlL1.f21625I1I;
        }
        if (!lil5.mo14779iILiiLl(c1187il)) {
            return iIlL1.f447IL;
        }
        Lil lilM14901L11I = (AbstractC3741ILl) this.f21626IL1Iii;
        lIiI liiiM14804LlLiLL = IiL.m14804LlLiLL(lilM14901L11I);
        if (liiiM14804LlLiLL != null) {
            lilM14901L11I = m14901L11I(iiL, c1187il, iillil, liiiM14804LlLiLL);
        }
        if (lilM14901L11I == null) {
            return iIlL1.f447IL;
        }
        I1L11L i1l11lMo770iiIIi11 = lilM14901L11I.mo770iiIIi11(c1187il, true);
        if (i1l11lMo770iiIIi11 == null) {
            return iIlL1.f447IL;
        }
        Lil[] lilArr2 = i1l11lMo770iiIIi11.f21547LLl;
        if (lilArr2.length != iillil.m14647IiILI().length) {
            return iIlL1.f447IL;
        }
        if (iillil.mo14570iiLL()) {
            for (Lil lil6 : lilArr2) {
                if (!lil6.mo579iliiL(true)) {
                    return iIlL1.f447IL;
                }
            }
        }
        iIlLiL iillilM14652il1L = iillil.m14652il1L(lilM14901L11I, iiL.f18411lIiI, iiL);
        if (iillilM14652il1L == null) {
            return iIlL1.f447IL;
        }
        if (i1l11lMo770iiIIi11.f361II == Lil.f18419Il1Ll1) {
            if (!iillilM14652il1L.Li1iLi()) {
                return iIlL1.f447IL;
            }
        } else if (!iillilM14652il1L.I1LilL()) {
            return iIlL1.f447IL;
        }
        ArrayList arrayList = new ArrayList();
        if (!iillilM14652il1L.mo14570iiLL()) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArrM14647IiILI = iillilM14652il1L.m14647IiILI();
            for (int i3 = 0; i3 < lilArr2.length; i3++) {
                arrayList.add(C1190l.m944L11I(lilArr2[i3], i1iArrM14647IiILI[i3].f17850Ill.f32223LlIILI, 4));
            }
            Lil lil7 = iillilM14652il1L.f32223LlIILI;
            if (lil7 != null) {
                arrayList.add(C1190l.m944L11I(lil7, this.f21626IL1Iii, 2));
            }
        }
        Lil lil8 = i1l11lMo770iiIIi11.f361II;
        if (lil8 != Lil.f18419Il1Ll1) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrM14648LI1l = iillilM14652il1L.m14648LI1l();
            int length = illArrM14648LI1l == null ? 0 : illArrM14648LI1l.length;
            for (int i4 = 0; i4 < length; i4++) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill3 = illArrM14648LI1l[i4];
                if (!lil8.mo579iliiL(true) || (lil = ill3.f32223LlIILI) == null) {
                    arrayList.add(new lLi1LL(ill3, lil8, 1, this.f18588IiL));
                } else if (!ill3.L1ii1(lil, lil8) && !lil.Liil1L1l(lil8) && !ill3.LL(lil, lil8, ill3, c1187il)) {
                    return iIlL1.f447IL;
                }
            }
        }
        return arrayList.size() == 0 ? iIlL1.f21625I1I : arrayList.toArray(new llliI[arrayList.size()]);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Object m14903ILl(LL1IL ll1il, IiL iiL) throws Throwable {
        int i;
        Lil lil = this.f21626IL1Iii;
        if (lil.mo579iliiL(true)) {
            throw new IllegalStateException("Should not reach here with T being a proper type");
        }
        if (!lil.mo14779iILiiLl(iiL.f18411lIiI)) {
            return iIlL1.f447IL;
        }
        I1L11L i1l11lMo770iiIIi11 = lil.mo770iiIIi11(iiL.f18411lIiI, true);
        if (i1l11lMo770iiIIi11 == null) {
            return iIlL1.f447IL;
        }
        LL1IL ll1ilM14564I = ll1il.m14564I(lil, iiL.f18411lIiI, iiL);
        IiL iiL2 = null;
        I1L11L i1l11l = ll1ilM14564I != null ? ll1ilM14564I.f32265LIL : null;
        if (i1l11l == null) {
            return iIlL1.f447IL;
        }
        if (ll1ilM14564I.mo14531llI11I()) {
            ArrayList arrayList = new ArrayList();
            Lil[] lilArr = i1l11lMo770iiIIi11.f21547LLl;
            int length = lilArr.length;
            Lil[] lilArr2 = i1l11l.f21547LLl;
            if (length == lilArr2.length + 1) {
                arrayList.add(C1190l.m944L11I(lilArr[0], ll1ilM14564I.f32247Ll.f32223LlIILI, 1));
                i = 1;
            } else {
                i = 0;
            }
            for (int i2 = i; i2 < length; i2++) {
                arrayList.add(C1190l.m944L11I(lilArr[i2], lilArr2[i2 - i], 1));
            }
            Lil lil2 = i1l11lMo770iiIIi11.f361II;
            LIIlL lIIlL = Lil.f18419Il1Ll1;
            if (lil2 != lIIlL) {
                Lil lil3 = (!i1l11l.i1() || ll1ilM14564I.m14558IiL()) ? i1l11l.f361II : i1l11l.f21552lili;
                if (lil3 == lIIlL) {
                    return iIlL1.f447IL;
                }
                arrayList.add(C1190l.m944L11I(lil3.mo773LLlI1(iiL.f18411lIiI, ll1ilM14564I.f32219ilIlIiI, ll1ilM14564I.f32218ILiL), lil2, 1));
            }
            return arrayList.toArray(new llliI[arrayList.size()]);
        }
        int length2 = i1l11lMo770iiIIi11.f21547LLl.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (!i1l11lMo770iiIIi11.f21547LLl[i3].mo579iliiL(true)) {
                return iIlL1.f447IL;
            }
        }
        if (!i1l11l.Lil()) {
            return iIlL1.f447IL;
        }
        Lil lil4 = i1l11lMo770iiIIi11.i1() ? i1l11lMo770iiIIi11.f21552lili : i1l11lMo770iiIIi11.f361II;
        if (lil4.f18423lilIL == 6) {
            return iIlL1.f21625I1I;
        }
        I1L11L i1l11lLi = i1l11l.li();
        if (!m14906lIiI(ll1ilM14564I, i1l11lLi)) {
            Lil lilMo773LLlI1 = i1l11l.i1() ? i1l11l.f21552lili : i1l11l.f361II.mo773LLlI1(iiL.f18411lIiI, ll1ilM14564I.I1I(), ll1ilM14564I.m145241());
            return lilMo773LLlI1.f18423lilIL == 6 ? iIlL1.f447IL : C1190l.m945il(lilMo773LLlI1, lil4, 1, this.f18588IiL);
        }
        Lil[] lilArr3 = lil.iIlL1() ? ((lIiI) lil).m14895il(iiL.f18411lIiI, true, ll1ilM14564I.f32219ilIlIiI, ll1ilM14564I.f32218ILiL).f21547LLl : i1l11lMo770iiIIi11.f21547LLl;
        IiL.lLi1LL lli1llLL1IL = iiL.LL1IL(ll1ilM14564I, ll1ilM14564I.m14561iIL(lilArr3));
        try {
            try {
                IiL iiLI11li1 = ll1ilM14564I.I11li1((iI1LI) i1l11l);
                if (iiLI11li1 != null) {
                    try {
                        iiLI11li1.m14828iiIIi11(iiL);
                    } catch (InferenceFailureException unused) {
                        iiL2 = iiLI11li1;
                        C1190l c1190l = iIlL1.f447IL;
                        iiL.m14832lIIiIlL(lli1llLL1IL, iiL2);
                        return c1190l;
                    } catch (Throwable th) {
                        th = th;
                        iiL2 = iiLI11li1;
                        iiL.m14832lIIiIlL(lli1llLL1IL, iiL2);
                        throw th;
                    }
                }
                ILL(iiL, i1l11lLi, lilArr3, i1l11lLi.i1(), m14904IiL(i1l11l, lilArr3, iiLI11li1));
                if (iiL.I11li1(ll1ilM14564I, lil4, i1l11lLi)) {
                    iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                    return null;
                }
                C1190l c1190l2 = iIlL1.f447IL;
                iiL.m14832lIIiIlL(lli1llLL1IL, iiLI11li1);
                return c1190l2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (InferenceFailureException unused2) {
        }
    }

    @Override // Il1iLLi.llliI
    /* JADX INFO: renamed from: I丨L */
    public Collection mo473IL(IiL iiL) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = this.f18589iILLL1;
        int i = 0;
        if (ill instanceof iIlLiL) {
            Lil lil = this.f21626IL1Iii;
            if (lil instanceof LIll) {
                return Collections.singletonList((LIll) lil);
            }
            if (lil.mo14779iILiiLl(iiL.f18411lIiI)) {
                iIlLiL iillil = (iIlLiL) this.f18589iILLL1;
                AbstractC3741ILl abstractC3741ILlM14901L11I = (AbstractC3741ILl) this.f21626IL1Iii;
                lIiI liiiM14804LlLiLL = IiL.m14804LlLiLL(abstractC3741ILlM14901L11I);
                if (liiiM14804LlLiLL != null) {
                    abstractC3741ILlM14901L11I = m14901L11I(iiL, iillil.f18198Lii, iillil, liiiM14804LlLiLL);
                }
                if (abstractC3741ILlM14901L11I == null) {
                    return llliI.f21656Ilil;
                }
                I1L11L i1l11lMo770iiIIi11 = abstractC3741ILlM14901L11I.mo770iiIIi11(iiL.f18411lIiI, true);
                HashSet hashSet = new HashSet();
                if (iillil.mo14570iiLL()) {
                    int length = i1l11lMo770iiIIi11.f21547LLl.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        i1l11lMo770iiIIi11.f21547LLl[i2].mo584l1IIi1(hashSet);
                    }
                }
                Lil lil2 = i1l11lMo770iiIIi11.f361II;
                if (lil2 != Lil.f18419Il1Ll1) {
                    iIlLiL iillilM14652il1L = iillil.m14652il1L(this.f21626IL1Iii, iiL.f18411lIiI, iiL);
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrM14648LI1l = iillilM14652il1L != null ? iillilM14652il1L.m14648LI1l() : null;
                    int length2 = illArrM14648LI1l == null ? 0 : illArrM14648LI1l.length;
                    while (i < length2) {
                        hashSet.addAll(new lLi1LL(illArrM14648LI1l[i], lil2, 1).mo473IL(iiL));
                        i++;
                    }
                }
                return hashSet;
            }
        } else if (ill instanceof LL1IL) {
            Lil lil3 = this.f21626IL1Iii;
            if (lil3 instanceof LIll) {
                return Collections.singletonList((LIll) lil3);
            }
            if (lil3.mo14779iILiiLl(iiL.f18411lIiI) && !this.f18589iILLL1.mo14531llI11I()) {
                I1L11L i1l11lMo770iiIIi112 = this.f21626IL1Iii.mo770iiIIi11(iiL.f18411lIiI, true);
                HashSet hashSet2 = new HashSet();
                int length3 = i1l11lMo770iiIIi112.f21547LLl.length;
                while (i < length3) {
                    i1l11lMo770iiIIi112.f21547LLl[i].mo584l1IIi1(hashSet2);
                    i++;
                }
                return hashSet2;
            }
        } else {
            if ((ill instanceof C3715lL) && ill.mo14037IL1iLI()) {
                C3715lL c3715lL = (C3715lL) this.f18589iILLL1;
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(new lLi1LL(c3715lL.f32124LIL, this.f21626IL1Iii, 1).mo473IL(iiL));
                hashSet3.addAll(new lLi1LL(c3715lL.f17958i1i, this.f21626IL1Iii, 1).mo473IL(iiL));
                return hashSet3;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = this.f18589iILLL1;
            if ((ill2 instanceof C3736LLlI1) && ill2.mo14037IL1iLI()) {
                C3736LLlI1 c3736LLlI1 = (C3736LLlI1) this.f18589iILLL1;
                HashSet hashSet4 = new HashSet();
                Iterator it = c3736LLlI1.f32368iIL.iterator();
                while (it.hasNext()) {
                    hashSet4.addAll(new lLi1LL((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) it.next(), this.f21626IL1Iii, 1).mo473IL(iiL));
                }
                return hashSet4;
            }
        }
        return llliI.f21656Ilil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m14904IiL(I1L11L i1l11l, Lil[] lilArr, IiL iiL) {
        if (iiL != null) {
            return iiL.f18410iILLL1;
        }
        if (i1l11l.LL()) {
            Lil[] lilArr2 = i1l11l.f21547LLl;
            int length = lilArr2.length;
            int length2 = lilArr.length;
            if (length < length2) {
                return 3;
            }
            if (length == length2) {
                int i = length - 1;
                Lil lil = lilArr[i];
                Lil lil2 = lilArr2[i];
                if (!lil.Liil1L1l(lil2) && lil2.I1IILIIL() && lil.Liil1L1l(lil2.IL1())) {
                    return 3;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m14906lIiI(LL1IL ll1il, I1L11L i1l11l) {
        Lil lil;
        if (ll1il.f18174i1iIiI != null) {
            return false;
        }
        if (!i1l11l.i1()) {
            lil = i1l11l.f361II;
        } else {
            if (i1l11l.f21552lili.mo636iiLL() != I1I.f18365i1i && ll1il.f32250iLl.m14851IL11L()) {
                return true;
            }
            lil = i1l11l.f21552lili;
        }
        return i1l11l.m519ili() != I1I.f18365i1i && lil.Ll1(i1l11l.m519ili(), -1);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append((char) 10216);
        this.f18589iILLL1.mo14032LLil(4, stringBuffer);
        stringBuffer.append(iIlL1.IL1Iii(this.f21627ILil));
        ILil(stringBuffer, this.f21626IL1Iii);
        stringBuffer.append((char) 10217);
        return stringBuffer.toString();
    }

    public static void ILL(IiL iiL, I1L11L i1l11l, Lil[] lilArr, boolean z, int i) {
        Lil lil;
        LlLI1[] llLI1ArrM501ill = i1l11l.m501ill(z);
        LIll[] lIllArrI11L = iiL.I11L(llLI1ArrM501ill);
        int length = i1l11l.f21547LLl.length;
        boolean z2 = true;
        if (i1l11l.LL()) {
            lil = i1l11l.f21547LLl[length - 1];
        } else {
            lil = null;
        }
        Lil[] lilArr2 = i1l11l.f21547LLl;
        if (i != 3) {
            z2 = false;
        }
        iiL.llliI(lilArr2, z2, lil, i1l11l);
        iiL.m14833lIiI(llLI1ArrM501ill, lIllArrI11L, i1l11l.f362i1iIiI);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static AbstractC3741ILl m14901L11I(IiL iiL, C1187il c1187il, iIlLiL iillil, lIiI liii) {
        if (iillil.mo14570iiLL()) {
            return iillil.m14660LllL(c1187il, liii);
        }
        IiL.lLi1LL lli1llM14834lIII = iiL.m14834lIII(iillil);
        try {
            return iiL.m14815L11(iillil, c1187il, liii);
        } finally {
            iiL.m14832lIIiIlL(lli1llM14834lIII, null);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Lil m14902il(Lil lil, C3742il c3742il) {
        Lil lilMo569I1L11L = lil.mo569I1L11L();
        Lil lilIL1 = lilMo569I1L11L.IL1();
        if (lilIL1.mo646l()) {
            lilIL1 = c3742il.m14942lIlii(lilIL1, false);
        }
        if (lilMo569I1L11L.I1IILIIL()) {
            return c3742il.m14958l(lilIL1, lilMo569I1L11L.mo14733L11());
        }
        return lilIL1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m14905iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill) {
        ExpressionContext expressionContextMo700llL1ii = ill.mo700llL1ii();
        if (expressionContextMo700llL1ii == ExpressionContext.VANILLA_CONTEXT) {
            this.f18589iILLL1.mo14038L(ExpressionContext.ASSIGNMENT_CONTEXT);
        }
        try {
            return ill.mo14037IL1iLI();
        } finally {
            ill.mo14038L(expressionContextMo700llL1ii);
        }
    }

    public lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, Lil lil, int i, boolean z) {
        this(ill, lil, i);
        this.f18588IiL = z;
    }
}
