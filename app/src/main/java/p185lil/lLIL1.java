package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import LlIII.llI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLIL1 extends iI {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public char[] f17939I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public int f17940iI1II;

    public lLIL1(char[] cArr, int i, int i2, int i3) {
        this(i, i2);
        this.f17939I1l = cArr;
        this.f17940iI1II = i3 - 1;
    }

    public C3717LLlI1 IliI(lLIL1 llil1) {
        return new C3717LLlI1(this, llil1);
    }

    @Override // p185lil.iI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append('\"');
        int i2 = 0;
        while (true) {
            char[] cArr = this.f17939I1l;
            if (i2 >= cArr.length) {
                stringBuffer.append('\"');
                return stringBuffer;
            }
            llI.IL1Iii(stringBuffer, cArr[i2], true);
            i2++;
        }
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: Lil丨I丨 */
    public char[] mo14137LilI() {
        return this.f17939I1l;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14139iiLL() {
        this.f32221I1LI11 = llL1ii.m15603l1IIi1(String.valueOf(this.f17939I1l));
    }

    public iI1L1Ll l11(lLIL1 llil1) {
        return new iI1L1Ll(this, llil1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            iiL.i1IlIiLI(this.f32221I1LI11.mo15565LLlI1());
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public C3717LLlI1 mo14184iIli1(iIi1 iii1) {
        return new C3717LLlI1(this, iii1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1450L1(this, c1187il);
        iL1Iii.m1447IillIi(this, c1187il);
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: iL1丨1ll */
    public Lil mo14138iL11ll(C1187il c1187il) {
        return c1187il.l1Lll();
    }

    public lLIL1(int i, int i2) {
        super(i, i2);
    }
}
