package com.smartdigimkt.w6;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.w6.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class f<T extends g> implements Serializable {
    public static final int o0 = 1;
    public static final int p0 = 2;
    public static final int q0 = 1;
    public static final int r0 = 2;
    public static final int s0 = 3;
    public static final int t0 = 4;
    public static final int u0 = 1;
    public static final int v0 = 2;
    protected Bitmap A;
    protected g B;
    protected String C;
    protected String D;
    protected int E;
    protected String F;
    protected String G;
    protected String H;
    protected String I;
    protected int J;
    protected int K;
    private boolean L;
    protected int N;
    protected int O;
    protected int P;
    protected int Q;
    protected long R;
    protected int S;
    protected String T;
    protected String U;
    protected String V;
    private String X;
    private String Y;
    private String Z;
    protected String a;
    private int a0;
    protected String b;
    private int b0;
    protected String c;
    private String c0;
    protected String d;
    protected String e;
    protected String f;
    protected String g;
    private String g0;
    protected String h;
    private String h0;
    protected String i;
    private String i0;
    protected String j;
    private String j0;
    protected String k;
    private String k0;
    protected String l;
    private String l0;
    protected String m;
    private String m0;
    protected String n;
    private String n0;
    protected int o;
    protected int p;
    protected int q;
    protected String r;
    protected int s;
    protected String t;
    protected String u;
    protected String v;
    protected String w;
    protected String x;
    protected String y;
    protected String z;
    protected int M = -1;
    protected boolean W = false;
    private String d0 = "";
    private String e0 = "";
    private String f0 = "";

    public static class a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
    }

    public String A() {
        return this.t;
    }

    public abstract String B();

    public void B(String str) {
        this.F = str;
    }

    public final void C(String str) {
        this.a = str;
    }

    public void D(String str) {
        this.G = str;
    }

    public final String E() {
        return this.f;
    }

    public int F() {
        return this.N;
    }

    public String G() {
        return this.i0;
    }

    public String H() {
        return this.U;
    }

    public int I() {
        return this.s;
    }

    public int J() {
        return this.K;
    }

    public String K() {
        return this.F;
    }

    public final String L() {
        return this.a;
    }

    public void M(String str) {
        this.u = str;
    }

    public void N(String str) {
        this.C = str;
    }

    public abstract int O();

    public void O(String str) {
        this.z = str;
    }

    public String P() {
        return this.G;
    }

    public int Q() {
        return this.J;
    }

    public void R(String str) {
        this.Y = str;
    }

    public void S(String str) {
        this.D = str;
    }

    public void T(String str) {
        this.I = str;
    }

    public void U(String str) {
        this.H = str;
    }

    public void V(String str) {
        this.g0 = str;
    }

    public abstract List<String> a(T t, boolean z);

    public void a(Bitmap bitmap) {
        this.A = bitmap;
    }

    public void b(g gVar) {
        this.B = gVar;
    }

    public final String c() {
        return this.h;
    }

    public abstract List<String> c(T t, boolean z);

    public void d(int i) {
        this.S = i;
    }

    public String e() {
        return this.r;
    }

    public void f(int i) {
        this.N = i;
    }

    public void g(int i) {
        this.s = i;
    }

    public void h(int i) {
        this.K = i;
    }

    public void i(int i) {
        this.J = i;
    }

    public void j(int i) {
        this.E = i;
    }

    public final String k() {
        return this.m;
    }

    public final void l(String str) {
        this.l = str;
    }

    public final String m() {
        return this.b;
    }

    public final String n() {
        return this.i;
    }

    public int o() {
        return this.S;
    }

    public final void p(String str) {
        this.g = str;
    }

    public final String q() {
        return this.l;
    }

    public void r(String str) {
        this.y = str;
    }

    public final void s(String str) {
        this.e = str;
    }

    public void t(String str) {
        this.f0 = str;
    }

    public String u() {
        return this.y;
    }

    public void v(String str) {
        this.d0 = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean v0() {
        int i = this.E;
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            String strValueOf = String.valueOf(this.B.Z());
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.F)) {
                        return true;
                    }
                    break;
                case "1":
                case "3":
                    return !TextUtils.isEmpty(this.F);
            }
        }
        return false;
    }

    public void w(String str) {
        this.t = str;
    }

    public boolean w0() {
        return false;
    }

    public String x() {
        return this.f0;
    }

    public final void y(String str) {
        this.f = str;
    }

    public String z() {
        return this.d0;
    }

    public void A(String str) {
        this.U = str;
    }

    public String C() {
        return this.k0;
    }

    public int D() {
        return this.O;
    }

    public void E(String str) {
        this.l0 = str;
    }

    public void F(String str) {
        this.c0 = str;
    }

    public void G(String str) {
        this.m0 = str;
    }

    public void H(String str) {
        this.h0 = str;
    }

    public void I(String str) {
        this.x = str;
    }

    public final void J(String str) {
        this.n = str;
    }

    public final void K(String str) {
        this.k = str;
    }

    public void L(String str) {
        this.w = str;
    }

    public String M() {
        int iJ = j();
        return (iJ == 2 || iJ == 3) ? !TextUtils.isEmpty(X()) ? X() : p() : "";
    }

    public int N() {
        g gVar = this.B;
        if (gVar == null || gVar.c0() != 1 || TextUtils.isEmpty(this.B.g0()) || (this.B.Z() == 1 && TextUtils.isEmpty(this.j))) {
            return v0() ? 2 : 1;
        }
        return 3;
    }

    public final void P(String str) {
        this.c = str;
    }

    public final void Q(String str) {
        this.j = str;
    }

    public JSONArray R() {
        if (TextUtils.isEmpty(this.l0)) {
            return null;
        }
        try {
            return new JSONArray(this.l0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public String S() {
        return this.l0;
    }

    public String T() {
        return this.c0;
    }

    public String U() {
        return this.m0;
    }

    public String V() {
        return this.h0;
    }

    public String W() {
        return this.x;
    }

    public final String X() {
        return this.n;
    }

    public final String Y() {
        return this.k;
    }

    public String Z() {
        return this.w;
    }

    public void a(long j) {
        this.R = j;
    }

    public int a0() {
        return this.E;
    }

    public void b(int i) {
        this.p = i;
    }

    public String b0() {
        return this.u;
    }

    public final void c(String str) {
        this.h = str;
    }

    public int c0() {
        return this.q;
    }

    public Bitmap d() {
        return this.A;
    }

    public String d0() {
        return this.C;
    }

    public void e(String str) {
        this.r = str;
    }

    public int e0() {
        return this.b0;
    }

    public String f() {
        return this.V;
    }

    public String f0() {
        return this.z;
    }

    public void g(String str) {
        this.v = str;
    }

    public final String g0() {
        return this.c;
    }

    public final void h(String str) {
        this.m = str;
    }

    public final int h0() {
        return this.o;
    }

    public g i() {
        return this.B;
    }

    public long i0() {
        return this.R;
    }

    public final void j(String str) {
        this.i = str;
    }

    public int j0() {
        return this.Q;
    }

    public void k(int i) {
        this.q = i;
    }

    public final String k0() {
        return this.j;
    }

    public int l() {
        return this.a0;
    }

    public int l0() {
        return this.P;
    }

    public final void m(String str) {
        this.d = str;
    }

    public String m0() {
        return this.D;
    }

    public void n(String str) {
        this.X = str;
    }

    public String n0() {
        return this.I;
    }

    public void o(int i) {
        this.P = i;
    }

    public String o0() {
        return this.H;
    }

    public String p() {
        return this.T;
    }

    public String p0() {
        return this.g0;
    }

    public void q(String str) {
        this.j0 = str;
    }

    public boolean q0() {
        return (TextUtils.isEmpty(this.v) || TextUtils.isEmpty(this.u) || TextUtils.isEmpty(this.w) || TextUtils.isEmpty(this.x)) ? false : true;
    }

    public final String r() {
        return this.d;
    }

    public boolean r0() {
        return !TextUtils.isEmpty(this.j);
    }

    public final String s() {
        return this.g;
    }

    public boolean s0() {
        return this.p == 4;
    }

    public String t() {
        return this.j0;
    }

    public boolean t0() {
        g gVar = this.B;
        return gVar != null && gVar.s() == 1;
    }

    public void u(String str) {
        this.e0 = str;
    }

    public boolean u0() {
        return this.L;
    }

    public String v() {
        g gVar = this.B;
        return gVar != null ? gVar.g0() : "";
    }

    public final String w() {
        return this.e;
    }

    public void x(String str) {
        this.k0 = str;
    }

    public boolean x0() {
        return this.W;
    }

    public String y() {
        return this.e0;
    }

    public void z(String str) {
        this.i0 = str;
    }

    public void a(boolean z) {
        this.L = z;
    }

    public boolean b(String str) {
        return TextUtils.equals(this.j, str) && !TextUtils.isEmpty(str);
    }

    public void c(int i) {
        this.a0 = i;
    }

    public void d(String str) {
        this.Z = str;
    }

    public void e(int i) {
        this.O = i;
    }

    public void f(String str) {
        this.V = str;
    }

    public int g() {
        return this.M;
    }

    public String h() {
        return this.v;
    }

    public final void i(String str) {
        this.b = str;
    }

    public int j() {
        return this.p;
    }

    public void k(String str) {
        this.T = str;
    }

    public void l(int i) {
        this.b0 = i;
    }

    public final void m(int i) {
        this.o = i;
    }

    public void n(int i) {
        this.Q = i;
    }

    public void o(String str) {
        this.n0 = str;
    }

    public void a(int i) {
        this.M = i;
    }

    public void b(boolean z) {
        this.W = z;
    }

    public String a(T t) {
        return s();
    }

    public String b() {
        return this.n0;
    }

    public List<String> b(T t, boolean z) {
        HashSet hashSet = new HashSet();
        if (t.y() == 1) {
            com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
        }
        if (t.Z() == 1) {
            if (t.V() == 3) {
                com.smartdigimkt.j5.a.a().a(hashSet, "ec_rp_top");
            }
            if (t.V() == 2) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
            }
            if (t.V() == 4) {
                com.smartdigimkt.j5.a.a().a(hashSet, "ec_sec_poster");
            }
            if (t.y() == 1) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_chop");
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_gift_icon");
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_ribbon_bg");
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon_v2");
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_lucky_bag");
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_lucky_bag_v2");
            }
            if (TextUtils.isEmpty(this.j) && t.W0() == 2) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
            }
            if (t.p1() == 1) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
            }
            if (t.m0() == 3) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon_v2");
            }
            if (t.m0() == 2) {
                if (com.smartdigimkt.n8.h.a()) {
                    com.smartdigimkt.j5.a.a().a(hashSet, "rv_task_complete_cn");
                } else {
                    com.smartdigimkt.j5.a.a().a(hashSet, "rv_task_complete");
                }
            }
        }
        if (t.Z() == 3) {
            if (t.V() == 3) {
                com.smartdigimkt.j5.a.a().a(hashSet, "ec_rp_top");
            }
            if (t.V() == 2) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
            }
            if (t.V() == 4) {
                com.smartdigimkt.j5.a.a().a(hashSet, "ec_sec_poster");
            }
            if (t.f() == 2) {
                com.smartdigimkt.j5.a.a().a(hashSet, "am_bubble");
            }
            if (t.E() == 1) {
                com.smartdigimkt.j5.a.a().a(hashSet, "letter_bg");
                com.smartdigimkt.j5.a.a().a(hashSet, "letter_icon");
            }
            if (t.p1() == 1) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
            }
        }
        if (t.Z() == 4) {
            if (t.f() == 2) {
                com.smartdigimkt.j5.a.a().a(hashSet, "am_bubble");
            }
            if (t.f() == 3) {
                com.smartdigimkt.j5.a.a().a(hashSet, "am_wrapper_top");
                com.smartdigimkt.j5.a.a().a(hashSet, "am_wrapper_right");
                com.smartdigimkt.j5.a.a().a(hashSet, "am_wrapper_left");
            }
            if (t.A1() > 0) {
                com.smartdigimkt.j5.a.a().a(hashSet, "sp_ec_top_bg");
            }
            if (t.p1() == 1) {
                com.smartdigimkt.j5.a.a().a(hashSet, "g2c_finger_icon");
            }
            boolean z2 = (O() == 1 && (t instanceof com.smartdigimkt.z6.c) && 2 != ((com.smartdigimkt.z6.c) t).S1()) ? false : true;
            if ((O() == 2 || O() == 4) && (this instanceof l) ? 1 != ((l) this).B0() : !z2) {
                if (t.m() == 2) {
                    com.smartdigimkt.j5.a.a().a(hashSet, "sp_am_bg_and");
                }
            }
        }
        return new ArrayList(hashSet);
    }
}
