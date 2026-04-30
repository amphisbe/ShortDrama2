package com.smartdigimkt.w6;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class n implements Serializable {
    String[] A;
    String[] B;
    String[] C;
    String[] D;
    String[] E;
    String[] F;
    String[] G;
    Map<Integer, String[]> H;
    String[] I;
    String[] J;
    String K;
    String L;
    String M;
    String N;
    String O;
    String P;
    String Q;
    String R;
    String S;
    String T;
    String U;
    String V;
    String W;
    String X;
    String Y;
    String Z;
    String a;
    String a0;
    String[] b;
    String b0;
    String[] c;
    String c0;
    String[] d;
    String d0;
    String[] e;
    String e0;
    String[] f;
    String f0;
    String[] g;
    String g0;
    String[] h;
    String h0;
    String[] i;
    String i0;
    String[] j;
    String j0;
    String[] k;
    String k0;
    String[] l;
    String l0;
    String[] m;
    String m0;
    String[] n;
    String n0;
    String[] o;
    String o0;
    String[] p;
    String p0;
    String[] q;
    String[] q0;
    String[] r;
    String r0;
    String[] s;
    String[] t;
    String[] u;
    String[] v;
    String[] w;
    String[] x;
    String[] y;
    String[] z;

    public static final n a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            n nVar = new n();
            nVar.a = jSONObject.optString("ks");
            nVar.b = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("nurl"));
            nVar.c = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("lurl"));
            nVar.d = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("imp"));
            nVar.e = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("click"));
            nVar.g = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vstart"));
            nVar.h = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("v25"));
            nVar.i = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("v50"));
            nVar.j = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("v75"));
            nVar.k = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("v100"));
            nVar.l = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vpaused"));
            nVar.m = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vclick"));
            nVar.n = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vmute"));
            nVar.o = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vunmute"));
            nVar.p = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("ec_show"));
            nVar.q = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("ec_close"));
            nVar.r = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("apk_dl_star"));
            nVar.s = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("apk_dl_end"));
            nVar.t = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray(com.smartdigimkt.x.j.s0));
            nVar.u = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vresumed"));
            nVar.v = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vskip"));
            nVar.w = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vfail"));
            nVar.x = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("apk_start_install"));
            nVar.y = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("dp_start"));
            nVar.z = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("dp_succ"));
            nVar.A = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("app_install"));
            nVar.B = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("app_uninstall"));
            nVar.C = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("app_unknow"));
            nVar.E = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("dp_inst_fail"));
            nVar.D = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("dp_uninst_fail"));
            nVar.F = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vd_succ"));
            nVar.G = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vrewarded"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("v_p_tracking");
            if (jSONArrayOptJSONArray != null) {
                nVar.H = new HashMap();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("play_sec");
                    nVar.H.put(Integer.valueOf(iOptInt), com.smartdigimkt.n8.h.a(jSONObjectOptJSONObject.optJSONArray("list")));
                }
            }
            nVar.I = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("load_success"));
            nVar.J = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("load_fail"));
            nVar.K = jSONObject.optString("tp_nurl");
            nVar.L = jSONObject.optString("tp_imp");
            nVar.M = jSONObject.optString("tp_click");
            nVar.N = jSONObject.optString("tp_vstart");
            nVar.O = jSONObject.optString("tp_v25");
            nVar.P = jSONObject.optString("tp_v50");
            nVar.Q = jSONObject.optString("tp_v75");
            nVar.R = jSONObject.optString("tp_v100");
            nVar.S = jSONObject.optString("tp_vpaused");
            nVar.T = jSONObject.optString("tp_vclick");
            nVar.U = jSONObject.optString("tp_vmute");
            nVar.V = jSONObject.optString("tp_vunmute");
            nVar.W = jSONObject.optString("tp_ec_show");
            nVar.X = jSONObject.optString("tp_ec_close");
            nVar.Y = jSONObject.optString("tp_apk_dl_star");
            nVar.Z = jSONObject.optString("tp_apk_dl_end");
            nVar.a0 = jSONObject.optString("tp_apk_install");
            nVar.b0 = jSONObject.optString("tp_vresumed");
            nVar.c0 = jSONObject.optString("tp_vskip");
            nVar.d0 = jSONObject.optString("tp_vfail");
            nVar.e0 = jSONObject.optString("tp_apk_start_install");
            nVar.f0 = jSONObject.optString("tp_dp_start");
            nVar.g0 = jSONObject.optString("tp_dp_succ");
            nVar.h0 = jSONObject.optString("tp_app_install");
            nVar.i0 = jSONObject.optString("tp_app_uninstall");
            nVar.j0 = jSONObject.optString("tp_app_unknow");
            nVar.l0 = jSONObject.optString("tp_dp_inst_fail");
            nVar.k0 = jSONObject.optString("tp_dp_uninst_fail");
            nVar.m0 = jSONObject.optString("tp_vd_succ");
            nVar.n0 = jSONObject.optString("tp_vrewarded");
            nVar.o0 = jSONObject.optString("tp_load_success");
            nVar.p0 = jSONObject.optString("tp_load_fail");
            nVar.q0 = com.smartdigimkt.n8.h.a(jSONObject.optJSONArray("vready"));
            nVar.r0 = jSONObject.optString("tp_ready");
            return nVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String A() {
        return this.h0;
    }

    public String B() {
        return this.i0;
    }

    public String C() {
        return this.j0;
    }

    public String D() {
        return this.M;
    }

    public String E() {
        return this.l0;
    }

    public String F() {
        return this.f0;
    }

    public String G() {
        return this.g0;
    }

    public String H() {
        return this.k0;
    }

    public void b(String[] strArr) {
        this.r = strArr;
    }

    public void c(String[] strArr) {
        this.t = strArr;
    }

    public String[] d() {
        return this.t;
    }

    public String[] e() {
        return this.x;
    }

    public String[] f() {
        return this.A;
    }

    public String[] g() {
        return this.B;
    }

    public void h(String[] strArr) {
        this.f = strArr;
    }

    public String[] i() {
        return a(this.e, this.f);
    }

    public String[] j() {
        return this.E;
    }

    public String[] k() {
        return this.y;
    }

    public String[] l() {
        return this.z;
    }

    public String[] m() {
        return this.D;
    }

    public String[] n() {
        return this.q;
    }

    public String[] o() {
        return this.p;
    }

    public String[] p() {
        return this.d;
    }

    public String[] q() {
        return this.J;
    }

    public String[] r() {
        return this.I;
    }

    public String[] s() {
        return this.c;
    }

    public String[] t() {
        return this.b;
    }

    public String u() {
        return this.a;
    }

    public String[] v() {
        return this.G;
    }

    public String w() {
        return this.Z;
    }

    public String x() {
        return this.Y;
    }

    public String y() {
        return this.a0;
    }

    public String z() {
        return this.e0;
    }

    public void A(String[] strArr) {
        this.k = strArr;
    }

    public void B(String[] strArr) {
        this.h = strArr;
    }

    public void C(String[] strArr) {
        this.i = strArr;
    }

    public void D(String[] strArr) {
        this.j = strArr;
    }

    public void E(String[] strArr) {
        this.u = strArr;
    }

    public void F(String[] strArr) {
        this.v = strArr;
    }

    public void G(String[] strArr) {
        this.g = strArr;
    }

    public void H(String[] strArr) {
        this.o = strArr;
    }

    public String I() {
        return this.X;
    }

    public String J() {
        return this.W;
    }

    public String K() {
        return this.L;
    }

    public String L() {
        return this.p0;
    }

    public String M() {
        return this.o0;
    }

    public String N() {
        return this.K;
    }

    public String O() {
        return this.n0;
    }

    public String P() {
        return this.T;
    }

    public String Q() {
        return this.m0;
    }

    public String R() {
        return this.U;
    }

    public String S() {
        return this.S;
    }

    public String T() {
        return this.d0;
    }

    public String U() {
        return this.R;
    }

    public String V() {
        return this.O;
    }

    public String W() {
        return this.P;
    }

    public String X() {
        return this.Q;
    }

    public String Y() {
        return this.r0;
    }

    public String Z() {
        return this.b0;
    }

    public String a0() {
        return this.c0;
    }

    public String[] b() {
        return this.s;
    }

    public String b0() {
        return this.N;
    }

    public String[] c() {
        return this.r;
    }

    public String c0() {
        return this.V;
    }

    public void d(String[] strArr) {
        this.x = strArr;
    }

    public String[] d0() {
        return this.m;
    }

    public void e(String[] strArr) {
        this.A = strArr;
    }

    public Map<Integer, String[]> e0() {
        return this.H;
    }

    public void f(String[] strArr) {
        this.B = strArr;
    }

    public String[] f0() {
        return this.F;
    }

    public void g(String[] strArr) {
        this.C = strArr;
    }

    public String[] g0() {
        return this.n;
    }

    public String[] h() {
        return this.C;
    }

    public String[] h0() {
        return this.l;
    }

    public void i(String[] strArr) {
        this.e = strArr;
    }

    public String[] i0() {
        return this.w;
    }

    public void j(String[] strArr) {
        this.E = strArr;
    }

    public String[] j0() {
        return this.k;
    }

    public void k(String[] strArr) {
        this.y = strArr;
    }

    public String[] k0() {
        return this.h;
    }

    public void l(String[] strArr) {
        this.z = strArr;
    }

    public String[] l0() {
        return this.i;
    }

    public void m(String[] strArr) {
        this.D = strArr;
    }

    public String[] m0() {
        return this.j;
    }

    public void n(String[] strArr) {
        this.q = strArr;
    }

    public String[] n0() {
        return this.q0;
    }

    public void o(String[] strArr) {
        this.p = strArr;
    }

    public String[] o0() {
        return this.u;
    }

    public void p(String[] strArr) {
        this.d = strArr;
    }

    public String[] p0() {
        return this.v;
    }

    public void q(String[] strArr) {
        this.J = strArr;
    }

    public String[] q0() {
        return this.g;
    }

    public void r(String[] strArr) {
        this.I = strArr;
    }

    public String[] r0() {
        return this.o;
    }

    public void s(String[] strArr) {
        this.c = strArr;
    }

    public void t(String[] strArr) {
        this.b = strArr;
    }

    public void u(String[] strArr) {
        this.G = strArr;
    }

    public void v(String[] strArr) {
        this.m = strArr;
    }

    public void w(String[] strArr) {
        this.F = strArr;
    }

    public void x(String[] strArr) {
        this.n = strArr;
    }

    public void y(String[] strArr) {
        this.l = strArr;
    }

    public void z(String[] strArr) {
        this.w = strArr;
    }

    public void a(String[] strArr) {
        this.s = strArr;
    }

    public void a(Map<Integer, String[]> map) {
        this.H = map;
    }

    private String[] a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }
}
