package com.smartdigimkt.w7;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.n8.e;
import com.smartdigimkt.n8.f;
import com.smartdigimkt.r6.h;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.api.SDMUserDeviceInfo;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a {
    public static final String A = "channel";
    public static int A0 = -1;
    public static final String A1 = "al_it_apil_t";
    public static final String B = "sub_channel";
    public static int B0 = -1;
    public static final String B1 = "demand_ids";
    public static final String C = "upid";
    public static final String C0 = "al_it_apil";
    public static final String C1 = "pl_id";
    public static final String D = "ps_id";
    public static final String D0 = "wx_data";
    public static final String D1 = "session_id";
    public static final String E = "it_src";
    public static final String E0 = "cached";
    public static final String E1 = "debug_key";
    public static final String F = "lat";
    public static final String F0 = "cached";
    public static final String F1 = "wf";
    public static final String G = "lon";
    public static final String G0 = "n_cache";
    public static final String G1 = "u_t";
    public static final String H = "inst_wx";
    public static final String H0 = "exclude_myofferid";
    public static final String H1 = "channel_from";
    public static final String I = "mini_sdk";
    public static final String I0 = "ecpoffer";

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final String f29324I1 = "is_fdevice";
    public static final String J = "ms_type";
    public static final String J0 = "get_1st_rl";
    public static final String J1 = "d_r_ls";
    public static final String K = "device_set";
    public static final String K0 = "value_d";
    public static final String K1 = "sensor_deny";
    public static final String L = "gdpr_cs";
    public static final String L0 = "pl_type";
    public static final String L1 = "device_minor_data_deny";
    public static final String M = "abtest_id";
    public static final String M0 = "amazon_id";
    public static final String M1 = "ail_deny";
    public static final String N = "first_init_time";
    public static final String N0 = "amazon_lat";
    public static final String N1 = "bil_deny";
    public static final String O = "days_from_first_init";
    public static final String O0 = "t_mem";
    public static final String O1 = "sys_ua";
    public static final String P = "cs_cl";
    public static final String P0 = "c_num";
    public static final String P1 = "sp_nw";
    public static final String Q = "app_id";
    public static final String Q0 = "t_store";
    public static final String Q1 = "is_mo";
    public static final String R = "pl_id";
    public static final String R0 = "s_c";
    public static final String R1 = "adx_sdk_ver";
    public static final String S = "api_ver";
    public static final String S0 = "u_a";
    public static final String S1 = "is_only_adx";
    public static final String T = "custom";
    public static final String T0 = "b_p";
    public static final String U = "data";
    public static final String U0 = "d_s";
    public static final String V = "tcp_tk_da_type";
    public static final String V0 = "s_d";
    public static final String W = "ofl";
    public static final String W0 = "a_cl";
    public static final String X = "tcp_rate";
    public static final String X0 = "ip_v4";
    public static final String Y = "p";
    public static final String Y0 = "ip_v6";
    public static final String Z = "p2";
    public static final String Z0 = "cpu";
    public static final int a = 1;
    public static final String a0 = "sign";
    public static final String a1 = "isroot";
    public static final int b = 2;
    public static final String b0 = "common";
    public static final String b1 = "isagent";
    public static final int c = 3;
    public static final String c0 = "area_type";
    public static final String c1 = "is_sim";
    public static final String d = "platform";
    public static final String d0 = "sp_http";
    public static final String d1 = "is_mul";
    public static final String e = "os_platform";
    public static final String e0 = "os_fw";
    public static final String e1 = "is_vpn";
    public static final String f = "os_vn";
    public static final String f0 = "is_test";
    public static final String f1 = "is_charge";
    public static final String g = "os_vc";
    public static final String g0 = "pil_offset";
    public static final String g1 = "battery";
    public static final String h = "package_name";
    public static final String h0 = "sy_id";
    public static final String h1 = "http_able";
    public static final String i = "app_vn";
    public static final String i0 = "bk_id";

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final String f29325i1 = "bld_type";
    public static final String j = "app_vc";
    public static final String j0 = "user_num";
    public static final String j1 = "bld_tags";
    public static final String k = "brand";
    public static final String k0 = "cp_device_id";
    public static final String k1 = "bld_user";
    public static final String l = "model";
    public static final String l0 = "cp_pl_id";

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final String f29326l1 = "bld_radio";
    public static final String m = "screen";
    public static final String m0 = "deny";
    public static final String m1 = "bld_bootloader";
    public static final String n = "network_type";
    public static final String n0 = "misk_spt";
    public static final String n1 = "bld_hardware";
    public static final String o = "mnc";
    public static final String o0 = "misk_pt_det";
    public static final String o1 = "bld_host";
    public static final String p = "mcc";
    public static final String p0 = "adap_c";
    public static final String p1 = "bld_codename";
    public static final String q = "language";
    public static final String q0 = "coppa";
    public static final String q1 = "bld_incremental";
    public static final String r = "timezone";
    public static final String r0 = "ccpa";
    public static final String r1 = "bld_serial";
    public static final String s = "sdk_ver";
    public static final String s0 = "bid_ver";
    public static final String s1 = "bld_display";
    public static final String t = "gp_ver";
    public static final String t0 = "hb_list";
    public static final String t1 = "bld_version_codes";
    public static final String u = "ua";
    public static final String u0 = "request_id";
    public static final String u1 = "bld_board";
    public static final String v = "orient";
    public static final String v0 = "hb_size";
    public static final String v1 = "ps";
    public static final String w = "system";
    public static final String w0 = "adx_ext";
    public static final String w1 = "pm";
    public static final String x = "oaid";
    public static final String x0 = "ex_pkg";
    public static final String x1 = "is_s";
    public static final String y = "android_id";
    public static final String y0 = "debug";
    public static final String y1 = "m_data";
    public static final String z = "gaid";
    public static final String z0 = "sdk_ext";
    public static final String z1 = "pil_s_fu";

    public static JSONObject a(int i2) {
        JSONArray[] jSONArrayArrH;
        Map<String, String> mapF;
        com.smartdigimkt.l8.a aVarB;
        com.smartdigimkt.n8.c.F(com.smartdigimkt.m6.b.p().k());
        JSONObject jSONObject = new JSONObject();
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (contextK == null) {
            contextK = com.smartdigimkt.m7.a.b().a();
        }
        try {
            jSONObject.put(R1, SDMSDK.getInstance().getSDKVersion());
            if (com.smartdigimkt.n8.c.R()) {
                jSONObject.put("sdk_ver", com.smartdigimkt.n8.c.C());
                jSONObject.put(S1, 2);
            } else {
                jSONObject.put("sdk_ver", f.a());
                jSONObject.put(S1, 1);
            }
            jSONObject.put("cpu", com.smartdigimkt.n8.c.v());
            jSONObject.put("platform", 1);
            jSONObject.put("os_platform", 1);
            jSONObject.put("os_vn", com.smartdigimkt.n8.c.E());
            jSONObject.put("os_vc", com.smartdigimkt.n8.c.G());
            jSONObject.put("package_name", com.smartdigimkt.n8.c.t(contextK));
            jSONObject.put("app_vn", com.smartdigimkt.n8.c.B(contextK));
            jSONObject.put("app_vc", com.smartdigimkt.n8.c.A(contextK));
            jSONObject.put("brand", com.smartdigimkt.n8.c.I());
            jSONObject.put("model", com.smartdigimkt.n8.c.D());
            jSONObject.put("screen", com.smartdigimkt.n8.c.w(contextK));
            jSONObject.put("network_type", com.smartdigimkt.n8.c.s(contextK));
            jSONObject.put("mnc", com.smartdigimkt.n8.c.q(contextK));
            jSONObject.put("mcc", com.smartdigimkt.n8.c.p(contextK));
            jSONObject.put("language", com.smartdigimkt.n8.c.o(contextK));
            jSONObject.put("timezone", com.smartdigimkt.n8.c.M());
            jSONObject.put("gp_ver", com.smartdigimkt.n8.c.n(contextK));
            jSONObject.put("ua", com.smartdigimkt.n8.c.w());
            jSONObject.put("orient", com.smartdigimkt.n8.c.K(contextK));
            jSONObject.put("system", 1);
            if (com.smartdigimkt.m6.b.p().E()) {
                jSONObject.put("upid", com.smartdigimkt.s6.d.a(contextK).a() ? com.smartdigimkt.m6.b.p().t() : "");
                jSONObject.put("ps_id", com.smartdigimkt.m6.b.p().q());
                jSONObject.put("first_init_time", com.smartdigimkt.m6.b.p().m());
                jSONObject.put("days_from_first_init", com.smartdigimkt.m6.b.p().o());
                jSONObject.put("gdpr_cs", com.smartdigimkt.m6.c.d() + "" + com.smartdigimkt.s6.d.a(contextK).b());
                jSONObject.put("sp_http", com.smartdigimkt.m6.b.p().w() ? com.smartdigimkt.m6.b.p().z() ? "1" : "3" : com.smartdigimkt.m6.b.p().z() ? "2" : "4");
                com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
                if (cVarB != null) {
                    cVarB.fillRequestDeviceData(jSONObject, i2);
                }
                String strK = com.smartdigimkt.n8.c.K();
                if (!TextUtils.isEmpty(strK)) {
                    jSONObject.put("os_fw", Integer.parseInt(strK));
                }
                if ((i2 & 4) == 4 && (aVarB = com.smartdigimkt.k8.a.e().b()) != null) {
                    aVarB.d(jSONObject);
                }
                if ((i2 & 16) == 16 && (mapF = h.e().f()) != null && !mapF.isEmpty()) {
                    for (Map.Entry<String, String> entry : mapF.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                            jSONObject.put(key, value);
                        }
                    }
                }
                if ((i2 & 64) == 64) {
                    jSONObject.put("isroot", com.smartdigimkt.n8.c.J());
                    jSONObject.put("isagent", com.smartdigimkt.n8.c.J(contextK));
                    jSONObject.put("is_sim", com.smartdigimkt.n8.c.k(contextK));
                    jSONObject.put("is_mul", com.smartdigimkt.n8.c.l(contextK));
                    jSONObject.put("is_vpn", com.smartdigimkt.n8.c.z(contextK));
                    jSONObject.put("is_charge", com.smartdigimkt.n8.c.e(contextK));
                    jSONObject.put("battery", com.smartdigimkt.n8.c.u(contextK));
                    jSONObject.put("http_able", com.smartdigimkt.n8.c.z());
                }
                if ((i2 & 128) == 128 && (jSONArrayArrH = h.e().h()) != null && jSONArrayArrH.length == 2) {
                    JSONArray jSONArray = jSONArrayArrH[0];
                    if (jSONArray != null && jSONArray.length() > 0) {
                        jSONObject.put("al_it_apil", jSONArray);
                    }
                    JSONArray jSONArray2 = jSONArrayArrH[1];
                    if (jSONArray2 != null && jSONArray2.length() > 0) {
                        jSONObject.put("al_it_apil_t", jSONArray2);
                    }
                }
                jSONObject.put("ps", e.c(com.smartdigimkt.n8.c.b(contextK, "ps")));
                jSONObject.put("pm", e.c(com.smartdigimkt.n8.c.a(contextK, "pm")));
            }
            jSONObject.put("app_id", com.smartdigimkt.m6.b.p().f());
            com.smartdigimkt.r7.a.a().b(com.smartdigimkt.m6.b.p().k(), jSONObject);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static JSONObject b(int i2) {
        return a(i2, (List<String>) null);
    }

    private static void b(JSONObject jSONObject) throws Exception {
        SDMUserDeviceInfo sDMUserDeviceInfoE = com.smartdigimkt.m6.c.e();
        if (sDMUserDeviceInfoE != null) {
            String devGaid = sDMUserDeviceInfoE.getDevGaid();
            String devImei = sDMUserDeviceInfoE.getDevImei();
            String devOaid = sDMUserDeviceInfoE.getDevOaid();
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(devGaid)) {
                jSONObject2.put("set_gaid", devGaid);
            }
            if (!TextUtils.isEmpty(devImei)) {
                jSONObject2.put("set_imei", devImei);
            }
            if (!TextUtils.isEmpty(devOaid)) {
                jSONObject2.put("set_oaid", devOaid);
            }
            jSONObject.put("device_set", jSONObject2);
            String devUID2Token = sDMUserDeviceInfoE.getDevUID2Token();
            if (TextUtils.isEmpty(devUID2Token)) {
                return;
            }
            jSONObject.put("u_t", devUID2Token);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject a(int r10, java.util.List<java.lang.String> r11) {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.w7.a.a(int, java.util.List):org.json.JSONObject");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    private static void a(Context context, JSONObject jSONObject) throws Exception {
        int i2 = A0;
        if (i2 == -1) {
            boolean zB = f.b(context);
            boolean zC = f.c(context);
            ?? r3 = zC ? 2 : zB;
            if (zB && zC) {
                r3 = 3;
            }
            if (r3 > 0) {
                jSONObject.put("ms_type", r3);
            }
            A0 = r3;
        } else if (i2 > 0) {
            jSONObject.put("ms_type", i2);
        }
        int i3 = B0;
        if (i3 != -1) {
            if (i3 == 1) {
                jSONObject.put("mini_sdk", i3);
            }
        } else {
            boolean zC2 = f.c();
            if (zC2) {
                jSONObject.put("mini_sdk", zC2 ? 1 : 0);
            }
            B0 = zC2 ? 1 : 0;
        }
    }

    public static void a(JSONObject jSONObject) {
        try {
            com.smartdigimkt.v6.d dVarN = com.smartdigimkt.n8.c.N();
            JSONObject jSONObject2 = new JSONObject();
            int i2 = 1;
            if (dVarN.c() != 1) {
                i2 = 0;
            }
            jSONObject2.put("has_sdk", i2);
            jSONObject2.put("sdk_ver", String.valueOf(dVarN.a()));
            jSONObject2.put("sdk_api_ver", String.valueOf(dVarN.b()));
            jSONObject2.put("open_app_id", com.smartdigimkt.n8.c.O());
            jSONObject.put("wx_data", jSONObject2);
        } catch (Throwable unused) {
        }
    }
}
