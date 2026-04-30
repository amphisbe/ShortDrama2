package com.google.common.math;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p016IiL.ILL;
import p016IiL.LlLI1;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class PairedStats implements Serializable {
    private static final int BYTES = 88;
    private static final long serialVersionUID = 0;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    private static double ensureInUnitRange(double d) {
        if (d >= 1.0d) {
            return 1.0d;
        }
        if (d <= -1.0d) {
            return -1.0d;
        }
        return d;
    }

    private static double ensurePositive(double d) {
        if (d > 0.0d) {
            return d;
        }
        return Double.MIN_VALUE;
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.xStats.equals(pairedStats.xStats) && this.yStats.equals(pairedStats.yStats) && Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(pairedStats.sumOfProductsOfDeltas);
    }

    public long count() {
        return this.xStats.count();
    }

    public int hashCode() {
        return lIiI.ILil(this.xStats, this.yStats, Double.valueOf(this.sumOfProductsOfDeltas));
    }

    public double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(byteBufferOrder);
        this.yStats.writeTo(byteBufferOrder);
        byteBufferOrder.putDouble(this.sumOfProductsOfDeltas);
        return byteBufferOrder.array();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }

    public PairedStats(Stats stats, Stats stats2, double d) {
        this.xStats = stats;
        this.yStats = stats2;
        this.sumOfProductsOfDeltas = d;
    }

    public static PairedStats fromByteArray(byte[] bArr) {
        boolean z;
        LlLI1.m416llL1ii(bArr);
        if (bArr.length == 88) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m412L11I(z, "Expected PairedStats.BYTES = %s, got %s", 88, bArr.length);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(byteBufferOrder), Stats.readFrom(byteBufferOrder), byteBufferOrder.getDouble());
    }

    public lLi1LL leastSquaresFit() {
        boolean z;
        boolean z2 = false;
        if (count() > 1) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m419lL(z);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return lLi1LL.IL1Iii();
        }
        double dSumOfSquaresOfDeltas = this.xStats.sumOfSquaresOfDeltas();
        if (dSumOfSquaresOfDeltas > 0.0d) {
            if (this.yStats.sumOfSquaresOfDeltas() > 0.0d) {
                return lLi1LL.I1I(this.xStats.mean(), this.yStats.mean()).IL1Iii(this.sumOfProductsOfDeltas / dSumOfSquaresOfDeltas);
            }
            return lLi1LL.ILil(this.yStats.mean());
        }
        if (this.yStats.sumOfSquaresOfDeltas() > 0.0d) {
            z2 = true;
        }
        LlLI1.m419lL(z2);
        return lLi1LL.m6349IL(this.xStats.mean());
    }

    public double pearsonsCorrelationCoefficient() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (count() > 1) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m419lL(z);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return Double.NaN;
        }
        double dSumOfSquaresOfDeltas = xStats().sumOfSquaresOfDeltas();
        double dSumOfSquaresOfDeltas2 = yStats().sumOfSquaresOfDeltas();
        if (dSumOfSquaresOfDeltas > 0.0d) {
            z2 = true;
        } else {
            z2 = false;
        }
        LlLI1.m419lL(z2);
        if (dSumOfSquaresOfDeltas2 > 0.0d) {
            z3 = true;
        }
        LlLI1.m419lL(z3);
        return ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(ensurePositive(dSumOfSquaresOfDeltas * dSumOfSquaresOfDeltas2)));
    }

    public double populationCovariance() {
        boolean z;
        if (count() != 0) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m419lL(z);
        return this.sumOfProductsOfDeltas / count();
    }

    public double sampleCovariance() {
        boolean z;
        if (count() > 1) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m419lL(z);
        return this.sumOfProductsOfDeltas / (count() - 1);
    }

    public String toString() {
        if (count() > 0) {
            return ILL.ILil(this).m395IL("xStats", this.xStats).m395IL("yStats", this.yStats).IL1Iii("populationCovariance", populationCovariance()).toString();
        }
        return ILL.ILil(this).m395IL("xStats", this.xStats).m395IL("yStats", this.yStats).toString();
    }
}
