package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class OrientationListener implements SensorEventListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Display f6239IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f26346LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Listener[] f6243lliiI1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final float[] f6242ill = new float[16];

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final float[] f6244 = new float[16];

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final float[] f6240L11 = new float[16];

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final float[] f6241LlIl = new float[3];

    public interface Listener {
        void onOrientationChange(float[] fArr, float f);
    }

    public static void Ilil(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final void I1I(float[] fArr) {
        if (!this.f26346LLL) {
            IL1Iii.IL1Iii(this.f6240L11, fArr);
            this.f26346LLL = true;
        }
        float[] fArr2 = this.f6244;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f6244, 0, this.f6240L11, 0);
    }

    public final float IL1Iii(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f6244);
        SensorManager.getOrientation(this.f6244, this.f6241LlIl);
        return this.f6241LlIl[2];
    }

    public final void ILil(float[] fArr, float f) {
        for (Listener listener : this.f6243lliiI1) {
            listener.onOrientationChange(fArr, f);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m5481IL(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 129;
            int i3 = 1;
            if (i == 1) {
                i3 = 129;
                i2 = 2;
            } else if (i == 2) {
                i3 = 130;
            } else {
                if (i != 3) {
                    throw new IllegalStateException();
                }
                i2 = 130;
            }
            float[] fArr2 = this.f6244;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f6244, i2, i3, fArr);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f6242ill, sensorEvent.values);
        m5481IL(this.f6242ill, this.f6239IIiI.getRotation());
        float fIL1Iii = IL1Iii(this.f6242ill);
        Ilil(this.f6242ill);
        I1I(this.f6242ill);
        ILil(this.f6242ill, fIL1Iii);
    }

    public OrientationListener(Display display, Listener... listenerArr) {
        this.f6239IIiI = display;
        this.f6243lliiI1 = listenerArr;
    }
}
