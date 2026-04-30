package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    public static void gb(Context context, String str, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            gb.gb(context).gb().gb(str, (String) null, list);
        } catch (Throwable unused) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("insert ignore");
        }
    }

    public static int gb(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("DBMultiUtils  delete start");
            return gb.gb(context).gb().gb(str, str2, strArr);
        } catch (Throwable unused) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("delete ignore");
            return 0;
        }
    }

    public static Cursor gb(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return gb.gb(context).gb().gb(str, strArr, str2, strArr2, null, null, str5);
        } catch (Throwable unused) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("query ignore");
            return null;
        }
    }

    public static void gb(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            gb.gb(context).gb().gb(Uri.decode(str));
        } catch (Throwable unused) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("execSQL ignore");
        }
    }
}
