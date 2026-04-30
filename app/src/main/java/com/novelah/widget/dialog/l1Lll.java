package com.novelah.widget.dialog;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class l1Lll {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static L11 f29026IL1Iii;

    public static void IL1Iii() {
        try {
            L11 l112 = f29026IL1Iii;
            if (l112 != null && l112.isShowing()) {
                f29026IL1Iii.dismiss();
            }
        } catch (Exception unused) {
        } finally {
            f29026IL1Iii = null;
        }
    }

    public static void I1I(Context context, int i) {
        if (context == null) {
            return;
        }
        m8791IL(context, context.getResources().getString(i), true);
    }

    public static boolean ILil() {
        L11 l112 = f29026IL1Iii;
        return l112 == null || !l112.isShowing();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8791IL(Context context, String str, boolean z) {
        try {
            if (!ILil()) {
                IL1Iii();
            }
            L11 l112 = new L11(context, str, z);
            f29026IL1Iii = l112;
            l112.show();
        } catch (Exception unused) {
        }
    }
}
