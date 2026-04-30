package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import p178lLIL.IiL;
import p185lil.C3715lL;
import p185lil.C3716l;
import p185lil.IL11L;
import p185lil.IL1iLI;
import p185lil.InterfaceC1111;
import p185lil.Li1l;
import p185lil.l1IIi1;
import p185lil.lI11lLL;
import p185lil.lI1I1;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class L111 extends org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii {

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L11丨丨丨1$IL1Iii */
    public class IL1Iii extends L1IIlli.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ char[] f32238I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f32239IL1Iii;

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: LLi丨 */
        public boolean mo1377LLi(lI11lLL li11lll, C1187il c1187il) {
            return false;
        }

        public IL1Iii(char[] cArr) {
            this.f32238I1I = cArr;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: Ii丨丨Li */
        public boolean mo1355IiLi(l1IIi1 l1iii1, C1187il c1187il) {
            return this.f32238I1I != null;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: I丨丨iILI */
        public boolean mo1367IiILI(p185lil.LlLI1 llLI1, C1187il c1187il) {
            char[] cArr = this.f32238I1I;
            if (cArr != null && !p046LIIi.ILil.I11li1(cArr, llLI1.f32048I1LI11)) {
                return false;
            }
            this.f32239IL1Iii = true;
            return false;
        }

        @Override // L1IIlli.IL1Iii
        public boolean Ll11(IL11L il11l, C1187il c1187il) {
            return this.f32238I1I != null;
        }

        @Override // L1IIlli.IL1Iii
        public boolean LliLiLl(Lil lil, C1187il c1187il) {
            return this.f32238I1I != null;
        }

        @Override // L1IIlli.IL1Iii
        public boolean i1IlIiLI(iIlLiL iillil, C1187il c1187il) {
            return this.f32238I1I != null;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: i丨I1丨II */
        public boolean mo1415iI1II(C1118 c1118, C1187il c1187il) {
            return this.f32238I1I != null;
        }

        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        public boolean m14555Lii() {
            L111.this.iI(this, null);
            return this.f32239IL1Iii;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨l丨l */
        public boolean mo1475ll(IL11L il11l, IL il2) {
            return this.f32238I1I != null;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨丨1lIii */
        public boolean mo14791lIii(IL1iLI iL1iLI, C1187il c1187il) {
            return this.f32238I1I != null;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨丨LllL */
        public boolean mo1485LllL(C3716l c3716l, C1187il c1187il) {
            return this.f32238I1I != null;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L11丨丨丨1$ILil */
    public class ILil extends L1IIlli.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f32241IL1Iii;

        public ILil() {
        }

        @Override // L1IIlli.IL1Iii
        public boolean l1ILIl(p185lil.llliI lllii, C1187il c1187il) {
            if (lllii.f32048I1LI11 == null) {
                return false;
            }
            this.f32241IL1Iii = true;
            return false;
        }

        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        public boolean m14556Lii() {
            L111.this.iI(this, null);
            return this.f32241IL1Iii;
        }
    }

    /* JADX INFO: renamed from: I丨 */
    public abstract iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il);

    public abstract void LI11(C1187il c1187il, IiL iiL);

    public void LiL1(C1187il c1187il, i11LL i11ll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILL ill, iIl1il iil1il, int i, Boolean bool, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        Boolean bool2 = Boolean.TRUE;
        int i2 = bool == bool2 ? i : 0;
        NullAnnotationMatching nullAnnotationMatchingILil = NullAnnotationMatching.ILil(lil, ill.f32223LlIILI, i);
        if (!nullAnnotationMatchingILil.m14630L11I() && i2 != 0) {
            lil = lil2;
        }
        if (i2 == 2) {
            c1187il.mo559IlL1ll1().m15946LILli(ill, ill.f32223LlIILI, lil, nullAnnotationMatchingILil);
            return;
        }
        if (nullAnnotationMatchingILil.m14630L11I() || (i2 & 16) != 0) {
            if (!lil.I1() && bool == bool2) {
                C3742il c3742ilLlliI = c1187il.llliI();
                lil = c3742ilLlliI.m14957lL(lil, new Il1iLLi.ILil[]{c3742ilLlliI.m14911I()});
            }
            i11ll.m13013l1IIi1(c1187il, ill, ill.f32223LlIILI, lil, iil1il, i, nullAnnotationMatchingILil);
        }
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil Lil() {
        return null;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo14091iILilI(p178lLIL.I1I i1i) {
    }

    public boolean ill1LI1l() {
        return false;
    }

    /* JADX INFO: renamed from: i丨1I1I1l */
    public boolean mo14092i1I1I1l() {
        return false;
    }

    /* JADX INFO: renamed from: i丨ILiiLl */
    public abstract void mo14051iILiiLl(C1187il c1187il);

    public boolean l1Lll() {
        return false;
    }

    /* JADX INFO: renamed from: 丨1 */
    public abstract StringBuffer mo140651(int i, StringBuffer stringBuffer);

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static boolean m14548iI1LI(ILL ill) {
        if (ill instanceof Li1l) {
            ill = ((Li1l) ill).f17886iI1II;
        }
        return ill instanceof lI1I1;
    }

    public boolean I1(char[] cArr) {
        return new IL1Iii(cArr).m14555Lii();
    }

    public boolean I1IILIIL() {
        return new ILil().m14556Lii();
    }

    public void L1iI1(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILL ill, i11LL i11ll, iIl1il iil1il) {
        if ((ill instanceof C3715lL) && ill.mo14037IL1iLI()) {
            C3715lL c3715lL = (C3715lL) ill;
            Liil1L1l(c1187il, lil, c3715lL.f32124LIL, c3715lL.f17960lilIL, i11ll, iil1il);
            Liil1L1l(c1187il, lil, c3715lL.f17958i1i, c3715lL.f17956ILi, i11ll, iil1il);
        } else {
            if (!(ill instanceof C3736LLlI1) || !ill.mo14037IL1iLI()) {
                Liil1L1l(c1187il, lil, ill, ill.LIiiILi(iil1il, i11ll), i11ll, iil1il);
                return;
            }
            C3736LLlI1 c3736LLlI1 = (C3736LLlI1) ill;
            for (int i = 0; i < c3736LLlI1.f32368iIL.size(); i++) {
                Liil1L1l(c1187il, lil, (ILL) c3736LLlI1.f32368iIL.get(i), ((Integer) c3736LLlI1.f18324lll.get(i)).intValue(), i11ll, iil1il);
            }
        }
    }

    public final void Liil1L1l(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILL ill, int i, i11LL i11ll, iIl1il iil1il) {
        NullAnnotationMatching nullAnnotationMatchingI1I = NullAnnotationMatching.I1I(lil, ill.f32223LlIILI, null, null, i, ill, NullAnnotationMatching.CheckMode.COMPATIBLE);
        if (nullAnnotationMatchingI1I.m14632il()) {
            c1187il.mo559IlL1ll1().m15946LILli(ill, ill.f32223LlIILI, lil, nullAnnotationMatchingI1I);
            return;
        }
        if (nullAnnotationMatchingI1I.I11L()) {
            nullAnnotationMatchingI1I.mo14631lIlii(c1187il);
        }
        if (nullAnnotationMatchingI1I.m14629Ll1()) {
            i11ll.m13013l1IIi1(c1187il, ill, ill.f32223LlIILI, lil, iil1il, i, nullAnnotationMatchingI1I);
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m14549LlLiLL(C1187il c1187il, i11LL i11ll, iIl1il iil1il, I1L11L i1l11l, ILL[] illArr) {
        int i;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2;
        if (illArr != null) {
            if (c1187il.m872IiL().f19110L11I < 3342336 || !i1l11l.l1Lll()) {
                boolean zM14956ili = c1187il.llliI().m14956ili();
                int i2 = 0;
                boolean z = true;
                boolean z2 = i1l11l.f357IlL != null;
                int length = i1l11l.f21547LLl.length;
                if ((zM14956ili || z2) && i1l11l.LL()) {
                    i = length - 1;
                    lil = i1l11l.f21547LLl[i];
                    if (length != illArr.length || ((lil2 = illArr[i].f32223LlIILI) != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII && (lil.mo14733L11() != lil2.mo14733L11() || !lil2.Liil1L1l(lil)))) {
                        z = false;
                    }
                    if (!z) {
                        length--;
                    }
                } else {
                    i = -1;
                    z = false;
                    lil = null;
                }
                if (!zM14956ili) {
                    if (z2) {
                        while (i2 < length) {
                            if (i1l11l.f357IlL[i2] == Boolean.TRUE) {
                                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = i1l11l.f21547LLl[i2];
                                ILL ill = illArr[i2];
                                int iLIiiILi = ill.LIiiILi(iil1il, i11ll);
                                if (iLIiiILi != 4) {
                                    i11ll.m13013l1IIi1(c1187il, ill, ill.f32223LlIILI, lil3, iil1il, iLIiiILi, null);
                                }
                            }
                            i2++;
                        }
                        return;
                    }
                    return;
                }
                while (i2 < length) {
                    m14551iiIIi11(c1187il, i11ll, iil1il, i1l11l.f21547LLl[i2], illArr[i2], z2 ? i1l11l.f357IlL[i2] : null, i1l11l.mo503iILiiLl().f21547LLl[i2]);
                    i2++;
                }
                if (z || !(lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii)) {
                    return;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil).m14732IlLLl();
                Boolean bool = z2 ? i1l11l.f357IlL[i] : null;
                while (length < illArr.length) {
                    m14551iiIIi11(c1187il, i11ll, iil1il, lilM14732IlLLl, illArr[length], bool, i1l11l.mo503iILiiLl().f21547LLl[i]);
                    length++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m14551iiIIi11(C1187il c1187il, i11LL i11ll, iIl1il iil1il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILL ill, Boolean bool, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        if ((ill instanceof C3715lL) && ill.mo14037IL1iLI()) {
            C3715lL c3715lL = (C3715lL) ill;
            c3715lL.LiL1(c1187il, i11ll, lil, c3715lL.f32124LIL, iil1il, c3715lL.f17960lilIL, bool, lil2);
            c3715lL.LiL1(c1187il, i11ll, lil, c3715lL.f17958i1i, iil1il, c3715lL.f17956ILi, bool, lil2);
        } else {
            if (!(ill instanceof C3736LLlI1) || !ill.mo14037IL1iLI()) {
                LiL1(c1187il, i11ll, lil, ill, iil1il, ill.LIiiILi(iil1il, i11ll), bool, lil2);
                return;
            }
            C3736LLlI1 c3736LLlI1 = (C3736LLlI1) ill;
            for (int i = 0; i < c3736LLlI1.f32368iIL.size(); i++) {
                c3736LLlI1.LiL1(c1187il, i11ll, lil, (ILL) c3736LLlI1.f32368iIL.get(i), iil1il, ((Integer) c3736LLlI1.f18324lll.get(i)).intValue(), bool, lil2);
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public ExpressionContext mo700llL1ii() {
        return ExpressionContext.VANILLA_CONTEXT;
    }

    public iILLL1[] ILI1Ll(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, C1118 c1118) {
        mo14051iILiiLl(c1187il);
        return new iILLL1[]{iILLL1.f32995IL1Iii};
    }

    public boolean LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, ILL ill, AbstractC1188ili abstractC1188ili) {
        if (abstractC1188ili.LIlLi(lil, lil2)) {
            return true;
        }
        if (lil.ill1LI1l() && !lil2.ill1LI1l() && !lil2.mo14863IL1iLI() && abstractC1188ili.m872IiL().f19110L11I >= 3211264) {
            int i = lil2.f18423lilIL;
            if ((i == 26 || i == 27 || i == 28) && ill.L1ii1(lil, abstractC1188ili.llliI().m14940lIiI(lil2))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        return mo140651(i, stringBuffer);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m14550iIl1il(I1L11L i1l11l, ILL[] illArr, C1187il c1187il, IiL iiL) {
        int length;
        if (i1l11l.LL()) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
            int length2 = lilArr.length;
            int i = length2 - 1;
            for (int i2 = 0; i2 < i; i2++) {
                illArr[i2].mo14025ILI(c1187il, iiL, true);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilArr[i];
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) i1l11l.f21547LLl[i].mo569I1L11L();
            int i3 = iL1Iii.m14732IlLLl().f18423lilIL;
            if (illArr == null) {
                length = 0;
            } else {
                length = illArr.length;
            }
            if (length > length2) {
                iiL.m13795iLI(length - i);
                iiL.iIiII(iL1Iii2);
                for (int i4 = i; i4 < length; i4++) {
                    iiL.I1();
                    iiL.m13795iLI(i4 - i);
                    illArr[i4].mo14025ILI(c1187il, iiL, true);
                    iiL.LlLI1(i3, false);
                }
                return;
            }
            if (length == length2) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = illArr[i].f32223LlIILI;
                if (lil != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32458iIiII && (iL1Iii.mo14733L11() != lil.mo14733L11() || !lil.Liil1L1l(iL1Iii2))) {
                    iiL.m13795iLI(1);
                    iiL.iIiII(iL1Iii2);
                    iiL.I1();
                    iiL.m13795iLI(0);
                    illArr[i].mo14025ILI(c1187il, iiL, true);
                    iiL.LlLI1(i3, false);
                    return;
                }
                illArr[i].mo14025ILI(c1187il, iiL, true);
                return;
            }
            iiL.m13795iLI(0);
            iiL.iIiII(iL1Iii2);
            return;
        }
        if (illArr != null) {
            for (ILL ill : illArr) {
                ill.mo14025ILI(c1187il, iiL, true);
            }
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14552lIIiIlL() {
        return Lil();
    }

    public int lL(iIl1il iil1il, C1187il c1187il, int i, boolean z) {
        if ((iil1il.m12953IIiI() & 3) != 0) {
            if ((iil1il.m12953IIiI() & 1) != 0) {
                this.f18149lILiL &= Integer.MAX_VALUE;
            }
            if (iil1il == iIl1il.f31127ILil) {
                if (i < 2) {
                    c1187il.mo559IlL1ll1().m16191LiIiL(this);
                    if (z) {
                        c1187il.illl(iil1il, null, null, null);
                    }
                }
                return 2;
            }
            if (i < 1) {
                c1187il.mo559IlL1ll1().I1i(this);
                if (z) {
                    c1187il.illl(iil1il, null, null, null);
                }
            }
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m14553i11i(C1187il c1187il, i11LL i11ll, iIl1il iil1il, ILL ill) {
        long j;
        int iLIiiILi = ill.LIiiILi(iil1il, i11ll);
        boolean zM14956ili = c1187il.llliI().m14956ili();
        try {
            I1L11L i1l11lM560L1l = c1187il.m924llI11I().m560L1l();
            if (zM14956ili) {
                j = i1l11lM560L1l.f361II.f18424ILlLl;
            } else {
                j = i1l11lM560L1l.f358ilILI;
            }
            if (zM14956ili) {
                L1iI1(c1187il, i1l11lM560L1l.f361II, ill, i11ll, iil1il);
            } else if (iLIiiILi != 4 && (72057594037927936L & j) != 0) {
                i11ll.m13013l1IIi1(c1187il, ill, ill.f32223LlIILI, i1l11lM560L1l.f361II, iil1il, iLIiiILi, null);
            }
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public I1L11L m14554i11LL(C1187il c1187il, InterfaceC1111 interfaceC1111, AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        return org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14513LIl(interfaceC1111, c1187il.m929(abstractC3741ILl, lilArr, interfaceC1111), lilArr, c1187il);
    }
}
