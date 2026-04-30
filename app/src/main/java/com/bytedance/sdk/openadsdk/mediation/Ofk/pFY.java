package com.bytedance.sdk.openadsdk.mediation.Ofk;

import android.content.Context;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY {
    private static volatile boolean gb;
    private static final AtomicLong pFY = new AtomicLong(0);
    private static volatile int ax = 1;
    private static volatile boolean gq = false;
    private static volatile boolean jK = true;

    public static void gb(int i) {
        ax = i;
        if (i == 1 || ax == 0) {
            return;
        }
        ax = 0;
    }

    public static void gb() {
        gb = true;
    }

    public static void gb(final Context context, final ax axVar, Map<String, Object> map) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Wm() && gb) {
            if (context == null) {
                context = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
            }
            final JSONObject jSONObject = new JSONObject();
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("eventIndex", pFY.getAndIncrement());
            jSONObject.put("if_use_new_loglib", true);
            if (axVar != null) {
                axVar.gb("event_id", UUID.randomUUID().toString());
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.LQ().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        gb gbVarGb = gb.gb(context, axVar, gb.ax(context, axVar, jSONObject));
                        com.bytedance.sdk.openadsdk.mediation.jK.gb.ax axVar2 = new com.bytedance.sdk.openadsdk.mediation.jK.gb.ax(gbVarGb.gb, gbVarGb);
                        axVar2.gb((byte) 3);
                        axVar2.pFY((byte) 2);
                        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.gb(axVar2);
                    } catch (OutOfMemoryError unused2) {
                    }
                }
            });
        }
    }
}
