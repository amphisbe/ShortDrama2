package com.example.mvvm.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.example.mvvm.utils.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f25047IL1Iii = "msg_push";

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static SharedPreferences f25048ILil;

    public static synchronized SharedPreferences IL1Iii(Context context) {
        try {
            if (f25048ILil == null) {
                f25048ILil = context.getSharedPreferences(f25047IL1Iii, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25048ILil;
    }

    public static void I1I(Context context, String str, long j) {
        try {
            IL1Iii(context).edit().putLong(str, j).commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String ILil(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesIL1Iii = IL1Iii(context);
        if (sharedPreferencesIL1Iii != null) {
            return sharedPreferencesIL1Iii.getString(str, str2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m4431IL(Context context, String str, String str2) {
        try {
            IL1Iii(context).edit().putString(str, str2).commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
