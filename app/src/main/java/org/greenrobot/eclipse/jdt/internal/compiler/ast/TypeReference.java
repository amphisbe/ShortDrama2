package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.IillIi;
import Il1iLLi.LL;
import java.util.List;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p185lil.I;
import p185lil.ILI;
import p185lil.LII;
import p185lil.iil1;
import p185lil.ill1LI1l;
import p185lil.li1Ii1i;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class TypeReference extends ILL {

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public static final TypeReference[] f18253iI1II = new TypeReference[0];

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public Annotation[][] f18254I1l = null;

    public enum AnnotationPosition {
        MAIN_TYPE,
        LEAF_TYPE,
        ANY;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AnnotationPosition[] valuesCustom() {
            AnnotationPosition[] annotationPositionArrValuesCustom = values();
            int length = annotationPositionArrValuesCustom.length;
            AnnotationPosition[] annotationPositionArr = new AnnotationPosition[length];
            System.arraycopy(annotationPositionArrValuesCustom, 0, annotationPositionArr, 0, length);
            return annotationPositionArr;
        }
    }

    public static class IL1Iii extends L1IIlli.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f32320I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f32321IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ILL f32322ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f32323Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f18255IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public li1Ii1i f18256iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public IIiI f18257lLi1LL;

        public IL1Iii(iILLl iilll, int i, int i2, List list) {
            this.f18255IL = 0;
            this.f32323Ilil = 0;
            this.f32321IL1Iii = list;
            this.f32322ILil = iilll.f17850Ill;
            this.f32320I1I = i;
            this.f18255IL = i2;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: IL11L丨 */
        public void mo1351IL11L(li1Ii1i li1ii1i, C1187il c1187il) {
            this.f18256iILLL1 = null;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: L11Li丨 */
        public boolean mo1368L11Li(I1I i1i, C1187il c1187il) {
            if ((i1i.f18149lILiL & 536870912) == 0) {
                return true;
            }
            int i = this.f18257lLi1LL.f364IlL;
            for (int i2 = 0; i2 < i; i2++) {
                int[] iArr = this.f18257lLi1LL.f21559iii;
                int i3 = i2 << 1;
                if (iArr[i3] != iArr[i3 + 1]) {
                    return true;
                }
            }
            return false;
        }

        @Override // L1IIlli.IL1Iii
        public boolean i11LI(I1I i1i, IL il2) {
            if ((i1i.f18149lILiL & 536870912) == 0) {
                return true;
            }
            int i = this.f18257lLi1LL.f364IlL;
            for (int i2 = 0; i2 < i; i2++) {
                int[] iArr = this.f18257lLi1LL.f21559iii;
                int i3 = i2 << 1;
                if (iArr[i3] != iArr[i3 + 1]) {
                    return true;
                }
            }
            return false;
        }

        @Override // L1IIlli.IL1Iii
        public boolean ilIlIiI(I11li1 i11li1, C1187il c1187il) {
            int i = this.f18257lLi1LL.f364IlL;
            for (int i2 = 0; i2 < i; i2++) {
                int[] iArr = this.f18257lLi1LL.f21559iii;
                int i3 = i2 << 1;
                if (iArr[i3] != iArr[i3 + 1]) {
                    return true;
                }
            }
            return false;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨L1I1Ll */
        public boolean mo1451L1I1Ll(li1Ii1i li1ii1i, C1187il c1187il) {
            this.f18256iILLL1 = li1ii1i;
            return true;
        }

        @Override // L1IIlli.IL1Iii
        public boolean IL(ill1LI1l ill1li1l, C1187il c1187il) {
            return m14643Lii(ill1li1l);
        }

        @Override // L1IIlli.IL1Iii
        public boolean IlLLII1I(iil1 iil1Var, C1187il c1187il) {
            return m14643Lii(iil1Var);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean m14643Lii(org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation r6) {
            /*
                r5 = this;
                boolean r0 = r6.m14497LllL()
                r1 = 1
                if (r0 == 0) goto L12
                l丨LIL.IL1Iii r0 = new l丨LIL.IL1Iii
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r2 = r5.f32322ILil
                int r3 = r5.f32320I1I
                r4 = 2
                r0.<init>(r6, r2, r3, r4)
                goto L23
            L12:
                boolean r0 = r6.lILIlI()
                if (r0 == 0) goto L22
                l丨LIL.IL1Iii r0 = new l丨LIL.IL1Iii
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r2 = r5.f32322ILil
                int r3 = r5.f32320I1I
                r0.<init>(r6, r2, r3, r1)
                goto L23
            L22:
                r0 = 0
            L23:
                if (r0 == 0) goto L55
                l丨丨il.丨li1Ii1i r6 = r5.f18256iILLL1
                r0.f17532IiL = r6
                int r6 = r5.f32320I1I
                if (r6 == 0) goto L4c
                if (r6 == r1) goto L4c
                r2 = 22
                if (r6 == r2) goto L4c
                r2 = 23
                if (r6 == r2) goto L4c
                switch(r6) {
                    case 16: goto L4c;
                    case 17: goto L43;
                    case 18: goto L43;
                    default: goto L3a;
                }
            L3a:
                switch(r6) {
                    case 64: goto L3e;
                    case 65: goto L3e;
                    case 66: goto L4c;
                    case 67: goto L4c;
                    case 68: goto L4c;
                    case 69: goto L4c;
                    case 70: goto L4c;
                    case 71: goto L43;
                    case 72: goto L43;
                    case 73: goto L43;
                    case 74: goto L43;
                    case 75: goto L43;
                    default: goto L3d;
                }
            L3d:
                goto L50
            L3e:
                Il1iLLi.IIi丨丨I r6 = r5.f18257lLi1LL
                r0.f17533iILLL1 = r6
                goto L50
            L43:
                int r6 = r5.f32323Ilil
                r0.f31743Ilil = r6
                int r6 = r5.f18255IL
                r0.f17531IL = r6
                goto L50
            L4c:
                int r6 = r5.f18255IL
                r0.f17531IL = r6
            L50:
                java.util.List r6 = r5.f32321IL1Iii
                r6.add(r0)
            L55:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference.IL1Iii.m14643Lii(org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation):boolean");
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: 丨l丨L1 */
        public boolean mo1474lL1(I i, C1187il c1187il) {
            return m14643Lii(i);
        }

        public IL1Iii(I11li1 i11li1, int i, IIiI iIiI, List list) {
            this.f18255IL = 0;
            this.f32323Ilil = 0;
            this.f32321IL1Iii = list;
            this.f32322ILil = i11li1.f17850Ill;
            this.f32320I1I = i;
            this.f18257lLi1LL = iIiI;
        }

        public IL1Iii(I11li1 i11li1, int i, int i2, List list) {
            this.f18255IL = 0;
            this.f32323Ilil = 0;
            this.f32321IL1Iii = list;
            this.f32322ILil = i11li1.f17850Ill;
            this.f32320I1I = i;
            this.f18255IL = i2;
        }

        public IL1Iii(TypeReference typeReference, int i, List list) {
            this.f18255IL = 0;
            this.f32323Ilil = 0;
            this.f32321IL1Iii = list;
            this.f32322ILil = typeReference;
            this.f32320I1I = i;
        }

        public IL1Iii(ILL ill, int i, int i2, List list) {
            this.f32323Ilil = 0;
            this.f32321IL1Iii = list;
            this.f32322ILil = ill;
            this.f18255IL = i2;
            this.f32320I1I = i;
        }

        public IL1Iii(TypeReference typeReference, int i, int i2, int i3, List list) {
            this.f32321IL1Iii = list;
            this.f32322ILil = typeReference;
            this.f18255IL = i2;
            this.f32320I1I = i;
            this.f32323Ilil = i3;
        }
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public static boolean m14633IlLLl(Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (annotation != null && annotation.Ili(96)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public Annotation[][] m14635IiL(int i, Annotation[][] annotationArr) {
        Annotation[][] annotationArrLLii1I = LLii1I(true);
        int iL1L = l1L();
        if (annotationArrLLii1I == null && annotationArr == null) {
            return null;
        }
        int i2 = i + iL1L;
        Annotation[][] annotationArr2 = new Annotation[i2][];
        int i3 = 0;
        if (annotationArrLLii1I != null) {
            for (int i4 = 0; i4 < iL1L; i4++) {
                annotationArr2[i4] = annotationArrLLii1I[i4];
            }
        }
        if (annotationArr != null) {
            while (iL1L < i2) {
                annotationArr2[iL1L] = annotationArr[i3];
                iL1L++;
                i3++;
            }
        }
        return annotationArr2;
    }

    /* JADX INFO: renamed from: Ii丨丨Li */
    public boolean mo14205IiLi() {
        return false;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public Annotation[][] m14636IlILil() {
        return LLii1I(false);
    }

    public abstract char[] Ili();

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return iil1il;
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14638LI1l(C1187il c1187il, boolean z) {
        return mo141581(c1187il, z, 0);
    }

    public int LIlIlIL() {
        return 0;
    }

    /* JADX INFO: renamed from: LI丨I1 */
    public void mo14147LII1(Annotation[][] annotationArr) {
    }

    public boolean LLIIllII() {
        return false;
    }

    public Annotation[][] LLii1I(boolean z) {
        return null;
    }

    /* JADX INFO: renamed from: Lii1i丨i */
    public boolean mo14195Lii1ii() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil Lli(IL il2) {
        return mo14194L1l(il2, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: Lll丨I11 */
    public boolean mo14045LllI11() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public abstract void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il);

    /* JADX INFO: renamed from: iL1丨1ll */
    public abstract TypeReference mo14047iL11ll(int i, Annotation[][] annotationArr, boolean z);

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil ii1(C1187il c1187il, AbstractC3741ILl abstractC3741ILl, int i) {
        return mo141581(c1187il, true, 64);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public abstract void mo14048ii1(L1IIlli.IL1Iii iL1Iii, IL il2);

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void m14640iiLL(AbstractC1188ili abstractC1188ili) {
    }

    public TypeReference[][] l1ILIl() {
        return null;
    }

    public int l1L() {
        return 0;
    }

    public abstract char[][] lILIlI();

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public void m14642lIiILl1(AbstractC1188ili abstractC1188ili, int i) {
        C1187il c1187ilM857iiLL;
        long[] jArr;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        Annotation[][] annotationArrM14636IlILil = m14636IlILil();
        if ((this.f18254I1l != null || annotationArrM14636IlILil != null) && (c1187ilM857iiLL = AbstractC1188ili.m857iiLL(abstractC1188ili)) != null) {
            int iL1L = l1L();
            if (this.f18254I1l != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14518li11 = org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14518li11(c1187ilM857iiLL, this.f18254I1l, this.f32223LlIILI.IL1());
                if (iL1L > 0) {
                    lilM14518li11 = abstractC1188ili.llliI().m14958l(lilM14518li11, iL1L);
                }
                this.f32223LlIILI = lilM14518li11;
            }
            if (annotationArrM14636IlILil != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14518li112 = org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14518li11(c1187ilM857iiLL, annotationArrM14636IlILil, this.f32223LlIILI);
                this.f32223LlIILI = lilM14518li112;
                if ((lilM14518li112 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) && (jArr = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilM14518li112).f18373IIiI) != null) {
                    for (int i2 = 0; i2 < iL1L; i2++) {
                        if ((jArr[i2] & 108086391056891904L) == 108086391056891904L) {
                            abstractC1188ili.mo559IlL1ll1().m15958LL(annotationArrM14636IlILil[i2]);
                            jArr[i2] = 0;
                        }
                    }
                }
            }
        }
        if (!abstractC1188ili.m872IiL().f19117iiIIi11 || (lil = this.f32223LlIILI) == null || (108086391056891904L & lil.f18424ILlLl) != 0 || lil.mo14863IL1iLI() || this.f32223LlIILI.mo574LllI11() || i == 0 || !abstractC1188ili.ILI1Ll(i, this.f32219ilIlIiI)) {
            return;
        }
        if (i == 256 && this.f32223LlIILI.f18423lilIL == 1) {
            abstractC1188ili.mo559IlL1ll1().m16114lIliI(this);
        } else {
            C3742il c3742ilLlliI = abstractC1188ili.llliI();
            this.f32223LlIILI = c3742ilLlliI.m14957lL(this.f32223LlIILI, new Il1iLLi.ILil[]{c3742ilLlliI.m14911I()});
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(C1187il c1187il) {
        return m14638LI1l(c1187il, true);
    }

    /* JADX INFO: renamed from: 丨iIli1 */
    public void mo14620iIli1(AbstractC1188ili abstractC1188ili) {
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L */
    public int mo14122IiL() {
        return 1;
    }

    /* JADX INFO: renamed from: 丨丨I丨 */
    public TypeReference[] mo14159I() {
        return new TypeReference[]{this};
    }

    /* JADX INFO: renamed from: 丨丨LllL */
    public abstract org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14049LllL(AbstractC1188ili abstractC1188ili);

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public static final TypeReference m14634LilI(int i, int i2, Annotation[][] annotationArr) {
        if (i2 == 0) {
            switch (i) {
                case 2:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1.f32429l1, 0L);
                case 3:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI.f32429l1, 0L);
                case 4:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili.f32429l1, 0L);
                case 5:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL.f32429l1, 0L);
                case 6:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1.f32429l1, 0L);
                case 7:
                default:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl.f32429l1, 0L);
                case 8:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii.f32429l1, 0L);
                case 9:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI.f32429l1, 0L);
                case 10:
                    return new ILI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll.f32429l1, 0L);
            }
        }
        switch (i) {
            case 2:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32455Il1.f32429l1, i2, annotationArr, 0L);
            case 3:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18422i1iIiI.f32429l1, i2, annotationArr, 0L);
            case 4:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32461lili.f32429l1, i2, annotationArr, 0L);
            case 5:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18420IlL.f32429l1, i2, annotationArr, 0L);
            case 6:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1.f32429l1, i2, annotationArr, 0L);
            case 7:
            default:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl.f32429l1, i2, annotationArr, 0L);
            case 8:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii.f32429l1, i2, annotationArr, 0L);
            case 9:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18421ilILI.f32429l1, i2, annotationArr, 0L);
            case 10:
                return new lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll.f32429l1, i2, annotationArr, 0L);
        }
    }

    public boolean I1LilL() {
        return (this.f18149lILiL & 16384) != 0;
    }

    public void I1i1LL1(int i, int i2, int i3, List list) {
        iI(new IL1Iii(this, i, i2, i3, list), null);
    }

    public void IlILI(AbstractC1188ili abstractC1188ili, Il1iLLi.li1Ii1i li1ii1i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i) {
        if (lilArr != null && lilArr.length > i) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i];
            if (lil.I1() && NullAnnotationMatching.I1I(lil, this.f32223LlIILI, null, li1ii1i, -1, null, NullAnnotationMatching.CheckMode.BOUND_CHECK).m14630L11I()) {
                abstractC1188ili.mo559IlL1ll1().m16213ii1iL(lil, this.f32223LlIILI, this);
            }
        }
        IliI(abstractC1188ili);
    }

    public void IliI(AbstractC1188ili abstractC1188ili) {
        if (this.f32223LlIILI.IL1().ill1LI1l() && lLi(AnnotationPosition.LEAF_TYPE)) {
            abstractC1188ili.mo559IlL1ll1().m15977L(this, this.f18254I1l[0], this.f32223LlIILI.f18424ILlLl & 108086391056891904L);
        }
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public void m14637IiILI(int i, List list) {
        iI(new IL1Iii(this, i, list), null);
    }

    public void LI1(int i, int i2, List list, Annotation[] annotationArr) {
        IL1Iii iL1Iii = new IL1Iii(this, i, i2, list);
        int length = annotationArr == null ? 0 : annotationArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            annotationArr[i3].iI(iL1Iii, null);
        }
        iI(iL1Iii, null);
    }

    public boolean LLlIiil(AbstractC1188ili abstractC1188ili) {
        p18811.IL ilM872IiL = abstractC1188ili != null ? abstractC1188ili.m872IiL() : null;
        if (ilM872IiL != null && ilM872IiL.f19110L11I < 3538944) {
            return false;
        }
        char[][] cArrLILIlI = lILIlI();
        return cArrLILIlI.length == 1 && p046LIIi.ILil.I11li1(cArrLILIlI[0], TypeConstants.f32528Liil1L1l);
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public void m14639iIL(int i, int i2, List list) {
        iI(new IL1Iii(this, i, i2, list), null);
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil il(AbstractC1188ili abstractC1188ili, int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLlI;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        i1iL1(abstractC1188ili);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f32223LlIILI;
        if (lil != null) {
            if (lil.Lil()) {
                return this.f32223LlIILI;
            }
            int iMo605lIlii = this.f32223LlIILI.mo605lIlii();
            if ((iMo605lIlii == 1 || iMo605lIlii == 2 || iMo605lIlii == 5) && (lilLlI = this.f32223LlIILI.llI()) != null) {
                return abstractC1188ili.llliI().m14942lIlii(lilLlI, false);
            }
            return null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14049LllL = mo14049LllL(abstractC1188ili);
        this.f32223LlIILI = lilMo14049LllL;
        if (lilMo14049LllL == null) {
            return null;
        }
        boolean zLil = lilMo14049LllL.Lil();
        if (!zLil) {
            if (LLlIiil(abstractC1188ili)) {
                LLI(abstractC1188ili);
            } else {
                lILi1lLl(abstractC1188ili);
            }
            int iMo605lIlii2 = lilMo14049LllL.mo605lIlii();
            if ((iMo605lIlii2 != 1 && iMo605lIlii2 != 2 && iMo605lIlii2 != 5) || (lilMo14049LllL = lilMo14049LllL.llI()) == null) {
                return null;
            }
        }
        if (lilMo14049LllL.I1IILIIL() && ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lilMo14049LllL).f32412l1 == org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1) {
            abstractC1188ili.mo559IlL1ll1().lL(this);
            return null;
        }
        if (!(this instanceof LII) && m14522LlIl(lilMo14049LllL, abstractC1188ili)) {
            Li1iLi(lilMo14049LllL, abstractC1188ili);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14942lIlii = abstractC1188ili.llliI().m14942lIlii(lilMo14049LllL, false);
        if (lilM14942lIlii.IL1().m14851IL11L() && (this.f18149lILiL & 1073741824) == 0 && abstractC1188ili.m872IiL().m15575IL(536936448) != 256) {
            abstractC1188ili.mo559IlL1ll1().lILI(this, lilM14942lIlii);
        }
        if (!zLil) {
            m14642lIiILl1(abstractC1188ili, 0);
            return lilM14942lIlii;
        }
        this.f32223LlIILI = lilM14942lIlii;
        m14642lIiILl1(abstractC1188ili, i);
        return this.f32223LlIILI;
    }

    public Annotation illl(long j) {
        Annotation[] annotationArr;
        Annotation[][] annotationArr2 = this.f18254I1l;
        if (annotationArr2 == null || (annotationArr = annotationArr2[annotationArr2.length - 1]) == null) {
            return null;
        }
        int i = j == 72057594037927936L ? 32 : 64;
        for (int i2 = 0; i2 < annotationArr.length; i2++) {
            Annotation annotation = annotationArr[i2];
            if (annotation != null && annotation.Ili(i)) {
                return annotationArr[i2];
            }
        }
        return null;
    }

    public boolean lLi(AnnotationPosition annotationPosition) {
        Annotation[][] annotationArr = this.f18254I1l;
        if (annotationArr != null) {
            if (annotationPosition == AnnotationPosition.MAIN_TYPE) {
                return m14633IlLLl(annotationArr[annotationArr.length - 1]);
            }
            for (Annotation[] annotationArr2 : annotationArr) {
                if (m14633IlLLl(annotationArr2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨I11 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14204I11(IL il2, AbstractC3741ILl abstractC3741ILl, int i) {
        LL ll2 = il2.f18404lLi1LL.f17837I1IlL;
        try {
            if (ll2.m14787ii111i()) {
                long j = ll2.f18424ILlLl;
                z = (j & 524288) == 0;
                ll2.f18424ILlLl = j | 524288;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14194L1l = mo14194L1l(il2, 64);
            if (z) {
                ll2.f18424ILlLl = (-524289) & ll2.f18424ILlLl;
            }
            return lilMo14194L1l;
        } catch (Throwable th) {
            if (z) {
                ll2.f18424ILlLl = (-524289) & ll2.f18424ILlLl;
            }
            throw th;
        }
    }

    public void L11LlL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili, int i) {
        abstractC1188ili.mo559IlL1ll1().m16156IiIi(lil, this, i);
    }

    public char[][] LIIIiI() {
        return lILIlI();
    }

    public void LLI(AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().IiLlL(this);
    }

    public void Li1iLi(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m16156IiIi(lil, this, Integer.MAX_VALUE);
    }

    public final void i1iL1(AbstractC1188ili abstractC1188ili) {
        String str;
        char[] cArr;
        char[][] cArrLILIlI = lILIlI();
        if (cArrLILIlI != null && (cArr = cArrLILIlI[0]) != null) {
            str = new String(cArr);
        } else {
            str = null;
        }
        long j = abstractC1188ili.m872IiL().f19110L11I;
        if (j >= 3735552 && str != null && "yield".equals(new String(str))) {
            if (j == 3735552 && abstractC1188ili.m872IiL().f19114iI1LI) {
                abstractC1188ili.mo559IlL1ll1().m15999i11LL(this);
            } else {
                abstractC1188ili.mo559IlL1ll1().LI1I1Ii(this);
            }
        }
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14641il1L(IL il2) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLli = Lli(il2);
        if (lilLli == null) {
            return null;
        }
        if (lilLli.mo14863IL1iLI()) {
            if (this.f32223LlIILI.Lil()) {
                this.f32223LlIILI = new IillIi(lILIlI(), (AbstractC3741ILl) this.f32223LlIILI, 9);
                lILi1lLl(il2);
            }
            return null;
        }
        return lilLli;
    }

    public void l11(AbstractC1188ili abstractC1188ili, TypeReference[] typeReferenceArr) {
        if (abstractC1188ili.llliI().m14956ili() && typeReferenceArr != null) {
            for (TypeReference typeReference : typeReferenceArr) {
                if (typeReference.f32223LlIILI != null) {
                    typeReference.IliI(abstractC1188ili);
                }
            }
        }
    }

    public void lILi1lLl(AbstractC1188ili abstractC1188ili) {
        abstractC1188ili.mo559IlL1ll1().m16150II(this, this.f32223LlIILI);
    }

    /* JADX INFO: renamed from: 丨L1l */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14194L1l(IL il2, int i) {
        return il(il2, i);
    }

    /* JADX INFO: renamed from: 丨丨1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo141581(C1187il c1187il, boolean z, int i) {
        return il(c1187il, i);
    }
}
