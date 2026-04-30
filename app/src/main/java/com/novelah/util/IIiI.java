package com.novelah.util;

import android.app.Activity;
import android.view.View;

/* JADX INFO: renamed from: com.novelah.util.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IIiI {
    public static void Ilil(Activity activity) {
        IL1Iii(activity, 4);
    }

    public static void I1I(Activity activity) {
        m8520IL(activity, 5380);
    }

    public static void ILil(Activity activity) {
        m8520IL(activity, 4866);
    }

    public static void IL1Iii(Activity activity, int i) {
        View decorView = activity.getWindow().getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8520IL(Activity activity, int i) {
        View decorView = activity.getWindow().getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }
}
