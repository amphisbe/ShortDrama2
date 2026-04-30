package com.bytedance.sdk.openadsdk.eo;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Ofk;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.ED.ax;
import com.bytedance.sdk.openadsdk.ED.gq;
import com.bytedance.sdk.openadsdk.core.LQ.pFY;
import com.bytedance.sdk.openadsdk.core.Wm;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.core.settings.Is;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb {
    private static volatile ax ax;
    public static final ConcurrentHashMap<String, Object> gb = new ConcurrentHashMap<>();
    public static String pFY;

    public static ax gb(final Context context, final String str) {
        if (ax == null) {
            synchronized (gb.class) {
                try {
                    if (ax == null) {
                        try {
                            ax axVar = new ax(new gq() { // from class: com.bytedance.sdk.openadsdk.eo.gb.1
                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public ExecutorService gb() {
                                    return UF.jK();
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public String jK() {
                                    String strGb = iwK.gb("/api/ad/union/sdk/strategies/adn", false, true);
                                    gb.pFY = strGb;
                                    return strGb;
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public Map<String, String> Czi() {
                                    HashMap map = new HashMap();
                                    map.put("User-Agent", iwK.gq());
                                    String strPFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
                                    if (!strPFY.isEmpty()) {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("ipv6", strPFY);
                                        } catch (JSONException unused) {
                                        }
                                        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new Wm(PangleEncryptConstant.CryptDataScene.UNKNOWN));
                                        if (jSONObjectEncryptType4 != null) {
                                            map.put("transfer-param", jSONObjectEncryptType4.optString("message"));
                                            if (jSONObjectEncryptType4.optInt("cypher") == 4) {
                                                map.put("cypher", "4");
                                            } else {
                                                map.put("cypher", "3");
                                            }
                                        }
                                    }
                                    try {
                                        map.put("x-pangle-target-idc", Db.Bt().eE());
                                    } catch (Throwable unused2) {
                                    }
                                    return map;
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public String ax() {
                                    return "pag_adn_strategy_center";
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public JSONObject cHk() {
                                    try {
                                        JSONObject jSONObjectGb = Is.gb(lK.gb(ZMn.gb(), 0L));
                                        if (!jSONObjectGb.has("app_id")) {
                                            if (!TextUtils.isEmpty(str)) {
                                                jSONObjectGb.put("app_id", str);
                                            } else {
                                                if (TextUtils.isEmpty(id.pFY().gq())) {
                                                    return null;
                                                }
                                                jSONObjectGb.put("app_id", id.pFY().gq());
                                            }
                                        }
                                        jSONObjectGb.put("request_type", id.pFY().Ofk());
                                        return com.bytedance.sdk.component.utils.gb.gb(jSONObjectGb);
                                    } catch (Throwable th) {
                                        CJb.ax("StrategyUtils", th.getMessage());
                                        return null;
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public JSONObject gb(JSONObject jSONObject) {
                                    int iOptInt = jSONObject.optInt("cypher", -1);
                                    if (iOptInt != -1 && iOptInt == 3) {
                                        String strAx = com.bytedance.sdk.component.utils.gb.ax(jSONObject.optString("message"));
                                        if (!TextUtils.isEmpty(strAx)) {
                                            try {
                                                return PangleNetworkBridge.jsonObjectInit(strAx);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    }
                                    return jSONObject;
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public Context pFY() {
                                    Context context2 = context;
                                    return context2 != null ? context2 : ZMn.gb();
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public Handler gq() {
                                    return pn.pFY();
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gq
                                public HandlerThread gb(String str2, int i) {
                                    return Ofk.gb(str2, i);
                                }
                            });
                            ax = axVar;
                            axVar.gb(new com.bytedance.sdk.openadsdk.ED.gb() { // from class: com.bytedance.sdk.openadsdk.eo.gb.2
                                @Override // com.bytedance.sdk.openadsdk.ED.gb
                                public void gb() {
                                    com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.eo.gb.2.1
                                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                            gbVar.pFY("strategy_fetch");
                                            return gbVar;
                                        }
                                    });
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gb
                                public void gb(int i, String str2) {
                                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.eo.gb.2.3
                                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                            gbVar.pFY("strategy_fetch");
                                            return gbVar;
                                        }
                                    });
                                    eo.gb(gb.pFY);
                                }

                                @Override // com.bytedance.sdk.openadsdk.ED.gb
                                public void pFY() {
                                    com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.eo.gb.2.2
                                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                            gbVar.pFY("strategy_fetch");
                                            return gbVar;
                                        }
                                    });
                                    com.bytedance.sdk.openadsdk.cHk.gb.gb().pFY();
                                    com.bytedance.sdk.openadsdk.CJb.gb.ax.gb().pFY();
                                    eo.pFY();
                                    HashMap map = new HashMap();
                                    String strGb = gb.gb(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
                                    if (!TextUtils.isEmpty(strGb)) {
                                        map.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, strGb);
                                    }
                                    pFY.pFY().gb(map);
                                }
                            });
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return ax;
    }

    public static boolean pFY() {
        return gb("ad_load_and_render_opt", "enable", 0) == 1;
    }

    private static ax Czi() {
        return gb(ZMn.gb(), id.pFY().gq());
    }

    public static boolean ax() {
        if (!pFY() || gb("ad_load_and_render_opt", "thread_switch_opt", 0) != 1) {
            return false;
        }
        return true;
    }

    public static int cHk() {
        if (!pFY()) {
            return 0;
        }
        return gb("ad_load_and_render_opt", "webview_preload_cache_v3", 0);
    }

    public static boolean gq() {
        if (!pFY() || gb("ad_load_and_render_opt", "sync_barrier_switch_opt", 0) != 1) {
            return false;
        }
        return true;
    }

    public static int jK() {
        if (!pFY()) {
            return 0;
        }
        return gb("ad_load_and_render_opt", "webview_preload_cache", 0);
    }

    public static int gb(String str, int i) {
        ax axVarCzi = Czi();
        return axVarCzi != null ? axVarCzi.gb(str, i) : i;
    }

    public static boolean gb(String str, boolean z) {
        ax axVarCzi = Czi();
        return axVarCzi != null ? axVarCzi.gb(str, z) : z;
    }

    public static String gb(String str, String str2) {
        ax axVarCzi = Czi();
        return axVarCzi != null ? axVarCzi.gb(str, str2) : str2;
    }

    public static int gb(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = gb;
            Object obj = concurrentHashMap.get(str3);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String strGb = Czi().gb(str, "");
                if (!TextUtils.isEmpty(strGb)) {
                    int iOptInt = PangleNetworkBridge.jsonObjectInit(strGb).optInt(str2, i);
                    concurrentHashMap.put(str3, Integer.valueOf(iOptInt));
                    return iOptInt;
                }
            } catch (Throwable th) {
                CJb.ax("StrategyUtils", th.getMessage());
            }
        }
        return i;
    }

    public static String gb(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str4 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = gb;
            Object obj = concurrentHashMap.get(str4);
            if (obj != null && (obj instanceof String)) {
                return (String) obj;
            }
            try {
                String strGb = Czi().gb(str, "");
                if (!TextUtils.isEmpty(strGb)) {
                    String strOptString = PangleNetworkBridge.jsonObjectInit(strGb).optString(str2, str3);
                    concurrentHashMap.put(str4, strOptString);
                    return strOptString;
                }
            } catch (Throwable th) {
                CJb.ax("StrategyUtils", th.getMessage());
            }
        }
        return str3;
    }

    public static void gb() {
        ax axVarCzi = Czi();
        if (axVarCzi != null) {
            axVarCzi.gb();
        }
    }
}
