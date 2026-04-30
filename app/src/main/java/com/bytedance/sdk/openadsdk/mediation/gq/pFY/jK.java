package com.bytedance.sdk.openadsdk.mediation.gq.pFY;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ixo;
import com.bytedance.sdk.openadsdk.mediation.adr.AdQuality;
import com.bytedance.sdk.openadsdk.mediation.adr.AdQualityConfig;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class jK {

    public static class gb implements com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY {
        private gb() {
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY
        public String ax() {
            return "https://mediation-sg.pangle.io";
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY
        public String gb(String str) {
            return ixo.gb(str);
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gb.pFY
        public Activity pFY() {
            return com.bytedance.sdk.openadsdk.mediation.gq.pFY.pFY.gb().ax();
        }
    }

    public static class ax implements com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb {
        private ax() {
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.ax.gb
        public void gb(String str, Map<String, String> map, Map<String, String> map2, final gb.InterfaceC0332gb interfaceC0332gb) {
            com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK jKVarPFY = com.bytedance.sdk.openadsdk.mediation.cHk.gb.gb().pFY().pFY();
            jKVarPFY.gb(str);
            String strPFY = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().pFY();
            if (!TextUtils.isEmpty(strPFY)) {
                jKVarPFY.gb("X-Tt-Env", strPFY);
                jKVarPFY.gb("x-use-ppe", "1");
            }
            jKVarPFY.gb("User-Agent", com.bytedance.sdk.openadsdk.mediation.ax.pFY.gb);
            if (map2 != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    jKVarPFY.gb(entry.getKey(), entry.getValue());
                }
            }
            if (map != null) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    try {
                        jSONObject.putOpt(entry2.getKey(), entry2.getValue());
                    } catch (Throwable unused) {
                    }
                }
                try {
                    jKVarPFY.pFY(com.bytedance.sdk.openadsdk.mediation.Is.pFY.gb(jSONObject).toString());
                } catch (Throwable unused2) {
                }
            }
            jKVarPFY.gb(new com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.pFY.jK.ax.1
                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, IOException iOException) {
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY pfy, com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax axVar) {
                    if (interfaceC0332gb != null) {
                        try {
                            com.bytedance.sdk.openadsdk.mediation.Is.pFY.pFY(PangleNetworkBridge.jsonObjectInit(axVar.gb()));
                        } catch (Throwable unused3) {
                        }
                    }
                }
            });
        }
    }

    public static class gq implements com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.pFY {
        private gq() {
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.pFY
        public JSONObject gb() {
            try {
                return com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().CJb();
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static class pFY implements com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY.pFY {
        private pFY() {
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adr.gb.pFY.pFY
        public void gb(String str, JSONObject jSONObject) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.gb gbVarGb = com.bytedance.sdk.openadsdk.mediation.Ofk.gb.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY().gb(str), jSONObject);
            com.bytedance.sdk.openadsdk.mediation.jK.gb.ax axVar = new com.bytedance.sdk.openadsdk.mediation.jK.gb.ax(gbVarGb.gb, gbVarGb);
            axVar.gb((byte) 3);
            axVar.pFY((byte) 2);
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.gb(axVar);
        }
    }

    private static AdQualityConfig pFY() {
        return new AdQualityConfig().setAppId(com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().jK()).setDebug(com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY()).setAppInfo(new gb()).setSettingProvider(new gq()).setNetSender(new ax()).setEventUploader(new pFY());
    }

    public static void gb() {
        AdQuality.init(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), pFY());
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.pFY.gb().pFY();
    }
}
