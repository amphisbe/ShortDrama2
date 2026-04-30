package com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq extends com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb {
    private int Lb = 100;
    private int Dy = 1;
    private int HzY = 0;
    private long jnv = 120000;

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq ax(String str) {
        return gb.gb().gb(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, Is is) {
        gb.gb().gb(axVar, is);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb pFY(String str) {
        return ax.gb().gb(str);
    }

    private void Wm() {
        try {
            String strPFY = this.gb.pFY("tt_app_common_config");
            if (!TextUtils.isEmpty(strPFY)) {
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
                this.iwK = jSONObjectJsonObjectInit.optJSONObject("ad_review_setting");
                int iOptInt = jSONObjectJsonObjectInit.optInt("event_batch_size", 100);
                this.Lb = iOptInt;
                if (iOptInt <= 0 || iOptInt > 1000) {
                    this.Lb = 100;
                }
                this.HzY = jSONObjectJsonObjectInit.optInt("event_send_type", 0);
                long jOptLong = jSONObjectJsonObjectInit.optLong("event_routine_interval", 120000L);
                this.jnv = jOptLong;
                if (jOptLong < 10000 || jOptLong > 300000) {
                    this.jnv = 120000L;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(jSONObjectJsonObjectInit.optInt("pre_fetch_count", 20));
                boolean zOptBoolean = jSONObjectJsonObjectInit.optBoolean("alternately_send_enable", false);
                this.UF = zOptBoolean;
                if (zOptBoolean) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("alternately_send_list");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (!TextUtils.isEmpty(strOptString)) {
                                arrayList.add(strOptString);
                            }
                        }
                        this.Xia = arrayList;
                    }
                }
            }
            jK.gq("TTSETTING", "load--mEventBatchSize=" + this.Lb + ",mEventSendType=" + this.HzY + ", routineInterval=" + this.jnv);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public String ED() {
        if (this.pFY == null) {
            this.pFY = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ().pFY(DownloadModel.ETAG);
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void Ofk(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.iwK = jSONObject.optJSONObject("ad_review_setting");
            this.Dy = jSONObject.optInt("event_cache_size", 1);
            int iOptInt = jSONObject.optInt("event_batch_size", 100);
            this.Lb = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.Lb = 100;
            }
            this.HzY = jSONObject.optInt("event_send_type", 0);
            long jOptLong = jSONObject.optLong("event_routine_interval", 120000L);
            this.jnv = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.jnv = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(jSONObject.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb(jSONObject.optInt("if_use_new_loglib", 1));
            jK.gq("TTSETTING", "save--mEventBatchSize=" + this.Lb + ",mEventSendType=" + this.HzY + ", routineInterval=" + this.jnv);
            boolean zOptBoolean = jSONObject.optBoolean("alternately_send_enable", false);
            this.UF = zOptBoolean;
            if (zOptBoolean) {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("alternately_send_list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                    this.Xia = arrayList;
                }
            }
            this.gb.gb("tt_app_common_config", jSONObject.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void ax(JSONObject jSONObject) {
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

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public long eo() {
        return this.jnv;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void gb(boolean z) throws Throwable {
        if (gb()) {
            return;
        }
        ax.gb().pFY();
        Wm();
        com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().pFY();
        pFY.gb().pFY();
        gb.gb().pFY();
        super.gb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public Collection<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> pFY(boolean z) {
        return ax.gb().gb(z);
    }

    public gq() {
        this.gb = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void LQ(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().a_(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public boolean bwT() {
        return ax.gb().ax();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax gq(String str) {
        return com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().gb(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void id(JSONObject jSONObject) {
        ax.gb().gb(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public boolean jK(String str) {
        return ax.gb().pFY(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gq
    public void pFY(JSONArray jSONArray) {
        gb.gb().gb(jSONArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.lw = Boolean.valueOf(com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb(jSONObject, com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ()));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb
    public void gb(JSONObject jSONObject, boolean z) throws Throwable {
        super.gb(jSONObject, z);
        int iOptInt = jSONObject.optInt("use_new_sdk_init", 0);
        boolean zOptBoolean = jSONObject.optBoolean("is_new_mediation", false);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().gb("use_new_sdk_init", iOptInt);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().gb("is_new_mediation", zOptBoolean);
        if (iOptInt == 0) {
            new com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb().gb(jSONObject, z);
        }
    }
}
