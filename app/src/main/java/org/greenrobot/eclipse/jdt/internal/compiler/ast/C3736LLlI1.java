package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILI1Ll;
import Il1iLLi.LlLLL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import p178lLIL.IiL;
import p185lil.C3706ILl;
import p185lil.IillIi;
import p185lil.L1li1;
import p185lil.Ll1;
import p185lil.iILilI;
import p185lil.lIlii;
import p185lil.llL1ii;
import p18811.IL;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3736LLlI1 extends C1118 {

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public static Map f18319i1lil;

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f18320Il1Ll1;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public List f32368iIL;

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f32369iIiII;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public boolean f18322iLLILi;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f18323ilILI;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public List f18324lll;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public ExpressionContext f32370iii = ExpressionContext.VANILLA_CONTEXT;

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public boolean f18321IlL = false;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public int f32371l1 = 1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118
    public boolean IliI(IL il2, boolean z) {
        return z;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: i丨LI */
    public boolean mo14528iLI() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(C1187il c1187il) {
        int size;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilI1i1LL1;
        int i = 0;
        try {
            iILLL1 iilll1 = this.f32221I1LI11;
            iILLL1 iilll12 = iILLL1.f32995IL1Iii;
            if (iilll1 != iilll12) {
                this.f32221I1LI11 = iilll12;
                ExpressionContext expressionContext = this.f32370iii;
                if (expressionContext == ExpressionContext.ASSIGNMENT_CONTEXT || expressionContext == ExpressionContext.INVOCATION_CONTEXT) {
                    for (ILL ill : this.f32368iIL) {
                        ill.mo14038L(this.f32370iii);
                        ill.mo14030IliLL1i(this.f18323ilILI);
                    }
                }
                mo14051iILiiLl(c1187il);
                L111[] l111Arr = this.f18307iI1II;
                if (l111Arr != null && l111Arr.length != 0) {
                    List list = this.f32368iIL;
                    size = list != null ? list.size() : 0;
                    if (size == 0) {
                        c1187il.mo559IlL1ll1().m15879IIl(this);
                        C1187il c1187il2 = this.f32361LIL;
                        if (c1187il2 != null) {
                            c1187il2.f487ILl = null;
                        }
                        return null;
                    }
                    if (this.f32369iIiII == null) {
                        this.f32369iIiII = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[size];
                        this.f18320Il1Ll1 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[size];
                        for (int i2 = 0; i2 < size; i2++) {
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f18320Il1Ll1;
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f32369iIiII;
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = ((ILL) this.f32368iIL.get(i2)).f32223LlIILI;
                            lilArr2[i2] = lil;
                            lilArr[i2] = lil;
                        }
                    }
                    if (mo14037IL1iLI()) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f18323ilILI;
                        if (lil2 != null && lil2.mo579iliiL(true)) {
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = m14680iIL(this.f32361LIL, this.f18323ilILI) ? this.f18323ilILI : null;
                            this.f32223LlIILI = lil3;
                            C1187il c1187il3 = this.f32361LIL;
                            if (c1187il3 != null) {
                                c1187il3.f487ILl = null;
                            }
                            return lil3;
                        }
                        ILI1Ll iLI1Ll = new ILI1Ll(this);
                        C1187il c1187il4 = this.f32361LIL;
                        if (c1187il4 != null) {
                            c1187il4.f487ILl = null;
                        }
                        return iLI1Ll;
                    }
                }
                c1187il.mo559IlL1ll1().m16117lLLIllI(this);
                C1187il c1187il5 = this.f32361LIL;
                if (c1187il5 != null) {
                    c1187il5.f487ILl = null;
                }
                return null;
            }
            List list2 = this.f32368iIL;
            size = list2 != null ? list2.size() : 0;
            for (int i3 = 0; i3 < size; i3++) {
                ILL ill2 = (ILL) this.f32368iIL.get(i3);
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = ill2.f32223LlIILI;
                if (lil4 == null || lil4.mo507llL1ii() == 65540) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = this.f18320Il1Ll1;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr4 = this.f32369iIiII;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14134IiIi = ill2.mo14134IiIi(c1187il, this.f18323ilILI);
                    lilArr4[i3] = lilMo14134IiIi;
                    lilArr3[i3] = lilMo14134IiIi;
                }
                if (!this.f18322iLLILi) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil5 = ill2.f32223LlIILI;
                    if (lil5 != null && lil5.Lil()) {
                    }
                    this.f32223LlIILI = null;
                    C1187il c1187il6 = this.f32361LIL;
                    if (c1187il6 != null) {
                        c1187il6.f487ILl = null;
                    }
                    return null;
                }
            }
            this.f32223LlIILI = m14680iIL(this.f32361LIL, this.f18323ilILI) ? this.f18323ilILI : null;
            if (size == 1) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil6 = this.f32369iIiII[0];
                this.f32223LlIILI = lil6;
                C1187il c1187il7 = this.f32361LIL;
                if (c1187il7 != null) {
                    c1187il7.f487ILl = null;
                }
                return lil6;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr5 = this.f32369iIiII;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil7 = lilArr5[0];
            int length = lilArr5.length;
            for (int i4 = 1; i4 < length; i4++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil8 = this.f32369iIiII[i4];
                if (lil8 != null && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lil7, lil8)) {
                    boolean z = true;
                    for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil9 : this.f32369iIiII) {
                        if (lil9 != null) {
                            int i5 = lil9.f18423lilIL;
                            z &= i5 == 5 || i5 == 33;
                        }
                    }
                    C3742il c3742ilLlliI = this.f32361LIL.llliI();
                    if (z) {
                        while (i < size) {
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil10 = this.f32369iIiII[i];
                            if (lil10.f18423lilIL != 5) {
                                this.f18320Il1Ll1[i] = c3742ilLlliI.m14940lIiI(lil10);
                                ((ILL) this.f32368iIL.get(i)).mo14083IillIi(this.f32361LIL, this.f18320Il1Ll1[i], this.f32369iIiII[i]);
                            }
                            i++;
                        }
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL;
                        this.f32223LlIILI = iLil;
                        C1187il c1187il8 = this.f32361LIL;
                        if (c1187il8 != null) {
                            c1187il8.f487ILl = null;
                        }
                        return iLil;
                    }
                    HashSet hashSet = new HashSet();
                    for (int i6 = 0; i6 < size; i6++) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14940lIiI = this.f32369iIiII[i6];
                        if (lilM14940lIiI != null) {
                            if (!lilM14940lIiI.m14857iil1()) {
                                lilM14940lIiI = c3742ilLlliI.m14940lIiI(lilM14940lIiI);
                            }
                            if (!lilM14940lIiI.m14857iil1()) {
                                for (int i7 = 0; i7 < size; i7++) {
                                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil11 = this.f18320Il1Ll1[i7];
                                    if (lil11 != null && lil11.ill1LI1l()) {
                                        this.f18320Il1Ll1[i7] = c3742ilLlliI.m14940lIiI(lil11);
                                    }
                                }
                                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilL1ii1 = this.f32361LIL.L1ii1(this.f18320Il1Ll1);
                                if (lilL1ii1 == null) {
                                    this.f32361LIL.mo559IlL1ll1().m15985LLl1I(this);
                                    C1187il c1187il9 = this.f32361LIL;
                                    if (c1187il9 != null) {
                                        c1187il9.f487ILl = null;
                                    }
                                    return null;
                                }
                                int size2 = this.f32368iIL.size();
                                while (i < size2) {
                                    if (this.f32369iIiII[i] != null) {
                                        ((ILL) this.f32368iIL.get(i)).mo14083IillIi(this.f32361LIL, lilL1ii1, this.f32369iIiII[i]);
                                        this.f18320Il1Ll1[i] = lilL1ii1;
                                    }
                                    i++;
                                }
                                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo773LLlI1 = lilL1ii1.mo773LLlI1(this.f32361LIL, this.f32219ilIlIiI, this.f32218ILiL);
                                this.f32223LlIILI = lilMo773LLlI1;
                                C1187il c1187il10 = this.f32361LIL;
                                if (c1187il10 != null) {
                                    c1187il10.f487ILl = null;
                                }
                                return lilMo773LLlI1;
                            }
                            hashSet.add(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.l11(this.f32361LIL, lilM14940lIiI.f18423lilIL));
                        }
                    }
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr6 = {org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl};
                    int i8 = 0;
                    while (true) {
                        if (i8 >= 3) {
                            lilI1i1LL1 = null;
                            break;
                        }
                        lilI1i1LL1 = lilArr6[i8];
                        if (hashSet.contains(lilI1i1LL1)) {
                            break;
                        }
                        i8++;
                    }
                    if (lilI1i1LL1 == null) {
                        lilI1i1LL1 = I1i1LL1();
                    }
                    if (lilI1i1LL1 == null) {
                        lilI1i1LL1 = m14681IiL(hashSet, this.f32369iIiII);
                    }
                    while (i < size) {
                        ((ILL) this.f32368iIL.get(i)).mo14083IillIi(this.f32361LIL, lilI1i1LL1, this.f32369iIiII[i]);
                        this.f18320Il1Ll1[i] = lilI1i1LL1;
                        i++;
                    }
                    this.f32223LlIILI = lilI1i1LL1;
                    C1187il c1187il11 = this.f32361LIL;
                    if (c1187il11 != null) {
                        c1187il11.f487ILl = null;
                    }
                    return lilI1i1LL1;
                }
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14621ILl = this.f32369iIiII[0];
            for (int i9 = 1; i9 < size; i9++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil12 = this.f32369iIiII[i9];
                if (lil12 != null) {
                    lilM14621ILl = NullAnnotationMatching.m14621ILl(lilM14621ILl, lil12);
                }
            }
            this.f32223LlIILI = lilM14621ILl;
            C1187il c1187il12 = this.f32361LIL;
            if (c1187il12 != null) {
                c1187il12.f487ILl = null;
            }
            return lilM14621ILl;
        } catch (Throwable th) {
            C1187il c1187il13 = this.f32361LIL;
            if (c1187il13 != null) {
                c1187il13.f487ILl = null;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14681IiL(Set set, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = {org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1};
        for (int i = 0; i < 3; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIlll = illl(set, lilArr2[i]);
            if (lilIlll != null) {
                return lilIlll;
            }
        }
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
    }

    static {
        HashMap map = new HashMap();
        f18319i1lil = map;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil3 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
        map.put(iLil, new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{iLil, iLil2, iLil3});
        Map map2 = f18319i1lil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil4 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili;
        map2.put(iLil4, new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{iLil4, iLil2, iLil3});
        f18319i1lil.put(iLil2, new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{iLil2, iLil3});
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: I11II丨i */
    public boolean mo14201I11IIi() {
        Iterator it = this.f32368iIL.iterator();
        while (it.hasNext()) {
            if (((ILL) it.next()).mo14201I11IIi()) {
                return true;
            }
        }
        return false;
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil I1i1LL1() {
        int size = this.f32368iIL.size();
        for (int i = 0; i < size; i++) {
            ILL ill = (ILL) this.f32368iIL.get(i);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32369iIiII[i];
            if (lil != null && lil.f18423lilIL == 10 && ill.f32221I1LI11 == iILLL1.f32995IL1Iii) {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public ILL[] IIi1II() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f32368iIL.iterator();
        while (it.hasNext()) {
            ILL[] illArrIIi1II = ((ILL) it.next()).IIi1II();
            if (illArrIIi1II != null && illArrIIi1II.length != 0) {
                arrayList.addAll(Arrays.asList(illArrIIi1II));
            }
        }
        return (ILL[]) arrayList.toArray(new ILL[0]);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: Il丨iLL1i */
    public void mo14030IliLL1i(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        this.f18323ilILI = lil;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public final void m14679IiILI(iIl1il iil1il, i11LL i11ll) {
        boolean z = this.f18324lll.size() > 0;
        if (!z) {
            this.f18324lll.add(Integer.valueOf(((ILL) this.f32368iIL.get(0)).LIiiILi(iil1il, i11ll)));
        }
        int iLIiiILi = ((ILL) this.f32368iIL.get(0)).LIiiILi(iil1il, i11ll);
        int size = this.f32368iIL.size();
        boolean z2 = true;
        int i = iLIiiILi;
        for (int i2 = 1; i2 < size; i2++) {
            if (!z) {
                this.f18324lll.add(Integer.valueOf(((ILL) this.f32368iIL.get(i2)).LIiiILi(iil1il, i11ll)));
            }
            int iLIiiILi2 = ((ILL) this.f32368iIL.get(i2)).LIiiILi(iil1il, i11ll);
            z2 &= iLIiiILi == iLIiiILi2;
            i |= iLIiiILi2;
        }
        if (z2) {
            this.f32371l1 = iLIiiILi;
            return;
        }
        int iM14525iil1 = ILL.m14525iil1(0, i);
        if (iM14525iil1 > 0) {
            this.f32371l1 = iM14525iil1;
        }
    }

    public final boolean LI1(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, ILL ill) {
        if (lil2 == null || !lil2.Lil()) {
            return true;
        }
        if (ill.L1ii1(lil2, lil) || lil2.Liil1L1l(lil)) {
            ill.mo14083IillIi(c1187il, lil, lil2);
            if (lil2.LIiiILi(lil)) {
                c1187il.mo559IlL1ll1().m15908IlIl(ill, lil2, lil);
            }
            if (!(ill instanceof lIlii) || (ill.f18149lILiL & 16416) != 0) {
                return true;
            }
            lIlii.IliI(c1187il, lil, (lIlii) ill);
            return true;
        }
        if (!LL(lil2, lil, ill, c1187il)) {
            c1187il.mo559IlL1ll1().m15915II11L(lil2, lil, ill, null);
            return false;
        }
        ill.mo14083IillIi(c1187il, lil, lil2);
        if (!(ill instanceof lIlii) || (ill.f18149lILiL & 16416) != 0) {
            return true;
        }
        lIlii.IliI(c1187il, lil, (lIlii) ill);
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        if ((this.f32222LIIiL & 512) != 0) {
            return 4;
        }
        return this.f32371l1;
    }

    public final boolean LIlIlIL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        int size = this.f32368iIL.size();
        for (int i = 0; i < size; i++) {
            ILL ill = (ILL) this.f32368iIL.get(i);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f32369iIiII[i];
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll) && !ill.L1ii1(lil2, lil)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        int i2 = this.f32371l1;
        if ((i2 & 2) != 0) {
            c1187il.mo559IlL1ll1().ii1(this);
            return true;
        }
        if ((i2 & 16) == 0) {
            return true;
        }
        c1187il.mo559IlL1ll1().m16243I11(this);
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LL丨 */
    public boolean mo14202LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, I1L11L i1l11l) {
        Iterator it = this.f32368iIL.iterator();
        while (it.hasNext()) {
            if (!((ILL) it.next()).mo14202LL(lil, i1l11l)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118
    /* JADX INFO: renamed from: Lil丨I丨 */
    public int mo14675LilI(L111 l111, C1187il c1187il) {
        if (((l111 instanceof ILL) && ((ILL) l111).mo14528iLI()) || (l111 instanceof L1li1)) {
            return 3;
        }
        if (!this.f18308lilIL || !(l111 instanceof C3706ILl)) {
            return 1;
        }
        C3706ILl c3706ILl = (C3706ILl) l111;
        if (c3706ILl.ill1LI1l()) {
            return 3;
        }
        c1187il.mo559IlL1ll1().m15933L1lLi(c3706ILl);
        return 1;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public boolean m14680iIL(C1187il c1187il, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        int size = this.f32368iIL.size();
        boolean zLI1 = true;
        for (int i = 0; i < size; i++) {
            zLI1 &= LI1(c1187il, lil, this.f32369iIiII[i], (ILL) this.f32368iIL.get(i));
        }
        return zLI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14677iiLL(C1187il c1187il) {
        if (this.f18308lilIL) {
            return;
        }
        L111[] l111Arr = this.f18307iI1II;
        int length = l111Arr != null ? l111Arr.length : 0;
        if (length == 0) {
            return;
        }
        int i = length - 1;
        L111 l111 = null;
        int i2 = i;
        L111 l1112 = null;
        while (true) {
            if (i2 >= 0) {
                L111 l1113 = this.f18307iI1II[i];
                if (!(l1113 instanceof llL1ii)) {
                    l111 = l1113;
                    break;
                } else {
                    i2--;
                    l1112 = l1113;
                }
            } else {
                break;
            }
        }
        if (l111 != null) {
            if (!l111.ill1LI1l()) {
                c1187il.mo559IlL1ll1().m15888IL1LI(l111);
            } else if ((l111 instanceof p185lil.llliI) || (l111 instanceof IillIi)) {
                c1187il.mo559IlL1ll1().m15900Il1iIL(l111);
            }
        }
        if (l1112 != null) {
            c1187il.mo559IlL1ll1().I1II11i(l1112);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118
    public boolean l11() {
        return !this.f18308lilIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118
    public void l1L(C1187il c1187il, IiL iiL, L111 l111) {
        if (l111 instanceof ILL) {
            ILL ill = (ILL) l111;
            if (ill.mo14528iLI() && !(l111 instanceof Ll1) && !(l111 instanceof iILilI) && (!(l111 instanceof C1118) || (l111 instanceof C3736LLlI1))) {
                ill.mo14025ILI(c1187il, iiL, true);
                return;
            }
        }
        super.l1L(c1187il, iiL, l111);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean lI11lLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
        Iterator it = this.f32368iIL.iterator();
        while (it.hasNext()) {
            if (!((ILL) it.next()).lI11lLL(lil, abstractC1188ili)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14552lIIiIlL() {
        return this.f18323ilILI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, Il1iLLi.InterfaceC1178LlIl
    /* JADX INFO: renamed from: ll丨L1ii */
    public ExpressionContext mo700llL1ii() {
        return this.f32370iii;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IL1i丨LI */
    public boolean mo14037IL1iLI() {
        boolean z = true;
        if (this.f18321IlL) {
            return true;
        }
        ExpressionContext expressionContext = this.f32370iii;
        if (expressionContext != ExpressionContext.ASSIGNMENT_CONTEXT && expressionContext != ExpressionContext.INVOCATION_CONTEXT) {
            z = false;
        }
        this.f18321IlL = z;
        return z;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨L */
    public void mo14038L(ExpressionContext expressionContext) {
        this.f32370iii = expressionContext;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: IL11L丨 */
    public boolean mo14027IL11L(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
        if (!mo14037IL1iLI()) {
            return super.mo14027IL11L(lil, abstractC1188ili);
        }
        Iterator it = this.f32368iIL.iterator();
        while (it.hasNext()) {
            if (!((ILL) it.next()).mo14027IL11L(lil, abstractC1188ili)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        iIl1il iil1ilMo14023I = super.mo14023I(c1187il, i11ll, iil1il);
        this.f18324lll = new ArrayList(0);
        if (c1187il.m872IiL().f32968LI11) {
            Iterator it = this.f32368iIL.iterator();
            while (it.hasNext()) {
                this.f18324lll.add(Integer.valueOf(((ILL) it.next()).LIiiILi(iil1ilMo14023I, i11ll)));
                i11ll.m13007IiL();
            }
        }
        m14679IiILI(iil1ilMo14023I, i11ll);
        return iil1ilMo14023I;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LIIl丨丨L */
    public boolean mo14148LIIlL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, AbstractC1188ili abstractC1188ili) {
        if (super.mo14148LIIlL(lil, lil2, abstractC1188ili)) {
            return true;
        }
        if (!mo14037IL1iLI()) {
            return false;
        }
        Iterator it = this.f32368iIL.iterator();
        while (it.hasNext()) {
            if (!((ILL) it.next()).mo14148LIIlL(lil, lil2, abstractC1188ili)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118
    public void i1iL1(C1187il c1187il, LlLLL llLLL) {
        c1187il.mo559IlL1ll1().LiiIll(this, llLLL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.mo1348I1l(this, c1187il)) {
            this.f18303I1l.iI(iL1Iii, c1187il);
            L111[] l111Arr = this.f18307iI1II;
            if (l111Arr != null) {
                int length = l111Arr.length;
                for (int i = 0; i < length; i++) {
                    this.f18307iI1II[i].iI(iL1Iii, this.f32361LIL);
                }
            }
        }
        iL1Iii.mo1484Lii(this, c1187il);
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil illl(Set set, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (!set.contains(lil) || !((Set) Arrays.stream((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]) f18319i1lil.get(lil)).collect(Collectors.toSet())).containsAll(set) || !LIlIlIL(lil)) {
            return null;
        }
        return lil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1118, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i;
        super.LI11(c1187il, iiL);
        if (!z && (i = mo14087l1L(c1187il).f18423lilIL) != 6) {
            if (i != 7 && i != 8) {
                iiL.m13862l();
            } else {
                iiL.m13828I();
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨i */
    public boolean mo14039i(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
        if (!mo14037IL1iLI()) {
            return super.mo14039i(lil, abstractC1188ili);
        }
        for (ILL ill : this.f32368iIL) {
            if (!ill.mo14027IL11L(lil, abstractC1188ili) && !ill.mo14039i(lil, abstractC1188ili)) {
                return false;
            }
        }
        return true;
    }
}
