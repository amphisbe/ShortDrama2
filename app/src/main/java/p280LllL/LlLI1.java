package p280LllL;

import java.math.BigInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class LlLI1 {

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final long[] f34089IL1Iii = new long[37];

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final int[] f34090ILil = new int[37];

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final int[] f34088I1I = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i = 2; i <= 36; i++) {
                long j = i;
                f34089IL1Iii[i] = LlLI1.ILil(-1L, j);
                f34090ILil[i] = (int) LlLI1.Ilil(-1L, j);
                f34088I1I[i] = bigInteger.toString(i).length() - 1;
            }
        }

        public static boolean IL1Iii(long j, int i, int i2) {
            if (j < 0) {
                return true;
            }
            long j2 = f34089IL1Iii[i2];
            if (j < j2) {
                return false;
            }
            return j > j2 || i > f34090ILil[i2];
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m17180iILLL1(long j, int i) {
        p016IiL.LlLI1.m410IiL(i >= 2 && i <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i);
        if (j == 0) {
            return "0";
        }
        if (j > 0) {
            return Long.toString(j, i);
        }
        int i2 = 64;
        char[] cArr = new char[64];
        int i3 = i - 1;
        if ((i & i3) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i2--;
                cArr[i2] = Character.forDigit(((int) j) & i3, i);
                j >>>= iNumberOfTrailingZeros;
            } while (j != 0);
        } else {
            long jILil = (i & 1) == 0 ? (j >>> 1) / ((long) (i >>> 1)) : ILil(j, i);
            long j2 = i;
            int i4 = 63;
            cArr[63] = Character.forDigit((int) (j - (jILil * j2)), i);
            while (jILil > 0) {
                i4--;
                cArr[i4] = Character.forDigit((int) (jILil % j2), i);
                jILil /= j2;
            }
            i2 = i4;
        }
        return new String(cArr, i2, 64 - i2);
    }

    public static long I1I(long j) {
        return j ^ Long.MIN_VALUE;
    }

    public static long ILil(long j, long j2) {
        if (j2 < 0) {
            return IL1Iii(j, j2) < 0 ? 0L : 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        long j3 = ((j >>> 1) / j2) << 1;
        return j3 + ((long) (IL1Iii(j - (j3 * j2), j2) < 0 ? 0 : 1));
    }

    public static long Ilil(long j, long j2) {
        if (j2 < 0) {
            return IL1Iii(j, j2) < 0 ? j : j - j2;
        }
        if (j >= 0) {
            return j % j2;
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (IL1Iii(j3, j2) < 0) {
            j2 = 0;
        }
        return j3 - j2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m17181lLi1LL(long j) {
        return m17180iILLL1(j, 10);
    }

    public static int IL1Iii(long j, long j2) {
        return ILL.ILil(I1I(j), I1I(j2));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long m17179IL(String str, int i) {
        p016IiL.LlLI1.m416llL1ii(str);
        if (str.length() != 0) {
            if (i >= 2 && i <= 36) {
                int i2 = IL1Iii.f34088I1I[i] - 1;
                long j = 0;
                for (int i3 = 0; i3 < str.length(); i3++) {
                    int iDigit = Character.digit(str.charAt(i3), i);
                    if (iDigit != -1) {
                        if (i3 > i2 && IL1Iii.IL1Iii(j, iDigit, i)) {
                            throw new NumberFormatException("Too large for unsigned long: " + str);
                        }
                        j = (j * ((long) i)) + ((long) iDigit);
                    } else {
                        throw new NumberFormatException(str);
                    }
                }
                return j;
            }
            throw new NumberFormatException("illegal radix: " + i);
        }
        throw new NumberFormatException("empty string");
    }
}
