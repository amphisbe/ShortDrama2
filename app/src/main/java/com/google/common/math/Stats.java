package com.google.common.math;

import com.applovin.sdk.AppLovinMediationProvider;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import p016IiL.ILL;
import p016IiL.LlLI1;
import p016IiL.lIiI;
import p280LllL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    public static double meanOf(Iterable<? extends Number> iterable) {
        return meanOf(iterable.iterator());
    }

    public static Stats of(Iterable<? extends Number> iterable) {
        L11I l11i = new L11I();
        l11i.ILil(iterable);
        return l11i.m6346IiL();
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public static double meanOf(Iterator<? extends Number> it) {
        LlLI1.m409IL(it.hasNext());
        double dDoubleValue = it.next().doubleValue();
        long j = 1;
        while (it.hasNext()) {
            double dDoubleValue2 = it.next().doubleValue();
            j++;
            dDoubleValue = (IL.I1I(dDoubleValue2) && IL.I1I(dDoubleValue)) ? dDoubleValue + ((dDoubleValue2 - dDoubleValue) / j) : L11I.m6344iILLL1(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public long count() {
        return this.count;
    }

    public int hashCode() {
        return lIiI.ILil(Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max));
    }

    public double max() {
        LlLI1.m419lL(this.count != 0);
        return this.max;
    }

    public double mean() {
        LlLI1.m419lL(this.count != 0);
        return this.mean;
    }

    public double min() {
        LlLI1.m419lL(this.count != 0);
        return this.min;
    }

    public double populationVariance() {
        LlLI1.m419lL(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        return I1I.IL1Iii(this.sumOfSquaresOfDeltas) / count();
    }

    public double sampleVariance() {
        LlLI1.m419lL(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        return I1I.IL1Iii(this.sumOfSquaresOfDeltas) / (this.count - 1);
    }

    public double sum() {
        return this.mean * this.count;
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public Stats(long j, double d, double d2, double d3, double d4) {
        this.count = j;
        this.mean = d;
        this.sumOfSquaresOfDeltas = d2;
        this.min = d3;
        this.max = d4;
    }

    public static Stats fromByteArray(byte[] bArr) {
        boolean z;
        LlLI1.m416llL1ii(bArr);
        if (bArr.length == 40) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m412L11I(z, "Expected Stats.BYTES = %s remaining , got %s", 40, bArr.length);
        return readFrom(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static Stats readFrom(ByteBuffer byteBuffer) {
        boolean z;
        LlLI1.m416llL1ii(byteBuffer);
        if (byteBuffer.remaining() >= 40) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m412L11I(z, "Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer.remaining());
        return new Stats(byteBuffer.getLong(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble());
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public String toString() {
        if (count() > 0) {
            return ILL.ILil(this).I1I("count", this.count).IL1Iii("mean", this.mean).IL1Iii("populationStandardDeviation", populationStandardDeviation()).IL1Iii("min", this.min).IL1Iii(AppLovinMediationProvider.MAX, this.max).toString();
        }
        return ILL.ILil(this).I1I("count", this.count).toString();
    }

    public void writeTo(ByteBuffer byteBuffer) {
        boolean z;
        LlLI1.m416llL1ii(byteBuffer);
        if (byteBuffer.remaining() >= 40) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m412L11I(z, "Expected at least Stats.BYTES = %s remaining , got %s", 40, byteBuffer.remaining());
        byteBuffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static Stats of(Iterator<? extends Number> it) {
        L11I l11i = new L11I();
        l11i.I1I(it);
        return l11i.m6346IiL();
    }

    public static Stats of(double... dArr) {
        L11I l11i = new L11I();
        l11i.m6345IL(dArr);
        return l11i.m6346IiL();
    }

    public static double meanOf(double... dArr) {
        LlLI1.m409IL(dArr.length > 0);
        double dM6344iILLL1 = dArr[0];
        for (int i = 1; i < dArr.length; i++) {
            double d = dArr[i];
            dM6344iILLL1 = (IL.I1I(d) && IL.I1I(dM6344iILLL1)) ? dM6344iILLL1 + ((d - dM6344iILLL1) / ((double) (i + 1))) : L11I.m6344iILLL1(dM6344iILLL1, d);
        }
        return dM6344iILLL1;
    }

    public static Stats of(int... iArr) {
        L11I l11i = new L11I();
        l11i.Ilil(iArr);
        return l11i.m6346IiL();
    }

    public static Stats of(long... jArr) {
        L11I l11i = new L11I();
        l11i.m6347lLi1LL(jArr);
        return l11i.m6346IiL();
    }

    public static double meanOf(int... iArr) {
        LlLI1.m409IL(iArr.length > 0);
        double dM6344iILLL1 = iArr[0];
        for (int i = 1; i < iArr.length; i++) {
            double d = iArr[i];
            dM6344iILLL1 = (IL.I1I(d) && IL.I1I(dM6344iILLL1)) ? dM6344iILLL1 + ((d - dM6344iILLL1) / ((double) (i + 1))) : L11I.m6344iILLL1(dM6344iILLL1, d);
        }
        return dM6344iILLL1;
    }

    public static double meanOf(long... jArr) {
        LlLI1.m409IL(jArr.length > 0);
        double dM6344iILLL1 = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            double d = jArr[i];
            dM6344iILLL1 = (IL.I1I(d) && IL.I1I(dM6344iILLL1)) ? dM6344iILLL1 + ((d - dM6344iILLL1) / ((double) (i + 1))) : L11I.m6344iILLL1(dM6344iILLL1, d);
        }
        return dM6344iILLL1;
    }
}
