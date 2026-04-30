package p280LllL;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ILL {

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final byte[] f34086IL1Iii;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < 10; i++) {
                bArr[i + 48] = (byte) i;
            }
            for (int i2 = 0; i2 < 26; i2++) {
                byte b = (byte) (i2 + 10);
                bArr[i2 + 65] = b;
                bArr[i2 + 97] = b;
            }
            f34086IL1Iii = bArr;
        }

        public static int IL1Iii(char c) {
            if (c < 128) {
                return f34086IL1Iii[c];
            }
            return -1;
        }
    }

    public static class ILil extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
    }

    public static long[] I1I(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        long[] jArr3 = new long[IL1Iii(length)];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    public static int IL1Iii(long j) {
        int i = (int) j;
        LlLI1.m418il(j == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", j);
        return i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long m17169IL(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
        return ((((long) b2) & 255) << 48) | ((((long) b) & 255) << 56) | ((((long) b3) & 255) << 40) | ((((long) b4) & 255) << 32) | ((((long) b5) & 255) << 24) | ((((long) b6) & 255) << 16) | ((((long) b7) & 255) << 8) | (((long) b8) & 255);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static long m17172iILLL1(long... jArr) {
        LlLI1.m409IL(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m17173lLi1LL(long... jArr) {
        LlLI1.m409IL(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    public static int Ilil(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static long[] m17170IiL(Collection collection) {
        if (collection instanceof ILil) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(collection);
            throw null;
        }
        Object[] array = collection.toArray();
        int length = array.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = ((Number) LlLI1.m416llL1ii(array[i])).longValue();
        }
        return jArr;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Long m17171L11I(String str, int i) {
        if (((String) LlLI1.m416llL1ii(str)).isEmpty()) {
            return null;
        }
        if (i < 2 || i > 36) {
            throw new IllegalArgumentException("radix must be between MIN_RADIX and MAX_RADIX but was " + i);
        }
        int i2 = str.charAt(0) == '-' ? 1 : 0;
        if (i2 == str.length()) {
            return null;
        }
        int i3 = i2 + 1;
        int iIL1Iii = IL1Iii.IL1Iii(str.charAt(i2));
        if (iIL1Iii < 0 || iIL1Iii >= i) {
            return null;
        }
        long j = -iIL1Iii;
        long j2 = i;
        long j3 = Long.MIN_VALUE / j2;
        while (i3 < str.length()) {
            int i4 = i3 + 1;
            int iIL1Iii2 = IL1Iii.IL1Iii(str.charAt(i3));
            if (iIL1Iii2 < 0 || iIL1Iii2 >= i || j < j3) {
                return null;
            }
            long j4 = j * j2;
            long j5 = iIL1Iii2;
            if (j4 < j5 - Long.MIN_VALUE) {
                return null;
            }
            j = j4 - j5;
            i3 = i4;
        }
        if (i2 != 0) {
            return Long.valueOf(j);
        }
        if (j == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(-j);
    }

    public static int ILil(long j, long j2) {
        return Long.compare(j, j2);
    }
}
