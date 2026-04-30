package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.tools.j0;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c {
    private static g W;
    public static String X;
    private int E;
    private int G;
    private JSONArray U;
    private JSONObject V;
    private String a;
    private String b;
    private List<com.mbridge.msdk.videocommon.entity.b> c;
    private long d;
    private ArrayList<Integer> t;
    private int e = -1;
    private int f = 0;
    private int g = 0;
    private int h = 1;
    private int i = 1;
    private int j = 1;
    private int k = 1;
    private int l = 5;
    private int m = 1;
    private int n = 3;
    private int o = 80;
    private int p = 100;
    private int q = 0;
    private double r = 1.0d;
    private int s = -1;
    private int u = 3;
    private int v = 1;
    private int w = 100;
    private int x = 60;
    private int y = 0;
    private int z = 70;
    private int A = 0;
    private int B = -1;
    private int C = -1;
    private int D = -1;
    private int F = 20;
    private int H = 0;
    private int I = 1;
    private String J = "";
    private int K = 1;
    private String L = "";
    private int M = 1;
    private String N = "Virtual Item";
    private String O = "";
    private String P = "";
    private int Q = 0;
    private int R = 1;
    private int S = 60;
    private String T = "";

    public void A(int i) {
        this.y = i;
    }

    public void B(int i) {
        this.v = i;
    }

    public void C(int i) {
        this.o = i;
    }

    public int D() {
        return this.D;
    }

    public int E() {
        return this.C;
    }

    public int F() {
        return this.B;
    }

    public void G(int i) {
        this.D = i;
    }

    public void H(int i) {
        this.C = i;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.t = arrayList;
    }

    public void b(String str) {
        this.O = str;
        com.mbridge.msdk.foundation.controller.a.r.put(this.a, str);
    }

    public void c(int i) {
        if (i <= 0) {
            this.K = 1;
        } else {
            this.K = i;
        }
    }

    public void d(int i) {
        this.H = i;
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.N = this.J;
        } else {
            this.N = str;
        }
    }

    public void f(String str) {
        this.b = str;
    }

    public void g(String str) {
        this.P = str;
    }

    public int h() {
        return this.g;
    }

    public void i(String str) {
        this.J = str;
    }

    public void j(int i) {
        this.g = i;
    }

    public int k() {
        return this.A;
    }

    public void l(int i) {
        this.M = i;
    }

    public void m(int i) {
        this.A = i;
    }

    public void n(int i) {
        this.m = i;
    }

    public void o(int i) {
        this.G = i;
    }

    public int p() {
        return this.w;
    }

    public int q() {
        return this.x;
    }

    public int r() {
        return this.l;
    }

    public void s(int i) {
        this.w = i;
    }

    public void t(int i) {
        this.x = i;
    }

    public int u() {
        return this.e;
    }

    public void v(int i) {
        this.f = i;
    }

    public void w(int i) {
        this.e = i;
    }

    public String x() {
        return this.P;
    }

    public int y() {
        return this.y;
    }

    public void z(int i) {
        this.s = i;
    }

    public int A() {
        return this.v;
    }

    public JSONArray B() {
        return this.U;
    }

    public int C() {
        return this.R;
    }

    public void D(int i) {
        this.n = i;
    }

    public void E(int i) {
        this.k = i;
    }

    public void F(int i) {
        this.R = i;
    }

    public String G() {
        return this.T;
    }

    public JSONObject H() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.a);
            jSONObject.put(com.smartdigimkt.f3.b.g, this.h);
            List<com.mbridge.msdk.videocommon.entity.b> list = this.c;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.mbridge.msdk.videocommon.entity.b bVar : this.c) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", bVar.a());
                    jSONObject2.put("timeout", bVar.b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.i);
            jSONObject.put("acn", this.j);
            jSONObject.put("vcn", this.k);
            jSONObject.put("offset", this.l);
            jSONObject.put("dlnet", this.m);
            jSONObject.put(com.smartdigimkt.f3.b.J, this.n);
            jSONObject.put(com.smartdigimkt.f3.b.K, this.o);
            jSONObject.put("ready_rate", this.p);
            jSONObject.put("endscreen_type", this.G);
            jSONObject.put(com.smartdigimkt.f3.b.O, this.A);
            jSONObject.put(com.smartdigimkt.f3.b.P, this.B);
            jSONObject.put(com.smartdigimkt.f3.b.Q, this.C);
            jSONObject.put(com.smartdigimkt.f3.b.R, this.D);
            jSONObject.put("orientation", this.y);
            jSONObject.put(com.smartdigimkt.f3.b.S, this.E);
            jSONObject.put("playclosebtn_tm", this.e);
            jSONObject.put("play_ctdown", this.f);
            jSONObject.put("close_alert", this.g);
            jSONObject.put(com.smartdigimkt.f3.b.c0, this.s);
            jSONObject.put(com.smartdigimkt.f3.b.a0, this.r);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.t;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.t.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put(com.smartdigimkt.f3.b.o0, jSONArray2);
            }
            jSONObject.put(com.smartdigimkt.f3.b.p0, this.u);
            jSONObject.put("tmorl", this.v);
            jSONObject.put("placementid", this.b);
            jSONObject.put("ltafemty", this.w);
            jSONObject.put("ltorwc", this.x);
            jSONObject.put("amount_max", this.H);
            jSONObject.put("callback_rule", this.I);
            jSONObject.put("virtual_currency", this.J);
            jSONObject.put("amount", this.K);
            jSONObject.put("icon", this.L);
            jSONObject.put("currency_id", this.M);
            jSONObject.put("name", this.N);
            jSONObject.put("isDefault", this.Q);
            jSONObject.put(com.smartdigimkt.f3.b.N0, this.R);
            jSONObject.put(com.smartdigimkt.f3.b.O0, this.S);
            jSONObject.put("vtag", this.T);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public void I(int i) {
        this.B = i;
    }

    public String a() {
        return this.O;
    }

    public int d() {
        return this.K;
    }

    public int f() {
        return this.u;
    }

    public void g(int i) {
        this.I = i;
    }

    public void h(int i) {
        this.h = i;
    }

    public int i() {
        return this.E;
    }

    public void j(String str) {
        this.T = str;
    }

    public void k(int i) {
        this.E = i;
    }

    public int l() {
        return this.m;
    }

    public int m() {
        return this.G;
    }

    public int n() {
        return this.z;
    }

    public int o() {
        return this.S;
    }

    public void p(int i) {
        this.z = i;
    }

    public void q(int i) {
        this.Q = i;
    }

    public void r(int i) {
        this.S = i;
    }

    public String s() {
        return this.N;
    }

    public String t() {
        return this.b;
    }

    public void u(int i) {
        this.l = i;
    }

    public int v() {
        return this.F;
    }

    public int w() {
        return this.p;
    }

    public void x(int i) {
        this.F = i;
    }

    public void y(int i) {
        this.p = i;
    }

    public Queue<Integer> z() {
        LinkedList linkedList;
        Exception e;
        try {
            List<com.mbridge.msdk.videocommon.entity.b> list = this.c;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    linkedList.add(Integer.valueOf(this.c.get(i).b()));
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

    public void a(long j) {
        this.d = j;
    }

    public int b() {
        return this.j;
    }

    public String c() {
        return X;
    }

    public void d(String str) {
        this.L = str;
    }

    public void f(int i) {
        this.u = i;
    }

    public int g() {
        return this.q;
    }

    public void h(String str) {
        this.a = str;
    }

    public void i(int i) {
        this.q = i;
    }

    public long j() {
        return this.d;
    }

    public void a(List<com.mbridge.msdk.videocommon.entity.b> list) {
        this.c = list;
    }

    public void b(int i) {
        this.j = i;
    }

    public void c(String str) {
        X = str;
    }

    public int e() {
        return this.i;
    }

    public void a(double d) {
        this.r = d;
    }

    public void b(JSONObject jSONObject) {
        this.V = jSONObject;
    }

    public void e(int i) {
        this.i = i;
    }

    public boolean a(int i) {
        ArrayList<Integer> arrayList = this.t;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.t.contains(Integer.valueOf(i));
    }

    public static c a(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (W == null) {
            W = g.a(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        c cVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
                String strOptString = jSONObjectJsonObjectInit.optString("vtag", "");
                String strOptString2 = jSONObjectJsonObjectInit.optString("rid", "");
                JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("unitSetting");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("unitId");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        c cVar2 = new c();
                        try {
                            cVar2.j(strOptString);
                            cVar2.g(strOptString2);
                            List<com.mbridge.msdk.videocommon.entity.b> listA = com.mbridge.msdk.videocommon.entity.b.a(jSONObjectOptJSONObject.optJSONArray("adSourceList"));
                            cVar2.h(strOptString3);
                            cVar2.a(listA);
                            cVar2.h(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.g));
                            int iOptInt = jSONObjectOptJSONObject.optInt("aqn", 1);
                            if (iOptInt <= 0) {
                                iOptInt = 1;
                            }
                            cVar2.e(iOptInt);
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("acn", 1);
                            if (iOptInt2 < 0) {
                                iOptInt2 = 1;
                            }
                            cVar2.b(iOptInt2);
                            cVar2.E(jSONObjectOptJSONObject.optInt("vcn", 5));
                            cVar2.u(jSONObjectOptJSONObject.optInt("offset", 5));
                            cVar2.n(jSONObjectOptJSONObject.optInt("dlnet", 1));
                            cVar2.o(jSONObjectOptJSONObject.optInt("endscreen_type", 2));
                            cVar2.D(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.J, 3));
                            cVar2.C(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.K, 80));
                            cVar2.y(jSONObjectOptJSONObject.optInt("ready_rate", 100));
                            cVar2.i(jSONObjectOptJSONObject.optInt("cd_rate", 0));
                            cVar2.a(jSONObjectJsonObjectInit.optLong("current_time"));
                            cVar2.A(jSONObjectOptJSONObject.optInt("orientation", 0));
                            cVar2.m(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.O, 0));
                            cVar2.I(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.P, -1));
                            cVar2.H(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.Q, 2));
                            cVar2.G(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.R, -1));
                            cVar2.k(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.S, 1));
                            cVar2.w(jSONObjectOptJSONObject.optInt("playclosebtn_tm", -1));
                            cVar2.v(jSONObjectOptJSONObject.optInt("play_ctdown", 0));
                            cVar2.j(jSONObjectOptJSONObject.optInt("close_alert", 0));
                            cVar2.x(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.I, 20));
                            cVar2.p(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.C0, 70));
                            cVar2.z(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.c0, -1));
                            cVar2.a(jSONObjectOptJSONObject.optDouble(com.smartdigimkt.f3.b.a0, 1.0d));
                            cVar2.c(jSONObjectOptJSONObject.optString("atzu"));
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(com.smartdigimkt.f3.b.o0);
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
                                cVar2.a(arrayList);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            int iOptInt3 = jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.p0, 0);
                            cVar2.f(iOptInt3 > 0 ? iOptInt3 : 3);
                            int iOptInt4 = jSONObjectOptJSONObject.optInt("tmorl", 1);
                            if (iOptInt4 > 2 || iOptInt4 <= 0) {
                                iOptInt4 = 1;
                            }
                            cVar2.B(iOptInt4);
                            cVar2.f(jSONObjectOptJSONObject.optString("placementid"));
                            cVar2.s(jSONObjectOptJSONObject.optInt("ltafemty", 10));
                            cVar2.t(jSONObjectOptJSONObject.optInt("ltorwc", 60));
                            cVar2.b(jSONObjectOptJSONObject.optString(com.smartdigimkt.o1.b.J3));
                            cVar2.d(jSONObjectOptJSONObject.optInt("amount_max", 0));
                            cVar2.g(jSONObjectOptJSONObject.optInt("callback_rule", 1));
                            cVar2.i(jSONObjectOptJSONObject.optString("virtual_currency", ""));
                            cVar2.c(jSONObjectOptJSONObject.optInt("amount", 1));
                            cVar2.d(jSONObjectOptJSONObject.optString("icon", ""));
                            cVar2.l(jSONObjectOptJSONObject.optInt("currency_id", 1));
                            cVar2.e(jSONObjectOptJSONObject.optString("name", "Virtual Item"));
                            cVar2.F(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.N0, 1));
                            cVar2.r(jSONObjectOptJSONObject.optInt(com.smartdigimkt.f3.b.O0, 60));
                            cVar2.a(jSONObjectOptJSONObject.optJSONArray(com.smartdigimkt.f3.b.P0));
                            try {
                                String strOptString4 = jSONObjectOptJSONObject.optString(com.smartdigimkt.f3.b.Q0);
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    String strA = j0.a(strOptString4);
                                    if (!TextUtils.isEmpty(strA)) {
                                        cVar2.b(MintegralNetworkBridge.jsonObjectInit(strA));
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            return cVar2;
                        } catch (Exception e2) {
                            e = e2;
                            cVar = cVar2;
                            e.printStackTrace();
                            return cVar;
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return cVar;
    }

    public static c a(JSONObject jSONObject) {
        c cVar = null;
        if (jSONObject != null) {
            try {
                c cVar2 = new c();
                try {
                    cVar2.a(com.mbridge.msdk.videocommon.entity.b.a(jSONObject.optJSONArray("adSourceList")));
                    cVar2.h(jSONObject.optInt(com.smartdigimkt.f3.b.g));
                    int iOptInt = jSONObject.optInt("aqn", 1);
                    if (iOptInt <= 0) {
                        iOptInt = 1;
                    }
                    cVar2.e(iOptInt);
                    int iOptInt2 = jSONObject.optInt("acn", 1);
                    if (iOptInt2 < 0) {
                        iOptInt2 = 1;
                    }
                    cVar2.b(iOptInt2);
                    cVar2.E(jSONObject.optInt("vcn", 5));
                    cVar2.u(jSONObject.optInt("offset", 5));
                    cVar2.n(jSONObject.optInt("dlnet", 1));
                    cVar2.o(jSONObject.optInt("endscreen_type", 2));
                    cVar2.D(jSONObject.optInt(com.smartdigimkt.f3.b.J, 3));
                    cVar2.C(jSONObject.optInt(com.smartdigimkt.f3.b.K, 80));
                    cVar2.y(jSONObject.optInt("ready_rate", 100));
                    cVar2.a(jSONObject.optLong("current_time"));
                    cVar2.A(jSONObject.optInt("orientation", 0));
                    cVar2.m(jSONObject.optInt(com.smartdigimkt.f3.b.O, 0));
                    cVar2.I(jSONObject.optInt(com.smartdigimkt.f3.b.P, -1));
                    cVar2.H(jSONObject.optInt(com.smartdigimkt.f3.b.Q, 2));
                    cVar2.G(jSONObject.optInt(com.smartdigimkt.f3.b.R, -1));
                    cVar2.k(jSONObject.optInt(com.smartdigimkt.f3.b.S, 1));
                    cVar2.w(jSONObject.optInt("playclosebtn_tm", -1));
                    cVar2.v(jSONObject.optInt("play_ctdown", 0));
                    cVar2.j(jSONObject.optInt("close_alert", 0));
                    cVar2.x(jSONObject.optInt(com.smartdigimkt.f3.b.I, 20));
                    cVar2.z(jSONObject.optInt(com.smartdigimkt.f3.b.c0, -1));
                    cVar2.a(jSONObject.optDouble(com.smartdigimkt.f3.b.a0, 1.0d));
                    cVar2.p(jSONObject.optInt(com.smartdigimkt.f3.b.C0, 70));
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.smartdigimkt.f3.b.o0);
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
                        cVar2.a(arrayList);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    cVar2.f(jSONObject.optInt(com.smartdigimkt.f3.b.p0, 3));
                    int iOptInt3 = jSONObject.optInt("tmorl", 1);
                    if (iOptInt3 > 2 || iOptInt3 <= 0) {
                        iOptInt3 = 1;
                    }
                    cVar2.B(iOptInt3);
                    cVar2.f(jSONObject.optString("placementid"));
                    cVar2.s(jSONObject.optInt("ltafemty", 10));
                    cVar2.t(jSONObject.optInt("ltorwc", 60));
                    cVar2.b(jSONObject.optString(com.smartdigimkt.o1.b.J3));
                    cVar2.g(jSONObject.optString("rid", ""));
                    cVar2.d(jSONObject.optInt("amount_max", 0));
                    cVar2.g(jSONObject.optInt("callback_rule", 1));
                    cVar2.i(jSONObject.optString("virtual_currency", ""));
                    cVar2.c(jSONObject.optInt("amount", 1));
                    cVar2.d(jSONObject.optString("icon", ""));
                    cVar2.l(jSONObject.optInt("currency_id", 1));
                    cVar2.e(jSONObject.optString("name", "Virtual Item"));
                    cVar2.F(jSONObject.optInt(com.smartdigimkt.f3.b.N0, 1));
                    cVar2.r(jSONObject.optInt(com.smartdigimkt.f3.b.O0, 60));
                    cVar2.j(jSONObject.optString("vtag", ""));
                    cVar2.a(jSONObject.optJSONArray(com.smartdigimkt.f3.b.P0));
                    try {
                        String strOptString = jSONObject.optString(com.smartdigimkt.f3.b.Q0);
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strA = j0.a(strOptString);
                            if (!TextUtils.isEmpty(strA)) {
                                cVar2.b(MintegralNetworkBridge.jsonObjectInit(strA));
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return cVar2;
                } catch (Exception e2) {
                    e = e2;
                    cVar = cVar2;
                    e.printStackTrace();
                    return cVar;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return cVar;
    }

    public void a(JSONArray jSONArray) {
        this.U = jSONArray;
    }
}
