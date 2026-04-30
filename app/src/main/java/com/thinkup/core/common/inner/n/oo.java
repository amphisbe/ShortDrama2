package com.thinkup.core.common.inner.n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class oo extends o {
    om m0;
    public float o0 = 0.0f;
    public float oo = 0.0f;
    public float om = 0.0f;
    public long on = 0;
    private int mo = 10;
    private long mm = 5000;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    @Override // com.thinkup.core.common.inner.n.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(android.hardware.SensorEvent r14) {
        /*
            r13 = this;
            r0 = 2
            r1 = 1
            r2 = 3
            com.thinkup.core.common.inner.n.om r3 = r13.m0
            r4 = 0
            if (r3 == 0) goto L96
            float[] r3 = r14.values
            if (r3 == 0) goto L96
            int r5 = r3.length
            if (r5 < r2) goto L96
            r5 = r3[r4]
            float r5 = -r5
            r6 = r3[r1]
            float r6 = -r6
            r3 = r3[r0]
            float r3 = -r3
            r13.o(r14)
            int r14 = (int) r5
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            int r7 = (int) r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            int r8 = (int) r3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r4] = r14
            r2[r1] = r7
            r2[r0] = r8
            java.lang.String r14 = "handleSensorData lastx:%d,lasty:%d,lastz:%d"
            java.lang.String.format(r14, r2)
            float r14 = r13.o0
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 == 0) goto L4b
            float r14 = r5 - r14
            float r14 = java.lang.Math.abs(r14)
            int r2 = r13.mo
            float r2 = (float) r2
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 > 0) goto L71
        L4b:
            float r14 = r13.oo
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 == 0) goto L5e
            float r14 = r6 - r14
            float r14 = java.lang.Math.abs(r14)
            int r2 = r13.mo
            float r2 = (float) r2
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 > 0) goto L71
        L5e:
            float r14 = r13.om
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 == 0) goto L90
            float r14 = r3 - r14
            float r14 = java.lang.Math.abs(r14)
            int r0 = r13.mo
            float r0 = (float) r0
            int r14 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r14 <= 0) goto L90
        L71:
            long r7 = java.lang.System.currentTimeMillis()
            long r9 = r13.on
            long r9 = r7 - r9
            long r11 = r13.mm
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 <= 0) goto L90
            r13.m()
            com.thinkup.core.common.inner.n.om r14 = r13.m0
            boolean r14 = r14.o()
            if (r14 == 0) goto L90
            r13.on = r7
            r13.o()
            return r1
        L90:
            r13.o0 = r5
            r13.oo = r6
            r13.om = r3
        L96:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.inner.n.oo.m(android.hardware.SensorEvent):boolean");
    }

    @Override // com.thinkup.core.common.inner.n.n
    public final void o(o0 o0Var) {
        this.mo = o0Var.m();
        this.mm = o0Var.o0();
    }

    @Override // com.thinkup.core.common.inner.n.n
    public final void o(om omVar) {
        this.m0 = omVar;
    }

    @Override // com.thinkup.core.common.inner.n.o
    public final void o() {
        super.o();
        this.o0 = 0.0f;
        this.oo = 0.0f;
        this.om = 0.0f;
    }
}
