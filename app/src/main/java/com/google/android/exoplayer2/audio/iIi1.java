package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f25598I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final float f25599I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f25600IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f25601ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f25602ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public short[] f5222ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final float f25603Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final float f5223IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f5224IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f25604Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f25605LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public short[] f5225Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final short[] f5226L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f25606iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f25607iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f5227iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f5228lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f5229lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f5230llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f5231lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public short[] f5232il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f5233lL;

    public static void LlLI1(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m4871L11I() {
        this.f25601ILL = 0;
        this.f5228lIiI = 0;
        this.f25604Lil = 0;
        this.f25605LlLI1 = 0;
        this.f5230llL1ii = 0;
        this.f5229lIlii = 0;
        this.f25606iIi1 = 0;
        this.f25607iIlLiL = 0;
        this.f25598I11li1 = 0;
        this.f5233lL = 0;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m4875llL1ii(int i, int i2) {
        return i != 0 && this.f25606iIi1 != 0 && i2 <= i * 3 && i * 2 > this.f25607iIlLiL * 3;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final short[] m4876lLi1LL(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f25602ILil;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    public final int I11L(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f5229lIlii = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] sArrM4876lLi1LL = m4876lLi1LL(this.f5225Ll1, this.f5228lIiI, i3);
        this.f5225Ll1 = sArrM4876lLi1LL;
        LlLI1(i3, this.f25602ILil, sArrM4876lLi1LL, this.f5228lIiI, sArr, i, sArr, i + i2);
        this.f5228lIiI += i3;
        return i3;
    }

    public final void I11li1(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.f5222ILl;
        int i2 = this.f25602ILil;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.f25604Lil - i) * i2);
        this.f25604Lil -= i;
    }

    public final int I1I(int i) {
        int iMin = Math.min(this.f5224IiL, this.f5229lIlii);
        m4868IL(this.f5232il, i, iMin);
        this.f5229lIlii -= iMin;
        return iMin;
    }

    public final void IL1Iii(float f, int i) {
        int i2;
        int i3;
        if (this.f5228lIiI == i) {
            return;
        }
        int i4 = this.f25600IL1Iii;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 /= 2;
            i4 /= 2;
        }
        Lil(i);
        int i6 = 0;
        while (true) {
            int i7 = this.f25604Lil;
            if (i6 >= i7 - 1) {
                I11li1(i7 - 1);
                return;
            }
            while (true) {
                i2 = this.f25605LlLI1;
                int i8 = (i2 + 1) * i5;
                i3 = this.f5230llL1ii;
                if (i8 <= i3 * i4) {
                    break;
                }
                this.f5225Ll1 = m4876lLi1LL(this.f5225Ll1, this.f5228lIiI, 1);
                int i9 = 0;
                while (true) {
                    int i10 = this.f25602ILil;
                    if (i9 < i10) {
                        this.f5225Ll1[(this.f5228lIiI * i10) + i9] = m4867ILl(this.f5222ILl, (i10 * i6) + i9, i4, i5);
                        i9++;
                    }
                }
                this.f5230llL1ii++;
                this.f5228lIiI++;
            }
            int i11 = i2 + 1;
            this.f25605LlLI1 = i11;
            if (i11 == i4) {
                this.f25605LlLI1 = 0;
                Assertions.checkState(i3 == i5);
                this.f5230llL1ii = 0;
            }
            i6++;
        }
    }

    public int ILL() {
        return this.f5228lIiI * this.f25602ILil * 2;
    }

    public final void ILil(float f) {
        int iI11L;
        int i = this.f25601ILL;
        if (i < this.f5224IiL) {
            return;
        }
        int i2 = 0;
        do {
            if (this.f5229lIlii > 0) {
                iI11L = I1I(i2);
            } else {
                int iM4872iILLL1 = m4872iILLL1(this.f5232il, i2);
                iI11L = ((double) f) > 1.0d ? iM4872iILLL1 + I11L(this.f5232il, i2, f, iM4872iILLL1) : m4873lIiI(this.f5232il, i2, f, iM4872iILLL1);
            }
            i2 += iI11L;
        } while (this.f5224IiL + i2 <= i);
        m4878lL(i2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final short m4867ILl(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f25602ILil];
        int i4 = this.f5230llL1ii * i2;
        int i5 = this.f25605LlLI1;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    public final void Ilil(short[] sArr, int i, int i2) {
        int i3 = this.f5224IiL / i2;
        int i4 = this.f25602ILil;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f5226L11I[i7] = (short) (i8 / i5);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m4868IL(short[] sArr, int i, int i2) {
        short[] sArrM4876lLi1LL = m4876lLi1LL(this.f5225Ll1, this.f5228lIiI, i2);
        this.f5225Ll1 = sArrM4876lLi1LL;
        int i3 = this.f25602ILil;
        System.arraycopy(sArr, i * i3, sArrM4876lLi1LL, this.f5228lIiI * i3, i3 * i2);
        this.f5228lIiI += i2;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m4869IiL(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f25602ILil;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.f25598I11li1 = i6 / i7;
        this.f5233lL = i8 / i5;
        return i7;
    }

    public final void Lil(int i) {
        int i2 = this.f5228lIiI - i;
        short[] sArrM4876lLi1LL = m4876lLi1LL(this.f5222ILl, this.f25604Lil, i2);
        this.f5222ILl = sArrM4876lLi1LL;
        short[] sArr = this.f5225Ll1;
        int i3 = this.f25602ILil;
        System.arraycopy(sArr, i * i3, sArrM4876lLi1LL, this.f25604Lil * i3, i3 * i2);
        this.f5228lIiI = i;
        this.f25604Lil += i2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m4870Ll1() {
        return this.f25601ILL * this.f25602ILil * 2;
    }

    public void iIi1() {
        int i;
        int i2 = this.f25601ILL;
        float f = this.f25599I1I;
        float f2 = this.f5223IL;
        int i3 = this.f5228lIiI + ((int) ((((i2 / (f / f2)) + this.f25604Lil) / (this.f25603Ilil * f2)) + 0.5f));
        this.f5232il = m4876lLi1LL(this.f5232il, i2, (this.f5224IiL * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f5224IiL;
            int i5 = this.f25602ILil;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f5232il[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f25601ILL += i * 2;
        m4874lIlii();
        if (this.f5228lIiI > i3) {
            this.f5228lIiI = i3;
        }
        this.f25601ILL = 0;
        this.f5229lIlii = 0;
        this.f25604Lil = 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m4872iILLL1(short[] sArr, int i) {
        int iM4869IiL;
        int i2 = this.f25600IL1Iii;
        int i3 = i2 > 4000 ? i2 / 4000 : 1;
        if (this.f25602ILil == 1 && i3 == 1) {
            iM4869IiL = m4869IiL(sArr, i, this.f5231lLi1LL, this.f5227iILLL1);
        } else {
            Ilil(sArr, i, i3);
            int iM4869IiL2 = m4869IiL(this.f5226L11I, 0, this.f5231lLi1LL / i3, this.f5227iILLL1 / i3);
            if (i3 != 1) {
                int i4 = iM4869IiL2 * i3;
                int i5 = i3 * 4;
                int i6 = i4 - i5;
                int i7 = i4 + i5;
                int i8 = this.f5231lLi1LL;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.f5227iILLL1;
                if (i7 > i9) {
                    i7 = i9;
                }
                if (this.f25602ILil == 1) {
                    iM4869IiL = m4869IiL(sArr, i, i6, i7);
                } else {
                    Ilil(sArr, i, 1);
                    iM4869IiL = m4869IiL(this.f5226L11I, 0, i6, i7);
                }
            } else {
                iM4869IiL = iM4869IiL2;
            }
        }
        int i10 = m4875llL1ii(this.f25598I11li1, this.f5233lL) ? this.f25606iIi1 : iM4869IiL;
        this.f25607iIlLiL = this.f25598I11li1;
        this.f25606iIi1 = iM4869IiL;
        return i10;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int m4873lIiI(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f5229lIlii = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] sArrM4876lLi1LL = m4876lLi1LL(this.f5225Ll1, this.f5228lIiI, i4);
        this.f5225Ll1 = sArrM4876lLi1LL;
        int i5 = this.f25602ILil;
        System.arraycopy(sArr, i * i5, sArrM4876lLi1LL, this.f5228lIiI * i5, i5 * i2);
        LlLI1(i3, this.f25602ILil, this.f5225Ll1, this.f5228lIiI + i2, sArr, i + i2, sArr, i);
        this.f5228lIiI += i4;
        return i3;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m4874lIlii() {
        int i = this.f5228lIiI;
        float f = this.f25599I1I;
        float f2 = this.f5223IL;
        float f3 = f / f2;
        float f4 = this.f25603Ilil * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            ILil(f3);
        } else {
            m4868IL(this.f5232il, 0, this.f25601ILL);
            this.f25601ILL = 0;
        }
        if (f4 != 1.0f) {
            IL1Iii(f4, i);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m4878lL(int i) {
        int i2 = this.f25601ILL - i;
        short[] sArr = this.f5232il;
        int i3 = this.f25602ILil;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f25601ILL = i2;
    }

    public iIi1(int i, int i2, float f, float f2, int i3) {
        this.f25600IL1Iii = i;
        this.f25602ILil = i2;
        this.f25599I1I = f;
        this.f5223IL = f2;
        this.f25603Ilil = i / i3;
        this.f5231lLi1LL = i / 400;
        int i4 = i / 65;
        this.f5227iILLL1 = i4;
        int i5 = i4 * 2;
        this.f5224IiL = i5;
        this.f5226L11I = new short[i5];
        this.f5232il = new short[i5 * i2];
        this.f5225Ll1 = new short[i5 * i2];
        this.f5222ILl = new short[i5 * i2];
    }

    public void iIlLiL(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.f25602ILil;
        int i2 = iRemaining / i;
        short[] sArrM4876lLi1LL = m4876lLi1LL(this.f5232il, this.f25601ILL, i2);
        this.f5232il = sArrM4876lLi1LL;
        shortBuffer.get(sArrM4876lLi1LL, this.f25601ILL * this.f25602ILil, ((i * i2) * 2) / 2);
        this.f25601ILL += i2;
        m4874lIlii();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m4877il(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f25602ILil, this.f5228lIiI);
        shortBuffer.put(this.f5225Ll1, 0, this.f25602ILil * iMin);
        int i = this.f5228lIiI - iMin;
        this.f5228lIiI = i;
        short[] sArr = this.f5225Ll1;
        int i2 = this.f25602ILil;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }
}
