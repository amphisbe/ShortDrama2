package LlILli11;

import java.util.Arrays;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class llliI extends L11I implements org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f2169I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f2170IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f23218LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL1Iii f2171LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int[] f2172iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f2173lliiI1;

    public llliI(byte[] bArr, int[] iArr, int i) {
        super(bArr, iArr, i);
        this.f2170IIiI = 0;
        this.f2169I1L11L = 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    public int ILL() {
        return this.f2173lliiI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int mo2623ILl() {
        return this.f2173lliiI1;
    }

    @Override // LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        this.f2171LlIl.mo2557IIi();
        super.mo2557IIi();
    }

    public void LLL() {
        this.f2171LlIl.m2560ILLIi();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    public int LlLI1() {
        return this.f2173lliiI1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        llliI lllii = (llliI) obj;
        if (this.f2170IIiI == lllii.f2170IIiI && this.f2173lliiI1 == lllii.f2173lliiI1 && this.f23218LLL == lllii.f23218LLL && Arrays.equals(this.f2172iI1iI, lllii.f2172iI1iI)) {
            return this.f2171LlIl.equals(lllii.f2171LlIl);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    public L11I getAnnotation() {
        return this.f2171LlIl;
    }

    public int hashCode() {
        int i = ((((this.f2170IIiI + 31) * 31) + this.f2173lliiI1) * 31) + this.f23218LLL;
        int[] iArr = this.f2172iI1iI;
        if (iArr == null) {
            return i;
        }
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            i = (i * 31) + this.f2172iI1iI[i2];
        }
        return i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int mo2624iILLL1() {
        return this.f23218LLL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int mo2625lIII() {
        return this.f2170IIiI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int[] mo2626lIlii() {
        return this.f2172iI1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int mo26271() {
        return this.f2173lliiI1;
    }

    public String toString() {
        return lLi1LL.ILil(this);
    }

    public llliI(byte[] bArr, int[] iArr, int i, boolean z, boolean z2) {
        this(bArr, iArr, i);
        int i2 = 0;
        this.f2169I1L11L = 0;
        int iM2598LIll = m2598LIll(0);
        this.f2170IIiI = iM2598LIll;
        if (iM2598LIll != 0 && iM2598LIll != 1) {
            switch (iM2598LIll) {
                case 16:
                    this.f2173lliiI1 = m2601ill(1);
                    this.f2169I1L11L += 3;
                    break;
                case 17:
                case 18:
                    this.f2173lliiI1 = m2598LIll(1);
                    this.f23218LLL = m2598LIll(2);
                    this.f2169I1L11L += 3;
                    break;
                case 19:
                case 20:
                case 21:
                    this.f2169I1L11L++;
                    break;
                case 22:
                    this.f2173lliiI1 = m2598LIll(1);
                    this.f2169I1L11L += 2;
                    break;
                case 23:
                    this.f2173lliiI1 = m2601ill(1);
                    this.f2169I1L11L += 3;
                    break;
                default:
                    throw new IllegalStateException("Target type not handled " + this.f2170IIiI);
            }
        } else {
            this.f2173lliiI1 = m2598LIll(1);
            this.f2169I1L11L += 2;
        }
        int iM2598LIll2 = m2598LIll(this.f2169I1L11L);
        this.f2169I1L11L++;
        if (iM2598LIll2 == 0) {
            this.f2172iI1iI = org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1.f18335LLlI1;
        } else {
            this.f2172iI1iI = new int[iM2598LIll2 * 2];
            int i3 = 0;
            while (i2 < iM2598LIll2) {
                byte[] bArr2 = bArr;
                boolean z3 = z;
                boolean z4 = z2;
                int[] iArr2 = this.f2172iI1iI;
                int i4 = i3 + 1;
                int i5 = this.f2169I1L11L;
                this.f2169I1L11L = i5 + 1;
                iArr2[i3] = m2598LIll(i5);
                int[] iArr3 = this.f2172iI1iI;
                i3 += 2;
                int i6 = this.f2169I1L11L;
                this.f2169I1L11L = i6 + 1;
                iArr3[i4] = m2598LIll(i6);
                i2++;
                bArr = bArr2;
                z = z3;
                z2 = z4;
            }
        }
        IL1Iii iL1Iii = new IL1Iii(bArr, this.f2150, this.f2148L11 + this.f2169I1L11L, z, z2);
        this.f2171LlIl = iL1Iii;
        this.f2169I1L11L += iL1Iii.f23184LLL;
    }
}
