package com.smartdigimkt.x4;

import android.hardware.SensorEvent;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class b implements d {
    protected final int a = 0;
    protected final int b = 1;
    protected final int c = 2;
    private float d = 0.0f;
    private float e = 0.0f;
    private float f = 0.0f;

    public void b(SensorEvent sensorEvent) {
        try {
            float[] fArr = sensorEvent.values;
            if (Math.abs(fArr[0]) > this.d) {
                this.d = Math.abs(fArr[0]);
            }
            if (Math.abs(fArr[1]) > this.e) {
                this.e = Math.abs(fArr[1]);
            }
            if (Math.abs(fArr[2]) > this.f) {
                this.f = Math.abs(fArr[2]);
            }
        } catch (Throwable unused) {
        }
    }

    public void c() {
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 0.0f;
    }

    public float[] a() {
        try {
            return new float[]{this.d, this.e, this.f};
        } catch (Throwable unused) {
            return null;
        }
    }

    public void b() {
        com.smartdigimkt.t4.a.a().a(a());
    }
}
