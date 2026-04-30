package com.bytedance.sdk.openadsdk.mediation.gq.pFY;

import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adr.AdQuality;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class Czi {
    public static void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = axVar.jK();
        Is isGq = axVar.gq();
        PAGMBaseAd pAGMBaseAdCzi = axVar.Czi();
        String strGb = pfyJK.gb();
        JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY().gb(isGq, pfyJK, axVar, new JSONObject()).gb("is_repeat", Integer.valueOf(z ? 1 : 0)).gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar2 = new com.bytedance.sdk.openadsdk.mediation.adr.ax.ax();
        axVar2.gb(jSONObjectGb);
        if (pAGMBaseAdCzi != null) {
            axVar2.gb(pAGMBaseAdCzi.getMediaExtraInfo());
        }
        AdQuality.onAdnShowActivity(strGb, axVar2);
    }

    public static void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = axVar.jK();
        Is isGq = axVar.gq();
        PAGMBaseAd pAGMBaseAdCzi = axVar.Czi();
        String strGb = pfyJK.gb();
        JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY().gb(isGq, pfyJK, axVar, new JSONObject()).gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        com.bytedance.sdk.openadsdk.mediation.adr.ax.ax axVar2 = new com.bytedance.sdk.openadsdk.mediation.adr.ax.ax();
        axVar2.gb(jSONObjectGb);
        if (pAGMBaseAdCzi != null) {
            axVar2.gb(pAGMBaseAdCzi.getMediaExtraInfo());
        }
        AdQuality.onAdnCloseActivity(strGb, axVar2);
    }
}
