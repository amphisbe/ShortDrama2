package com.smartdigimkt.v3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class k implements SensorEventListener {
    final String a = "ShakeEventListenerImpl";
    com.smartdigimkt.x4.d b;

    public class a implements com.smartdigimkt.x4.a {
        public a() {
        }

        @Override // com.smartdigimkt.x4.a
        public boolean a() {
            return k.this.a();
        }
    }

    public void a(com.smartdigimkt.w6.g gVar) {
        com.smartdigimkt.x4.f fVar = new com.smartdigimkt.x4.f(gVar);
        if (fVar.e() != 1 || fVar.c() == null || fVar.c().size() <= 0) {
            this.b = new com.smartdigimkt.x4.g();
        } else {
            this.b = new com.smartdigimkt.x4.c();
        }
        fVar.toString();
        this.b.getClass();
        this.b.a(new com.smartdigimkt.x4.f(gVar));
        this.b.a(new a());
    }

    public abstract boolean a();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        com.smartdigimkt.x4.d dVar = this.b;
        if (dVar != null) {
            dVar.a(sensorEvent);
        }
    }
}
