package Il1iLLi;

import Il1iLLi.LL1IL;
import LlIII.C1;
import LlIII.IiL;
import com.google.android.exoplayer2.C;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import p18811.IL;

/* JADX INFO: renamed from: Il1iLLi.l丨丨i11, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1183li11 extends iIilII1 {
    public boolean l1Lll(I1L11L[] i1l11lArr, boolean[] zArr, int i) {
        boolean z = true;
        if (i < 2) {
            return true;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (i1l11lArr[i2].iI() && !zArr[i2]) {
                int i3 = 0;
                while (true) {
                    if (i3 < i) {
                        if (i3 != i2 && !zArr[i3] && LiL1(i1l11lArr[i2], i1l11lArr[i3]) && !m739LIll(i1l11lArr[i2], i1l11lArr[i3]) && !m739LIll(i1l11lArr[i3], i1l11lArr[i2])) {
                            m738LIl().m16044ilILI(this.f441IL, i1l11lArr[i2], i1l11lArr[i3]);
                            z = false;
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        return z;
    }

    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: I丨 */
    public void mo735I(I1L11L i1l11l, I1L11L i1l11l2) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilLLIL1;
        TypeReference typeReference;
        IL ilM872IiL = this.f441IL.f419lilli.m872IiL();
        if (ilM872IiL.f19110L11I < 3211264 || ilM872IiL.f19107LlLiLL || (iLilLLIL1 = i1l11l.lLIL1()) == null) {
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = i1l11l2.f21547LLl;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr = iLilLLIL1.f32227LIL;
        int length = lilArr.length;
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i];
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr2[i];
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i = i1iArr[i];
            if (lil.IL1().m14851IL11L()) {
                if (lil2.IL1().m14851IL11L()) {
                    i1i.f18146I1IlL.f475i1iIiI |= 512;
                } else if (ilM872IiL.m15575IL(536936448) != 256 && (i1i.f17850Ill.f18149lILiL & 1073741824) == 0) {
                    iLilLLIL1.f32225I1LI11.mo559IlL1ll1().lILI(i1i.f17850Ill, lil);
                }
            }
        }
        if (iLilLLIL1.mo14544i11LL() || !(iLilLLIL1 instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI) || (typeReference = ((org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI) iLilLLIL1).f18287lilIL) == null) {
            return;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = i1l11l2.f361II;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = i1l11l.f361II;
        if (!lil4.IL1().m14851IL11L() || lil3.IL1().m14851IL11L() || (typeReference.f18149lILiL & 1073741824) != 0 || ilM872IiL.m15575IL(536936448) == 256) {
            return;
        }
        iLilLLIL1.f32225I1LI11.mo559IlL1ll1().lILI(typeReference, lil4);
    }

    public boolean L1iI1(I1L11L i1l11l, I1L11L i1l11l2) {
        if (i1l11l2 != null) {
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11l.f21552lili, i1l11l2.f21552lili) && !i1l11l.f21552lili.iIlL1();
        }
        return true;
    }

    public boolean LI11(I1L11L i1l11l, I1L11L i1l11l2) {
        if (i1l11l2.f21552lili.m14851IL11L()) {
            return true;
        }
        I1L11L i1l11lMo503iILiiLl = i1l11l2.mo503iILiiLl();
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL1 = i1l11lMo503iILiiLl.f361II.IL1();
        if (lilIL1.m14864ILI()) {
            return !i1l11l.f361II.IL1().m14851IL11L();
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL12 = i1l11l.f361II.IL1();
        return ((lilIL12.mo507llL1ii() != 4100 || !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilIL12, i1l11l2.f361II.IL1())) && lilIL1.mo14863IL1iLI() && ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lilIL1).f18426IIL == i1l11lMo503iILiiLl) ? false : true;
    }

    public boolean LL(I1L11L i1l11l, I1L11L i1l11l2) {
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11l.f361II, i1l11l2.f361II.mo569I1L11L())) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = i1l11l2.f21547LLl;
            int length = lilArr.length;
            for (int i = 0; i < length; i++) {
                if (!LL1IL.I1I(lilArr[i], lilArr2[i])) {
                    return true;
                }
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr = i1l11l.f21546Il1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr2 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i;
        return (llLI1Arr != llLI1Arr2 || i1l11l2.mo503iILiiLl().f21546Il1 == llLI1Arr2 || i1l11l.f361II.mo569I1L11L().iIilII1(i1l11l2.f361II.mo569I1L11L()) == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    @Override // Il1iLLi.iIilII1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void LL1IL() {
        /*
            Method dump skipped, instruction units count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1183li11.LL1IL():void");
    }

    public boolean LiL1(I1L11L i1l11l, I1L11L i1l11l2) {
        if (!p046LIIi.ILil.I11li1(i1l11l.f360ILlLl, i1l11l2.f360ILlLl)) {
            return false;
        }
        if (i1l11l.f21552lili.iIlL1()) {
            i1l11l = i1l11l.mo503iILiiLl();
        }
        I1L11L i1l11lMo489L1l = i1l11l.mo489L1l(i1l11l2);
        if (i1l11lMo489L1l != null) {
            i1l11l2 = i1l11lMo489L1l;
        }
        return m744iI1iI(i1l11l, i1l11l2);
    }

    public boolean Liil1L1l(I1L11L i1l11l, I1L11L i1l11l2, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, int i) {
        boolean zLII = i1l11l.f21552lili.LII();
        boolean zLII2 = i1l11l2.f21552lili.LII();
        if (zLII || !zLII2) {
            if (zLII == zLII2 && i1l11l.f21552lili.Liil1L1l(i1l11l2.f21552lili) && LiL1(i1l11l, i1l11l2)) {
                zArr[i] = true;
                zArr2[i] = true;
                return true;
            }
        } else {
            if (!i1l11l.m510li11() && m744iI1iI(i1l11l, i1l11l2)) {
                zArr3[i] = false;
                return true;
            }
            if (LLL(i1l11l2, i1l11l, i1l11l2.f21552lili)) {
                zArr[i] = true;
                zArr2[i] = true;
                return true;
            }
        }
        return false;
    }

    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: LlIl丨 */
    public C1 mo740LlIl(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl[] abstractC3741ILlArr) {
        int length;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        AbstractC3741ILl[] abstractC3741ILlArr3;
        C1 c1 = null;
        if (abstractC3741ILlArr != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
            length = abstractC3741ILlArr.length;
        } else {
            abstractC3741ILlArr = null;
            length = 0;
        }
        boolean zM148621iIl = this.f441IL.m148621iIl();
        while (abstractC3741ILl != null && abstractC3741ILl.Lil()) {
            zM148621iIl |= abstractC3741ILl.m148621iIl();
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = abstractC3741ILl.mo589L();
            if (abstractC3741ILlArrMo589L != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                if (abstractC3741ILlArr == null) {
                    length = abstractC3741ILlArrMo589L.length;
                    abstractC3741ILlArr = abstractC3741ILlArrMo589L;
                } else {
                    int length2 = length + abstractC3741ILlArrMo589L.length;
                    if (length2 >= abstractC3741ILlArr.length) {
                        abstractC3741ILlArr3 = new AbstractC3741ILl[length2 + 5];
                        System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr3, 0, length);
                    } else {
                        abstractC3741ILlArr3 = abstractC3741ILlArr;
                    }
                    int i = length;
                    for (AbstractC3741ILl abstractC3741ILl2 : abstractC3741ILlArrMo589L) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= i) {
                                abstractC3741ILlArr3[i] = abstractC3741ILl2;
                                i++;
                                break;
                            }
                            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl2, abstractC3741ILlArr3[i2])) {
                                break;
                            }
                            i2++;
                        }
                    }
                    abstractC3741ILlArr = abstractC3741ILlArr3;
                    length = i;
                }
            }
            abstractC3741ILl = abstractC3741ILl.mo581i1lL1l();
        }
        for (int i3 = 0; i3 < length; i3++) {
            AbstractC3741ILl abstractC3741ILl3 = abstractC3741ILlArr[i3];
            if (abstractC3741ILl3.Lil()) {
                zM148621iIl |= abstractC3741ILl3.m148621iIl();
                AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILl3.mo589L();
                if (abstractC3741ILlArrMo589L2 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                    int length3 = length + abstractC3741ILlArrMo589L2.length;
                    if (length3 >= abstractC3741ILlArr.length) {
                        abstractC3741ILlArr2 = new AbstractC3741ILl[length3 + 5];
                        System.arraycopy(abstractC3741ILlArr, 0, abstractC3741ILlArr2, 0, length);
                    } else {
                        abstractC3741ILlArr2 = abstractC3741ILlArr;
                    }
                    int i4 = length;
                    for (AbstractC3741ILl abstractC3741ILl4 : abstractC3741ILlArrMo589L2) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= i4) {
                                abstractC3741ILlArr2[i4] = abstractC3741ILl4;
                                i4++;
                                break;
                            }
                            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl4, abstractC3741ILlArr2[i5])) {
                                break;
                            }
                            i5++;
                        }
                    }
                    abstractC3741ILlArr = abstractC3741ILlArr2;
                    length = i4;
                }
            }
        }
        if (!zM148621iIl) {
            return null;
        }
        for (int i6 = 0; i6 < length; i6++) {
            AbstractC3741ILl abstractC3741ILl5 = abstractC3741ILlArr[i6];
            if (abstractC3741ILl5.Lil()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo569I1L11L = abstractC3741ILl5.mo569I1L11L();
                for (int i7 = i6 + 1; i7 < length; i7++) {
                    AbstractC3741ILl abstractC3741ILl6 = abstractC3741ILlArr[i7];
                    if (abstractC3741ILl6.Lil() && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl6.mo569I1L11L(), lilMo569I1L11L)) {
                        if (c1 == null) {
                            c1 = new C1(length);
                        }
                        c1.IL1Iii(abstractC3741ILlArr[i6]);
                        c1.IL1Iii(abstractC3741ILlArr[i7]);
                    }
                }
            }
        }
        return c1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r10.mo503iILiiLl() == r6) goto L62;
     */
    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: L丨lLLL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo743LlLLL(Il1iLLi.I1L11L[] r17, int r18, boolean[] r19, boolean[] r20) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1183li11.mo743LlLLL(Il1iLLi.I1L丨11L[], int, boolean[], boolean[]):void");
    }

    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo745iILilI() {
        if (this.f441IL.mo14730Ll1()) {
            this.f441IL.m14768IiL();
        }
        super.mo745iILilI();
        m823i1I1I1l();
        int length = this.f441IL.f409LLil1iI.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = this.f441IL.f409LLil1iI[length];
            AbstractC3741ILl[] abstractC3741ILlArr = llLI1.f32462LIIL;
            if (abstractC3741ILlArr != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II && (abstractC3741ILlArr.length != 1 || llLI1.f18429LLi1.f18423lilIL != 1)) {
                this.f443lLi1LL = new IiL(0);
                AbstractC3741ILl abstractC3741ILlMo581i1lL1l = llLI1.mo581i1lL1l();
                if (abstractC3741ILlMo581i1lL1l.mo507llL1ii() == 4100) {
                    abstractC3741ILlMo581i1lL1l = (AbstractC3741ILl) abstractC3741ILlMo581i1lL1l.mo569I1L11L();
                }
                AbstractC3741ILl[] abstractC3741ILlArrMo589L = llLI1.mo589L();
                AbstractC3741ILl[] abstractC3741ILlArr2 = new AbstractC3741ILl[abstractC3741ILlArrMo589L.length];
                int length2 = abstractC3741ILlArrMo589L.length;
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        break;
                    } else {
                        abstractC3741ILlArr2[length2] = abstractC3741ILlArrMo589L[length2].mo507llL1ii() == 4100 ? (AbstractC3741ILl) abstractC3741ILlArrMo589L[length2].mo569I1L11L() : abstractC3741ILlArrMo589L[length2];
                    }
                }
                llI(abstractC3741ILlMo581i1lL1l, abstractC3741ILlArr2);
                ill1LI1l(this.f441IL.f419lilli.f18404lLi1LL.f31978iii[length]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r2 r3 r5
  0x0014: PHI (r2v13 int) = (r2v1 int), (r2v1 int), (r2v2 int) binds: [B:7:0x0012, B:10:0x0025, B:77:0x0014] A[DONT_GENERATE, DONT_INLINE]
  0x0014: PHI (r3v24 int) = (r3v1 int), (r3v1 int), (r3v2 int) binds: [B:7:0x0012, B:10:0x0025, B:77:0x0014] A[DONT_GENERATE, DONT_INLINE]
  0x0014: PHI (r5v9 char[][]) = (r5v2 char[][]), (r5v2 char[][]), (r5v3 char[][]) binds: [B:7:0x0012, B:10:0x0025, B:77:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ill1LI1l(org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl r22) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1183li11.ill1LI1l(org.greenrobot.eclipse.jdt.internal.compiler.ast.丨iI丨丨LLl):void");
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m823i1I1I1l() {
        IL ilM872IiL = this.f441IL.f419lilli.m872IiL();
        if (ilM872IiL.f19110L11I < 3211264 || ilM872IiL.f19107LlLiLL) {
            return;
        }
        Object[] objArr = this.f443lLi1LL.f2037;
        int length = objArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            Object obj = objArr[length];
            if (obj != null) {
                for (I1L11L i1l11l : (I1L11L[]) obj) {
                    if ((i1l11l.f359lilIL & C.ENCODING_PCM_32BIT) == 0) {
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilLLIL1 = i1l11l.lLIL1();
                        if (iLilLLIL1 == null) {
                            return;
                        }
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
                        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr = iLilLLIL1.f32227LIL;
                        int length2 = lilArr.length;
                        for (int i = 0; i < length2; i++) {
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i];
                            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i = i1iArr[i];
                            if (lil.IL1().m14851IL11L() && ilM872IiL.m15575IL(536936448) != 256 && (i1i.f17850Ill.f18149lILiL & 1073741824) == 0) {
                                iLilLLIL1.f32225I1LI11.mo559IlL1ll1().lILI(i1i.f17850Ill, lil);
                            }
                        }
                        if (!iLilLLIL1.mo14544i11LL() && (iLilLLIL1 instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI)) {
                            TypeReference typeReference = ((org.greenrobot.eclipse.jdt.internal.compiler.ast.llliI) iLilLLIL1).f18287lilIL;
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = i1l11l.f361II;
                            if (typeReference != null && lil2.IL1().m14851IL11L() && ilM872IiL.m15575IL(536936448) != 256 && (typeReference.f18149lILiL & 1073741824) == 0) {
                                iLilLLIL1.f32225I1LI11.mo559IlL1ll1().lILI(typeReference, lil2);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean m825i11i() {
        return (this.f441IL.mo581i1lL1l() == null || !(this.f441IL.mo581i1lL1l().m14767II1LL() || this.f441IL.mo581i1lL1l().iIlL1())) && this.f441IL.mo589L() == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II;
    }

    public C1183li11(C3742il c3742il) {
        super(c3742il);
    }

    @Override // Il1iLLi.iIilII1
    public void I11li1(I1L11L i1l11l, I1L11L[] i1l11lArr, int i, I1L11L[] i1l11lArr2) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilLLIL1;
        I1L11L i1l11l2;
        I1L11L[] i1l11lArr3;
        super.I11li1(i1l11l, i1l11lArr, i, i1l11lArr2);
        if (this.f21589I1I.f18600i1i.f19117iiIIi11 && (i1l11l.f358ilILI & 4096) == 0) {
            if (this.f441IL.equals(i1l11l.f21552lili)) {
                iLilLLIL1 = i1l11l.lLIL1();
            } else {
                iLilLLIL1 = null;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil = iLilLLIL1;
            boolean zM477I1L11L = i1l11l.m477I1L11L(iLil);
            Liil1L1l liil1L1lM493iI1iI = i1l11l.m493iI1iI(iLil);
            while (true) {
                i--;
                if (i >= 0) {
                    if (!i1l11l.m516i11LL() && !i1l11lArr[i].m516i11LL()) {
                        i1l11l2 = i1l11l;
                        i1l11lArr3 = i1l11lArr;
                        Ilil(i1l11l2, iLil, zM477I1L11L, liil1L1lM493iI1iI, true, i1l11lArr[i], i1l11lArr3, this.f441IL.f419lilli, null);
                    } else {
                        i1l11l2 = i1l11l;
                        i1l11lArr3 = i1l11lArr;
                    }
                    i1l11l = i1l11l2;
                    i1l11lArr = i1l11lArr3;
                } else {
                    return;
                }
            }
        }
    }

    public void I1IILIIL(I1L11L i1l11l, I1L11L i1l11l2) {
        if (!i1l11l.m516i11LL()) {
            if (this.f21589I1I.f18600i1i.f19115iILLL1 < 3342336 && i1l11l.f21552lili.LII()) {
                return;
            }
            m824lIIiIlL(i1l11l.mo503iILiiLl(), i1l11l2.mo503iILiiLl());
        }
    }

    @Override // Il1iLLi.LL1IL
    public void Ilil(I1L11L i1l11l, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil, boolean z, Liil1L1l liil1L1l, boolean z2, I1L11L i1l11l2, I1L11L[] i1l11lArr, AbstractC1188ili abstractC1188ili, LL1IL.IL1Iii[] iL1IiiArr) {
        C1183li11 c1183li11;
        I1L11L i1l11l3;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil2;
        boolean z3;
        Liil1L1l liil1L1l2;
        I1L11L i1l11l4;
        I1L11L[] i1l11lArr2;
        AbstractC1188ili abstractC1188ili2;
        boolean z4 = z2 & (!i1l11l.i1());
        if (!z && !liil1L1l.IL1Iii() && !z4 && !this.f21589I1I.f18600i1i.f19113iIl1il) {
            i1l11l.f358ilILI = 4096 | i1l11l.f358ilILI;
            return;
        }
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11l.f21552lili, this.f441IL) && (4096 & i1l11l.f358ilILI) == 0) {
            abstractC1188ili2 = abstractC1188ili;
            this.f21590IL1Iii.m611IL(i1l11l, iLil, z4, abstractC1188ili2);
            c1183li11 = this;
            i1l11l3 = i1l11l;
            iLil2 = iLil;
            z3 = z;
            liil1L1l2 = liil1L1l;
            i1l11l4 = i1l11l2;
            i1l11lArr2 = i1l11lArr;
        } else {
            c1183li11 = this;
            i1l11l3 = i1l11l;
            iLil2 = iLil;
            z3 = z;
            liil1L1l2 = liil1L1l;
            i1l11l4 = i1l11l2;
            i1l11lArr2 = i1l11lArr;
            abstractC1188ili2 = abstractC1188ili;
        }
        super.Ilil(i1l11l3, iLil2, z3, liil1L1l2, z4, i1l11l4, i1l11lArr2, abstractC1188ili2, iL1IiiArr);
    }

    @Override // Il1iLLi.iIilII1
    public boolean LLL(I1L11L i1l11l, I1L11L i1l11l2, AbstractC3741ILl abstractC3741ILl) {
        I1L11L i1l11lM742L1l;
        if ((i1l11l.mo503iILiiLl() != i1l11l && i1l11l2.f21552lili.LII()) || (i1l11lM742L1l = m742L1l(i1l11l, i1l11l2)) == null || !m739LIll(i1l11l2, i1l11lM742L1l)) {
            return false;
        }
        if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11lM742L1l.f361II, i1l11l2.f361II)) {
            if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(this.f441IL, i1l11l2.f21552lili) || i1l11l2.f21552lili.LII() || !m750llL1ii(i1l11l2, i1l11lM742L1l)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public boolean mo741LlLiLL(I1L11L i1l11l, I1L11L i1l11l2) {
        if (LL(i1l11l, i1l11l2)) {
            iI(i1l11l).m161381LL(i1l11l, i1l11l2, this.f441IL);
            return false;
        }
        return super.mo741LlLiLL(i1l11l, i1l11l2);
    }

    @Override // Il1iLLi.iIilII1
    public boolean iIi1(I1L11L i1l11l, I1L11L i1l11l2) {
        if (i1l11l.I11L(i1l11l2) || i1l11l.f21552lili.m14851IL11L()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public I1L11L m822iIl1il(I1L11L i1l11l, I1L11L i1l11l2) {
        I1L11L i1l11lM742L1l = m742L1l(i1l11l2, i1l11l);
        if (i1l11lM742L1l != null) {
            if ((!i1l11l.m510li11() || i1l11l2.m510li11() || (i1l11l2.iI() && i1l11l.f21552lili.LiL1())) && m752li11(i1l11l, i1l11lM742L1l)) {
                return i1l11lM742L1l;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean m824lIIiIlL(I1L11L i1l11l, I1L11L i1l11l2) {
        if (!i1l11l.I11L(i1l11l2) || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11l.f361II.mo569I1L11L(), i1l11l2.f361II.mo569I1L11L())) {
            return false;
        }
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11l.f21552lili.mo569I1L11L(), i1l11l2.f21552lili.mo569I1L11L()) && (i1l11l.f21552lili.iIilII1(i1l11l2.f21552lili) != null || i1l11l2.f21552lili.iIilII1(i1l11l.f21552lili) != null)) {
            return false;
        }
        m738LIl().iIL(this.f441IL, i1l11l, i1l11l2);
        return true;
    }

    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: lI丨II */
    public boolean mo749lIII(I1L11L i1l11l, I1L11L i1l11l2) {
        if (m750llL1ii(i1l11l, i1l11l2)) {
            return true;
        }
        if (!LL(i1l11l, i1l11l2)) {
            return false;
        }
        if (!i1l11l.f21552lili.I1II(i1l11l2.f21552lili, false)) {
            iI(i1l11l).m161381LL(i1l11l, i1l11l2, this.f441IL);
        }
        return true;
    }

    public void lL(I1L11L i1l11l, I1L11L i1l11l2) {
        int length;
        AbstractC3741ILl[] abstractC3741ILlArr;
        AbstractC3741ILl[] abstractC3741ILlArr2;
        if (!i1l11l2.m516i11LL() && !i1l11l.m516i11LL()) {
            if (!m826i11LL(i1l11l, i1l11l2, false)) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = i1l11l2.f21547LLl;
                int length2 = lilArr.length;
                if (length2 == lilArr2.length) {
                    for (int i = 0; i < length2; i++) {
                        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lilArr[i], lilArr2[i]) && (lilArr[i].ill1LI1l() != lilArr2[i].ill1LI1l() || !lilArr2[i].Liil1L1l(lilArr[i]))) {
                            return;
                        }
                    }
                    AbstractC3741ILl[] abstractC3741ILlArrMo589L = i1l11l2.f21552lili.mo589L();
                    if (abstractC3741ILlArrMo589L != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                        length = abstractC3741ILlArrMo589L.length;
                    } else {
                        abstractC3741ILlArrMo589L = null;
                        length = 0;
                    }
                    for (AbstractC3741ILl abstractC3741ILlMo581i1lL1l = r12.mo581i1lL1l(); abstractC3741ILlMo581i1lL1l != null && abstractC3741ILlMo581i1lL1l.Lil(); abstractC3741ILlMo581i1lL1l = abstractC3741ILlMo581i1lL1l.mo581i1lL1l()) {
                        for (I1L11L i1l11l3 : abstractC3741ILlMo581i1lL1l.mo632LlLiLL(i1l11l.f360ILlLl)) {
                            I1L11L i1l11lM742L1l = m742L1l(i1l11l3, i1l11l);
                            if (i1l11lM742L1l != null && !m752li11(i1l11l, i1l11lM742L1l) && m826i11LL(i1l11l, i1l11lM742L1l, true)) {
                                return;
                            }
                        }
                        AbstractC3741ILl[] abstractC3741ILlArrMo589L2 = abstractC3741ILlMo581i1lL1l.mo589L();
                        if (abstractC3741ILlArrMo589L2 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                            if (abstractC3741ILlArrMo589L == null) {
                                length = abstractC3741ILlArrMo589L2.length;
                                abstractC3741ILlArrMo589L = abstractC3741ILlArrMo589L2;
                            } else {
                                int length3 = length + abstractC3741ILlArrMo589L2.length;
                                if (length3 >= abstractC3741ILlArrMo589L.length) {
                                    abstractC3741ILlArr2 = new AbstractC3741ILl[length3 + 5];
                                    System.arraycopy(abstractC3741ILlArrMo589L, 0, abstractC3741ILlArr2, 0, length);
                                } else {
                                    abstractC3741ILlArr2 = abstractC3741ILlArrMo589L;
                                }
                                int i2 = length;
                                for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L2) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= i2) {
                                            abstractC3741ILlArr2[i2] = abstractC3741ILl;
                                            i2++;
                                            break;
                                        } else if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl, abstractC3741ILlArr2[i3])) {
                                            break;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                abstractC3741ILlArrMo589L = abstractC3741ILlArr2;
                                length = i2;
                            }
                        }
                    }
                    for (int i4 = 0; i4 < length; i4++) {
                        AbstractC3741ILl abstractC3741ILl2 = abstractC3741ILlArrMo589L[i4];
                        if (abstractC3741ILl2.Lil()) {
                            for (I1L11L i1l11l4 : abstractC3741ILl2.mo632LlLiLL(i1l11l.f360ILlLl)) {
                                I1L11L i1l11lM742L1l2 = m742L1l(i1l11l4, i1l11l);
                                if (i1l11lM742L1l2 != null && !m752li11(i1l11l, i1l11lM742L1l2) && m826i11LL(i1l11l, i1l11lM742L1l2, true)) {
                                    return;
                                }
                            }
                            AbstractC3741ILl[] abstractC3741ILlArrMo589L3 = abstractC3741ILl2.mo589L();
                            if (abstractC3741ILlArrMo589L3 != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II) {
                                int length4 = length + abstractC3741ILlArrMo589L3.length;
                                if (length4 >= abstractC3741ILlArrMo589L.length) {
                                    abstractC3741ILlArr = new AbstractC3741ILl[length4 + 5];
                                    System.arraycopy(abstractC3741ILlArrMo589L, 0, abstractC3741ILlArr, 0, length);
                                } else {
                                    abstractC3741ILlArr = abstractC3741ILlArrMo589L;
                                }
                                int i5 = length;
                                for (AbstractC3741ILl abstractC3741ILl3 : abstractC3741ILlArrMo589L3) {
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= i5) {
                                            abstractC3741ILlArr[i5] = abstractC3741ILl3;
                                            i5++;
                                            break;
                                        } else if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(abstractC3741ILl3, abstractC3741ILlArr[i6])) {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    }
                                }
                                abstractC3741ILlArrMo589L = abstractC3741ILlArr;
                                length = i5;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        I1L11L i1l11lMo503iILiiLl = i1l11l2.mo503iILiiLl();
        if (this.f441IL.f419lilli.m872IiL().f19115iILLL1 >= 3342336 && i1l11l.I11L(i1l11lMo503iILiiLl)) {
            p234LI.LlLI1 llLI1II = iI(i1l11l);
            if (!i1l11l2.f21552lili.m14851IL11L()) {
                i1l11l2 = i1l11lMo503iILiiLl;
            }
            llLI1II.m16198LI(i1l11l, i1l11l2);
        }
    }

    @Override // Il1iLLi.iIilII1
    public void llliI(I1L11L i1l11l, I1L11L i1l11l2, I1L11L[] i1l11lArr) {
        int length;
        if (i1l11l.LL() != i1l11l2.LL()) {
            iI(i1l11l).l1l(i1l11l, i1l11l2, this.f441IL);
        }
        I1L11L i1l11lMo503iILiiLl = i1l11l2.mo503iILiiLl();
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11lMo503iILiiLl.f361II, i1l11l.f361II) && !LI11(i1l11l, i1l11l2)) {
            iI(i1l11l).m161381LL(i1l11l, i1l11lMo503iILiiLl, this.f441IL);
        }
        LIiiILi lIiiILiM657li = this.f441IL.m657li(i1l11lMo503iILiiLl, i1l11l.mo503iILiiLl());
        if (lIiiILiM657li != null) {
            if (i1l11lArr == null) {
                length = 0;
            } else {
                length = i1l11lArr.length;
            }
            for (int i = 0; i < length; i++) {
                I1L11L i1l11l3 = i1l11lArr[i];
                if (i1l11l3 != null && m824lIIiIlL(i1l11lMo503iILiiLl, i1l11l3.mo503iILiiLl())) {
                    return;
                }
            }
            I1L11L[] i1l11lArr2 = (I1L11L[]) this.f443lLi1LL.I1I(lIiiILiM657li.f360ILlLl);
            for (int length2 = i1l11lArr2.length - 1; length2 >= 0; length2--) {
                I1L11L i1l11l4 = i1l11lArr2[length2];
                if (i1l11l4.I11L(lIiiILiM657li) && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11l4.f361II.mo569I1L11L(), lIiiILiM657li.f361II.mo569I1L11L())) {
                    p234LI.LlLI1 llLI1II = iI(i1l11l4);
                    if (!i1l11l2.f21552lili.m14851IL11L()) {
                        i1l11l2 = i1l11l2.mo503iILiiLl();
                    }
                    llLI1II.Lllii(i1l11l4, i1l11l2, 1);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m826i11LL(Il1iLLi.I1L11L r8, Il1iLLi.I1L11L r9, boolean r10) {
        /*
            r7 = this;
            Il1iLLi.I1L丨11L r0 = r9.mo503iILiiLl()
            boolean r1 = r8.I11L(r0)
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il r1 = r7.f21589I1I
            丨11.I丨L r1 = r1.f18600i1i
            long r3 = r1.f19115iILLL1
            r5 = 3276800(0x320000, double:1.6189543E-317)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 1
            if (r1 != 0) goto L2e
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r1 = r8.f361II
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r1 = r1.mo569I1L11L()
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r0.f361II
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil r0 = r0.mo569I1L11L()
            boolean r0 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(r1, r0)
            if (r0 == 0) goto L2e
            r0 = r2
            goto L2f
        L2e:
            r0 = r3
        L2f:
            if (r10 != 0) goto L51
            LlIII.I丨iL r10 = r7.f443lLi1LL
            char[] r1 = r9.f360ILlLl
            java.lang.Object r10 = r10.I1I(r1)
            Il1iLLi.I1L丨11L[] r10 = (Il1iLLi.I1L11L[]) r10
            int r1 = r10.length
            if (r1 <= r3) goto L51
            int r1 = r10.length
            r4 = r2
        L40:
            if (r4 < r1) goto L43
            goto L51
        L43:
            r5 = r10[r4]
            if (r5 == r8) goto L4e
            boolean r6 = r7.m739LIll(r5, r9)
            if (r6 == 0) goto L4e
            goto L52
        L4e:
            int r4 = r4 + 1
            goto L40
        L51:
            r5 = r9
        L52:
            Il1iLLi.I1L丨11L r10 = r5.mo503iILiiLl()
            boolean r10 = r8.I11L(r10)
            if (r10 != 0) goto L5d
            return r2
        L5d:
            Il1iLLi.I1L丨11L r10 = r9.mo503iILiiLl()
            丨L丨I.LlLI1 r1 = r7.iI(r8)
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l r4 = r9.f21552lili
            boolean r4 = r4.m14851IL11L()
            if (r4 == 0) goto L6e
            goto L6f
        L6e:
            r9 = r10
        L6f:
            r1.Lllii(r8, r9, r0)
            if (r0 != 0) goto L75
            return r2
        L75:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.C1183li11.m826i11LL(Il1iLLi.I1L丨11L, Il1iLLi.I1L丨11L, boolean):boolean");
    }

    @Override // Il1iLLi.iIilII1
    /* JADX INFO: renamed from: 丨lL */
    public void mo753lL(I1L11L i1l11l, I1L11L[] i1l11lArr) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilLLIL1;
        boolean z;
        Liil1L1l liil1L1lM493iI1iI;
        I1L11L i1l11l2;
        I1L11L[] i1l11lArr2;
        super.mo753lL(i1l11l, i1l11lArr);
        boolean z2 = this.f21589I1I.f18600i1i.f19117iiIIi11;
        if (z2 && this.f441IL.equals(i1l11l.f21552lili)) {
            iLilLLIL1 = i1l11l.lLIL1();
        } else {
            iLilLLIL1 = null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil = iLilLLIL1;
        int i = 0;
        if (z2 && i1l11l.m477I1L11L(iLil)) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            liil1L1lM493iI1iI = i1l11l.m493iI1iI(iLil);
        } else {
            liil1L1lM493iI1iI = Liil1L1l.f21612IL1Iii;
        }
        Liil1L1l liil1L1l = liil1L1lM493iI1iI;
        int length = i1l11lArr.length;
        while (i < length) {
            I1L11L i1l11l3 = i1l11lArr[i];
            if (i1l11l.LL() != i1l11l3.LL()) {
                m738LIl().l1l(i1l11l, i1l11l3, this.f441IL);
            }
            I1L11L i1l11lMo503iILiiLl = i1l11l3.mo503iILiiLl();
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(i1l11lMo503iILiiLl.f361II, i1l11l.f361II) && !LI11(i1l11l, i1l11l3)) {
                m738LIl().m161381LL(i1l11l, i1l11lMo503iILiiLl, this.f441IL);
            }
            if (i1l11lMo503iILiiLl.f21552lili.LII() && ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(i1l11l.f21552lili, this.f441IL.f406IIL) && this.f441IL.f406IIL.iIlL1() && !Lil(i1l11l, i1l11lMo503iILiiLl)) || this.f441IL.f406IIL.mo569I1L11L().iIilII1(i1l11lMo503iILiiLl.f21552lili) == null)) {
                this.f441IL.m657li(i1l11lMo503iILiiLl, i1l11l.mo503iILiiLl());
            }
            if (z2 && !i1l11l.m516i11LL() && !i1l11l3.m516i11LL()) {
                i1l11l2 = i1l11l;
                i1l11lArr2 = i1l11lArr;
                Ilil(i1l11l2, iLil, z, liil1L1l, true, i1l11l3, i1l11lArr2, this.f441IL.f419lilli, null);
            } else {
                i1l11l2 = i1l11l;
                i1l11lArr2 = i1l11lArr;
            }
            i++;
            i1l11l = i1l11l2;
            i1l11lArr = i1l11lArr2;
        }
    }
}
