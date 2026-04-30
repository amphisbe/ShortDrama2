package com.smartdigimkt.x4;

import android.hardware.SensorEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c extends b {
    List<Double> h;
    long j;
    a r;
    float s;
    float t;
    float u;
    public long g = 0;
    private long i = 0;
    String v = "";
    List<Double> o = new ArrayList();
    List<Double> p = new ArrayList();
    List<Double> q = new ArrayList();
    long k = 0;
    int l = 0;
    int m = 0;
    int n = 0;
    boolean w = false;

    @Override // com.smartdigimkt.x4.d
    public void a(f fVar) {
        if (fVar != null) {
            this.i = fVar.d();
            this.h = fVar.c();
            this.j = fVar.a();
            this.v = fVar.toString();
        }
    }

    private void d() {
        this.k = 0L;
        this.l = 0;
        this.o.clear();
        this.m = 0;
        this.p.clear();
        this.n = 0;
        this.q.clear();
    }

    private boolean e() {
        if (this.r == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g <= this.i) {
            return false;
        }
        b();
        if (!this.r.a()) {
            return false;
        }
        this.g = jCurrentTimeMillis;
        c();
        return true;
    }

    @Override // com.smartdigimkt.x4.b
    public void c() {
        super.c();
        d();
    }

    @Override // com.smartdigimkt.x4.d
    public void a(a aVar) {
        this.r = aVar;
    }

    @Override // com.smartdigimkt.x4.d
    public boolean a(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.r != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            try {
                float f = this.s;
                if (f == 0.0f) {
                    this.s = -fArr[0];
                    this.t = -fArr[1];
                    this.u = -fArr[2];
                    return false;
                }
                float f2 = (-fArr[0]) - f;
                float f3 = (-fArr[1]) - this.t;
                float f4 = (-fArr[2]) - this.u;
                b(sensorEvent);
                if (this.k == 0) {
                    this.k = a(f2, f3, f4);
                } else if (System.currentTimeMillis() - this.k > this.j) {
                    d();
                } else {
                    if (this.l > 0 && this.o.size() > 0) {
                        if (this.l >= this.o.size()) {
                            d();
                            return e();
                        }
                        double dDoubleValue = this.o.get(this.l).doubleValue();
                        if (((double) f2) * dDoubleValue > 0.0d && Math.abs(f2) > Math.abs(dDoubleValue)) {
                            this.l++;
                        }
                    }
                    if (this.m > 0 && this.p.size() > 0) {
                        if (this.m >= this.p.size()) {
                            d();
                            return e();
                        }
                        double dDoubleValue2 = this.p.get(this.m).doubleValue();
                        if (((double) f3) * dDoubleValue2 > 0.0d && Math.abs(f3) > Math.abs(dDoubleValue2)) {
                            this.m++;
                        }
                    }
                    if (this.n > 0 && this.q.size() > 0) {
                        if (this.n >= this.q.size()) {
                            d();
                            return e();
                        }
                        double dDoubleValue3 = this.q.get(this.n).doubleValue();
                        if (((double) f4) * dDoubleValue3 > 0.0d && Math.abs(f4) > Math.abs(dDoubleValue3)) {
                            this.n++;
                        }
                    }
                    a(f2, f3, f4);
                }
            } catch (Throwable th) {
                if (!this.w) {
                    com.smartdigimkt.i7.d.a("ShakeHandler", "Throwable:" + th.getMessage() + ",params:" + this.v, com.smartdigimkt.m6.b.p().q());
                    this.w = true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long a(float r12, float r13, float r14) {
        /*
            r11 = this;
            r0 = 0
            double r1 = r11.a(r0)
            int r3 = r11.l
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L25
            float r3 = java.lang.Math.abs(r12)
            double r7 = (double) r3
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 < 0) goto L25
            r11.a(r0, r12)
            r11.l = r4
            long r7 = r11.k
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r12 != 0) goto L25
            long r7 = java.lang.System.currentTimeMillis()
            goto L26
        L25:
            r7 = r5
        L26:
            int r12 = r11.m
            if (r12 != 0) goto L42
            float r12 = java.lang.Math.abs(r13)
            double r9 = (double) r12
            int r12 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r12 < 0) goto L42
            r11.a(r4, r13)
            r11.m = r4
            long r12 = r11.k
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L42
            long r7 = java.lang.System.currentTimeMillis()
        L42:
            int r12 = r11.n
            if (r12 != 0) goto L60
            float r12 = java.lang.Math.abs(r14)
            double r12 = (double) r12
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 < 0) goto L60
            r12 = 2
            r11.a(r12, r14)
            r11.n = r4
            long r12 = r11.k
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L60
            long r12 = java.lang.System.currentTimeMillis()
            return r12
        L60:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.x4.c.a(float, float, float):long");
    }

    private void a(int i, float f) {
        List<Double> list;
        if (i == 1) {
            list = this.p;
        } else if (i != 2) {
            list = this.o;
        } else {
            list = this.q;
        }
        list.clear();
        for (int i2 = 0; i2 < this.h.size() - 1; i2++) {
            double dA = a(i2);
            if (f < 0.0f) {
                list.add(Double.valueOf((-1.0d) * dA));
                list.add(Double.valueOf(dA * 1.0d));
            } else {
                list.add(Double.valueOf(1.0d * dA));
                list.add(Double.valueOf(dA * (-1.0d)));
            }
        }
        double dA2 = a(this.h.size() - 1);
        if (f < 0.0f) {
            list.add(Double.valueOf(dA2 * (-1.0d)));
        } else {
            list.add(Double.valueOf(dA2 * 1.0d));
        }
    }

    private double a(int i) {
        List<Double> list = this.h;
        if (list == null || list.size() <= i) {
            return Double.MAX_VALUE;
        }
        return this.h.get(i).doubleValue();
    }
}
