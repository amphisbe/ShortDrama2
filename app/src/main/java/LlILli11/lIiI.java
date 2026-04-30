package LlILli11;

import LlIII.llI;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import p18811.C3759ILl;
import p18811.IiL;
import p18811.Ll1;
import p18811.iILLL1;
import p18811.llL1ii;

/* JADX INFO: renamed from: LlILli11.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lIiI extends L11I implements org.greenrobot.eclipse.jdt.internal.compiler.env.ILL, Comparable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public char[] f2153I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f2154IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f2155ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public char[] f23211LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2156LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f23212i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[] f2157iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Object f23213iIilII1;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public iILLL1 f2158lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f2159li11;

    public org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] I1I() {
        return null;
    }

    public L11I[] getAnnotations() {
        return null;
    }

    public final void i1() {
        int iM2601ill = m2601ill(6);
        int iM2597L11 = 8;
        for (int i = 0; i < iM2601ill; i++) {
            int i2 = this.f2150[m2601ill(iM2597L11)] - this.f2148L11;
            char[] cArrM2599LlIl = m2599LlIl(i2 + 3, m2601ill(i2 + 1));
            if (cArrM2599LlIl.length != 0) {
                char c = cArrM2599LlIl[0];
                if (c != 'D') {
                    if (c == 'S' && p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.ILil.f31749IL1Iii)) {
                        this.f2156LlIl |= 4096;
                    }
                } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.ILil.f17543L11I)) {
                    this.f2156LlIl |= 1048576;
                }
            }
            iM2597L11 = (int) (((long) iM2597L11) + m2597L11(iM2597L11 + 2) + 6);
        }
    }

    public final void iIilII1() {
        int iM2601ill = m2601ill(6);
        int iM2597L11 = 8;
        boolean z = false;
        for (int i = 0; i < iM2601ill; i++) {
            int i2 = this.f2150[m2601ill(iM2597L11)] - this.f2148L11;
            if (p046LIIi.ILil.I11li1(m2599LlIl(i2 + 3, m2601ill(i2 + 1)), p178lLIL.ILil.f31751ILil)) {
                int i3 = this.f2150[m2601ill(iM2597L11 + 6)] - this.f2148L11;
                int iM2598LIll = m2598LIll(i3);
                if (iM2598LIll == 3) {
                    char[] typeName = getTypeName();
                    if (typeName.length == 1) {
                        char c = typeName[0];
                        if (c == 'B') {
                            this.f2158lliiI1 = p18811.ILil.m15568l1IIi1((byte) llI(i3 + 1));
                        } else if (c == 'C') {
                            this.f2158lliiI1 = p18811.I1I.m15559l1IIi1((char) llI(i3 + 1));
                        } else if (c == 'I') {
                            this.f2158lliiI1 = Ll1.m15583l1IIi1(llI(i3 + 1));
                        } else if (c == 'S') {
                            this.f2158lliiI1 = p18811.LlLI1.m15582l1IIi1((short) llI(i3 + 1));
                        } else if (c != 'Z') {
                            this.f2158lliiI1 = iILLL1.f32995IL1Iii;
                        } else {
                            this.f2158lliiI1 = p18811.IL1Iii.m15567l1IIi1(llI(i3 + 1) == 1);
                        }
                    } else {
                        this.f2158lliiI1 = iILLL1.f32995IL1Iii;
                    }
                } else if (iM2598LIll == 4) {
                    this.f2158lliiI1 = p18811.L11I.m15584l1IIi1(m2602LLlI1(i3 + 1));
                } else if (iM2598LIll == 5) {
                    this.f2158lliiI1 = C3759ILl.m15569l1IIi1(m2600L1l(i3 + 1));
                } else if (iM2598LIll == 6) {
                    this.f2158lliiI1 = IiL.m15581l1IIi1(LL1IL(i3 + 1));
                } else if (iM2598LIll == 8) {
                    int i4 = this.f2150[m2601ill(i3 + 1)] - this.f2148L11;
                    this.f2158lliiI1 = llL1ii.m15603l1IIi1(String.valueOf(m2599LlIl(i4 + 3, m2601ill(i4 + 1))));
                }
                z = true;
            }
            iM2597L11 = (int) (((long) iM2597L11) + m2597L11(iM2597L11 + 2) + 6);
        }
        if (z) {
            return;
        }
        this.f2158lliiI1 = iILLL1.f32995IL1Iii;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static LlILli11.lIiI LLL(byte[] r9, int[] r10, int r11, long r12) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LlILli11.lIiI.LLL(byte[], int[], int, long):LlILli11.lIi丨I");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final LlILli11.IL1Iii[] m2604I1L11L(int r18, boolean r19) {
        /*
            r17 = this;
            r0 = r17
            int r1 = r18 + 6
            int r1 = r0.m2601ill(r1)
            r2 = 0
            if (r1 <= 0) goto L60
            int r3 = r18 + 8
            r4 = 0
            r6 = r2
            r5 = r4
            r7 = r5
        L11:
            if (r5 < r1) goto L1f
            if (r6 == 0) goto L60
            int r1 = r6.length
            if (r7 == r1) goto L1e
            LlILli11.IL1Iii[] r1 = new LlILli11.IL1Iii[r7]
            java.lang.System.arraycopy(r6, r4, r1, r4, r7)
            return r1
        L1e:
            return r6
        L1f:
            LlILli11.IL1Iii r8 = new LlILli11.IL1Iii
            byte[] r9 = r0.f2149ill
            int[] r10 = r0.f2150
            int r11 = r0.f2148L11
            int r11 = r11 + r3
            r13 = 0
            r12 = r19
            r8.<init>(r9, r10, r11, r12, r13)
            int r9 = r8.f23184LLL
            int r3 = r3 + r9
            long r9 = r8.f2096lliiI1
            r11 = 0
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 == 0) goto L52
            long r13 = r0.f2159li11
            long r13 = r13 | r9
            r0.f2159li11 = r13
            long r13 = r0.f23212i1
            r15 = 3473408(0x350000, double:1.7160916E-317)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 < 0) goto L5d
            r13 = 70368744177664(0x400000000000, double:3.4766779039175E-310)
            long r9 = r9 & r13
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L52
            goto L5d
        L52:
            if (r6 != 0) goto L58
            int r6 = r1 - r5
            LlILli11.IL1Iii[] r6 = new LlILli11.IL1Iii[r6]
        L58:
            int r9 = r7 + 1
            r6[r7] = r8
            r7 = r9
        L5d:
            int r5 = r5 + 1
            goto L11
        L60:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: LlILli11.lIiI.m2604I1L11L(int, boolean):LlILli11.IL1Iii[]");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public iILLL1 mo2605IIiI() {
        if (this.f2158lliiI1 == null) {
            iIilII1();
        }
        return this.f2158lliiI1;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public llliI[] m2606ILLIi(int i, boolean z) {
        int iM2601ill = m2601ill(i + 6);
        if (iM2601ill <= 0) {
            return null;
        }
        int i2 = i + 8;
        llliI[] llliiArr = new llliI[iM2601ill];
        int i3 = 0;
        while (i3 < iM2601ill) {
            boolean z2 = z;
            llliI lllii = new llliI(this.f2149ill, this.f2150, this.f2148L11 + i2, z2, false);
            i2 += lllii.f2169I1L11L;
            llliiArr[i3] = lllii;
            i3++;
            z = z2;
        }
        return llliiArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    public long ILil() {
        return this.f2159li11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] mo2607IL() {
        int i = this.f2155ILLIi;
        if (i == -1) {
            return null;
        }
        if (this.f2153I1L11L == null) {
            this.f2153I1L11L = m2599LlIl(i + 3, m2601ill(i + 1));
        }
        return this.f2153I1L11L;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int m2608LIl() {
        return this.f2154IIiI;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return new String(getName()).compareTo(new String(((lIiI) obj).getName()));
    }

    public boolean equals(Object obj) {
        if (obj instanceof lIiI) {
            return p046LIIi.ILil.I11li1(getName(), ((lIiI) obj).getName());
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIlLiL
    public int getModifiers() {
        if (this.f2156LlIl == -1) {
            this.f2156LlIl = m2601ill(0);
            i1();
        }
        return this.f2156LlIl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    public char[] getName() {
        if (this.f2157iI1iI == null) {
            int i = this.f2150[m2601ill(2)] - this.f2148L11;
            this.f2157iI1iI = m2599LlIl(i + 3, m2601ill(i + 1));
        }
        return this.f2157iI1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.ILL
    public char[] getTypeName() {
        if (this.f23211LLL == null) {
            int i = this.f2150[m2601ill(4)] - this.f2148L11;
            this.f23211LLL = m2599LlIl(i + 3, m2601ill(i + 1));
        }
        return this.f23211LLL;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(getClass().getName());
        m2609LlLiLL(stringBuffer);
        return stringBuffer.toString();
    }

    public lIiI(byte[] bArr, int[] iArr, int i, long j) {
        super(bArr, iArr, i);
        this.f2156LlIl = -1;
        this.f2155ILLIi = -1;
        this.f23212i1 = j;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m2609LlLiLL(StringBuffer stringBuffer) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int modifiers = getModifiers();
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        if ((1048576 & modifiers) != 0) {
            str = "deprecated ";
        } else {
            str = llI.f2057;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str));
        if ((modifiers & 1) == 1) {
            str2 = "public ";
        } else {
            str2 = llI.f2057;
        }
        sb.append(str2);
        if ((modifiers & 2) == 2) {
            str3 = "private ";
        } else {
            str3 = llI.f2057;
        }
        sb.append(str3);
        if ((modifiers & 4) == 4) {
            str4 = "protected ";
        } else {
            str4 = llI.f2057;
        }
        sb.append(str4);
        if ((modifiers & 8) == 8) {
            str5 = "static ";
        } else {
            str5 = llI.f2057;
        }
        sb.append(str5);
        if ((modifiers & 16) == 16) {
            str6 = "final ";
        } else {
            str6 = llI.f2057;
        }
        sb.append(str6);
        if ((modifiers & 64) == 64) {
            str7 = "volatile ";
        } else {
            str7 = llI.f2057;
        }
        sb.append(str7);
        if ((modifiers & 128) == 128) {
            str8 = "transient ";
        } else {
            str8 = llI.f2057;
        }
        sb.append(str8);
        stringBuffer.append(sb.toString());
        stringBuffer.append(getTypeName());
        stringBuffer.append(' ');
        stringBuffer.append(getName());
        stringBuffer.append(' ');
        stringBuffer.append(mo2605IIiI());
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
    }

    public int hashCode() {
        return p046LIIi.ILil.m1966lIII(getName());
    }

    /* JADX INFO: renamed from: l丨丨i11 */
    public void mo2577li11() {
        getModifiers();
        getName();
        mo2605IIiI();
        getTypeName();
        mo2607IL();
        mo2557IIi();
    }
}
