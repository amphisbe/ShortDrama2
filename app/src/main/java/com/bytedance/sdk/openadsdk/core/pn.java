package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb;
import com.bytedance.sdk.openadsdk.InitConfig;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pn {
    private static volatile HandlerThread Czi;
    public static volatile boolean gb;
    public static long jK;
    public static AtomicBoolean pFY = new AtomicBoolean(false);
    public static long ax = 0;
    private static volatile int cHk = 0;
    public static float gq = 1.0f;
    private static volatile Handler Ofk = null;

    public static void gb(long j) {
        jK = j;
    }

    public static Handler pFY() {
        if (Czi == null || !Czi.isAlive()) {
            synchronized (pn.class) {
                try {
                    if (Czi == null || !Czi.isAlive()) {
                        Czi = com.bytedance.sdk.component.utils.Ofk.gb("csj_init_handle", -1);
                        Ofk = new Handler(Czi.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (Ofk == null) {
            synchronized (pn.class) {
                try {
                    if (Ofk == null) {
                        Ofk = new Handler(Czi.getLooper());
                    }
                } finally {
                }
            }
        }
        return Ofk;
    }

    static {
        HandlerThread handlerThread = new HandlerThread("csj_init_handle", 10) { // from class: com.bytedance.sdk.openadsdk.core.pn.1
            boolean gb = false;

            @Override // java.lang.Thread
            public synchronized void start() {
                if (this.gb) {
                    return;
                }
                this.gb = true;
                super.start();
            }
        };
        Czi = handlerThread;
        handlerThread.start();
        com.bytedance.sdk.component.utils.Ofk.gb(Czi);
        jK = System.currentTimeMillis();
    }

    public static Handler ax() {
        return new Handler(Looper.getMainLooper());
    }

    public static long gb() {
        return jK;
    }

    public static int gq() {
        return cHk;
    }

    public static void Czi() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - ax <= 10000) {
            return;
        }
        synchronized (pn.class) {
            try {
                if (jElapsedRealtime - ax <= 10000) {
                    return;
                }
                ax = jElapsedRealtime;
                com.bytedance.sdk.component.utils.id.gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.pn.3
                    @Override // java.lang.Runnable
                    public void run() {
                        String strAx = com.bytedance.sdk.openadsdk.core.settings.Db.ax(ZMn.gb());
                        if (!TextUtils.equals(strAx, com.bytedance.sdk.openadsdk.core.settings.Db.gq)) {
                            com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb(6, true);
                            com.bytedance.sdk.openadsdk.core.settings.Db.gq = strAx;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void Ofk() {
        pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.pn.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.core.pn.4.1
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("init");
                            return gbVar;
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.ax("InitHelper", th.getMessage());
                }
            }
        });
    }

    public static void cHk() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - ax <= 10000) {
            return;
        }
        ax = jElapsedRealtime;
        com.bytedance.sdk.openadsdk.utils.UF.gb(new com.bytedance.sdk.component.Ofk.Ofk("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.pn.2
            @Override // java.lang.Runnable
            public void run() {
                String strAx = com.bytedance.sdk.openadsdk.core.settings.Db.ax(ZMn.gb());
                if (!TextUtils.equals(strAx, com.bytedance.sdk.openadsdk.core.settings.Db.gq)) {
                    com.bytedance.sdk.openadsdk.core.settings.Db.Bt().gb(6, true);
                    com.bytedance.sdk.openadsdk.core.settings.Db.gq = strAx;
                }
            }
        });
    }

    public static void gb(int i) {
        cHk = i;
    }

    public static boolean jK() {
        if (gq() == 1) {
            return true;
        }
        return false;
    }

    public static void gb(String str) {
        id.pFY().pFY((String) pFY(str).first);
    }

    public static void gb(final InitConfig initConfig) {
        try {
            com.bytedance.sdk.openadsdk.utils.UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("pagm_init") { // from class: com.bytedance.sdk.openadsdk.core.pn.5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(initConfig.getAppId());
                        com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(ZMn.gb());
                        com.bytedance.sdk.openadsdk.core.Ofk.gb.gb();
                        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb();
                        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb();
                        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.pFY.pFY();
                        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(ZMn.gb(), "m_init", (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY) null, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, new com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY() { // from class: com.bytedance.sdk.openadsdk.core.pn.5.1
                                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                                public void gb(com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVar) {
                                }

                                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                                public com.bytedance.sdk.openadsdk.mediation.Ofk.ax gb() {
                                    com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                                    axVarPFY.gb("m_init");
                                    return axVarPFY;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Czi.pFY
                                public JSONObject pFY() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        String data = initConfig.getData();
                                        jSONObject.put("init_type", initConfig.isFromPanglem());
                                        jSONObject.put("did", Rct.gb(ZMn.gb()));
                                        Pair<String, String> pairPFY = pn.pFY(data);
                                        jSONObject.put("mediation", pairPFY.first);
                                        jSONObject.put("adapter_version", pairPFY.second);
                                        String strPFY = com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY();
                                        if (TextUtils.isEmpty(strPFY)) {
                                            final com.bytedance.sdk.component.Ofk.Czi czi = new com.bytedance.sdk.component.Ofk.Czi(new gb.CallableC0233gb(), 5, 2);
                                            com.bytedance.sdk.openadsdk.utils.UF.gb(new com.bytedance.sdk.component.Ofk.Ofk("pag_gaid") { // from class: com.bytedance.sdk.openadsdk.core.pn.5.1.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    czi.run();
                                                }
                                            });
                                            strPFY = (String) czi.get(60L, TimeUnit.SECONDS);
                                        }
                                        jSONObject.put("gaid", strPFY);
                                    } catch (Throwable unused) {
                                    }
                                    return jSONObject;
                                }
                            });
                            return;
                        }
                        com.bytedance.sdk.openadsdk.mediation.Ofk.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.Ofk.ax.pFY();
                        axVarPFY.gb("m_init");
                        HashMap map = new HashMap();
                        try {
                            String data = initConfig.getData();
                            map.put("init_type", Integer.valueOf(initConfig.isFromPanglem()));
                            map.put("did", Rct.gb(ZMn.gb()));
                            Pair<String, String> pairPFY = pn.pFY(data);
                            map.put("mediation", pairPFY.first);
                            map.put("adapter_version", pairPFY.second);
                            String strPFY = com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY();
                            if (TextUtils.isEmpty(strPFY)) {
                                final com.bytedance.sdk.component.Ofk.Czi czi = new com.bytedance.sdk.component.Ofk.Czi(new gb.CallableC0233gb(), 5, 2);
                                com.bytedance.sdk.openadsdk.utils.UF.gb(new com.bytedance.sdk.component.Ofk.Ofk("pag_gaid") { // from class: com.bytedance.sdk.openadsdk.core.pn.5.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        czi.run();
                                    }
                                });
                                strPFY = (String) czi.get(60L, TimeUnit.SECONDS);
                            }
                            map.put("gaid", strPFY);
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.mediation.Ofk.pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), axVarPFY, map);
                    } catch (Throwable unused2) {
                    }
                }
            }, 5);
        } catch (Throwable unused) {
        }
    }

    public static Pair<String, String> pFY(String str) {
        String strOptString;
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                strOptString = "";
            } else {
                JSONArray jSONArray = new JSONArray(str);
                String strOptString2 = "";
                strOptString = strOptString2;
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String strOptString3 = jSONObject.optString("name", "");
                        if ("mediation".equals(strOptString3)) {
                            strOptString2 = jSONObject.optString("value", "");
                        } else if ("adapter_version".equals(strOptString3)) {
                            strOptString = jSONObject.optString("value", "");
                        }
                    } catch (Throwable th) {
                        th = th;
                        str2 = strOptString2;
                        com.bytedance.sdk.component.utils.CJb.ax("InitHelper", th.getMessage());
                    }
                }
                str2 = strOptString2;
            }
        } catch (Throwable th2) {
            th = th2;
            strOptString = "";
        }
        return new Pair<>(str2, strOptString);
    }
}
