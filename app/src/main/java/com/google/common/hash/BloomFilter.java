package com.google.common.hash;

import com.google.common.hash.IL1Iii;
import com.google.common.math.iILLL1;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import p016IiL.LlLI1;
import p016IiL.lIiI;
import p016IiL.llL1ii;
import p280LllL.AbstractC3821ILl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class BloomFilter<T> implements llL1ii, Serializable {
    private static final long serialVersionUID = 912559;
    private final IL1Iii.I1I bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final I1I strategy;

    public interface I1I extends Serializable {
        <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, IL1Iii.I1I i1i);

        int ordinal();

        <T> boolean put(T t, Funnel<? super T> funnel, int i, IL1Iii.I1I i1i);
    }

    public static class ILil implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Funnel f7109L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final I1I f7110LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final long[] f7111ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f7112;

        public Object readResolve() {
            return new BloomFilter(new IL1Iii.I1I(this.f7111ill), this.f7112, this.f7109L11, this.f7110LlIl);
        }

        public ILil(BloomFilter bloomFilter) {
            this.f7111ill = IL1Iii.I1I.m6329IiL(bloomFilter.bits.f26627IL1Iii);
            this.f7112 = bloomFilter.numHashFunctions;
            this.f7109L11 = bloomFilter.funnel;
            this.f7110LlIl = bloomFilter.strategy;
        }
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i, double d) {
        return create(funnel, i, d);
    }

    public static int optimalNumOfHashFunctions(long j, long j2) {
        return Math.max(1, (int) Math.round((j2 / j) * Math.log(2.0d)));
    }

    @Override // p016IiL.llL1ii
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BloomFilter) {
            BloomFilter bloomFilter = (BloomFilter) obj;
            if (this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy)) {
                return true;
            }
        }
        return false;
    }

    private BloomFilter(IL1Iii.I1I i1i, int i, Funnel<? super T> funnel, I1I i1i2) {
        LlLI1.m410IiL(i > 0, "numHashFunctions (%s) must be > 0", i);
        LlLI1.m410IiL(i <= 255, "numHashFunctions (%s) must be <= 255", i);
        this.bits = (IL1Iii.I1I) LlLI1.m416llL1ii(i1i);
        this.numHashFunctions = i;
        this.funnel = (Funnel) LlLI1.m416llL1ii(funnel);
        this.strategy = (I1I) LlLI1.m416llL1ii(i1i2);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j, double d) {
        return create(funnel, j, d, com.google.common.hash.IL1Iii.MURMUR128_MITZ_64);
    }

    public static long optimalNumOfBits(long j, double d) {
        if (d == 0.0d) {
            d = Double.MIN_VALUE;
        }
        return (long) (((-j) * Math.log(d)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    public static <T> BloomFilter<T> readFrom(InputStream inputStream, Funnel<? super T> funnel) throws IOException {
        int i;
        int iILil;
        DataInputStream dataInputStream;
        byte b;
        LlLI1.m415lIlii(inputStream, "InputStream");
        LlLI1.m415lIlii(funnel, "Funnel");
        int i2 = -1;
        try {
            try {
                dataInputStream = new DataInputStream(inputStream);
                b = dataInputStream.readByte();
                try {
                    iILil = AbstractC3821ILl.ILil(dataInputStream.readByte());
                } catch (Exception e) {
                    e = e;
                    iILil = -1;
                    i2 = b;
                    i = -1;
                }
            } catch (Exception e2) {
                e = e2;
                i = -1;
                iILil = -1;
            }
            try {
                i2 = dataInputStream.readInt();
                com.google.common.hash.IL1Iii iL1Iii = com.google.common.hash.IL1Iii.values()[b];
                IL1Iii.I1I i1i = new IL1Iii.I1I(iILLL1.ILil(i2, 64L));
                for (int i3 = 0; i3 < i2; i3++) {
                    i1i.m6332lLi1LL(i3, dataInputStream.readLong());
                }
                return new BloomFilter<>(i1i, iILil, funnel, iL1Iii);
            } catch (Exception e3) {
                e = e3;
                int i4 = i2;
                i2 = b;
                i = i4;
                throw new IOException("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: " + i2 + " numHashFunctions: " + iILil + " dataLength: " + i, e);
            }
        } catch (IOException e4) {
            throw e4;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new ILil(this);
    }

    public long approximateElementCount() {
        double dILil = this.bits.ILil();
        return com.google.common.math.ILil.m6336lLi1LL(((-Math.log1p(-(this.bits.IL1Iii() / dILil))) * dILil) / ((double) this.numHashFunctions), RoundingMode.HALF_UP);
    }

    public long bitSize() {
        return this.bits.ILil();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(this.bits.I1I(), this.numHashFunctions, this.funnel, this.strategy);
    }

    public double expectedFpp() {
        return Math.pow(this.bits.IL1Iii() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return lIiI.ILil(Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits);
    }

    public boolean mightContain(T t) {
        return this.strategy.mightContain(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public boolean put(T t) {
        return this.strategy.put(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeByte(p280LllL.lIiI.IL1Iii(this.strategy.ordinal()));
        dataOutputStream.writeByte(AbstractC3821ILl.IL1Iii(this.numHashFunctions));
        dataOutputStream.writeInt(this.bits.f26627IL1Iii.length());
        for (int i = 0; i < this.bits.f26627IL1Iii.length(); i++) {
            dataOutputStream.writeLong(this.bits.f26627IL1Iii.get(i));
        }
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j, double d, I1I i1i) {
        LlLI1.m416llL1ii(funnel);
        LlLI1.m418il(j >= 0, "Expected insertions (%s) must be >= 0", j);
        LlLI1.m411Ll1(d > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d));
        LlLI1.m411Ll1(d < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(d));
        LlLI1.m416llL1ii(i1i);
        if (j == 0) {
            j = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(j, d);
        try {
            return new BloomFilter<>(new IL1Iii.I1I(jOptimalNumOfBits), optimalNumOfHashFunctions(j, jOptimalNumOfBits), funnel, i1i);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Could not create BloomFilter of " + jOptimalNumOfBits + " bits", e);
        }
    }

    @Override // p016IiL.llL1ii
    @Deprecated
    public boolean apply(T t) {
        return mightContain(t);
    }

    public boolean isCompatible(BloomFilter<T> bloomFilter) {
        LlLI1.m416llL1ii(bloomFilter);
        if (this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel)) {
            return true;
        }
        return false;
    }

    public void putAll(BloomFilter<T> bloomFilter) {
        boolean z;
        boolean z2;
        boolean z3;
        LlLI1.m416llL1ii(bloomFilter);
        if (this != bloomFilter) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.Ilil(z, "Cannot combine a BloomFilter with itself.");
        int i = this.numHashFunctions;
        int i2 = bloomFilter.numHashFunctions;
        if (i == i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LlLI1.m412L11I(z2, "BloomFilters must have the same number of hash functions (%s != %s)", i, i2);
        if (bitSize() == bloomFilter.bitSize()) {
            z3 = true;
        } else {
            z3 = false;
        }
        LlLI1.ILL(z3, "BloomFilters must have the same size underlying bit arrays (%s != %s)", bitSize(), bloomFilter.bitSize());
        LlLI1.m414lIiI(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        LlLI1.m414lIiI(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        this.bits.Ilil(bloomFilter.bits);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i) {
        return create(funnel, i);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j) {
        return create(funnel, j, 0.03d);
    }
}
