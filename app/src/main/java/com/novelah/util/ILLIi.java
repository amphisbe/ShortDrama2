package com.novelah.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;

/* JADX INFO: renamed from: com.novelah.util.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILLIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Toast f28863IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Handler f28864ILil = new Handler(Looper.getMainLooper());

    public static void I1I(Context context, CharSequence charSequence) {
        try {
            Toast toast = f28863IL1Iii;
            if (toast != null) {
                toast.cancel();
            }
            if (context == null || charSequence == null) {
                return;
            }
            Toast toastI1I = LiI1III.IL1Iii.I1I(context, charSequence, 1);
            f28863IL1Iii = toastI1I;
            toastI1I.show();
            f28863IL1Iii = null;
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void IL1Iii() {
        Toast toast = f28863IL1Iii;
        if (toast != null) {
            toast.cancel();
            f28863IL1Iii = null;
        }
    }

    public static void ILil(Context context, int i) {
        try {
            Toast toast = f28863IL1Iii;
            if (toast != null) {
                toast.cancel();
            }
            if (context == null || i == 0) {
                return;
            }
            Toast toastILil = LiI1III.IL1Iii.ILil(context, i, 1);
            f28863IL1Iii = toastILil;
            toastILil.show();
            f28863IL1Iii = null;
        } catch (Exception unused) {
        }
    }

    public static void Ilil(Context context, CharSequence charSequence) {
        try {
            Toast toast = f28863IL1Iii;
            if (toast != null) {
                toast.cancel();
            }
            if (context == null || charSequence == null) {
                return;
            }
            Toast toastI1I = LiI1III.IL1Iii.I1I(context, charSequence, 0);
            f28863IL1Iii = toastI1I;
            toastI1I.show();
            f28863IL1Iii = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8521IL(Context context, String str) {
        try {
            f28864ILil.removeCallbacksAndMessages(null);
            Toast toast = f28863IL1Iii;
            if (toast != null) {
                toast.cancel();
            }
            if (context == null || str == null || TextUtils.isEmpty(str)) {
                return;
            }
            Toast toastI1I = LiI1III.IL1Iii.I1I(context.getApplicationContext(), str, 1);
            f28863IL1Iii = toastI1I;
            toastI1I.setGravity(48, 0, context.getResources().getDimensionPixelOffset(2131165463));
            f28863IL1Iii.show();
            f28864ILil.postDelayed(new Runnable() { // from class: com.novelah.util.I1L丨11L
                @Override // java.lang.Runnable
                public final void run() {
                    ILLIi.IL1Iii();
                }
            }, 5000L);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m8522lLi1LL(Context context, int i) {
        try {
            Toast toast = f28863IL1Iii;
            if (toast != null) {
                toast.cancel();
            }
            if (context == null || i == 0) {
                return;
            }
            Toast toastILil = LiI1III.IL1Iii.ILil(context, i, 0);
            f28863IL1Iii = toastILil;
            toastILil.show();
            f28863IL1Iii = null;
        } catch (Exception unused) {
        }
    }
}
