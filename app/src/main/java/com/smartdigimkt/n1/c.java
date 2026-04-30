package com.smartdigimkt.n1;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c {
    public static final int N = 1;
    public static final int O = 2;
    public static final int P = 3;
    public static final int Q = 3;
    private int B;
    private int C;
    private int D;
    private int J;
    private int L;
    private int M;
    private int a;
    private int b;
    private int c;
    private String e;
    private String f;
    private List<Integer> g;
    private long h;
    private int j;
    private List<Integer> k;
    private int l;
    private int m;
    private int n;
    private int o;
    private String p;
    private int q;
    private int t;
    private int u;
    private long v;
    private String w;
    private int x;
    private long y;
    private long z;
    private int d = 30;
    private int i = 1;
    private int r = 1;
    private int s = 5000;
    private int A = 60;
    private String E = "";
    private int F = 10;
    private int G = 60;
    private double H = 1.0d;
    private int I = 1;
    private int K = 0;

    public static c p() {
        return new c();
    }

    public void A(int i) {
        this.o = i;
    }

    public void a(double d) {
        this.H = d;
    }

    public void b(long j) {
        this.y = j;
    }

    public int c() {
        return this.C;
    }

    public void d(int i) {
        this.t = i;
    }

    public void e(int i) {
        this.B = i;
    }

    public int f() {
        return this.B;
    }

    public void g(int i) {
        try {
            this.K = i;
        } catch (Exception unused) {
            this.K = 0;
        }
    }

    public double h() {
        return this.H;
    }

    public int i() {
        return this.K;
    }

    public void j(int i) {
        this.D = i;
    }

    public long k() {
        return this.y;
    }

    public void l(int i) {
        this.q = i;
    }

    public void m(int i) {
        this.M = i;
    }

    public int n() {
        return this.D;
    }

    public void o(int i) {
        this.r = i;
    }

    public long q() {
        return this.v;
    }

    public int r() {
        return this.u;
    }

    public int s() {
        return this.q;
    }

    public int t() {
        return this.M;
    }

    public void u(int i) {
        try {
            this.J = i;
        } catch (Exception unused) {
            this.J = 100;
        }
    }

    public void v(int i) {
        this.A = i;
    }

    public void w(int i) {
        this.s = i;
    }

    public void x(int i) {
        this.l = i;
    }

    public void y(int i) {
        this.I = i;
    }

    public String z() {
        return this.w;
    }

    public int A() {
        return this.i;
    }

    public String B() {
        return this.E;
    }

    public int C() {
        return this.b;
    }

    public int D() {
        return this.a;
    }

    public int E() {
        return this.J;
    }

    public int F() {
        return this.A;
    }

    public int G() {
        return this.s;
    }

    public int H() {
        return this.l;
    }

    public int I() {
        return this.I;
    }

    public int J() {
        return this.j;
    }

    public String K() {
        return this.e;
    }

    public int L() {
        return this.o;
    }

    public int M() {
        return this.t;
    }

    public JSONObject N() {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> list = this.g;
            if (list != null && list.size() > 0) {
                int size = this.g.size();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < size; i++) {
                    jSONArray.put(this.g.get(i));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> list2 = this.k;
            if (list2 != null && list2.size() > 0) {
                int size2 = this.k.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < size2; i2++) {
                    jSONArray2.put(this.k.get(i2));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put(com.smartdigimkt.o1.b.J, this.l);
            jSONObject.put("aqn", this.m);
            jSONObject.put("acn", this.n);
            jSONObject.put(com.smartdigimkt.o1.b.R, this.o);
            jSONObject.put("current_time", this.h);
            jSONObject.put("offset", this.i);
            jSONObject.put("dlct", this.v);
            jSONObject.put(com.smartdigimkt.o1.b.X0, this.t);
            jSONObject.put("dlnet", this.u);
            jSONObject.put(com.smartdigimkt.o1.b.L0, this.w);
            jSONObject.put(com.smartdigimkt.o1.b.M0, this.x);
            jSONObject.put(com.smartdigimkt.o1.b.N0, this.y);
            jSONObject.put(com.smartdigimkt.o1.b.O0, this.z);
            jSONObject.put("ready_rate", this.J);
            jSONObject.put("content", this.L);
            jSONObject.put(com.smartdigimkt.o1.b.D1, this.M);
            jSONObject.put(com.smartdigimkt.o1.b.g2, this.q);
            jSONObject.put(com.smartdigimkt.o1.b.e2, this.p);
            jSONObject.put("playclosebtn_tm", this.a);
            jSONObject.put("play_ctdown", this.b);
            jSONObject.put("close_alert", this.c);
            jSONObject.put(com.smartdigimkt.o1.b.e3, this.B);
            jSONObject.put(com.smartdigimkt.o1.b.c3, this.A);
            jSONObject.put(com.smartdigimkt.o1.b.l3, this.D);
            jSONObject.put(com.smartdigimkt.o1.b.n3, this.C);
            jSONObject.put("tmorl", this.I);
            jSONObject.put("unitId", this.e);
            jSONObject.put("placementid", this.E);
            jSONObject.put("ltafemty", this.F);
            jSONObject.put("ltorwc", this.G);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public void a(int i) {
        this.C = i;
    }

    public void b(int i) {
        this.n = i;
    }

    public void c(int i) {
        this.m = i;
    }

    public void d(long j) {
        this.v = j;
    }

    public void e(String str) {
        this.p = str;
    }

    public void f(String str) {
        this.w = str;
    }

    public void h(int i) {
        this.c = i;
    }

    public void i(int i) {
        this.L = i;
    }

    public long j() {
        return this.z;
    }

    public void k(int i) {
        this.u = i;
    }

    public int l() {
        return this.c;
    }

    public int m() {
        return this.L;
    }

    public void n(int i) {
        this.d = i;
    }

    public long o() {
        return this.h;
    }

    public void p(int i) {
        this.F = i;
    }

    public void q(int i) {
        this.G = i;
    }

    public void r(int i) {
        this.i = i;
    }

    public void s(int i) {
        this.b = i;
    }

    public void t(int i) {
        this.a = i;
    }

    public String toString() {
        List<Integer> list = this.g;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.g.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
        }
        return "offset = " + A() + " unitId = " + this.e + " fbPlacementId = " + this.f + str;
    }

    public int v() {
        return this.r;
    }

    public int w() {
        return this.F;
    }

    public int x() {
        return this.G;
    }

    public String y() {
        return this.p;
    }

    public void z(int i) {
        this.j = i;
    }

    public void a(long j) {
        this.z = j;
    }

    public List<Integer> b() {
        return this.k;
    }

    public void c(List<Integer> list) {
        this.g = list;
    }

    public int d() {
        return this.n;
    }

    public int e() {
        return this.m;
    }

    public void f(int i) {
        this.x = i;
    }

    public int g() {
        return this.x;
    }

    public void h(String str) {
        this.e = str;
    }

    public int u() {
        int i = this.d;
        if (i <= 0 || i > 100) {
            this.d = 30;
        }
        return this.d;
    }

    public static c b(String str) {
        c cVar = new c();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            cVar.c(arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(30);
            cVar.d(arrayList2);
            cVar.h(str);
            cVar.r(1);
            cVar.x(1);
            cVar.b(-2);
            cVar.c(-2);
            cVar.A(5);
            cVar.d(com.smartdigimkt.o1.b.P);
            cVar.k(2);
            cVar.d(3);
            return cVar;
        } catch (Exception e) {
            e.printStackTrace();
            return cVar;
        }
    }

    public List<Integer> a() {
        return this.g;
    }

    public void c(long j) {
        this.h = j;
    }

    public void d(List<Integer> list) {
        this.k = list;
    }

    public void g(String str) {
        this.E = str;
    }

    public static c a(String str) {
        c cVar = new c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        cVar.r(1);
        cVar.h(str);
        cVar.c(arrayList);
        cVar.d(arrayList2);
        cVar.x(1);
        cVar.b(-2);
        cVar.c(-2);
        cVar.A(5);
        cVar.d(com.smartdigimkt.o1.b.P);
        cVar.k(2);
        cVar.d(1);
        cVar.u(100);
        cVar.g(0);
        cVar.i(1);
        cVar.m(0);
        cVar.v(60);
        cVar.p(10);
        cVar.q(60);
        return cVar;
    }

    public static c c(String str) {
        c cVarP = p();
        cVarP.d(0);
        return cVarP;
    }

    public static c d(String str) {
        c cVar = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            c cVar2 = new c();
            try {
                JSONObject jSONObject = new JSONObject(str);
                cVar2.h(jSONObject.optString("unitId"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adSourceList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                    }
                    cVar2.c(arrayList);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i2)));
                    }
                    cVar2.d(arrayList2);
                }
                cVar2.x(jSONObject.optInt(com.smartdigimkt.o1.b.J));
                cVar2.c(jSONObject.optInt("aqn"));
                cVar2.b(jSONObject.optInt("acn"));
                cVar2.A(jSONObject.optInt(com.smartdigimkt.o1.b.R));
                int i3 = 1;
                cVar2.o(jSONObject.optInt(com.smartdigimkt.o1.b.S, 1));
                cVar2.w(jSONObject.optInt(com.smartdigimkt.o1.b.T, 5000));
                cVar2.c(jSONObject.optLong("current_time"));
                cVar2.r(jSONObject.optInt("offset"));
                cVar2.d(jSONObject.optLong("dlct", com.smartdigimkt.o1.b.P));
                cVar2.d(jSONObject.optInt(com.smartdigimkt.o1.b.X0, 0));
                cVar2.k(jSONObject.optInt("dlnet", 2));
                cVar2.f(jSONObject.optString(com.smartdigimkt.o1.b.L0));
                cVar2.f(jSONObject.optInt(com.smartdigimkt.o1.b.M0));
                cVar2.b(jSONObject.optLong(com.smartdigimkt.o1.b.N0, 86400L));
                cVar2.a(jSONObject.optLong(com.smartdigimkt.o1.b.O0, 300L));
                cVar2.u(jSONObject.optInt("ready_rate", 100));
                cVar2.g(jSONObject.optInt("cd_rate", 0));
                cVar2.i(jSONObject.optInt("content", 1));
                cVar2.m(jSONObject.optInt(com.smartdigimkt.o1.b.D1, 0));
                cVar2.l(jSONObject.optInt(com.smartdigimkt.o1.b.g2, 1));
                cVar2.e(jSONObject.optString(com.smartdigimkt.o1.b.e2, ""));
                cVar2.t(jSONObject.optInt("playclosebtn_tm", -1));
                cVar2.s(jSONObject.optInt("play_ctdown", 0));
                cVar2.h(jSONObject.optInt("close_alert", 0));
                cVar2.n(jSONObject.optInt(com.smartdigimkt.o1.b.s2, 30));
                cVar2.v(jSONObject.optInt(com.smartdigimkt.o1.b.c3, 60));
                cVar2.e(jSONObject.optInt(com.smartdigimkt.o1.b.e3, 0));
                int iOptInt = jSONObject.optInt("tmorl", 1);
                if (iOptInt <= 2 && iOptInt > 0) {
                    i3 = iOptInt;
                }
                cVar2.y(i3);
                cVar2.g(jSONObject.optString("placementid", ""));
                cVar2.p(jSONObject.optInt("ltafemty", 10));
                cVar2.q(jSONObject.optInt("ltorwc", 60));
                return cVar2;
            } catch (Exception e) {
                e = e;
                cVar = cVar2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        return cVar;
    }

    public Queue<Integer> b(List<Integer> list) {
        LinkedList linkedList = new LinkedList();
        try {
            List<Integer> list2 = this.g;
            if (list2 != null && list2.size() > 0) {
                for (Integer num : list) {
                    if (num != null) {
                        linkedList.add(Integer.valueOf(num.intValue() * 1000));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linkedList;
    }

    public Queue<Integer> a(List<Integer> list) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (Integer num : list) {
                        if (num != null) {
                            linkedList.add(num);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }
}
