package com.mbridge.msdk.setting;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.c0;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.j0;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.smartdigimkt.v0.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b {
    public static int c1 = 1500;
    private boolean D0;
    private long F;
    private JSONArray F0;
    private JSONObject G0;
    private ArrayList<Integer> H;
    private d I;
    private long I0;
    private C0579b J;
    private long N0;
    private HashMap<String, String> O;
    private boolean O0;
    private String P;
    private int U;
    private String U0;
    private String X;
    private Map<String, String> Y;
    private int a1;
    private String b1;
    private int h0;
    private String k0;
    private int l;
    private String l0;
    private List<com.mbridge.msdk.foundation.entity.a> n;
    private int o0;
    private long p;
    private int p0;
    private com.mbridge.msdk.setting.a q;
    private int q0;
    private String r;
    private int r0;
    private Map<String, a> s;
    private boolean t;
    private int u;
    private long u0;
    private long v0;
    private boolean a = false;
    private JSONArray b = new JSONArray();
    private JSONArray c = new JSONArray();
    private String d = "";
    private int e = 0;
    private int f = 0;
    private int g = 2;
    private int h = 0;
    private String i = "";
    private String j = "";
    private String k = "";
    private int m = 0;
    private int o = 0;
    private int v = 1;
    private boolean w = false;
    private String x = "";
    private String y = "";
    private String z = "";
    private String A = "";
    private String B = "";
    private int C = 120;
    private String D = com.mbridge.msdk.foundation.same.net.utils.d.h().i;
    private String E = com.mbridge.msdk.foundation.same.net.utils.d.h().m;
    private int G = c1;
    private int K = 0;
    private long L = 86400;
    private int M = 0;
    private int N = 3;
    private boolean Q = true;
    private int R = 0;
    private boolean S = false;
    private boolean T = false;
    private int V = 0;
    private int W = 0;
    private String Z = "1.0";
    private int a0 = 30;
    private int b0 = 9377;
    private int c0 = 0;
    private int d0 = 5;
    private int e0 = 1;
    private int f0 = 8000;
    private String g0 = "";
    private int i0 = 10;
    private int j0 = 120;
    private String m0 = "";
    private String n0 = "";
    private String s0 = "";
    private String t0 = "";
    private List<Integer> w0 = new ArrayList();
    private int x0 = 3;
    private int y0 = 0;
    private int z0 = 3;
    private int A0 = 0;
    private int B0 = 10;
    private int C0 = 600;
    private int E0 = 0;
    private String H0 = "";
    private int J0 = 8000;
    private int K0 = 1;
    private long L0 = 10;
    private int M0 = 3;
    private int P0 = 1;
    private int Q0 = 1;
    private int R0 = 1;
    private int S0 = 1;
    private String T0 = "";
    private int V0 = 1300;
    private int W0 = 0;
    private int X0 = 0;
    private long Y0 = com.smartdigimkt.o1.b.P;
    private String Z0 = "";

    public static class a {
        private List<String> a;
        private List<String> b;
        private List<String> c;
        private List<String> d;

        public List<String> a() {
            return this.a;
        }

        public void a(JSONObject jSONObject) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("x");
                if (jSONArrayOptJSONArray != null) {
                    this.c = c0.a(jSONArrayOptJSONArray);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("y");
                if (jSONArrayOptJSONArray2 != null) {
                    this.d = c0.a(jSONArrayOptJSONArray2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("width");
                if (jSONArrayOptJSONArray3 != null) {
                    this.b = c0.a(jSONArrayOptJSONArray3);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("height");
                if (jSONArrayOptJSONArray4 != null) {
                    this.a = c0.a(jSONArrayOptJSONArray4);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }

        public List<String> b() {
            return this.b;
        }

        public List<String> c() {
            return this.c;
        }

        public List<String> d() {
            return this.d;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.setting.b$b, reason: collision with other inner class name */
    public static class C0579b {
        private String a;
        private JSONArray b;
        private String c;
        private String d;
        private String e;
        private String f;

        public static C0579b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C0579b c0579b = new C0579b();
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            c0579b.f = jSONObject.optString("title", contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_title", "string")));
            c0579b.a = jSONObject.optString(com.smartdigimkt.o1.b.P3, contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_close_close", "string")));
            c0579b.d = jSONObject.optString(com.smartdigimkt.o1.b.Q3, contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_close_submit", "string")));
            c0579b.e = jSONObject.optString("submit_notice", contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            c0579b.c = jSONObject.optString(ShareConstants.WEB_DIALOG_PARAM_PRIVACY, contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            c0579b.b = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                c0579b.b = jSONArray;
                jSONArray.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                c0579b.b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                c0579b.b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                c0579b.b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                c0579b.b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                c0579b.b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return c0579b;
        }

        public JSONArray b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        public String a() {
            return this.a;
        }
    }

    public static String a(Context context, String str) {
        try {
            g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD != null && gVarD.G() != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = gVarD.G().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = gVarD.G().get(key);
                        return TextUtils.isEmpty(str2) ? "" : str2.replace("{gaid}", com.mbridge.msdk.foundation.tools.f.d());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public long A() {
        return this.L;
    }

    public int B() {
        return this.N;
    }

    public HashMap<String, String> C() {
        return this.O;
    }

    public void D(int i) {
        this.a1 = i;
    }

    public int E() {
        return this.U;
    }

    public int F() {
        return this.V;
    }

    public Map<String, String> G() {
        return this.Y;
    }

    public JSONArray H() {
        return this.b;
    }

    public JSONArray I() {
        return this.c;
    }

    public String J() {
        return this.Z;
    }

    public int K() {
        return this.e0;
    }

    public int L() {
        return this.f0;
    }

    public int M() {
        return this.h0;
    }

    public int N() {
        return this.j0;
    }

    public String O() {
        return this.k0;
    }

    public String P() {
        return this.l0;
    }

    public String Q() {
        return this.Z0;
    }

    public long R() {
        return this.Y0;
    }

    public int S() {
        return this.a1;
    }

    public String T() {
        return this.m0;
    }

    public String U() {
        return this.n0;
    }

    public int V() {
        return this.o0;
    }

    public int W() {
        return this.p0;
    }

    public int X() {
        return this.q0;
    }

    public int Y() {
        return this.r0;
    }

    public void b(Map<String, String> map) {
        this.Y = map;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(long j) {
        this.Y0 = j;
    }

    public void e(int i) {
        this.g = i;
    }

    public void f(int i) {
        this.h = i;
    }

    public void g(int i) {
        this.l = i;
    }

    public void h(int i) {
        this.m = i;
    }

    public void i(int i) {
        this.o = i;
    }

    public com.mbridge.msdk.setting.a j() {
        return this.q;
    }

    public String k() {
        return this.r;
    }

    public Map<String, a> l() {
        return this.s;
    }

    public int m() {
        return this.u;
    }

    public int n() {
        return this.v;
    }

    public String o() {
        return this.x;
    }

    public String p() {
        return this.y;
    }

    public String q() {
        return this.z;
    }

    public String r() {
        return this.A;
    }

    public String s() {
        return this.B;
    }

    public void t(String str) {
        this.Z0 = str;
    }

    public String u() {
        return this.D;
    }

    public String v() {
        return this.E;
    }

    public long w() {
        return this.F;
    }

    public ArrayList<Integer> x() {
        return this.H;
    }

    public d y() {
        return this.I;
    }

    public C0579b z() {
        return this.J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04dd A[Catch: Exception -> 0x0542, TryCatch #10 {Exception -> 0x0542, blocks: (B:125:0x04bb, B:127:0x04dd, B:128:0x04df, B:130:0x04e4, B:131:0x04e6, B:133:0x04eb, B:134:0x04ed, B:136:0x04f2, B:137:0x04f4, B:140:0x0500), top: B:199:0x04bb }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04e4 A[Catch: Exception -> 0x0542, TryCatch #10 {Exception -> 0x0542, blocks: (B:125:0x04bb, B:127:0x04dd, B:128:0x04df, B:130:0x04e4, B:131:0x04e6, B:133:0x04eb, B:134:0x04ed, B:136:0x04f2, B:137:0x04f4, B:140:0x0500), top: B:199:0x04bb }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04eb A[Catch: Exception -> 0x0542, TryCatch #10 {Exception -> 0x0542, blocks: (B:125:0x04bb, B:127:0x04dd, B:128:0x04df, B:130:0x04e4, B:131:0x04e6, B:133:0x04eb, B:134:0x04ed, B:136:0x04f2, B:137:0x04f4, B:140:0x0500), top: B:199:0x04bb }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04f2 A[Catch: Exception -> 0x0542, TryCatch #10 {Exception -> 0x0542, blocks: (B:125:0x04bb, B:127:0x04dd, B:128:0x04df, B:130:0x04e4, B:131:0x04e6, B:133:0x04eb, B:134:0x04ed, B:136:0x04f2, B:137:0x04f4, B:140:0x0500), top: B:199:0x04bb }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05b2 A[Catch: Exception -> 0x028c, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05c9 A[Catch: Exception -> 0x028c, TRY_LEAVE, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x033e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0286 A[Catch: Exception -> 0x028c, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x028f A[Catch: Exception -> 0x028c, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0312 A[Catch: Exception -> 0x028c, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0328 A[Catch: Exception -> 0x028c, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03ab A[Catch: Exception -> 0x028c, TryCatch #1 {Exception -> 0x028c, blocks: (B:5:0x0016, B:9:0x006c, B:14:0x00c0, B:37:0x0175, B:38:0x0178, B:40:0x0286, B:52:0x02c5, B:56:0x02e3, B:58:0x0300, B:60:0x0306, B:61:0x030c, B:63:0x0312, B:65:0x0318, B:66:0x031f, B:67:0x0322, B:69:0x0328, B:70:0x0332, B:89:0x0396, B:91:0x039e, B:94:0x03a5, B:96:0x03ab, B:97:0x03b3, B:99:0x03b9, B:101:0x03c5, B:103:0x03cb, B:111:0x045a, B:124:0x04a5, B:142:0x054b, B:150:0x056f, B:164:0x05a6, B:166:0x05b2, B:167:0x05bd, B:169:0x05c9, B:163:0x05a3, B:159:0x059b, B:153:0x058b, B:149:0x056c, B:123:0x049c, B:88:0x038d, B:43:0x028f, B:45:0x029a, B:47:0x02a0, B:48:0x02a6, B:50:0x02ac, B:51:0x02c2, B:13:0x00bb, B:8:0x0068, B:143:0x055d, B:147:0x0568, B:151:0x0581, B:154:0x058e, B:157:0x0597, B:112:0x0475, B:116:0x0486, B:120:0x0491, B:160:0x059e, B:72:0x033e, B:73:0x034f, B:75:0x0355, B:77:0x0361, B:79:0x036b, B:81:0x0379, B:84:0x0383, B:86:0x0389), top: B:181:0x0016, inners: #0, #2, #6, #7, #9, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.mbridge.msdk.setting.g b(org.json.JSONObject r19) {
        /*
            Method dump skipped, instruction units count: 1502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.setting.b.b(org.json.JSONObject):com.mbridge.msdk.setting.g");
    }

    public void A(int i) {
        if (i > 0) {
            this.i0 = i;
        }
    }

    public boolean A0() {
        return this.Q;
    }

    public void B(int i) {
        this.h0 = i;
    }

    public boolean B0() {
        return this.t;
    }

    public void C(int i) {
        this.j0 = i;
    }

    public boolean C0() {
        return this.w;
    }

    public int D() {
        return this.R;
    }

    public boolean D0() {
        return this.S;
    }

    public void E(int i) {
        this.o0 = i;
    }

    public boolean E0() {
        return this.a;
    }

    public void F(int i) {
        this.p0 = i;
    }

    public boolean F0() {
        return (TextUtils.isEmpty(this.B) || TextUtils.isEmpty(this.z) || TextUtils.isEmpty(this.A) || TextUtils.isEmpty(this.x)) ? false : true;
    }

    public void G(int i) {
        this.q0 = i;
    }

    public boolean G0() {
        return (TextUtils.isEmpty(this.B) || TextUtils.isEmpty(this.z) || TextUtils.isEmpty(this.A) || TextUtils.isEmpty(this.y)) ? false : true;
    }

    public void H(int i) {
        this.r0 = i;
    }

    public boolean H0() {
        return this.T;
    }

    public void I(int i) {
        this.x0 = i;
    }

    public boolean I0() {
        return this.D0;
    }

    public void J(int i) {
        this.y0 = i;
    }

    public boolean J0() {
        return this.O0;
    }

    public void K(int i) {
        this.z0 = i;
    }

    public void L(int i) {
        this.A0 = i;
    }

    public void M(int i) {
        this.B0 = i;
    }

    public void N(int i) {
        this.C0 = i;
    }

    public void O(int i) {
        this.E0 = i;
    }

    public void P(int i) {
        this.J0 = i;
    }

    public void Q(int i) {
        this.K0 = i;
    }

    public void R(int i) {
        this.M0 = i;
    }

    public void S(int i) {
        this.P0 = i;
    }

    public void T(int i) {
        this.Q0 = i;
    }

    public void U(int i) {
        this.R0 = i;
    }

    public void V(int i) {
        this.S0 = i;
    }

    public void W(int i) {
        this.V0 = i;
    }

    public void X(int i) {
        this.W0 = i;
    }

    public void Y(int i) {
        this.X0 = i;
    }

    public long Z() {
        return this.u0;
    }

    public long a0() {
        if (this.v0 <= 0) {
            this.v0 = com.smartdigimkt.o1.b.Q;
        }
        return this.v0;
    }

    public int b0() {
        return this.x0;
    }

    public void c(String str) {
        this.i = str;
    }

    public int c0() {
        return this.y0;
    }

    public void d(int i) {
        this.f = i;
    }

    public int d0() {
        return this.z0;
    }

    public void e(String str) {
        this.k = str;
    }

    public int e0() {
        return this.A0;
    }

    public int f() {
        return this.m;
    }

    public int f0() {
        return this.B0;
    }

    public List<com.mbridge.msdk.foundation.entity.a> g() {
        return this.n;
    }

    public int g0() {
        return this.C0;
    }

    public int h() {
        return this.o;
    }

    public int h0() {
        return this.E0;
    }

    public long i() {
        return this.p;
    }

    public JSONArray i0() {
        return this.F0;
    }

    public void j(int i) {
        this.u = i;
    }

    public JSONObject j0() {
        return this.G0;
    }

    public void k(int i) {
        this.v = i;
    }

    public String k0() {
        return this.H0;
    }

    public void l(int i) {
        this.C = i;
    }

    public long l0() {
        return this.I0;
    }

    public void m(String str) {
        this.E = str;
    }

    public int m0() {
        return this.J0;
    }

    public void n(int i) {
        this.K = i;
    }

    public int n0() {
        return this.K0;
    }

    public void o(int i) {
        this.M = i;
        com.mbridge.msdk.foundation.same.net.utils.d.h().d(i);
    }

    public long o0() {
        return this.L0 * 1000;
    }

    public void p(int i) {
        this.N = i;
    }

    public int p0() {
        return this.M0;
    }

    public void q(int i) {
        this.R = i;
    }

    public long q0() {
        return this.N0;
    }

    public void r(int i) {
        this.U = i;
    }

    public int r0() {
        return this.P0;
    }

    public void s(int i) {
        this.V = i;
    }

    public int s0() {
        return this.Q0;
    }

    public int t() {
        return this.C;
    }

    public int t0() {
        return this.R0;
    }

    public String toString() {
        return " cfc=" + this.u + " getpf=" + this.L + " rurl=" + this.D0;
    }

    public void u(int i) {
        this.a0 = i;
    }

    public int u0() {
        return this.S0;
    }

    public void v(int i) {
        this.b0 = i;
        com.mbridge.msdk.foundation.same.net.utils.d.h().b(i);
        com.mbridge.msdk.foundation.same.net.utils.d.h().c(i);
    }

    public String v0() {
        return this.T0;
    }

    public void w(int i) {
        this.c0 = i;
    }

    public String w0() {
        return this.U0;
    }

    public void x(int i) {
        this.d0 = i;
    }

    public int x0() {
        return this.V0;
    }

    public void y(int i) {
        this.e0 = i;
    }

    public int y0() {
        return this.W0;
    }

    public void z(int i) {
        this.f0 = i;
    }

    public int z0() {
        return this.X0;
    }

    public void A(String str) {
        this.T0 = str;
    }

    public void B(String str) {
        this.U0 = str;
    }

    public void K0() {
        String language = Locale.getDefault().getLanguage();
        if (!G0()) {
            if (!TextUtils.isEmpty(language) && language.equals(com.smartdigimkt.d2.a.S)) {
                this.B = "确认关闭？";
                this.z = "关闭后您将不会获得任何奖励噢~ ";
                this.A = "确认关闭";
                this.y = "继续观看";
            } else {
                this.B = "Confirm to close? ";
                this.z = "You will not be rewarded after closing the window";
                this.A = "Close it";
                this.y = "Continue";
            }
        }
        if (!F0()) {
            if (!TextUtils.isEmpty(language) && language.equals(com.smartdigimkt.d2.a.S)) {
                this.B = "确认关闭？";
                this.z = "关闭后您将不会获得任何奖励噢~ ";
                this.A = "确认关闭";
                this.x = "继续试玩";
                return;
            }
            this.B = "Confirm to close? ";
            this.z = "You will not be rewarded after closing the window";
            this.A = "Close it";
            this.x = "Continue";
        }
    }

    public String c() {
        return this.j;
    }

    public void d(String str) {
        this.j = str;
    }

    public int e() {
        return this.l;
    }

    public void f(String str) {
        this.r = str;
    }

    public void g(String str) {
        this.x = str;
    }

    public void h(String str) {
        this.y = str;
    }

    public void i(String str) {
        this.z = str;
    }

    public void j(String str) {
        this.A = str;
    }

    public void k(String str) {
        this.B = str;
    }

    public void l(String str) {
        this.D = str;
    }

    public void m(int i) {
        this.G = i;
        com.mbridge.msdk.click.utils.a.d = i;
    }

    public void n(String str) {
        this.b1 = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        e.a().b(j0.a(str));
    }

    public void p(String str) {
        this.X = str;
    }

    public void q(String str) {
        this.Z = str;
    }

    public void r(String str) {
        this.k0 = str;
    }

    public void s(String str) {
        this.l0 = str;
    }

    public void t(int i) {
        this.W = i;
    }

    public void u(String str) {
        this.m0 = str;
    }

    public void w(String str) {
        this.s0 = str;
    }

    public void x(String str) {
        this.t0 = str;
    }

    public void y(String str) {
        this.H0 = str;
    }

    public void z(String str) {
        if (TextUtils.isEmpty(this.g0)) {
            return;
        }
        this.g0 = str;
        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.controller.c.m().i())) {
            com.mbridge.msdk.foundation.controller.c.m().d(this.g0);
        }
    }

    public void c(long j) {
        this.L = j;
    }

    public String d() {
        return this.k;
    }

    public void e(long j) {
        this.u0 = j;
    }

    public void f(long j) {
        this.v0 = j;
    }

    public void g(long j) {
        this.I0 = j;
    }

    public void h(long j) {
        this.L0 = j;
    }

    public void i(long j) {
        this.N0 = j;
    }

    public void o(String str) {
        this.P = str;
    }

    public void c(JSONArray jSONArray) {
        this.F0 = jSONArray;
    }

    public void d(boolean z) {
        this.S = z;
    }

    public void e(boolean z) {
        this.a = z;
    }

    public void f(boolean z) {
        this.T = z;
    }

    public void g(boolean z) {
        this.D0 = z;
    }

    public void h(boolean z) {
        this.O0 = z;
    }

    public void v(String str) {
        this.n0 = str;
    }

    public void c(JSONObject jSONObject) {
        this.G0 = jSONObject;
    }

    public void c(boolean z) {
        this.w = z;
    }

    public static Map<String, a> a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
            Iterator<String> itKeys = jSONObjectJsonObjectInit.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    aVar.a(jSONObjectOptJSONObject);
                }
                map.put(next, aVar);
            }
            return map;
        } catch (JSONException e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return null;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public void a(int i) {
        this.w0.add(Integer.valueOf(i));
    }

    private static void a(JSONObject jSONObject) {
        FastKV fastKVBuild = null;
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            try {
                fastKVBuild = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), j0.a(x.b)).build();
            } catch (Exception unused) {
            }
        }
        if (fastKVBuild != null) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                if (jSONObject == null || contextD == null) {
                    return;
                }
                String strOptString = jSONObject.optString("b");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(com.mbridge.msdk.foundation.same.a.V, strOptString)) {
                    com.mbridge.msdk.foundation.same.a.V = strOptString;
                    com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.V);
                    try {
                        fastKVBuild.putString(j0.a(com.smartdigimkt.b0.a.n2), com.mbridge.msdk.foundation.same.a.V);
                    } catch (Exception unused2) {
                    }
                }
                String strOptString2 = jSONObject.optString("c");
                if (TextUtils.isEmpty(strOptString2) || TextUtils.equals(com.mbridge.msdk.foundation.same.a.g, strOptString2)) {
                    return;
                }
                com.mbridge.msdk.foundation.same.a.g = strOptString2;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c", com.mbridge.msdk.foundation.same.a.g);
                try {
                    fastKVBuild.putString(j0.a(com.smartdigimkt.b0.a.q2), com.mbridge.msdk.foundation.same.a.g);
                    return;
                } catch (Exception unused3) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            Context contextD2 = com.mbridge.msdk.foundation.controller.c.m().d();
            if (jSONObject == null || contextD2 == null) {
                return;
            }
            String strOptString3 = jSONObject.optString("b");
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.equals(com.mbridge.msdk.foundation.same.a.V, strOptString3)) {
                com.mbridge.msdk.foundation.same.a.V = strOptString3;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.V);
                SharedPreferences sharedPreferences = contextD2.getSharedPreferences(j0.a(x.b), 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(j0.a(com.smartdigimkt.b0.a.n2), com.mbridge.msdk.foundation.same.a.V);
                    editorEdit.apply();
                }
            }
            String strOptString4 = jSONObject.optString("c");
            if (TextUtils.isEmpty(strOptString4) || TextUtils.equals(com.mbridge.msdk.foundation.same.a.g, strOptString4)) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.g = strOptString4;
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c", com.mbridge.msdk.foundation.same.a.g);
            SharedPreferences sharedPreferences2 = contextD2.getSharedPreferences(j0.a(x.b), 0);
            if (sharedPreferences2 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putString(j0.a(com.smartdigimkt.b0.a.q2), com.mbridge.msdk.foundation.same.a.g);
                editorEdit2.apply();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String a() {
        return this.d;
    }

    public void a(List<com.mbridge.msdk.foundation.entity.a> list) {
        this.n = list;
    }

    public void a(long j) {
        this.p = j;
    }

    public void a(com.mbridge.msdk.setting.a aVar) {
        this.q = aVar;
    }

    public void a(Map<String, a> map) {
        this.s = map;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.H = arrayList;
    }

    public void a(d dVar) {
        this.I = dVar;
    }

    public void a(C0579b c0579b) {
        this.J = c0579b;
    }

    public void a(HashMap<String, String> map) {
        this.O = map;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put("2000088");
        }
        this.b = jSONArray;
    }

    public void a(boolean z) {
        this.Q = z;
    }

    public void b(String str) {
        this.d = str;
    }

    public String b() {
        return this.i;
    }

    public void b(long j) {
        this.F = j;
    }

    public void b(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put("2000041");
            jSONArray.put("2000042");
            jSONArray.put("2000032");
            jSONArray.put("2000079");
        }
        this.c = jSONArray;
    }

    public void b(boolean z) {
        this.t = z;
    }

    public boolean b(int i) {
        return this.w0.contains(Integer.valueOf(i));
    }
}
