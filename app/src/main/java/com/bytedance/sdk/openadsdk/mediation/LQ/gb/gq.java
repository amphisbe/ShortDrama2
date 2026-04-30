package com.bytedance.sdk.openadsdk.mediation.LQ.gb;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq extends ax {
    private static volatile gq UF;
    private int Xia = 100;
    private int iwK = 1;
    private int Lb = 0;
    private long Dy = 120000;

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gq
    public void ax(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.iwK = jSONObject.optInt("event_cache_size", 1);
            int iOptInt = jSONObject.optInt("event_batch_size", 100);
            this.Xia = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.Xia = 100;
            }
            this.Lb = jSONObject.optInt("event_send_type", 0);
            long jOptLong = jSONObject.optLong("event_routine_interval", 120000L);
            this.Dy = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.Dy = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(jSONObject.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb(jSONObject.optInt("if_use_new_loglib", 1));
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("TTSETTING", "save--mEventBatchSize=" + this.Xia + ",mEventSendType=" + this.Lb + ", routineInterval=" + this.Dy);
            this.gb.gb("tt_app_common_config", jSONObject.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax, com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(JSONObject jSONObject, boolean z) throws Throwable {
        super.gb(jSONObject, z);
        int iOptInt = jSONObject.optInt("use_new_sdk_init", 0);
        boolean zOptBoolean = jSONObject.optBoolean("is_new_mediation", false);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().gb("use_new_sdk_init", iOptInt);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().gb("is_new_mediation", zOptBoolean);
        if (iOptInt == 0) {
            com.bytedance.sdk.openadsdk.mediation.LQ.gq.gb.oD().gb(jSONObject, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gq
    public long gq() {
        return this.Dy;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public boolean jK() {
        return gb.gb().jK();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public void pFY(JSONObject jSONObject) {
        pFY.gq().pFY(jSONObject);
    }

    private void nU() throws JSONException {
        String strPFY = this.gb.pFY("tt_app_common_config");
        if (!TextUtils.isEmpty(strPFY)) {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
            this.iwK = jSONObjectJsonObjectInit.optInt("event_cache_size", 1);
            int iOptInt = jSONObjectJsonObjectInit.optInt("event_batch_size", 100);
            this.Xia = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.Xia = 100;
            }
            this.Lb = jSONObjectJsonObjectInit.optInt("event_send_type", 0);
            long jOptLong = jSONObjectJsonObjectInit.optLong("event_routine_interval", 120000L);
            this.Dy = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.Dy = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(jSONObjectJsonObjectInit.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb(jSONObjectJsonObjectInit.optInt("if_use_new_loglib", 1));
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("TTSETTING", "load--mEventBatchSize=" + this.Xia + ",mEventSendType=" + this.Lb + ", routineInterval=" + this.Dy);
    }

    public static gq oD() {
        if (UF == null) {
            synchronized (gq.class) {
                try {
                    if (UF == null) {
                        UF = new gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return UF;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY.pFY
    public String MW() {
        if (this.pFY == null) {
            this.pFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ().pFY(DownloadModel.ETAG);
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax
    public void gq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.lw = Boolean.valueOf(com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(jSONObject, com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax()));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax
    public void jK(JSONObject jSONObject) {
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null) {
                    gb(jSONObjectOptJSONObject, (String) null);
                    com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ().gb("perf_con", jSONObjectOptJSONObject.toString());
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb pFY(String str) {
        return pFY.gq().pFY(str);
    }

    private gq() {
        this.gb = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY
    public void a_(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().a_(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY() {
        return pFY.gq().pFY();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.gb.ax, com.bytedance.sdk.openadsdk.mediation.gq.Is.gb
    public void gb(boolean z) throws Throwable {
        if (cHk()) {
            return;
        }
        pFY.gq().jK();
        nU();
        com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().pFY();
        jK.gb().pFY();
        gb.gb().pFY();
        super.gb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public boolean ax() {
        return pFY.gq().ax();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK ax(String str) {
        return gb.gb().ax(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public void gb(JSONArray jSONArray) {
        gb.gb().gb(jSONArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.ax
    public void gb() {
        pFY.gq().gb();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2) {
        gb.gb().gb(axVar, axVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.LQ.pFY
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax gb(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().gb(str);
    }
}
