package com.bytedance.sdk.openadsdk.mediation.adr.collect;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.gq.ax;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.jK;
import okhttp3.Response;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Keep
public class VungleCollector {
    private static final String TAG = "Vungle";

    private static boolean enable() {
        return gb.gb(PAGMConst.ADN_NAME_LIFTOFF);
    }

    public static void BidPayload_gzipDecode(String str) {
        jK.gq();
        if (enable()) {
            ax.gb(PAGMConst.ADN_NAME_LIFTOFF, str);
        }
    }

    public static void JsonConverter_convert(String str) {
        jK.gq();
        if (enable()) {
            ax.gb(PAGMConst.ADN_NAME_LIFTOFF, str);
        }
    }

    public static void OkHttpCall_parseResponse(Response response) {
        jK.gq();
    }
}
