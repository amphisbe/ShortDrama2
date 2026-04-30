package com.bytedance.sdk.openadsdk.CJb;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LQ {
    public static WeakReference<gb> gb;
    protected static final float[] pFY = new float[3];
    protected static final float[] ax = new float[3];
    protected static final float[] gq = new float[9];
    protected static final float[] jK = new float[3];

    public static void gb(Context context, SensorEventListener sensorEventListener) {
    }

    public static void ax(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<gb> weakReference = gb;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            Czi.gb("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    public static void gb(gb gbVar) {
        gb = new WeakReference<>(gbVar);
    }

    public static void gq(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<gb> weakReference = gb;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            Czi.gb("SensorHub", "startListenRotationVector err", th);
        }
    }

    public static void pFY(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<gb> weakReference = gb;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            Czi.gb("SensorHub", "startListenGyroscope error", th);
        }
    }

    public static void gb(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<gb> weakReference = gb;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            Czi.gb("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void gb(Context context, long j) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
    }
}
