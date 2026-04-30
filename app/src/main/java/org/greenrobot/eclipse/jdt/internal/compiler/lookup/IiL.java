package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C0018;
import Il1iLLi.C1187il;
import Il1iLLi.C1190l;
import Il1iLLi.I11L;
import Il1iLLi.I1L11L;
import Il1iLLi.IIi;
import Il1iLLi.IliLL1i;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.LIlLi;
import Il1iLLi.LIll;
import Il1iLLi.iI1LI;
import Il1iLLi.iIIi1;
import Il1iLLi.iIlL1;
import Il1iLLi.iLI;
import Il1iLLi.lIlii;
import Il1iLLi.li1Ii1i;
import Il1iLLi.llL1ii;
import Il1iLLi.llliI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3736LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.C3715lL;
import p185lil.InterfaceC1111;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public LIll[] f32437I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public InterfaceC1178LlIl f32438IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public IiL f32439ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] f32440ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public C3742il f18405ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL[] f32441Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public llliI[] f18406IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public AbstractC3741ILl f32442Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public llL1ii f32443LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Set f18408Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List f18409L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f18410iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC1188ili f18411lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public llL1ii f18412lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public llL1ii f18413llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public llL1ii f18414lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f18415il;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f18407IiL = 0;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public boolean f32444iIi1 = false;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Runnable f32445iIlLiL = null;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f32436I11li1 = 0;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL$I1I */
    public class I1I implements li1Ii1i {

        /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
        public final /* synthetic */ llL1ii f32446ILiL;

        @Override // Il1iLLi.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public boolean mo603lLi1LL() {
            return false;
        }

        public I1I(llL1ii lll1ii) {
            this.f32446ILiL = lll1ii;
        }

        @Override // Il1iLLi.li1Ii1i
        public Lil IL1Iii(LlLI1 llLI1) {
            Lil lilLL1IL;
            return (!(llLI1 instanceof LIll) || (lilLL1IL = this.f32446ILiL.LL1IL((LIll) llLI1, IiL.this.f18405ILl)) == null) ? llLI1 : lilLL1IL;
        }

        @Override // Il1iLLi.li1Ii1i
        public C3742il Ilil() {
            return IiL.this.f18405ILl;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL$IL1Iii */
    public class IL1Iii implements li1Ii1i {

        /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
        public final /* synthetic */ llL1ii f32448I1LI11;

        /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
        public final /* synthetic */ int f32449ILiL;

        /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
        public final /* synthetic */ lIlii[] f18416Li;

        /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
        public final /* synthetic */ LIll[] f18417lILiL;

        @Override // Il1iLLi.li1Ii1i
        public Lil IL1Iii(LlLI1 llLI1) {
            for (int i = 0; i < this.f32449ILiL; i++) {
                if (Lil.m14849iI1iI(this.f18417lILiL[i], llLI1)) {
                    return this.f18416Li[i];
                }
            }
            if (llLI1 instanceof LIll) {
                Lil lilLL1IL = this.f32448I1LI11.LL1IL((LIll) llLI1, null);
                if (lilLL1IL != null) {
                    return lilLL1IL;
                }
            }
            return llLI1;
        }

        @Override // Il1iLLi.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public boolean mo603lLi1LL() {
            return false;
        }

        public IL1Iii(int i, LIll[] lIllArr, lIlii[] liliiArr, llL1ii lll1ii) {
            this.f32449ILiL = i;
            this.f18417lILiL = lIllArr;
            this.f18416Li = liliiArr;
            this.f32448I1LI11 = lll1ii;
        }

        @Override // Il1iLLi.li1Ii1i
        public C3742il Ilil() {
            return IiL.this.f18405ILl;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL$ILil */
    public class ILil implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(Lil lil, Lil lil2) {
            int i = lil.f18423lilIL;
            int i2 = lil2.f18423lilIL;
            if (i < i2) {
                return -1;
            }
            return i == i2 ? 0 : 1;
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL$I丨L, reason: invalid class name */
    public interface IL {
        boolean IL1Iii() throws InferenceFailureException;
    }

    public IiL(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr, InterfaceC1178LlIl interfaceC1178LlIl, IiL iiL) {
        this.f18411lIiI = abstractC1188ili;
        this.f18405ILl = abstractC1188ili.llliI();
        this.f32442Lil = abstractC1188ili.lL();
        this.f32440ILil = illArr;
        this.f32438IL1Iii = interfaceC1178LlIl;
        this.f32439ILL = iiL;
        if (interfaceC1178LlIl instanceof InterfaceC1111) {
            abstractC1188ili.m890iILLL1().I1LilL((InterfaceC1111) interfaceC1178LlIl);
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static lIiI m14804LlLiLL(Lil lil) {
        lIiI liii;
        Lil[] lilArr;
        if (lil != null && lil.mo507llL1ii() == 260 && (lilArr = (liii = (lIiI) lil).f18586LlI1) != null) {
            for (Lil lil2 : lilArr) {
                if (lil2.mo574LllI11()) {
                    return liii;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static boolean m14806li11(InterfaceC1178LlIl interfaceC1178LlIl, InterfaceC1178LlIl interfaceC1178LlIl2) {
        if (interfaceC1178LlIl == interfaceC1178LlIl2) {
            return true;
        }
        return interfaceC1178LlIl != null && interfaceC1178LlIl2 != null && interfaceC1178LlIl.I1I() == interfaceC1178LlIl2.I1I() && interfaceC1178LlIl.mo7031() == interfaceC1178LlIl2.mo7031();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final boolean m14808I1L11L(Map map, llliI lllii, llliI lllii2, Set set, Set set2) {
        Set set3;
        if (lllii == lllii2) {
            set2.add(lllii);
            return true;
        }
        if (set.add(lllii) && (set3 = (Set) map.get(lllii)) != null) {
            Iterator it = set3.iterator();
            while (it.hasNext()) {
                Map map2 = map;
                llliI lllii3 = lllii2;
                Set set4 = set;
                Set set5 = set2;
                if (m14808I1L11L(map2, (llliI) it.next(), lllii3, set4, set5)) {
                    set5.add(lllii);
                    return true;
                }
                map = map2;
                lllii2 = lllii3;
                set = set4;
                set2 = set5;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public LIll[] m14811ILl(Lil[] lilArr) {
        int length;
        int length2 = lilArr.length;
        LIll[] lIllArr = new LIll[length2];
        LIll[] lIllArr2 = new LIll[length2];
        int i = 0;
        for (int i2 = 0; i2 < lilArr.length; i2++) {
            Lil lil = lilArr[i2];
            if (lil instanceof LIll) {
                lIllArr[i2] = (LIll) lil;
            } else {
                LIll lIllI1IlIiLI = LIll.i1IlIiLI(lil, i2, this.f32438IL1Iii, this.f18411lIiI, this.f32442Lil, false);
                lIllArr[i2] = lIllI1IlIiLI;
                lIllArr2[i] = lIllI1IlIiLI;
                i++;
            }
        }
        if (i > 0) {
            LIll[] lIllArr3 = this.f32437I1I;
            if (lIllArr3 != null) {
                length = lIllArr3.length;
                LIll[] lIllArr4 = new LIll[length + i];
                this.f32437I1I = lIllArr4;
                System.arraycopy(lIllArr3, 0, lIllArr4, 0, length);
            } else {
                this.f32437I1I = new LIll[i];
                length = 0;
            }
            System.arraycopy(lIllArr2, 0, this.f32437I1I, length, i);
        }
        return lIllArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        r5.f18406IL = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0021, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L1iI1() {
        /*
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            Il1iLLi.llliI[] r2 = r5.f18406IL
            r3 = 0
            if (r2 == 0) goto L1e
            int r4 = r2.length
            if (r1 < r4) goto Lb
            goto L1e
        Lb:
            r4 = r2[r1]
            if (r4 != 0) goto L10
            goto L1b
        L10:
            r2[r1] = r3
            Il1iLLi.ll丨L1ii r2 = r5.f18414lLi1LL
            boolean r2 = r2.m789L11(r5, r4)
            if (r2 != 0) goto L1b
            return r0
        L1b:
            int r1 = r1 + 1
            goto L2
        L1e:
            r5.f18406IL = r3
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL.L1iI1():boolean");
    }

    public final Lil LLL(Lil[] lilArr) {
        AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[lilArr.length];
        for (int i = 0; i < lilArr.length; i++) {
            Lil lil = lilArr[i];
            if (!(lil instanceof AbstractC3741ILl)) {
                return null;
            }
            abstractC3741ILlArr[i] = (AbstractC3741ILl) lil;
        }
        C0018 c0018 = (C0018) this.f18405ILl.m14960LLlI1(abstractC3741ILlArr);
        if (AbstractC3741ILl.ii(c0018.f526IIL)) {
            return c0018;
        }
        return null;
    }

    public llL1ii LiL1() {
        return Liil1L1l(false);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final iIlL1 m14819Ll1(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr, I1L11L i1l11l, IIi iIi) {
        int i = 0;
        if (illArr != null) {
            int i2 = 0;
            while (i < illArr.length) {
                iIlL1 iill1M14842il = m14842il(illArr[i], iIi.I1I(iIi, m14807iILLl(i1l11l.f21547LLl, i, i1l11l.LL())), i1l11l, iIi);
                C1190l c1190l = iIlL1.f447IL;
                if (iill1M14842il == c1190l) {
                    return c1190l;
                }
                if (iill1M14842il == iIlL1.f21625I1I) {
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            return iIlL1.f21625I1I;
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final LIll[] m14821L11I(Lil[] lilArr) {
        int length = lilArr.length;
        if (length == 0) {
            if (this.f32437I1I == null) {
                this.f32437I1I = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18367lIliI;
            }
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18367lIliI;
        }
        LIll[] lIllArr = new LIll[length];
        for (int i = 0; i < length; i++) {
            lIllArr[i] = LIll.i1IlIiLI(lilArr[i], i, this.f32438IL1Iii, this.f18411lIiI, this.f32442Lil, true);
        }
        m14814IiL(lIllArr);
        return lIllArr;
    }

    public final Boolean iI(Lil lil, Lil lil2, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill) {
        if (lil.mo579iliiL(true) && lil2.mo579iliiL(true)) {
            return ill.mo14148LIIlL(lil, lil2, this.f18411lIiI) ? Boolean.TRUE : Boolean.FALSE;
        }
        if (!lil2.mo14779iILiiLl(this.f18411lIiI)) {
            return null;
        }
        Lil lilM14868l1L = lil2.m14868l1L();
        if (!lil.mo14779iILiiLl(this.f18411lIiI) || LI11(lil, lilM14868l1L) || m14824iIl1il(lil, lilM14868l1L)) {
            return null;
        }
        if (lil instanceof C0018) {
            AbstractC3741ILl[] abstractC3741ILlArr = ((C0018) lil).f526IIL;
            for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArr) {
                if (!LI11(abstractC3741ILl, lilM14868l1L)) {
                    for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArr) {
                        if (m14824iIl1il(abstractC3741ILl2, lilM14868l1L)) {
                            return null;
                        }
                    }
                }
            }
            return null;
        }
        I1L11L i1l11lMo770iiIIi11 = lil.mo773LLlI1(this.f18411lIiI, ill.f32219ilIlIiI, ill.f32218ILiL).mo770iiIIi11(this.f18411lIiI, false);
        Lil[] lilArr = i1l11lMo770iiIIi11.f21547LLl;
        Lil lil3 = i1l11lMo770iiIIi11.i1() ? i1l11lMo770iiIIi11.f21552lili : i1l11lMo770iiIIi11.f361II;
        I1L11L i1l11lMo770iiIIi112 = lil2.mo770iiIIi11(this.f18411lIiI, true);
        return Boolean.valueOf(m14836llL1ii(ill, lilArr, lil3, i1l11lMo770iiIIi112.f21547LLl, i1l11lMo770iiIIi112.i1() ? i1l11lMo770iiIIi112.f21552lili : i1l11lMo770iiIIi112.f361II));
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public Lil[] m14831l1IIi1(Lil[] lilArr) {
        Lil[] lilArr2 = new Lil[lilArr.length];
        int i = 0;
        while (true) {
            LIll[] lIllArr = this.f32437I1I;
            if (i >= lIllArr.length) {
                return lilArr2;
            }
            Lil lilLL1IL = this.f18414lLi1LL.LL1IL(lIllArr[i], this.f18405ILl);
            if (lilLL1IL != null) {
                lilArr2[i] = lilLL1IL;
            } else {
                lilArr2[i] = lilArr[i];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m14833lIiI(Lil[] lilArr, LIll[] lIllArr, AbstractC3741ILl[] abstractC3741ILlArr) {
        for (int i = 0; i < lilArr.length; i++) {
            Lil lil = lilArr[i];
            int i2 = 0;
            while (true) {
                if (i2 < abstractC3741ILlArr.length) {
                    if (Lil.m14849iI1iI(lil, abstractC3741ILlArr[i2])) {
                        this.f18414lLi1LL.f21657I1I.add(lIllArr[i].mo609LLil());
                        break;
                    }
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m14835lIlii() {
        this.f32443LlLI1 = null;
        this.f18414lLi1LL = null;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final boolean m14841i11LL(lIlii lilii, Lil[] lilArr) {
        if (lilArr.length == 1) {
            return lilii.ILiL(lilArr, this.f32442Lil);
        }
        Lil[] lilArrM859iILiiLl = AbstractC1188ili.m859iILiiLl(lilArr, this.f18411lIiI, this.f18405ILl);
        if (lilArrM859iILiiLl == null) {
            return false;
        }
        if (lilii.f439LL1L11 != null) {
            for (Lil lil : lilArrM859iILiiLl) {
                if (!lilii.f439LL1L11.Liil1L1l(lil)) {
                    return false;
                }
            }
        }
        m14805i1I1I1l(lilArrM859iILiiLl);
        return lilii.ILiL(lilArrM859iILiiLl, this.f32442Lil);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Lil[] m14848(LlLI1[] llLI1Arr, InterfaceC1178LlIl interfaceC1178LlIl, llL1ii lll1ii) {
        Lil lilM796LlLLL;
        Lil[] lilArr = new Lil[llLI1Arr.length];
        IiL iiL = this.f32439ILL;
        LIll[] lIllArr = (iiL == null || iiL.f18407IiL >= 2) ? null : iiL.f32437I1I;
        for (int i = 0; i < llLI1Arr.length; i++) {
            int i2 = 0;
            while (true) {
                LIll[] lIllArr2 = this.f32437I1I;
                if (i2 >= lIllArr2.length) {
                    break;
                }
                LIll lIll = lIllArr2[i2];
                if (!m14806li11(lIll.f402LL1L11, interfaceC1178LlIl) || !Lil.m14849iI1iI(lIll.f398I1ILII1, llLI1Arr[i])) {
                    i2++;
                } else if (lIllArr == null || (lilM796LlLLL = lll1ii.m796LlLLL(lIll, lIllArr)) == null) {
                    lilArr[i] = lll1ii.LL1IL(lIll, this.f18405ILl);
                } else {
                    lilArr[i] = lilM796LlLLL;
                }
            }
            if (lilArr[i] == null) {
                return null;
            }
        }
        return lilArr;
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public LIll[] f32451I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public InterfaceC1178LlIl f32452IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] f32453ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f32454Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f18418IL;

        public lLi1LL(InterfaceC1178LlIl interfaceC1178LlIl, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr, LIll[] lIllArr, int i, boolean z) {
            this.f32452IL1Iii = interfaceC1178LlIl;
            this.f32453ILil = illArr;
            this.f32451I1I = lIllArr;
            this.f18418IL = i;
            this.f32454Ilil = z;
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static void m14803LIl(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public static void m14805i1I1I1l(Lil[] lilArr) {
        Arrays.sort(lilArr, new ILil());
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static Lil m14807iILLl(Lil[] lilArr, int i, boolean z) {
        if (z) {
            if (i >= lilArr.length - 1) {
                return ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilArr[lilArr.length - 1]).m14732IlLLl();
            }
        } else if (i >= lilArr.length) {
            return null;
        }
        return lilArr[i];
    }

    public LIll[] I11L(LlLI1[] llLI1Arr) {
        if (this.f18414lLi1LL == null) {
            this.f18414lLi1LL = new llL1ii();
        }
        if (llLI1Arr == null) {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18367lIliI;
        }
        LIll[] lIllArrM14821L11I = m14821L11I(llLI1Arr);
        this.f18414lLi1LL.m788IiL(this, llLI1Arr, lIllArrM14821L11I);
        return lIllArrM14821L11I;
    }

    public void I1IILIIL(llL1ii lll1ii) {
        List list = this.f18409L11I;
        if (list != null) {
            int size = list.size();
            li1Ii1i li1ii1iM14813IIi = m14813IIi(lll1ii);
            for (int i = 0; i < size; i++) {
                C1190l c1190l = (C1190l) this.f18409L11I.get(i);
                Lil lil = c1190l.f21626IL1Iii;
                Lil lil2 = c1190l.f515iILLL1;
                if (!lil.mo579iliiL(true)) {
                    AbstractC1188ili.m858i1lL1l(li1ii1iM14813IIi, lil);
                }
                if (!lil2.mo579iliiL(true)) {
                    AbstractC1188ili.m858i1lL1l(li1ii1iM14813IIi, lil2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Il1iLLi.llL1ii m14809IIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r11, Il1iLLi.InterfaceC1178LlIl r12, Il1iLLi.I1L11L r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL.m14809IIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.LlIl丨, Il1iLLi.I1L丨11L):Il1iLLi.ll丨L1ii");
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean m14810ILLIi(llL1ii lll1ii) {
        if (this.f32437I1I == null) {
            return true;
        }
        int i = 0;
        while (true) {
            LIll[] lIllArr = this.f32437I1I;
            if (i >= lIllArr.length) {
                return true;
            }
            if (!lll1ii.m806iILLl(lIllArr[i])) {
                return false;
            }
            i++;
        }
    }

    public final boolean Ilil(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr, Set set, I1L11L i1l11l, int i, InterfaceC1178LlIl interfaceC1178LlIl) {
        Lil[] lilArrM148391;
        I1L11L i1l11l2 = i1l11l;
        if (illArr != null) {
            int length = illArr.length;
            int length2 = i1l11l2.f21547LLl.length;
            if (i1l11l2.LL()) {
                if (length < length2 - 1) {
                    return false;
                }
            } else if (length != length2) {
                return false;
            }
            if (i == 1 || i == 2) {
                lilArrM148391 = i1l11l2.f21547LLl;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("Unexpected checkKind " + this.f18410iILLL1);
                }
                lilArrM148391 = m148391(i1l11l2.f21547LLl, length);
            }
            Lil[] lilArr = lilArrM148391;
            int i2 = 0;
            while (i2 < length) {
                Lil lil = lilArr[Math.min(i2, length2 - 1)];
                IIi iIi = new IIi(this.f18405ILl, this.f32437I1I, interfaceC1178LlIl);
                if (!m14837lLi1LL(illArr[i2], set, lil, iIi.I1I(iIi, lil), i1l11l2)) {
                    return false;
                }
                i2++;
                i1l11l2 = i1l11l;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final llliI m14812I(Set set) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll;
        HashMap map = new HashMap();
        HashSet<llliI> hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            llliI lllii = (llliI) it.next();
            Collection collectionMo473IL = lllii.mo473IL(this);
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                llliI lllii2 = (llliI) it2.next();
                if (lllii2 != lllii && m14844l(collectionMo473IL, lllii2.Ilil(this))) {
                    Set hashSet2 = (Set) map.get(lllii);
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet();
                        map.put(lllii, hashSet2);
                    }
                    hashSet2.add(lllii2);
                    HashSet hashSet3 = new HashSet();
                    if (m14808I1L11L(map, lllii2, lllii, new HashSet(), hashSet3)) {
                        hashSet.addAll(hashSet3);
                    }
                }
            }
        }
        HashSet hashSet4 = new HashSet(set);
        hashSet4.removeAll(hashSet);
        HashSet hashSet5 = new HashSet();
        for (llliI lllii3 : hashSet) {
            Collection collectionMo473IL2 = lllii3.mo473IL(this);
            Iterator it3 = hashSet4.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    hashSet5.add(lllii3);
                    break;
                }
                if (m14844l(collectionMo473IL2, ((llliI) it3.next()).Ilil(this))) {
                    break;
                }
            }
        }
        Set<llliI> set2 = hashSet5.isEmpty() ? set : hashSet5;
        HashSet<Object> hashSet6 = new HashSet();
        for (llliI lllii4 : set2) {
            if (lllii4 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) {
                hashSet6.add(lllii4);
            }
        }
        if (!hashSet6.isEmpty()) {
            Map map2 = new HashMap();
            for (Object obj : hashSet6) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll2 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) obj;
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = lli1ll2.f18589iILLL1;
                for (Object obj2 : hashSet6) {
                    if (obj != obj2) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll3 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) obj2;
                        if (m148471(ill, lli1ll3.f18589iILLL1) && ((lli1ll = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) map2.get(obj2)) == null || m148471(lli1ll.f18589iILLL1, ill))) {
                            map2.put(lli1ll3, lli1ll2);
                        }
                    }
                }
            }
            Map map3 = new HashMap();
            for (Map.Entry entry : map2.entrySet()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll4 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) entry.getValue();
                Set hashSet7 = (Set) map3.get(lli1ll4);
                if (hashSet7 == null) {
                    hashSet7 = new HashSet();
                    map3.put(lli1ll4, hashSet7);
                }
                hashSet7.add((org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) entry.getKey());
            }
            int i = -1;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll5 = null;
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll6 : map3.keySet()) {
                int iI1 = I1(lli1ll6, map2, map3);
                if (iI1 > i) {
                    lli1ll5 = lli1ll6;
                    i = iI1;
                }
            }
            if (lli1ll5 != null) {
                return lli1ll5;
            }
            set2 = hashSet6;
        }
        if (set2.isEmpty()) {
            throw new IllegalStateException("cannot pick constraint from cyclic set");
        }
        return (llliI) set2.iterator().next();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final li1Ii1i m14813IIi(llL1ii lll1ii) {
        return new I1I(lll1ii);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m14814IiL(LIll[] lIllArr) {
        LIll[] lIllArr2 = this.f32437I1I;
        if (lIllArr2 == null || lIllArr2.length == 0) {
            this.f32437I1I = lIllArr;
            return;
        }
        int length = lIllArr.length;
        int length2 = lIllArr2.length;
        LIll[] lIllArr3 = new LIll[length + length2];
        this.f32437I1I = lIllArr3;
        System.arraycopy(lIllArr2, 0, lIllArr3, 0, length2);
        System.arraycopy(lIllArr, 0, this.f32437I1I, length2, length);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final Set m14816L111(Set set, Set set2, List list) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            llliI lllii = (llliI) it.next();
            Iterator it2 = lllii.mo473IL(this).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    hashSet.add(lllii);
                    break;
                }
                if (LlLI1((LIll) it2.next(), set2, list)) {
                    break;
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public I1L11L m14817LIll(Lil lil, I1L11L i1l11l) {
        if (lil != null && !(i1l11l.mo503iILiiLl() instanceof iLI)) {
            Lil lil2 = i1l11l.f361II;
            if ((lil2 instanceof AbstractC3741ILl) || (lil2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii)) {
                if (!lil.mo579iliiL(true)) {
                    return null;
                }
                if (this.f18405ILl.m14942lIlii(i1l11l.f361II.mo569I1L11L(), false).Liil1L1l(lil)) {
                    return i1l11l;
                }
            }
        }
        LIlLi lIlLi = new LIlLi(i1l11l, i1l11l.f360ILlLl, i1l11l.f21547LLl, 23);
        if (lil == null) {
            lil = i1l11l.f361II;
        }
        lIlLi.f361II = lil;
        lIlLi.f397iLLILi = this;
        return lIlLi;
    }

    public lLi1LL LL1IL(InterfaceC1178LlIl interfaceC1178LlIl, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr) {
        lLi1LL lli1ll = new lLi1LL(this.f32438IL1Iii, this.f32440ILil, this.f32437I1I, this.f18410iILLL1, this.f18415il);
        this.f32437I1I = null;
        this.f32440ILil = illArr;
        this.f32438IL1Iii = interfaceC1178LlIl;
        this.f18415il = false;
        return lli1ll;
    }

    public Set Lil(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((llliI) it.next()).Ilil(this));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m14818LlIl(I1L11L i1l11l, Lil[] lilArr, boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL.ILL(this, i1l11l, lilArr, z, this.f18410iILLL1);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public int m14820L1l(I1L11L i1l11l, Lil[] lilArr) {
        int iLIiiILi = this.f18411lIiI.LIiiILi(i1l11l, lilArr);
        if (iLIiiILi != 1) {
            return iLIiiILi != 2 ? 1 : 3;
        }
        return 2;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public IIi m14822LlLLL(IIi iIi, InterfaceC1111 interfaceC1111, I1L11L i1l11l) {
        IiL iiLI11li1;
        return (!(i1l11l instanceof Ll1) || (iiLI11li1 = interfaceC1111.I11li1((iI1LI) i1l11l)) == null) ? iIi : iIi.m601IiL(iiLI11li1);
    }

    public boolean i1() {
        return this.f18410iILLL1 == 3;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean m14823iI1iI(I1L11L i1l11l, I1L11L i1l11l2, boolean z, boolean z2) {
        if (z != z2) {
            return z2;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = this.f32440ILil;
        int length = illArr == null ? 0 : illArr.length;
        LlLI1[] llLI1ArrM519ili = i1l11l2.m519ili();
        Lil[] lilArr = i1l11l.f21547LLl;
        int length2 = i1l11l2.f21547LLl.length;
        Lil[] lilArr2 = new Lil[length2];
        I11L(llLI1ArrM519ili);
        for (int i = 0; i < length2; i++) {
            lilArr2[i] = m14825iI1LI(i1l11l2.f21547LLl[i]);
        }
        for (int i2 = 0; i2 < length; i2++) {
            try {
                Lil lilM14807iILLl = m14807iILLl(lilArr, i2, z);
                Lil lilM14807iILLl2 = m14807iILLl(lilArr2, i2, z);
                Boolean boolII = iI(lilM14807iILLl, lilM14807iILLl2, this.f32440ILil[i2]);
                if (boolII == Boolean.FALSE) {
                    return false;
                }
                if (boolII == null && !lL(C1190l.m944L11I(lilM14807iILLl, lilM14807iILLl2, 2))) {
                    return false;
                }
            } catch (InferenceFailureException unused) {
                return false;
            }
        }
        if (length2 != length + 1 || lL(C1190l.m944L11I(m14807iILLl(lilArr, length, true), m14807iILLl(lilArr2, length, true), 2))) {
            return LiL1() != null;
        }
        return false;
    }

    public final boolean iIi1(IiL iiL) {
        if (iiL == null) {
            return false;
        }
        if (this.f18408Ll1 == null) {
            this.f18408Ll1 = new HashSet();
        }
        return this.f18408Ll1.add(iiL);
    }

    public final boolean iIilII1(Lil lil, I1L11L i1l11l) {
        if (!(lil instanceof LlLI1)) {
            return false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i = ((LlLI1) lil).f18426IIL;
        if (i1i == i1l11l) {
            return true;
        }
        return i1l11l.i1() && i1i == i1l11l.f21552lili;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public Lil m14825iI1LI(Lil lil) {
        IIi iIi = new IIi(this);
        return iIi.I1I(iIi, lil);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m14827iILilI() {
        m14828iiIIi11(this.f32439ILL);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m14828iiIIi11(final IiL iiL) {
        if (iiL == null || iiL.f18407IiL < 1) {
            return;
        }
        final boolean z = iiL.f32438IL1Iii instanceof InterfaceC1111;
        final llL1ii lll1iiI11li1 = this.f18414lLi1LL;
        if (z) {
            lll1iiI11li1 = lll1iiI11li1.I11li1();
        }
        Runnable runnable = new Runnable() { // from class: Il1iLLi.丨丨
            @Override // java.lang.Runnable
            public final void run() {
                IiL.IL1Iii(this.f518ill, iiL, lll1iiI11li1, z);
            }
        };
        if (z) {
            this.f32445iIlLiL = runnable;
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m14829ili11() {
        llL1ii lll1ii = this.f18412lIlii;
        if (lll1ii != null) {
            this.f18414lLi1LL.m804lLi1LL(lll1ii, this.f18405ILl);
            this.f18412lIlii = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        return r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0185 A[LOOP:3: B:50:0x00ce->B:92:0x0185, LOOP_END] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Il1iLLi.llL1ii ill1LI1l(Il1iLLi.LIll[] r19) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL.ill1LI1l(Il1iLLi.LI丨丨l丨l[]):Il1iLLi.ll丨L1ii");
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Set m14830ill(llL1ii lll1ii, LIll[] lIllArr) {
        HashSet<LIll> hashSet = new HashSet();
        HashMap map = new HashMap();
        for (LIll lIll : lIllArr) {
            HashSet hashSet2 = new HashSet();
            m14826iILLL1(lll1ii, hashSet2, lIll);
            map.put(lIll, hashSet2);
            hashSet.addAll(hashSet2);
        }
        int i = Integer.MAX_VALUE;
        Set set = null;
        for (LIll lIll2 : hashSet) {
            if (!lll1ii.m806iILLl(lIll2)) {
                Set hashSet3 = (Set) map.get(lIll2);
                if (hashSet3 == null) {
                    hashSet3 = new HashSet();
                    m14826iILLL1(lll1ii, hashSet3, lIll2);
                }
                int size = hashSet3.size();
                if (size == 1) {
                    return hashSet3;
                }
                if (size < i) {
                    i = size;
                    set = hashSet3;
                }
            }
        }
        return set;
    }

    public boolean l1Lll(Lil[] lilArr, Lil[] lilArr2) {
        if (lilArr == null) {
            return true;
        }
        for (int i = 0; i < lilArr.length; i++) {
            try {
                if (!lL(C1190l.m944L11I(lilArr[i], lilArr2[i], 4))) {
                    return false;
                }
            } catch (InferenceFailureException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public lLi1LL m14834lIII(iIlLiL iillil) {
        lLi1LL lli1ll = new lLi1LL(this.f32438IL1Iii, this.f32440ILil, this.f32437I1I, this.f18410iILLL1, this.f18415il);
        this.f32437I1I = null;
        this.f32440ILil = null;
        this.f18415il = false;
        return lli1ll;
    }

    public boolean lL(llliI lllii) {
        return this.f18414lLi1LL.m789L11(this, lllii);
    }

    public final lIlii llI(LIll lIll) {
        int i = this.f32436I11li1;
        this.f32436I11li1 = i + 1;
        char[] cArrILL = p046LIIi.ILil.ILL("Z".toCharArray(), '#', String.valueOf(i).toCharArray(), '-', lIll.f32434iIL);
        InterfaceC1178LlIl interfaceC1178LlIl = this.f32438IL1Iii;
        int iI1I = interfaceC1178LlIl != null ? interfaceC1178LlIl.I1I() : 0;
        InterfaceC1178LlIl interfaceC1178LlIl2 = this.f32438IL1Iii;
        return new lIlii(this.f18411lIiI.m922lL(), cArrILL, lIll.f398I1ILII1.mo520lL(), iI1I, interfaceC1178LlIl2 != null ? interfaceC1178LlIl2.mo7031() : 0, i, this.f18405ILl);
    }

    public void llliI(Lil[] lilArr, boolean z, Lil lil, I1L11L i1l11l) {
        int length;
        boolean z2;
        int i;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = this.f32440ILil;
        if (illArr == null) {
            return;
        }
        int i2 = 1;
        int length2 = z ? lilArr.length - 1 : Math.min(lilArr.length, illArr.length);
        int length3 = z ? this.f32440ILil.length : length2;
        llliI[] llliiArr = this.f18406IL;
        if (llliiArr == null) {
            this.f18406IL = new llliI[length3];
            z2 = true;
            length = 0;
        } else {
            length = llliiArr.length;
            length3 += length;
            llliI[] llliiArr2 = new llliI[length3];
            this.f18406IL = llliiArr2;
            System.arraycopy(llliiArr, 0, llliiArr2, 0, length);
            z2 = false;
        }
        int i3 = 0;
        while (i3 < length2) {
            Lil lilM14825iI1LI = m14825iI1LI(lilArr[i3]);
            if (this.f32440ILil[i3].mo14202LL(lilArr[i3], i1l11l)) {
                this.f18406IL[length] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL(this.f32440ILil[i3], lilM14825iI1LI, i2, false);
                length++;
            } else if (!iIilII1(lilArr[i3], i1l11l)) {
                this.f18406IL[length] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL(this.f32440ILil[i3], lilM14825iI1LI, 8);
                length++;
            }
            i3++;
            i2 = 1;
        }
        if (z && (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii)) {
            Lil lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil).m14732IlLLl();
            Lil lilM14825iI1LI2 = m14825iI1LI(lilM14732IlLLl);
            while (true) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr2 = this.f32440ILil;
                if (length2 >= illArr2.length) {
                    break;
                }
                if (illArr2[length2].mo14202LL(lilM14732IlLLl, i1l11l)) {
                    i = length + 1;
                    this.f18406IL[length] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL(this.f32440ILil[length2], lilM14825iI1LI2, i2, false);
                } else if (iIilII1(lilM14732IlLLl, i1l11l)) {
                    length2++;
                } else {
                    i = length + 1;
                    this.f18406IL[length] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL(this.f32440ILil[length2], lilM14825iI1LI2, 8);
                }
                length = i;
                length2++;
            }
        }
        if (length == 0) {
            this.f18406IL = llliI.f457lLi1LL;
        } else if (length < length3) {
            llliI[] llliiArr3 = this.f18406IL;
            llliI[] llliiArr4 = new llliI[length];
            this.f18406IL = llliiArr4;
            System.arraycopy(llliiArr3, 0, llliiArr4, 0, length);
        }
        if (z2) {
            llliI[] llliiArr5 = this.f18406IL;
            int length4 = llliiArr5.length;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL[] lli1llArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL[length4];
            this.f32441Ilil = lli1llArr;
            System.arraycopy(llliiArr5, 0, lli1llArr, 0, length4);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m14836llL1ii(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, Lil[] lilArr, Lil lil, Lil[] lilArr2, Lil lil2) {
        Lil lil3;
        Lil lil4;
        Lil lil5;
        Lil lil6 = lil2;
        if (ill instanceof iIlLiL) {
            iIlLiL iillil = (iIlLiL) ill;
            if (!iillil.mo14570iiLL()) {
                int i = 0;
                while (i < lilArr.length) {
                    Lil lil7 = lil6;
                    if (!lL(C1190l.m944L11I(lilArr[i], lilArr2[i], 4))) {
                        return false;
                    }
                    i++;
                    lil6 = lil7;
                }
                if (lil6.f18423lilIL == 6) {
                    return true;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrM14648LI1l = iillil.m14648LI1l();
                if (illArrM14648LI1l == org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL.f32220ii1IlLLL) {
                    lil3 = lil6;
                } else {
                    if (lil.mo14779iILiiLl(this.f18411lIiI) && lil6.mo14779iILiiLl(this.f18411lIiI) && !lil.Liil1L1l(lil6) && !lil6.Liil1L1l(lil)) {
                        int i2 = 0;
                        while (i2 < illArrM14648LI1l.length) {
                            Lil lil8 = lil6;
                            if (!m14836llL1ii(illArrM14648LI1l[i2], lilArr, lil, lilArr2, lil6)) {
                                return false;
                            }
                            i2++;
                            lil6 = lil8;
                        }
                        return true;
                    }
                    lil3 = lil6;
                    if (lil.m14854Li1IL1() && !lil3.m14854Li1IL1()) {
                        for (int i3 = 0; i3 < illArrM14648LI1l.length; i3++) {
                            if (!illArrM14648LI1l[i3].mo14037IL1iLI() && ((lil5 = illArrM14648LI1l[i3].f32223LlIILI) == null || lil5.m14854Li1IL1())) {
                            }
                        }
                        return true;
                    }
                    if (lil3.m14854Li1IL1() && !lil.m14854Li1IL1()) {
                        for (int i4 = 0; i4 < illArrM14648LI1l.length; i4++) {
                            if ((!illArrM14648LI1l[i4].mo14037IL1iLI() && (lil4 = illArrM14648LI1l[i4].f32223LlIILI) != null && !lil4.m14854Li1IL1()) || illArrM14648LI1l[i4].mo14037IL1iLI()) {
                            }
                        }
                        return true;
                    }
                }
                return lL(C1190l.m944L11I(lil, lil3, 2));
            }
        }
        if (ill instanceof LL1IL) {
            LL1IL ll1il = (LL1IL) ill;
            if (ll1il.mo14531llI11I()) {
                for (int i5 = 0; i5 < lilArr.length; i5++) {
                    if (!lL(C1190l.m944L11I(lilArr[i5], lilArr2[i5], 4))) {
                        return false;
                    }
                }
                if (lil6.f18423lilIL == 6) {
                    return true;
                }
                I1L11L i1l11lM14559IlILil = ll1il.m14559IlILil();
                Lil lil9 = i1l11lM14559IlILil.i1() ? i1l11lM14559IlILil.f21552lili : i1l11lM14559IlILil.f361II;
                if (lil.m14854Li1IL1() && !lil6.m14854Li1IL1() && lil9.m14854Li1IL1()) {
                    return true;
                }
                if (!lil6.m14854Li1IL1() || lil.m14854Li1IL1() || lil9.m14854Li1IL1()) {
                    return lL(C1190l.m944L11I(lil, lil6, 2));
                }
                return true;
            }
        }
        if (ill instanceof C3715lL) {
            C3715lL c3715lL = (C3715lL) ill;
            return m14836llL1ii(c3715lL.f32124LIL, lilArr, lil, lilArr2, lil6) && m14836llL1ii(c3715lL.f17958i1i, lilArr, lil, lilArr2, lil2);
        }
        if (ill instanceof C3736LLlI1) {
            Iterator it = ((C3736LLlI1) ill).f32368iIL.iterator();
            while (it.hasNext()) {
                if (!m14836llL1ii((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) it.next(), lilArr, lil, lilArr2, lil2)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m14837lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, Set set, Lil lil, Lil lil2, I1L11L i1l11l) {
        InterfaceC1111 interfaceC1111;
        I1L11L i1l11lMo14041il;
        I1L11L i1l11lMo770iiIIi11;
        iIlLiL iillilM14652il1L;
        boolean zMo579iliiL = lil2.mo579iliiL(true);
        Lil lilM858i1lL1l = AbstractC1188ili.m858i1lL1l(m14813IIi(this.f18413llL1ii), lil2);
        I1L11L i1l11l2 = i1l11l;
        if (!ill.mo14202LL(lil, i1l11l2)) {
            set.add(new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL(ill, lilM858i1lL1l, 1, false));
        }
        if (ill instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1) {
            set.add(new I11L((org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1) ill, lilM858i1lL1l));
            if (ill instanceof iIlLiL) {
                iIlLiL iillil = (iIlLiL) ill;
                C1187il c1187il = iillil.f18198Lii;
                if (lilM858i1lL1l.mo14779iILiiLl(c1187il)) {
                    AbstractC3741ILl abstractC3741ILlM14901L11I = (AbstractC3741ILl) lilM858i1lL1l;
                    lIiI liiiM14804LlLiLL = m14804LlLiLL(abstractC3741ILlM14901L11I);
                    if (liiiM14804LlLiLL != null) {
                        abstractC3741ILlM14901L11I = org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL.m14901L11I(this, c1187il, iillil, liiiM14804LlLiLL);
                    }
                    if (abstractC3741ILlM14901L11I != null && (i1l11lMo770iiIIi11 = abstractC3741ILlM14901L11I.mo770iiIIi11(c1187il, true)) != null && (iillilM14652il1L = iillil.m14652il1L(abstractC3741ILlM14901L11I, this.f18411lIiI, this)) != null) {
                        Lil lil3 = i1l11lMo770iiIIi11.f361II;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrM14648LI1l = iillilM14652il1L.m14648LI1l();
                        int length = illArrM14648LI1l == null ? 0 : illArrM14648LI1l.length;
                        int i = 0;
                        while (i < length) {
                            if (!m14837lLi1LL(illArrM14648LI1l[i], set, lil3.m14868l1L(), lil3, i1l11l2)) {
                                return false;
                            }
                            i++;
                            i1l11l2 = i1l11l;
                        }
                    }
                }
            }
        } else {
            if ((ill instanceof InterfaceC1111) && ill.mo14037IL1iLI()) {
                if (zMo579iliiL || (i1l11lMo14041il = (interfaceC1111 = (InterfaceC1111) ill).mo14041il()) == null) {
                    return true;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrLlLI1 = interfaceC1111.LlLI1();
                Lil[] lilArr = illArrLlLI1 == null ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32409liliiL1 : new Lil[illArrLlLI1.length];
                int i2 = 0;
                while (i2 < lilArr.length) {
                    org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = illArrLlLI1;
                    lilArr[i2] = illArr[i2].f32223LlIILI;
                    i2++;
                    illArrLlLI1 = illArr;
                }
                IiL iiLI11li1 = i1l11lMo14041il instanceof Ll1 ? interfaceC1111.I11li1((Ll1) i1l11lMo14041il) : null;
                if (iiLI11li1 == null) {
                    return Ilil(illArrLlLI1, set, i1l11lMo14041il.mo517iILLl(), m14820L1l(i1l11lMo14041il, lilArr), interfaceC1111);
                }
                I1L11L i1l11lLi = i1l11lMo14041il.li();
                iiLI11li1.f32439ILL = this;
                if (iiLI11li1.f18407IiL < 1) {
                    iiLI11li1.m14818LlIl(i1l11lLi, lilArr, i1l11lLi.i1());
                }
                if (!iiLI11li1.I11li1(interfaceC1111, lilM858i1lL1l, i1l11lLi)) {
                    return false;
                }
                I1L11L i1l11lMo517iILLl = i1l11lMo14041il.mo517iILLl();
                IiL iiL = iiLI11li1;
                if (!iiL.Ilil(illArrLlLI1, set, i1l11lMo517iILLl, iiL.f18410iILLL1, interfaceC1111)) {
                    return false;
                }
                this.f18414lLi1LL.m804lLi1LL(iiL.f18414lLi1LL, this.f18405ILl);
                return true;
            }
            if (ill instanceof C3715lL) {
                C3715lL c3715lL = (C3715lL) ill;
                return m14837lLi1LL(c3715lL.f32124LIL, set, lil, lilM858i1lL1l, i1l11l) && m14837lLi1LL(c3715lL.f17958i1i, set, lil, lilM858i1lL1l, i1l11l);
            }
            if (ill instanceof C3736LLlI1) {
                Iterator it = ((C3736LLlI1) ill).f32368iIL.iterator();
                while (it.hasNext()) {
                    if (!m14837lLi1LL((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) it.next(), set, lil, lilM858i1lL1l, i1l11l)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m14838lliiI1(IiL iiL) {
        this.f18414lLi1LL.m804lLi1LL(iiL.f32443LlLI1, this.f18405ILl);
        this.f32437I1I = iiL.f32437I1I;
        this.f18410iILLL1 = iiL.f18410iILLL1;
        if (!m14806li11(iiL.f32438IL1Iii, this.f32438IL1Iii)) {
            iiL.f32439ILL = this;
        }
        this.f18415il = iiL.f18415il;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("Inference Context");
        int i = this.f18407IiL;
        if (i == 0) {
            stringBuffer.append(" (initial)");
        } else if (i == 1) {
            stringBuffer.append(" (applicability inferred)");
        } else if (i == 2) {
            stringBuffer.append(" (type inferred)");
        } else if (i == 3) {
            stringBuffer.append(" (type inferred final)");
        }
        int i2 = this.f18410iILLL1;
        if (i2 == 1) {
            stringBuffer.append(" (strict)");
        } else if (i2 == 2) {
            stringBuffer.append(" (loose)");
        } else if (i2 == 3) {
            stringBuffer.append(" (vararg)");
        }
        llL1ii lll1ii = this.f18414lLi1LL;
        if (lll1ii != null && m14810ILLIi(lll1ii)) {
            stringBuffer.append(" (resolved)");
        }
        stringBuffer.append('\n');
        int i3 = 0;
        if (this.f32437I1I != null) {
            stringBuffer.append("Inference Variables:\n");
            for (int i4 = 0; i4 < this.f32437I1I.length; i4++) {
                stringBuffer.append('\t');
                stringBuffer.append(this.f32437I1I[i4].f32434iIL);
                stringBuffer.append("\t:\t");
                llL1ii lll1ii2 = this.f18414lLi1LL;
                if (lll1ii2 == null || !lll1ii2.m806iILLl(this.f32437I1I[i4])) {
                    stringBuffer.append("NOT INSTANTIATED");
                } else {
                    stringBuffer.append(this.f18414lLi1LL.LL1IL(this.f32437I1I[i4], this.f18405ILl).iIi1());
                }
                stringBuffer.append('\n');
            }
        }
        if (this.f18406IL != null) {
            stringBuffer.append("Initial Constraints:\n");
            while (true) {
                llliI[] llliiArr = this.f18406IL;
                if (i3 >= llliiArr.length) {
                    break;
                }
                if (llliiArr[i3] != null) {
                    stringBuffer.append('\t');
                    stringBuffer.append(this.f18406IL[i3].toString());
                    stringBuffer.append('\n');
                }
                i3++;
            }
        }
        llL1ii lll1ii3 = this.f18414lLi1LL;
        if (lll1ii3 != null) {
            stringBuffer.append(lll1ii3.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final Lil[] m148391(Lil[] lilArr, int i) {
        Lil[] lilArr2 = new Lil[i];
        int length = lilArr.length - 1;
        System.arraycopy(lilArr, 0, lilArr2, 0, length);
        Lil lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilArr[length]).m14732IlLLl();
        while (length < i) {
            lilArr2[length] = lilM14732IlLLl;
            length++;
        }
        return lilArr2;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m14840i11i(C1190l c1190l) {
        if (this.f18409L11I == null) {
            this.f18409L11I = new ArrayList();
        }
        this.f18409L11I.add(c1190l);
        this.f18415il = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final iIlL1 m14842il(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, Lil lil, I1L11L i1l11l, IIi iIi) {
        if (ill instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1) {
            return ILL((org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1) ill, lil, i1l11l);
        }
        if ((ill instanceof InterfaceC1111) && ill.mo14042li1Ii1i(i1l11l)) {
            InterfaceC1111 interfaceC1111 = (InterfaceC1111) ill;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrLlLI1 = interfaceC1111.LlLI1();
            I1L11L i1l11lMo14041il = interfaceC1111.mo14041il();
            if (i1l11lMo14041il == null || !i1l11lMo14041il.Lil()) {
                return null;
            }
            return m14819Ll1(illArrLlLI1, i1l11lMo14041il.li(), m14822LlLLL(iIi, interfaceC1111, i1l11lMo14041il));
        }
        if (ill instanceof C3715lL) {
            C3715lL c3715lL = (C3715lL) ill;
            iIlL1 iill1M14842il = m14842il(c3715lL.f32124LIL, lil, i1l11l, iIi);
            C1190l c1190l = iIlL1.f447IL;
            return iill1M14842il == c1190l ? c1190l : m14842il(c3715lL.f17958i1i, lil, i1l11l, iIi);
        }
        if (!(ill instanceof C3736LLlI1)) {
            return null;
        }
        iIlL1 iill1M14842il2 = iIlL1.f447IL;
        Iterator it = ((C3736LLlI1) ill).f32368iIL.iterator();
        while (it.hasNext()) {
            iill1M14842il2 = m14842il((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) it.next(), lil, i1l11l, iIi);
            if (iill1M14842il2 == iIlL1.f447IL) {
                return iill1M14842il2;
            }
        }
        return iill1M14842il2;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public Lil[] m14843lL(lIiI liii) {
        iIIi1 iiii1;
        if (this.f18414lLi1LL == null) {
            this.f18414lLi1LL = new llL1ii();
        }
        Lil[] lilArr = liii.f18586LlI1;
        if (lilArr == null) {
            return null;
        }
        LIll[] lIllArrM14821L11I = m14821L11I(lilArr);
        for (int i = 0; i < lilArr.length; i++) {
            if (lilArr[i].mo507llL1ii() == 516) {
                IliLL1i iliLL1i = (IliLL1i) lilArr[i];
                int i2 = iliLL1i.f378LLil1iI;
                if (i2 == 0) {
                    iiii1 = new iIIi1(lIllArrM14821L11I[i], this.f32442Lil, 2);
                } else if (i2 == 1) {
                    iiii1 = new iIIi1(lIllArrM14821L11I[i], iliLL1i.m5861ILLL1(), 2);
                } else if (i2 == 2) {
                    iiii1 = new iIIi1(lIllArrM14821L11I[i], iliLL1i.f381Lilil, 3);
                }
            } else {
                iiii1 = new iIIi1(lIllArrM14821L11I[i], lilArr[i], 4);
            }
            this.f18414lLi1LL.Ilil(iiii1, this.f18405ILl);
        }
        return m14825iI1LI(liii).mo770iiIIi11(this.f18411lIiI, true).f21547LLl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m14845(llL1ii lll1ii, InterfaceC1111 interfaceC1111, iI1LI ii1li, Lil lil) {
        InterfaceC1111 interfaceC11112;
        I1L11L i1l11lMo14041il;
        iI1LI ii1liM14922L1l;
        iI1LI ii1li2 = ii1li;
        if (lil != null) {
            interfaceC1111.ILil(lil, ii1li2);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrLlLI1 = interfaceC1111.LlLI1();
        int length = illArrLlLI1 == null ? 0 : illArrLlLI1.length;
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArrIIi1II = illArrLlLI1[i].IIi1II();
            int length2 = illArrIIi1II.length;
            int i2 = 0;
            while (i2 < length2) {
                p185lil.I11L i11l = illArrIIi1II[i2];
                if ((i11l instanceof InterfaceC1111) && (i1l11lMo14041il = (interfaceC11112 = (InterfaceC1111) i11l).mo14041il()) != null && i1l11lMo14041il.Lil()) {
                    if (i1l11lMo14041il instanceof Ll1) {
                        I1L11L i1l11lLi = i1l11lMo14041il.li();
                        Lil[] lilArrM14848 = m14848(i1l11lLi.m519ili(), interfaceC11112, lll1ii);
                        if (lilArrM14848 != null) {
                            ii1liM14922L1l = this.f18405ILl.m14922L1l(i1l11lLi, lilArrM14848);
                            if (ii1liM14922L1l == null && ii1liM14922L1l.Lil()) {
                                boolean zLL = ii1li2.LL();
                                Lil[] lilArr = ii1li2.f21547LLl;
                                if (zLL && lilArr.length == illArrLlLI1.length && i == length - 1 && ii1liM14922L1l.f361II.mo773LLlI1(this.f18411lIiI, i11l.f32219ilIlIiI, i11l.f32218ILiL).LL(lilArr[lilArr.length - 1], this.f18411lIiI)) {
                                    zLL = false;
                                }
                                m14845(lll1ii, interfaceC11112, ii1liM14922L1l, m14807iILLl(lilArr, i, zLL));
                            }
                        }
                    } else if (i1l11lMo14041il.i1() && (i1l11lMo14041il instanceof iI1LI)) {
                        I1L11L i1l11lLi2 = i1l11lMo14041il.li();
                        AbstractC3741ILl abstractC3741ILl = i1l11lLi2.f21552lili;
                        Lil[] lilArrM148482 = m14848(abstractC3741ILl.mo636iiLL(), interfaceC11112, lll1ii);
                        if (lilArrM148482 != null) {
                            I1L11L[] i1l11lArrLiIi = this.f18405ILl.m14918LIll(abstractC3741ILl, lilArrM148482, i1l11lMo14041il.f21552lili.mo764lliiI1()).liIi();
                            int length3 = i1l11lArrLiIi.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length3) {
                                    ii1liM14922L1l = null;
                                    break;
                                }
                                I1L11L i1l11l = i1l11lArrLiIi[i3];
                                I1L11L[] i1l11lArr = i1l11lArrLiIi;
                                if (i1l11l.mo503iILiiLl() == i1l11lLi2) {
                                    ii1liM14922L1l = (iI1LI) i1l11l;
                                    break;
                                } else {
                                    i3++;
                                    ii1li2 = ii1li;
                                    i1l11lArrLiIi = i1l11lArr;
                                }
                            }
                            if (ii1liM14922L1l == null) {
                            }
                        }
                    }
                }
                i2++;
                ii1li2 = ii1li;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m14846LLlI1() {
        Runnable runnable = this.f32445iIlLiL;
        if (runnable != null) {
            runnable.run();
            this.f32445iIlLiL = null;
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final boolean m148471(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2) {
        int i = ill2.f32219ilIlIiI;
        int i2 = ill.f32219ilIlIiI;
        return i > i2 ? ill2.f32218ILiL <= ill.f32218ILiL : i == i2 && ill2.f32218ILiL < ill.f32218ILiL;
    }

    public static /* synthetic */ void IL1Iii(IiL iiL, IiL iiL2, llL1ii lll1ii, boolean z) {
        iiL.getClass();
        if (iiL2.f32444iIi1) {
            iiL2.f18414lLi1LL.m804lLi1LL(lll1ii, iiL.f18405ILl);
            return;
        }
        llL1ii lll1ii2 = iiL2.f18412lIlii;
        if (lll1ii2 == null) {
            if (!z) {
                lll1ii = lll1ii.I11li1();
            }
            iiL2.f18412lIlii = lll1ii;
            return;
        }
        lll1ii2.m804lLi1LL(lll1ii, iiL.f18405ILl);
    }

    public static /* synthetic */ boolean ILil(IiL iiL, llliI lllii) {
        iiL.getClass();
        return lllii.mo473IL(iiL).isEmpty();
    }

    public final int I1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll, Map map, Map map2) {
        if (map.get(lli1ll) != null) {
            return -1;
        }
        Set set = (Set) map2.get(lli1ll);
        int i = 1;
        if (set == null) {
            return 1;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int iI1 = I1((org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL) it.next(), map, map2);
            if (iI1 > 0) {
                i += iI1;
            }
        }
        return i;
    }

    public boolean I11li1(InterfaceC1178LlIl interfaceC1178LlIl, Lil lil, I1L11L i1l11l) {
        boolean zM14900Ll1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL.m14900Ll1(this, interfaceC1178LlIl, lil, i1l11l);
        if (zM14900Ll1) {
            m14829ili11();
            if (this.f18413llL1ii == null) {
                this.f18413llL1ii = this.f18414lLi1LL.I11li1();
            }
        }
        return zM14900Ll1;
    }

    public final iIlL1 ILL(org.greenrobot.eclipse.jdt.internal.compiler.ast.LlLI1 llLI1, Lil lil, I1L11L i1l11l) {
        if (!llLI1.mo14202LL(lil, i1l11l)) {
            final org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL(llLI1, lil, 1, false);
            if (iIlLiL(new IL() { // from class: Il1iLLi.llI
                @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL.IL
                public final boolean IL1Iii() {
                    return IiL.ILil(this.f21654IL1Iii, lli1ll);
                }
            })) {
                if (!iIlLiL(new IL() { // from class: Il1iLLi.l1IIi1丨
                    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL.IL
                    public final boolean IL1Iii() {
                        return this.f21643IL1Iii.lL(lli1ll);
                    }
                })) {
                    return iIlL1.f447IL;
                }
                final I11L i11l = new I11L(llLI1, lil);
                if (!iIlLiL(new IL() { // from class: Il1iLLi.L丨1l
                    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL.IL
                    public final boolean IL1Iii() {
                        return this.f21617IL1Iii.lL(i11l);
                    }
                })) {
                    return iIlL1.f447IL;
                }
                return iIlL1.f21625I1I;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public AbstractC3741ILl m14815L11(iIlLiL iillil, C1187il c1187il, lIiI liii) {
        Lil[] lilArrM14843lL = m14843lL(liii);
        if (lilArrM14843lL != null && lilArrM14843lL.length == iillil.m14647IiILI().length && l1Lll(iillil.LI1(), lilArrM14843lL)) {
            AbstractC3741ILl abstractC3741ILlIlii = liii.ilii();
            Lil[] lilArrM14831l1IIi1 = m14831l1IIi1(liii.f18586LlI1);
            lIiI liiiM14918LIll = c1187il.llliI().m14918LIll(abstractC3741ILlIlii, lilArrM14831l1IIi1, liii.mo764lliiI1());
            LlLI1[] llLI1ArrMo636iiLL = liiiM14918LIll.ilii().mo636iiLL();
            lIiI liiiMo771ili = liiiM14918LIll.mo773LLlI1(c1187il, iillil.f32219ilIlIiI, iillil.f32218ILiL);
            for (int i = 0; i < llLI1ArrMo636iiLL.length; i++) {
                if (llLI1ArrMo636iiLL[i].m14876ili(liiiMo771ili, lilArrM14831l1IIi1[i], c1187il, iillil) == TypeConstants.BoundCheckStatus.MISMATCH) {
                    return null;
                }
            }
            return liiiM14918LIll;
        }
        return liii;
    }

    public final boolean LI11(Lil lil, Lil lil2) {
        if (Lil.m14849iI1iI(lil, lil2) || Lil.m14849iI1iI(lil.m14868l1L(), lil2)) {
            return true;
        }
        AbstractC3741ILl[] abstractC3741ILlArrMo589L = lil2.mo589L();
        if (abstractC3741ILlArrMo589L == null) {
            return false;
        }
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L) {
            if (LI11(lil, abstractC3741ILl.m14868l1L())) {
                return true;
            }
        }
        return false;
    }

    public llL1ii LL(LIll[] lIllArr) {
        if (!L1iI1() || !this.f18414lLi1LL.llI(this)) {
            return null;
        }
        return ill1LI1l(lIllArr);
    }

    public llL1ii Liil1L1l(boolean z) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL[] lli1llArr;
        if (!L1iI1() || !this.f18414lLi1LL.llI(this)) {
            return null;
        }
        if (z) {
            this.f32443LlLI1 = this.f18414lLi1LL.I11li1();
        }
        llL1ii lll1iiIll1LI1l = ill1LI1l(this.f32437I1I);
        if (z && lll1iiIll1LI1l != null && (lli1llArr = this.f32441Ilil) != null) {
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.lLi1LL lli1ll : lli1llArr) {
                if (!lli1ll.f18589iILLL1.mo14037IL1iLI()) {
                    lli1ll.I1I(lll1iiIll1LI1l, this.f32437I1I);
                    if (!this.f18414lLi1LL.m789L11(this, lli1ll)) {
                        return null;
                    }
                }
            }
        }
        return lll1iiIll1LI1l;
    }

    public final boolean LlLI1(LIll lIll, Set set, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Set set2 = (Set) it.next();
            if (set2.contains(lIll)) {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    if (set2.contains((LIll) it2.next())) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final boolean m14824iIl1il(Lil lil, Lil lil2) {
        if (Lil.m14849iI1iI(lil, lil2) || Lil.m14849iI1iI(lil.m14868l1L(), lil2)) {
            return true;
        }
        AbstractC3741ILl[] abstractC3741ILlArrMo589L = lil.mo589L();
        if (abstractC3741ILlArrMo589L == null) {
            return false;
        }
        for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L) {
            if (m14824iIl1il(abstractC3741ILl, lil2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean iIlLiL(IL il2) throws InferenceFailureException {
        boolean zIL1Iii = il2.IL1Iii();
        if (zIL1Iii) {
            m14829ili11();
            return zIL1Iii;
        }
        this.f18412lIlii = null;
        return zIL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m14826iILLL1(llL1ii lll1ii, Set set, LIll lIll) {
        if (!lll1ii.m806iILLl(lIll) && set.add(lIll)) {
            int i = 0;
            while (true) {
                LIll[] lIllArr = this.f32437I1I;
                if (i >= lIllArr.length) {
                    return;
                }
                LIll lIll2 = lIllArr[i];
                if (!Lil.m14849iI1iI(lIll2, lIll) && lll1ii.m808lL(lIll, lIll2)) {
                    m14826iILLL1(lll1ii, set, lIll2);
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m14832lIIiIlL(lLi1LL lli1ll, IiL iiL) {
        boolean zIIi1 = iIi1(iiL);
        LIll[] lIllArr = this.f32437I1I;
        if (lIllArr == null) {
            this.f32437I1I = lli1ll.f32451I1I;
        } else if (!zIIi1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(Arrays.asList(lli1ll.f32451I1I));
            linkedHashSet.addAll(Arrays.asList(this.f32437I1I));
            this.f32437I1I = (LIll[]) linkedHashSet.toArray(new LIll[linkedHashSet.size()]);
        } else {
            int length = lIllArr.length;
            int length2 = lli1ll.f32451I1I.length;
            LIll[] lIllArr2 = new LIll[length + length2];
            this.f32437I1I = lIllArr2;
            System.arraycopy(lIllArr, 0, lIllArr2, length2, length);
            System.arraycopy(lli1ll.f32451I1I, 0, this.f32437I1I, 0, length2);
        }
        this.f32438IL1Iii = lli1ll.f32452IL1Iii;
        this.f32440ILil = lli1ll.f32453ILil;
        this.f18410iILLL1 = lli1ll.f18418IL;
        this.f18415il = lli1ll.f32454Ilil;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m14844l(Collection collection, Collection collection2) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            LIll lIll = (LIll) it.next();
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                if (this.f18414lLi1LL.m808lL(lIll, (LIll) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public IiL(AbstractC1188ili abstractC1188ili) {
        this.f18411lIiI = abstractC1188ili;
        this.f18405ILl = abstractC1188ili.llliI();
        this.f32442Lil = abstractC1188ili.lL();
    }
}
