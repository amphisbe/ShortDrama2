package Il1iLLi;

import androidx.core.view.InputDeviceCompat;
import lLL.iIl1il;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3735il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import p178lLIL.IiL;
import p178lLIL.L11I;
import p185lil.IL11L;
import p185lil.ILI;

/* JADX INFO: renamed from: Il1iLLi.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ILLIi extends C1187il {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public boolean f21563I11L;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public long[][] f367L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public long[] f21564LL1IL;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f368LlLLL;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int f369lIII;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public boolean f21565llliI;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public p18811.Lil f370lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public LlLLL f371l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean f372;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public lI11lLL[] f373LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f3741;

    /* JADX INFO: renamed from: Il1iLLi.ILL丨Ii$IL1Iii */
    public class IL1Iii extends L1IIlli.IL1Iii {
        public IL1Iii() {
        }

        @Override // L1IIlli.IL1Iii
        public boolean Ii1I1LlI(p185lil.LII lii, C1187il c1187il) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lii.f32223LlIILI;
            if (!(lil instanceof AbstractC3741ILl)) {
                return true;
            }
            m563Lii((AbstractC3741ILl) lil, lii.f32219ilIlIiI, lii.f32218ILiL);
            return true;
        }

        @Override // L1IIlli.IL1Iii
        public boolean iiilI(ILI ili2, C1187il c1187il) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = ili2.f32223LlIILI;
            if (!(lil instanceof AbstractC3741ILl)) {
                return true;
            }
            m563Lii((AbstractC3741ILl) lil, ili2.f32219ilIlIiI, ili2.f32218ILiL);
            return true;
        }

        public final boolean l1LIiIl(LiL1 liL1) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill = liL1.f21610iLl;
            if (ILLIi.this.mo878LL() != ill) {
                return !r0.m14749iILilI(ill);
            }
            return false;
        }

        @Override // L1IIlli.IL1Iii
        /* JADX INFO: renamed from: li丨1, reason: contains not printable characters */
        public boolean mo562li1(lLi1LL lli1ll, C1187il c1187il) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIL1 = lli1ll.f32223LlIILI.IL1();
            if (!(lilIL1 instanceof AbstractC3741ILl)) {
                return true;
            }
            m563Lii((AbstractC3741ILl) lilIL1, lli1ll.f32219ilIlIiI, lli1ll.f18292I1IlL);
            return true;
        }

        public final boolean Ll11LL11(AbstractC3741ILl abstractC3741ILl) {
            if (!abstractC3741ILl.m14781l1iII()) {
                return false;
            }
            if (abstractC3741ILl instanceof iIl1il) {
                return Ll11LL11(((iIl1il) abstractC3741ILl).f445ll1111i);
            }
            return true;
        }

        /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
        public final void m563Lii(AbstractC3741ILl abstractC3741ILl, int i, int i2) {
            if (abstractC3741ILl.Lil()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL illIiLl = abstractC3741ILl.iiLl();
                if (illIiLl != illIiLl.f18379Il1Ll1.LIlLi()) {
                    if (!Ll11LL11(abstractC3741ILl)) {
                        ILLIi.this.mo559IlL1ll1().m16064ii(abstractC3741ILl, i, i2);
                    } else if (!abstractC3741ILl.f18399lll.m672I1L11L()) {
                        ILLIi.this.mo559IlL1ll1().m15992LilIi(abstractC3741ILl, i, i2);
                    } else if (l1LIiIl(abstractC3741ILl.f18399lll)) {
                        ILLIi.this.mo559IlL1ll1().liLi(abstractC3741ILl, i, i2);
                    }
                }
            }
        }
    }

    public ILLIi(AbstractC1188ili abstractC1188ili, p18811.Lil lil, boolean z) {
        super(2, abstractC1188ili);
        this.f21565llliI = false;
        this.f3741 = -1;
        this.f369lIII = 0;
        this.f21564LL1IL = new long[4];
        this.f367L111 = new long[4][];
        this.f495lLi1LL = new IIiI[5];
        this.f370lL = lil;
        this.f21563I11L = z;
        this.f488IiL = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0131 A[PHI: r2
  0x0131: PHI (r2v10 int) = (r2v8 int), (r2v12 int) binds: [B:83:0x013a, B:78:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m553IiLi(Il1iLLi.I1L11L r14) {
        /*
            Method dump skipped, instruction units count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.ILLIi.m553IiLi(Il1iLLi.I1L丨11L):void");
    }

    public I1L11L L11LlL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil) {
        this.f370lL = iLil;
        iLil.f32225I1LI11 = this;
        long j = m872IiL().f19110L11I;
        LL ll2 = lILIlI().f17837I1IlL;
        int i = iLil.f32230ii1IlLLL;
        int i2 = 33554432 | i;
        if (iLil.mo14544i11LL()) {
            if (iLil.mo14535iIl1il()) {
                i2 = 100663296 | i;
            }
            I1L11L i1l11l = new I1L11L(i2, null, null, ll2);
            iLil.f32231l11IL = i1l11l;
            LLlIiil(i1l11l);
        } else {
            if (ll2.LII() && (j < 3473408 || (iLil.f32230ii1IlLLL & 2) == 0)) {
                i2 = ((iLil.LI11() || iLil.mo14538i1I1I1l()) ? InputDeviceCompat.SOURCE_HDMI : 33555457) | i;
            }
            I1L11L i1l11l2 = new I1L11L(i2, iLil.f32233liliiL1, null, null, null, ll2);
            iLil.f32231l11IL = i1l11l2;
            m553IiLi(i1l11l2);
        }
        this.f21563I11L = iLil.f32231l11IL.m516i11LL();
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr = iLil.f32227LIL;
        int length = i1iArr == null ? 0 : i1iArr.length;
        if (length > 0) {
            int i3 = length - 1;
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i = i1iArr[i3];
            if (i1i.m14508IL11L() && j >= 3211264) {
                iLil.f32231l11IL.f359lilIL |= 128;
            }
            if (p046LIIi.ILil.I11li1(i1i.f17851i1i, L11I.f31884llIl)) {
                mo559IlL1ll1().liliiL1(i1i);
            }
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i2 = i1iArr[i3];
                if (i1i2.m14508IL11L() && j >= 3211264) {
                    mo559IlL1ll1().m16053i1i(i1i2, iLil);
                }
                if (p046LIIi.ILil.I11li1(i1i2.f17851i1i, L11I.f31884llIl)) {
                    mo559IlL1ll1().liliiL1(i1i2);
                }
            }
        }
        if (iLil.f18154iI1II != null) {
            if (j <= 3342336) {
                mo559IlL1ll1().ilIlIiI(iLil.f18154iI1II);
            }
            if (iLil.f18154iI1II.f31994LIL != null) {
                iLil.f18149lILiL |= 1048576;
            }
        }
        iILLl[] iilllArrLI1I1 = iLil.lI1I1();
        if (iilllArrLI1I1 == null || iilllArrLI1I1.length == 0) {
            iLil.f32231l11IL.f21546Il1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i;
        } else {
            I1L11L i1l11l3 = iLil.f32231l11IL;
            i1l11l3.f21546Il1 = Lil(iilllArrLI1I1, i1l11l3);
            iLil.f32231l11IL.f359lilIL |= 1073741824;
        }
        return iLil.f32231l11IL;
    }

    /* JADX INFO: renamed from: LI1丨l, reason: contains not printable characters */
    public final int m556LI1l(iIl1il iil1il) {
        if ((iil1il.f31128IL1Iii & 1) != 0) {
            return -1;
        }
        UnconditionalFlowInfo unconditionalFlowInfoMo12965ili11 = iil1il.mo12965ili11();
        long[][] jArr = unconditionalFlowInfoMo12965ili11.f32394ILL;
        long[] jArr2 = jArr == null ? null : jArr[0];
        long j = unconditionalFlowInfoMo12965ili11.f32393I1I;
        int i = this.f369lIII;
        loop0: while (true) {
            i--;
            if (i < 0) {
                long[] jArr3 = this.f21564LL1IL;
                int length = jArr3.length;
                int i2 = this.f369lIII;
                if (length == i2) {
                    long[] jArr4 = new long[i2 + 20];
                    this.f21564LL1IL = jArr4;
                    System.arraycopy(jArr3, 0, jArr4, 0, i2);
                    long[][] jArr5 = this.f367L111;
                    int i3 = this.f369lIII;
                    long[][] jArr6 = new long[i3 + 20][];
                    this.f367L111 = jArr6;
                    System.arraycopy(jArr5, 0, jArr6, 0, i3);
                }
                long[] jArr7 = this.f21564LL1IL;
                int i4 = this.f369lIII;
                jArr7[i4] = j;
                if (jArr2 != null) {
                    long[][] jArr8 = this.f367L111;
                    long[] jArr9 = new long[jArr2.length];
                    jArr8[i4] = jArr9;
                    System.arraycopy(jArr2, 0, jArr9, 0, jArr2.length);
                }
                int i5 = this.f369lIII;
                this.f369lIII = i5 + 1;
                return i5;
            }
            if (this.f21564LL1IL[i] == j) {
                long[] jArr10 = this.f367L111[i];
                if (jArr2 == null || jArr10 == null) {
                    if (jArr2 == null && jArr10 == null) {
                        break;
                    }
                } else {
                    if (jArr2.length == jArr10.length) {
                        int length2 = jArr2.length;
                        for (int i6 = 0; i6 < length2; i6++) {
                            if (jArr2[i6] != jArr10[i6]) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    continue;
                }
            }
        }
        return i;
    }

    public boolean LLI() {
        return this.f370lL instanceof C3735il;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba A[PHI: r2
  0x00ba: PHI (r2v20 int) = (r2v18 int), (r2v22 int) binds: [B:45:0x00c3, B:40:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void LLlIiil(Il1iLLi.I1L11L r6) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.ILLIi.LLlIiil(Il1iLLi.I1L丨11L):void");
    }

    public void Li1iLi(int i, IiL iiL) {
        IIiI iIiI;
        this.f490L11I = i;
        this.f496il = i;
        int i2 = this.f491iILLL1;
        int i3 = 0;
        while (i3 < i2 && (iIiI = this.f495lLi1LL[i3]) != null && (iIiI.f475i1iIiI & 1024) != 0) {
            iiL.m13742LLLlI11(iIiI);
            iIiI.f21560lili = this.f490L11I;
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iIiI.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl) || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iIiI.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii)) {
                this.f490L11I += 2;
            } else {
                this.f490L11I++;
            }
            if (this.f490L11I > 255) {
                mo559IlL1ll1().LIl(iIiI, iIiI.f365ilILI);
            }
            i3++;
        }
        lI11lLL[] li11lllArr = this.f373LLlI1;
        if (li11lllArr != null) {
            int length = li11lllArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                lI11lLL li11lll = this.f373LLlI1[i4];
                li11lll.f21560lili = this.f490L11I;
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(li11lll.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl) || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(li11lll.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32460iii)) {
                    this.f490L11I += 2;
                } else {
                    this.f490L11I++;
                }
                if (this.f490L11I > 255) {
                    mo559IlL1ll1().LIl(li11lll, (org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii) this.f370lL);
                }
            }
        }
        I1i1LL1(i3, this.f490L11I, iiL);
    }

    @Override // Il1iLLi.C1187il
    public String i1iL1(int i) {
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            str = String.valueOf(str) + "\t";
        }
        String str2 = String.valueOf(str) + "--- Method Scope ---";
        String str3 = String.valueOf(str) + "\t";
        String str4 = String.valueOf(str2) + str3 + "locals:";
        for (int i2 = 0; i2 < this.f491iILLL1; i2++) {
            str4 = String.valueOf(str4) + str3 + "\t" + this.f495lLi1LL[i2].toString();
        }
        StringBuilder sb = new StringBuilder(String.valueOf(String.valueOf(str4) + str3 + "startIndex = " + this.f488IiL));
        sb.append(str3);
        sb.append("isConstructorCall = ");
        sb.append(this.f21565llliI);
        StringBuilder sb2 = new StringBuilder(String.valueOf(String.valueOf(sb.toString()) + str3 + "initializedField = " + this.f371l));
        sb2.append(str3);
        sb2.append("lastVisibleFieldID = ");
        sb2.append(this.f3741);
        return String.valueOf(sb2.toString()) + str3 + "referenceContext = " + this.f370lL;
    }

    /* JADX INFO: renamed from: il1L丨, reason: contains not printable characters */
    public boolean m557il1L() {
        p18811.Lil lil = this.f370lL;
        return (lil instanceof IL11L) || (lil instanceof C3735il);
    }

    /* JADX INFO: renamed from: lIiILl丨1, reason: contains not printable characters */
    public boolean m558lIiILl1() {
        return this.f370lL instanceof IL11L;
    }

    @Override // Il1iLLi.AbstractC1188ili
    public boolean lLIL1() {
        return this.f370lL instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
    }

    /* JADX INFO: renamed from: 丨L1l, reason: contains not printable characters */
    public I1L11L m560L1l() {
        p18811.Lil lil = this.f370lL;
        if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) {
            return ((org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) lil).f32265LIL;
        }
        if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
            return ((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) lil).f32231l11IL;
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨丨1, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil m5611() {
        p18811.Lil lil = this.f370lL;
        if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
            return (org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) lil;
        }
        return null;
    }

    public void I1LilL(I1L11L i1l11l) {
        if (!i1l11l.m510li11()) {
            if (!i1l11l.m498iiIIi11() || m872IiL().f32959I11L) {
                if ((!i1l11l.L1iI1() || i1l11l.m498iiIIi11() || m872IiL().f32985llliI) && !i1l11l.m496iILilI()) {
                    int i = this.f491iILLL1;
                    for (int i2 = 0; i2 < i; i2++) {
                        IIiI iIiI = this.f495lLi1LL[i2];
                        if (iIiI != null && (iIiI.f475i1iIiI & 1024) != 0) {
                            if (iIiI.f21556Il1 == 0 && (iIiI.f365ilILI.f18149lILiL & 1073741824) != 0) {
                                mo559IlL1ll1().IiIL(iIiI.f365ilILI);
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // Il1iLLi.AbstractC1188ili
    public boolean ILI1Ll(int i, int i2) {
        I1L11L i1l11l;
        int i3;
        int iM868IL11L = m868IL11L(i2);
        if (iM868IL11L != 0) {
            if ((i & iM868IL11L) == 0) {
                return false;
            }
            return true;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilM5611 = m5611();
        if (iLilM5611 != null && (i1l11l = iLilM5611.f32231l11IL) != null && (i3 = i1l11l.f21549iIiII) != 0) {
            if ((i & i3) == 0) {
                return false;
            }
            return true;
        }
        return this.f21688ILil.ILI1Ll(i, i2);
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public void mo554IliLL1i(iILLl iilll) {
        iilll.mo14051iILiiLl(this);
    }

    @Override // Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I mo555IL(int i, int i2) {
        I1L11L i1l11l;
        int i3;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1iL1li1 = L1li1(i, i2);
        if (i1iL1li1 != null) {
            return i1iL1li1;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLilM5611 = m5611();
        if (iLilM5611 != null && (i1l11l = iLilM5611.f32231l11IL) != null && (i3 = i1l11l.f21549iIiII) != 0) {
            if (i3 == i) {
                return i1l11l;
            }
            return null;
        }
        return this.f21688ILil.mo555IL(i, i2);
    }

    @Override // Il1iLLi.AbstractC1188ili
    public LlLLL LL1IL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, char[] cArr, InterfaceC1178LlIl interfaceC1178LlIl, boolean z) {
        LlLLL llLLLLL1IL = super.LL1IL(lil, cArr, interfaceC1178LlIl, z);
        if (llLLLLL1IL == null) {
            return null;
        }
        if (llLLLLL1IL.Lil()) {
            if (lil.LII() && interfaceC1178LlIl.mo696Ll1()) {
                return new LII(llLLLLL1IL, llLLLLL1IL.f21620lili, cArr, 28);
            }
            if (!llLLLLL1IL.m711L11() && this.f21565llliI && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lil, m922lL())) {
                if (interfaceC1178LlIl instanceof p185lil.iIlL1) {
                    return new LII(llLLLLL1IL, llLLLLL1IL.f21620lili, cArr, 6);
                }
                if ((interfaceC1178LlIl instanceof p185lil.ILI1Ll) && ((p185lil.ILI1Ll) interfaceC1178LlIl).f17825I1l == null) {
                    return new LII(llLLLLL1IL, llLLLLL1IL.f21620lili, cArr, 6);
                }
            }
        }
        return llLLLLL1IL;
    }

    public boolean ii1(AbstractC3741ILl abstractC3741ILl, boolean z) {
        if (!llliI().f18592ILi || !z || !abstractC3741ILl.m14781l1iII() || !abstractC3741ILl.f18399lll.m672I1L11L()) {
            return false;
        }
        return true;
    }

    @Override // Il1iLLi.C1187il
    public IL11L lILIlI() {
        IL ilM905lIlii = m905lIlii();
        if (ilM905lIlii == null) {
            return null;
        }
        return ilM905lIlii.f18404lLi1LL;
    }

    public void lILi1lLl(org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (llliI().f18592ILi) {
            iL1Iii.iI(new IL1Iii(), this);
        }
    }

    @Override // Il1iLLi.C1187il, Il1iLLi.AbstractC1188ili
    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public p234LI.LlLI1 mo559IlL1ll1() {
        p234LI.LlLI1 llLI1 = Li().f18236i1i;
        llLI1.f19728iILLL1 = this.f370lL;
        return llLI1;
    }

    public ILLIi(AbstractC1188ili abstractC1188ili, p18811.Lil lil, boolean z, int i) {
        this(abstractC1188ili, lil, z);
        this.f3741 = i;
    }
}
