package com.blankj.utilcode.util;

import android.app.Activity;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IL1Iii {
    public static boolean ILil(Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static Activity IL1Iii() {
        return I11L.Lil();
    }
}
