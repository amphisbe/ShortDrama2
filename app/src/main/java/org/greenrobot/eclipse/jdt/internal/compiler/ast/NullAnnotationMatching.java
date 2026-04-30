package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.AbstractC1185IiIi;
import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.InterfaceC1178LlIl;
import Il1iLLi.LIlLi;
import Il1iLLi.iil1;
import Il1iLLi.lIlIl;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p185lil.C3715lL;
import p185lil.InterfaceC1111;
import p185lil.iILilI;
import p18811.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class NullAnnotationMatching {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final NullAnnotationMatching f32314Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final NullAnnotationMatching f18246IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ int[] f18247IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final NullAnnotationMatching f18248iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final NullAnnotationMatching f18249lLi1LL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f32315I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f32316IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f32317ILil;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class CheckMode {
        public static final CheckMode BOUND_CHECK;
        public static final CheckMode BOUND_SUPER_CHECK;
        public static final CheckMode COMPATIBLE;
        private static final /* synthetic */ CheckMode[] ENUM$VALUES;
        public static final CheckMode EXACT;
        public static final CheckMode OVERRIDE;
        public static final CheckMode OVERRIDE_RETURN;

        public enum I1I extends CheckMode {
            public I1I(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.CheckMode
            public boolean requiredNullableMatchesAll() {
                return true;
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.CheckMode
            public CheckMode toDetail() {
                return CheckMode.OVERRIDE;
            }
        }

        public enum IL1Iii extends CheckMode {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.CheckMode
            public boolean requiredNullableMatchesAll() {
                return true;
            }
        }

        public enum ILil extends CheckMode {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.CheckMode
            public CheckMode toDetail() {
                return CheckMode.OVERRIDE;
            }
        }

        private CheckMode(String str, int i) {
        }

        public boolean requiredNullableMatchesAll() {
            return false;
        }

        static {
            IL1Iii iL1Iii = new IL1Iii("COMPATIBLE", 0);
            COMPATIBLE = iL1Iii;
            CheckMode checkMode = new CheckMode("EXACT", 1);
            EXACT = checkMode;
            CheckMode checkMode2 = new CheckMode("BOUND_CHECK", 2);
            BOUND_CHECK = checkMode2;
            CheckMode checkMode3 = new CheckMode("BOUND_SUPER_CHECK", 3);
            BOUND_SUPER_CHECK = checkMode3;
            ILil iLil = new ILil("OVERRIDE_RETURN", 4);
            OVERRIDE_RETURN = iLil;
            I1I i1i = new I1I("OVERRIDE", 5);
            OVERRIDE = i1i;
            ENUM$VALUES = new CheckMode[]{iL1Iii, checkMode, checkMode2, checkMode3, iLil, i1i};
        }

        public /* synthetic */ CheckMode(String str, int i, CheckMode checkMode) {
            this(str, i);
        }

        public static CheckMode valueOf(String str) {
            return (CheckMode) Enum.valueOf(CheckMode.class, str);
        }

        public static CheckMode[] values() {
            CheckMode[] checkModeArr = ENUM$VALUES;
            int length = checkModeArr.length;
            CheckMode[] checkModeArr2 = new CheckMode[length];
            System.arraycopy(checkModeArr, 0, checkModeArr2, 0, length);
            return checkModeArr2;
        }

        public CheckMode toDetail() {
            return EXACT;
        }
    }

    public enum I1I {
        OK,
        LEGACY_WARNING,
        UNCHECKED,
        MISMATCH;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static I1I[] valuesCustom() {
            I1I[] i1iArrValuesCustom = values();
            int length = i1iArrValuesCustom.length;
            I1I[] i1iArr = new I1I[length];
            System.arraycopy(i1iArrValuesCustom, 0, i1iArr, 0, length);
            return i1iArr;
        }

        public boolean isAnyMismatch() {
            return compareTo(LEGACY_WARNING) > 0;
        }

        public I1I max(I1I i1i) {
            if (compareTo(i1i) < 0) {
                return i1i;
            }
            return this;
        }
    }

    public class IL1Iii extends NullAnnotationMatching {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final /* synthetic */ int f32318ILL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final /* synthetic */ I1L11L f18251L11I;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final /* synthetic */ ILL f18252il;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(I1I i1i, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, I1L11L i1l11l, ILL ill, int i2) {
            super(i1i, i, lil);
            this.f18251L11I = i1l11l;
            this.f18252il = ill;
            this.f32318ILL = i2;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching
        /* JADX INFO: renamed from: lI丨lii */
        public void mo14631lIlii(AbstractC1188ili abstractC1188ili) {
            abstractC1188ili.mo559IlL1ll1().m15907IlII(abstractC1188ili.llliI(), this.f18251L11I, this.f18252il, this.f32318ILL);
        }
    }

    public static class ILil extends lIlIl {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public AbstractC3741ILl f32319ILil;

        /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[RETURN] */
        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: I丨iL */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo777IiL(Il1iLLi.IliLL1i r11) {
            /*
                r10 = this;
                long r0 = r11.f18424ILlLl
                r2 = 108086391056891904(0x180000000000000, double:1.8665272370064378E-301)
                long r0 = r0 & r2
                int r4 = r11.f378LLil1iI
                r5 = 1
                if (r4 == r5) goto L17
                r6 = 2
                if (r4 == r6) goto Le
                goto L1e
            Le:
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r11.f381Lilil
                long r6 = r4.f18424ILlLl
                r8 = 36028797018963968(0x80000000000000, double:2.8480945388892178E-306)
            L14:
                long r6 = r6 & r8
                long r0 = r0 | r6
                goto L1e
            L17:
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r4 = r11.f381Lilil
                long r6 = r4.f18424ILlLl
                r8 = 72057594037927936(0x100000000000000, double:7.2911220195563975E-304)
                goto L14
            L1e:
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L26
                r10.f32319ILil = r11
                r11 = 0
                return r11
            L26:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.ILil.mo777IiL(Il1iLLi.Il丨iLL1i):boolean");
        }

        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: Ll丨1 */
        public boolean mo778Ll1(AbstractC3741ILl abstractC3741ILl) {
            if ((abstractC3741ILl.f18424ILlLl & 108086391056891904L) != 108086391056891904L) {
                return true;
            }
            this.f32319ILil = abstractC3741ILl;
            return false;
        }

        @Override // Il1iLLi.lIlIl
        public boolean ILL(lIiI liii) {
            if (!mo778Ll1(liii)) {
                return false;
            }
            return super.ILL(liii);
        }

        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo780iILLL1(iil1 iil1Var) {
            return mo778Ll1(iil1Var);
        }

        @Override // Il1iLLi.lIlIl
        /* JADX INFO: renamed from: lIi丨I */
        public boolean mo781lIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
            if (!mo778Ll1(llLI1)) {
                return false;
            }
            long j = llLI1.f18424ILlLl & 108086391056891904L;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = llLI1.f18430Lilil;
            if (lil != null) {
                j = lil.f18424ILlLl & 108086391056891904L;
            }
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 : llLI1.m14874iiIiiL()) {
                j |= lil2.f18424ILlLl & 108086391056891904L;
            }
            if (j == 108086391056891904L) {
                this.f32319ILil = llLI1;
                return false;
            }
            return true;
        }
    }

    public static NullAnnotationMatching ILil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, int i) {
        return I1I(lil, lil2, null, null, i, null, CheckMode.COMPATIBLE);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m14622IL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14871LLIl11l;
        if (lil == lil2) {
            return true;
        }
        if (!lil.iIlL1() && !lil.I1IILIIL()) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lil, lil2)) {
                if (lil instanceof Il1iLLi.iIi1) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = ((Il1iLLi.iIi1) lil).f439LL1L11;
                    return lil4 != null && m14622IL(lil4, lil2, lil3) && (lil.f18424ILlLl & 108086391056891904L) == (lil2.f18424ILlLl & 108086391056891904L);
                }
                if (lil.mo507llL1ii() == 4100 && lil == lil3) {
                    return true;
                }
                if ((lil2 instanceof Il1iLLi.iIi1) && (lilM14871LLIl11l = ((Il1iLLi.iIi1) lil2).m14871LLIl11l()) != null && m14622IL(lil, lilM14871LLIl11l, lil3) && (lil.f18424ILlLl & 108086391056891904L) == (lil2.f18424ILlLl & 108086391056891904L)) {
                    return true;
                }
                return false;
            }
            if ((lil.f18424ILlLl & 108086391056891904L) == (lil2.f18424ILlLl & 108086391056891904L)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static long m14628lL(long j) {
        long j2 = j & 108086391056891904L;
        if (j2 == 108086391056891904L) {
            return 0L;
        }
        return j2;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void mo14631lIlii(AbstractC1188ili abstractC1188ili) {
    }

    static {
        I1I i1i = I1I.OK;
        f18246IL = new NullAnnotationMatching(i1i, 1, null);
        f32314Ilil = new NullAnnotationMatching(i1i, 4, null);
        f18249lLi1LL = new NullAnnotationMatching(I1I.UNCHECKED, 1, null);
        f18248iILLL1 = new NullAnnotationMatching(I1I.MISMATCH, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0169 A[EDGE_INSN: B:245:0x0169->B:101:0x0169 BREAK  A[LOOP:1: B:91:0x014a->B:139:0x01d7], PHI: r4 r9
  0x0169: PHI (r4v6 int) = (r4v1 int), (r4v1 int), (r4v1 int), (r4v1 int), (r4v1 int), (r4v7 int), (r4v7 int) binds: [B:154:0x0205, B:84:0x012b, B:141:0x01e1, B:142:0x01e3, B:144:0x01e9, B:92:0x014c, B:245:0x0169] A[DONT_GENERATE, DONT_INLINE]
  0x0169: PHI (r9v11 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I) = 
  (r9v1 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
  (r9v1 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
  (r9v1 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
  (r9v1 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
  (r9v1 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
  (r9v14 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
  (r9v14 org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$I1I)
 binds: [B:154:0x0205, B:84:0x012b, B:141:0x01e1, B:142:0x01e3, B:144:0x01e9, B:92:0x014c, B:245:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v13, types: [Il1iLLi.Il丨iLL1i] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [Il1iLLi.丨ili丨, l丨丨il.丨li1Ii1i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching I1I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r28, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r29, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r30, Il1iLLi.li1Ii1i r31, int r32, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r33, org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.CheckMode r34) {
        /*
            Method dump skipped, instruction units count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.I1I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, Il1iLLi.丨li1Ii1i, int, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching$CheckMode):org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching");
    }

    public static /* synthetic */ int[] IL1Iii() {
        int[] iArr = f18247IiL;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[CheckMode.values().length];
        try {
            iArr2[CheckMode.BOUND_CHECK.ordinal()] = 3;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[CheckMode.BOUND_SUPER_CHECK.ordinal()] = 4;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[CheckMode.COMPATIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[CheckMode.EXACT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[CheckMode.OVERRIDE.ordinal()] = 6;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[CheckMode.OVERRIDE_RETURN.ordinal()] = 5;
        } catch (NoSuchFieldError unused6) {
        }
        f18247IiL = iArr2;
        return iArr2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14621ILl(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        if (lil == null) {
            return null;
        }
        long jM14628lL = m14628lL(lil.f18424ILlLl);
        long jM14628lL2 = m14628lL(lil2.f18424ILlLl);
        return (jM14628lL == jM14628lL2 ? lil == lil2 || !ILil(lil, lil2, -1).m14630L11I() : jM14628lL == 36028797018963968L || (jM14628lL2 != 36028797018963968L && jM14628lL == 0)) ? lil : lil2;
    }

    public static int Ilil(C1187il c1187il, i11LL i11ll, AbstractC1185IiIi abstractC1185IiIi, iIl1il iil1il, int i, ILL ill, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        AbstractC1185IiIi abstractC1185IiIi2;
        long j;
        int i2;
        C1187il c1187il2;
        if (lil == null) {
            return 1;
        }
        boolean zM14956ili = c1187il.llliI().m14956ili();
        boolean z = false;
        if (zM14956ili) {
            if ((ill instanceof C3715lL) && ill.mo14037IL1iLI()) {
                C3715lL c3715lL = (C3715lL) ill;
                int i3 = c3715lL.f17960lilIL;
                ILL ill2 = c3715lL.f32124LIL;
                int iIlil = Ilil(c1187il, i11ll, abstractC1185IiIi, iil1il, i3, ill2, ill2.f32223LlIILI);
                int i4 = c3715lL.f17956ILi;
                ILL ill3 = c3715lL.f17958i1i;
                if (iIlil == Ilil(c1187il, i11ll, abstractC1185IiIi, iil1il, i4, ill3, ill3.f32223LlIILI)) {
                    return iIlil;
                }
            } else {
                i11LL i11ll2 = i11ll;
                iIl1il iil1il2 = iil1il;
                if ((ill instanceof C3736LLlI1) && ill.mo14037IL1iLI()) {
                    ILL[] illArr = (ILL[]) ((C3736LLlI1) ill).f32368iIL.toArray(new ILL[0]);
                    ILL ill4 = illArr[0];
                    int iIlil2 = Ilil(c1187il, i11ll2, abstractC1185IiIi, iil1il2, ill4.LIiiILi(iil1il2, i11ll2), ill4, ill4.f32223LlIILI);
                    int length = illArr.length;
                    int i5 = 1;
                    boolean z2 = true;
                    while (i5 < length) {
                        ILL ill5 = illArr[i5];
                        z2 &= iIlil2 == Ilil(c1187il, i11ll2, abstractC1185IiIi, iil1il2, ill5.LIiiILi(iil1il2, i11ll2), ill5, ill5.f32223LlIILI);
                        i5++;
                        i11ll2 = i11ll;
                        iil1il2 = iil1il;
                    }
                    if (z2) {
                        return iIlil2;
                    }
                } else {
                    abstractC1185IiIi2 = abstractC1185IiIi;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = abstractC1185IiIi2.f473ILlLl;
                    j = lil2.f18424ILlLl & 108086391056891904L;
                    NullAnnotationMatching nullAnnotationMatchingI1I = I1I(lil2, lil, null, null, i, ill, CheckMode.COMPATIBLE);
                    if (nullAnnotationMatchingI1I.m14630L11I()) {
                        c1187il2 = c1187il;
                        i2 = i;
                        i11ll.m13013l1IIi1(c1187il2, ill, lil, abstractC1185IiIi2.f473ILlLl, iil1il, i2, nullAnnotationMatchingI1I);
                        z = true;
                    } else {
                        i2 = i;
                        if (nullAnnotationMatchingI1I.I11L()) {
                            c1187il2 = c1187il;
                            nullAnnotationMatchingI1I.mo14631lIlii(c1187il2);
                        } else {
                            c1187il2 = c1187il;
                        }
                        int i6 = nullAnnotationMatchingI1I.f32315I1I;
                        if (i6 != 1) {
                            return i6;
                        }
                    }
                }
            }
            return i;
        }
        i2 = i;
        j = abstractC1185IiIi.f475i1iIiI & 108086391056891904L;
        abstractC1185IiIi2 = abstractC1185IiIi;
        c1187il2 = c1187il;
        if (j != 72057594037927936L || i2 == 4) {
            return (j == 36028797018963968L && i2 == 1) ? (zM14956ili && lil.mo14863IL1iLI() && (lil.f18424ILlLl & 108086391056891904L) == 0) ? 48 : 24 : i2;
        }
        if (!z) {
            i11ll.m13013l1IIi1(c1187il2, ill, lil, abstractC1185IiIi2.f473ILlLl, iil1il, i2, null);
        }
        return 4;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m14623IiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        ILil iLil = new ILil();
        lIlIl.ILil(iLil, lil);
        return iLil.f32319ILil != null;
    }

    public static NullAnnotationMatching LlLI1(ILL ill) {
        I1L11L i1l11l;
        if ((ill instanceof iILilI) && (i1l11l = ((iILilI) ill).f17905i1i) != null && i1l11l.Lil()) {
            I1L11L i1l11lMo503iILiiLl = i1l11l.mo503iILiiLl();
            AbstractC3741ILl abstractC3741ILl = i1l11lMo503iILiiLl.f21552lili;
            if (abstractC3741ILl instanceof BinaryTypeBinding) {
                BinaryTypeBinding binaryTypeBinding = (BinaryTypeBinding) abstractC3741ILl;
                if (binaryTypeBinding.f32398lii1.isPotentiallyUnannotatedLib() && i1l11lMo503iILiiLl.f361II.mo14863IL1iLI() && (i1l11lMo503iILiiLl.f361II.f18424ILlLl & 108086391056891904L) == 0) {
                    return new IL1Iii(I1I.LEGACY_WARNING, 1, null, i1l11l, ill, binaryTypeBinding.f32398lii1 == BinaryTypeBinding.ExternalAnnotationStatus.NO_EEA_FILE ? 0 : 1024);
                }
            }
        }
        return f32314Ilil;
    }

    public static long iIi1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, CheckMode checkMode) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2;
        long j = lil.f18424ILlLl & 108086391056891904L;
        if (j != 0) {
            return m14628lL(j);
        }
        if (lil.mo574LllI11()) {
            return 108086391056891904L;
        }
        if (lil.mo14863IL1iLI()) {
            if (lil.LI11() && (lil2 = ((Il1iLLi.iIi1) lil).f439LL1L11) != null && (lil2.f18424ILlLl & 108086391056891904L) == 36028797018963968L) {
                return 36028797018963968L;
            }
            int i = IL1Iii()[checkMode.ordinal()];
            if (i != 3 && i != 4 && i != 5 && i != 6) {
                return 72057594037927936L;
            }
        }
        return 0L;
    }

    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iIlLiL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, C3742il c3742il) {
        return (lil.f18424ILlLl & 72057594037927936L) != 0 ? m14625lIiI(lil, lil2, true, c3742il) : m14625lIiI(lil2, lil, true, c3742il);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static I1I m14624iILLL1(long j, long j2, int i, CheckMode checkMode, boolean z) {
        if (j == j2) {
            return I1I.OK;
        }
        if (j == 0) {
            switch (IL1Iii()[checkMode.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return I1I.OK;
                case 5:
                    return j2 == 72057594037927936L ? I1I.OK : !z ? I1I.OK : I1I.UNCHECKED;
                case 6:
                    return I1I.UNCHECKED;
            }
        }
        if (j == 108086391056891904L) {
            return I1I.OK;
        }
        if (j == 72057594037927936L) {
            switch (IL1Iii()[checkMode.ordinal()]) {
                case 1:
                    if (i == 2) {
                        return I1I.MISMATCH;
                    }
                case 4:
                    if (i == 4) {
                        return I1I.OK;
                    }
                case 2:
                case 3:
                case 5:
                case 6:
                    return j2 == 0 ? I1I.UNCHECKED : I1I.MISMATCH;
            }
        } else if (j == 36028797018963968L) {
            switch (IL1Iii()[checkMode.ordinal()]) {
                case 1:
                case 4:
                case 5:
                    return I1I.OK;
                case 2:
                case 3:
                    return j2 == 0 ? I1I.UNCHECKED : I1I.MISMATCH;
                case 6:
                    return I1I.MISMATCH;
            }
        }
        return I1I.OK;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m14625lIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, boolean z, C3742il c3742il) {
        Il1iLLi.ILil[] iLilArrM14856iILilI;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14957lL = (z || (iLilArrM14856iILilI = lil2.m14856iILilI()) == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill) ? lil : c3742il.m14957lL(lil, iLilArrM14856iILilI);
        if (!lilM14957lL.iIlL1() || !lil2.iIlL1()) {
            return lilM14957lL;
        }
        lIiI liii = (lIiI) lil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = liii.f18586LlI1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = ((lIiI) lil2).f18586LlI1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[lilArr.length];
        for (int i = 0; i < lilArr.length; i++) {
            lilArr3[i] = m14625lIiI(lilArr[i], lilArr2[i], false, c3742il);
        }
        return c3742il.m14918LIll(liii.ilii(), lilArr3, liii.mo764lliiI1());
    }

    public static org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] llliI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2, C3742il c3742il) {
        int length = lilArr.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i];
            long j = lil.f18424ILlLl;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr2[i];
            long j2 = lil2.f18424ILlLl;
            if ((j & 36028797018963968L) != 0) {
                lilArr3[i] = m14625lIiI(lil, lil2, true, c3742il);
            } else if ((j2 & 36028797018963968L) != 0) {
                lilArr3[i] = m14625lIiI(lil2, lil, true, c3742il);
            } else if ((j & 72057594037927936L) == 0) {
                lilArr3[i] = m14625lIiI(lil, lil2, true, c3742il);
            } else {
                lilArr3[i] = m14625lIiI(lil2, lil, true, c3742il);
            }
        }
        return lilArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056 A[RETURN] */
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m14626llL1ii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r11) {
        /*
            long r0 = r11.f18424ILlLl
            r2 = 108086391056891904(0x180000000000000, double:1.8665272370064378E-301)
            long r0 = r0 & r2
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L10
            long r0 = m14628lL(r0)
            return r0
        L10:
            boolean r0 = r11.mo574LllI11()
            if (r0 == 0) goto L17
            return r2
        L17:
            boolean r0 = r11.mo14863IL1iLI()
            if (r0 == 0) goto L57
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 r11 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) r11
            boolean r0 = r11.LI11()
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L3e
            r0 = r11
            Il1iLLi.iIi1 r0 = (Il1iLLi.iIi1) r0
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r0.f439LL1L11
            if (r0 == 0) goto L3e
            long r7 = r0.f18424ILlLl
            long r7 = r7 & r2
            r9 = 36028797018963968(0x80000000000000, double:2.8480945388892178E-306)
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L38
            return r9
        L38:
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L3e
            r0 = r1
            goto L3f
        L3e:
            r0 = r6
        L3f:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r11 = r11.f18430Lilil
            if (r11 == 0) goto L54
            long r7 = r11.f18424ILlLl
            long r7 = r7 & r2
            r9 = 72057594037927936(0x100000000000000, double:7.2911220195563975E-304)
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 != 0) goto L4d
            return r9
        L4d:
            int r11 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r11 == 0) goto L52
            goto L53
        L52:
            r1 = r6
        L53:
            r0 = r0 | r1
        L54:
            if (r0 == 0) goto L57
            return r2
        L57:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.NullAnnotationMatching.m14626llL1ii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil):long");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static I1L11L m14627lLi1LL(I1L11L i1l11l, Object obj, AbstractC1188ili abstractC1188ili) {
        int iMo7031;
        int iI1I;
        int i = 0;
        if (obj instanceof InterfaceC1178LlIl) {
            InterfaceC1178LlIl interfaceC1178LlIl = (InterfaceC1178LlIl) obj;
            iI1I = interfaceC1178LlIl.I1I();
            iMo7031 = interfaceC1178LlIl.mo7031();
        } else if (obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii = (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) obj;
            iI1I = iL1Iii.f32219ilIlIiI;
            iMo7031 = iL1Iii.f32218ILiL;
        } else {
            iMo7031 = 0;
            iI1I = 0;
        }
        ILil iLil = new ILil();
        lIlIl.ILil(iLil, i1l11l.f361II);
        if (iLil.f32319ILil != null) {
            if (abstractC1188ili == null) {
                return new LIlLi(i1l11l, i1l11l.f360ILlLl, i1l11l.f21547LLl, 25);
            }
            abstractC1188ili.mo559IlL1ll1().m16151IL1iLI(i1l11l, iI1I, iMo7031, obj instanceof LlLI1);
            return i1l11l;
        }
        ILL[] illArrLlLI1 = obj instanceof InterfaceC1111 ? ((InterfaceC1111) obj).LlLI1() : null;
        while (true) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
            if (i >= lilArr.length) {
                return i1l11l;
            }
            lIlIl.ILil(iLil, lilArr[i]);
            if (iLil.f32319ILil != null) {
                if (abstractC1188ili == null) {
                    return new LIlLi(i1l11l, i1l11l.f360ILlLl, i1l11l.f21547LLl, 25);
                }
                if (illArrLlLI1 == null || i >= illArrLlLI1.length) {
                    abstractC1188ili.mo559IlL1ll1().m16151IL1iLI(i1l11l, iI1I, iMo7031, obj instanceof LlLI1);
                    return i1l11l;
                }
                abstractC1188ili.mo559IlL1ll1().m16225li1Ii1i(i1l11l, illArrLlLI1[i]);
                return i1l11l;
            }
            i++;
        }
    }

    public boolean I11L() {
        return this.f32316IL1Iii == I1I.LEGACY_WARNING;
    }

    public String I11li1(IL il2, boolean z) {
        return String.valueOf(this.f32317ILil.mo591iIIi1(il2, z));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m14629Ll1() {
        return this.f32316IL1Iii == I1I.UNCHECKED;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m14630L11I() {
        return this.f32316IL1Iii.isAnyMismatch();
    }

    public String toString() {
        if (this == f18246IL) {
            return "OK";
        }
        if (this == f18248iILLL1) {
            return "MISMATCH";
        }
        if (this == f32314Ilil) {
            return "OK NonNull";
        }
        if (this == f18249lLi1LL) {
            return "UNCHECKED";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Analysis result: severity=" + this.f32316IL1Iii);
        sb.append(" nullStatus=" + this.f32315I1I);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m14632il() {
        return this.f32316IL1Iii == I1I.MISMATCH;
    }

    public NullAnnotationMatching(I1I i1i, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        this.f32316IL1Iii = i1i;
        this.f32317ILil = lil;
        this.f32315I1I = i;
    }

    public static int Lil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (lil.mo148611()) {
            return 48;
        }
        long j = lil.f18424ILlLl & 108086391056891904L;
        if (j == 0) {
            return 1;
        }
        if (j != 72057594037927936L) {
            return 48;
        }
        return 4;
    }

    public boolean ILL() {
        int i;
        if (!m14632il() && (i = this.f32315I1I) != -1 && (i & 16) != 0) {
            return true;
        }
        return false;
    }
}
