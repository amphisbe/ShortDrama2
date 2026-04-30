package com.google.common.hash;

import LIIIiI.IiL;
import LIIIiI.InterfaceC1253il;
import com.google.common.hash.BloomFilter;
import com.google.common.math.iILLL1;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import p016IiL.LlLI1;
import p280LllL.ILL;
import p280LllL.L11I;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii implements BloomFilter.I1I {
    public static final IL1Iii MURMUR128_MITZ_32 = new C0416IL1Iii("MURMUR128_MITZ_32", 0);
    public static final IL1Iii MURMUR128_MITZ_64 = new IL1Iii("MURMUR128_MITZ_64", 1) { // from class: com.google.common.hash.IL1Iii.ILil
        {
            C0416IL1Iii c0416IL1Iii = null;
        }

        public final long ILil(byte[] bArr) {
            return ILL.m17169IL(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        public final long I1I(byte[] bArr) {
            return ILL.m17169IL(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.IL1Iii, com.google.common.hash.BloomFilter.I1I
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, I1I i1i) {
            long jILil = i1i.ILil();
            byte[] bArrMo1879lLi1LL = IiL.IL1Iii().IL1Iii(t, funnel).mo1879lLi1LL();
            long jILil2 = ILil(bArrMo1879lLi1LL);
            long jI1I = I1I(bArrMo1879lLi1LL);
            for (int i2 = 0; i2 < i; i2++) {
                if (!i1i.m6330IL((Long.MAX_VALUE & jILil2) % jILil)) {
                    return false;
                }
                jILil2 += jI1I;
            }
            return true;
        }

        @Override // com.google.common.hash.IL1Iii, com.google.common.hash.BloomFilter.I1I
        public <T> boolean put(T t, Funnel<? super T> funnel, int i, I1I i1i) {
            long jILil = i1i.ILil();
            byte[] bArrMo1879lLi1LL = IiL.IL1Iii().IL1Iii(t, funnel).mo1879lLi1LL();
            long jILil2 = ILil(bArrMo1879lLi1LL);
            long jI1I = I1I(bArrMo1879lLi1LL);
            boolean zM6331iILLL1 = false;
            for (int i2 = 0; i2 < i; i2++) {
                zM6331iILLL1 |= i1i.m6331iILLL1((Long.MAX_VALUE & jILil2) % jILil);
                jILil2 += jI1I;
            }
            return zM6331iILLL1;
        }
    };
    private static final /* synthetic */ IL1Iii[] $VALUES = IL1Iii();

    public static final class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AtomicLongArray f26627IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final InterfaceC1253il f26628ILil;

        public I1I(long j) {
            LlLI1.Ilil(j > 0, "data length is zero!");
            this.f26627IL1Iii = new AtomicLongArray(L11I.Ilil(iILLL1.I1I(j, 64L, RoundingMode.CEILING)));
            this.f26628ILil = LIIIiI.ILL.IL1Iii();
        }

        public I1I I1I() {
            return new I1I(m6329IiL(this.f26627IL1Iii));
        }

        public long IL1Iii() {
            return this.f26628ILil.IL1Iii();
        }

        public long ILil() {
            return ((long) this.f26627IL1Iii.length()) * 64;
        }

        public void Ilil(I1I i1i) {
            LlLI1.m412L11I(this.f26627IL1Iii.length() == i1i.f26627IL1Iii.length(), "BitArrays must be of equal length (%s != %s)", this.f26627IL1Iii.length(), i1i.f26627IL1Iii.length());
            for (int i = 0; i < this.f26627IL1Iii.length(); i++) {
                m6332lLi1LL(i, i1i.f26627IL1Iii.get(i));
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m6330IL(long j) {
            return ((1 << ((int) j)) & this.f26627IL1Iii.get((int) (j >>> 6))) != 0;
        }

        public boolean equals(Object obj) {
            if (obj instanceof I1I) {
                return Arrays.equals(m6329IiL(this.f26627IL1Iii), m6329IiL(((I1I) obj).f26627IL1Iii));
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(m6329IiL(this.f26627IL1Iii));
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m6332lLi1LL(int i, long j) {
            while (true) {
                long j2 = this.f26627IL1Iii.get(i);
                long j3 = j2 | j;
                if (j2 == j3) {
                    return;
                }
                int i2 = i;
                if (this.f26627IL1Iii.compareAndSet(i2, j2, j3)) {
                    this.f26628ILil.ILil(Long.bitCount(j3) - Long.bitCount(j2));
                    return;
                }
                i = i2;
            }
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static long[] m6329IiL(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = atomicLongArray.get(i);
            }
            return jArr;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean m6331iILLL1(long j) {
            long j2;
            long j3;
            if (m6330IL(j)) {
                return false;
            }
            int i = (int) (j >>> 6);
            long j4 = 1 << ((int) j);
            do {
                j2 = this.f26627IL1Iii.get(i);
                j3 = j2 | j4;
                if (j2 == j3) {
                    return false;
                }
            } while (!this.f26627IL1Iii.compareAndSet(i, j2, j3));
            this.f26628ILil.I1I();
            return true;
        }

        public I1I(long[] jArr) {
            LlLI1.Ilil(jArr.length > 0, "data length is zero!");
            this.f26627IL1Iii = new AtomicLongArray(jArr);
            this.f26628ILil = LIIIiI.ILL.IL1Iii();
            long jBitCount = 0;
            for (long j : jArr) {
                jBitCount += (long) Long.bitCount(j);
            }
            this.f26628ILil.ILil(jBitCount);
        }
    }

    public IL1Iii(String str, int i) {
    }

    public static /* synthetic */ IL1Iii[] IL1Iii() {
        return new IL1Iii[]{MURMUR128_MITZ_32, MURMUR128_MITZ_64};
    }

    @Override // com.google.common.hash.BloomFilter.I1I
    public abstract /* synthetic */ boolean mightContain(Object obj, Funnel funnel, int i, I1I i1i);

    @Override // com.google.common.hash.BloomFilter.I1I
    public abstract /* synthetic */ boolean put(Object obj, Funnel funnel, int i, I1I i1i);

    /* JADX INFO: renamed from: com.google.common.hash.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public enum C0416IL1Iii extends IL1Iii {
        public C0416IL1Iii(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.common.hash.IL1Iii, com.google.common.hash.BloomFilter.I1I
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, I1I i1i) {
            long jILil = i1i.ILil();
            long jILil2 = IiL.IL1Iii().IL1Iii(t, funnel).ILil();
            int i2 = (int) jILil2;
            int i3 = (int) (jILil2 >>> 32);
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                if (!i1i.m6330IL(((long) i5) % jILil)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.IL1Iii, com.google.common.hash.BloomFilter.I1I
        public <T> boolean put(T t, Funnel<? super T> funnel, int i, I1I i1i) {
            long jILil = i1i.ILil();
            long jILil2 = IiL.IL1Iii().IL1Iii(t, funnel).ILil();
            int i2 = (int) jILil2;
            int i3 = (int) (jILil2 >>> 32);
            boolean zM6331iILLL1 = false;
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                zM6331iILLL1 |= i1i.m6331iILLL1(((long) i5) % jILil);
            }
            return zM6331iILLL1;
        }
    }

    public /* synthetic */ IL1Iii(String str, int i, C0416IL1Iii c0416IL1Iii) {
        this(str, i);
    }

    public static IL1Iii valueOf(String str) {
        return (IL1Iii) Enum.valueOf(IL1Iii.class, str);
    }

    public static IL1Iii[] values() {
        return (IL1Iii[]) $VALUES.clone();
    }
}
