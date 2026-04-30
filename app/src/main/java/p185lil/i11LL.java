package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨i1丨1丨LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class i11LL extends lIiI {

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f17952Ill;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f17953I1IlL;

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean L1li1() {
        return false;
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public void lLIL1(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        iILLL1 iilll1 = this.f32221I1LI11;
        iILLL1 iilll12 = iILLL1.f32995IL1Iii;
        if (iilll1 != iilll12) {
            super.lLIL1(c1187il, iiL, i1i, i1i2, z);
            return;
        }
        iILLL1 iilll13 = this.f32093LIL.f32221I1LI11;
        if (iilll13 != iilll12 && !iilll13.IL1Iii()) {
            int i = iiL.f31764I11L;
            this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, z);
            int i2 = this.f17953I1IlL;
            if (i2 != -1) {
                iiL.LIIL(c1187il, i2);
            }
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
            return;
        }
        iILLL1 iilll1LIlIl = this.f17935iI1II.lIlIl();
        boolean z2 = iilll1LIlIl != iilll12;
        boolean z3 = z2 && iilll1LIlIl.IL1Iii();
        iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
        boolean z4 = iilll1LIlIl2 != iilll12;
        boolean z5 = z4 && iilll1LIlIl2.IL1Iii();
        if (i1i2 == null) {
            if (i1i != null) {
                this.f17935iI1II.lLIL1(c1187il, iiL, i1i, null, !z2);
                if (z3) {
                    if (z) {
                        iiL.i1iL1(i1i);
                    }
                    iiL.m13849LlI1(iiL.f31764I11L, this.f17935iI1II.f32218ILiL);
                } else {
                    int i3 = this.f17952Ill;
                    if (i3 != -1) {
                        iiL.mo13726IL(c1187il, i3);
                    }
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, null, z && !z4);
                    if (z && z5) {
                        iiL.i1iL1(i1i);
                        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    }
                }
            }
        } else if (i1i == null) {
            I1I i1i3 = new I1I(iiL);
            this.f17935iI1II.lLIL1(c1187il, iiL, i1i3, null, !z2);
            if (z3) {
                i1i3.mo13696L11I();
            } else {
                int i4 = this.f17952Ill;
                if (i4 != -1) {
                    iiL.mo13726IL(c1187il, i4);
                }
                this.f32093LIL.lLIL1(c1187il, iiL, null, i1i2, z && !z4);
                int i5 = iiL.f31764I11L;
                if (z && z4 && !z5) {
                    iiL.i1iL1(i1i2);
                    iiL.m13849LlI1(i5, this.f32218ILiL);
                }
                i1i3.mo13696L11I();
            }
        }
        int i6 = this.f17953I1IlL;
        if (i6 != -1) {
            iiL.LIIL(c1187il, i6);
        }
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, lLL.i11LL i11ll, iIl1il iil1il) {
        iILLL1 iilll1LIlIl = this.f17935iI1II.lIlIl();
        iILLL1 iilll1 = iILLL1.f32995IL1Iii;
        boolean z = iilll1LIlIl != iilll1 && iilll1LIlIl.IL1Iii();
        if (iilll1LIlIl != iilll1 && !iilll1LIlIl.IL1Iii()) {
            UnconditionalFlowInfo unconditionalFlowInfoI1 = this.f17935iI1II.mo14023I(c1187il, i11ll, iil1il).i1();
            i11ll.m13007IiL();
            iIl1il iil1ilMo14023I = this.f32093LIL.mo14023I(c1187il, i11ll, unconditionalFlowInfoI1);
            i11ll.m13007IiL();
            this.f17953I1IlL = c1187il.m924llI11I().m556LI1l(iil1ilMo14023I);
            return iil1ilMo14023I;
        }
        iIl1il iil1ilMo14023I2 = this.f17935iI1II.mo14023I(c1187il, i11ll, iil1il);
        if ((i11ll.f31150I1LI11 & 4) == 0) {
            i11ll.m13007IiL();
        }
        UnconditionalFlowInfo unconditionalFlowInfoMo12973li11 = iil1ilMo14023I2.mo12959Ll1().mo12973li11();
        this.f17952Ill = c1187il.m924llI11I().m556LI1l(unconditionalFlowInfoMo12973li11);
        int iM12953IIiI = unconditionalFlowInfoMo12973li11.m12953IIiI();
        if (z && (unconditionalFlowInfoMo12973li11.m12953IIiI() & 3) == 0) {
            c1187il.mo559IlL1ll1().I1i(this.f32093LIL);
            unconditionalFlowInfoMo12973li11.mo12952I1L11L(1);
        }
        iIl1il iil1ilMo14023I3 = this.f32093LIL.mo14023I(c1187il, i11ll, unconditionalFlowInfoMo12973li11);
        if ((i11ll.f31150I1LI11 & 4) == 0) {
            i11ll.m13007IiL();
        }
        this.f17935iI1II.lI1I1(c1187il, i11ll, iil1il);
        this.f32093LIL.lI1I1(c1187il, i11ll, iil1ilMo14023I2.mo12959Ll1());
        iIl1il iil1ilM12949IiL = iIl1il.m12949IiL(iil1ilMo14023I2.mo12967lIiI().mo12973li11().I1I(iil1ilMo14023I3.mo12965ili11()).i1().mo12981(iil1ilMo14023I3.mo12963iI1iI().mo12952I1L11L(iM12953IIiI).i1()), iil1ilMo14023I3.mo12959Ll1());
        this.f17953I1IlL = c1187il.m924llI11I().m556LI1l(iil1ilM12949IiL);
        return iil1ilM12949IiL;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0114  */
    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo14025ILI(Il1iLLi.C1187il r15, p178lLIL.IiL r16, boolean r17) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.i11LL.mo14025ILI(Il1iLLi.丨il, l丨LIL.I丨iL, boolean):void");
    }

    public i11LL(ILL ill, ILL ill2, int i) {
        super(ill, ill2, i);
        this.f17952Ill = -1;
        this.f17953I1IlL = -1;
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.liIi(this, c1187il)) {
            this.f17935iI1II.iI(iL1Iii, c1187il);
            this.f32093LIL.iI(iL1Iii, c1187il);
        }
        iL1Iii.ill1LI1l(this, c1187il);
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        Lil lilMo14022IlL1ll1 = super.mo14022IlL1ll1(c1187il);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iM14526iliiL = ILL.m14526iliiL(this.f17935iI1II);
        if (i1iM14526iliiL != null && i1iM14526iliiL == ILL.m14526iliiL(this.f32093LIL) && !(this.f32093LIL instanceof Ll1)) {
            c1187il.mo559IlL1ll1().iIlL1(this);
        }
        return lilMo14022IlL1ll1;
    }
}
