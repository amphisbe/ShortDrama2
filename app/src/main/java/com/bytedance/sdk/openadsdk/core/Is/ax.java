package com.bytedance.sdk.openadsdk.core.Is;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax {
    public static String gb(String str) {
        return TextUtils.isEmpty(str) ? str : gb(Db.Bt().Kj(), str);
    }

    public static String gb(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.startsWith(d.v) || str2.startsWith(d.u)) {
            return str2;
        }
        if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
            return str + "/static/" + str2;
        }
        return str + "static/" + str2;
    }
}
