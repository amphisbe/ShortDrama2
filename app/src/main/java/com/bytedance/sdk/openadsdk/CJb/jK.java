package com.bytedance.sdk.openadsdk.CJb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK {
    public static int Czi = 1;
    public static int Is = 16;
    public static int LQ = 8;
    public static int Ofk = 2;
    public static int Rct = 32;
    protected static int ax = 1;
    public static int cHk = 0;
    protected static String gb = "images";
    protected static int gq = 30;
    public static int id = 4;
    protected static long jK = 15360;
    protected static String pFY;

    public static boolean gb(Context context, String str) {
        return false;
    }

    public static boolean pFY(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static Bitmap gb(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static float pFY(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static boolean gb(Context context, int i) {
        boolean zGb;
        boolean zGb2;
        if (cHk == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                zGb = gb(context, "android.permission.READ_MEDIA_IMAGES");
                zGb2 = true;
            } else {
                zGb = gb(context, "android.permission.READ_EXTERNAL_STORAGE");
                zGb2 = gb(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean zGb3 = gb(context, "android.permission.CAMERA");
            boolean zGb4 = gb(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (zGb && zGb2) {
                cHk |= Czi;
            }
            if (zGb3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                cHk |= Ofk;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                cHk |= id;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                cHk |= LQ;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                cHk |= Is;
            }
            if (zGb4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                cHk |= Rct;
            }
        }
        return (cHk & i) != 0;
    }

    public static boolean gb(Context context) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            z = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        } else {
            z = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z2 = false;
            }
            return !z2 && z;
        }
        z2 = true;
        if (z2) {
        }
    }
}
