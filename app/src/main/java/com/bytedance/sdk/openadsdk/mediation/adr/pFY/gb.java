package com.bytedance.sdk.openadsdk.mediation.adr.pFY;

import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.adr.AdQualityConfig;
import com.bytedance.sdk.openadsdk.mediation.adr.gq.ax;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    public static void gb(Context context, AdQualityConfig adQualityConfig) {
        if (adQualityConfig == null || context == null) {
            return;
        }
        cHk.gb = context;
        cHk.pFY = adQualityConfig.debug;
        cHk.ax = adQualityConfig.appId;
        cHk.gq = adQualityConfig.netSender;
        cHk.jK = adQualityConfig.eventUploader;
        cHk.cHk = adQualityConfig.settingProvider;
        cHk.Czi = adQualityConfig.appInfo;
        ax.gb();
    }
}
