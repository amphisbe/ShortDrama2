package com.google.common.math;

import java.util.Iterator;
import p280LllL.IL;

/* JADX INFO: renamed from: com.google.common.math.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public long f26649IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public double f26650ILil = 0.0d;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public double f26648I1I = 0.0d;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public double f7123IL = Double.NaN;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public double f26651Ilil = Double.NaN;

    public void Ilil(int... iArr) {
        for (int i : iArr) {
            IL1Iii(i);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m6345IL(double... dArr) {
        for (double d : dArr) {
            IL1Iii(d);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m6347lLi1LL(long... jArr) {
        for (long j : jArr) {
            IL1Iii(j);
        }
    }

    public void IL1Iii(double d) {
        long j = this.f26649IL1Iii;
        if (j == 0) {
            this.f26649IL1Iii = 1L;
            this.f26650ILil = d;
            this.f7123IL = d;
            this.f26651Ilil = d;
            if (IL.I1I(d)) {
                return;
            }
            this.f26648I1I = Double.NaN;
            return;
        }
        this.f26649IL1Iii = j + 1;
        if (IL.I1I(d) && IL.I1I(this.f26650ILil)) {
            double d2 = this.f26650ILil;
            double d3 = d - d2;
            double d4 = d2 + (d3 / this.f26649IL1Iii);
            this.f26650ILil = d4;
            this.f26648I1I += d3 * (d - d4);
        } else {
            this.f26650ILil = m6344iILLL1(this.f26650ILil, d);
            this.f26648I1I = Double.NaN;
        }
        this.f7123IL = Math.min(this.f7123IL, d);
        this.f26651Ilil = Math.max(this.f26651Ilil, d);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Stats m6346IiL() {
        return new Stats(this.f26649IL1Iii, this.f26650ILil, this.f26648I1I, this.f7123IL, this.f26651Ilil);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static double m6344iILLL1(double d, double d2) {
        if (IL.I1I(d)) {
            return d2;
        }
        if (!IL.I1I(d2) && d != d2) {
            return Double.NaN;
        }
        return d;
    }

    public void I1I(Iterator it) {
        while (it.hasNext()) {
            IL1Iii(((Number) it.next()).doubleValue());
        }
    }

    public void ILil(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            IL1Iii(((Number) it.next()).doubleValue());
        }
    }
}
