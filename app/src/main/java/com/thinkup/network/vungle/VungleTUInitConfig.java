package com.thinkup.network.vungle;

import com.thinkup.core.api.TUInitConfig;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class VungleTUInitConfig extends TUInitConfig {
    public VungleTUInitConfig(String str) {
        this.paramMap.put("app_id", str);
        this.initMediation = VungleTUInitManager.getInstance();
    }
}
