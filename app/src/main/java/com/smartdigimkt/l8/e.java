package com.smartdigimkt.l8;

import android.text.TextUtils;
import androidx.work.PeriodicWorkRequest;
import com.smartdigimkt.n8.j;
import com.smartdigimkt.w6.g;
import com.thinkup.core.oo.m0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class e extends b {
    private static final String W = "PlaceStrategy";
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    private JSONObject B;
    private int C;
    private c D;
    private JSONObject E;
    private int F;
    private double H;
    private double I;
    private String J;
    private String K;
    private String L;
    private double M;
    private String N;
    private int O;
    private List<com.smartdigimkt.z6.a> P;
    private com.smartdigimkt.z6.c Q;
    private JSONArray R;
    private Boolean S;
    private long T;
    private List<f> U;
    private Map<String, f> V;
    private final String f;
    private long g;
    private long h;
    private long i;
    private int j;
    private int k;
    private String l;
    private long m;
    private int n;
    private int o;
    private int p;
    private long q;
    private long r;
    private String s;
    private long t;
    private JSONArray u;
    private JSONArray v;
    private double w;
    private int x;
    private int y;
    private long z;
    private int A = 0;
    private String G = "";

    public static class a {
        public static final String A = "s2s_bd_max";
        public static final String B = "adx_ext";
        public static final String C = "exch_rate_c2u";
        public static final String D = "asid";
        public static final String E = "updateTime";
        public static final String F = "addr_st";
        private static final String G = "u_n_f_sw";
        private static final String H = "m_o";
        private static final String I = "m_o_s";
        private static final String J = "m_o_ks";
        private static final String K = "p_m_o";
        public static final String L = "updateTime";
        private static final String M = "ug_list";
        public static final String a = "ps_ct";
        public static final String b = "ps_ct_out";
        public static final String c = "ps_ct_max";
        public static final String d = "pucs";
        public static final String e = "ad_delivery_sw";
        public static final String f = "session_id";
        public static final String g = "s_t";
        public static final String h = "is_test";
        public static final String i = "format";
        private static final String j = "auto_refresh";
        private static final String k = "auto_refresh_time";
        public static final String l = "hb_bid_timeout";
        public static final String m = "addr_bid";
        public static final String n = "s_ts";
        public static final String o = "adx_list";
        public static final String p = "doffer_list";
        public static final String q = "bid_floor";
        public static final String r = "install_id_max";
        public static final String s = "exclude_id_max";
        public static final String t = "pl_wf_st_type";
        public static final String u = "p_c";
        public static final String v = "e_key_data";
        public static final String w = "unique_id";
        public static final String x = "c_pub_key";
        public static final String y = "s_id";
        public static final String z = "c_id";
    }

    private static e a(String str, JSONObject jSONObject) {
        long jOptLong;
        e eVar = new e(str);
        eVar.T = System.currentTimeMillis();
        try {
            eVar.c(jSONObject);
            eVar.b(jSONObject);
            eVar.a(jSONObject);
            if (jSONObject.isNull("updateTime")) {
                eVar.a(0L);
                jOptLong = 0;
            } else {
                jOptLong = jSONObject.optLong("updateTime");
                eVar.a(jOptLong);
            }
            eVar.g = jSONObject.optLong(a.a, 0L);
            eVar.h = jSONObject.optLong("ps_ct_max", m0.om);
            eVar.i = jSONObject.optLong(a.b, 0L);
            eVar.j = jSONObject.optInt(a.d, 1);
            eVar.k = jSONObject.optInt(a.e, 1);
            eVar.l = jSONObject.optString("session_id");
            eVar.m = jSONObject.optLong(a.g, PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
            eVar.n = jSONObject.optInt("is_test", 2);
            eVar.o = jSONObject.optInt("format", 0);
            eVar.p = jSONObject.optInt("auto_refresh", 0);
            eVar.q = jSONObject.optInt("auto_refresh_time", 0);
            eVar.r = jSONObject.optLong("hb_bid_timeout", 10000L);
            eVar.s = jSONObject.optString("addr_bid");
            eVar.t = jSONObject.optLong(a.n);
            eVar.A = jSONObject.optInt("pl_wf_st_type", 0);
            eVar.B = jSONObject.optJSONObject("p_c");
            eVar.C = jSONObject.optInt("p_m_o", 0);
            eVar.b(jSONObject.optInt("u_n_f_sw", 0));
            eVar.a(com.smartdigimkt.z6.c.w(jSONObject.optString("m_o_s", "")));
            if (!jSONObject.isNull("m_o")) {
                eVar.a(com.smartdigimkt.z6.a.a(jSONObject.optString("m_o"), jSONObject.optString("m_o_ks"), jOptLong, eVar.D()));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("e_key_data");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                c cVarA = c.a();
                cVarA.d(jSONObject.optString("unique_id"));
                cVarA.a(jSONObjectOptJSONObject.optString("c_pub_key"));
                cVarA.b(jSONObjectOptJSONObject.optInt("s_id"));
                cVarA.a(jSONObjectOptJSONObject.optInt("c_id"));
                eVar.D = cVarA;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("addr_st");
            if (jSONObjectOptJSONObject2 != null) {
                eVar.E = jSONObjectOptJSONObject2;
            }
            eVar.F = jSONObject.optInt("s2s_bd_max", 0);
            eVar.G = jSONObject.optString("adx_ext");
            eVar.z = jSONObject.optLong("updateTime", 0L);
            eVar.u = jSONObject.optJSONArray("adx_list");
            eVar.v = jSONObject.optJSONArray("doffer_list");
            eVar.w = jSONObject.optDouble("bid_floor", 0.0d);
            eVar.x = jSONObject.optInt("install_id_max", 0);
            eVar.y = jSONObject.optInt("exclude_id_max", 0);
            double dOptDouble = jSONObject.optDouble("exch_rate_c2u", 0.1614d);
            eVar.H = dOptDouble;
            if (dOptDouble >= 0.0d) {
                eVar.I = 1.0d / dOptDouble;
            }
            j.a(dOptDouble);
            eVar.J = jSONObject.optString(a.D);
        } catch (Throwable unused) {
        }
        if (jSONObject.isNull("ug_list")) {
            eVar.a(new JSONArray());
            return eVar;
        }
        eVar.a(jSONObject.optJSONArray("ug_list"));
        return eVar;
    }

    public static e b(String str, JSONObject jSONObject) {
        e eVarA = a(str, jSONObject);
        if (eVarA != null) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ArrayList arrayList = new ArrayList();
            com.smartdigimkt.m8.b.a(eVarA, concurrentHashMap, arrayList);
            List<f> listA = com.smartdigimkt.m8.b.a(eVarA, eVarA.F(), 0, 1);
            arrayList.clear();
            if (listA != null && !listA.isEmpty()) {
                for (int i = 0; i < listA.size(); i++) {
                    if (listA.get(i).t0() == 35) {
                        arrayList.add(listA.get(i));
                    }
                }
            }
            eVarA.b(arrayList);
            eVarA.a(concurrentHashMap);
        }
        return eVarA;
    }

    public void f(String str) {
        this.K = str;
    }

    public int A() {
        return this.y;
    }

    public int B() {
        return this.x;
    }

    public List<com.smartdigimkt.z6.a> C() {
        return this.P;
    }

    public com.smartdigimkt.z6.c D() {
        return this.Q;
    }

    public List<f> E() {
        return this.U;
    }

    public JSONArray F() {
        return this.R;
    }

    public JSONObject G() {
        return this.B;
    }

    public long H() {
        return this.T;
    }

    public String I() {
        return this.f;
    }

    public long J() {
        return this.m;
    }

    public double K() {
        return this.H;
    }

    public int L() {
        return this.F;
    }

    public long M() {
        return this.t;
    }

    public String N() {
        return this.l;
    }

    public int O() {
        return this.A;
    }

    public Map<String, f> P() {
        return this.V;
    }

    public long Q() {
        return this.i;
    }

    public long R() {
        return this.z;
    }

    public double S() {
        return this.I;
    }

    public int T() {
        return this.O;
    }

    public boolean U() {
        return this.k == 1;
    }

    public boolean V() {
        return this.n == 1;
    }

    public boolean W() {
        int i = this.A;
        if (i != 0) {
            if (i == 1) {
                return false;
            }
            if (i != 2) {
                return true;
            }
        }
        return Y();
    }

    public boolean Z() {
        return this.A == 0;
    }

    public boolean a0() {
        return this.j == 1;
    }

    public void d(String str) {
        this.N = str;
    }

    public void e(String str) {
        this.L = str;
    }

    public String f() {
        return this.N;
    }

    public double g() {
        return this.M;
    }

    public JSONObject h() {
        return this.E;
    }

    public String i() {
        return this.G;
    }

    public f j() {
        List<f> listA = com.smartdigimkt.m8.b.a(this, this.u);
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public JSONArray k() {
        return this.u;
    }

    public String l() {
        return this.J;
    }

    public int m() {
        return this.p;
    }

    public long n() {
        return this.q;
    }

    public String o() {
        return this.s;
    }

    public long p() {
        return this.h;
    }

    public long q() {
        return this.g;
    }

    public String r() {
        return this.L;
    }

    public String s() {
        return this.K;
    }

    public JSONArray t() {
        return this.v;
    }

    public c u() {
        return this.D;
    }

    public int v() {
        return this.o;
    }

    public long w() {
        return this.r;
    }

    public double x() {
        return this.w;
    }

    public Boolean y() {
        return this.S;
    }

    public int z() {
        return this.C;
    }

    private e(String str) {
        this.f = str;
    }

    private boolean Y() {
        if (System.currentTimeMillis() - this.z > this.h) {
            return true;
        }
        return false;
    }

    public boolean X() {
        if (System.currentTimeMillis() - this.z > this.g) {
            return true;
        }
        return false;
    }

    public f c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<f> listE = E();
        if (!listE.isEmpty()) {
            for (int i = 0; i < listE.size(); i++) {
                if (TextUtils.equals(str, listE.get(i).h())) {
                    return listE.get(i);
                }
            }
        }
        return null;
    }

    public void b(List<f> list) {
        this.U = list;
    }

    public void b(int i) {
        this.O = i;
    }

    public com.smartdigimkt.z6.a b(String str) {
        List<com.smartdigimkt.z6.a> list = this.P;
        if (list == null) {
            return null;
        }
        for (com.smartdigimkt.z6.a aVar : list) {
            if (aVar.i() == null) {
                aVar.b((g) this.Q);
            }
            if (TextUtils.equals(str, aVar.L()) && !aVar.b(this.Q)) {
                return aVar;
            }
        }
        return null;
    }

    public f a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<f> listA = com.smartdigimkt.m8.b.a(this, t(), 7, 8);
        if (!listA.isEmpty()) {
            for (int i = 0; i < listA.size(); i++) {
                if (TextUtils.equals(str, listA.get(i).h())) {
                    return listA.get(i);
                }
            }
        }
        return null;
    }

    public void a(Boolean bool) {
        this.S = bool;
    }

    public void a(long j) {
        this.z = j;
    }

    public void a(int i) {
        this.A = i;
    }

    public void a(Map<String, f> map) {
        this.V = map;
    }

    public void a(double d) {
        this.M = d;
    }

    public void a(com.smartdigimkt.z6.c cVar) {
        this.Q = cVar;
    }

    public void a(List<com.smartdigimkt.z6.a> list) {
        this.P = list;
    }

    public void a(JSONArray jSONArray) {
        this.R = jSONArray;
    }
}
