package com.ruite.ad.utils;

import LiI1III.IL1Iii;
import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ToastUtils {
    private static Toast toast;

    public static void showLong(Context context, CharSequence charSequence) {
        try {
            Toast toast2 = toast;
            if (toast2 != null) {
                toast2.cancel();
            }
            if (context == null || charSequence == null) {
                return;
            }
            Toast toastI1I = IL1Iii.I1I(context, charSequence, 1);
            toast = toastI1I;
            toastI1I.show();
            toast = null;
        } catch (Exception unused) {
        }
    }

    public static void showShort(Context context, int i) {
        try {
            Toast toast2 = toast;
            if (toast2 != null) {
                toast2.cancel();
            }
            if (context == null || i == 0) {
                return;
            }
            Toast toastILil = IL1Iii.ILil(context, i, 0);
            toast = toastILil;
            toastILil.show();
            toast = null;
        } catch (Exception unused) {
        }
    }

    public static void showLong(Context context, int i) {
        try {
            Toast toast2 = toast;
            if (toast2 != null) {
                toast2.cancel();
            }
            if (context == null || i == 0) {
                return;
            }
            Toast toastILil = IL1Iii.ILil(context, i, 1);
            toast = toastILil;
            toastILil.show();
            toast = null;
        } catch (Exception unused) {
        }
    }
}
