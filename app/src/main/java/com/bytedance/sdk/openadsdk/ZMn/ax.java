package com.bytedance.sdk.openadsdk.ZMn;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Ofk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.pn;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.thinkup.core.common.oo.o;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    private static volatile HandlerThread ax = Ofk.gb("pag__bus_monitor", 0);
    private static volatile gb gb;
    private static volatile Handler gq;
    private static Boolean pFY;

    public static void pFY(gq gqVar) {
        gb().gb(new jK(gqVar, 0, 1, 0));
    }

    public static void ax(gq gqVar) {
        gb().gb(new jK(gqVar, 0, 0, 1));
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = gb.gb(new pFY() { // from class: com.bytedance.sdk.openadsdk.ZMn.ax.1
                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public int getOnceLogCount() {
                                int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("bus_monitor_config", "once_count", 10);
                                if (iGb > 100 || iGb < 5) {
                                    return 10;
                                }
                                return iGb;
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public int getOnceLogInterval() {
                                int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("bus_monitor_config", "once_interval", 10000);
                                if (iGb < 10000) {
                                    return 10000;
                                }
                                return iGb;
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public int getUploadIntervalTime() {
                                int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("bus_monitor_config", "interval", 43200000);
                                return iGb < 3600000 ? BrandSafetyUtils.g : iGb;
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.ZMn.pFY.gb> list) {
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                for (final com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar : list) {
                                    com.bytedance.sdk.openadsdk.kf.ax.gb();
                                    com.bytedance.sdk.openadsdk.kf.ax.gb("bus_monitor", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.ZMn.ax.1.1
                                        @Override // com.bytedance.sdk.openadsdk.kf.pFY
                                        public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("sdk_version", gbVar.pFY());
                                                jSONObject.put("scene", gbVar.ax());
                                                jSONObject.put("start_count", gbVar.gq());
                                                jSONObject.put("success_count", gbVar.jK());
                                                jSONObject.put(o.C0953o.o00, gbVar.cHk());
                                                jSONObject.put("rit", gbVar.Czi());
                                                jSONObject.put(ViewHierarchyConstants.TAG_KEY, gbVar.Ofk());
                                                jSONObject.put("label", gbVar.id());
                                                jSONObject.put("mediation", gbVar.Is());
                                                jSONObject.put("is_init", gbVar.Rct());
                                                jSONObject.put("extra", gbVar.Db());
                                                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("bus_monitor").pFY(jSONObject.toString());
                                            } catch (Exception e) {
                                                CJb.gb("BusMonitorUtils", "onMonitorUpload: ", e);
                                                return null;
                                            }
                                        }
                                    });
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public Context getContext() {
                                return ZMn.gb();
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public Handler getHandler() {
                                return ax.jK();
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public HandlerThread getSafeHandlerThread(String str, int i) {
                                return Ofk.gb(str, i);
                            }

                            @Override // com.bytedance.sdk.openadsdk.ZMn.pFY
                            public boolean isMonitorOpen() {
                                if (ax.pFY != null) {
                                    return ax.pFY.booleanValue();
                                }
                                boolean z = false;
                                if (com.bytedance.sdk.openadsdk.eo.gb.gb("bus_monitor_config", "enable", 0) == 1) {
                                    z = true;
                                }
                                Boolean unused = ax.pFY = Boolean.valueOf(z);
                                return ax.pFY.booleanValue();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler jK() {
        if (ax == null || !ax.isAlive()) {
            synchronized (pn.class) {
                try {
                    if (ax == null || !ax.isAlive()) {
                        ax = Ofk.gb("csj_init_handle", -1);
                        gq = new Handler(ax.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (gq == null) {
            synchronized (pn.class) {
                try {
                    if (gq == null) {
                        gq = new Handler(ax.getLooper());
                    }
                } finally {
                }
            }
        }
        return gq;
    }

    public static void pFY() {
        gb().gb(true);
    }

    public static void gb(gq gqVar) {
        gb().gb(new jK(gqVar, 1, 0, 0));
    }
}
