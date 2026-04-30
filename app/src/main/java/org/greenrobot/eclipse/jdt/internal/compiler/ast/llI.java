package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import lLL.LiL1;
import lLL.i11LL;
import lLL.iIl1il;
import p178lLIL.IiL;
import p185lil.C3706ILl;
import p185lil.iLiLI;
import p18811.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class llI extends iLiLI {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public static final char[] f32348LIL = " syncValue".toCharArray();

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public C3706ILl f32349LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public C1187il f32350LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public IIiI f32351ii1IlLLL;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public ILL f32352liliiL1;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f18285I1l = -1;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public int f18286iI1II = -1;

    @Override // p185lil.iLiLI
    public boolean lI1I1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        this.f32070I1LI11 = null;
        int i = iiL.f31764I11L;
        this.f32352liliiL1.mo14025ILI(this.f32350LlIILI, iiL, true);
        if (this.f32349LIIiL.mo14092i1I1I1l()) {
            int i2 = this.f32351ii1IlLLL.f473ILlLl.f18423lilIL;
            if (i2 == 7 || i2 == 8) {
                iiL.m13853i11i();
            } else {
                iiL.I1();
            }
            iiL.iLl();
            iiL.m13785ilILI();
            C1187il c1187il2 = this.f32350LlIILI;
            if (c1187il2 != c1187il) {
                iiL.ill1LI1l(c1187il2);
            }
        } else {
            iiL.m138261L1il(this.f32351ii1IlLLL, true);
            iiL.mo13819lLi1LL(this.f32351ii1IlLLL);
            iiL.iLl();
            mo14154l(iiL);
            this.f32349LIIiL.LI11(this.f32350LlIILI, iiL);
            C1187il c1187il3 = this.f32350LlIILI;
            if (c1187il3 != c1187il) {
                iiL.m13804lIIiIlL(c1187il3, this.f32351ii1IlLLL);
            }
            p178lLIL.I1I i1i = new p178lLIL.I1I(iiL);
            if ((this.f18149lILiL & 536870912) == 0) {
                iiL.m13791i1i(this.f32351ii1IlLLL);
                iiL.m13785ilILI();
                LII();
                iiL.i1iL1(i1i);
                mo14154l(iiL);
            }
            iiL.IlLlL(this.f32350LlIILI.I1IILIIL());
            int i3 = this.f18285I1l;
            if (i3 != -1) {
                iiL.LIIL(c1187il, i3);
            }
            li();
            iiL.m13791i1i(this.f32351ii1IlLLL);
            iiL.m13785ilILI();
            LII();
            iiL.I11L();
            int i4 = this.f18286iI1II;
            if (i4 != -1) {
                iiL.LIIL(c1187il, i4);
                iiL.mo13726IL(c1187il, this.f18286iI1II);
            }
            if (this.f32350LlIILI != c1187il) {
                iiL.m13868lilli(this.f32351ii1IlLLL);
            }
            if ((this.f18149lILiL & 536870912) == 0) {
                i1i.mo13696L11I();
            }
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // p185lil.iLiLI
    public boolean LIlLi(C1187il c1187il, IiL iiL, Object obj, int i, IIiI iIiI) {
        iiL.m13791i1i(this.f32351ii1IlLLL);
        iiL.m13785ilILI();
        LII();
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        return this.f32349LIIiL.ill1LI1l();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        C1187il c1187il2 = new C1187il(c1187il);
        this.f32350LlIILI = c1187il2;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo14022IlL1ll1 = this.f32352liliiL1.mo14022IlL1ll1(c1187il2);
        if (lilMo14022IlL1ll1 != null) {
            switch (lilMo14022IlL1ll1.f18423lilIL) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    this.f32350LlIILI.mo559IlL1ll1().m161371L1il(this.f32352liliiL1, lilMo14022IlL1ll1);
                    break;
                case 6:
                    this.f32350LlIILI.mo559IlL1ll1().l1LIiIl(this.f32352liliiL1);
                    break;
                case 12:
                    this.f32350LlIILI.mo559IlL1ll1().m15922IilL(this.f32352liliiL1);
                    break;
            }
            IIiI iIiI = new IIiI(f32348LIL, lilMo14022IlL1ll1, 0, false);
            this.f32351ii1IlLLL = iIiI;
            this.f32350LlIILI.IliI(iIiI);
            this.f32351ii1IlLLL.mo774L111(iILLL1.f32995IL1Iii);
            this.f32352liliiL1.mo14083IillIi(this.f32350LlIILI, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
        }
        this.f32349LIIiL.m140941iIl(this.f32350LlIILI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        return this.f32349LIIiL.l1Lll();
    }

    public llI(ILL ill, C3706ILl c3706ILl, int i, int i2) {
        this.f32352liliiL1 = ill;
        this.f32349LIIiL = c3706ILl;
        this.f32218ILiL = i2;
        this.f32219ilIlIiI = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        this.f18285I1l = c1187il.m924llI11I().m556LI1l(iil1il);
        this.f32351ii1IlLLL.f21556Il1 = 1;
        iIl1il iil1ilMo14023I = this.f32352liliiL1.mo14023I(this.f32350LlIILI, i11ll, iil1il);
        this.f32352liliiL1.LIlLi(c1187il, i11ll, iil1ilMo14023I, 1);
        iIl1il iil1ilMo14023I2 = this.f32349LIIiL.mo14023I(this.f32350LlIILI, new LiL1(i11ll, this), iil1ilMo14023I);
        this.f18286iI1II = c1187il.m924llI11I().m556LI1l(iil1ilMo14023I2);
        if ((iil1ilMo14023I2.f31128IL1Iii & 1) != 0) {
            this.f18149lILiL |= 536870912;
        }
        return iil1ilMo14023I2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.LIL(this, c1187il)) {
            this.f32352liliiL1.iI(iL1Iii, this.f32350LlIILI);
            this.f32349LIIiL.iI(iL1Iii, this.f32350LlIILI);
        }
        iL1Iii.m1406ii1(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBuffer.append("synchronized (");
        this.f32352liliiL1.mo14032LLil(0, stringBuffer).append(')');
        stringBuffer.append('\n');
        return this.f32349LIIiL.mo140651(i + 1, stringBuffer);
    }
}
