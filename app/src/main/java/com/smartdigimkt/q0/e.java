package com.smartdigimkt.q0;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e implements Serializable, Cloneable {
    private boolean A;
    private com.smartdigimkt.x.d B;
    private List<com.smartdigimkt.x.d> C;
    private boolean a;
    private Map<String, Map<String, String>> b;
    private Map<String, Map<String, String>> c;
    private Map<String, Long> d;
    private com.smartdigimkt.y.c e;
    private String f;
    private List<com.smartdigimkt.x.d> g;
    private long h;
    private String i;
    private int j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private int v;
    private int w;
    private boolean x;
    private boolean y;
    private boolean z;

    public e() {
        this.a = false;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = "";
        this.v = -1;
        this.x = false;
        this.z = false;
    }

    private void a(f fVar) {
    }

    public void b(int i) {
        this.v = i;
    }

    public String c() {
        return this.t;
    }

    public String d() {
        return this.k;
    }

    public List<com.smartdigimkt.x.d> e() {
        return this.g;
    }

    public void f(String str) {
        this.t = str;
    }

    public List<com.smartdigimkt.x.d> g() {
        return this.C;
    }

    public int h() {
        return this.v;
    }

    public void i(String str) {
        this.f = str;
    }

    public void j(String str) {
        this.u = str;
    }

    public String k() {
        return this.f;
    }

    public void l(String str) {
        this.q = str;
    }

    public void m(String str) {
        this.n = str;
    }

    public void n(String str) {
        this.i = str;
    }

    public String o() {
        return this.u;
    }

    public void A() {
        Map<String, Map<String, String>> map = this.b;
        if (map != null) {
            map.clear();
        }
        Map<String, Map<String, String>> map2 = this.c;
        if (map2 != null) {
            map2.clear();
        }
        List<com.smartdigimkt.x.d> list = this.C;
        if (list != null) {
            list.clear();
        }
        this.f = "";
    }

    public void a(boolean z) {
        this.x = z;
    }

    public void b(List<com.smartdigimkt.x.d> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.C = list;
    }

    public void c(int i) {
        this.w = i;
    }

    public void d(String str) {
        if (this.d == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.d.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.f + str;
            Map<String, Map<String, String>> map = this.b;
            if (map == null || !map.containsKey(str2)) {
                return;
            }
            this.b.remove(str2);
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }

    public com.smartdigimkt.x.d f() {
        return this.B;
    }

    public void g(String str) {
        this.k = str;
    }

    public void h(String str) {
        this.r = str;
    }

    public int i() {
        return this.w;
    }

    public String j() {
        return this.r;
    }

    public void k(String str) {
        this.l = str;
    }

    public com.smartdigimkt.y.c l() {
        return this.e;
    }

    public Map<String, Map<String, String>> m() {
        return this.c;
    }

    public Map<String, Map<String, String>> n() {
        return this.b;
    }

    public void o(String str) {
        this.o = str;
    }

    public String p() {
        return this.l;
    }

    public String q() {
        return this.q;
    }

    public String r() {
        return this.n;
    }

    public long s() {
        return this.h;
    }

    public String t() {
        Map<String, String> map;
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        try {
            if (TextUtils.isEmpty(this.i)) {
                String str = this.f + this.u;
                Map<String, Map<String, String>> map2 = this.b;
                if (map2 != null && map2.containsKey(str) && (map = this.b.get(str)) != null && map.containsKey("unit_id")) {
                    this.i = map.get("unit_id");
                }
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
        return this.i;
    }

    public String u() {
        return this.o;
    }

    public boolean v() {
        return this.x;
    }

    public boolean w() {
        return this.z;
    }

    public boolean x() {
        return this.y;
    }

    public boolean y() {
        return this.A;
    }

    public boolean z() {
        return this.a;
    }

    public void a(List<com.smartdigimkt.x.d> list) {
        this.g = list;
    }

    public Map<String, String> c(String str) {
        com.smartdigimkt.y.c cVarL;
        com.smartdigimkt.y.c cVarL2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        f fVar = new f();
        try {
            this.u = str;
            fVar.a("ts", Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(t())) {
                fVar.a("unit_id", t());
            }
            if (this.j != 0) {
                fVar.a(b.e, Integer.valueOf(b()));
            }
            if (!TextUtils.isEmpty(j())) {
                fVar.a("hb", j());
            }
            if (!TextUtils.isEmpty(d())) {
                fVar.a(b.q, d());
            }
            if (!TextUtils.isEmpty(str)) {
                fVar.a("key", str);
            }
            if (Arrays.asList(d.l).contains(str)) {
                fVar.a(b.R0, v() ? "1" : "2");
            }
            if (c.D.contains(str) && (cVarL2 = l()) != null) {
                fVar.a("type", Integer.valueOf(cVarL2.e()));
                fVar.a("reason", cVarL2.j());
                if (!TextUtils.isEmpty(cVarL2.l())) {
                    fVar.a(b.m0, cVarL2.l());
                    fVar.a(b.l0, Integer.valueOf(cVarL2.p()));
                }
            }
            if (c.E.contains(str) && (cVarL = l()) != null && !TextUtils.isEmpty(cVarL.l())) {
                fVar.a("type", Integer.valueOf(cVarL.p()));
                fVar.a("reason", cVarL.l());
            }
            a(fVar);
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
        return fVar.a();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void a(com.smartdigimkt.x.d dVar) {
        this.B = dVar;
    }

    public int b() {
        return this.j;
    }

    public void d(boolean z) {
        this.A = z;
    }

    public void a(long j) {
        this.h = j;
    }

    public long b(String str) {
        Map<String, Long> map;
        try {
            if (!TextUtils.isEmpty(str) && (map = this.d) != null && map.containsKey(str)) {
                Long l = this.d.get(str);
                return System.currentTimeMillis() - (l != null ? l.longValue() : 0L);
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public void a(int i) {
        this.j = i;
    }

    public void a(String str, f fVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || fVar == null) {
            return;
        }
        try {
            String str2 = this.f + str;
            Map<String, Map<String, String>> map2 = this.b;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.b.get(str2)) != null) {
                    map.putAll(fVar.a());
                } else {
                    this.b.put(str2, fVar.a());
                }
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }

    public e(boolean z) {
        this.a = false;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = "";
        this.v = -1;
        this.x = false;
        this.z = false;
        this.a = z;
    }

    public void b(boolean z) {
        this.z = z;
    }

    public void a(String str, f fVar, int i) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || fVar == null) {
            return;
        }
        try {
            String str2 = this.f + "_" + i + "_" + str;
            Map<String, Map<String, String>> map2 = this.c;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.c.get(str2)) != null) {
                    map.putAll(fVar.a());
                } else {
                    this.c.put(str2, fVar.a());
                }
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }

    public void a(com.smartdigimkt.y.c cVar) {
        this.e = cVar;
    }

    public void c(boolean z) {
        this.y = z;
    }
}
