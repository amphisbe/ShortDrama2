package org.greenrobot.eclipse.jdt.internal.compiler.lookup;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.I1L11L;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.LIlLi;
import Il1iLLi.iI1LI;
import Il1iLLi.iILLl;
import Il1iLLi.iILiiLl;
import Il1iLLi.iil1;
import Il1iLLi.li1Ii1i;
import Il1iLLi.llL1ii;
import kotlin.text.Typography;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.InterfaceC1111;
import p18811.IL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ll1 extends iI1LI implements li1Ii1i {

    /* JADX INFO: renamed from: 丨l, reason: contains not printable characters */
    public static /* synthetic */ int[] f18433l;

    /* JADX INFO: renamed from: I1iIi, reason: collision with root package name */
    public I1L11L f32464I1iIi;

    /* JADX INFO: renamed from: IiIllLI, reason: collision with root package name */
    public Lil f32465IiIllLI;

    /* JADX INFO: renamed from: I丨Ii丨I, reason: contains not printable characters */
    public boolean f18434IIiI;

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public boolean f18435i1lil;

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public Lil[] f32466iIL;

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public C3742il f18436iLLILi;

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public boolean f18437lll;

    /* JADX INFO: renamed from: 丨丨lLILiL, reason: contains not printable characters */
    public boolean f18438lLILiL;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll丨1$IL1Iii */
    public static class IL1Iii implements li1Ii1i {

        /* JADX INFO: renamed from: ILiL, reason: collision with root package name */
        public final Lil[] f32467ILiL;

        /* JADX INFO: renamed from: ilIlIiI, reason: collision with root package name */
        public final LlLI1[] f32468ilIlIiI;

        /* JADX INFO: renamed from: 丨l丨ILiL, reason: contains not printable characters */
        public final AbstractC1188ili f18439lILiL;

        @Override // Il1iLLi.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public boolean mo603lLi1LL() {
            return false;
        }

        @Override // Il1iLLi.li1Ii1i
        public Lil IL1Iii(LlLI1 llLI1) {
            int i = llLI1.f18431LlI1;
            LlLI1[] llLI1Arr = this.f32468ilIlIiI;
            if (i >= llLI1Arr.length || Lil.lIlIl(llLI1Arr[i], llLI1)) {
                return llLI1;
            }
            if (this.f32467ILiL != null) {
                return AbstractC1188ili.m858i1lL1l(new IL1Iii(this.f32468ilIlIiI, null, this.f18439lILiL), this.f32467ILiL[llLI1.f18431LlI1]);
            }
            I1I i1i = llLI1.f18426IIL;
            return this.f18439lILiL.llliI().m14926iI1iI((AbstractC3741ILl) (i1i instanceof AbstractC3741ILl ? i1i : null), llLI1.f18431LlI1, null, null, 0, llLI1.m14856iILilI());
        }

        @Override // Il1iLLi.li1Ii1i
        public C3742il Ilil() {
            return this.f18439lILiL.llliI();
        }

        public IL1Iii(LlLI1[] llLI1Arr, Lil[] lilArr, AbstractC1188ili abstractC1188ili) {
            this.f32468ilIlIiI = llLI1Arr;
            this.f32467ILiL = lilArr;
            this.f18439lILiL = abstractC1188ili;
        }
    }

    public Ll1(I1L11L i1l11l, iil1 iil1Var, C3742il c3742il) {
        LlLI1[] llLI1Arr = i1l11l.f21546Il1;
        int length = llLI1Arr.length;
        Lil[] lilArr = new Lil[length];
        for (int i = 0; i < length; i++) {
            lilArr[i] = c3742il.m14942lIlii(llLI1Arr[i].mo569I1L11L(), false);
        }
        boolean z = true;
        this.f18434IIiI = true;
        this.f358ilILI = i1l11l.f358ilILI;
        this.f18436iLLILi = c3742il;
        this.f359lilIL = i1l11l.f359lilIL;
        this.f360ILlLl = i1l11l.f360ILlLl;
        this.f21552lili = iil1Var == null ? i1l11l.f21552lili : iil1Var;
        this.f21546Il1 = I1I.f18365i1i;
        this.f32466iIL = lilArr;
        this.f21629l1 = i1l11l;
        if (iil1Var != null && !i1l11l.m516i11LL()) {
            z = false;
        }
        this.f21547LLl = AbstractC1188ili.m860iLl(this, z ? i1l11l.f21547LLl : AbstractC1188ili.m860iLl(iil1Var, i1l11l.f21547LLl));
        AbstractC3741ILl[] abstractC3741ILlArrM864Lii = AbstractC1188ili.m864Lii(this, z ? i1l11l.f362i1iIiI : AbstractC1188ili.m864Lii(iil1Var, i1l11l.f362i1iIiI));
        this.f362i1iIiI = abstractC3741ILlArrM864Lii;
        if (abstractC3741ILlArrM864Lii == null) {
            this.f362i1iIiI = I1I.f32401LIIiL;
        }
        this.f361II = AbstractC1188ili.m858i1lL1l(this, z ? i1l11l.f361II : AbstractC1188ili.m858i1lL1l(iil1Var, i1l11l.f361II));
        this.f18435i1lil = false;
        this.f357IlL = i1l11l.f357IlL;
        this.f21549iIiII = i1l11l.f21549iIiII;
    }

    @Override // Il1iLLi.I1L11L
    public boolean lL() {
        return true;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public static boolean m14886I11IIi(AbstractC1188ili abstractC1188ili, LlLI1[] llLI1Arr, iILLl iilll, boolean z) {
        Lil[] lilArrIL1Iii;
        Lil lilLLL;
        Lil[] lilArrIL1Iii2;
        Lil[] lilArrIL1Iii3;
        Lil[] lilArr = iilll.f484IiL;
        int length = llLI1Arr.length;
        for (int i = 0; i < length; i++) {
            LlLI1 llLI1 = llLI1Arr[i];
            if (lilArr[i] == null && (lilArrIL1Iii3 = iilll.IL1Iii(llLI1, 0)) != null) {
                int length2 = lilArrIL1Iii3.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length2) {
                        Lil lil = lilArrIL1Iii3[i2];
                        if (lil == null) {
                            i2++;
                        } else if (Lil.m14849iI1iI(lil, llLI1)) {
                            while (true) {
                                i2++;
                                if (i2 >= length2) {
                                    lilArr[i] = llLI1;
                                    break;
                                }
                                Lil lil2 = lilArrIL1Iii3[i2];
                                if (Lil.lIlIl(lil2, llLI1) && lil2 != null) {
                                    lilArr[i] = lil2;
                                    break;
                                }
                            }
                        } else {
                            lilArr[i] = lil;
                        }
                    }
                }
            }
        }
        if (iilll.ILil()) {
            for (int i3 = 0; i3 < length; i3++) {
                LlLI1 llLI12 = llLI1Arr[i3];
                if (lilArr[i3] == null && (lilArrIL1Iii2 = iilll.IL1Iii(llLI12, 2)) != null) {
                    Lil lilL1ii1 = abstractC1188ili.L1ii1(lilArrIL1Iii2);
                    if (lilL1ii1 == null) {
                        return false;
                    }
                    if (lilL1ii1 != Lil.f18419Il1Ll1) {
                        lilArr[i3] = lilL1ii1;
                    }
                }
            }
        }
        if (z && iilll.ILil()) {
            for (int i4 = 0; i4 < length; i4++) {
                LlLI1 llLI13 = llLI1Arr[i4];
                if (lilArr[i4] == null && (lilArrIL1Iii = iilll.IL1Iii(llLI13, 1)) != null) {
                    Lil[] lilArrM859iILiiLl = AbstractC1188ili.m859iILiiLl(lilArrIL1Iii, abstractC1188ili, abstractC1188ili.llliI());
                    if (lilArrM859iILiiLl == null) {
                        lilLLL = null;
                    } else if (lilArrM859iILiiLl.length == 1) {
                        lilLLL = lilArrM859iILiiLl[0];
                    } else {
                        Lil[] lilArr2 = new Lil[lilArrM859iILiiLl.length - 1];
                        System.arraycopy(lilArrM859iILiiLl, 1, lilArr2, 0, lilArrM859iILiiLl.length - 1);
                        lilLLL = abstractC1188ili.llliI().LLL(null, 0, lilArrM859iILiiLl[0], lilArr2, 1);
                    }
                    if (lilLLL != null) {
                        lilArr[i4] = lilLLL;
                    }
                }
            }
        }
        return true;
    }

    public static /* synthetic */ int[] IIi1II() {
        int[] iArr = f18433l;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[TypeConstants.BoundCheckStatus.valuesCustom().length];
        try {
            iArr2[TypeConstants.BoundCheckStatus.MISMATCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[TypeConstants.BoundCheckStatus.NULL_PROBLEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[TypeConstants.BoundCheckStatus.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[TypeConstants.BoundCheckStatus.UNCHECKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        f18433l = iArr2;
        return iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il] */
    /* JADX WARN: Type inference failed for: r0v18, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL] */
    /* JADX WARN: Type inference failed for: r0v20, types: [l丨丨il.丨丨丨丨] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r1v11, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v3, types: [Il1iLLi.I1L丨11L, Il1iLLi.iI丨1LI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll丨1] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [Il1iLLi.I1L丨11L, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll丨1] */
    /* JADX WARN: Type inference failed for: r22v0, types: [Il1iLLi.LlIl丨, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL] */
    /* JADX WARN: Type inference failed for: r2v14, types: [l丨丨il.丨丨丨丨] */
    /* JADX WARN: Type inference failed for: r2v18, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL] */
    /* JADX WARN: Type inference failed for: r2v20, types: [l丨丨il.丨丨丨丨] */
    /* JADX WARN: Type inference failed for: r2v4, types: [l丨丨il.丨丨丨丨] */
    /* JADX WARN: Type inference failed for: r2v7, types: [org.greenrobot.eclipse.jdt.internal.compiler.ast.LL1IL] */
    /* JADX WARN: Type inference failed for: r3v1, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r3v6, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10, types: [int] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]] */
    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public static I1L11L m14887IL11L(I1L11L i1l11l, Lil[] lilArr, AbstractC1188ili abstractC1188ili, InterfaceC1178LlIl interfaceC1178LlIl) {
        I1L11L i1l11l2;
        llL1ii lll1iiLiil1L1l;
        llL1ii lll1ii;
        ?? r4;
        ?? r17;
        Lil[] lilArrM14848;
        ?? iiliill;
        I1L11L i1l11l3 = i1l11l;
        LlLI1[] llLI1Arr = i1l11l3.f21546Il1;
        if (interfaceC1178LlIl.mo697iILLL1()) {
            return abstractC1188ili.llliI().m14922L1l(i1l11l3, llLI1Arr);
        }
        ?? Ilil2 = interfaceC1178LlIl.Ilil(abstractC1188ili);
        if (Ilil2 == 0) {
            return i1l11l3;
        }
        Lil[] lilArr2 = i1l11l3.f21547LLl;
        IL ilM872IiL = abstractC1188ili.m872IiL();
        int length = lilArr.length;
        ?? r9 = new Lil[length];
        int length2 = lilArr.length;
        int length3 = lilArr2.length;
        ?? r13 = 1;
        boolean zMo579iliiL = true;
        int i = 0;
        boolean z = false;
        while (i < length2) {
            Lil lil = i < length3 ? lilArr2[i] : lilArr2[length3 - 1];
            ?? r12 = lilArr[i];
            zMo579iliiL &= r12.mo579iliiL(r13);
            if (r12.m14854Li1IL1() != lil.m14854Li1IL1()) {
                r9[i] = abstractC1188ili.llliI().m14940lIiI(r12);
                z = true;
            } else {
                r9[i] = r12;
            }
            i++;
            i1l11l3 = i1l11l;
            r13 = 1;
        }
        C3742il c3742ilLlliI = abstractC1188ili.llliI();
        IiL iiL = c3742ilLlliI.f18598iLLILi;
        if (iiL == null) {
            c3742ilLlliI.f18598iLLILi = Ilil2;
        }
        try {
            try {
                ?? r0 = ((interfaceC1178LlIl instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) && ((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) interfaceC1178LlIl).mo14528iLI() && ((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL) interfaceC1178LlIl).mo14042li1Ii1i(i1l11l3)) ? r13 : 0;
                ?? r122 = (r0 == 0 || !i1l11l3.i1()) ? 0 : r13;
                if (length == lilArr2.length) {
                    Ilil2.f18410iILLL1 = z ? 2 : r13;
                    Ilil2.m14818LlIl(i1l11l3, r9, r122);
                    lll1iiLiil1L1l = Ilil2.Liil1L1l(r13);
                } else {
                    lll1iiLiil1L1l = null;
                }
                ?? r3 = Ilil2;
                if (lll1iiLiil1L1l == null) {
                    r3 = Ilil2;
                    if (i1l11l3.LL()) {
                        ?? Ilil3 = interfaceC1178LlIl.Ilil(abstractC1188ili);
                        Ilil3.f18410iILLL1 = 3;
                        Ilil3.m14818LlIl(i1l11l3, r9, r122);
                        lll1iiLiil1L1l = Ilil3.Liil1L1l(r13);
                        r3 = Ilil3;
                    }
                }
                ?? r123 = r3;
                if (lll1iiLiil1L1l == null) {
                    c3742ilLlliI.f18598iLLILi = iiL;
                    return null;
                }
                if (!r123.m14810ILLIi(lll1iiLiil1L1l)) {
                    c3742ilLlliI.f18598iLLILi = iiL;
                    return null;
                }
                r123.f18407IiL = r13;
                ?? Lil2 = interfaceC1178LlIl.Lil();
                if (Lil2 == 0 && interfaceC1178LlIl.mo700llL1ii().definesTargetType() && r0 != 0) {
                    i1l11l2 = null;
                    r17 = 0;
                    lll1ii = lll1iiLiil1L1l;
                    r4 = 0;
                } else {
                    llL1ii lll1iiM14809IIiI = r123.m14809IIiI(Lil2, interfaceC1178LlIl, i1l11l3);
                    i1l11l2 = null;
                    try {
                        ?? r5 = r123.f18407IiL == 3 ? r13 : 0;
                        ?? r172 = lll1iiM14809IIiI == null ? r13 : 0;
                        lll1ii = r172 != 0 ? lll1iiLiil1L1l : lll1iiM14809IIiI;
                        r4 = r172;
                        r17 = r5;
                    } catch (InferenceFailureException e) {
                        e = e;
                    }
                }
                if (lll1ii == null || (lilArrM14848 = r123.m14848(llLI1Arr, interfaceC1178LlIl, lll1ii)) == null) {
                    c3742ilLlliI.f18598iLLILi = iiL;
                    return i1l11l2;
                }
                ?? M14912IIi = abstractC1188ili.llliI().m14912IIi(i1l11l3, lilArrM14848, r123.f18415il, r4, Lil2);
                if ((interfaceC1178LlIl instanceof InterfaceC1111) && zMo579iliiL && (Lil2 == 0 || Lil2.mo579iliiL(r13))) {
                    r123.m14845(lll1ii, (InterfaceC1111) interfaceC1178LlIl, M14912IIi, Lil2);
                }
                if (r4 != 0) {
                    try {
                        I1L11L i1l11lM14817LIll = r123.m14817LIll(Lil2, M14912IIi);
                        if (i1l11lM14817LIll instanceof LIlLi) {
                            if (zMo579iliiL) {
                                if (interfaceC1178LlIl instanceof InterfaceC1111) {
                                    ((InterfaceC1111) interfaceC1178LlIl).mo14028ILl(M14912IIi, r123);
                                } else if (interfaceC1178LlIl instanceof LL1IL) {
                                    ((LL1IL) interfaceC1178LlIl).m14557ILl(M14912IIi, r123);
                                }
                            }
                            c3742ilLlliI.f18598iLLILi = iiL;
                            return i1l11lM14817LIll;
                        }
                    } catch (Throwable th) {
                        if (zMo579iliiL) {
                            if (interfaceC1178LlIl instanceof InterfaceC1111) {
                                ((InterfaceC1111) interfaceC1178LlIl).mo14028ILl(M14912IIi, r123);
                            } else if (interfaceC1178LlIl instanceof LL1IL) {
                                ((LL1IL) interfaceC1178LlIl).m14557ILl(M14912IIi, r123);
                            }
                        }
                        throw th;
                    }
                }
                if (r17 != 0) {
                    if (ilM872IiL.f19117iiIIi11) {
                        NullAnnotationMatching.m14627lLi1LL(M14912IIi, interfaceC1178LlIl, abstractC1188ili);
                    }
                    I1L11L i1l11lM14888i = M14912IIi.m14888i(abstractC1188ili, r9, interfaceC1178LlIl);
                    iiliill = M14912IIi;
                    if (i1l11lM14888i != null) {
                        if (zMo579iliiL) {
                            if (interfaceC1178LlIl instanceof InterfaceC1111) {
                                ((InterfaceC1111) interfaceC1178LlIl).mo14028ILl(M14912IIi, r123);
                            } else if (interfaceC1178LlIl instanceof LL1IL) {
                                ((LL1IL) interfaceC1178LlIl).m14557ILl(M14912IIi, r123);
                            }
                        }
                        c3742ilLlliI.f18598iLLILi = iiL;
                        return i1l11lM14888i;
                    }
                } else {
                    iiliill = new iILiiLl(M14912IIi);
                }
                if (zMo579iliiL) {
                    if (interfaceC1178LlIl instanceof InterfaceC1111) {
                        ((InterfaceC1111) interfaceC1178LlIl).mo14028ILl(iiliill, r123);
                    } else if (interfaceC1178LlIl instanceof LL1IL) {
                        ((LL1IL) interfaceC1178LlIl).m14557ILl(iiliill, r123);
                    }
                }
                c3742ilLlliI.f18598iLLILi = iiL;
                return iiliill;
            } catch (Throwable th2) {
                c3742ilLlliI.f18598iLLILi = iiL;
                throw th2;
            }
        } catch (InferenceFailureException e2) {
            e = e2;
            i1l11l2 = null;
        }
        abstractC1188ili.mo559IlL1ll1().iIli(e.getMessage(), interfaceC1178LlIl);
        c3742ilLlliI.f18598iLLILi = iiL;
        return i1l11l2;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Il1iLLi.I1L11L L1li1(Il1iLLi.I1L11L r16, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] r17, Il1iLLi.AbstractC1188ili r18, Il1iLLi.InterfaceC1178LlIl r19) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.lookup.Ll1.L1li1(Il1iLLi.I1L丨11L, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[], Il1iLLi.丨ili丨, Il1iLLi.LlIl丨):Il1iLLi.I1L丨11L");
    }

    @Override // Il1iLLi.li1Ii1i
    public Lil IL1Iii(LlLI1 llLI1) {
        LlLI1[] llLI1Arr = this.f21629l1.f21546Il1;
        int length = llLI1Arr.length;
        int i = llLI1.f18431LlI1;
        return (i >= length || !Lil.m14849iI1iI(llLI1Arr[i], llLI1)) ? llLI1 : llLI1.ilii(this.f32466iIL[llLI1.f18431LlI1]);
    }

    @Override // Il1iLLi.iI1LI, Il1iLLi.I1L11L
    /* JADX INFO: renamed from: ILL丨Ii */
    public boolean mo479ILLIi() {
        return this.f18435i1lil ? this.f21629l1.mo479ILLIi() : super.mo479ILLIi();
    }

    @Override // Il1iLLi.li1Ii1i
    public C3742il Ilil() {
        return this.f18436iLLILi;
    }

    @Override // Il1iLLi.I1L11L, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21629l1.mo482IiL(false));
        stringBuffer.append('%');
        stringBuffer.append(Typography.less);
        if (!this.f18434IIiI) {
            int length = this.f32466iIL.length;
            for (int i = 0; i < length; i++) {
                stringBuffer.append(this.f32466iIL[i].mo482IiL(false));
            }
        }
        stringBuffer.append(Typography.greater);
        int length2 = stringBuffer.length();
        char[] cArr = new char[length2];
        stringBuffer.getChars(0, length2, cArr, 0);
        return cArr;
    }

    public Lil L1ii1(Lil lil, C3742il c3742il, boolean z) {
        if (z) {
            lil = AbstractC1188ili.m858i1lL1l(this, lil);
        }
        return c3742il.m14942lIlii(lil.mo569I1L11L(), true);
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: iLiLI丨 */
    public I1L11L mo497iLiLI() {
        if (this.f32464I1iIi == null) {
            this.f32464I1iIi = this.f21629l1.m5241(this.f18436iLLILi);
        }
        return this.f32464I1iIi;
    }

    @Override // Il1iLLi.li1Ii1i
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo603lLi1LL() {
        return this.f18434IIiI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public I1L11L m14888i(AbstractC1188ili abstractC1188ili, Lil[] lilArr, InterfaceC1178LlIl interfaceC1178LlIl) {
        LlLI1[] llLI1Arr = this.f21629l1.f21546Il1;
        int length = llLI1Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return null;
            }
            LlLI1 llLI1 = llLI1Arr[i];
            Lil lil = this.f32466iIL[i];
            int i2 = IIi1II()[llLI1.m14876ili(this, lil, abstractC1188ili, interfaceC1178LlIl instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii ? (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) interfaceC1178LlIl : null).ordinal()];
            if (i2 == 3) {
                this.f358ilILI |= 256;
            } else if (i2 == 4) {
                int length2 = lilArr.length;
                Lil[] lilArr2 = new Lil[length2 + 2];
                System.arraycopy(lilArr, 0, lilArr2, 0, length2);
                lilArr2[length2] = lil;
                lilArr2[length2 + 1] = llLI1;
                return new LIlLi(this, this.f21629l1.f360ILlLl, lilArr2, 10);
            }
            i++;
        }
    }

    @Override // Il1iLLi.I1L11L
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public I1L11L mo517iILLl() {
        return this.f18434IIiI ? this : this.f21629l1;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final Ll1 m14889llI11I(AbstractC1188ili abstractC1188ili, iILLl iilll) {
        LlLI1[] llLI1Arr = this.f21629l1.f21546Il1;
        int length = llLI1Arr.length;
        Lil lil = iilll.f21678Ilil;
        if (lil != null) {
            this.f361II.mo592iILLl(abstractC1188ili, lil, iilll, 2);
            if (iilll.f483IL == 1) {
                return null;
            }
        }
        for (int i = 0; i < length; i++) {
            LlLI1 llLI1 = llLI1Arr[i];
            Lil lil2 = this.f32466iIL[i];
            boolean zLIlIl = Lil.lIlIl(lil2, llLI1);
            if (Lil.m14849iI1iI(llLI1.f18430Lilil, llLI1.f18429LLi1)) {
                Lil lilM858i1lL1l = AbstractC1188ili.m858i1lL1l(this, llLI1.f18429LLi1);
                lil2.mo592iILLl(abstractC1188ili, lilM858i1lL1l, iilll, 2);
                if (iilll.f483IL == 1) {
                    return null;
                }
                if (zLIlIl) {
                    lilM858i1lL1l.mo592iILLl(abstractC1188ili, lil2, iilll, 1);
                    if (iilll.f483IL == 1) {
                        return null;
                    }
                }
            }
            int length2 = llLI1.f32462LIIL.length;
            for (int i2 = 0; i2 < length2; i2++) {
                Lil lilM858i1lL1l2 = AbstractC1188ili.m858i1lL1l(this, llLI1.f32462LIIL[i2]);
                lil2.mo592iILLl(abstractC1188ili, lilM858i1lL1l2, iilll, 2);
                if (iilll.f483IL == 1) {
                    return null;
                }
                if (zLIlIl) {
                    lilM858i1lL1l2.mo592iILLl(abstractC1188ili, lil2, iilll, 1);
                    if (iilll.f483IL == 1) {
                        return null;
                    }
                }
            }
        }
        if (!m14886I11IIi(abstractC1188ili, llLI1Arr, iilll, true)) {
            return null;
        }
        for (int i3 = 0; i3 < length; i3++) {
            Lil[] lilArr = iilll.f484IiL;
            Lil lil3 = lilArr[i3];
            if (lil3 != null) {
                this.f32466iIL[i3] = lil3;
            } else {
                Lil[] lilArr2 = this.f32466iIL;
                Lil lilM14871LLIl11l = llLI1Arr[i3].m14871LLIl11l();
                lilArr[i3] = lilM14871LLIl11l;
                lilArr2[i3] = lilM14871LLIl11l;
            }
        }
        this.f32466iIL = AbstractC1188ili.m860iLl(this, this.f32466iIL);
        Lil lil4 = this.f361II;
        Lil lilM858i1lL1l3 = AbstractC1188ili.m858i1lL1l(this, lil4);
        this.f361II = lilM858i1lL1l3;
        this.f18437lll = iilll.f486lLi1LL && Lil.lIlIl(lilM858i1lL1l3, lil4);
        this.f21547LLl = AbstractC1188ili.m860iLl(this, this.f21547LLl);
        AbstractC3741ILl[] abstractC3741ILlArrM864Lii = AbstractC1188ili.m864Lii(this, this.f362i1iIiI);
        this.f362i1iIiI = abstractC3741ILlArrM864Lii;
        if (abstractC3741ILlArrM864Lii == null) {
            this.f362i1iIiI = I1I.f32401LIIiL;
        }
        long j = this.f358ilILI;
        if ((j & 128) == 0) {
            if ((this.f361II.f18424ILlLl & 128) != 0) {
                this.f358ilILI = j | 128;
                return this;
            }
            int length3 = this.f21547LLl.length;
            for (int i4 = 0; i4 < length3; i4++) {
                if ((this.f21547LLl[i4].f18424ILlLl & 128) != 0) {
                    this.f358ilILI |= 128;
                    return this;
                }
            }
            int length4 = this.f362i1iIiI.length;
            for (int i5 = 0; i5 < length4; i5++) {
                if ((this.f362i1iIiI[i5].f18424ILlLl & 128) != 0) {
                    this.f358ilILI |= 128;
                    return this;
                }
            }
        }
        return this;
    }

    public static Ll1 Li1l(AbstractC1188ili abstractC1188ili, I1L11L i1l11l, Lil[] lilArr, Lil[] lilArr2, iILLl iilll) {
        int iMo14733L11;
        if (i1l11l.LL()) {
            int length = lilArr2.length;
            int i = length - 1;
            int length2 = lilArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                lilArr2[i2].mo592iILLl(abstractC1188ili, lilArr[i2], iilll, 1);
                if (iilll.f483IL == 1) {
                    return null;
                }
            }
            if (i < length2) {
                Lil lilM14732IlLLl = lilArr2[i];
                Lil lil = lilArr[i];
                if (length != length2 || (lil != Lil.f32458iIiII && ((iMo14733L11 = lil.mo14733L11()) == 0 || (iMo14733L11 == 1 && lil.IL1().ill1LI1l())))) {
                    lilM14732IlLLl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilM14732IlLLl).m14732IlLLl();
                }
                while (i < length2) {
                    lilM14732IlLLl.mo592iILLl(abstractC1188ili, lilArr[i], iilll, 1);
                    if (iilll.f483IL == 1) {
                        return null;
                    }
                    i++;
                }
            }
        } else {
            int length3 = lilArr2.length;
            for (int i3 = 0; i3 < length3; i3++) {
                lilArr2[i3].mo592iILLl(abstractC1188ili, lilArr[i3], iilll, 1);
                if (iilll.f483IL == 1) {
                    return null;
                }
            }
        }
        LlLI1[] llLI1Arr = i1l11l.f21546Il1;
        if (!m14886I11IIi(abstractC1188ili, llLI1Arr, iilll, false)) {
            return null;
        }
        Lil[] lilArr3 = iilll.f484IiL;
        int length4 = llLI1Arr.length;
        Lil[] lilArr4 = lilArr3;
        for (int i4 = 0; i4 < length4; i4++) {
            Lil lil2 = lilArr3[i4];
            if (lil2 == null) {
                if (lilArr4 == lilArr3) {
                    lilArr4 = new Lil[length4];
                    System.arraycopy(lilArr3, 0, lilArr4, 0, i4);
                }
                lilArr4[i4] = llLI1Arr[i4];
            } else if (lilArr4 != lilArr3) {
                lilArr4[i4] = lil2;
            }
        }
        return abstractC1188ili.llliI().m14922L1l(i1l11l, lilArr4);
    }

    public Ll1(I1L11L i1l11l, Lil[] lilArr, C3742il c3742il, boolean z, boolean z2, Lil lil) {
        this.f18436iLLILi = c3742il;
        this.f18438lLILiL = z;
        this.f32465IiIllLI = lil;
        this.f359lilIL = i1l11l.f359lilIL;
        this.f360ILlLl = i1l11l.f360ILlLl;
        this.f21552lili = i1l11l.f21552lili;
        if (z && i1l11l.i1() && this.f21552lili.iIlL1()) {
            this.f21552lili = (AbstractC3741ILl) c3742il.m14942lIlii(this.f21552lili.mo569I1L11L(), false);
        }
        this.f21546Il1 = I1I.f18365i1i;
        this.f32466iIL = lilArr;
        this.f18434IIiI = false;
        this.f358ilILI = i1l11l.f358ilILI;
        this.f21629l1 = i1l11l;
        this.f21547LLl = AbstractC1188ili.m860iLl(this, i1l11l.f21547LLl);
        if (z) {
            this.f361II = L1ii1(i1l11l.f361II, c3742il, z2);
            this.f362i1iIiI = new AbstractC3741ILl[i1l11l.f362i1iIiI.length];
            int i = 0;
            while (true) {
                AbstractC3741ILl[] abstractC3741ILlArr = i1l11l.f362i1iIiI;
                if (i >= abstractC3741ILlArr.length) {
                    break;
                }
                this.f362i1iIiI[i] = (AbstractC3741ILl) L1ii1(abstractC3741ILlArr[i], c3742il, false);
                i++;
            }
        } else {
            this.f361II = AbstractC1188ili.m858i1lL1l(this, i1l11l.f361II);
            this.f362i1iIiI = AbstractC1188ili.m864Lii(this, i1l11l.f362i1iIiI);
        }
        if (this.f362i1iIiI == null) {
            this.f362i1iIiI = I1I.f32401LIIiL;
        }
        long j = this.f358ilILI;
        if ((j & 128) == 0) {
            if ((this.f361II.f18424ILlLl & 128) != 0) {
                this.f358ilILI = j | 128;
            } else {
                int length = this.f21547LLl.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        int length2 = this.f362i1iIiI.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                break;
                            }
                            if ((this.f362i1iIiI[i3].f18424ILlLl & 128) != 0) {
                                this.f358ilILI |= 128;
                                break;
                            }
                            i3++;
                        }
                    } else {
                        if ((this.f21547LLl[i2].f18424ILlLl & 128) != 0) {
                            this.f358ilILI |= 128;
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        this.f18435i1lil = true;
        this.f357IlL = i1l11l.f357IlL;
        this.f21549iIiII = i1l11l.f21549iIiII;
        int length3 = this.f21547LLl.length;
        for (int i4 = 0; i4 < length3; i4++) {
            if (this.f21547LLl[i4] == Lil.f32458iIiII && (i1l11l.f21547LLl[i4].f18424ILlLl & 108086391056891904L) == 72057594037927936L) {
                if (this.f357IlL == null) {
                    this.f357IlL = new Boolean[length3];
                }
                this.f357IlL[i4] = Boolean.TRUE;
            }
        }
    }
}
