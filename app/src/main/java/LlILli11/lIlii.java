package LlILli11;

import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1;

/* JADX INFO: renamed from: LlILli11.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lIlii extends L11I implements Ll1, Comparable {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final char[][] f2160LIl;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final char[] f23214iI;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final char[][] f2161ili11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public char[] f2162I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f2163IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f2164ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public volatile char[][] f23215LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2165LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f23216i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[] f2166iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public volatile char[][] f23217iIilII1;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public char[] f2167lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f2168li11;

    private synchronized void ill1LI1l() {
        int i;
        int iM2601ill = m2601ill(0);
        int iM2601ill2 = m2601ill(6);
        int iM2597L11 = 8;
        for (int i2 = 0; i2 < iM2601ill2; i2++) {
            int i3 = this.f2150[m2601ill(iM2597L11)] - this.f2148L11;
            char[] cArrM2599LlIl = m2599LlIl(i3 + 3, m2601ill(i3 + 1));
            if (cArrM2599LlIl.length != 0) {
                char c = cArrM2599LlIl[0];
                if (c != 'A') {
                    if (c != 'D') {
                        if (c != 'S') {
                            if (c == 'V' && p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.ILil.f31746I11L)) {
                                iM2601ill |= 128;
                            }
                        } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.ILil.f31749IL1Iii)) {
                            iM2601ill |= 4096;
                        }
                    } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.ILil.f17543L11I)) {
                        i = 1048576;
                        iM2601ill |= i;
                    }
                } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.ILil.f31755LlLI1)) {
                    i = 131072;
                    iM2601ill |= i;
                }
            }
            iM2597L11 = (int) (((long) iM2597L11) + m2597L11(iM2597L11 + 2) + 6);
        }
        this.f2165LlIl = iM2601ill;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] I1I() {
        return null;
    }

    public final synchronized void I1IILIIL() {
        try {
            int iM2601ill = m2601ill(6);
            int iM2597L11 = 8;
            char[][] cArr = null;
            for (int i = 0; i < iM2601ill; i++) {
                int i2 = this.f2150[m2601ill(iM2597L11)] - this.f2148L11;
                if (p046LIIi.ILil.I11li1(m2599LlIl(i2 + 3, m2601ill(i2 + 1)), p178lLIL.ILil.f17545iILLL1)) {
                    int iM2601ill2 = m2601ill(iM2597L11 + 6);
                    iM2597L11 += 8;
                    if (iM2601ill2 == 0) {
                        cArr = f2161ili11;
                    } else {
                        char[][] cArr2 = new char[iM2601ill2][];
                        for (int i3 = 0; i3 < iM2601ill2; i3++) {
                            int[] iArr = this.f2150;
                            int i4 = iArr[m2601ill((iArr[m2601ill(iM2597L11)] - this.f2148L11) + 1)] - this.f2148L11;
                            cArr2[i3] = m2599LlIl(i4 + 3, m2601ill(i4 + 1));
                            iM2597L11 += 2;
                        }
                        cArr = cArr2;
                    }
                } else {
                    iM2597L11 = (int) (((long) iM2597L11) + m2597L11(iM2597L11 + 2) + 6);
                }
            }
            if (cArr == null) {
                this.f23215LLL = f2161ili11;
            } else {
                this.f23215LLL = cArr;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void L1iI1() {
        int iM2601ill = m2601ill(6);
        if (iM2601ill != 0) {
            int iM2597L11 = 8;
            for (int i = 0; i < iM2601ill; i++) {
                int i2 = this.f2150[m2601ill(iM2597L11)] - this.f2148L11;
                if (p046LIIi.ILil.I11li1(m2599LlIl(i2 + 3, m2601ill(i2 + 1)), p178lLIL.ILil.f17550lLi1LL)) {
                    m2613ILLIi(iM2597L11);
                    if (this.f23217iIilII1 == null) {
                        this.f23217iIilII1 = f2160LIl;
                    }
                    return;
                }
                iM2597L11 = (int) (((long) iM2597L11) + m2597L11(iM2597L11 + 2) + 6);
            }
        }
        this.f23217iIilII1 = f2160LIl;
    }

    public L11I[] getAnnotations() {
        return null;
    }

    public Object getDefaultValue() {
        return null;
    }

    public int iI() {
        return 0;
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public L11I[] mo2603llL1ii(int i, char[] cArr) {
        return null;
    }

    static {
        char[][] cArr = p046LIIi.ILil.f22452ILil;
        f2161ili11 = cArr;
        f2160LIl = cArr;
        f23214iI = "arg".toCharArray();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static IL1Iii[] m2610I1L11L(int i, boolean z, int i2, lIlii lilii) {
        IL1Iii[] iL1IiiArr = new IL1Iii[i2];
        int i3 = 0;
        while (i3 < i2) {
            boolean z2 = z;
            IL1Iii iL1Iii = new IL1Iii(lilii.f2149ill, lilii.f2150, lilii.f2148L11 + i, z2, false);
            iL1IiiArr[i3] = iL1Iii;
            i += iL1Iii.f23184LLL;
            i3++;
            z = z2;
        }
        return iL1IiiArr;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static IL1Iii[][] m2611LIl(int i, boolean z, lIlii lilii) {
        int iM2598LIll = lilii.m2598LIll(i + 6);
        IL1Iii[][] iL1IiiArr = null;
        if (iM2598LIll <= 0) {
            return null;
        }
        int i2 = i + 7;
        for (int i3 = 0; i3 < iM2598LIll; i3++) {
            int iM2601ill = lilii.m2601ill(i2);
            i2 += 2;
            if (iM2601ill > 0) {
                if (iL1IiiArr == null) {
                    iL1IiiArr = new IL1Iii[iM2598LIll][];
                }
                IL1Iii[][] iL1IiiArr2 = iL1IiiArr;
                IL1Iii[] iL1IiiArrM2610I1L11L = m2610I1L11L(i2, z, iM2601ill, lilii);
                iL1IiiArr2[i3] = iL1IiiArrM2610I1L11L;
                for (IL1Iii iL1Iii : iL1IiiArrM2610I1L11L) {
                    i2 += iL1Iii.f23184LLL;
                }
                iL1IiiArr = iL1IiiArr2;
            }
        }
        return iL1IiiArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e4  */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static LlILli11.lIlii LLL(byte[] r11, int[] r12, int r13, long r14) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LlILli11.lIlii.LLL(byte[], int[], int, long):LlILli11.lI丨lii");
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static llliI[] m2612LlLiLL(int i, boolean z, lIlii lilii) {
        int iM2601ill = lilii.m2601ill(i + 6);
        if (iM2601ill <= 0) {
            return null;
        }
        int i2 = i + 8;
        llliI[] llliiArr = new llliI[iM2601ill];
        int i3 = 0;
        while (i3 < iM2601ill) {
            boolean z2 = z;
            llliI lllii = new llliI(lilii.f2149ill, lilii.f2150, lilii.f2148L11 + i2, z2, false);
            i2 += lllii.f2169I1L11L;
            llliiArr[i3] = lllii;
            i3++;
            z = z2;
        }
        return llliiArr;
    }

    public static IL1Iii[] iIilII1(int i, boolean z, lIlii lilii) {
        int iM2601ill = lilii.m2601ill(i + 6);
        if (iM2601ill <= 0) {
            return null;
        }
        IL1Iii[] iL1IiiArrM2610I1L11L = m2610I1L11L(i + 8, z, iM2601ill, lilii);
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < iM2601ill; i3++) {
                long j = iL1IiiArrM2610I1L11L[i3].f2096lliiI1;
                lilii.f2168li11 |= j;
                if (j == 0 || (lilii.f23216i1 >= 3473408 && (j & 70368744177664L) != 0)) {
                    i2++;
                } else {
                    iL1IiiArrM2610I1L11L[i3] = null;
                }
            }
            if (i2 != iM2601ill) {
                if (i2 == 0) {
                    return null;
                }
                IL1Iii[] iL1IiiArr = new IL1Iii[i2];
                int i4 = 0;
                for (int i5 = 0; i5 < iM2601ill; i5++) {
                    IL1Iii iL1Iii = iL1IiiArrM2610I1L11L[i5];
                    if (iL1Iii != null) {
                        iL1IiiArr[i4] = iL1Iii;
                        i4++;
                    }
                }
                return iL1IiiArr;
            }
        }
        return iL1IiiArrM2610I1L11L;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m2613ILLIi(int i) {
        int i2 = i + 10;
        int iM2597L11 = (int) m2597L11(i2);
        int i3 = i2 + iM2597L11 + 4;
        int iM2601ill = m2601ill(i3);
        int i4 = i3 + 2;
        if (iM2601ill != 0) {
            for (int i5 = 0; i5 < iM2601ill; i5++) {
                i4 += 8;
            }
        }
        int iM2601ill2 = m2601ill(i4);
        int iM2597L112 = i4 + 2;
        for (int i6 = 0; i6 < iM2601ill2; i6++) {
            int i7 = this.f2150[m2601ill(iM2597L112)] - this.f2148L11;
            if (p046LIIi.ILil.I11li1(m2599LlIl(i7 + 3, m2601ill(i7 + 1)), p178lLIL.ILil.f17539IL)) {
                m2619li11(iM2597L112, iM2597L11);
            }
            iM2597L112 = (int) (((long) iM2597L112) + m2597L11(iM2597L112 + 2) + 6);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public long ILil() {
        return this.f2168li11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] mo2615IL() {
        int i = this.f2164ILLIi;
        if (i == -1) {
            return null;
        }
        if (this.f2162I1L11L == null) {
            this.f2162I1L11L = m2599LlIl(i + 3, m2601ill(i + 1));
        }
        return this.f2162I1L11L;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public char[][] mo2616L111() {
        if (this.f23215LLL == null) {
            I1IILIIL();
        }
        return this.f23215LLL;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        lIlii lilii = (lIlii) obj;
        int iCompareTo = new String(getSelector()).compareTo(new String(lilii.getSelector()));
        return iCompareTo != 0 ? iCompareTo : new String(mo2622iILLl()).compareTo(new String(lilii.mo2622iILLl()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof lIlii)) {
            return false;
        }
        lIlii lilii = (lIlii) obj;
        return p046LIIi.ILil.I11li1(getSelector(), lilii.getSelector()) && p046LIIi.ILil.I11li1(mo2622iILLl(), lilii.mo2622iILLl());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    public int getModifiers() {
        if (this.f2165LlIl == -1) {
            ill1LI1l();
        }
        return this.f2165LlIl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public char[] getSelector() {
        if (this.f2166iI1iI == null) {
            int i = this.f2150[m2601ill(2)] - this.f2148L11;
            this.f2166iI1iI = m2599LlIl(i + 3, m2601ill(i + 1));
        }
        return this.f2166iI1iI;
    }

    public final void i1(int i, lIlii lilii) {
        int iM2598LIll = m2598LIll(i + 6);
        if (iM2598LIll != 0) {
            int i2 = i + 7;
            char[][] cArr = new char[iM2598LIll][];
            for (int i3 = 0; i3 < iM2598LIll; i3++) {
                int iM2601ill = m2601ill(i2);
                if (iM2601ill != 0) {
                    int i4 = this.f2150[iM2601ill] - this.f2148L11;
                    cArr[i3] = m2599LlIl(i4 + 3, m2601ill(i4 + 1));
                } else {
                    cArr[i3] = p046LIIi.ILil.m1954Ll1(f23214iI, String.valueOf(i3).toCharArray());
                }
                i2 += 4;
            }
            this.f23217iIilII1 = cArr;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    public char[][] iIi1() {
        if (this.f23217iIilII1 == null) {
            L1iI1();
        }
        return this.f23217iIilII1;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public int m2618lIIiIlL() {
        return this.f2163IIiI;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m2619li11(int i, int i2) {
        int iM2601ill = m2601ill(i + 6);
        if (iM2601ill != 0) {
            int i3 = i + 8;
            char[][] cArr = new char[iM2601ill][];
            int i4 = 0;
            for (int i5 = 0; i5 < iM2601ill && m2601ill(i3) == 0; i5++) {
                int i6 = this.f2150[m2601ill(i3 + 4)] - this.f2148L11;
                char[] cArrM2599LlIl = m2599LlIl(i6 + 3, m2601ill(i6 + 1));
                if (!p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f31884llIl)) {
                    cArr[i4] = cArrM2599LlIl;
                    i4++;
                }
                i3 += 10;
            }
            if (i4 != iM2601ill) {
                char[][] cArr2 = new char[i4][];
                System.arraycopy(cArr, 0, cArr2, 0, i4);
                cArr = cArr2;
            }
            this.f23217iIilII1 = cArr;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        m2621i11LL(stringBuffer);
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public char[] mo2622iILLl() {
        if (this.f2167lliiI1 == null) {
            int i = this.f2150[m2601ill(4)] - this.f2148L11;
            this.f2167lliiI1 = m2599LlIl(i + 3, m2601ill(i + 1));
        }
        return this.f2167lliiI1;
    }

    public lIlii(byte[] bArr, int[] iArr, int i, long j) {
        super(bArr, iArr, i);
        this.f2165LlIl = -1;
        this.f2164ILLIi = -1;
        this.f23216i1 = j;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean mo2614I() {
        return llL1ii.ILil(getSelector());
    }

    public int hashCode() {
        return p046LIIi.ILil.m1966lIII(getSelector()) + p046LIIi.ILil.m1966lIII(mo2622iILLl());
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m2617iIl1il(StringBuffer stringBuffer) {
        lLi1LL.m2628IL(stringBuffer, this);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo2558iILilI() {
        getModifiers();
        getSelector();
        mo2622iILLl();
        mo2616L111();
        mo2615IL();
        iIi1();
        mo2557IIi();
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean m2620i11i() {
        return llL1ii.IL1Iii(getSelector());
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m2621i11LL(StringBuffer stringBuffer) {
        stringBuffer.append(getClass().getName());
        m2617iIl1il(stringBuffer);
    }
}
