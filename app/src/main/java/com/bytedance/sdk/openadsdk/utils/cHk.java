package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class cHk {
    public static String gb(String str) {
        if (!com.bytedance.sdk.component.utils.kf.gq() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.LQ lq = new com.bytedance.sdk.openadsdk.core.model.LQ(com.bytedance.sdk.openadsdk.core.id.pFY().pn());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = lq.pFY().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append("&");
                    sb.append(lq.gb());
                } else {
                    sb.append("?");
                    sb.append(lq.gb());
                }
            }
        }
        return sb.toString();
    }
}
