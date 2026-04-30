package com.smartdigimkt.f3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class d {
    public static final int Z = 2;
    public static final int a0 = 4;
    public static final int b0 = 5;
    public static final int c0 = 6;
    public static final int d0 = 7;
    public static final int e0 = -2;
    public static final int f0 = 1;
    public static final int g0 = 0;
    public static final int h0 = 1;
    public static final int i0 = 2;
    public static final int j0 = 0;
    public static final int k0 = -1;
    public static final int l0 = 5;
    public static final int m0 = 0;
    public static final int n0 = 2;
    public static final int o0 = 2;
    public static final int p0 = -1;
    public static final int q0 = -2;
    public static final int r0 = -3;
    public static final int s0 = 1;
    public static final int t0 = -1;
    private static com.smartdigimkt.v.c u0 = null;
    public static final int v0 = 1;
    public static final int w0 = 2;
    public static String x0;
    private int K;
    private int M;
    private JSONArray X;
    private JSONObject Y;
    private String a;
    private String b;
    private List<com.smartdigimkt.d3.b> c;
    private long d;
    private ArrayList<Integer> x;
    private int e = -1;
    private int f = 0;
    private int g = 0;
    private int h = 1;
    private int i = 1;
    private int j = 1;
    private int k = 1;
    private double l = 1.0d;
    private int m = 2;
    private int n = 5;
    private int o = 1;
    private int p = 3;
    private int q = 80;
    private int r = 100;
    private int s = 0;
    private double t = 1.0d;
    private int u = -1;
    private int v = 2;
    private double w = 1.0d;
    private int y = 3;
    private int z = 1;
    private int A = 0;
    private int B = 100;
    private int C = 60;
    private String D = "";
    private int E = 0;
    private int F = 70;
    private int G = 0;
    private int H = -1;
    private int I = -1;
    private int J = -1;
    private int L = 20;
    private int N = 0;
    private int O = 1;
    private String P = "";
    private int Q = 1;
    private String R = "";
    private int S = 1;
    private String T = "Virtual Item";
    private int U = 0;
    private int V = 1;
    private int W = 60;

    public void A(int i) {
        this.L = i;
    }

    public int B() {
        return this.B;
    }

    public int C() {
        return this.C;
    }

    public void D(int i) {
        this.E = i;
    }

    public String E() {
        return this.T;
    }

    public void F(int i) {
        this.z = i;
    }

    public int G() {
        return this.f;
    }

    public int H() {
        return this.e;
    }

    public int I() {
        return this.L;
    }

    public int J() {
        return this.r;
    }

    public void K(int i) {
        this.J = i;
    }

    public void L(int i) {
        this.I = i;
    }

    public int M() {
        return this.E;
    }

    public Queue<Integer> O() {
        LinkedList linkedList;
        Exception e;
        try {
            List<com.smartdigimkt.d3.b> list = this.c;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    linkedList.add(Integer.valueOf(this.c.get(i).c()));
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return linkedList;
        } catch (Exception e3) {
            linkedList = null;
            e = e3;
        }
        e.printStackTrace();
        return linkedList;
    }

    public String a() {
        return this.D;
    }

    public void b(String str) {
        this.D = str;
    }

    public void c(int i) {
        this.j = i;
    }

    public void d(int i) {
        if (i <= 0) {
            this.Q = 1;
        } else {
            this.Q = i;
        }
    }

    public void e(int i) {
        this.N = i;
    }

    public int f() {
        return this.N;
    }

    public int g() {
        return this.i;
    }

    public void h(int i) {
        this.O = i;
    }

    public ArrayList<Integer> i() {
        return this.x;
    }

    public int j() {
        return this.O;
    }

    public void k(int i) {
        this.s = i;
    }

    public void l(int i) {
        this.g = i;
    }

    public void m(int i) {
        this.K = i;
    }

    public void n(int i) {
        this.S = i;
    }

    public void o(int i) {
        this.G = i;
    }

    public int p() {
        return this.g;
    }

    public int q() {
        return this.K;
    }

    public int r() {
        return this.S;
    }

    public void s(int i) {
        this.A = i;
    }

    public int t() {
        return this.G;
    }

    public int u() {
        return this.o;
    }

    public void v(int i) {
        this.B = i;
    }

    public void w(int i) {
        this.C = i;
    }

    public int x() {
        return this.A;
    }

    public void y(int i) {
        this.f = i;
    }

    public void z(int i) {
        this.e = i;
    }

    public int A() {
        return this.W;
    }

    public void B(int i) {
        this.r = i;
    }

    public void C(int i) {
        this.u = i;
    }

    public int D() {
        return this.n;
    }

    public void E(int i) {
        this.m = i;
    }

    public String F() {
        return this.b;
    }

    public void G(int i) {
        this.q = i;
    }

    public void H(int i) {
        this.p = i;
    }

    public void I(int i) {
        this.k = i;
    }

    public void J(int i) {
        this.V = i;
    }

    public Queue<Integer> K() {
        LinkedList linkedList;
        Exception e;
        try {
            List<com.smartdigimkt.d3.b> list = this.c;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    linkedList.add(Integer.valueOf(this.c.get(i).a()));
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return linkedList;
        } catch (Exception e3) {
            linkedList = null;
            e = e3;
        }
        if (com.smartdigimkt.b.b.a) {
            e.printStackTrace();
        }
        return linkedList;
    }

    public JSONObject L() {
        return this.Y;
    }

    public void M(int i) {
        this.H = i;
    }

    public int N() {
        return this.m;
    }

    public int P() {
        return this.z;
    }

    public int Q() {
        return this.q;
    }

    public int R() {
        return this.p;
    }

    public String S() {
        return this.a;
    }

    public JSONArray T() {
        return this.X;
    }

    public int U() {
        return this.k;
    }

    public double V() {
        return this.t;
    }

    public int W() {
        return this.V;
    }

    public int X() {
        return this.J;
    }

    public int Y() {
        return this.I;
    }

    public int Z() {
        return this.H;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.x = arrayList;
    }

    public String a0() {
        return this.P;
    }

    public int b() {
        return this.j;
    }

    public JSONObject b0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.a);
            jSONObject.put(b.g, this.h);
            List<com.smartdigimkt.d3.b> list = this.c;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.smartdigimkt.d3.b bVar : this.c) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", bVar.a());
                    jSONObject2.put("timeout", bVar.c());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.i);
            jSONObject.put("acn", this.j);
            jSONObject.put("vcn", this.k);
            jSONObject.put("cbp", this.l);
            jSONObject.put("ttc_type", this.m);
            jSONObject.put("offset", this.n);
            jSONObject.put("dlnet", this.o);
            jSONObject.put(b.J, this.p);
            jSONObject.put(b.K, this.q);
            jSONObject.put("ready_rate", this.r);
            jSONObject.put("endscreen_type", this.M);
            jSONObject.put(b.O, this.G);
            jSONObject.put(b.P, this.H);
            jSONObject.put(b.Q, this.I);
            jSONObject.put(b.R, this.J);
            jSONObject.put("orientation", this.E);
            jSONObject.put(b.S, this.K);
            jSONObject.put("playclosebtn_tm", this.e);
            jSONObject.put("play_ctdown", this.f);
            jSONObject.put("close_alert", this.g);
            jSONObject.put(b.c0, this.u);
            jSONObject.put(b.a0, this.t);
            jSONObject.put(b.r0, this.v);
            jSONObject.put(b.s0, this.w);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.x;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.x.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put(b.o0, jSONArray2);
            }
            jSONObject.put(b.p0, this.y);
            jSONObject.put("tmorl", this.z);
            jSONObject.put(b.x0, this.A);
            jSONObject.put("placementid", this.b);
            jSONObject.put("ltafemty", this.B);
            jSONObject.put("ltorwc", this.C);
            jSONObject.put("amount_max", this.N);
            jSONObject.put("callback_rule", this.O);
            jSONObject.put("virtual_currency", this.P);
            jSONObject.put("amount", this.Q);
            jSONObject.put("icon", this.R);
            jSONObject.put("currency_id", this.S);
            jSONObject.put("name", this.T);
            jSONObject.put("isDefault", this.U);
            jSONObject.put(b.N0, this.V);
            jSONObject.put(b.O0, this.W);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public List<com.smartdigimkt.d3.b> c() {
        return this.c;
    }

    public int e() {
        return this.Q;
    }

    public void f(int i) {
        this.i = i;
    }

    public void g(String str) {
        this.a = str;
    }

    public void h(String str) {
        this.P = str;
    }

    public void i(int i) {
        this.h = i;
    }

    public void j(int i) {
        this.v = i;
    }

    public int k() {
        return this.h;
    }

    public double l() {
        return this.l;
    }

    public double m() {
        return this.w;
    }

    public int n() {
        return this.v;
    }

    public int o() {
        return this.s;
    }

    public void p(int i) {
        this.o = i;
    }

    public void q(int i) {
        this.M = i;
    }

    public void r(int i) {
        this.F = i;
    }

    public long s() {
        return this.d;
    }

    public void t(int i) {
        this.U = i;
    }

    public void u(int i) {
        this.W = i;
    }

    public int v() {
        return this.M;
    }

    public int w() {
        return this.F;
    }

    public void x(int i) {
        this.n = i;
    }

    public String y() {
        return this.R;
    }

    public int z() {
        return this.U;
    }

    public void a(double d) {
        this.l = d;
    }

    public int b(int i) {
        int i2 = this.u;
        if (i2 == -1) {
            if (i == 94) {
                return 2;
            }
            if (i == 287) {
                return 3;
            }
        }
        return i2;
    }

    public void c(double d) {
        this.t = d;
    }

    public void d(String str) {
        this.R = str;
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.T = this.P;
        } else {
            this.T = str;
        }
    }

    public void f(String str) {
        this.b = str;
    }

    public void g(int i) {
        this.y = i;
    }

    public int h() {
        return this.y;
    }

    public void a(long j) {
        this.d = j;
    }

    public void b(double d) {
        this.w = d;
    }

    public void c(String str) {
        x0 = str;
    }

    public String d() {
        return x0;
    }

    public void a(List<com.smartdigimkt.d3.b> list) {
        this.c = list;
    }

    public void b(JSONObject jSONObject) {
        this.Y = jSONObject;
    }

    public boolean a(int i) {
        ArrayList<Integer> arrayList = this.x;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.x.contains(Integer.valueOf(i));
    }

    public static d a(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (u0 == null) {
            u0 = com.smartdigimkt.v.c.a(com.smartdigimkt.m6.b.p().k());
        }
        d dVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("unitId");
                    if (!TextUtils.isEmpty(strOptString)) {
                        d dVar2 = new d();
                        try {
                            List<com.smartdigimkt.d3.b> listA = com.smartdigimkt.d3.b.a(jSONObjectOptJSONObject.optJSONArray("adSourceList"));
                            dVar2.g(strOptString);
                            dVar2.a(listA);
                            dVar2.i(jSONObjectOptJSONObject.optInt(b.g));
                            int iOptInt = jSONObjectOptJSONObject.optInt("aqn", 1);
                            if (iOptInt <= 0) {
                                iOptInt = 1;
                            }
                            dVar2.f(iOptInt);
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("acn", 1);
                            if (iOptInt2 < 0) {
                                iOptInt2 = 1;
                            }
                            dVar2.c(iOptInt2);
                            dVar2.I(jSONObjectOptJSONObject.optInt("vcn", 5));
                            dVar2.a(jSONObjectOptJSONObject.optDouble("cbp", 1.0d));
                            dVar2.E(jSONObjectOptJSONObject.optInt("ttc_type", 2));
                            dVar2.x(jSONObjectOptJSONObject.optInt("offset", 5));
                            dVar2.p(jSONObjectOptJSONObject.optInt("dlnet", 1));
                            dVar2.q(jSONObjectOptJSONObject.optInt("endscreen_type", 2));
                            dVar2.H(jSONObjectOptJSONObject.optInt(b.J, 3));
                            dVar2.G(jSONObjectOptJSONObject.optInt(b.K, 80));
                            dVar2.B(jSONObjectOptJSONObject.optInt("ready_rate", 100));
                            dVar2.k(jSONObjectOptJSONObject.optInt("cd_rate", 0));
                            dVar2.a(jSONObject.optLong("current_time"));
                            dVar2.D(jSONObjectOptJSONObject.optInt("orientation", 0));
                            dVar2.o(jSONObjectOptJSONObject.optInt(b.O, 0));
                            dVar2.M(jSONObjectOptJSONObject.optInt(b.P, -1));
                            dVar2.L(jSONObjectOptJSONObject.optInt(b.Q, 2));
                            dVar2.K(jSONObjectOptJSONObject.optInt(b.R, -1));
                            dVar2.m(jSONObjectOptJSONObject.optInt(b.S, 1));
                            dVar2.z(jSONObjectOptJSONObject.optInt("playclosebtn_tm", -1));
                            dVar2.y(jSONObjectOptJSONObject.optInt("play_ctdown", 0));
                            dVar2.l(jSONObjectOptJSONObject.optInt("close_alert", 0));
                            dVar2.A(jSONObjectOptJSONObject.optInt(b.I, 20));
                            dVar2.r(jSONObjectOptJSONObject.optInt(b.C0, 70));
                            dVar2.C(jSONObjectOptJSONObject.optInt(b.c0, -1));
                            dVar2.c(jSONObjectOptJSONObject.optDouble(b.a0, 1.0d));
                            dVar2.j(jSONObjectOptJSONObject.optInt(b.r0, 2));
                            dVar2.b(jSONObjectOptJSONObject.optDouble(b.s0, 1.0d));
                            dVar2.c(jSONObjectOptJSONObject.optString("atzu"));
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(b.o0);
                            ArrayList<Integer> arrayList = new ArrayList<>();
                            try {
                                if (jSONArrayOptJSONArray2 != null) {
                                    for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i)));
                                    }
                                } else {
                                    arrayList.add(4);
                                    arrayList.add(6);
                                }
                                dVar2.a(arrayList);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            int iOptInt3 = jSONObjectOptJSONObject.optInt(b.p0, 0);
                            dVar2.g(iOptInt3 > 0 ? iOptInt3 : 3);
                            int iOptInt4 = jSONObjectOptJSONObject.optInt("tmorl", 1);
                            if (iOptInt4 > 2 || iOptInt4 <= 0) {
                                iOptInt4 = 1;
                            }
                            dVar2.F(iOptInt4);
                            if (dVar2.l() == 1.0d) {
                                dVar2.s(0);
                            } else {
                                dVar2.s(new Random().nextDouble() > dVar2.l() ? 1 : 0);
                            }
                            dVar2.f(jSONObjectOptJSONObject.optString("placementid"));
                            dVar2.v(jSONObjectOptJSONObject.optInt("ltafemty", 10));
                            dVar2.w(jSONObjectOptJSONObject.optInt("ltorwc", 60));
                            dVar2.b(jSONObjectOptJSONObject.optString(com.smartdigimkt.o1.b.J3));
                            dVar2.e(jSONObjectOptJSONObject.optInt("amount_max", 0));
                            dVar2.h(jSONObjectOptJSONObject.optInt("callback_rule", 1));
                            dVar2.h(jSONObjectOptJSONObject.optString("virtual_currency", ""));
                            dVar2.d(jSONObjectOptJSONObject.optInt("amount", 1));
                            dVar2.d(jSONObjectOptJSONObject.optString("icon", ""));
                            dVar2.n(jSONObjectOptJSONObject.optInt("currency_id", 1));
                            dVar2.e(jSONObjectOptJSONObject.optString("name", "Virtual Item"));
                            dVar2.J(jSONObjectOptJSONObject.optInt(b.N0, 1));
                            dVar2.u(jSONObjectOptJSONObject.optInt(b.O0, 60));
                            return dVar2;
                        } catch (Exception e2) {
                            e = e2;
                            dVar = dVar2;
                            e.printStackTrace();
                            return dVar;
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return dVar;
    }

    public static d a(JSONObject jSONObject) {
        d dVar = null;
        if (jSONObject != null) {
            try {
                d dVar2 = new d();
                try {
                    dVar2.a(com.smartdigimkt.d3.b.a(jSONObject.optJSONArray("adSourceList")));
                    dVar2.i(jSONObject.optInt(b.g));
                    int iOptInt = jSONObject.optInt("aqn", 1);
                    if (iOptInt <= 0) {
                        iOptInt = 1;
                    }
                    dVar2.f(iOptInt);
                    int iOptInt2 = jSONObject.optInt("acn", 1);
                    if (iOptInt2 < 0) {
                        iOptInt2 = 1;
                    }
                    dVar2.c(iOptInt2);
                    dVar2.I(jSONObject.optInt("vcn", 5));
                    dVar2.a(jSONObject.optDouble("cbp", 1.0d));
                    dVar2.E(jSONObject.optInt("ttc_type", 2));
                    dVar2.x(jSONObject.optInt("offset", 5));
                    dVar2.p(jSONObject.optInt("dlnet", 1));
                    dVar2.q(jSONObject.optInt("endscreen_type", 2));
                    dVar2.H(jSONObject.optInt(b.J, 3));
                    dVar2.G(jSONObject.optInt(b.K, 80));
                    dVar2.B(jSONObject.optInt("ready_rate", 100));
                    dVar2.a(jSONObject.optLong("current_time"));
                    dVar2.D(jSONObject.optInt("orientation", 0));
                    dVar2.o(jSONObject.optInt(b.O, 0));
                    dVar2.M(jSONObject.optInt(b.P, -1));
                    dVar2.L(jSONObject.optInt(b.Q, 2));
                    dVar2.K(jSONObject.optInt(b.R, -1));
                    dVar2.m(jSONObject.optInt(b.S, 1));
                    dVar2.z(jSONObject.optInt("playclosebtn_tm", -1));
                    dVar2.y(jSONObject.optInt("play_ctdown", 0));
                    dVar2.l(jSONObject.optInt("close_alert", 0));
                    dVar2.A(jSONObject.optInt(b.I, 20));
                    dVar2.C(jSONObject.optInt(b.c0, -1));
                    dVar2.c(jSONObject.optDouble(b.a0, 1.0d));
                    dVar2.j(jSONObject.optInt(b.r0, 2));
                    dVar2.b(jSONObject.optDouble(b.s0, 1.0d));
                    dVar2.r(jSONObject.optInt(b.C0, 70));
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(b.o0);
                    ArrayList<Integer> arrayList = new ArrayList<>();
                    try {
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i)));
                            }
                        } else {
                            arrayList.add(4);
                            arrayList.add(6);
                        }
                        dVar2.a(arrayList);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    dVar2.g(jSONObject.optInt(b.p0, 3));
                    int iOptInt3 = jSONObject.optInt("tmorl", 1);
                    if (iOptInt3 > 2 || iOptInt3 <= 0) {
                        iOptInt3 = 1;
                    }
                    dVar2.F(iOptInt3);
                    if (dVar2.l() == 1.0d) {
                        dVar2.s(0);
                    } else {
                        dVar2.s(new Random().nextDouble() > dVar2.l() ? 1 : 0);
                    }
                    dVar2.f(jSONObject.optString("placementid"));
                    dVar2.v(jSONObject.optInt("ltafemty", 10));
                    dVar2.w(jSONObject.optInt("ltorwc", 60));
                    dVar2.b(jSONObject.optString(com.smartdigimkt.o1.b.J3));
                    dVar2.e(jSONObject.optInt("amount_max", 0));
                    dVar2.h(jSONObject.optInt("callback_rule", 1));
                    dVar2.h(jSONObject.optString("virtual_currency", ""));
                    dVar2.d(jSONObject.optInt("amount", 1));
                    dVar2.d(jSONObject.optString("icon", ""));
                    dVar2.n(jSONObject.optInt("currency_id", 1));
                    dVar2.e(jSONObject.optString("name", "Virtual Item"));
                    dVar2.J(jSONObject.optInt(b.N0, 1));
                    dVar2.u(jSONObject.optInt(b.O0, 60));
                    return dVar2;
                } catch (Exception e2) {
                    e = e2;
                    dVar = dVar2;
                    e.printStackTrace();
                    return dVar;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return dVar;
    }

    public void a(JSONArray jSONArray) {
        this.X = jSONArray;
    }
}
