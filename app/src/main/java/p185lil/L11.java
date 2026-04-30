package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.C1189lL;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import androidx.media3.common.C;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.TypeReference;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p234LI.LlLI1;

/* JADX INFO: renamed from: l丨丨il.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class L11 extends IL1Iii {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public i1[] f32008I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public L1l[] f17858I1l;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public TypeReference[] f32009LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public iIilII1 f32011LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public ILL[] f32012ii1IlLLL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public i1[] f17860i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public L1l[] f17861iI1II;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public ili11[] f32013liliiL1;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public long[] f32010LIL = null;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public long f17859Ill = -1;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m14102LlLiLL(int i, int i2) {
        if (i2 < 0) {
            return true;
        }
        int i3 = i2 & 7;
        return i3 != 0 ? i3 != 2 ? (i3 == 4 && i == 1) ? false : true : i == 2 : i == 0 || i == 2;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m14104iiIIi11(C1189lL c1189lL) {
    }

    public void I1(IL il2) {
        int i;
        int i2;
        int i3 = this.f18149lILiL;
        if ((65536 & i3) == 0) {
            return;
        }
        this.f18149lILiL = i3 & (-65537);
        long[] jArr = this.f32010LIL;
        if (jArr != null) {
            int length = jArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                long j = this.f32010LIL[i4];
                il2.mo559IlL1ll1().ilLlL((int) (j >>> 32), (int) j);
            }
        }
        i1[] i1VarArr = this.f32008I1LI11;
        int length2 = i1VarArr == null ? 0 : i1VarArr.length;
        for (int i5 = 0; i5 < length2; i5++) {
            i1 i1Var = this.f32008I1LI11[i5];
            il2.mo559IlL1ll1().ilLlL(i1Var.f17891I1IlL, i1Var.f32054l11IL);
        }
        I1IILIIL(il2, true);
        if (this.f32011LlIILI != null) {
            LlLI1 llLI1Mo559IlL1ll1 = il2.mo559IlL1ll1();
            iIilII1 iiilii1 = this.f32011LlIILI;
            llLI1Mo559IlL1ll1.ilLlL(iiilii1.f32219ilIlIiI, iiilii1.f32218ILiL);
        }
        TypeReference[] typeReferenceArr = this.f32009LIIiL;
        int length3 = typeReferenceArr == null ? 0 : typeReferenceArr.length;
        for (int i6 = 0; i6 < length3; i6++) {
            TypeReference typeReference = this.f32009LIIiL[i6];
            if (typeReference instanceof ili11) {
                ili11 ili11Var = (ili11) typeReference;
                i = ili11Var.f17922i1i;
                i2 = ili11Var.f17921Ill;
            } else if (typeReference instanceof C3711li11) {
                C3711li11 c3711li11 = (C3711li11) typeReference;
                i = c3711li11.f17946Ill;
                i2 = c3711li11.f17947I1IlL;
            } else {
                i = typeReference.f32219ilIlIiI;
                i2 = typeReference.f32218ILiL;
            }
            il2.mo559IlL1ll1().ilLlL(i, i2);
        }
        ILL[] illArr = this.f32012ii1IlLLL;
        int length4 = illArr == null ? 0 : illArr.length;
        for (int i7 = 0; i7 < length4; i7++) {
            lL(this.f32012ii1IlLLL[i7], il2);
        }
        if (il2.m872IiL().f19110L11I < 3211264 && this.f17859Ill != -1) {
            LlLI1 llLI1Mo559IlL1ll12 = il2.mo559IlL1ll1();
            long j2 = this.f17859Ill;
            llLI1Mo559IlL1ll12.ilLlL((int) (j2 >>> 32), (int) j2);
        }
    }

    public final void I1IILIIL(AbstractC1188ili abstractC1188ili, boolean z) {
        iILLl[] iilllArrLI1I1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr;
        int i;
        ili11[] ili11VarArr = this.f32013liliiL1;
        int i2 = 0;
        int length = ili11VarArr == null ? 0 : ili11VarArr.length;
        int i3 = abstractC1188ili.f21687IL1Iii;
        if (i3 == 2) {
            ILil iLilM5611 = ((ILLIi) abstractC1188ili).m5611();
            if (iLilM5611 == null) {
                while (i2 < length) {
                    ili11 ili11Var = this.f32013liliiL1[i2];
                    abstractC1188ili.mo559IlL1ll1().ilLlL(ili11Var.f17922i1i, ili11Var.f17921Ill);
                    i2++;
                }
                return;
            }
            iilllArrLI1I1 = iLilM5611.lI1I1();
            I1L11L i1l11l = iLilM5611.f32231l11IL;
            llLI1Arr = i1l11l.f21546Il1;
            i = i1l11l.f359lilIL;
        } else if (i3 != 3) {
            i = -1;
            iilllArrLI1I1 = null;
            llLI1Arr = null;
        } else {
            IL11L il11l = ((IL) abstractC1188ili).f18404lLi1LL;
            iilllArrLI1I1 = il11l.f31978iii;
            LL ll2 = il11l.f17837I1IlL;
            llLI1Arr = ll2.f409LLil1iI;
            i = ll2.f18398iLLILi;
        }
        if (llLI1Arr == null || llLI1Arr.length == 0) {
            for (int i4 = 0; i4 < length; i4++) {
                ili11 ili11Var2 = this.f32013liliiL1[i4];
                abstractC1188ili.mo559IlL1ll1().ilLlL(ili11Var2.f17922i1i, ili11Var2.f17921Ill);
            }
            return;
        }
        if (iilllArrLI1I1 != null) {
            boolean z2 = z && abstractC1188ili.m872IiL().f19110L11I >= 3211264;
            int length2 = iilllArrLI1I1.length;
            if (length == 0) {
                if (z2) {
                    while (i2 < length2) {
                        LlLI1 llLI1Mo559IlL1ll1 = abstractC1188ili.mo559IlL1ll1();
                        iILLl iilll = iilllArrLI1I1[i2];
                        llLI1Mo559IlL1ll1.LlLL(iilll.f17851i1i, iilll.f32219ilIlIiI, iilll.f32218ILiL, i);
                        i2++;
                    }
                    return;
                }
                return;
            }
            if (llLI1Arr.length == length2) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[length];
                int i5 = 0;
                while (i5 < length) {
                    ili11 ili11Var3 = this.f32013liliiL1[i5];
                    Lil lilIl = ili11Var3.il(abstractC1188ili, i2);
                    if (lilIl != null && lilIl.Lil()) {
                        if (lilIl.mo14863IL1iLI()) {
                            if (abstractC1188ili.m872IiL().f19136l) {
                                ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lilIl).f18398iLLILi |= C.BUFFER_FLAG_FIRST_SAMPLE;
                            }
                            int i6 = i2;
                            int i7 = i6;
                            while (i6 < i5 && i7 == 0) {
                                if (Lil.m14849iI1iI(llLI1Arr2[i6], ili11Var3.f32223LlIILI)) {
                                    abstractC1188ili.mo559IlL1ll1().IllIli1(ili11Var3.f32113LIL, ili11Var3.f32219ilIlIiI, ili11Var3.f32218ILiL, i);
                                    i7 = 1;
                                }
                                i6++;
                            }
                            if (i7 == 0) {
                                llLI1Arr2[i5] = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) ili11Var3.f32223LlIILI;
                            }
                        } else {
                            abstractC1188ili.mo559IlL1ll1().m16007iIIlIIL(ili11Var3.f32113LIL, ili11Var3.f32219ilIlIiI, ili11Var3.f32218ILiL, i);
                        }
                    }
                    i5++;
                    i2 = 0;
                }
                for (int i8 = i2; i8 < length2; i8++) {
                    iILLl iilll2 = iilllArrLI1I1[i8];
                    int i9 = i2;
                    int i10 = i9;
                    while (i9 < length && i10 == 0) {
                        if (Lil.m14849iI1iI(iilll2.f18294I1IlL, llLI1Arr2[i9])) {
                            llLI1Arr2[i9] = null;
                            i10 = 1;
                        }
                        i9++;
                    }
                    if (i10 == 0 && z2) {
                        abstractC1188ili.mo559IlL1ll1().LlLL(iilll2.f17851i1i, iilll2.f32219ilIlIiI, iilll2.f32218ILiL, i);
                    }
                }
                while (i2 < length) {
                    if (llLI1Arr2[i2] != null) {
                        ili11 ili11Var4 = this.f32013liliiL1[i2];
                        abstractC1188ili.mo559IlL1ll1().m16007iIIlIIL(ili11Var4.f32113LIL, ili11Var4.f32219ilIlIiI, ili11Var4.f32218ILiL, i);
                    }
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IL1Iii m14101I(int i) {
        ILLIi iLLIi;
        I1L11L i1l11l;
        ILL[] illArr;
        ILL[] illArr2;
        i1[] i1VarArr = this.f32008I1LI11;
        if (i1VarArr != null) {
            int length = i1VarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                i1 i1Var = this.f32008I1LI11[i2];
                if (i1Var.f32219ilIlIiI == i) {
                    return i1Var;
                }
            }
        }
        i1[] i1VarArr2 = this.f17860i1i;
        if (i1VarArr2 != null) {
            int length2 = i1VarArr2.length;
            for (int i3 = 0; i3 < length2; i3++) {
                i1 i1Var2 = this.f17860i1i[i3];
                if (i1Var2.f32219ilIlIiI == i) {
                    return i1Var2;
                }
            }
        }
        ili11[] ili11VarArr = this.f32013liliiL1;
        if (ili11VarArr != null) {
            int length3 = ili11VarArr.length;
            for (int i4 = 0; i4 < length3; i4++) {
                ili11 ili11Var = this.f32013liliiL1[i4];
                if (ili11Var.f32219ilIlIiI == i) {
                    return ili11Var;
                }
            }
        }
        TypeReference[] typeReferenceArr = this.f32009LIIiL;
        if (typeReferenceArr != null) {
            int length4 = typeReferenceArr.length;
            for (int i5 = 0; i5 < length4; i5++) {
                TypeReference typeReference = this.f32009LIIiL[i5];
                if (typeReference.f32219ilIlIiI == i) {
                    return typeReference;
                }
            }
        }
        ILL[] illArr3 = this.f32012ii1IlLLL;
        if (illArr3 == null) {
            return null;
        }
        int length5 = illArr3.length;
        for (int i6 = 0; i6 < length5; i6++) {
            ILL ill = this.f32012ii1IlLLL[i6];
            if (ill.f32219ilIlIiI == i) {
                return ill;
            }
            if (ill instanceof LlIl) {
                LlIl llIl2 = (LlIl) ill;
                I1L11L i1l11l2 = llIl2.f31961LIL;
                if (i1l11l2 != null && i1l11l2.Lil() && (illArr2 = llIl2.f17818iI1II) != null) {
                    int length6 = illArr2.length;
                    for (int i7 = 0; i7 < length6; i7++) {
                        ILL ill2 = llIl2.f17818iI1II[i7];
                        if (ill2.f32219ilIlIiI == i) {
                            return ill2;
                        }
                    }
                }
            } else if ((ill instanceof ILLIi) && (i1l11l = (iLLIi = (ILLIi) ill).f17905i1i) != null && i1l11l.Lil() && (illArr = iLLIi.f32063LIL) != null) {
                int length7 = illArr.length;
                for (int i8 = 0; i8 < length7; i8++) {
                    ILL ill3 = iLLIi.f32063LIL[i8];
                    if (ill3.f32219ilIlIiI == i) {
                        return ill3;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0182  */
    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m14103iILilI(Il1iLLi.ILLIi r14) {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.L11.m14103iILilI(Il1iLLi.ILL丨Ii):void");
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final void m14106i11i(ILLIi iLLIi, boolean z, boolean z2) {
        ILil iLilM5611 = iLLIi.m5611();
        i1[] i1VarArr = this.f32008I1LI11;
        int length = i1VarArr == null ? 0 : i1VarArr.length;
        if (iLilM5611 == null) {
            for (int i = 0; i < length; i++) {
                i1 i1Var = this.f32008I1LI11[i];
                iLLIi.mo559IlL1ll1().ilLlL(i1Var.f17891I1IlL, i1Var.f32054l11IL);
            }
            return;
        }
        I1I[] i1iArr = iLilM5611.f32227LIL;
        int length2 = i1iArr == null ? 0 : i1iArr.length;
        if (length == 0) {
            if (z) {
                for (int i2 = 0; i2 < length2; i2++) {
                    I1I i1i = iLilM5611.f32227LIL[i2];
                    iLLIi.mo559IlL1ll1().LlLL(i1i.f17851i1i, i1i.f32219ilIlIiI, i1i.f32218ILiL, iLilM5611.f32231l11IL.f359lilIL);
                }
                return;
            }
            return;
        }
        IIiI[] iIiIArr = new IIiI[length];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i1 i1Var2 = this.f32008I1LI11[i4];
            i1Var2.Ili(iLLIi, true, z2);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i2 = i1Var2.f17825I1l;
            if (i1i2 != null && i1i2.Lil()) {
                boolean z3 = false;
                for (int i5 = 0; i5 < i3 && !z3; i5++) {
                    if (iIiIArr[i5] == i1Var2.f17825I1l) {
                        iLLIi.mo559IlL1ll1().IllIli1(i1Var2.f32058LIL, i1Var2.f32219ilIlIiI, i1Var2.f32218ILiL, iLilM5611.f32231l11IL.f359lilIL);
                        z3 = true;
                    }
                }
                if (!z3) {
                    iIiIArr[i3] = (IIiI) i1Var2.f17825I1l;
                    i3++;
                }
            }
        }
        if (z) {
            for (int i6 = 0; i6 < length2; i6++) {
                I1I i1i3 = iLilM5611.f32227LIL[i6];
                boolean z4 = false;
                for (int i7 = 0; i7 < i3 && !z4; i7++) {
                    if (i1i3.f18146I1IlL == iIiIArr[i7]) {
                        z4 = true;
                    }
                }
                if (!z4) {
                    iLLIi.mo559IlL1ll1().LlLL(i1i3.f17851i1i, i1i3.f32219ilIlIiI, i1i3.f32218ILiL, iLilM5611.f32231l11IL.f359lilIL);
                }
            }
        }
    }

    public L11(int i, int i2) {
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f18149lILiL |= 65536;
    }

    public final void L1iI1(C1187il c1187il, boolean z) {
        int length;
        L1iI1 l1iI1 = (L1iI1) c1187il.mo875LIIlL();
        L1l[] l1lArr = this.f17861iI1II;
        int i = 0;
        if (l1lArr == null) {
            length = 0;
        } else {
            length = l1lArr.length;
        }
        if (l1iI1 == null) {
            while (i < length) {
                L1l l1l = this.f17861iI1II[i];
                c1187il.mo559IlL1ll1().ilLlL(l1l.mo14136LlLLL(), l1l.mo14135L11I());
                i++;
            }
            return;
        }
        int i2 = l1iI1.f17864Ill;
        if (length == 0) {
            if (z) {
                while (i < i2) {
                    iI1LI ii1li = l1iI1.f32021LlIILI[i];
                    c1187il.mo559IlL1ll1().m16222lIL(ii1li.f32060LlIILI, ii1li.f32219ilIlIiI, ii1li.f32218ILiL, l1iI1.f32024l11IL.f32423iIiII);
                    i++;
                }
                return;
            }
            return;
        }
        Lil[] lilArr = new Lil[length];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            TypeReference typeReference = (TypeReference) this.f17861iI1II[i4];
            try {
                typeReference.mo14051iILiiLl(c1187il);
                Lil lil = typeReference.f32223LlIILI;
                if (lil != null && lil.Lil()) {
                    boolean z2 = false;
                    for (int i5 = 0; i5 < i3 && !z2; i5++) {
                        if (lilArr[i5].equals(typeReference.f32223LlIILI)) {
                            c1187il.mo559IlL1ll1().i1l(typeReference.f32219ilIlIiI, typeReference.f32218ILiL);
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        int i6 = i3 + 1;
                        try {
                            lilArr[i3] = typeReference.f32223LlIILI;
                            i3 = i6;
                        } catch (Exception unused) {
                            i3 = i6;
                            c1187il.mo559IlL1ll1().m16181LI(typeReference.f32219ilIlIiI, typeReference.f32218ILiL);
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (z) {
            for (int i7 = 0; i7 < i2; i7++) {
                iI1LI ii1li2 = l1iI1.f32021LlIILI[i7];
                boolean z3 = false;
                for (int i8 = 0; i8 < i3 && !z3; i8++) {
                    if (ii1li2.f32060LlIILI.mo14049LllL(c1187il).equals(lilArr[i8])) {
                        z3 = true;
                    }
                }
                if (!z3) {
                    c1187il.mo559IlL1ll1().m16222lIL(ii1li2.f32060LlIILI, ii1li2.f32219ilIlIiI, ii1li2.f32218ILiL, l1iI1.f32024l11IL.f32423iIiII);
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer).append("/**\n");
        i1[] i1VarArr = this.f32008I1LI11;
        if (i1VarArr != null) {
            int length = i1VarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                IL1Iii.m14511I1L11L(i + 1, stringBuffer).append(" * @param ");
                this.f32008I1LI11[i2].LLL(i, stringBuffer).append('\n');
            }
        }
        ili11[] ili11VarArr = this.f32013liliiL1;
        if (ili11VarArr != null) {
            int length2 = ili11VarArr.length;
            for (int i3 = 0; i3 < length2; i3++) {
                IL1Iii.m14511I1L11L(i + 1, stringBuffer).append(" * @param <");
                this.f32013liliiL1[i3].LLL(i, stringBuffer).append(">\n");
            }
        }
        if (this.f32011LlIILI != null) {
            IL1Iii.m14511I1L11L(i + 1, stringBuffer).append(" * @");
            this.f32011LlIILI.LLL(i, stringBuffer).append('\n');
        }
        TypeReference[] typeReferenceArr = this.f32009LIIiL;
        if (typeReferenceArr != null) {
            int length3 = typeReferenceArr.length;
            for (int i4 = 0; i4 < length3; i4++) {
                IL1Iii.m14511I1L11L(i + 1, stringBuffer).append(" * @throws ");
                this.f32009LIIiL[i4].LLL(i, stringBuffer).append('\n');
            }
        }
        ILL[] illArr = this.f32012ii1IlLLL;
        if (illArr != null) {
            int length4 = illArr.length;
            for (int i5 = 0; i5 < length4; i5++) {
                IL1Iii.m14511I1L11L(i + 1, stringBuffer).append(" * @see ");
                this.f32012ii1IlLLL[i5].LLL(i, stringBuffer).append('\n');
            }
        }
        IL1Iii.m14511I1L11L(i, stringBuffer).append(" */\n");
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.LLI(this, c1187il)) {
            i1[] i1VarArr = this.f32008I1LI11;
            if (i1VarArr != null) {
                int length = i1VarArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32008I1LI11[i].iI(iL1Iii, c1187il);
                }
            }
            ili11[] ili11VarArr = this.f32013liliiL1;
            if (ili11VarArr != null) {
                int length2 = ili11VarArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32013liliiL1[i2].iI(iL1Iii, c1187il);
                }
            }
            iIilII1 iiilii1 = this.f32011LlIILI;
            if (iiilii1 != null) {
                iiilii1.iI(iL1Iii, c1187il);
            }
            TypeReference[] typeReferenceArr = this.f32009LIIiL;
            if (typeReferenceArr != null) {
                int length3 = typeReferenceArr.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    this.f32009LIIiL[i3].iI(iL1Iii, c1187il);
                }
            }
            ILL[] illArr = this.f32012ii1IlLLL;
            if (illArr != null) {
                int length4 = illArr.length;
                for (int i4 = 0; i4 < length4; i4++) {
                    this.f32012ii1IlLLL[i4].iI(iL1Iii, c1187il);
                }
            }
        }
        iL1Iii.llI(this, c1187il);
    }

    public final void ill1LI1l(C1187il c1187il, boolean z) {
        int length;
        L1iI1 l1iI1 = (L1iI1) c1187il.mo875LIIlL();
        L1l[] l1lArr = this.f17858I1l;
        int i = 0;
        if (l1lArr == null) {
            length = 0;
        } else {
            length = l1lArr.length;
        }
        if (l1iI1 == null) {
            while (i < length) {
                L1l l1l = this.f17858I1l[i];
                c1187il.mo559IlL1ll1().ilLlL(l1l.mo14136LlLLL(), l1l.mo14135L11I());
                i++;
            }
            return;
        }
        int i2 = l1iI1.f17866i1i;
        if (length == 0) {
            if (z) {
                while (i < i2) {
                    LL ll2 = l1iI1.f32016LIIiL[i];
                    c1187il.mo559IlL1ll1().m16169IL1L(ll2.f32046LlIILI, ll2.f32219ilIlIiI, ll2.f32218ILiL, l1iI1.f32024l11IL.f32423iIiII);
                    i++;
                }
                return;
            }
            return;
        }
        Lil[] lilArr = new Lil[length];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            TypeReference typeReference = (TypeReference) this.f17858I1l[i4];
            try {
                typeReference.mo14051iILiiLl(c1187il);
                Lil lil = typeReference.f32223LlIILI;
                if (lil != null && lil.Lil()) {
                    boolean z2 = false;
                    for (int i5 = 0; i5 < i3 && !z2; i5++) {
                        if (lilArr[i5].equals(typeReference.f32223LlIILI)) {
                            c1187il.mo559IlL1ll1().m15934L1ll(typeReference.f32219ilIlIiI, typeReference.f32218ILiL);
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        int i6 = i3 + 1;
                        try {
                            lilArr[i3] = typeReference.f32223LlIILI;
                            i3 = i6;
                        } catch (Exception unused) {
                            i3 = i6;
                            c1187il.mo559IlL1ll1().m16107ll1IL1(typeReference.f32219ilIlIiI, typeReference.f32218ILiL);
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (z) {
            for (int i7 = 0; i7 < i2; i7++) {
                LL ll3 = l1iI1.f32016LIIiL[i7];
                boolean z3 = false;
                for (int i8 = 0; i8 < i3 && !z3; i8++) {
                    if (ll3.f32046LlIILI.mo14049LllL(c1187il).equals(lilArr[i8])) {
                        z3 = true;
                    }
                }
                if (!z3) {
                    c1187il.mo559IlL1ll1().m16169IL1L(ll3.f32046LlIILI, ll3.f32219ilIlIiI, ll3.f32218ILiL, l1iI1.f32024l11IL.f32423iIiII);
                }
            }
        }
    }

    public final void l1Lll(ILLIi iLLIi, boolean z) {
        int length;
        int length2;
        int length3;
        ILil iLilM5611 = iLLIi.m5611();
        TypeReference[] typeReferenceArr = this.f32009LIIiL;
        int i = 0;
        if (typeReferenceArr == null) {
            length = 0;
        } else {
            length = typeReferenceArr.length;
        }
        if (iLilM5611 == null) {
            while (i < length) {
                TypeReference typeReference = this.f32009LIIiL[i];
                int i2 = typeReference.f32219ilIlIiI;
                int i3 = typeReference.f32218ILiL;
                if (typeReference instanceof C3711li11) {
                    C3711li11 c3711li11 = (C3711li11) typeReference;
                    i2 = c3711li11.f17946Ill;
                    i3 = c3711li11.f17947I1IlL;
                } else if (typeReference instanceof ili11) {
                    ili11 ili11Var = (ili11) typeReference;
                    i2 = ili11Var.f17922i1i;
                    i3 = ili11Var.f17921Ill;
                }
                iLLIi.mo559IlL1ll1().ilLlL(i2, i3);
                i++;
            }
            return;
        }
        I1L11L i1l11l = iLilM5611.f32231l11IL;
        if (i1l11l == null) {
            length2 = 0;
        } else {
            length2 = i1l11l.f362i1iIiI.length;
        }
        TypeReference[] typeReferenceArr2 = iLilM5611.f18153i1i;
        if (typeReferenceArr2 == null) {
            length3 = 0;
        } else {
            length3 = typeReferenceArr2.length;
        }
        if (length == 0) {
            if (z) {
                while (i < length2) {
                    AbstractC3741ILl abstractC3741ILl = iLilM5611.f32231l11IL.f362i1iIiI[i];
                    if (abstractC3741ILl != null && abstractC3741ILl.Lil()) {
                        int i4 = i;
                        while (i4 < length3 && Lil.lIlIl(abstractC3741ILl, iLilM5611.f18153i1i[i4].f32223LlIILI)) {
                            i4++;
                        }
                        if (i4 < length3) {
                            iLLIi.mo559IlL1ll1().I1IL(iLilM5611.f18153i1i[i4], iLilM5611.f32231l11IL.f359lilIL);
                        }
                    }
                    i++;
                }
                return;
            }
            return;
        }
        TypeReference[] typeReferenceArr3 = new TypeReference[length];
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            TypeReference typeReference2 = this.f32009LIIiL[i6];
            typeReference2.mo14051iILiiLl(iLLIi);
            Lil lil = typeReference2.f32223LlIILI;
            if (lil != null && lil.Lil() && lil.LiL1()) {
                typeReferenceArr3[i5] = typeReference2;
                i5++;
            }
        }
        for (int i7 = 0; i7 < length2; i7++) {
            AbstractC3741ILl abstractC3741ILl2 = iLilM5611.f32231l11IL.f362i1iIiI[i7];
            if (abstractC3741ILl2 != null) {
                abstractC3741ILl2 = (AbstractC3741ILl) abstractC3741ILl2.mo569I1L11L();
            }
            boolean z2 = false;
            for (int i8 = 0; i8 < i5 && !z2; i8++) {
                TypeReference typeReference3 = typeReferenceArr3[i8];
                if (typeReference3 != null && Lil.m14849iI1iI(abstractC3741ILl2, typeReference3.f32223LlIILI)) {
                    typeReferenceArr3[i8] = null;
                    z2 = true;
                }
            }
            if (!z2 && z && abstractC3741ILl2 != null && abstractC3741ILl2.Lil()) {
                int i9 = i7;
                while (i9 < length3 && Lil.lIlIl(abstractC3741ILl2, iLilM5611.f18153i1i[i9].f32223LlIILI)) {
                    i9++;
                }
                if (i9 < length3) {
                    iLLIi.mo559IlL1ll1().I1IL(iLilM5611.f18153i1i[i9], iLilM5611.f32231l11IL.f359lilIL);
                }
            }
        }
        for (int i10 = 0; i10 < i5; i10++) {
            TypeReference typeReference4 = typeReferenceArr3[i10];
            if (typeReference4 != null) {
                boolean zLiil1L1l = false;
                for (int i11 = 0; i11 < length3 && !zLiil1L1l; i11++) {
                    Lil lil2 = iLilM5611.f18153i1i[i11].f32223LlIILI;
                    if (lil2 != null) {
                        zLiil1L1l = typeReference4.f32223LlIILI.Liil1L1l(lil2);
                    }
                }
                if (!zLiil1L1l && !typeReference4.f32223LlIILI.lI11lLL(false)) {
                    iLLIi.mo559IlL1ll1().m16113lIli1lL(typeReference4, iLilM5611.f32231l11IL.f359lilIL);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m14105lIIiIlL(L1IIlli.IL1Iii iL1Iii, IL il2) {
        if (iL1Iii.m1427lIiILl1(this, il2)) {
            i1[] i1VarArr = this.f32008I1LI11;
            if (i1VarArr != null) {
                int length = i1VarArr.length;
                for (int i = 0; i < length; i++) {
                    this.f32008I1LI11[i].mo14048ii1(iL1Iii, il2);
                }
            }
            ili11[] ili11VarArr = this.f32013liliiL1;
            if (ili11VarArr != null) {
                int length2 = ili11VarArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32013liliiL1[i2].mo14048ii1(iL1Iii, il2);
                }
            }
            iIilII1 iiilii1 = this.f32011LlIILI;
            if (iiilii1 != null) {
                iiilii1.li(iL1Iii, il2);
            }
            TypeReference[] typeReferenceArr = this.f32009LIIiL;
            if (typeReferenceArr != null) {
                int length3 = typeReferenceArr.length;
                for (int i3 = 0; i3 < length3; i3++) {
                    this.f32009LIIiL[i3].mo14048ii1(iL1Iii, il2);
                }
            }
            ILL[] illArr = this.f32012ii1IlLLL;
            if (illArr != null) {
                int length4 = illArr.length;
                for (int i4 = 0; i4 < length4; i4++) {
                    this.f32012ii1IlLLL[i4].mo14048ii1(iL1Iii, il2);
                }
            }
        }
        iL1Iii.m1424l1IIi1(this, il2);
    }

    public final void lL(ILL ill, AbstractC1188ili abstractC1188ili) {
        boolean z;
        boolean z2;
        Lil lil;
        I1L11L i1l11l;
        I1L11L i1l11l2;
        iI1iI ii1ii;
        LlLLL llLLL;
        LlLLL llLLL2;
        int i = abstractC1188ili.mo875LIIlL().I11L().f22095I1I;
        int i2 = abstractC1188ili.f21687IL1Iii;
        if (i2 != 2) {
            if (i2 == 3) {
                ill.Lli((IL) abstractC1188ili);
            }
        } else {
            ill.mo14022IlL1ll1((ILLIi) abstractC1188ili);
        }
        if (abstractC1188ili.mo875LIIlL().I11L().f22095I1I > i) {
            z = true;
        } else {
            z = false;
        }
        if (abstractC1188ili.m872IiL().f19110L11I >= 3211264) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ill instanceof iI1iI) {
            iI1iI ii1ii2 = (iI1iI) ill;
            if (ii1ii2.f17893lIliI != null) {
                if (ii1ii2.f32057l1LIiIl == 10) {
                    abstractC1188ili.mo559IlL1ll1().m16096liiIi(ii1ii2.f32219ilIlIiI, ii1ii2.f32218ILiL, abstractC1188ili.m867IIiI());
                } else if (ii1ii2.f17974I1IlL != null) {
                    if (abstractC1188ili.m922lL().Liil1L1l(ii1ii2.f17974I1IlL)) {
                        ii1ii2.f18149lILiL |= 16384;
                    }
                    AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) ii1ii2.f17974I1IlL;
                    if (p046LIIi.ILil.I11li1(abstractC3741ILl.mo550LIIlL(), ii1ii2.f17973iI1II)) {
                        ii1ii2.f17893lIliI = abstractC1188ili.m929(abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li, ii1ii2);
                    } else {
                        ii1ii = ii1ii2;
                        ii1ii.f17893lIliI = abstractC1188ili.m925(abstractC3741ILl, ii1ii2.f17973iI1II, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li, ii1ii, false);
                    }
                }
                ii1ii = ii1ii2;
            } else {
                ii1ii = ii1ii2;
                if (z2 && (llLLL = ii1ii.f32137LIL) != null && llLLL.Lil() && ii1ii.f32057l1LIiIl == 10 && !ii1ii.f32137LIL.m711L11()) {
                    abstractC1188ili.mo559IlL1ll1().m16096liiIi(ii1ii.f32219ilIlIiI, ii1ii.f32218ILiL, abstractC1188ili.m867IIiI());
                }
            }
            if (!z && (llLLL2 = ii1ii.f32137LIL) != null && llLLL2.Lil()) {
                Lil lil2 = ii1ii.f17974I1IlL;
                if (lil2 instanceof AbstractC3741ILl) {
                    m14107i11LL(ii1ii, ii1ii.f17970I1l, abstractC1188ili, z2, (AbstractC3741ILl) lil2, ii1ii.f32137LIL.f472lilIL);
                    return;
                }
                return;
            }
            return;
        }
        boolean z3 = z2;
        if (!z && ((ill instanceof ili11) || (ill instanceof C3711li11))) {
            Lil lil3 = ill.f32223LlIILI;
            if (lil3 instanceof AbstractC3741ILl) {
                AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) lil3;
                m14107i11LL(ill, ill, abstractC1188ili, z3, abstractC3741ILl2, abstractC3741ILl2.f18398iLLILi);
            }
        }
        if (ill instanceof ILLIi) {
            ILLIi iLLIi = (ILLIi) ill;
            if (z3 && iLLIi.f31991Il1 == 10) {
                abstractC1188ili.mo559IlL1ll1().m16096liiIi(iLLIi.f32219ilIlIiI, iLLIi.f32218ILiL, abstractC1188ili.m867IIiI());
            }
            if (!z && (i1l11l2 = iLLIi.f17905i1i) != null && i1l11l2.Lil()) {
                Lil lil4 = iLLIi.f17912Lii;
                if (lil4 instanceof AbstractC3741ILl) {
                    m14107i11LL(iLLIi, iLLIi.f17902I1l, abstractC1188ili, z3, (AbstractC3741ILl) lil4, iLLIi.f17905i1i.f359lilIL);
                    return;
                }
                return;
            }
            return;
        }
        if (ill instanceof LlIl) {
            LlIl llIl2 = (LlIl) ill;
            if (z3 && llIl2.f17888i1iIiI == 10) {
                abstractC1188ili.mo559IlL1ll1().m16096liiIi(llIl2.f32219ilIlIiI, llIl2.f32218ILiL, abstractC1188ili.m867IIiI());
            }
            if (!z && (i1l11l = llIl2.f31961LIL) != null && i1l11l.Lil()) {
                Lil lil5 = llIl2.f32223LlIILI;
                if (lil5 instanceof AbstractC3741ILl) {
                    m14107i11LL(llIl2, llIl2.f17814I1l, abstractC1188ili, z3, (AbstractC3741ILl) lil5, llIl2.f31961LIL.f359lilIL);
                    return;
                }
                return;
            }
            return;
        }
        if ((ill instanceof ili11) && (lil = ill.f32223LlIILI) != null && lil.mo14863IL1iLI()) {
            abstractC1188ili.mo559IlL1ll1().m15924Il(ill.f32219ilIlIiI, ill.f32218ILiL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e A[PHI: r10
  0x007e: PHI (r10v26 org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L) = 
  (r10v15 org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L)
  (r10v15 org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L)
  (r10v15 org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L)
  (r10v15 org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L)
  (r10v14 org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L)
 binds: [B:27:0x0087, B:32:0x0096, B:52:0x00dd, B:53:0x00df, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122 A[LOOP:2: B:69:0x0122->B:75:0x0133, LOOP_START, PHI: r7
  0x0122: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:68:0x0120, B:75:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0138  */
    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m14107i11LL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r10, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r11, Il1iLLi.AbstractC1188ili r12, boolean r13, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl r14, int r15) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.L11.m14107i11LL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, Il1iLLi.丨ili丨, boolean, org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL丨丨l, int):void");
    }
}
