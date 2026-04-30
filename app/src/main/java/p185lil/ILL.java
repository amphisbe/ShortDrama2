package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLL1;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILL extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL f31987I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public int f31988LIIiL = -1;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public LlLLL f31989LlIILI;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL f31990liliiL1;

    public ILL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2, int i) {
        this.f31987I1LI11 = ill2;
        this.f31990liliiL1 = ill;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = ill.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        IiL iiL2;
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        if (this.f31989LlIILI != null) {
            I1I i1i = new I1I(iiL);
            iiL.LII((byte) -78, this.f31989LlIILI, null);
            iiL.m138751(i1i);
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = this.f31987I1LI11;
            I1I i1i2 = new I1I(iiL);
            iiL2 = iiL;
            ill.lLIL1(c1187il, iiL2, i1i2, null, true);
            iiL2.m13716Il1Ll1();
            iiL2.I1();
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = this.f31990liliiL1;
            if (ill2 != null) {
                ill2.mo14025ILI(c1187il, iiL2, true);
                iiL2.ll1l(this.f31990liliiL1.f32222LIIiL & 15);
            } else {
                iiL2.IL();
            }
            iiL2.I11L();
            int i2 = this.f31988LIIiL;
            if (i2 != -1) {
                iiL2.LIIL(c1187il, i2);
            }
            i1i2.mo13696L11I();
            i1i.mo13696L11I();
        } else {
            iiL2 = iiL;
            int i3 = this.f31988LIIiL;
            if (i3 != -1) {
                iiL2.LIIL(c1187il, i3);
            }
        }
        iiL2.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        Lil lilMo14022IlL1ll1;
        this.f31987I1LI11.mo14134IiIi(c1187il, Lil.f18420IlL);
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = this.f31990liliiL1;
        if (ill == null || (lilMo14022IlL1ll1 = ill.mo14022IlL1ll1(c1187il)) == null) {
            return;
        }
        int i = lilMo14022IlL1ll1.f18423lilIL;
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            case 6:
                c1187il.mo559IlL1ll1().l1LIiIl(this.f31990liliiL1);
            default:
                i = 1;
                break;
        }
        this.f31990liliiL1.f32222LIIiL = (i << 4) + i;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m14088l(C1187il c1187il, iIl1il iil1il) {
        AbstractC3741ILl abstractC3741ILlMo764lliiI1;
        if ((iil1il.f31128IL1Iii & 1) == 0) {
            LL llM922lL = c1187il.m922lL();
            while (llM922lL.lI1I1() && (abstractC3741ILlMo764lliiI1 = llM922lL.mo764lliiI1()) != null && !abstractC3741ILlMo764lliiI1.LII()) {
                llM922lL = (LL) abstractC3741ILlMo764lliiI1;
            }
            this.f31989LlIILI = llM922lL.m651L1I1Ll(c1187il);
            for (ILil iLil : llM922lL.f419lilli.m14800I().f17833i1i) {
                if (iLil.mo14540lIIiIlL()) {
                    ((iILLL1) iLil).iIlL1(this.f31989LlIILI, c1187il.m872IiL().f19110L11I < 3211264);
                    return;
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        boolean z;
        this.f31988LIIiL = c1187il.m924llI11I().m556LI1l(iil1il);
        p18811.iILLL1 iilll1LIlIl = this.f31987I1LI11.lIlIl();
        this.f31987I1LI11.lI1I1(c1187il, i11ll, iil1il);
        p18811.iILLL1 iilll1 = p18811.iILLL1.f32995IL1Iii;
        boolean z2 = false;
        if (iilll1LIlIl != iilll1 && iilll1LIlIl.IL1Iii()) {
            z = true;
        } else {
            z = false;
        }
        if (iilll1LIlIl != iilll1 && !iilll1LIlIl.IL1Iii()) {
            z2 = true;
        }
        i11ll.f31150I1LI11 |= 4096;
        iIl1il iil1ilMo14023I = this.f31987I1LI11.mo14023I(c1187il, i11ll, iil1il.mo12961L11I());
        i11ll.m13010L11I(1);
        i11ll.f31150I1LI11 &= -4097;
        UnconditionalFlowInfo unconditionalFlowInfoI1 = iil1ilMo14023I.mo12967lIiI().i1();
        iIl1il iil1ilMo12959Ll1 = iil1ilMo14023I.mo12959Ll1();
        if (z) {
            iil1ilMo12959Ll1.mo12952I1L11L(1);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = this.f31990liliiL1;
        if (ill != null) {
            iIl1il iil1ilMo14023I2 = ill.mo14023I(c1187il, i11ll, iil1ilMo12959Ll1.mo12961L11I());
            if (z) {
                c1187il.mo559IlL1ll1().I1i(this.f31990liliiL1);
            } else {
                i11ll.ILil(c1187il.m896ili11(), this, iil1ilMo14023I2, c1187il);
            }
        }
        if (!z) {
            m14088l(c1187il, iil1il);
        }
        i11ll.m13011LlLLL();
        if (z2) {
            return iil1il;
        }
        if (!c1187il.m872IiL().f32977iI) {
            return iil1il.mo12956L11().mo12981(iil1ilMo12959Ll1.mo12956L11()).ILil(iil1il);
        }
        return iil1il.mo12981(iil1ilMo12959Ll1.mo12956L11()).IL1Iii(unconditionalFlowInfoI1.m14707I());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.illl(this, c1187il)) {
            this.f31987I1LI11.iI(iL1Iii, c1187il);
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill = this.f31990liliiL1;
            if (ill != null) {
                ill.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.m1365IiL(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBuffer.append("assert ");
        this.f31987I1LI11.mo14032LLil(0, stringBuffer);
        if (this.f31990liliiL1 != null) {
            stringBuffer.append(": ");
            this.f31990liliiL1.mo14032LLil(0, stringBuffer);
        }
        stringBuffer.append(';');
        return stringBuffer;
    }

    public ILL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill, int i) {
        this.f31987I1LI11 = ill;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = ill.f32218ILiL;
    }
}
