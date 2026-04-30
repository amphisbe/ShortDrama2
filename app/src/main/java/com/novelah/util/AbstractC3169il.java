package com.novelah.util;

import com.example.mvvm.tools.LogUtil;

/* JADX INFO: renamed from: com.novelah.util.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3169il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static int f28914I1I = -1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static long f28915IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static long f28916ILil = 1500;

    public static boolean IL1Iii() {
        return m8567IL(-1, 400L);
    }

    public static boolean ILil() {
        return m8567IL(-1, f28916ILil);
    }

    public static boolean I1I(int i) {
        return m8567IL(i, f28916ILil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m8567IL(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - f28915IL1Iii;
        LogUtil.INSTANCE.e("timeD:" + j2);
        if (f28914I1I == i && f28915IL1Iii > 0 && j2 < j) {
            return true;
        }
        f28915IL1Iii = jCurrentTimeMillis;
        f28914I1I = i;
        return false;
    }
}
