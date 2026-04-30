package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.i1I1I1l;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l1IIi1 extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public L111[] f32083I1LI11;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public I1I f17926I1l;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public L111[] f32084LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public L111 f32086LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public C1187il f32087ii1IlLLL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public I1I f17929iI1II;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public ILL f32088liliiL1;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public int f32085LIL = -1;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public int f17928i1i = -1;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f17927Ill = -1;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f17930I1IlL = -1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        L111 l111;
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        L111[] l111Arr = this.f32083I1LI11;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f32083I1LI11[i2].LI11(this.f32087ii1IlLLL, iiL);
            }
        }
        ILL ill = this.f32088liliiL1;
        iILLL1 iilll1LIlIl = ill == null ? null : ill.lIlIl();
        if (iilll1LIlIl != null && iilll1LIlIl != iILLL1.f32995IL1Iii && !iilll1LIlIl.IL1Iii()) {
            this.f32088liliiL1.mo14025ILI(this.f32087ii1IlLLL, iiL, false);
            if ((this.f18149lILiL & 536870912) != 0) {
                iiL.ill1LI1l(this.f32087ii1IlLLL);
            }
            int i3 = this.f17930I1IlL;
            if (i3 != -1) {
                iiL.LIIL(c1187il, i3);
                iiL.mo13726IL(c1187il, this.f17930I1IlL);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            return;
        }
        I1I i1i = new I1I(iiL);
        i1i.f17530lLi1LL |= 2;
        I1I i1i2 = new I1I(iiL);
        this.f17926I1l.m13697iILLL1(iiL);
        I1I i1i3 = this.f17929iI1II;
        if (i1i3 == null) {
            i1i2.mo13696L11I();
            ILL ill2 = this.f32088liliiL1;
            if (ill2 != null && ill2.f32221I1LI11 == iILLL1.f32995IL1Iii) {
                ill2.lLIL1(this.f32087ii1IlLLL, iiL, null, this.f17926I1l, true);
            }
        } else {
            i1i3.m13697iILLL1(iiL);
            ILL ill3 = this.f32088liliiL1;
            if (ill3 != null && ill3.f32221I1LI11 == iILLL1.f32995IL1Iii && (((l111 = this.f32086LlIILI) != null && !l111.mo14092i1I1I1l()) || this.f32084LIIiL != null)) {
                i1i2.f17530lLi1LL |= 2;
                int i4 = iiL.f31764I11L;
                iiL.i1iL1(i1i2);
                iiL.m13849LlI1(i4, this.f32088liliiL1.f32219ilIlIiI);
            }
        }
        if (this.f32086LlIILI != null) {
            int i5 = this.f17927Ill;
            if (i5 != -1) {
                iiL.mo13726IL(c1187il, i5);
            }
            i1i.mo13696L11I();
            this.f32086LlIILI.LI11(this.f32087ii1IlLLL, iiL);
        } else {
            i1i.mo13696L11I();
        }
        int i6 = this.f17928i1i;
        if (i6 != -1) {
            iiL.LIIL(c1187il, i6);
            iiL.mo13726IL(c1187il, this.f17928i1i);
        }
        I1I i1i4 = this.f17929iI1II;
        if (i1i4 != null) {
            i1i4.mo13696L11I();
            L111[] l111Arr2 = this.f32084LIIiL;
            if (l111Arr2 != null) {
                int length2 = l111Arr2.length;
                for (int i7 = 0; i7 < length2; i7++) {
                    this.f32084LIIiL[i7].LI11(this.f32087ii1IlLLL, iiL);
                }
            }
            int i8 = this.f32085LIL;
            if (i8 != -1) {
                iiL.LIIL(c1187il, i8);
            }
            i1i2.mo13696L11I();
            ILL ill4 = this.f32088liliiL1;
            if (ill4 == null || ill4.f32221I1LI11 != iILLL1.f32995IL1Iii) {
                iiL.i1iL1(i1i);
            } else {
                ill4.lLIL1(this.f32087ii1IlLLL, iiL, i1i, null, true);
            }
        } else {
            int i9 = this.f32085LIL;
            if (i9 != -1) {
                iiL.LIIL(c1187il, i9);
            }
        }
        if ((this.f18149lILiL & 536870912) != 0) {
            iiL.ill1LI1l(this.f32087ii1IlLLL);
        }
        int i10 = this.f17930I1IlL;
        if (i10 != -1) {
            iiL.LIIL(c1187il, i10);
            iiL.mo13726IL(c1187il, this.f17930I1IlL);
        }
        this.f17926I1l.mo13696L11I();
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        iIl1il iil1ilMo14023I;
        boolean z;
        boolean z2;
        int i;
        iIl1il iil1il2;
        i1I1I1l i1i1i1l;
        i1I1I1l i1i1i1l2;
        UnconditionalFlowInfo unconditionalFlowInfoMo12973li11;
        i1I1I1l i1i1i1l3;
        iIl1il iil1il3;
        boolean z3;
        this.f17926I1l = new I1I();
        this.f17929iI1II = new I1I();
        int i2 = (iil1il.m12953IIiI() & 3) != 0 ? 1 : 0;
        L111[] l111Arr = this.f32083I1LI11;
        if (l111Arr != null) {
            int length = l111Arr.length;
            iil1ilMo14023I = iil1il;
            for (int i3 = 0; i3 < length; i3++) {
                iil1ilMo14023I = this.f32083I1LI11[i3].mo14023I(this.f32087ii1IlLLL, i11ll, iil1ilMo14023I);
            }
        } else {
            iil1ilMo14023I = iil1il;
        }
        this.f32085LIL = c1187il.m924llI11I().m556LI1l(iil1ilMo14023I);
        ILL ill = this.f32088liliiL1;
        iILLL1 iilll1 = ill == null ? null : ill.f32221I1LI11;
        boolean z4 = iilll1 == null || (iilll1 != iILLL1.f32995IL1Iii && iilll1.IL1Iii());
        boolean z5 = (iilll1 == null || iilll1 == iILLL1.f32995IL1Iii || iilll1.IL1Iii()) ? false : true;
        ILL ill2 = this.f32088liliiL1;
        iILLL1 iilll1LIlIl = ill2 == null ? null : ill2.lIlIl();
        boolean z6 = iilll1LIlIl == null || (iilll1LIlIl != iILLL1.f32995IL1Iii && iilll1LIlIl.IL1Iii());
        boolean z7 = (iilll1LIlIl == null || iilll1LIlIl == iILLL1.f32995IL1Iii || iilll1LIlIl.IL1Iii()) ? false : true;
        UnconditionalFlowInfo unconditionalFlowInfoMo12956L11 = iil1ilMo14023I.mo12956L11();
        ILL ill3 = this.f32088liliiL1;
        if (ill3 == null || z4) {
            z = z7;
            z2 = z4;
            i = 0;
            iil1il2 = unconditionalFlowInfoMo12956L11;
            i1i1i1l = null;
        } else {
            C1187il c1187il2 = this.f32087ii1IlLLL;
            z = z7;
            i = 0;
            z2 = z4;
            i1I1I1l i1i1i1l4 = new i1I1I1l(i11ll, iil1ilMo14023I, this, null, null, this.f32087ii1IlLLL, true);
            iIl1il iil1ilMo14023I2 = ill3.mo14023I(c1187il2, i1i1i1l4, unconditionalFlowInfoMo12956L11);
            this.f32088liliiL1.lI1I1(c1187il, i11ll, iil1ilMo14023I);
            i1i1i1l = i1i1i1l4;
            iil1il2 = iil1ilMo14023I2;
        }
        L111 l111 = this.f32086LlIILI;
        if (l111 == null || (l111.mo14092i1I1I1l() && c1187il.m872IiL().f19115iILLL1 <= 3080192)) {
            if (i1i1i1l != null) {
                i1i1i1l.m12988LlIl(this.f32087ii1IlLLL, iil1il2);
            }
            if (z2) {
                if (i1i1i1l != null) {
                    i1i1i1l.m12984IIiI(c1187il, iil1il2);
                }
                return iIl1il.f31127ILil;
            }
            i1i1i1l2 = null;
            if (z5) {
                this.f17929iI1II = null;
            }
            unconditionalFlowInfoMo12973li11 = iil1il2.mo12967lIiI().mo12973li11();
            i1i1i1l3 = new i1I1I1l(i11ll, iil1ilMo14023I, this, this.f17926I1l, this.f17929iI1II, this.f32087ii1IlLLL, false);
        } else {
            i1I1I1l i1i1i1l5 = new i1I1I1l(i11ll, iil1ilMo14023I, this, this.f17926I1l, this.f17929iI1II, this.f32087ii1IlLLL, true);
            iIl1il iil1ilMo12967lIiI = iil1il2.mo12967lIiI();
            this.f17927Ill = c1187il.m924llI11I().m556LI1l(iil1ilMo12967lIiI);
            if (z5) {
                unconditionalFlowInfoMo12973li11 = iIl1il.f31127ILil;
                z3 = true;
            } else {
                unconditionalFlowInfoMo12973li11 = iil1ilMo12967lIiI.mo12973li11();
                z3 = true;
                if (z) {
                    unconditionalFlowInfoMo12973li11.mo12952I1L11L(1);
                }
            }
            if (this.f32086LlIILI.lL(unconditionalFlowInfoMo12973li11, this.f32087ii1IlLLL, i2, z3) < 2) {
                unconditionalFlowInfoMo12973li11 = this.f32086LlIILI.mo14023I(this.f32087ii1IlLLL, i1i1i1l5, unconditionalFlowInfoMo12973li11).i1();
            }
            if ((unconditionalFlowInfoMo12973li11.f31128IL1Iii & i1i1i1l5.f16954Ill.f31128IL1Iii & 1) != 0) {
                this.f17929iI1II = null;
                i1i1i1l3 = i1i1i1l5;
                i1i1i1l2 = null;
            } else {
                if (i1i1i1l != null) {
                    i1i1i1l.m12988LlIl(this.f32087ii1IlLLL, iil1il2);
                }
                unconditionalFlowInfoMo12973li11 = unconditionalFlowInfoMo12973li11.mo12981(i1i1i1l5.f16954Ill);
                i1i1i1l5.m12988LlIl(this.f32087ii1IlLLL, unconditionalFlowInfoMo12973li11);
                i1i1i1l3 = i1i1i1l5;
                i1i1i1l2 = null;
            }
        }
        iIl1il iil1ilMo12961L11I = iil1ilMo14023I.mo12961L11I();
        if (this.f17929iI1II != null) {
            if (this.f32084LIIiL != null) {
                iIl1il iil1ilMo14023I3 = unconditionalFlowInfoMo12973li11;
                i1I1I1l i1i1i1l6 = new i1I1I1l(i11ll, iil1ilMo14023I, this, null, null, this.f32087ii1IlLLL, true);
                this.f17928i1i = c1187il.m924llI11I().m556LI1l(iil1ilMo14023I3);
                int length2 = this.f32084LIIiL.length;
                for (int i4 = i; i4 < length2; i4++) {
                    iil1ilMo14023I3 = this.f32084LIIiL[i4].mo14023I(this.f32087ii1IlLLL, i1i1i1l6, iil1ilMo14023I3);
                }
                C1187il c1187il3 = this.f32087ii1IlLLL;
                UnconditionalFlowInfo unconditionalFlowInfoI1 = iil1ilMo14023I3.i1();
                i1i1i1l6.m12988LlIl(c1187il3, unconditionalFlowInfoI1);
                unconditionalFlowInfoMo12973li11 = unconditionalFlowInfoI1;
                iil1il3 = iil1ilMo12961L11I;
                i1i1i1l2 = i1i1i1l6;
            } else {
                iil1il3 = iil1ilMo12961L11I;
            }
            iil1il3.I1I(unconditionalFlowInfoMo12973li11).IL1Iii(iil1il2.mo12959Ll1());
        } else {
            iil1il3 = iil1ilMo12961L11I;
            iil1il3.IL1Iii(iil1il2.mo12959Ll1());
            if (this.f32084LIIiL != null && i2 == 0) {
                c1187il.mo559IlL1ll1().I1i(this.f32084LIIiL[i]);
            }
        }
        if (i1i1i1l != null) {
            i1i1i1l.m12984IIiI(c1187il, unconditionalFlowInfoMo12973li11);
        }
        i1i1i1l3.m12984IIiI(c1187il, unconditionalFlowInfoMo12973li11);
        if (i1i1i1l2 != null) {
            i1i1i1l2.m12984IIiI(c1187il, unconditionalFlowInfoMo12973li11);
        }
        if (i1i1i1l3.LLL()) {
            iIl1il iil1ilMo12961L11I2 = iil1ilMo14023I.mo12961L11I();
            if (this.f17929iI1II != null) {
                iil1ilMo12961L11I2 = iil1ilMo12961L11I2.mo12981(iil1ilMo12961L11I2.mo12973li11().ILil(unconditionalFlowInfoMo12973li11).i1());
            }
            i1i1i1l3.m12985ILLIi(iil1ilMo12961L11I2);
        }
        iIl1il iil1ilIL1Iii = i1i1i1l3.f16952iI1II;
        if ((iil1ilIL1Iii.f31128IL1Iii & 3) == 0) {
            iil1ilIL1Iii = iil1ilMo14023I.IL1Iii(iil1ilIL1Iii);
        }
        UnconditionalFlowInfo unconditionalFlowInfoM12950LIll = iIl1il.m12950LIll(iil1ilIL1Iii, z6, iil1il3, z, !z2);
        if (this.f32083I1LI11 != null) {
            int i5 = i;
            while (true) {
                L111[] l111Arr2 = this.f32083I1LI11;
                if (i5 >= l111Arr2.length) {
                    break;
                }
                L111 l1112 = l111Arr2[i5];
                if (l1112 instanceof I11li1) {
                    unconditionalFlowInfoM12950LIll.mo12972lliiI1(((I11li1) l1112).f18146I1IlL);
                }
                i5++;
            }
        }
        this.f17930I1IlL = c1187il.m924llI11I().m556LI1l(unconditionalFlowInfoM12950LIll);
        return unconditionalFlowInfoM12950LIll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        L111 l111;
        ILL ill = this.f32088liliiL1;
        iILLL1 iilll1 = ill == null ? null : ill.f32221I1LI11;
        boolean z = iilll1 == null || (iilll1 != iILLL1.f32995IL1Iii && iilll1.IL1Iii());
        ILL ill2 = this.f32088liliiL1;
        iILLL1 iilll1LIlIl = ill2 == null ? null : ill2.lIlIl();
        return (z || (iilll1LIlIl == null || (iilll1LIlIl != iILLL1.f32995IL1Iii && iilll1LIlIl.IL1Iii()))) && ((l111 = this.f32086LlIILI) == null || !l111.I1(null));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        if ((this.f18149lILiL & 536870912) != 0) {
            c1187il = new C1187il(c1187il);
        }
        this.f32087ii1IlLLL = c1187il;
        L111[] l111Arr = this.f32083I1LI11;
        if (l111Arr != null) {
            int length = l111Arr.length;
            for (int i = 0; i < length; i++) {
                this.f32083I1LI11[i].mo14051iILiiLl(this.f32087ii1IlLLL);
            }
        }
        ILL ill = this.f32088liliiL1;
        if (ill != null) {
            Lil lilMo14134IiIi = ill.mo14134IiIi(this.f32087ii1IlLLL, Lil.f18420IlL);
            this.f32088liliiL1.mo14083IillIi(this.f32087ii1IlLLL, lilMo14134IiIi, lilMo14134IiIi);
        }
        L111[] l111Arr2 = this.f32084LIIiL;
        if (l111Arr2 != null) {
            int length2 = l111Arr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                this.f32084LIIiL[i2].mo14051iILiiLl(this.f32087ii1IlLLL);
            }
        }
        L111 l111 = this.f32086LlIILI;
        if (l111 != null) {
            l111.mo14051iILiiLl(this.f32087ii1IlLLL);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        return this.f32086LlIILI.I1IILIIL();
    }

    public l1IIi1(L111[] l111Arr, ILL ill, L111[] l111Arr2, L111 l111, boolean z, int i, int i2) {
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f32083I1LI11 = l111Arr;
        this.f32088liliiL1 = ill;
        this.f32084LIIiL = l111Arr2;
        this.f32086LlIILI = l111;
        if (l111 instanceof LlLLL) {
            l111.f18149lILiL |= 1;
        }
        if (z) {
            this.f18149lILiL |= 536870912;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.mo1355IiLi(this, c1187il)) {
            L111[] l111Arr = this.f32083I1LI11;
            if (l111Arr != null) {
                int length = l111Arr.length;
                for (int i = 0; i < length; i++) {
                    this.f32083I1LI11[i].iI(iL1Iii, this.f32087ii1IlLLL);
                }
            }
            ILL ill = this.f32088liliiL1;
            if (ill != null) {
                ill.iI(iL1Iii, this.f32087ii1IlLLL);
            }
            L111[] l111Arr2 = this.f32084LIIiL;
            if (l111Arr2 != null) {
                int length2 = l111Arr2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.f32084LIIiL[i2].iI(iL1Iii, this.f32087ii1IlLLL);
                }
            }
            L111 l111 = this.f32086LlIILI;
            if (l111 != null) {
                l111.iI(iL1Iii, this.f32087ii1IlLLL);
            }
        }
        iL1Iii.m1429lIII(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("for (");
        if (this.f32083I1LI11 != null) {
            for (int i2 = 0; i2 < this.f32083I1LI11.length; i2++) {
                if (i2 > 0) {
                    stringBuffer.append(", ");
                }
                this.f32083I1LI11[i2].LLL(0, stringBuffer);
            }
        }
        stringBuffer.append("; ");
        ILL ill = this.f32088liliiL1;
        if (ill != null) {
            ill.mo14032LLil(0, stringBuffer);
        }
        stringBuffer.append("; ");
        if (this.f32084LIIiL != null) {
            for (int i3 = 0; i3 < this.f32084LIIiL.length; i3++) {
                if (i3 > 0) {
                    stringBuffer.append(", ");
                }
                this.f32084LIIiL[i3].LLL(0, stringBuffer);
            }
        }
        stringBuffer.append(") ");
        if (this.f32086LlIILI == null) {
            stringBuffer.append(';');
            return stringBuffer;
        }
        stringBuffer.append('\n');
        this.f32086LlIILI.mo140651(i + 1, stringBuffer);
        return stringBuffer;
    }
}
