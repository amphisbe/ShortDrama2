package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.t;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class d {
    public static String a(String str, t<?> tVar) {
        if (!TextUtils.isEmpty(str) && tVar != null) {
            byte[] bArrB = tVar.b();
            if (bArrB != null && bArrB.length != 0) {
                if (str.endsWith("?")) {
                    return str + new String(bArrB);
                }
                return str + "?" + new String(bArrB);
            }
            return str;
        }
        return "";
    }
}
