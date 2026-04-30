package com.bytedance.sdk.openadsdk.mediation.adr.gq.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    private static final Map<String, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb> gb = new ConcurrentHashMap();

    public static void gb() {
        Map<String, com.bytedance.sdk.openadsdk.mediation.adr.gq.gb> map = gb;
        map.put(PAGMConst.ADN_NAME_LIFTOFF, new Ofk());
        map.put(PAGMConst.ADN_NAME_LINE, new Czi());
        map.put("admob", new jK());
        map.put(PAGMConst.ADN_NAME_APPLOVIN, new cHk());
    }

    public static com.bytedance.sdk.openadsdk.mediation.adr.gq.gb gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return gb.get(str);
    }
}
