package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq {
    public static Bitmap gb(Bitmap bitmap, int i, int i2, boolean z) {
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            try {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                if (z && !bitmap.isRecycled() && bitmapCreateScaledBitmap != bitmap) {
                    try {
                        bitmap.recycle();
                    } catch (Throwable unused) {
                    }
                }
                return bitmapCreateScaledBitmap;
            } catch (Throwable unused2) {
            }
        }
        return bitmap;
    }

    public static byte[] pFY(Bitmap bitmap, int i) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (i < 0) {
            i = 0;
        }
        if (i > 100) {
            i = 100;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                gb(byteArrayOutputStream);
                return byteArray;
            } catch (Throwable unused) {
                gb(byteArrayOutputStream);
                return null;
            }
        } catch (Throwable unused2) {
            byteArrayOutputStream = null;
        }
    }

    public static String gb(Bitmap bitmap, int i) {
        try {
            return Base64.encodeToString(pFY(bitmap, i), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void gb(Closeable... closeableArr) {
        if (closeableArr != null) {
            for (Closeable closeable : closeableArr) {
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
