package com.google.common.math;

import java.math.RoundingMode;
import p016IiL.LlLI1;
import p280LllL.L11I;

/* JADX INFO: renamed from: com.google.common.math.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final byte[] f26644IL1Iii = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[] f26645ILil = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[] f26643I1I = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int[] f7122IL = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static int[] f26646Ilil = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    public static boolean I1I(int i) {
        return (i > 0) & ((i & (i + (-1))) == 0);
    }

    public static int IL1Iii(int i, int i2) {
        long j = ((long) i) + ((long) i2);
        int i3 = (int) j;
        IiL.ILil(j == ((long) i3), "checkedAdd", i, i2);
        return i3;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m6337IL(int i, int i2) {
        return (~(~(i - i2))) >>> 31;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m6338IiL(int i, int i2) {
        return L11I.Lil(((long) i) * ((long) i2));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m6339iILLL1(int i, int i2) {
        return L11I.Lil(((long) i) + ((long) i2));
    }

    /* JADX INFO: renamed from: com.google.common.math.I丨L$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f26647IL1Iii;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f26647IL1Iii = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26647IL1Iii[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26647IL1Iii[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26647IL1Iii[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26647IL1Iii[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26647IL1Iii[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26647IL1Iii[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26647IL1Iii[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static int Ilil(int i, RoundingMode roundingMode) {
        IiL.m6343lLi1LL("x", i);
        switch (IL1Iii.f26647IL1Iii[roundingMode.ordinal()]) {
            case 1:
                IiL.m6342iILLL1(I1I(i));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + m6337IL((-1257966797) >>> iNumberOfLeadingZeros, i);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m6340lLi1LL(int i, int i2) {
        if (i2 > 0) {
            int i3 = i % i2;
            return i3 >= 0 ? i3 : i3 + i2;
        }
        throw new ArithmeticException("Modulus " + i2 + " must be > 0");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int ILil(int i, int i2, RoundingMode roundingMode) {
        boolean z;
        LlLI1.m416llL1ii(roundingMode);
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 == 0) {
                return i3;
            }
            boolean z2 = true;
            int i5 = ((i ^ i2) >> 31) | 1;
            switch (IL1Iii.f26647IL1Iii[roundingMode.ordinal()]) {
                case 1:
                    if (i4 != 0) {
                        z2 = false;
                    }
                    IiL.m6342iILLL1(z2);
                    return i3;
                case 2:
                    return i3;
                case 3:
                    if (i5 >= 0) {
                        return i3;
                    }
                    return i3 + i5;
                case 4:
                    return i3 + i5;
                case 5:
                    if (i5 <= 0) {
                        return i3;
                    }
                    return i3 + i5;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i4);
                    int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                    if (iAbs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ((i3 & 1) == 0) {
                                z2 = false;
                            }
                            if (!(z & z2)) {
                                return i3;
                            }
                        }
                    } else if (iAbs2 <= 0) {
                        return i3;
                    }
                    return i3 + i5;
                default:
                    throw new AssertionError();
            }
        }
        throw new ArithmeticException("/ by zero");
    }
}
