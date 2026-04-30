package com.bytedance.sdk.openadsdk.Is.gb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.openadsdk.core.nU;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private final String gb;
    private final nU pFY;

    public static void gb(ZMn zMn, nU nUVar) {
        zMn.gb("appInfo", new Czi("appInfo", nUVar));
        zMn.gb("adInfo", new Czi("adInfo", nUVar));
        zMn.gb("sendLog", new Czi("sendLog", nUVar));
        zMn.gb("playable_style", new Czi("playable_style", nUVar));
        zMn.gb("getTemplateInfo", new Czi("getTemplateInfo", nUVar));
        zMn.gb("getTeMaiAds", new Czi("getTeMaiAds", nUVar));
        zMn.gb("isViewable", new Czi("isViewable", nUVar));
        zMn.gb("getScreenSize", new Czi("getScreenSize", nUVar));
        zMn.gb("getCloseButtonInfo", new Czi("getCloseButtonInfo", nUVar));
        zMn.gb("getVolume", new Czi("getVolume", nUVar));
        zMn.gb("removeLoading", new Czi("removeLoading", nUVar));
        zMn.gb("sendReward", new Czi("sendReward", nUVar));
        zMn.gb("subscribe_app_ad", new Czi("subscribe_app_ad", nUVar));
        zMn.gb("download_app_ad", new Czi("download_app_ad", nUVar));
        zMn.gb("cancel_download_app_ad", new Czi("cancel_download_app_ad", nUVar));
        zMn.gb("unsubscribe_app_ad", new Czi("unsubscribe_app_ad", nUVar));
        zMn.gb("landscape_click", new Czi("landscape_click", nUVar));
        zMn.gb("clickEvent", new Czi("clickEvent", nUVar));
        zMn.gb("renderDidFinish", new Czi("renderDidFinish", nUVar));
        zMn.gb("dynamicTrack", new Czi("dynamicTrack", nUVar));
        zMn.gb("skipVideo", new Czi("skipVideo", nUVar));
        zMn.gb("muteVideo", new Czi("muteVideo", nUVar));
        zMn.gb("changeVideoState", new Czi("changeVideoState", nUVar));
        zMn.gb("getCurrentVideoState", new Czi("getCurrentVideoState", nUVar));
        zMn.gb("send_temai_product_ids", new Czi("send_temai_product_ids", nUVar));
        zMn.gb("getMaterialMeta", new Czi("getMaterialMeta", nUVar));
        zMn.gb("endcard_load", new Czi("endcard_load", nUVar));
        zMn.gb("pauseWebView", new Czi("pauseWebView", nUVar));
        zMn.gb("pauseWebViewTimers", new Czi("pauseWebViewTimers", nUVar));
        zMn.gb("webview_time_track", new Czi("webview_time_track", nUVar));
        zMn.gb("openPrivacy", new Czi("openPrivacy", nUVar));
        zMn.gb("openAdLandPageLinks", new Czi("openAdLandPageLinks", nUVar));
        zMn.gb("getNativeSiteCustomData", new Czi("getNativeSiteCustomData", nUVar));
        zMn.gb("close", new Czi("close", nUVar));
    }

    public Czi(String str, nU nUVar) {
        this.pFY = nUVar;
        this.gb = str;
    }

    @Override // com.bytedance.sdk.component.gb.jK
    @Nullable
    public JSONObject gb(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        nU.pFY pfy = new nU.pFY();
        pfy.gb = NotificationCompat.CATEGORY_CALL;
        pfy.ax = this.gb;
        pfy.gq = jSONObject;
        return this.pFY.gb(pfy, 3);
    }
}
