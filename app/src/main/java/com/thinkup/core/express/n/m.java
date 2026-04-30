package com.thinkup.core.express.n;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class m implements SensorEventListener {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    private int m0;
    private int mo;
    public float o0 = 0.0f;
    public float oo = 0.0f;
    public float om = 0.0f;
    public long on = 0;

    public abstract void o();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSensorChanged(android.hardware.SensorEvent r11) {
        /*
            r10 = this;
            float[] r11 = r11.values
            r0 = 0
            r1 = r11[r0]
            float r1 = -r1
            r2 = 1
            r3 = r11[r2]
            float r3 = -r3
            r4 = 2
            r11 = r11[r4]
            float r11 = -r11
            int r5 = (int) r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r6 = (int) r3
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r7 = (int) r11
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8 = 3
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r8[r0] = r5
            r8[r2] = r6
            r8[r4] = r7
            java.lang.String r0 = "mtg handleSensorData lastx:%d,lasty:%d,lastz:%d"
            java.lang.String.format(r0, r8)
            float r0 = r10.o0
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3f
            float r0 = r1 - r0
            float r0 = java.lang.Math.abs(r0)
            int r4 = r10.m0
            float r4 = (float) r4
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L65
        L3f:
            float r0 = r10.oo
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L52
            float r0 = r3 - r0
            float r0 = java.lang.Math.abs(r0)
            int r4 = r10.m0
            float r4 = (float) r4
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L65
        L52:
            float r0 = r10.om
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L76
            float r0 = r11 - r0
            float r0 = java.lang.Math.abs(r0)
            int r2 = r10.m0
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L76
        L65:
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r10.on
            long r6 = r4 - r6
            int r0 = r10.mo
            long r8 = (long) r0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 <= 0) goto L76
            r10.on = r4
        L76:
            r10.o0 = r1
            r10.oo = r3
            r10.om = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.express.n.m.onSensorChanged(android.hardware.SensorEvent):void");
    }

    private m(int i, int i2) {
        this.m0 = i;
        this.mo = i2;
    }
}
