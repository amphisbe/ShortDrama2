package com.novelah.util;

import android.content.Context;
import android.graphics.Point;
import android.os.Environment;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.novelah.util.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class lIlii {
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m8548IiL(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.x;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m8549iILLL1(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.y;
    }

    public static int I1I(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static float IL1Iii(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static int ILil(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static long Ilil() {
        return Environment.getDataDirectory().getFreeSpace() / org.apache.commons.io.FileUtils.ONE_GB;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m8547IL(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m8550lLi1LL() {
        return Environment.getDataDirectory().getTotalSpace() / org.apache.commons.io.FileUtils.ONE_GB;
    }
}
