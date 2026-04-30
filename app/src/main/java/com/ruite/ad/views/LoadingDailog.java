package com.ruite.ad.views;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LoadingDailog {
    private static CustomDialog pd;

    public static void dismiss() {
        try {
            CustomDialog customDialog = pd;
            if (customDialog != null && customDialog.isShowing()) {
                pd.dismiss();
            }
        } catch (Exception unused) {
        } finally {
            pd = null;
        }
    }

    public static void show(Context context, String str) {
        show(context, str, true);
    }

    public static boolean isDismiss() {
        CustomDialog customDialog = pd;
        return customDialog == null || !customDialog.isShowing();
    }

    public static void show(Context context, String str, boolean z) {
        try {
            if (!isDismiss()) {
                dismiss();
            }
            CustomDialog customDialog = new CustomDialog(context, str, z);
            pd = customDialog;
            customDialog.show();
        } catch (Exception unused) {
        }
    }

    public static void show(Context context, int i) {
        if (context == null) {
            return;
        }
        show(context, context.getResources().getString(i), true);
    }
}
