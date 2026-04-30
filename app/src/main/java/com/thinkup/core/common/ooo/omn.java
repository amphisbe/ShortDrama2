package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import com.safedk.android.analytics.events.a;
import com.smartdigimkt.f3.b;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.o0mm;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class omn {
    private static final String m = "tpn_thinkup";
    private static final int n = 0;
    public static final String o = "tpn_thinkup_bidding";
    private static final int o0 = 1;
    private static final int oo = 2;

    public static void m(String str, String str2, String str3, String str4, String str5) {
        o(str, str2, str3, str4, str5, false);
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, String str2, o0mm o0mmVar, int i, int i2) {
        o(str, n0Var, str2, o0mmVar, i, i2, null);
    }

    public static void m(String str, String str2) {
        TUSDK.isNetworkLogDebug();
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, String str2, o0mm o0mmVar, int i, int i2, List<String> list) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reason", str2);
                jSONObject.put(b.v, str);
                jSONObject.put("adtype", n0Var.oonm());
                jSONObject.put("adsourceId", o0mmVar.m0o());
                jSONObject.put("networkFirmId", o0mmVar.nm());
                jSONObject.put("content", n0Var.n0m());
                jSONObject.put("hourly_frequency", i);
                jSONObject.put("hourly_limit", o0mmVar.o0o());
                jSONObject.put("daily_frequency", i2);
                jSONObject.put("daily_limit", o0mmVar.o00());
                jSONObject.put("pacing_limit", o0mmVar.m00());
                jSONObject.put("request_fail_interval", o0mmVar.mnm());
                jSONObject.put("filter_source_ids", list != null ? list : "");
                o("tpn_thinkup_network", jSONObject.toString(), 2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(String str, String str2, String str3, o0mm o0mmVar) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", mo.o0m.onm);
                jSONObject.put("result", str);
                jSONObject.put(b.v, str2);
                jSONObject.put("adtype", str3);
                jSONObject.put("adsourceId", o0mmVar.m0o());
                jSONObject.put("networkFirmId", o0mmVar.nm());
                jSONObject.put("content", o0mmVar.o0m());
                jSONObject.put("msg", o0mmVar.mon());
                o(o, jSONObject.toString(), TextUtils.equals(mo.o0m.nm, str));
            } catch (Throwable unused) {
            }
        }
    }

    private static void o(String str, String str2, String str3, String str4) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", mo.o0m.onn);
                jSONObject.put("result", str);
                jSONObject.put(b.v, str2);
                jSONObject.put("adtype", str3);
                jSONObject.put("errorMsg", str4);
                o("tpn_thinkup_network", jSONObject.toString(), TextUtils.equals(mo.o0m.nm, str));
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(String str, String str2) {
        if (TUSDK.isNetworkLogDebug()) {
            o("tpn_thinkup_".concat(String.valueOf(str)), str2, false);
        }
    }

    public static void o(String str, String str2, boolean z) {
        if (z) {
            o(str, str2, 1);
        } else {
            o(str, str2, 0);
        }
    }

    private static void o(String str, String str2, int i) {
        String property = System.getProperty("line.separator");
        try {
            if (str2.startsWith("{")) {
                str2 = new JSONObject(str2).toString(4);
            } else if (str2.startsWith("[")) {
                str2 = new JSONArray(str2).toString(4);
            }
        } catch (JSONException unused) {
        }
        String str3 = "╔═══════════════════════════════════════════════════════════════════════════════════════";
        for (String str4 : str2.split(property)) {
            str3 = (str3 + IOUtils.LINE_SEPARATOR_UNIX) + "║ " + str4;
        }
        com.thinkup.core.common.n.o0n.m().omn();
        " \n".concat(String.valueOf(str3 + "\n╚═══════════════════════════════════════════════════════════════════════════════════════"));
    }

    public static void o(String str, String str2, String str3, String str4, String str5) {
        String str6;
        if (TUSDK.isNetworkLogDebug()) {
            str2.getClass();
            switch (str2) {
                case "0":
                    str6 = mo.o0m.o0n;
                    break;
                case "1":
                    str6 = mo.o0m.o0m;
                    break;
                case "2":
                    str6 = mo.o0m.o00;
                    break;
                case "3":
                    str6 = mo.o0m.o0o;
                    break;
                case "4":
                    str6 = mo.o0m.oo0;
                    break;
                default:
                    str6 = "";
                    break;
            }
            o(str, str6, str3, str4, str5, false);
        }
    }

    public static void o(String str, String str2, String str3, String str4, String str5, boolean z) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(b.v, str);
                jSONObject.put("adtype", str2);
                jSONObject.put(com.safedk.android.analytics.brandsafety.m.O, str3);
                jSONObject.put("result", str4);
                jSONObject.put("reason", str5);
                if (z) {
                    String str6 = "";
                    if (!TextUtils.isEmpty(str)) {
                        Map<String, Object> mapM = com.thinkup.core.common.ooo.o().m(str);
                        if (mapM.size() > 0) {
                            for (Map.Entry<String, Object> entry : mapM.entrySet()) {
                                str6 = str6 + "key=" + entry.getKey() + ",value=" + entry.getValue().toString() + ";";
                            }
                            str6 = "[" + str6 + "]";
                        }
                    }
                    jSONObject.put("extra", str6);
                }
                com.thinkup.core.common.n.o0n.m().omn();
                jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, String str3) {
        if (!TUSDK.isNetworkLogDebug() || n0Var == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int iN0n = n0Var.n0n();
            if (iN0n == 66) {
                jSONObject.put("isAdxNetworkMode", n0Var.nno());
            }
            if (n0Var.mo() == 2) {
                jSONObject.put("placementType", "shared placement");
            }
            if (n0Var.mm0() != 0) {
                jSONObject.put("defaultAdSourceType", n0Var.mm0());
            }
            jSONObject.put(b.v, n0Var.oomn());
            jSONObject.put("adType", n0Var.oonm());
            jSONObject.put("mixedFormatAdType", n0Var.non());
            jSONObject.put("action", str);
            jSONObject.put("loadType", n0Var.mnn());
            jSONObject.put("result", str2);
            jSONObject.put("segmentId", n0Var.no0());
            jSONObject.put("adSourceId", n0Var.mon());
            jSONObject.put(com.smartdigimkt.q0.b.b0, n0Var.mmo());
            jSONObject.put("networkFirmId", iN0n);
            jSONObject.put("networkName", n0Var.oom0());
            jSONObject.put("networkVersion", n0Var.om0);
            jSONObject.put("networkUnit", n0Var.n0m());
            if (n0Var.mo0() == 1) {
                String strO = nn.o(n0Var.mn());
                if (!TextUtils.isEmpty(strO)) {
                    jSONObject.put("isHB", "1 (" + strO + ")");
                } else {
                    jSONObject.put("isHB", 1);
                }
            } else {
                jSONObject.put("isHB", 0);
            }
            jSONObject.put("msg", str3);
            jSONObject.put("hourly_frequency", n0Var.mmn());
            jSONObject.put("daily_frequency", n0Var.mn0());
            jSONObject.put("network_list", n0Var.mno());
            jSONObject.put("request_network_num", n0Var.mnm());
            jSONObject.put("handle_class", n0Var.oon());
        } catch (Throwable unused) {
        }
        o(a.d, jSONObject.toString());
    }
}
