package com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad;

import android.util.ArrayMap;
import com.vungle.ads.BaseAd;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MediaExtra {
    public static Map<String, Object> extra(BaseAd baseAd) {
        ArrayMap arrayMap = new ArrayMap();
        if (baseAd != null) {
            arrayMap.put("raw_adn_ad_obj", baseAd);
        }
        return arrayMap;
    }
}
