package com.bytedance.sdk.openadsdk.mediation.id;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.gq;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private static Map<String, Pair<Boolean, String>> pFY = new ConcurrentHashMap();
    private com.bytedance.sdk.openadsdk.mediation.gq.jK.gb gb;

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.id.gb.5
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.gb != null) {
                    gb.this.gb.gb();
                }
            }
        });
    }

    public static void gb(String str, Pair<Boolean, String> pair) {
        pFY.put(str, pair);
    }

    public static synchronized void pFY() {
        gq.ax(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.id.gb.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "------------------ GroMore supports ADN initialization information start ----------------- ----");
                for (Map.Entry entry : gb.pFY.entrySet()) {
                    if (entry.getValue() != null) {
                        if (!((Boolean) ((Pair) entry.getValue()).first).booleanValue()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + "Initialization failed " + ((String) ((Pair) entry.getValue()).second));
                        } else if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jK((String) entry.getKey())) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " The custom ADN calls the initialization method successfully, please ensure the initialization result of the custom ADN that is accessed");
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " initialization succeeded ;" + ((String) ((Pair) entry.getValue()).second));
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("PAGMediationSDK_SDK_Init", "------------------ GroMore supports ADN initialization information end ----------------- ----");
            }
        });
    }

    public static int gb() {
        return pFY.size();
    }

    public static boolean gb(String str) {
        Pair<Boolean, String> pair;
        if (pFY.isEmpty() || TextUtils.isEmpty(str) || !pFY.containsKey(str) || (pair = pFY.get(str)) == null) {
            return false;
        }
        return ((Boolean) pair.first).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(Context context) {
        List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> listPFY = com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pFY();
        if (listPFY != null) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> it = listPFY.iterator();
            while (it.hasNext()) {
                final com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY.gb.gb gbVarAx = it.next().ax();
                try {
                    new com.bytedance.sdk.openadsdk.mediation.gb.ax(context).gb(gbVarAx.gb(), new com.bytedance.sdk.openadsdk.mediation.gb.gq() { // from class: com.bytedance.sdk.openadsdk.mediation.id.gb.3
                        @Override // com.bytedance.sdk.openadsdk.mediation.gb.gq
                        public void gb() {
                            gb.gb(gbVarAx.gb(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.gb.gq
                        public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                            gb.gb(gbVarAx.gb(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + gbVar.gb + " errorMessage = " + gbVar.pFY));
                            cHk.gb(gbVarAx.gb(), (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, (com.bytedance.sdk.openadsdk.mediation.pFY.ax) null, (kf) null, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(49013, gbVar.pFY));
                        }
                    });
                } catch (Exception e) {
                    gb(gbVarAx.gb(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, e.toString()));
                    cHk.gb(gbVarAx.gb(), (com.bytedance.sdk.openadsdk.mediation.ax.ax) null, (com.bytedance.sdk.openadsdk.mediation.pFY.ax) null, (kf) null, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(49013, e.toString()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final Context context) {
        gq.ax(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.id.gb.2
            @Override // java.lang.Runnable
            public void run() {
                new com.bytedance.sdk.openadsdk.mediation.gb.ax(context).gb(PAGMConst.ADN_NAME_PANGLE, (com.bytedance.sdk.openadsdk.mediation.gb.gq) null);
                Iterator<String> it = com.bytedance.sdk.openadsdk.mediation.LQ.gq.gb.oD().nU().keySet().iterator();
                while (it.hasNext()) {
                    new com.bytedance.sdk.openadsdk.mediation.gb.ax(context).gb(it.next(), (com.bytedance.sdk.openadsdk.mediation.gb.gq) null);
                }
                gb.this.pFY(context);
                gb.this.gq();
            }
        });
    }

    public void gb(final Context context, com.bytedance.sdk.openadsdk.mediation.gq.jK.gb gbVar) {
        this.gb = gbVar;
        gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.id.gb.4
            @Override // java.lang.Runnable
            public void run() {
                gb.this.gb(context);
            }
        });
    }
}
