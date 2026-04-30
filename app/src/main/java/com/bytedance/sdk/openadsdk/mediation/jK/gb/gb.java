package com.bytedance.sdk.openadsdk.mediation.jK.gb;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb implements com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax {
    public com.bytedance.sdk.openadsdk.mediation.Ofk.ax.gb<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> gb;
    private static final Handler pFY = new Handler(com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY());
    private static final Runnable ax = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.jK.gb.gb.3
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.ax();
            gb.gb();
        }
    };

    private void pFY(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    gb(jSONObjectOptJSONObject, i, j, i2, jSONObject2 != null ? jSONObject2.optJSONObject("params") : null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax
    public void gb(final List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, final com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY pfy) {
        if (list == null || list.size() <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final ArrayList arrayList = new ArrayList();
        Iterator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> it = list.iterator();
        JSONObject jSONObjectCzi = null;
        int i = 0;
        while (true) {
            JSONObject jSONObject = jSONObjectCzi;
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.gq.gb next = it.next();
            jSONObjectCzi = next.Czi();
            next.jK();
            if (next.gq() == 0) {
                pFY(jSONObjectCzi, list.size(), jCurrentTimeMillis, i, jSONObject);
                arrayList.add(new com.bytedance.sdk.openadsdk.mediation.Ofk.gb(next.ax(), jSONObjectCzi));
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("not_v1v3", jSONObjectCzi);
                    jSONObject2.putOpt("batchId", Long.valueOf(jCurrentTimeMillis));
                    jSONObject2.putOpt("batchIndex", Integer.valueOf(i));
                    ED.gb(jSONObject2);
                } catch (Throwable unused) {
                }
            }
            i++;
        }
        if (arrayList.size() > 0) {
            final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.jK.gb.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.mediation.Ofk.jK jKVarGb = gb.this.gb(arrayList);
                    if (pfy == null || jKVarGb == null) {
                        return;
                    }
                    com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.pFY pfy2 = new com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.pFY(jKVarGb.gb, jKVarGb.pFY, jKVarGb.ax, jKVarGb.gq, "");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.gb(pfy2, list));
                    pfy.gb(arrayList2);
                    if (jKVarGb.gb) {
                        gb.gb();
                    }
                }
            };
            if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.cHk(new Ofk("pagm_upload_event") { // from class: com.bytedance.sdk.openadsdk.mediation.jK.gb.gb.2
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.id().execute(runnable);
            }
        }
    }

    private void gb(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("event_extra");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strOptString);
                jSONObjectJsonObjectInit.putOpt("size", Integer.valueOf(i));
                jSONObjectJsonObjectInit.putOpt("batchId", Long.valueOf(j));
                jSONObjectJsonObjectInit.putOpt("batchIndex", Integer.valueOf(i2));
                jSONObjectJsonObjectInit.putOpt("preEventId", jSONObject2 != null ? jSONObject2.optString("event_id") : "-1");
                jSONObject.put("event_extra", jSONObjectJsonObjectInit.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.mediation.Ofk.jK gb(List<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> list) {
        try {
            if (this.gb == null) {
                this.gb = com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY();
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.ax.gb<com.bytedance.sdk.openadsdk.mediation.Ofk.gb> gbVar = this.gb;
        if (gbVar == null) {
            return null;
        }
        return gbVar.gb(list);
    }

    public static void gb() {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
            Handler handler = pFY;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(ax, com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().eo());
        } else {
            Handler handler2 = pFY;
            handler2.removeCallbacksAndMessages(null);
            handler2.postDelayed(ax, com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().iwK());
        }
    }
}
