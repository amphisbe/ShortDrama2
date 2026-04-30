package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import android.graphics.Bitmap;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Czi {
    public static void gb(int i, Bitmap bitmap, Map<String, String> map) {
        if (bitmap == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        String strGb = gq.gb(bitmap, i);
        map.put("file_type", "png");
        map.put("file_data", strGb);
        com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.pFY.gb().gb(com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.gb.gb().gb(com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.gb.gb().ax() + "/api/ad/union/mediation/adreview_upload/"), map, null, new gb.InterfaceC0332gb() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.utils.Czi.1
        });
    }
}
