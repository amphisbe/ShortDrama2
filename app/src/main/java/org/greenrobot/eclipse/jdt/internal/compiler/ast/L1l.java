package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.IillIi;
import Il1iLLi.InterfaceC1178LlIl;
import lLL.iIl1il;
import lLL.l1Lll;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import p178lLIL.IiL;
import p178lLIL.L11I;
import p185lil.C1110;
import p185lil.C3706ILl;
import p185lil.I1IILIIL;
import p185lil.iLiLI;
import p185lil.lI1I1;
import p185lil.llI11I;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L1l extends iLiLI {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public C3706ILl f18219I1l;

    /* JADX INFO: renamed from: IL丨i, reason: contains not printable characters */
    public p178lLIL.I1I[] f18220ILi;

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public int[] f32285Il1;

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public int[] f18221IlL;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public boolean[] f18222Ill;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public C3706ILl f32286LIIiL;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public UnconditionalFlowInfo f32287LIL;

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public IIiI f32290Ll11LL11;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public C3706ILl[] f32291LlIILI;

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public IIiI f32292iLl;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public I1I[] f32293ii1IlLLL;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public p178lLIL.ILL[] f32294iii;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public IIiI f18223ilILI;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public AbstractC3741ILl[] f18224i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public C1187il f18225iI1II;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public IIiI f32295l11IL;

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public p178lLIL.ILL[] f32296l1LIiIl;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public int[] f18226lilIL;

    /* JADX INFO: renamed from: l丨Il丨iI, reason: contains not printable characters */
    public Object[] f18227lIliI;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public p178lLIL.I1I f18228I1IlL;

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public IIiI f18231Lii;

    /* JADX INFO: renamed from: 丨i1iIiI, reason: contains not printable characters */
    public int[] f18232i1iIiI;

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public static final char[] f32283iIiII = " returnAddress".toCharArray();

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public static final char[] f18217Il1Ll1 = " anyExceptionHandler".toCharArray();

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final char[] f32284l1 = " primaryException".toCharArray();

    /* JADX INFO: renamed from: iIL, reason: collision with root package name */
    public static final char[] f32282iIL = " caughtThrowable".toCharArray();

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public static final char[] f18218iLLILi = " returnValue".toCharArray();

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public L111[] f32298liliiL1 = new L111[0];

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public int f18229ILlLl = 0;

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public int f18230II = -1;

    /* JADX INFO: renamed from: LLl, reason: collision with root package name */
    public int f32288LLl = -1;

    /* JADX INFO: renamed from: Ll, reason: collision with root package name */
    public int f32289Ll = -1;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public int f32297lili = -1;

    public void IIi1II(int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, boolean z) {
        if (!z) {
            this.f18224i1i = new AbstractC3741ILl[i];
            for (int i2 = 0; i2 < i; i2++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i2];
                if (!(lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii)) {
                    this.f18224i1i[i2] = (AbstractC3741ILl) lil;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (this.f18224i1i[i2].Liil1L1l(lilArr[i3])) {
                            this.f18225iI1II.mo559IlL1ll1().m16166I1LIi(this.f32293ii1IlLLL[i2].f17850Ill, this.f18224i1i[i2], lilArr[i3]);
                        }
                    }
                }
            }
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr2 = new AbstractC3741ILl[i][];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr[i5];
            if (!(lil2 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii)) {
                AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil2;
                TypeReference typeReference = this.f32293ii1IlLLL[i5].f17850Ill;
                if ((536870912 & typeReference.f18149lILiL) != 0) {
                    TypeReference[] typeReferenceArr = ((llI11I) typeReference).f32131LIL;
                    int length = typeReferenceArr.length;
                    AbstractC3741ILl[] abstractC3741ILlArr = new AbstractC3741ILl[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        abstractC3741ILlArr[i6] = (AbstractC3741ILl) typeReferenceArr[i6].f32223LlIILI;
                    }
                    i4 += length;
                    lilArr2[i5] = abstractC3741ILlArr;
                } else {
                    lilArr2[i5] = new AbstractC3741ILl[]{abstractC3741ILl};
                    i4++;
                }
            }
        }
        this.f18224i1i = new AbstractC3741ILl[i4];
        this.f18221IlL = new int[i4];
        int i7 = 0;
        for (int i8 = 0; i8 < i; i8++) {
            AbstractC3741ILl[] abstractC3741ILlArr2 = lilArr2[i8];
            if (abstractC3741ILlArr2 != null) {
                int length2 = abstractC3741ILlArr2.length;
                int i9 = 0;
                while (i9 < length2) {
                    AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArr2[i9];
                    this.f18224i1i[i7] = abstractC3741ILl2;
                    int i10 = i7 + 1;
                    this.f18221IlL[i7] = i8;
                    for (int i11 = 0; i11 < i8; i11++) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr2[i11];
                        if (lilArr3 != null) {
                            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 : lilArr3) {
                                if (abstractC3741ILl2.Liil1L1l(lil3)) {
                                    TypeReference typeReference2 = this.f32293ii1IlLLL[i8].f17850Ill;
                                    if ((typeReference2.f18149lILiL & 536870912) != 0) {
                                        typeReference2 = ((llI11I) typeReference2).f32131LIL[i9];
                                    }
                                    this.f18225iI1II.mo559IlL1ll1().m16166I1LIi(typeReference2, abstractC3741ILl2, lil3);
                                    i7 = i10;
                                }
                            }
                        }
                    }
                    i9++;
                    i7 = i10;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012a  */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r4v36, types: [Il1iLLi.IIi丨丨I] */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14023I(Il1iLLi.C1187il r22, lLL.i11LL r23, lLL.iIl1il r24) {
        /*
            Method dump skipped, instruction units count: 866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.L1l.mo14023I(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨):lLL.iIl1il丨");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0315  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [l丨LIL.ILL[]] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v6, types: [l丨LIL.ILL] */
    /* JADX WARN: Type inference failed for: r13v7, types: [l丨LIL.ILL] */
    /* JADX WARN: Type inference failed for: r13v8, types: [l丨LIL.LlLI1] */
    /* JADX WARN: Type inference failed for: r16v2, types: [l丨LIL.ILL] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [l丨LIL.ILL[]] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v44, types: [l丨LIL.ILL[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [l丨LIL.ILL[]] */
    /* JADX WARN: Type inference failed for: r5v28, types: [l丨LIL.ILL] */
    /* JADX WARN: Type inference failed for: r5v30, types: [l丨LIL.ILL] */
    /* JADX WARN: Type inference failed for: r5v53, types: [l丨LIL.ILL] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void LI11(Il1iLLi.C1187il r20, p178lLIL.IiL r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1191
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.L1l.LI11(Il1iLLi.丨il, l丨LIL.I丨iL):void");
    }

    @Override // p185lil.iLiLI
    public void LII() {
        if (this.f18228I1IlL == null) {
            return;
        }
        super.LII();
    }

    @Override // p185lil.iLiLI
    public boolean LIlLi(C1187il c1187il, IiL iiL, Object obj, int i, IIiI iIiI) {
        int length = this.f32298liliiL1.length;
        if (length > 0 && this.f32294iii != null) {
            while (length > 0) {
                this.f32294iii[length].I1I();
                p178lLIL.I1I i1i = new p178lLIL.I1I(iiL);
                int i2 = iiL.f31764I11L;
                IiL iiL2 = iiL;
                m14600iLiLI(this.f32298liliiL1[length - 1], iiL2, i1i, false, new int[0]);
                iiL2.m13849LlI1(i2, this.f32286LIIiL.f32218ILiL);
                i1i.mo13696L11I();
                length--;
                iiL = iiL2;
            }
            this.f32294iii[0].I1I();
        }
        IiL iiL3 = iiL;
        boolean z = iiL3 instanceof p178lLIL.iIi1;
        int iIIlL1 = iIlL1();
        if (iIIlL1 == 0) {
            m14601iil1(iiL3);
            return false;
        }
        if (iIIlL1 == 2) {
            iiL3.i1iL1(this.f18228I1IlL);
            return true;
        }
        if (this.f18225iI1II.m872IiL().f19095IIiI && obj != null) {
            int i3 = this.f18229ILlLl;
            if (i3 > 0) {
                for (int i4 = 0; i4 < i3; i4++) {
                    Object obj2 = this.f18227lIliI[i4];
                    if (obj == obj2 || ((obj instanceof iILLL1) && (obj2 instanceof iILLL1) && ((iILLL1) obj).m15596LlLLL((iILLL1) obj2))) {
                        if (this.f18226lilIL[i4] == i || iIIlL1 != 3) {
                            iiL3.i1iL1(this.f18220ILi[i4]);
                            return true;
                        }
                    }
                }
            } else {
                this.f18227lIliI = new Object[3];
                this.f18220ILi = new p178lLIL.I1I[3];
                this.f18226lilIL = new int[3];
            }
            int i5 = this.f18229ILlLl;
            Object[] objArr = this.f18227lIliI;
            if (i5 == objArr.length) {
                Object[] objArr2 = new Object[i5 * 2];
                this.f18227lIliI = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, i5);
                p178lLIL.I1I[] i1iArr = this.f18220ILi;
                int i6 = this.f18229ILlLl;
                p178lLIL.I1I[] i1iArr2 = new p178lLIL.I1I[i6 * 2];
                this.f18220ILi = i1iArr2;
                System.arraycopy(i1iArr, 0, i1iArr2, 0, i6);
                int[] iArr = this.f18226lilIL;
                int i7 = this.f18229ILlLl;
                int[] iArr2 = new int[i7 * 2];
                this.f18226lilIL = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, i7);
            }
            this.f18227lIliI[this.f18229ILlLl] = obj;
            p178lLIL.I1I i1i2 = new p178lLIL.I1I(iiL3);
            i1i2.mo13696L11I();
            int[] iArr3 = this.f18226lilIL;
            int i8 = this.f18229ILlLl;
            iArr3[i8] = i;
            p178lLIL.I1I[] i1iArr3 = this.f18220ILi;
            this.f18229ILlLl = i8 + 1;
            i1iArr3[i8] = i1i2;
        }
        if (iIIlL1 == 3) {
            if (z) {
                ((p178lLIL.iIi1) iiL3).m13916iLL(i);
            }
            LII();
            m14601iil1(iiL3);
            this.f18219I1l.LI11(c1187il, iiL3);
            if (z) {
                ((p178lLIL.iIi1) iiL3).m13915iL1II();
            }
        } else {
            iiL3.m13743LLi(this.f18228I1IlL);
            LII();
            m14601iil1(iiL3);
        }
        return false;
    }

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public final boolean m14598Li1IL1(int i) {
        int[] iArr = this.f18221IlL;
        if (iArr == null) {
            return this.f18224i1i[i].lI11lLL(true);
        }
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f18221IlL[i2] == i && this.f18224i1i[i2].lI11lLL(true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public final void m14599iI1L1Ll(I11li1 i11li1, IiL iiL, p178lLIL.I1I i1i, boolean z, int i, int i2) {
        IIiI iIiI = i11li1.f18146I1IlL;
        iiL.m13791i1i(iIiI);
        iiL.ii1(i1i);
        iiL.m13791i1i(iIiI);
        iiL.m13842LIL1li(iIiI.f473ILlLl);
        if (z) {
            iiL.m13849LlI1(i2, this.f32286LIIiL.f32218ILiL);
            if (m14604ili(i)) {
                return;
            }
            iiL.m13868lilli(iIiI);
        }
    }

    public final int iIlL1() {
        if (this.f18228I1IlL == null) {
            return 0;
        }
        if (lI1I1()) {
            return 2;
        }
        return this.f18225iI1II.m872IiL().f19106LlIl ? 3 : 1;
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public final void m14600iLiLI(L111 l111, IiL iiL, p178lLIL.I1I i1i, boolean z, int... iArr) {
        int i;
        int i2;
        if (z) {
            int i3 = iArr[0];
            i2 = iArr[1];
            i = i3;
        } else {
            i = -1;
            i2 = -1;
        }
        if (l111 instanceof I11li1) {
            m14599iI1L1Ll((I11li1) l111, iiL, i1i, z, i, i2);
        } else if (l111 instanceof lI1I1) {
            lLIL1((lI1I1) l111, iiL, i1i, z, i, i2);
        }
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m14601iil1(IiL iiL) {
        p178lLIL.ILL[] illArr = this.f32296l1LIiIl;
        int length = illArr == null ? 0 : illArr.length;
        for (int i = 0; i < length; i++) {
            this.f32296l1LIiIl[i].I1I();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        if (!this.f32286LIIiL.ill1LI1l()) {
            C3706ILl c3706ILl = this.f18219I1l;
            if (c3706ILl != null) {
                return c3706ILl.ill1LI1l();
            }
            return false;
        }
        if (this.f32291LlIILI == null) {
            return true;
        }
        int i = 0;
        while (true) {
            C3706ILl[] c3706ILlArr = this.f32291LlIILI;
            if (i >= c3706ILlArr.length) {
                return true;
            }
            if (!c3706ILlArr[i].ill1LI1l()) {
                C3706ILl c3706ILl2 = this.f18219I1l;
                if (c3706ILl2 != null) {
                    return c3706ILl2.ill1LI1l();
                }
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        C1187il c1187il2;
        this.f18225iI1II = new C1187il(c1187il);
        int length = this.f32298liliiL1.length;
        C1187il c1187il3 = null;
        c1187il3 = null;
        c1187il3 = null;
        I1L11L i1l11l = null;
        if (length > 0) {
            c1187il2 = new C1187il(this.f18225iI1II);
            IIiI iIiI = new IIiI(f32284l1, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) this.f18225iI1II.I1IILIIL(), 0, false);
            this.f32292iLl = iIiI;
            c1187il2.IliI(iIiI);
            IIiI iIiI2 = this.f32292iLl;
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            iIiI2.mo774L111(iilll1);
            IIiI iIiI3 = new IIiI(f32282iIL, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) this.f18225iI1II.I1IILIIL(), 0, false);
            this.f18223ilILI = iIiI3;
            c1187il2.IliI(iIiI3);
            this.f18223ilILI.mo774L111(iilll1);
        } else {
            c1187il2 = null;
        }
        for (int i = 0; i < length; i++) {
            this.f32298liliiL1[i].mo14051iILiiLl(c1187il2);
            L111 l111 = this.f32298liliiL1[i];
            if (l111 instanceof I11li1) {
                I11li1 i11li1 = (I11li1) l111;
                IIiI iIiI4 = i11li1.f18146I1IlL;
                if (iIiI4 != null && iIiI4.Lil()) {
                    iIiI4.f472lilIL |= 16;
                    iIiI4.f475i1iIiI |= 8192;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iIiI4.f473ILlLl;
                    if (lil instanceof AbstractC3741ILl) {
                        if (lil.m14860li11(62, false) == null && lil.Lil()) {
                            c1187il.mo559IlL1ll1().m16149IILl(lil, i11li1.f17850Ill);
                            iIiI4.f473ILlLl = new IillIi(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, lil.mo520lL()), null, 15);
                        }
                    } else if (lil != null) {
                        c1187il.mo559IlL1ll1().m16149IILl(lil, i11li1.f17850Ill);
                        iIiI4.f473ILlLl = new IillIi(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, lil.mo520lL()), null, 15);
                    }
                }
            } else {
                ILL ill = (ILL) l111;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = ill.f32223LlIILI;
                if (lil2 instanceof AbstractC3741ILl) {
                    if (lil2.m14860li11(62, false) == null && lil2.Lil()) {
                        c1187il.mo559IlL1ll1().m16149IILl(lil2, ill);
                        ((ILL) this.f32298liliiL1[i]).f32223LlIILI = new IillIi(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, lil2.mo520lL()), null, 15);
                    }
                } else if (lil2 != null) {
                    c1187il.mo559IlL1ll1().m16149IILl(lil2, ill);
                    ((ILL) this.f32298liliiL1[i]).f32223LlIILI = new IillIi(p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, lil2.mo520lL()), null, 15);
                }
            }
        }
        if (c1187il2 == null) {
            c1187il2 = this.f18225iI1II;
        }
        C1187il c1187il4 = new C1187il(c1187il2);
        C3706ILl c3706ILl = this.f18219I1l;
        if (c3706ILl != null) {
            if (!c3706ILl.mo14092i1I1I1l()) {
                C1187il c1187il5 = new C1187il(this.f18225iI1II, false);
                ILLIi iLLIiM924llI11I = this.f18225iI1II.m924llI11I();
                if (!c1187il.m872IiL().f19106LlIl) {
                    IIiI iIiI5 = new IIiI(f32283iIiII, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) c1187il.lL(), 0, false);
                    this.f18231Lii = iIiI5;
                    c1187il5.IliI(iIiI5);
                    this.f18231Lii.mo774L111(iILLL1.f32995IL1Iii);
                }
                this.f18228I1IlL = new p178lLIL.I1I();
                IIiI iIiI6 = new IIiI(f18217Il1Ll1, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) this.f18225iI1II.I1IILIIL(), 0, false);
                this.f32295l11IL = iIiI6;
                c1187il5.IliI(iIiI6);
                IIiI iIiI7 = this.f32295l11IL;
                iILLL1 iilll12 = iILLL1.f32995IL1Iii;
                iIiI7.mo774L111(iilll12);
                if (!iLLIiM924llI11I.m558lIiILl1()) {
                    p18811.Lil lil3 = iLLIiM924llI11I.f370lL;
                    if (lil3 instanceof ILil) {
                        i1l11l = ((ILil) lil3).f32231l11IL;
                    } else if (lil3 instanceof iIlLiL) {
                        i1l11l = ((iIlLiL) lil3).f32265LIL;
                    }
                    if (i1l11l != null) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = i1l11l.f361II;
                        if (lil4.f18423lilIL != 6) {
                            IIiI iIiI8 = new IIiI(f18218iLLILi, lil4, 0, false);
                            this.f32290Ll11LL11 = iIiI8;
                            c1187il5.IliI(iIiI8);
                            this.f32290Ll11LL11.mo774L111(iilll12);
                        }
                    }
                }
                this.f18219I1l.m140941iIl(c1187il5);
                I1I[] i1iArr = this.f32293ii1IlLLL;
                C1187il[] c1187ilArr = new C1187il[i1iArr == null ? 1 : i1iArr.length + 1];
                c1187il5.f21682ILL = c1187ilArr;
                c1187ilArr[0] = c1187il4;
                c1187il3 = c1187il5;
            } else if ((this.f18219I1l.f18149lILiL & 8) != 0) {
                p234LI.LlLI1 llLI1Mo559IlL1ll1 = this.f18225iI1II.mo559IlL1ll1();
                C3706ILl c3706ILl2 = this.f18219I1l;
                llLI1Mo559IlL1ll1.m16220l1(c3706ILl2.f32219ilIlIiI, c3706ILl2.f32218ILiL);
            }
        }
        this.f32286LIIiL.m140941iIl(c1187il4);
        if (this.f32291LlIILI != null) {
            int length2 = this.f32293ii1IlLLL.length;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2];
            int i2 = 0;
            boolean z = false;
            boolean z2 = false;
            while (i2 < length2) {
                C1187il c1187il6 = new C1187il(this.f18225iI1II);
                if (c1187il3 != null) {
                    c1187il3.f21682ILL[i2 + 1] = c1187il6;
                }
                I1I i1i = this.f32293ii1IlLLL[i2];
                z2 |= (i1i.f17850Ill.f18149lILiL & 536870912) != 0;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilL1ii1 = i1i.L1ii1(c1187il6);
                lilArr[i2] = lilL1ii1;
                if (lilL1ii1 == null) {
                    z = true;
                }
                this.f32291LlIILI[i2].m140941iIl(c1187il6);
                i2++;
                z = z;
            }
            if (z) {
                return;
            } else {
                IIi1II(length2, lilArr, z2);
            }
        } else {
            this.f18224i1i = new AbstractC3741ILl[0];
        }
        if (c1187il3 != null) {
            this.f18225iI1II.l11(c1187il3);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        if (this.f32286LIIiL.l1Lll()) {
            C3706ILl c3706ILl = this.f18219I1l;
            return c3706ILl == null || !c3706ILl.ill1LI1l() || this.f18219I1l.l1Lll();
        }
        if (this.f32291LlIILI != null) {
            int i = 0;
            while (true) {
                C3706ILl[] c3706ILlArr = this.f32291LlIILI;
                if (i >= c3706ILlArr.length) {
                    break;
                }
                if (c3706ILlArr[i].l1Lll()) {
                    C3706ILl c3706ILl2 = this.f18219I1l;
                    return c3706ILl2 == null || !c3706ILl2.ill1LI1l() || this.f18219I1l.l1Lll();
                }
                i++;
            }
        }
        C3706ILl c3706ILl3 = this.f18219I1l;
        return c3706ILl3 != null && c3706ILl3.l1Lll();
    }

    @Override // p185lil.iLiLI
    public boolean lI1I1() {
        return (this.f18149lILiL & 16384) != 0;
    }

    public final void lLIL1(lI1I1 li1i1, IiL iiL, p178lLIL.I1I i1i, boolean z, int i, int i2) {
        li1i1.mo14025ILI(this.f18225iI1II, iiL, true);
        iiL.ii1(i1i);
        li1i1.mo14025ILI(this.f18225iI1II, iiL, true);
        iiL.m13842LIL1li(li1i1.f32223LlIILI);
        if (z) {
            iiL.m13849LlI1(i2, this.f32286LIIiL.f32218ILiL);
            m14604ili(i);
        }
    }

    @Override // p185lil.iLiLI
    /* JADX INFO: renamed from: l丨 */
    public p178lLIL.ILL mo14154l(IiL iiL) {
        if (this.f18228I1IlL == null) {
            return null;
        }
        return super.mo14154l(iiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        int length = this.f32298liliiL1.length;
        StringBuffer stringBufferM14511I1L11L = IL1Iii.m14511I1L11L(i, stringBuffer);
        StringBuilder sb = new StringBuilder("try");
        sb.append(length == 0 ? IOUtils.LINE_SEPARATOR_UNIX : " (");
        stringBufferM14511I1L11L.append(sb.toString());
        for (int i2 = 0; i2 < length; i2++) {
            L111 l111 = this.f32298liliiL1[i2];
            if (l111 instanceof I11li1) {
                ((I11li1) l111).m140901iIl(0, stringBuffer);
            } else if (l111 instanceof lI1I1) {
                ((lI1I1) l111).mo14032LLil(0, stringBuffer);
            }
            if (i2 != length - 1) {
                stringBuffer.append(";\n");
                IL1Iii.m14511I1L11L(i + 2, stringBuffer);
            }
        }
        if (length > 0) {
            stringBuffer.append(")\n");
        }
        int i3 = i + 1;
        this.f32286LIIiL.mo140651(i3, stringBuffer);
        if (this.f32291LlIILI != null) {
            for (int i4 = 0; i4 < this.f32291LlIILI.length; i4++) {
                stringBuffer.append('\n');
                IL1Iii.m14511I1L11L(i, stringBuffer).append("catch (");
                this.f32293ii1IlLLL[i4].LLL(0, stringBuffer).append(")\n");
                this.f32291LlIILI[i4].mo140651(i3, stringBuffer);
            }
        }
        if (this.f18219I1l != null) {
            stringBuffer.append('\n');
            IL1Iii.m14511I1L11L(i, stringBuffer).append("finally\n");
            this.f18219I1l.mo140651(i3, stringBuffer);
        }
        return stringBuffer;
    }

    @Override // p185lil.iLiLI
    /* JADX INFO: renamed from: 丨1丨iIl */
    public void mo141551iIl(IiL iiL) {
        p178lLIL.ILL[] illArr = this.f32296l1LIiIl;
        int length = illArr == null ? 0 : illArr.length;
        for (int i = 0; i < length; i++) {
            this.f32296l1LIiIl[i].mo13699IL();
        }
        int length2 = this.f32298liliiL1.length;
        if (length2 <= 0 || this.f32294iii == null) {
            return;
        }
        while (length2 >= 0) {
            this.f32294iii[length2].mo13699IL();
            length2--;
        }
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final I1L11L m14603ILI(IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (lil == null || !lil.Lil() || !(lil instanceof AbstractC3741ILl)) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) lil;
        char[] cArr = L11I.f17706;
        I1L11L i1l11lLLIIllII = abstractC3741ILl.LLIIllII(cArr, new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[0], this.f18225iI1II.m890iILLL1());
        if (i1l11lLLIIllII != null) {
            return i1l11lLLIIllII;
        }
        return this.f18225iI1II.m890iILLL1().m925(abstractC3741ILl, cArr, new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[0], new InterfaceC1178LlIl.IL1Iii(iL1Iii), false);
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final boolean m14604ili(int i) {
        L111[] l111Arr = this.f32298liliiL1;
        if (i < l111Arr.length) {
            L111 l111 = l111Arr[i];
            if (l111 instanceof lI1I1) {
                lI1I1 li1i1 = (lI1I1) l111;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i = li1i1 instanceof I1IILIIL ? ((I1IILIIL) li1i1).f17825I1l : li1i1 instanceof C1110 ? ((C1110) li1i1).f32137LIL : null;
                if (i1i == null) {
                    return false;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    L111 l1112 = this.f32298liliiL1[i2];
                    if ((l1112 instanceof I11li1 ? ((I11li1) l1112).f18146I1IlL : l1112 instanceof I1IILIIL ? ((I1IILIIL) l1112).f17825I1l : l1112 instanceof C1110 ? ((C1110) l1112).f32137LIL : null) == i1i) {
                        this.f18225iI1II.mo559IlL1ll1().LIIIiI(li1i1);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1366Ill(this, c1187il)) {
            for (L111 l111 : this.f32298liliiL1) {
                l111.iI(iL1Iii, this.f18225iI1II);
            }
            this.f32286LIIiL.iI(iL1Iii, this.f18225iI1II);
            if (this.f32293ii1IlLLL != null) {
                int length = this.f32291LlIILI.length;
                for (int i = 0; i < length; i++) {
                    this.f32293ii1IlLLL[i].iI(iL1Iii, this.f18225iI1II);
                    this.f32291LlIILI[i].iI(iL1Iii, this.f18225iI1II);
                }
            }
            C3706ILl c3706ILl = this.f18219I1l;
            if (c3706ILl != null) {
                c3706ILl.iI(iL1Iii, this.f18225iI1II);
            }
        }
        iL1Iii.m1401iL11ll(this, c1187il);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final iIl1il m14602iliiL(iIl1il iil1il, l1Lll l1lll, iIl1il iil1il2, int i) {
        iIl1il iil1ilI1I;
        if (m14598Li1IL1(i)) {
            iil1ilI1I = iil1il.mo12973li11().I1I(l1lll.LLL(i)).I1I(iil1il2).I1I(l1lll.f31143l11IL).ILil(l1lll.f16979lILiL);
        } else {
            UnconditionalFlowInfo unconditionalFlowInfoLLL = l1lll.LLL(i);
            iil1ilI1I = iil1il.mo12956L11().I1I(unconditionalFlowInfoLLL).ILil(unconditionalFlowInfoLLL).I1I(iil1il2.mo12956L11()).I1I(l1lll.f31143l11IL.mo12956L11());
        }
        IIiI iIiI = this.f32293ii1IlLLL[i].f18146I1IlL;
        iil1ilI1I.LL1IL(iIiI);
        iil1ilI1I.mo12957L111(iIiI);
        if (this.f32286LIIiL.f31998I1LI11 == null && this.f32298liliiL1 == null) {
            iil1ilI1I.mo12952I1L11L(1);
        }
        return iil1ilI1I;
    }
}
