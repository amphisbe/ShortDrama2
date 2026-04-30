package com.smartdigimkt.n1;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.smartdigimkt.v0.i;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.y;
import com.smartdigimkt.x.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a {
    private int A;
    private String B;
    private long C;
    private int D;
    private long E;
    private int E0;
    private long F;
    private int G;
    private long G0;
    private int H;
    private long H0;
    private int I;
    private int I0;
    private String J;
    private int J0;
    private String K;
    private long K0;
    private int L;
    private List<d> M;
    private int M0;
    private List<com.smartdigimkt.x.c> N;
    private int R;
    private LinkedList<String> S;
    private int Y;
    private List<String> Z;
    private int a0;
    private String b;
    private int b0;
    private long c;
    private int c0;
    private int d;
    private int d0;
    private String e0;
    private Map<String, C0816a> e1;
    private int f;
    private String f0;
    private boolean g;
    private b g1;
    private Map<String, String> h;
    private boolean i;
    private long j;
    private List<c> l;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private String f29304l1;
    private boolean m;
    private String m1;
    private long n;
    private long o;
    private String o0;
    private long p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private long u;
    private List<String> v;
    private int w;
    private int x;
    private int y;
    private int z;
    private int a = 0;
    private long e = 86400;
    private String k = "";
    private boolean O = false;
    private int P = 3;
    private boolean Q = true;
    private int T = 0;
    private int U = com.smartdigimkt.o1.b.l2;
    private int V = 10;
    private int W = 120;
    private String X = "";
    private int g0 = 1;
    private int h0 = 1;
    private int i0 = 1;
    private int j0 = 0;
    private int k0 = 1;
    private String l0 = "";
    private int m0 = 0;
    private int n0 = 2;
    private int p0 = 86400;
    private String q0 = "LdxThdi1WBK\\/WgfPhbxQYkeXHBPwHZKAJ7eXHM==";
    private String r0 = "LdxThdi1WBK\\/WgfPhbxQYkeXHBPwHZKsYFh=";
    private int s0 = 1;
    private int t0 = 30;
    private int u0 = 5;
    private int v0 = 0;
    private int w0 = 0;
    private int x0 = 9377;
    private int y0 = 0;
    private int z0 = 0;
    private int A0 = 0;
    private int B0 = 2;
    private int C0 = 10;
    private List<Integer> D0 = new ArrayList();
    private int F0 = 1;
    private int L0 = 3;
    private String N0 = "";
    private String O0 = "";
    private String P0 = "";
    private String Q0 = "";
    private String R0 = "";
    private int S0 = 0;
    private int T0 = 21600;
    private int U0 = 2;
    private int V0 = 0;
    private int W0 = 0;
    private int X0 = 604800;
    private int Y0 = 0;
    private String Z0 = "";
    private String a1 = "";
    private String b1 = "";
    private String c1 = "";
    private String d1 = "";
    private int f1 = 0;
    private int h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private String f29303i1 = "";
    private int j1 = 2;
    private int k1 = 7200;
    private int n1 = 0;
    private boolean o1 = false;
    private int p1 = 1;
    private int q1 = 0;
    private int r1 = 0;
    private int s1 = 0;
    private int t1 = 3;
    private int u1 = 600;
    private int v1 = 10;

    /* JADX INFO: renamed from: com.smartdigimkt.n1.a$a, reason: collision with other inner class name */
    public static class C0816a {
        private List<String> a;
        private List<String> b;
        private List<String> c;
        private List<String> d;

        public List<String> a() {
            return this.d;
        }

        public List<String> b() {
            return this.c;
        }

        public List<String> c() {
            return this.a;
        }

        public List<String> d() {
            return this.b;
        }

        public void a(List<String> list) {
            this.d = list;
        }

        public void b(List<String> list) {
            this.c = list;
        }

        public void c(List<String> list) {
            this.a = list;
        }

        public void d(List<String> list) {
            this.b = list;
        }

        public void a(JSONObject jSONObject) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("x");
                if (jSONArrayOptJSONArray != null) {
                    this.a = i.a(jSONArrayOptJSONArray);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("y");
                if (jSONArrayOptJSONArray2 != null) {
                    this.b = i.a(jSONArrayOptJSONArray2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("width");
                if (jSONArrayOptJSONArray3 != null) {
                    this.c = i.a(jSONArrayOptJSONArray3);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("height");
                if (jSONArrayOptJSONArray4 != null) {
                    this.d = i.a(jSONArrayOptJSONArray4);
                }
            } catch (Exception e) {
                if (com.smartdigimkt.b.b.a) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static class b {
        private String a;
        private String b;
        private String c;
        private JSONArray d;

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            b bVar = new b();
            Context contextK = com.smartdigimkt.m6.b.p().k();
            bVar.a = jSONObject.optString("title", contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_title", "string")));
            bVar.b = jSONObject.optString(com.smartdigimkt.o1.b.P3, contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_close_close", "string")));
            bVar.c = jSONObject.optString(com.smartdigimkt.o1.b.Q3, contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_close_submit", "string")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            bVar.d = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                bVar.d = jSONArray;
                jSONArray.put(contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_content_stuck", "string")));
                bVar.d.put(contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_content_cnr", "string")));
                bVar.d.put(contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_content_balck_screen", "string")));
                bVar.d.put(contextK.getString(k.a(contextK, "sdm_cm_feedback_dialog_content_other", "string")));
            }
            return bVar;
        }

        public void b(String str) {
            this.c = str;
        }

        public void c(String str) {
            this.a = str;
        }

        public JSONArray b() {
            return this.d;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.a;
        }

        public String a() {
            return this.b;
        }

        public void a(String str) {
            this.b = str;
        }

        public void a(JSONArray jSONArray) {
            this.d = jSONArray;
        }
    }

    public void A(int i) {
        this.p0 = i;
    }

    public String B() {
        return this.O0;
    }

    public String C() {
        return this.P0;
    }

    public String D() {
        return this.N0;
    }

    public String E() {
        return this.q0;
    }

    public String F() {
        return this.k;
    }

    public long G() {
        return this.j;
    }

    public void H(int i) {
        if (i > 0) {
            this.C0 = i;
        }
    }

    public void I(int i) {
        this.R = i;
    }

    public void J(int i) {
        this.W = i;
    }

    public void K(int i) {
        this.V = i;
    }

    public void L(int i) {
        this.t = i;
    }

    public void M(int i) {
        this.S0 = i;
    }

    public long N() {
        return this.e;
    }

    public int O() {
        return this.I;
    }

    public int P() {
        return this.F0;
    }

    public int Q() {
        return this.s0;
    }

    public void R(int i) {
        this.L0 = i;
    }

    public int S() {
        return this.L;
    }

    public int T() {
        return this.m0;
    }

    public void U(int i) {
        this.b0 = i;
    }

    public String V() {
        return this.o0;
    }

    public int W() {
        return this.n0;
    }

    public int X() {
        return this.p0;
    }

    public void Y(int i) {
        this.G = i;
    }

    public void Z(int i) {
        this.a0 = i;
    }

    public void a(LinkedList<String> linkedList) {
        this.S = linkedList;
    }

    public void a0(int i) {
        this.Y0 = i;
    }

    public String b() {
        return this.X;
    }

    public int b0() {
        return this.v0;
    }

    public void c(String str) {
        this.X = str;
    }

    public int c0() {
        return this.u0;
    }

    public void d(long j) {
        this.e = j;
    }

    public int d0() {
        return this.w0;
    }

    public void e(int i) {
        this.A0 = i;
    }

    public int e0() {
        return this.W0;
    }

    public void f(int i) {
        this.y0 = i;
    }

    public int f0() {
        return this.C0;
    }

    public void g(int i) {
        this.B0 = i;
    }

    public int g0() {
        return this.R;
    }

    public void h(int i) {
        this.z0 = i;
    }

    public int h0() {
        return this.W;
    }

    public void i(String str) {
        this.r0 = str;
    }

    public int i0() {
        return this.V;
    }

    public void j(long j) {
        this.H0 = j;
    }

    public void j0(int i) {
        this.X0 = i;
    }

    public void k(int i) {
        this.a = i;
    }

    public void k0(int i) {
        this.k0 = i;
    }

    public int l() {
        return this.M0;
    }

    public int l0() {
        return this.t;
    }

    public void m(int i) {
        this.T = i;
    }

    public void m0(int i) {
        this.i0 = i;
    }

    public void n(int i) {
        this.U = i;
    }

    public void n0(int i) {
        this.h0 = i;
    }

    public List<com.smartdigimkt.x.c> o() {
        return this.N;
    }

    public void o0(int i) {
        this.f = i;
    }

    public int p() {
        return this.a;
    }

    public int p0() {
        return this.A;
    }

    public void q(String str) {
        this.o0 = str;
    }

    public void q0(int i) {
        this.g0 = i;
    }

    public List<d> r() {
        return this.M;
    }

    public long r0() {
        return this.F;
    }

    public void s(String str) {
        this.K = str;
    }

    public int s0() {
        return this.x;
    }

    public String t() {
        return this.r0;
    }

    public void t0(int i) {
        this.z = i;
    }

    public void u(int i) {
        this.s0 = i;
    }

    public int u0() {
        return this.L0;
    }

    public int v() {
        return this.d;
    }

    public LinkedList<String> w() {
        return this.S;
    }

    public int x() {
        return this.T;
    }

    public int y() {
        return this.U * 1000;
    }

    public void z(int i) {
        this.n0 = i;
    }

    public String A() {
        return this.Q0;
    }

    public int A0() {
        return this.s;
    }

    public void B(int i) {
        this.t0 = i;
    }

    public String B0() {
        return this.e0;
    }

    public void C(int i) {
        this.x0 = i;
    }

    public String C0() {
        return this.d1;
    }

    public void D(int i) {
        this.v0 = i;
    }

    public String D0() {
        return this.c1;
    }

    public void E(int i) {
        this.u0 = i;
    }

    public int E0() {
        return this.G;
    }

    public void F(int i) {
        this.w0 = i;
    }

    public long F0() {
        return this.n;
    }

    public void G(int i) {
        this.W0 = i;
    }

    public long G0() {
        if (this.u <= 0) {
            this.u = com.smartdigimkt.o1.b.Q;
        }
        return this.u;
    }

    public int H() {
        return this.E0;
    }

    public int H0() {
        return this.a0;
    }

    public int I() {
        return this.D;
    }

    public int I0() {
        return this.Y0;
    }

    public long J() {
        return this.E;
    }

    public String J0() {
        return this.f0;
    }

    public int K() {
        return this.H;
    }

    public int K0() {
        return this.P;
    }

    public b L() {
        return this.g1;
    }

    public int L0() {
        return this.s1;
    }

    public int M() {
        return this.f1;
    }

    public int M0() {
        return this.t1;
    }

    public void N(int i) {
        this.T0 = i;
    }

    public int N0() {
        return this.r1;
    }

    public void O(int i) {
        this.A = i;
    }

    public int O0() {
        return this.v1;
    }

    public void P(int i) {
        this.F = i;
    }

    public int P0() {
        return this.u1;
    }

    public void Q(int i) {
        this.x = i;
    }

    public int Q0() {
        return this.V0;
    }

    public int R() {
        return this.q1;
    }

    public int R0() {
        return this.j0;
    }

    public void S(int i) {
        this.c0 = i;
    }

    public long S0() {
        return this.K0;
    }

    public void T(int i) {
        this.d0 = i;
    }

    public String T0() {
        return this.B;
    }

    public int U() {
        return this.h1;
    }

    public long U0() {
        return this.C * 1000;
    }

    public void V(int i) {
        this.r = i;
    }

    public long V0() {
        return this.H0 * 1000;
    }

    public void W(int i) {
        this.Y = i;
    }

    public int W0() {
        return this.X0;
    }

    public void X(int i) {
        this.s = i;
    }

    public long X0() {
        return this.p;
    }

    public Map<String, String> Y() {
        return this.h;
    }

    public List<c> Y0() {
        return this.l;
    }

    public int Z() {
        return this.t0;
    }

    public int Z0() {
        return this.k0;
    }

    public void a(List<com.smartdigimkt.x.c> list) {
        this.N = list;
    }

    public int a0() {
        return this.x0;
    }

    public String a1() {
        return this.l0;
    }

    public boolean b(int i) {
        return this.D0.contains(Integer.valueOf(i));
    }

    public void b0(int i) {
        this.P = i;
    }

    public int b1() {
        return this.J0;
    }

    public void c(List<String> list) {
        this.Z = list;
    }

    public void c0(int i) {
        this.s1 = i;
    }

    public long c1() {
        return this.c;
    }

    public void d(List<c> list) {
        this.l = list;
    }

    public void d0(int i) {
        this.t1 = i;
    }

    public int d1() {
        return this.i0;
    }

    public int e() {
        return this.A0;
    }

    public void e0(int i) {
        this.r1 = i;
    }

    public int e1() {
        return this.h0;
    }

    public int f() {
        return this.y0;
    }

    public void f0(int i) {
        this.v1 = i;
    }

    public int f1() {
        return this.f;
    }

    public int g() {
        return this.B0;
    }

    public void g0(int i) {
        this.u1 = i;
    }

    public int g1() {
        return this.I0;
    }

    public int h() {
        return this.z0;
    }

    public void h0(int i) {
        this.V0 = i;
    }

    public int h1() {
        return this.g0;
    }

    public void i(long j) {
        this.C = j;
    }

    public void i0(int i) {
        this.j0 = i;
    }

    public int i1() {
        return this.U0;
    }

    public void j(String str) {
        this.R0 = str;
    }

    public String j0() {
        return this.m1;
    }

    public String j1() {
        return this.f29304l1;
    }

    public void k(long j) {
        this.p = j;
    }

    public String k0() {
        return this.K;
    }

    public int k1() {
        return this.y;
    }

    public void l(long j) {
        this.c = j;
    }

    public void l0(int i) {
        this.J0 = i;
    }

    public int l1() {
        return this.z;
    }

    public void m(String str) {
        this.P0 = str;
    }

    public int m0() {
        return this.S0;
    }

    public int m1() {
        return this.p1;
    }

    public String n() {
        return this.J;
    }

    public int n0() {
        return this.T0;
    }

    public boolean n1() {
        return this.g;
    }

    public void o(String str) {
        this.q0 = str;
    }

    public String o0() {
        return this.f29303i1;
    }

    public boolean o1() {
        return this.Q;
    }

    public void p(int i) {
        this.D = i;
    }

    public void p0(int i) {
        this.I0 = i;
    }

    public boolean p1() {
        return this.i;
    }

    public void q(int i) {
        this.H = i;
    }

    public List<String> q0() {
        return this.Z;
    }

    public boolean q1() {
        return this.o1;
    }

    public void r(int i) {
        this.f1 = i;
    }

    public void r0(int i) {
        this.U0 = i;
    }

    public boolean r1() {
        return (TextUtils.isEmpty(this.N0) || TextUtils.isEmpty(this.O0) || TextUtils.isEmpty(this.P0) || TextUtils.isEmpty(this.R0)) ? false : true;
    }

    public void s(int i) {
        this.I = i;
    }

    public void s0(int i) {
        this.y = i;
    }

    public boolean s1() {
        return (TextUtils.isEmpty(this.N0) || TextUtils.isEmpty(this.O0) || TextUtils.isEmpty(this.P0) || TextUtils.isEmpty(this.Q0)) ? false : true;
    }

    public void t(int i) {
        this.F0 = i;
    }

    public long t0() {
        return this.G0 * 1000;
    }

    public boolean t1() {
        return this.O;
    }

    public String toString() {
        return "cc=" + this.b + " upal=" + this.c + " cfc=" + this.d + " getpf=" + this.e + " uplc=" + this.f + " rurl=" + this.m;
    }

    public void u(String str) {
        this.e0 = str;
    }

    public void u0(int i) {
        this.p1 = i;
    }

    public boolean u1() {
        return this.m;
    }

    public void v(String str) {
        this.d1 = str;
    }

    public int v0() {
        return this.c0;
    }

    public boolean v1() {
        return this.q;
    }

    public void w(int i) {
        this.L = i;
    }

    public int w0() {
        return this.d0;
    }

    public boolean w1() {
        return (TextUtils.isEmpty(this.Z0) || TextUtils.isEmpty(this.b1) || TextUtils.isEmpty(this.a1)) ? false : true;
    }

    public void x(int i) {
        this.m0 = i;
    }

    public int x0() {
        return this.b0;
    }

    public String x1() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.smartdigimkt.o1.b.h, this.b);
            jSONObject.put(com.smartdigimkt.o1.b.l, this.c);
            jSONObject.put(com.smartdigimkt.o1.b.m, this.d);
            jSONObject.put(com.smartdigimkt.o1.b.p, this.f);
            jSONObject.put(com.smartdigimkt.o1.b.w, this.g);
            jSONObject.put(com.smartdigimkt.o1.b.o, this.i);
            jSONObject.put("plct", this.n);
            jSONObject.put(com.smartdigimkt.o1.b.B, this.o);
            jSONObject.put(com.smartdigimkt.o1.b.C, this.m);
            jSONObject.put(com.smartdigimkt.o1.b.G, this.q);
            jSONObject.put("plctb", this.u);
            jSONObject.put(com.smartdigimkt.o1.b.b0, this.G0);
            jSONObject.put(com.smartdigimkt.o1.b.c0, this.H0);
            jSONObject.put(com.smartdigimkt.o1.b.f0, this.y);
            jSONObject.put(com.smartdigimkt.o1.b.g0, this.z);
            jSONObject.put(com.smartdigimkt.o1.b.i, this.J);
            jSONObject.put(com.smartdigimkt.o1.b.j, this.K);
            jSONObject.put(com.smartdigimkt.o1.b.k, this.L);
            jSONObject.put(com.smartdigimkt.o1.b.i0, this.K0);
            jSONObject.put(com.smartdigimkt.o1.b.a0, this.x);
            jSONObject.put(com.smartdigimkt.o1.b.G0, this.F);
            jSONObject.put(com.smartdigimkt.o1.b.E0, this.D);
            jSONObject.put(com.smartdigimkt.o1.b.F0, this.E);
            jSONObject.put(com.smartdigimkt.o1.b.e0, this.J0);
            jSONObject.put(com.smartdigimkt.o1.b.o1, this.L0);
            jSONObject.put(com.smartdigimkt.o1.b.w1, this.F0);
            jSONObject.put("iex", this.I);
            jSONObject.put(com.smartdigimkt.o1.b.o0, this.G);
            jSONObject.put(com.smartdigimkt.o1.b.p0, this.H);
            jSONObject.put(com.smartdigimkt.o1.b.t0, this.M0);
            jSONObject.put(com.smartdigimkt.o1.b.l0, this.E0);
            jSONObject.put("pf", this.Y);
            jSONObject.put(com.smartdigimkt.o1.b.A0, this.a0);
            jSONObject.put(com.smartdigimkt.o1.b.B0, this.e0);
            jSONObject.put(com.smartdigimkt.o1.b.x0, this.b0);
            jSONObject.put("add", this.c0);
            jSONObject.put(com.smartdigimkt.o1.b.z0, this.d0);
            jSONObject.put(com.smartdigimkt.o1.b.d0, this.I0);
            jSONObject.put(com.smartdigimkt.o1.b.F1, this.h0);
            jSONObject.put(com.smartdigimkt.o1.b.G1, this.g0);
            jSONObject.put(com.smartdigimkt.o1.b.H1, this.i0);
            jSONObject.put(com.smartdigimkt.o1.b.f29305I1, this.j0);
            jSONObject.put(com.smartdigimkt.o1.b.J1, this.k0);
            jSONObject.put(com.smartdigimkt.o1.b.L1, this.m0);
            jSONObject.put(com.smartdigimkt.o1.b.K1, this.l0);
            jSONObject.put(com.smartdigimkt.o1.b.W1, this.n0);
            jSONObject.put(com.smartdigimkt.o1.b.Z1, this.p0);
            jSONObject.put(com.smartdigimkt.o1.b.P2, this.a);
            jSONObject.put(com.smartdigimkt.o1.b.U2, this.f29303i1);
            jSONObject.put(com.smartdigimkt.o1.b.j3, this.W);
            jSONObject.put(com.smartdigimkt.o1.b.h3, this.V);
            jSONObject.put(com.smartdigimkt.o1.b.x3, this.o1);
            jSONObject.put(com.smartdigimkt.o1.b.u3, this.n1);
            jSONObject.put("isDefault", this.q1);
            return jSONObject.toString();
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public void y(String str) {
        this.B = str;
    }

    public int y0() {
        return this.r;
    }

    public void z(String str) {
        this.l0 = str;
    }

    public int z0() {
        return this.Y;
    }

    public void A(String str) {
        this.f29304l1 = str;
    }

    public void a(int i) {
        this.D0.add(Integer.valueOf(i));
    }

    public void b(List<d> list) {
        this.M = list;
    }

    public void c(long j) {
        this.E = j;
    }

    public void d(String str) {
        this.Z0 = str;
    }

    public void e(long j) {
        this.G0 = j;
    }

    public void f(boolean z) {
        this.m = z;
    }

    public void g(String str) {
        this.J = str;
    }

    public void h(long j) {
        this.K0 = j;
    }

    public void i(int i) {
        this.M0 = i;
    }

    public String j() {
        return this.b1;
    }

    public void k(String str) {
        this.Q0 = str;
    }

    public void l(int i) {
        this.d = i;
    }

    public int m() {
        return this.n1;
    }

    public void n(String str) {
        this.N0 = str;
    }

    public void o(int i) {
        this.E0 = i;
    }

    public void p(String str) {
        this.k = str;
    }

    public long q() {
        return this.o;
    }

    public void r(String str) {
        this.m1 = str;
    }

    public String s() {
        return this.b;
    }

    public void t(String str) {
        this.f29303i1 = str;
    }

    public Map<String, C0816a> u() {
        return this.e1;
    }

    public void v(int i) {
        this.q1 = i;
    }

    public void w(String str) {
        this.c1 = str;
    }

    public void x(String str) {
        this.f0 = str;
    }

    public void y(int i) {
        this.h1 = i;
    }

    public void y1() {
        Locale.getDefault().getLanguage();
        if (!s1()) {
            this.N0 = "Confirm to close? ";
            this.O0 = "You will not be rewarded after closing the window";
            this.P0 = "Close it";
            this.Q0 = "Continue";
        }
        if (!r1()) {
            this.N0 = "Confirm to close? ";
            this.O0 = "You will not be rewarded after closing the window";
            this.P0 = "Close it";
            this.R0 = "Continue";
        }
    }

    public String z() {
        return this.R0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a b(String str) {
        ArrayList arrayList;
        d dVarC;
        List<com.smartdigimkt.x.c> arrayList2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            a aVar = new a();
            try {
                aVar.h(jSONObject.optString(com.smartdigimkt.o1.b.h));
                aVar.s(jSONObject.optString(com.smartdigimkt.o1.b.j, com.smartdigimkt.n1.b.c));
                aVar.l(jSONObject.optLong(com.smartdigimkt.o1.b.l));
                aVar.l(jSONObject.optInt(com.smartdigimkt.o1.b.m));
                aVar.d(jSONObject.optLong("getpf"));
                aVar.o0(jSONObject.optInt(com.smartdigimkt.o1.b.p));
                aVar.a(jSONObject.optBoolean(com.smartdigimkt.o1.b.w));
                aVar.b(jSONObject.optLong("current_time"));
                aVar.c(jSONObject.optBoolean(com.smartdigimkt.o1.b.o));
                aVar.a(jSONObject.optLong(com.smartdigimkt.o1.b.B));
                aVar.f(jSONObject.optLong("plct") == 0 ? com.smartdigimkt.o1.b.P : jSONObject.optLong("plct"));
                aVar.f(jSONObject.optBoolean(com.smartdigimkt.o1.b.C));
                aVar.k(jSONObject.optLong(com.smartdigimkt.o1.b.F));
                aVar.g(jSONObject.optBoolean(com.smartdigimkt.o1.b.G));
                aVar.V(jSONObject.optInt(com.smartdigimkt.o1.b.X));
                aVar.X(jSONObject.optInt(com.smartdigimkt.o1.b.Y));
                aVar.w(jSONObject.optInt(com.smartdigimkt.o1.b.k));
                aVar.L(jSONObject.optInt(com.smartdigimkt.o1.b.Z, 1800));
                aVar.Q(jSONObject.optInt(com.smartdigimkt.o1.b.a0));
                aVar.g(jSONObject.optLong("plctb") == 0 ? com.smartdigimkt.o1.b.Q : jSONObject.optLong("plctb"));
                aVar.p0(jSONObject.optInt(com.smartdigimkt.o1.b.d0));
                aVar.l0(jSONObject.optInt(com.smartdigimkt.o1.b.e0));
                aVar.Q(jSONObject.optInt(com.smartdigimkt.o1.b.a0, 100));
                aVar.s0(jSONObject.optInt(com.smartdigimkt.o1.b.f0, 2));
                aVar.t0(jSONObject.optInt(com.smartdigimkt.o1.b.g0, 2));
                boolean z = true;
                aVar.O(jSONObject.optInt(com.smartdigimkt.o1.b.h0, 1));
                aVar.h(jSONObject.optLong(com.smartdigimkt.o1.b.i0, com.smartdigimkt.o1.b.C0));
                aVar.y(jSONObject.optString(com.smartdigimkt.o1.b.j0));
                aVar.i(jSONObject.optLong(com.smartdigimkt.o1.b.k0, com.smartdigimkt.o1.b.D0));
                aVar.p(jSONObject.optInt(com.smartdigimkt.o1.b.E0, 1));
                aVar.c(jSONObject.optInt(com.smartdigimkt.o1.b.F0, 604800));
                aVar.P(jSONObject.optInt(com.smartdigimkt.o1.b.G0, com.smartdigimkt.o1.b.K0));
                aVar.R(jSONObject.optInt(com.smartdigimkt.o1.b.o1, 3));
                aVar.t(jSONObject.optInt(com.smartdigimkt.o1.b.w1, 1));
                aVar.x(jSONObject.optString(com.smartdigimkt.o1.b.H0, ""));
                aVar.o(jSONObject.optInt(com.smartdigimkt.o1.b.l0, 1));
                aVar.n0(jSONObject.optInt(com.smartdigimkt.o1.b.F1, 1));
                aVar.q0(jSONObject.optInt(com.smartdigimkt.o1.b.G1, 1));
                aVar.m0(jSONObject.optInt(com.smartdigimkt.o1.b.H1, 1));
                int i = 0;
                aVar.i0(jSONObject.optInt(com.smartdigimkt.o1.b.f29305I1, 0));
                aVar.k0(jSONObject.optInt(com.smartdigimkt.o1.b.J1, 1));
                aVar.x(jSONObject.optInt(com.smartdigimkt.o1.b.L1, -1));
                aVar.z(jSONObject.optInt(com.smartdigimkt.o1.b.W1, 2));
                aVar.A(jSONObject.optInt(com.smartdigimkt.o1.b.Z1, 86400));
                aVar.q(jSONObject.optString(com.smartdigimkt.o1.b.X1));
                aVar.i(jSONObject.optString(com.smartdigimkt.o1.b.H2));
                aVar.o(jSONObject.optString(com.smartdigimkt.o1.b.G2));
                aVar.u(jSONObject.optInt(com.smartdigimkt.o1.b.O2));
                aVar.n(jSONObject.optInt(com.smartdigimkt.o1.b.j2, com.smartdigimkt.o1.b.l2));
                aVar.m(jSONObject.optInt(com.smartdigimkt.o1.b.i2, 0));
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.smartdigimkt.o1.b.h2);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        LinkedList<String> linkedList = new LinkedList<>();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            linkedList.add(jSONArrayOptJSONArray.optString(i2));
                        }
                        aVar.a(linkedList);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                long jOptLong = jSONObject.optLong(com.smartdigimkt.o1.b.b0);
                if (jOptLong == 0) {
                    aVar.e(20L);
                } else {
                    aVar.e(jOptLong);
                }
                long jOptLong2 = jSONObject.optLong(com.smartdigimkt.o1.b.c0);
                if (jOptLong2 == 0) {
                    aVar.j(10L);
                } else {
                    aVar.j(jOptLong2);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(com.smartdigimkt.o1.b.v);
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        HashMap map = new HashMap();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i3);
                            map.put(jSONObjectOptJSONObject.optString("domain"), jSONObjectOptJSONObject.optString("format"));
                        }
                        aVar.b(map);
                    }
                }
                aVar.Y(jSONObject.optInt(com.smartdigimkt.o1.b.o0, 3));
                aVar.q(jSONObject.optInt(com.smartdigimkt.o1.b.p0, 86400));
                aVar.s(jSONObject.optInt("iex", 1));
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(com.smartdigimkt.o1.b.r0);
                if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                        String strOptString = jSONArrayOptJSONArray3.optString(i4);
                        if (y.b(strOptString) && (dVarC = d.c(new JSONObject(strOptString))) != null) {
                            arrayList.add(dVarC);
                        }
                    }
                }
                if (arrayList != null) {
                    aVar.b(arrayList);
                }
                try {
                    JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray(com.smartdigimkt.o1.b.s0);
                    if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                        arrayList2 = new ArrayList<>();
                        for (int i5 = 0; i5 < jSONArrayOptJSONArray4.length(); i5++) {
                            String strOptString2 = jSONArrayOptJSONArray4.optString(i5);
                            if (y.b(strOptString2)) {
                                JSONObject jSONObject2 = new JSONObject(strOptString2);
                                arrayList2.add(new com.smartdigimkt.x.c(jSONObject2.optInt("adtype"), jSONObject2.optString("unitid")));
                            }
                        }
                    }
                    if (arrayList2 != null) {
                        aVar.a(arrayList2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                aVar.i(jSONObject.optInt(com.smartdigimkt.o1.b.t0, com.smartdigimkt.o1.b.y1));
                aVar.W(jSONObject.optInt("pf", 900));
                aVar.Z(jSONObject.optInt(com.smartdigimkt.o1.b.A0, 20));
                aVar.u(jSONObject.optString(com.smartdigimkt.o1.b.B0));
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray(com.smartdigimkt.o1.b.v0);
                if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                        arrayList3.add(jSONArrayOptJSONArray5.optString(i6));
                    }
                    aVar.c(arrayList3);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(com.smartdigimkt.o1.b.w0);
                if (jSONObjectOptJSONObject2 != null) {
                    aVar.U(jSONObjectOptJSONObject2.optInt(com.smartdigimkt.o1.b.x0, 1));
                    aVar.S(jSONObjectOptJSONObject2.optInt("add", 1));
                    aVar.T(jSONObjectOptJSONObject2.optInt(com.smartdigimkt.o1.b.z0, 1));
                }
                aVar.n(jSONObject.optString(com.smartdigimkt.o1.b.u2, ""));
                aVar.l(jSONObject.optString(com.smartdigimkt.o1.b.v2, ""));
                aVar.m(jSONObject.optString(com.smartdigimkt.o1.b.w2, ""));
                aVar.k(jSONObject.optString(com.smartdigimkt.o1.b.x2, ""));
                aVar.j(jSONObject.optString(com.smartdigimkt.o1.b.y2, ""));
                aVar.M(jSONObject.optInt(com.smartdigimkt.o1.b.z2, 0));
                aVar.N(jSONObject.optInt(com.smartdigimkt.o1.b.A2, 21600));
                aVar.r0(jSONObject.optInt(com.smartdigimkt.o1.b.B2, 2));
                aVar.h0(jSONObject.optInt(com.smartdigimkt.o1.b.C2, 0));
                aVar.G(jSONObject.optInt(com.smartdigimkt.o1.b.D2, 0));
                aVar.j0(jSONObject.optInt(com.smartdigimkt.o1.b.E2, 604800));
                aVar.a0(jSONObject.optInt(com.smartdigimkt.o1.b.F2, 0));
                aVar.d(jSONObject.optString("adchoice_icon", ""));
                aVar.e(jSONObject.optString("adchoice_link", ""));
                aVar.f(jSONObject.optString("adchoice_size", ""));
                aVar.v(jSONObject.optString("platform_logo", ""));
                aVar.w(jSONObject.optString("platform_name", ""));
                aVar.a(a(jSONObject.optString(com.smartdigimkt.o1.b.N2, "")));
                aVar.k(jSONObject.optInt(com.smartdigimkt.o1.b.P2, 0));
                aVar.y(jSONObject.optInt(com.smartdigimkt.o1.b.R2, 0));
                aVar.J(jSONObject.optInt(com.smartdigimkt.o1.b.j3, 120));
                aVar.K(jSONObject.optInt(com.smartdigimkt.o1.b.h3, 10));
                aVar.c(jSONObject.optString(com.smartdigimkt.o1.b.J3, ""));
                aVar.t(jSONObject.optString(com.smartdigimkt.o1.b.U2, ""));
                aVar.c(jSONObject.optInt(com.smartdigimkt.o1.b.V2, 2));
                aVar.d(jSONObject.optInt(com.smartdigimkt.o1.b.W2, 7200));
                aVar.r(jSONObject.optString(com.smartdigimkt.o1.b.t3));
                aVar.A(jSONObject.optString(com.smartdigimkt.o1.b.B3));
                int iOptInt = jSONObject.optInt(com.smartdigimkt.o1.b.u3, 0);
                if (iOptInt > 2 || iOptInt < 0) {
                    iOptInt = 0;
                }
                aVar.j(iOptInt);
                aVar.d(jSONObject.optBoolean(com.smartdigimkt.o1.b.x3, false));
                JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray(com.smartdigimkt.o1.b.s3);
                if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray6.length(); i7++) {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray6.getJSONObject(i7);
                        Iterator<String> itKeys = jSONObject3.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next) && jSONObject3.getBoolean(next)) {
                                aVar.a(Integer.parseInt(next));
                            }
                        }
                    }
                }
                try {
                    int iOptInt2 = jSONObject.optInt("lqcnt", 30);
                    int iOptInt3 = jSONObject.optInt("lqto", 5);
                    int iOptInt4 = jSONObject.optInt("lqswt", 0);
                    int iOptInt5 = jSONObject.optInt("lqtype", 0);
                    aVar.E(iOptInt3);
                    aVar.B(iOptInt2);
                    aVar.D(iOptInt4);
                    aVar.F(iOptInt5);
                    int i8 = Integer.parseInt(com.smartdigimkt.r4.a.b(jSONObject.optString("lqpt")));
                    if (i8 > 0 && i8 < 65535) {
                        aVar.C(i8);
                    }
                } catch (Exception unused) {
                }
                aVar.u0(jSONObject.optInt(com.smartdigimkt.o1.b.C3, 0));
                try {
                    int iOptInt6 = jSONObject.optInt("l", 3);
                    boolean z2 = jSONObject.optInt("k", 0) == 1;
                    if (jSONObject.optInt("m", 1) != 1) {
                        z = false;
                    }
                    aVar.b0(iOptInt6);
                    aVar.e(z2);
                    aVar.b(z);
                } catch (Exception e2) {
                    e2.getMessage();
                }
                aVar.r(jSONObject.optInt(com.smartdigimkt.o1.b.L3, 0));
                aVar.a(b.a(jSONObject.optJSONObject(com.smartdigimkt.o1.b.M3)));
                try {
                    int iOptInt7 = jSONObject.optInt(com.smartdigimkt.o1.b.R3, com.smartdigimkt.b0.a.L2);
                    int iOptInt8 = jSONObject.optInt(com.smartdigimkt.o1.b.S3, com.smartdigimkt.b0.a.N2);
                    int iOptInt9 = jSONObject.optInt(com.smartdigimkt.o1.b.T3, com.smartdigimkt.b0.a.O2);
                    int iOptInt10 = jSONObject.optInt(com.smartdigimkt.o1.b.V3, com.smartdigimkt.b0.a.T2);
                    if (iOptInt7 <= 0) {
                        iOptInt7 = com.smartdigimkt.b0.a.L2;
                    }
                    if (iOptInt8 <= 0) {
                        iOptInt8 = com.smartdigimkt.b0.a.N2;
                    }
                    if (iOptInt9 <= 0) {
                        iOptInt9 = com.smartdigimkt.b0.a.O2;
                    }
                    if (iOptInt10 < 0) {
                        iOptInt10 = com.smartdigimkt.b0.a.T2;
                    }
                    aVar.e(iOptInt7);
                    aVar.f(iOptInt8);
                    aVar.h(iOptInt9);
                    aVar.g(iOptInt10);
                    int iOptInt11 = jSONObject.optInt(com.smartdigimkt.o1.b.U3, 0);
                    if (iOptInt11 >= 0) {
                        i = iOptInt11;
                    }
                    aVar.I(i);
                    aVar.H(jSONObject.optInt(com.smartdigimkt.o1.b.W3, 10));
                    return aVar;
                } catch (Exception unused2) {
                    return aVar;
                }
            } catch (Exception e3) {
                e = e3;
                arrayList2 = aVar;
            }
        } catch (Exception e4) {
            e = e4;
        }
        e.printStackTrace();
        return arrayList2;
    }

    public void a(long j) {
        this.o = j;
    }

    public void c(boolean z) {
        this.i = z;
    }

    public int d() {
        return this.k1;
    }

    public void e(String str) {
        this.b1 = str;
    }

    public void f(long j) {
        this.n = j;
    }

    public void g(long j) {
        this.u = j;
    }

    public void h(String str) {
        this.b = str;
    }

    public String i() {
        return this.Z0;
    }

    public void j(int i) {
        this.n1 = i;
    }

    public String k() {
        return this.a1;
    }

    public void l(String str) {
        this.O0 = str;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public int c() {
        return this.j1;
    }

    public void d(int i) {
        this.k1 = i;
    }

    public void e(boolean z) {
        this.O = z;
    }

    public void f(String str) {
        this.a1 = str;
    }

    public void g(boolean z) {
        this.q = z;
    }

    public static String a(Context context, String str) {
        try {
            a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
            if (aVarC != null && aVarC.Y() != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = aVarC.Y().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = aVarC.Y().get(key);
                        if (TextUtils.isEmpty(str2)) {
                            return "";
                        }
                        return str2.replace("{gaid}", com.smartdigimkt.n8.c.y());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public void c(int i) {
        this.j1 = i;
    }

    public void d(boolean z) {
        this.o1 = z;
    }

    public static boolean a() {
        try {
            a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
            if (aVarC != null) {
                return aVarC.n1();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public void a(Map<String, C0816a> map) {
        this.e1 = map;
    }

    public static Map<String, C0816a> a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C0816a c0816a = new C0816a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    c0816a.a(jSONObjectOptJSONObject);
                }
                map.put(next, c0816a);
            }
            return map;
        } catch (JSONException e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
            return null;
        } catch (Exception e2) {
            if (com.smartdigimkt.b.b.a) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public void a(b bVar) {
        this.g1 = bVar;
    }

    public void b(long j) {
        this.j = j;
    }

    public void b(Map<String, String> map) {
        this.h = map;
    }

    public void b(boolean z) {
        this.Q = z;
    }
}
