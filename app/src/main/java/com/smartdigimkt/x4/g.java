package com.smartdigimkt.x4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class g extends b {
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public long j = 0;
    private int k = 10;
    private long l = 5000;
    a m;

    @Override // com.smartdigimkt.x4.d
    public void a(f fVar) {
        if (fVar != null) {
            this.k = fVar.b();
            this.l = fVar.d();
        }
    }

    @Override // com.smartdigimkt.x4.d
    public void a(a aVar) {
        this.m = aVar;
    }

    @Override // com.smartdigimkt.x4.b
    public void c() {
        super.c();
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    @Override // com.smartdigimkt.x4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.hardware.SensorEvent r14) {
        /*
            r13 = this;
            r0 = 2
            r1 = 1
            r2 = 3
            com.smartdigimkt.x4.a r3 = r13.m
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
            r13.b(r14)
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
            float r14 = r13.g
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 == 0) goto L4b
            float r14 = r5 - r14
            float r14 = java.lang.Math.abs(r14)
            int r2 = r13.k
            float r2 = (float) r2
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 > 0) goto L71
        L4b:
            float r14 = r13.h
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 == 0) goto L5e
            float r14 = r6 - r14
            float r14 = java.lang.Math.abs(r14)
            int r2 = r13.k
            float r2 = (float) r2
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 > 0) goto L71
        L5e:
            float r14 = r13.i
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 == 0) goto L90
            float r14 = r3 - r14
            float r14 = java.lang.Math.abs(r14)
            int r0 = r13.k
            float r0 = (float) r0
            int r14 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r14 <= 0) goto L90
        L71:
            long r7 = java.lang.System.currentTimeMillis()
            long r9 = r13.j
            long r9 = r7 - r9
            long r11 = r13.l
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 <= 0) goto L90
            r13.b()
            com.smartdigimkt.x4.a r14 = r13.m
            boolean r14 = r14.a()
            if (r14 == 0) goto L90
            r13.j = r7
            r13.c()
            return r1
        L90:
            r13.g = r5
            r13.h = r6
            r13.i = r3
        L96:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.x4.g.a(android.hardware.SensorEvent):boolean");
    }
}
