package org.greenrobot.greendao;

import android.util.Log;

/* JADX INFO: renamed from: org.greenrobot.greendao.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL {
    public static int I1I(String str) {
        return Log.w("greenDAO", str);
    }

    public static int IL1Iii(String str) {
        return Log.d("greenDAO", str);
    }

    public static int ILil(String str, Throwable th) {
        return Log.e("greenDAO", str, th);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m15325IL(String str, Throwable th) {
        return Log.w("greenDAO", str, th);
    }
}
