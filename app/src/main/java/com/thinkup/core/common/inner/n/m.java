package com.thinkup.core.common.inner.n;

import android.hardware.SensorEvent;
import com.thinkup.core.common.n.o0n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class m extends o {
    om nm;
    float nn;
    float o00;
    float o0o;
    long om;
    List<Double> oo;
    public long o0 = 0;
    private long oo0 = 0;
    String o0m = "";
    List<Double> mn = new ArrayList();
    List<Double> n0 = new ArrayList();
    List<Double> no = new ArrayList();
    long on = 0;
    int m0 = 0;
    int mo = 0;
    int mm = 0;
    boolean o0n = false;

    @Override // com.thinkup.core.common.inner.n.n
    public final void o(o0 o0Var) {
        this.oo0 = o0Var.o0();
        this.oo = o0Var.o;
        this.om = o0Var.m;
        this.o0m = o0Var.toString();
    }

    private void n() {
        this.on = 0L;
        this.m0 = 0;
        this.mn.clear();
        this.mo = 0;
        this.n0.clear();
        this.mm = 0;
        this.no.clear();
    }

    private boolean o0() {
        if (this.nm == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.o0 <= this.oo0) {
            return false;
        }
        m();
        if (!this.nm.o()) {
            return false;
        }
        this.o0 = jCurrentTimeMillis;
        o();
        return true;
    }

    @Override // com.thinkup.core.common.inner.n.n
    public final boolean m(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.nm != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            try {
                float f = this.nn;
                if (f == 0.0f) {
                    this.nn = -fArr[0];
                    this.o00 = -fArr[1];
                    this.o0o = -fArr[2];
                    return false;
                }
                float f2 = (-fArr[0]) - f;
                float f3 = (-fArr[1]) - this.o00;
                float f4 = (-fArr[2]) - this.o0o;
                o(sensorEvent);
                if (this.on == 0) {
                    this.on = o(f2, f3, f4);
                } else if (System.currentTimeMillis() - this.on > this.om) {
                    n();
                } else {
                    if (this.m0 > 0 && this.mn.size() > 0) {
                        if (this.m0 >= this.mn.size()) {
                            n();
                            return o0();
                        }
                        double dDoubleValue = this.mn.get(this.m0).doubleValue();
                        if (((double) f2) * dDoubleValue > 0.0d && Math.abs(f2) > Math.abs(dDoubleValue)) {
                            this.m0++;
                        }
                    }
                    if (this.mo > 0 && this.n0.size() > 0) {
                        if (this.mo >= this.n0.size()) {
                            n();
                            return o0();
                        }
                        double dDoubleValue2 = this.n0.get(this.mo).doubleValue();
                        if (((double) f3) * dDoubleValue2 > 0.0d && Math.abs(f3) > Math.abs(dDoubleValue2)) {
                            this.mo++;
                        }
                    }
                    if (this.mm > 0 && this.no.size() > 0) {
                        if (this.mm >= this.no.size()) {
                            n();
                            return o0();
                        }
                        double dDoubleValue3 = this.no.get(this.mm).doubleValue();
                        if (((double) f4) * dDoubleValue3 > 0.0d && Math.abs(f4) > Math.abs(dDoubleValue3)) {
                            this.mm++;
                        }
                    }
                    o(f2, f3, f4);
                }
            } catch (Throwable th) {
                if (!this.o0n) {
                    com.thinkup.core.common.oo0.oo.m("ShakeHandler", "Throwable:" + th.getMessage() + ",params:" + this.o0m, o0n.m().o0m());
                    this.o0n = true;
                }
            }
        }
        return false;
    }

    @Override // com.thinkup.core.common.inner.n.n
    public final void o(om omVar) {
        this.nm = omVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long o(float r12, float r13, float r14) {
        /*
            r11 = this;
            r0 = 0
            double r1 = r11.o(r0)
            int r3 = r11.m0
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L25
            float r3 = java.lang.Math.abs(r12)
            double r7 = (double) r3
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 < 0) goto L25
            r11.o(r0, r12)
            r11.m0 = r4
            long r7 = r11.on
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r12 != 0) goto L25
            long r7 = java.lang.System.currentTimeMillis()
            goto L26
        L25:
            r7 = r5
        L26:
            int r12 = r11.mo
            if (r12 != 0) goto L42
            float r12 = java.lang.Math.abs(r13)
            double r9 = (double) r12
            int r12 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r12 < 0) goto L42
            r11.o(r4, r13)
            r11.mo = r4
            long r12 = r11.on
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L42
            long r7 = java.lang.System.currentTimeMillis()
        L42:
            int r12 = r11.mm
            if (r12 != 0) goto L60
            float r12 = java.lang.Math.abs(r14)
            double r12 = (double) r12
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 < 0) goto L60
            r12 = 2
            r11.o(r12, r14)
            r11.mm = r4
            long r12 = r11.on
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L60
            long r12 = java.lang.System.currentTimeMillis()
            return r12
        L60:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.n.m.o(float, float, float):long");
    }

    private void o(int i, float f) {
        List<Double> list;
        if (i == 1) {
            list = this.n0;
        } else if (i != 2) {
            list = this.mn;
        } else {
            list = this.no;
        }
        list.clear();
        for (int i2 = 0; i2 < this.oo.size() - 1; i2++) {
            double dO = o(i2);
            if (f < 0.0f) {
                list.add(Double.valueOf((-1.0d) * dO));
                list.add(Double.valueOf(dO * 1.0d));
            } else {
                list.add(Double.valueOf(1.0d * dO));
                list.add(Double.valueOf(dO * (-1.0d)));
            }
        }
        double dO2 = o(this.oo.size() - 1);
        if (f < 0.0f) {
            list.add(Double.valueOf(dO2 * (-1.0d)));
        } else {
            list.add(Double.valueOf(dO2 * 1.0d));
        }
    }

    private double o(int i) {
        List<Double> list = this.oo;
        if (list == null || list.size() <= i) {
            return Double.MAX_VALUE;
        }
        return this.oo.get(i).doubleValue();
    }

    @Override // com.thinkup.core.common.inner.n.o
    public final void o() {
        super.o();
        n();
    }
}
