package lI;

import II1.I1I;
import IIllLll1.IL1Iii;
import IIllLll1.ILil;

/* JADX INFO: renamed from: lI.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int[] f31021IL1Iii = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void ILil(ILil iLil, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    iLil.m256L11I(i5, i4);
                    iLil.m256L11I(i5, i6);
                    iLil.m256L11I(i4, i5);
                    iLil.m256L11I(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        iLil.m256L11I(i7, i7);
        int i8 = i7 + 1;
        iLil.m256L11I(i8, i7);
        iLil.m256L11I(i7, i8);
        int i9 = i + i2;
        iLil.m256L11I(i9, i7);
        iLil.m256L11I(i9, i8);
        iLil.m256L11I(i9, i9 - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL m12850IL(byte[] bArr, int i, int i2) {
        int i3;
        IL1Iii iL1IiiM12851IiL;
        int i4;
        boolean z;
        int iAbs;
        int iM12852L11I;
        int i5;
        int i6;
        int i7 = 3;
        int i8 = 2;
        IL1Iii IL1Iii2 = new IiL(bArr).IL1Iii();
        int iM251L11I = ((IL1Iii2.m251L11I() * i) / 100) + 11;
        int iM251L11I2 = IL1Iii2.m251L11I() + iM251L11I;
        int i9 = 0;
        int i10 = 1;
        if (i2 == 0) {
            IL1Iii iL1IiiM12851IiL2 = null;
            int i11 = 0;
            int i12 = 0;
            while (i11 <= 32) {
                boolean z2 = i11 <= i7 ? i10 : i9;
                int i13 = z2 != 0 ? i11 + 1 : i11;
                int iM12852L11I2 = m12852L11I(i13, z2);
                if (iM251L11I2 <= iM12852L11I2) {
                    if (iL1IiiM12851IiL2 == null || i12 != f31021IL1Iii[i13]) {
                        int i14 = f31021IL1Iii[i13];
                        i12 = i14;
                        iL1IiiM12851IiL2 = m12851IiL(IL1Iii2, i14);
                    }
                    int i15 = iM12852L11I2 - (iM12852L11I2 % i12);
                    i3 = i7;
                    if ((z2 == 0 || iL1IiiM12851IiL2.m251L11I() <= (i12 << 6)) && iL1IiiM12851IiL2.m251L11I() + iM251L11I <= i15) {
                        iL1IiiM12851IiL = iL1IiiM12851IiL2;
                        i4 = i12;
                        z = z2;
                        iAbs = i13;
                        iM12852L11I = iM12852L11I2;
                    }
                } else {
                    i3 = i7;
                }
                i11++;
                i7 = i3;
                i8 = i8;
                i10 = i10;
                i9 = 0;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        boolean z3 = i2 < 0;
        iAbs = Math.abs(i2);
        if (iAbs > (z3 ? 4 : 32)) {
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
        }
        iM12852L11I = m12852L11I(iAbs, z3);
        i4 = f31021IL1Iii[iAbs];
        int i16 = iM12852L11I - (iM12852L11I % i4);
        iL1IiiM12851IiL = m12851IiL(IL1Iii2, i4);
        if (iL1IiiM12851IiL.m251L11I() + iM251L11I > i16) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z3 && iL1IiiM12851IiL.m251L11I() > (i4 << 6)) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        z = z3;
        IL1Iii iL1IiiIlil = Ilil(iL1IiiM12851IiL, iM12852L11I, i4);
        int iM251L11I3 = iL1IiiM12851IiL.m251L11I() / i4;
        IL1Iii iL1IiiM12854lLi1LL = m12854lLi1LL(z, iAbs, iM251L11I3);
        int i17 = (z ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i17];
        if (z) {
            for (int i18 = i9; i18 < i17; i18 += i10) {
                iArr[i18] = i18;
            }
            i5 = i17;
        } else {
            int i19 = i17 / 2;
            i5 = i17 + 1 + (((i19 - 1) / 15) * i8);
            int i20 = i5 / 2;
            for (int i21 = i9; i21 < i19; i21 += i10) {
                iArr[(i19 - i21) - i10] = (i20 - r14) - 1;
                iArr[i19 + i21] = (i21 / 15) + i21 + i20 + i10;
            }
        }
        ILil iLil = new ILil(i5);
        int i22 = i9;
        int i23 = i22;
        while (i22 < iAbs) {
            int i24 = ((iAbs - i22) << i8) + (z ? 9 : 12);
            int i25 = i9;
            while (i25 < i24) {
                int i26 = i25 << 1;
                while (i9 < i8) {
                    int i27 = i8;
                    if (iL1IiiIlil.m253lLi1LL(i23 + i26 + i9)) {
                        int i28 = i22 << 1;
                        i6 = i10;
                        iLil.m256L11I(iArr[i28 + i9], iArr[i28 + i25]);
                    } else {
                        i6 = i10;
                    }
                    if (iL1IiiIlil.m253lLi1LL((i24 << 1) + i23 + i26 + i9)) {
                        int i29 = i22 << 1;
                        iLil.m256L11I(iArr[i29 + i25], iArr[((i17 - 1) - i29) - i9]);
                    }
                    if (iL1IiiIlil.m253lLi1LL((i24 << 2) + i23 + i26 + i9)) {
                        int i30 = (i17 - 1) - (i22 << 1);
                        iLil.m256L11I(iArr[i30 - i9], iArr[i30 - i25]);
                    }
                    if (iL1IiiIlil.m253lLi1LL((i24 * 6) + i23 + i26 + i9)) {
                        int i31 = i22 << 1;
                        iLil.m256L11I(iArr[((i17 - 1) - i31) - i25], iArr[i31 + i9]);
                    }
                    i9++;
                    i8 = i27;
                    i10 = i6;
                }
                i25++;
                i9 = 0;
            }
            i23 += i24 << 3;
            i22++;
            i8 = i8;
            i9 = 0;
        }
        I1I(iLil, z, i5, iL1IiiM12854lLi1LL);
        if (z) {
            ILil(iLil, i5 / 2, 5);
        } else {
            int i32 = i5 / 2;
            ILil(iLil, i32, 7);
            int i33 = 0;
            int i34 = 0;
            while (i34 < (i17 / 2) - 1) {
                for (int i35 = i32 & 1; i35 < i5; i35 += 2) {
                    int i36 = i32 - i33;
                    iLil.m256L11I(i36, i35);
                    int i37 = i32 + i33;
                    iLil.m256L11I(i37, i35);
                    iLil.m256L11I(i35, i36);
                    iLil.m256L11I(i35, i37);
                }
                i34 += 15;
                i33 += 16;
            }
        }
        IL il2 = new IL();
        il2.I1I(z);
        il2.m12847lLi1LL(i5);
        il2.m12846IL(iAbs);
        il2.ILil(iM251L11I3);
        il2.Ilil(iLil);
        return il2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static II1.IL1Iii m12853iILLL1(int i) {
        if (i == 4) {
            return II1.IL1Iii.f21189ILL;
        }
        if (i == 6) {
            return II1.IL1Iii.f153il;
        }
        if (i == 8) {
            return II1.IL1Iii.f148ILl;
        }
        if (i == 10) {
            return II1.IL1Iii.f151L11I;
        }
        if (i == 12) {
            return II1.IL1Iii.f149IiL;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i)));
    }

    public static void I1I(ILil iLil, boolean z, int i, IL1Iii iL1Iii) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (iL1Iii.m253lLi1LL(i3)) {
                    iLil.m256L11I(i4, i2 - 5);
                }
                if (iL1Iii.m253lLi1LL(i3 + 7)) {
                    iLil.m256L11I(i2 + 5, i4);
                }
                if (iL1Iii.m253lLi1LL(20 - i3)) {
                    iLil.m256L11I(i4, i2 + 5);
                }
                if (iL1Iii.m253lLi1LL(27 - i3)) {
                    iLil.m256L11I(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (iL1Iii.m253lLi1LL(i3)) {
                iLil.m256L11I(i5, i2 - 7);
            }
            if (iL1Iii.m253lLi1LL(i3 + 10)) {
                iLil.m256L11I(i2 + 7, i5);
            }
            if (iL1Iii.m253lLi1LL(29 - i3)) {
                iLil.m256L11I(i5, i2 + 7);
            }
            if (iL1Iii.m253lLi1LL(39 - i3)) {
                iLil.m256L11I(i2 - 7, i5);
            }
            i3++;
        }
    }

    public static int[] IL1Iii(IL1Iii iL1Iii, int i, int i2) {
        int[] iArr = new int[i2];
        int iM251L11I = iL1Iii.m251L11I() / i;
        for (int i3 = 0; i3 < iM251L11I; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= iL1Iii.m253lLi1LL((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static IL1Iii m12851IiL(IL1Iii iL1Iii, int i) {
        IL1Iii iL1Iii2 = new IL1Iii();
        int iM251L11I = iL1Iii.m251L11I();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < iM251L11I) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= iM251L11I || iL1Iii.m253lLi1LL(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                iL1Iii2.I1I(i7, i);
            } else if (i7 == 0) {
                iL1Iii2.I1I(i4 | 1, i);
            } else {
                iL1Iii2.I1I(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return iL1Iii2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m12852L11I(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL1Iii m12854lLi1LL(boolean z, int i, int i2) {
        IL1Iii iL1Iii = new IL1Iii();
        if (z) {
            iL1Iii.I1I(i - 1, 2);
            iL1Iii.I1I(i2 - 1, 6);
            return Ilil(iL1Iii, 28, 4);
        }
        iL1Iii.I1I(i - 1, 5);
        iL1Iii.I1I(i2 - 1, 11);
        return Ilil(iL1Iii, 40, 4);
    }

    public static IL1Iii Ilil(IL1Iii iL1Iii, int i, int i2) {
        int iM251L11I = iL1Iii.m251L11I() / i2;
        I1I i1i = new I1I(m12853iILLL1(i2));
        int i3 = i / i2;
        int[] iArrIL1Iii = IL1Iii(iL1Iii, i2, i3);
        i1i.ILil(iArrIL1Iii, i3 - iM251L11I);
        IL1Iii iL1Iii2 = new IL1Iii();
        iL1Iii2.I1I(0, i % i2);
        for (int i4 : iArrIL1Iii) {
            iL1Iii2.I1I(i4, i2);
        }
        return iL1Iii2;
    }
}
