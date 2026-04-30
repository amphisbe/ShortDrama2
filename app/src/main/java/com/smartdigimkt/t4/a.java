package com.smartdigimkt.t4;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private static volatile a e;
    private final String a = a.class.getSimpleName();
    private SensorManager b;
    Sensor c;
    private float[] d;

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                try {
                    if (e == null) {
                        e = new a();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public void b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.b;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
                sensorEventListener.hashCode();
            } catch (Throwable unused) {
            }
        }
    }

    public boolean c() {
        return this.c != null;
    }

    private a() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (contextK != null) {
            try {
                if (this.b == null) {
                    this.b = (SensorManager) contextK.getSystemService("sensor");
                }
                if (this.c == null) {
                    this.c = this.b.getDefaultSensor(1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized float[] b() {
        return this.d;
    }

    public void a(SensorEventListener sensorEventListener) {
        try {
            this.b.registerListener(sensorEventListener, this.c, 2);
            sensorEventListener.hashCode();
        } catch (Throwable unused) {
        }
    }

    public synchronized void a(float[] fArr) {
        this.d = fArr;
    }
}
