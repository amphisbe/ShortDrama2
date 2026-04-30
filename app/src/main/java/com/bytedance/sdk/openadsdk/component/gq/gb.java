package com.bytedance.sdk.openadsdk.component.gq;

import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.pst;
import com.bytedance.sdk.openadsdk.kf.ax;
import com.bytedance.sdk.openadsdk.kf.gb.gq;
import com.bytedance.sdk.openadsdk.kf.pFY;
import com.bytedance.sdk.openadsdk.utils.Xia;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    public static void gb(final int i, final int i2) {
        ax.gb("openad_load_ad_timeout", false, new pFY() { // from class: com.bytedance.sdk.openadsdk.component.gq.gb.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i);
                jSONObject.put("user_timeout_time", i2);
                return gq.pFY().gb("openad_load_ad_timeout").pFY(jSONObject.toString());
            }
        });
    }

    public static void pFY(bwT bwt) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", bwT.jK(bwt) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            CJb.gb("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.gq.ax.gq(bwt, "cache_loss", jSONObject);
    }

    public static void gb(bwT bwt, int i, int i2, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            gb(jSONObject, bwt);
            jSONObject.put("openad_creative_type", bwT.jK(bwt) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", f);
            com.bytedance.sdk.openadsdk.gq.ax.gb(jSONObject, i2, i);
        } catch (JSONException e) {
            CJb.gb("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "skip", i, jSONObject);
    }

    public static void pFY(bwT bwt, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", bwt.hZZ().jK());
            jSONObject.put("video_duration", bwt.hZZ().cHk());
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "download_video_duration", j, jSONObject);
    }

    public static void gb(bwT bwt, long j, float f, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            gb(jSONObject, bwt);
            jSONObject.put("openad_creative_type", bwT.jK(bwt) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d = f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", f);
            }
        } catch (JSONException e) {
            CJb.gb("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.gq.ax.gq(bwt, "destroy", jSONObject);
    }

    public static void gb(bwT bwt) {
        com.bytedance.sdk.openadsdk.gq.ax.gq(bwt, "cache_expire", (JSONObject) null);
    }

    public static void gb(bwT bwt, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "download_image_duration", j, jSONObject);
    }

    public static void gb(bwT bwt, int i, pst pstVar) {
        JSONObject jSONObject = new JSONObject();
        long jCHk = 0;
        try {
            jSONObject.put("openad_creative_type", bwT.jK(bwt) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i);
            if (pstVar != null) {
                pstVar.pFY(Xia.pFY());
                gb(jSONObject, bwt);
                jSONObject.put("client_start_time", pstVar.pFY());
                jSONObject.put("sever_time", pstVar.gq());
                jSONObject.put("network_time", pstVar.ax());
                jSONObject.put("client_end_time", pstVar.jK());
                jSONObject.put("download_resource_duration", pstVar.Czi());
                jSONObject.put("resource_source", pstVar.Ofk());
                jSONObject.put("is_bidding", pstVar.gb ? 1 : 0);
                if (pstVar.gb) {
                    jSONObject.put("load_wait_time", pstVar.pFY);
                }
                jCHk = pstVar.cHk();
            }
        } catch (JSONException e) {
            CJb.gb("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "load_net_duration", jCHk, jSONObject);
    }

    public static void gb(bwT bwt, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            gb(jSONObject, bwt);
            jSONObject.put("openad_creative_type", bwT.jK(bwt) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            CJb.ax("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "load_cache_duration", j, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void gb(org.json.JSONObject r1, com.bytedance.sdk.openadsdk.core.model.bwT r2) {
        /*
            java.lang.String r0 = "is_icon_only"
            if (r2 == 0) goto Lc
            boolean r2 = r2.lw()     // Catch: org.json.JSONException -> L11
            if (r2 == 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L11
            return
        L11:
            r1 = move-exception
            java.lang.String r2 = "TTAppOpenAdReport"
            java.lang.String r1 = r1.getMessage()
            com.bytedance.sdk.component.utils.CJb.ax(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.gq.gb.gb(org.json.JSONObject, com.bytedance.sdk.openadsdk.core.model.bwT):void");
    }
}
