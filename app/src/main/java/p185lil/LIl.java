package p185lil;

import Il1iLLi.C1187il;
import lLL.Liil1L1l;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p178lLIL.I1I;
import p178lLIL.IiL;

/* JADX INFO: renamed from: l丨丨il.LI丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LIl extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public L111 f32034I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public I1I f32035LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f32036LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32037ii1IlLLL = -1;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public char[] f32038liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        L111 l111 = this.f32034I1LI11;
        if (l111 == null) {
            return iil1il;
        }
        char[] cArr = this.f32038liliiL1;
        I1I i1i = new I1I();
        this.f32035LIIiL = i1i;
        Liil1L1l liil1L1l = new Liil1L1l(i11ll, this, cArr, i1i, c1187il);
        iIl1il iil1ilMo14023I = l111.mo14023I(c1187il, liil1L1l, iil1il);
        boolean z = (iil1ilMo14023I.f31128IL1Iii & 3) != 0 && (liil1L1l.f16952iI1II.f31128IL1Iii & 3) == 0;
        UnconditionalFlowInfo unconditionalFlowInfoMo12981 = iil1ilMo14023I.mo12981(liil1L1l.f16952iI1II);
        if (z) {
            unconditionalFlowInfoMo12981.ILil(iil1il.iIilII1()).ILil(liil1L1l.f16952iI1II.iIilII1());
        }
        this.f32037ii1IlLLL = c1187il.m924llI11I().m556LI1l(unconditionalFlowInfoMo12981);
        if ((this.f18149lILiL & 64) == 0) {
            c1187il.mo559IlL1ll1().m16262lI1l(this);
        }
        return unconditionalFlowInfoMo12981;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        I1I i1i = this.f32035LIIiL;
        if (i1i != null) {
            i1i.m13697iILLL1(iiL);
            L111 l111 = this.f32034I1LI11;
            if (l111 != null) {
                l111.LI11(c1187il, iiL);
            }
            this.f32035LIIiL.mo13696L11I();
        }
        int i2 = this.f32037ii1IlLLL;
        if (i2 != -1) {
            iiL.LIIL(c1187il, i2);
            iiL.mo13726IL(c1187il, this.f32037ii1IlLLL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        if (this.f32034I1LI11.I1(this.f32038liliiL1)) {
            return false;
        }
        return this.f32034I1LI11.ill1LI1l();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        L111 l111 = this.f32034I1LI11;
        if (l111 != null) {
            l111.mo14051iILiiLl(c1187il);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public IL1Iii mo14124l1IIi1() {
        return this.f32034I1LI11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        return this.f32034I1LI11 instanceof llliI;
    }

    public LIl(char[] cArr, L111 l111, long j, int i) {
        this.f32034I1LI11 = l111;
        if (l111 instanceof LlLLL) {
            l111.f18149lILiL |= 1;
        }
        this.f32038liliiL1 = cArr;
        this.f32219ilIlIiI = (int) (j >>> 32);
        this.f32036LlIILI = (int) j;
        this.f32218ILiL = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        L111 l111;
        if (iL1Iii.m1453LIL1li(this, c1187il) && (l111 = this.f32034I1LI11) != null) {
            l111.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1404iiIIi11(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferM14511I1L11L = IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBufferM14511I1L11L.append(this.f32038liliiL1);
        stringBufferM14511I1L11L.append(": ");
        L111 l111 = this.f32034I1LI11;
        if (l111 == null) {
            stringBuffer.append(';');
            return stringBuffer;
        }
        l111.mo140651(0, stringBuffer);
        return stringBuffer;
    }
}
