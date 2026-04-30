package LlILli11;

import LlIII.llI;
import java.util.Arrays;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lLi1LL;
import p18811.C3759ILl;
import p18811.Ll1;
import p18811.iILLL1;
import p18811.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL1Iii extends L11I implements L11I {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static Object[] f2092I1L11L = new Object[0];

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public volatile C1297il[] f2093IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f23184LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public char[] f2094LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public RuntimeException f2095iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public long f2096lliiI1;

    public IL1Iii(byte[] bArr, int[] iArr, int i) {
        super(bArr, iArr, i);
        this.f2096lliiI1 = 0L;
        this.f23184LLL = 0;
    }

    public final void LLL() {
        char[] cArrM2599LlIl;
        int i;
        int i2 = 0;
        this.f23184LLL = 0;
        int i3 = this.f2150[m2601ill(0)] - this.f2148L11;
        this.f2094LlIl = m2599LlIl(i3 + 3, m2601ill(i3 + 1));
        int iM2601ill = m2601ill(2);
        this.f23184LLL += 4;
        C1297il[] c1297ilArr = iM2601ill == 0 ? C1297il.f23219I1I : new C1297il[iM2601ill];
        while (i2 < iM2601ill) {
            try {
                int i4 = this.f2150[m2601ill(this.f23184LLL)] - this.f2148L11;
                cArrM2599LlIl = m2599LlIl(i4 + 3, m2601ill(i4 + 1));
                this.f23184LLL += 2;
                i = i2 + 1;
            } catch (RuntimeException e) {
                e = e;
            }
            try {
                c1297ilArr[i2] = new C1297il(cArrM2599LlIl, m2559I1L11L());
                i2 = i;
            } catch (RuntimeException e2) {
                e = e2;
                i2 = i;
                m2561LIl(c1297ilArr);
                StringBuilder sb = new StringBuilder(e.getMessage());
                sb.append(" while decoding pair #");
                sb.append(i2);
                sb.append(" of annotation @");
                sb.append(this.f2094LlIl);
                sb.append(", bytes at structOffset ");
                sb.append(this.f2148L11);
                sb.append(":");
                for (int i5 = this.f2148L11; i5 <= this.f2148L11 + this.f23184LLL && i5 < this.f2149ill.length; i5++) {
                    sb.append(' ');
                    sb.append(Integer.toHexString(this.f2149ill[i5] & 255));
                }
                throw new IllegalStateException(sb.toString(), e);
            }
        }
        this.f2093IIiI = c1297ilArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IL1Iii iL1Iii = (IL1Iii) obj;
        return Arrays.equals(this.f2093IIiI, iL1Iii.f2093IIiI) && Arrays.equals(this.f2094LlIl, iL1Iii.f2094LlIl);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
    public /* synthetic */ boolean iIlLiL() {
        return IiL.ILil(this);
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public synchronized void m2564li11() {
        if (this.f2093IIiI == null) {
            LLL();
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Object m2559I1L11L() {
        int iM2598LIll = m2598LIll(this.f23184LLL);
        int i = this.f23184LLL + 1;
        this.f23184LLL = i;
        if (iM2598LIll == 64) {
            IL1Iii iL1Iii = new IL1Iii(this.f2149ill, this.f2150, i + this.f2148L11, false, true);
            this.f23184LLL += iL1Iii.f23184LLL;
            return iL1Iii;
        }
        if (iM2598LIll == 70) {
            iILLL1 iilll1M15584l1IIi1 = p18811.L11I.m15584l1IIi1(m2602LLlI1((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
            this.f23184LLL += 2;
            return iilll1M15584l1IIi1;
        }
        if (iM2598LIll == 83) {
            iILLL1 iilll1M15582l1IIi1 = p18811.LlLI1.m15582l1IIi1((short) llI((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
            this.f23184LLL += 2;
            return iilll1M15582l1IIi1;
        }
        if (iM2598LIll == 99) {
            int i2 = this.f2150[m2601ill(i)] - this.f2148L11;
            lLi1LL lli1ll = new lLi1LL(m2599LlIl(i2 + 3, m2601ill(i2 + 1)));
            this.f23184LLL += 2;
            return lli1ll;
        }
        if (iM2598LIll == 101) {
            int i3 = this.f2150[m2601ill(i)] - this.f2148L11;
            char[] cArrM2599LlIl = m2599LlIl(i3 + 3, m2601ill(i3 + 1));
            int i4 = this.f23184LLL + 2;
            this.f23184LLL = i4;
            int i5 = this.f2150[m2601ill(i4)] - this.f2148L11;
            char[] cArrM2599LlIl2 = m2599LlIl(i5 + 3, m2601ill(i5 + 1));
            this.f23184LLL += 2;
            return new org.greenrobot.eclipse.jdt.internal.compiler.env.iILLL1(cArrM2599LlIl, cArrM2599LlIl2);
        }
        if (iM2598LIll == 115) {
            int i6 = this.f2150[m2601ill(i)] - this.f2148L11;
            iILLL1 iilll1M15603l1IIi1 = llL1ii.m15603l1IIi1(String.valueOf(m2599LlIl(i6 + 3, m2601ill(i6 + 1))));
            this.f23184LLL += 2;
            return iilll1M15603l1IIi1;
        }
        if (iM2598LIll == 73) {
            iILLL1 iilll1M15583l1IIi1 = Ll1.m15583l1IIi1(llI((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
            this.f23184LLL += 2;
            return iilll1M15583l1IIi1;
        }
        if (iM2598LIll == 74) {
            iILLL1 iilll1M15569l1IIi1 = C3759ILl.m15569l1IIi1(m2600L1l((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
            this.f23184LLL += 2;
            return iilll1M15569l1IIi1;
        }
        if (iM2598LIll == 90) {
            iILLL1 iilll1M15567l1IIi1 = p18811.IL1Iii.m15567l1IIi1(llI((this.f2150[m2601ill(i)] - this.f2148L11) + 1) == 1);
            this.f23184LLL += 2;
            return iilll1M15567l1IIi1;
        }
        if (iM2598LIll == 91) {
            int iM2601ill = m2601ill(i);
            this.f23184LLL += 2;
            if (iM2601ill == 0) {
                return f2092I1L11L;
            }
            Object[] objArr = new Object[iM2601ill];
            for (int i7 = 0; i7 < iM2601ill; i7++) {
                objArr[i7] = m2559I1L11L();
            }
            return objArr;
        }
        switch (iM2598LIll) {
            case 66:
                iILLL1 iilll1M15568l1IIi1 = p18811.ILil.m15568l1IIi1((byte) llI((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
                this.f23184LLL += 2;
                return iilll1M15568l1IIi1;
            case 67:
                iILLL1 iilll1M15559l1IIi1 = p18811.I1I.m15559l1IIi1((char) llI((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
                this.f23184LLL += 2;
                return iilll1M15559l1IIi1;
            case 68:
                iILLL1 iilll1M15581l1IIi1 = p18811.IiL.m15581l1IIi1(LL1IL((this.f2150[m2601ill(i)] - this.f2148L11) + 1));
                this.f23184LLL += 2;
                return iilll1M15581l1IIi1;
            default:
                throw new IllegalStateException("Unrecognized tag " + (iM2598LIll == 0 ? "0x00" : String.valueOf((char) iM2598LIll) + " (" + Integer.toHexString(iM2598LIll & 255) + ')'));
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m2560ILLIi() {
        if (this.f2093IIiI == null) {
            LLL();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
    /* JADX INFO: renamed from: I丨iL */
    public InterfaceC3739il[] mo2555IiL() {
        if (this.f2093IIiI == null) {
            m2564li11();
        }
        return this.f2093IIiI;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m2561LIl(C1297il[] c1297ilArr) {
        if (c1297ilArr == null) {
            this.f2093IIiI = C1297il.f23219I1I;
            return;
        }
        C1297il[] c1297ilArr2 = new C1297il[c1297ilArr.length];
        int i = 0;
        for (C1297il c1297il : c1297ilArr) {
            if (c1297il != null) {
                c1297ilArr2[i] = c1297il;
                i++;
            }
        }
        if (i < c1297ilArr.length) {
            this.f2093IIiI = (C1297il[]) Arrays.copyOf(c1297ilArr2, i);
        } else {
            this.f2093IIiI = c1297ilArr2;
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final int m2562LlLiLL(int i, boolean z, boolean z2) {
        int i2 = this.f2150[m2601ill(i)] - this.f2148L11;
        char[] cArrM2599LlIl = m2599LlIl(i2 + 3, m2601ill(i2 + 1));
        if (z2) {
            this.f2094LlIl = cArrM2599LlIl;
        }
        int iM2601ill = m2601ill(i + 2);
        int iM2563iILilI = i + 4;
        if (z && z2) {
            int length = cArrM2599LlIl.length;
            if (length != 22) {
                if (length != 23) {
                    if (length != 29) {
                        if (length != 52) {
                            if (length == 32) {
                                if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f31858iiilI)) {
                                    return iIilII1(i + 6);
                                }
                                if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f31793II)) {
                                    this.f2096lliiI1 |= 281474976710656L;
                                    return iM2563iILilI;
                                }
                            } else if (length == 33 && p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f31797IIllLll1)) {
                                this.f2096lliiI1 |= 140737488355328L;
                                return iM2563iILilI;
                            }
                        } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f176611ILLL1)) {
                            this.f2096lliiI1 |= 4503599627370496L;
                            return iM2563iILilI;
                        }
                    } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f17669L1)) {
                        return i1(i + 6);
                    }
                } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f17684lI)) {
                    this.f2096lliiI1 |= 2251799813685248L;
                    return iM2563iILilI;
                }
            } else if (p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f176961l1)) {
                this.f2096lliiI1 |= 70368744177664L;
            }
        }
        for (int i3 = 0; i3 < iM2601ill; i3++) {
            iM2563iILilI = m2563iILilI(iM2563iILilI + 2);
        }
        return iM2563iILilI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo2556Ll1() {
        return (this.f2096lliiI1 & 4611756387171565568L) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
    public char[] getTypeName() {
        return this.f2094LlIl;
    }

    public int hashCode() {
        return ((llI.m2517llL1ii(this.f2093IIiI) + 31) * 31) + p046LIIi.ILil.m1966lIII(this.f2094LlIl);
    }

    public final int i1(int i) {
        int iM2598LIll = m2598LIll(i);
        int i2 = i + 1;
        if (iM2598LIll != 64) {
            if (iM2598LIll != 70 && iM2598LIll != 83 && iM2598LIll != 99) {
                if (iM2598LIll != 101) {
                    if (iM2598LIll != 115 && iM2598LIll != 73 && iM2598LIll != 74 && iM2598LIll != 90) {
                        if (iM2598LIll != 91) {
                            switch (iM2598LIll) {
                                case 66:
                                case 67:
                                case 68:
                                    break;
                                default:
                                    throw new IllegalStateException();
                            }
                        } else {
                            int iM2601ill = m2601ill(i2);
                            int iI1 = i + 3;
                            if (iM2601ill == 0) {
                                this.f2096lliiI1 |= 34359738368L;
                                return iI1;
                            }
                            for (int i3 = 0; i3 < iM2601ill; i3++) {
                                iI1 = i1(iI1);
                            }
                            return iI1;
                        }
                    }
                } else {
                    int i4 = this.f2150[m2601ill(i2)] - this.f2148L11;
                    char[] cArrM2599LlIl = m2599LlIl(i4 + 3, m2601ill(i4 + 1));
                    int i5 = i + 3;
                    if (cArrM2599LlIl.length == 34 && p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f31794II1)) {
                        int i6 = this.f2150[m2601ill(i5)] - this.f2148L11;
                        this.f2096lliiI1 |= Annotation.m14486IlILil(m2599LlIl(i6 + 3, m2601ill(i6 + 1)));
                    }
                    return i + 5;
                }
            }
            return i + 3;
        }
        return m2562LlLiLL(i2, false, false);
    }

    public final int iIilII1(int i) {
        int iM2598LIll = m2598LIll(i);
        int i2 = i + 1;
        if (iM2598LIll != 64) {
            if (iM2598LIll != 70 && iM2598LIll != 83 && iM2598LIll != 99) {
                if (iM2598LIll != 101) {
                    if (iM2598LIll != 115 && iM2598LIll != 73 && iM2598LIll != 74 && iM2598LIll != 90) {
                        if (iM2598LIll != 91) {
                            switch (iM2598LIll) {
                                case 66:
                                case 67:
                                case 68:
                                    break;
                                default:
                                    throw new IllegalStateException();
                            }
                        } else {
                            int iM2601ill = m2601ill(i2);
                            int iM2563iILilI = i + 3;
                            for (int i3 = 0; i3 < iM2601ill; i3++) {
                                iM2563iILilI = m2563iILilI(iM2563iILilI);
                            }
                            return iM2563iILilI;
                        }
                    }
                } else {
                    int i4 = this.f2150[m2601ill(i2)] - this.f2148L11;
                    char[] cArrM2599LlIl = m2599LlIl(i4 + 3, m2601ill(i4 + 1));
                    int i5 = i + 3;
                    if (cArrM2599LlIl.length == 38 && p046LIIi.ILil.I11li1(cArrM2599LlIl, p178lLIL.L11I.f31881ll1i)) {
                        int i6 = this.f2150[m2601ill(i5)] - this.f2148L11;
                        this.f2096lliiI1 |= Annotation.m14493IiL(m2599LlIl(i6 + 3, m2601ill(i6 + 1)));
                    }
                    return i + 5;
                }
            }
            return i + 3;
        }
        return m2562LlLiLL(i2, false, false);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final int m2563iILilI(int i) {
        int iM2598LIll = m2598LIll(i);
        int i2 = i + 1;
        if (iM2598LIll != 64) {
            if (iM2598LIll != 70 && iM2598LIll != 83 && iM2598LIll != 99) {
                if (iM2598LIll != 101) {
                    if (iM2598LIll != 115 && iM2598LIll != 73 && iM2598LIll != 74) {
                        if (iM2598LIll != 90) {
                            if (iM2598LIll != 91) {
                                switch (iM2598LIll) {
                                    case 66:
                                    case 67:
                                    case 68:
                                        break;
                                    default:
                                        throw new IllegalStateException();
                                }
                            } else {
                                int iM2601ill = m2601ill(i2);
                                int iM2563iILilI = i + 3;
                                for (int i3 = 0; i3 < iM2601ill; i3++) {
                                    iM2563iILilI = m2563iILilI(iM2563iILilI);
                                }
                                return iM2563iILilI;
                            }
                        } else {
                            if ((this.f2096lliiI1 & 70368744177664L) != 0 && llI((this.f2150[m2601ill(i2)] - this.f2148L11) + 1) == 1) {
                                this.f2096lliiI1 |= 4611686018427387904L;
                            }
                            return i + 3;
                        }
                    }
                } else {
                    return i + 5;
                }
            }
            return i + 3;
        }
        return m2562LlLiLL(i2, false, false);
    }

    public String toString() {
        return lLi1LL.IL1Iii(this);
    }

    public IL1Iii(byte[] bArr, int[] iArr, int i, boolean z, boolean z2) {
        this(bArr, iArr, i);
        if (z2) {
            LLL();
        } else {
            this.f23184LLL = m2562LlLiLL(0, z, true);
        }
    }
}
