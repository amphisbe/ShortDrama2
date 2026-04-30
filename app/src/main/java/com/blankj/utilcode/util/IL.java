package com.blankj.utilcode.util;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.iIlLiL;

/* JADX INFO: renamed from: com.blankj.utilcode.util.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL {
    public static void registerAppStatusChangedListener(@NonNull iIlLiL.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        I11L.addOnAppStatusChangedListener(iL1Iii);
    }

    public static void unregisterAppStatusChangedListener(@NonNull iIlLiL.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        I11L.removeOnAppStatusChangedListener(iL1Iii);
    }

    public static String I1I() {
        return m4122IL(iIlLiL.IL1Iii().getPackageName());
    }

    public static int IL1Iii() {
        return ILil(iIlLiL.IL1Iii().getPackageName());
    }

    public static int ILil(String str) {
        if (I11L.iIi1(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = iIlLiL.IL1Iii().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m4122IL(String str) {
        if (I11L.iIi1(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = iIlLiL.IL1Iii().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }
}
