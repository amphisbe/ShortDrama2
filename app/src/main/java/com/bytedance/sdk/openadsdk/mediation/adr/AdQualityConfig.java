package com.bytedance.sdk.openadsdk.mediation.adr;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Keep
public class AdQualityConfig {
    public boolean debug = false;
    public String appId = "";
    public gb netSender = null;
    public pFY eventUploader = null;
    public com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.pFY settingProvider = null;
    public com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY appInfo = null;

    public AdQualityConfig setAppId(String str) {
        this.appId = str;
        return this;
    }

    public AdQualityConfig setAppInfo(com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY pfy) {
        this.appInfo = pfy;
        return this;
    }

    public AdQualityConfig setDebug(boolean z) {
        this.debug = z;
        return this;
    }

    public AdQualityConfig setEventUploader(pFY pfy) {
        this.eventUploader = pfy;
        return this;
    }

    public AdQualityConfig setNetSender(gb gbVar) {
        this.netSender = gbVar;
        return this;
    }

    public AdQualityConfig setSettingProvider(com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.pFY pfy) {
        this.settingProvider = pfy;
        return this;
    }
}
