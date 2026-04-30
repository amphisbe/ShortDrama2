package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class nU {
    private static final Map<String, nU> gb = new HashMap();
    private SharedPreferences pFY;

    public static nU gb(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, nU> map = gb;
        nU nUVar = map.get(str);
        if (nUVar != null) {
            return nUVar;
        }
        synchronized (nU.class) {
            if (nUVar == null) {
                try {
                    nUVar = new nU(str, com.bytedance.sdk.openadsdk.core.ZMn.gb());
                } catch (Throwable th) {
                    throw th;
                }
            }
            map.put(str, nUVar);
        }
        return nUVar;
    }

    private nU(String str, Context context) {
        if (context != null) {
            this.pFY = context.getSharedPreferences(str, 0);
        }
    }

    public String gb(String str, String str2) {
        try {
            return this.pFY.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void gb(String str) {
        try {
            this.pFY.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
