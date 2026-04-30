package com.smartdigimkt.a7;

import android.text.TextUtils;
import com.smartdigimkt.m6.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a implements Cloneable {
    public static final int J0 = 0;
    public static final int K0 = 2;
    public static final int L0 = 0;
    public static final int M0 = 0;
    public static final int N0 = 1;
    public static final int O0 = 2;
    long A;
    private long A0;
    String B;
    private long B0;
    private String C;
    private long C0;
    private long D;
    private long D0;
    private long E;
    private long F;
    private String F0;
    private int G;
    private long G0;
    private long H0;
    public String I;
    private String I0;
    private int K;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int U;
    private int V;
    private String X;
    public String Y;
    protected String a;
    private int a0;
    protected String b;
    private int b0;
    protected String c;
    private String c0;
    protected String d;
    private int e;
    private String e0;
    private int f;
    int f0;
    int g0;
    int h0;
    protected double i0;
    protected double j0;
    private String k;
    protected double k0;
    private String l;
    private double m;
    private double m0;
    private String n;
    private String n0;
    private int o;
    private double o0;
    private String p;
    private String p0;
    private int q0;
    private String r0;
    private String s0;
    private int t0;
    private double u0;
    int v0;
    private int w0;
    private JSONObject x;
    private String x0;
    private String y;
    private double y0;
    long z;
    private double z0;
    private int g = -1;
    private int h = 0;
    public int i = 0;
    public int j = 0;
    protected int q = 1;
    protected int r = 0;
    private int s = 2;
    private boolean t = true;
    private int u = 0;
    private int v = 1;
    private int w = 1;
    private boolean H = false;
    private int J = 0;
    private int L = 1;
    private int M = 13;
    private boolean N = false;
    private boolean O = false;
    private int T = -2;
    private String W = "";
    protected String Z = "Adx";
    protected int d0 = 66;
    private String l0 = "unknow";
    private int E0 = 0;

    private void c(JSONObject jSONObject, int i) {
    }

    public void A(int i) {
        this.d0 = i;
    }

    public long B() {
        return this.G0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02a3 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02c4 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02cd A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02db A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02f4 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0311 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x031c A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0325 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x032f A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:21:0x008d, B:23:0x0099, B:26:0x00a9, B:28:0x00b1, B:29:0x00b8, B:31:0x00bc, B:32:0x00c1, B:34:0x00c6, B:35:0x00cb, B:37:0x00cf, B:38:0x00d4, B:42:0x011b, B:43:0x0164, B:44:0x0195, B:48:0x01b5, B:47:0x01ae, B:49:0x01d0, B:50:0x01fe, B:51:0x022c, B:52:0x025b, B:54:0x026a, B:55:0x0271, B:57:0x0275, B:58:0x027a, B:60:0x02a3, B:62:0x02b5, B:64:0x02b9, B:65:0x02c0, B:67:0x02c4, B:68:0x02c9, B:70:0x02cd, B:71:0x02d2, B:73:0x02db, B:74:0x02de, B:76:0x02f4, B:77:0x0309, B:79:0x0311, B:80:0x0318, B:82:0x031c, B:83:0x0321, B:85:0x0325, B:86:0x032a, B:88:0x032f, B:89:0x0334, B:90:0x0339, B:91:0x0377, B:93:0x03cf, B:94:0x03d2, B:96:0x03df, B:97:0x03f0, B:99:0x03f8, B:100:0x03ff, B:102:0x0408), top: B:109:0x008d, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject C(int r24) {
        /*
            Method dump skipped, instruction units count: 1134
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.a7.a.C(int):org.json.JSONObject");
    }

    public void a(long j) {
        this.H0 = j;
    }

    public String b() {
        String str = this.c;
        str.getClass();
        switch (str) {
            case "0":
                return "native";
            case "1":
                return "reward";
            case "2":
                return "banner";
            case "3":
                return a.r.r;
            case "4":
                return "splash";
            case "50":
                return "media_video";
            default:
                return "none";
        }
    }

    public void d(int i) {
        this.J = i;
    }

    public int e() {
        return this.J;
    }

    public int f() {
        return this.R;
    }

    public void g(int i) {
        this.K = i;
    }

    public void h(String str) {
        this.W = str;
    }

    public String i() {
        return this.d;
    }

    public void i0() {
        this.f = 1;
    }

    public void j(long j) {
        this.A = j;
    }

    public void k(long j) {
        this.z = j;
    }

    public void l(int i) {
        this.V = i;
    }

    public void m(String str) {
        this.c = str;
    }

    public void n(String str) {
        this.I = str;
    }

    public void o(int i) {
        this.g = i;
    }

    public void p(int i) {
        this.Q = i;
    }

    public void q(int i) {
        this.P = i;
    }

    public void r(int i) {
        this.i = i;
    }

    public void s(int i) {
        this.U = i;
    }

    public int t() {
        return this.h;
    }

    public void u(String str) {
        this.a = str;
    }

    public void v(int i) {
        this.M = i;
    }

    public void w(int i) {
        this.L = i;
    }

    public String x() {
        return this.X;
    }

    public String y() {
        return this.W;
    }

    public int z() {
        return this.i;
    }

    public double A() {
        return this.j0;
    }

    public void B(int i) {
        this.f0 = i;
    }

    public int D() {
        return this.o;
    }

    public String E() {
        return this.s0;
    }

    public String F() {
        return this.y;
    }

    public String G() {
        return this.n;
    }

    public double H() {
        return this.m;
    }

    public String I() {
        return this.c;
    }

    public double J() {
        return this.i0;
    }

    public int K() {
        return this.v0;
    }

    public int L() {
        return this.g0;
    }

    public String M() {
        return this.I;
    }

    public String N() {
        return this.k;
    }

    public String O() {
        return this.l;
    }

    public int P() {
        return this.h0;
    }

    public String Q() {
        return this.l0;
    }

    public long R() {
        return this.A;
    }

    public String S() {
        return this.B;
    }

    public long T() {
        return this.z;
    }

    public int U() {
        return this.w0;
    }

    public String V() {
        return this.c0;
    }

    public int W() {
        return this.d0;
    }

    public String X() {
        return this.Y;
    }

    public String Y() {
        return this.a;
    }

    public String Z() {
        return this.b;
    }

    public a a() {
        try {
            return (a) super.clone();
        } catch (Throwable unused) {
            return this;
        }
    }

    public String a0() {
        return this.I0;
    }

    public int b0() {
        return this.f0;
    }

    public void c(int i) {
        this.S = i;
    }

    public String c0() {
        return this.p;
    }

    public int d() {
        return this.S;
    }

    public String d0() {
        return this.e0;
    }

    public void e(int i) {
        this.R = i;
    }

    public boolean e0() {
        return this.v0 == 1;
    }

    public void f(int i) {
        this.T = i;
    }

    public boolean f0() {
        return this.H;
    }

    public int g() {
        return this.T;
    }

    public boolean g0() {
        return this.N;
    }

    public void h(double d) {
        this.m = d;
    }

    public void h0() {
        if (this.f != 1) {
            this.e = 1;
        }
    }

    public void i(double d) {
        this.i0 = d;
    }

    public double j() {
        return this.u0;
    }

    public double k() {
        return this.m0;
    }

    public void l(String str) {
        this.n = str;
    }

    public void m(int i) {
        this.j = i;
    }

    public void n(int i) {
        this.h = i;
    }

    public void o(String str) {
        this.k = str;
    }

    public long p() {
        return this.H0;
    }

    public int q() {
        return this.V;
    }

    public void r(String str) {
        this.B = str;
    }

    public void s(String str) {
        this.c0 = str;
    }

    public void t(int i) {
        this.o = i;
    }

    public int u() {
        return this.g;
    }

    public void v(String str) {
        this.b = str;
    }

    public void w(String str) {
        this.I0 = str;
    }

    public void x(String str) {
        this.p = str;
    }

    public void y(String str) {
        this.e0 = str;
    }

    public void z(int i) {
        this.w0 = i;
    }

    public void a(String str) {
        this.d = str;
    }

    public void c(JSONObject jSONObject) {
        this.x = this.x;
    }

    public void d(String str) {
        this.r0 = str;
    }

    public void e(String str) {
        this.Z = str;
    }

    public void f(double d) {
        this.j0 = d;
    }

    public void g(String str) {
        this.X = str;
    }

    public int h() {
        return this.E0;
    }

    public void i(String str) {
        this.s0 = str;
    }

    public void j(String str) {
        this.x0 = str;
    }

    public void k(int i) {
        this.q0 = i;
    }

    public int l() {
        return this.q0;
    }

    public String m() {
        return this.n0;
    }

    public String n() {
        return this.p0;
    }

    public double o() {
        return this.o0;
    }

    public void p(String str) {
        this.l = str;
    }

    public void q(String str) {
        this.l0 = str;
    }

    public long r() {
        return this.A0;
    }

    public long s() {
        return this.B0;
    }

    public void t(String str) {
        this.Y = str;
    }

    public void u(int i) {
        this.v0 = i;
    }

    public String v() {
        return this.Z;
    }

    public String w() {
        if (TextUtils.isEmpty(this.C)) {
            return this.b;
        }
        return this.C;
    }

    public void x(int i) {
        this.g0 = i;
    }

    public void y(int i) {
        this.h0 = i;
    }

    public void a(int i) {
        this.a0 = i;
    }

    public int c() {
        return this.b0;
    }

    public void d(double d) {
        this.y0 = d;
    }

    public void e(double d) {
        this.z0 = d;
    }

    public void f(String str) {
        this.C = str;
    }

    public void g(long j) {
        this.G0 = j;
    }

    public void h(int i) {
        this.E0 = i;
    }

    public void i(int i) {
        this.t0 = i;
    }

    public void j(int i) {
        this.G = i;
    }

    public void k(String str) {
        this.y = str;
    }

    public void a(double d) {
        this.u0 = d;
    }

    public void c(double d) {
        this.o0 = d;
    }

    public void d(long j) {
        this.D0 = j;
    }

    public void e(long j) {
        this.B0 = j;
    }

    public void f(long j) {
        this.F = j;
    }

    public void g(double d) {
        this.k0 = d;
    }

    public void h(long j) {
        this.D = j;
    }

    public void i(long j) {
        this.E = j;
    }

    private void d(JSONObject jSONObject, int i) {
        try {
            if (TextUtils.equals(this.c, "0")) {
                if (i == 1 || i == 4 || i == 6) {
                    int i2 = this.P;
                    if (i2 > 0) {
                        jSONObject.put("render_type", i2);
                    }
                    int i3 = this.Q;
                    if (i3 > 0) {
                        jSONObject.put("template_type", i3);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void a(int i, int i2) {
        this.F0 = i + "_" + i2;
    }

    public void c(String str) {
        this.p0 = str;
    }

    public void a(boolean z) {
        this.H = z;
    }

    public void c(long j) {
        this.A0 = j;
    }

    private void a(JSONObject jSONObject) {
        try {
            if (!TextUtils.isEmpty(this.W)) {
                jSONObject.put("deal_type", this.W);
            }
            if (TextUtils.isEmpty(this.X)) {
                return;
            }
            jSONObject.put("deal_id", this.X);
        } catch (Throwable unused) {
        }
    }

    public void b(boolean z) {
        this.N = z;
    }

    public void b(int i) {
        this.b0 = i;
    }

    public void b(double d) {
        this.m0 = d;
    }

    private void a(JSONObject jSONObject, int i) {
        com.smartdigimkt.i7.b bVarB = com.smartdigimkt.i7.b.b();
        try {
            if (i != 4) {
                if (i == 6 && this.d0 == 66) {
                    long jA = bVarB.a(this);
                    if (jA > 0) {
                        jSONObject.put("s_c_interval", jA);
                        return;
                    }
                    return;
                }
                return;
            }
            if ("0".equals(this.c)) {
                return;
            }
            long jB = bVarB.b(this);
            if (jB > 0) {
                jSONObject.put("pl_show_interval", jB);
            }
            long jA2 = bVarB.a();
            if (jA2 > 0) {
                jSONObject.put("bidads_show_interval", jA2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void b(String str) {
        this.n0 = str;
    }

    public void b(long j) {
        this.C0 = j;
    }

    private void b(JSONObject jSONObject) {
        try {
            jSONObject.put("dd_ori_price", String.valueOf(this.z0));
            jSONObject.put("dd_dis_rate", String.valueOf(this.y0));
        } catch (Throwable unused) {
        }
    }

    private void b(JSONObject jSONObject, int i) {
        if (jSONObject == null || i != 6) {
            return;
        }
        try {
            if (this.N) {
                this.O = true;
                jSONObject.put("type", 28);
            }
        } catch (Throwable unused) {
        }
    }

    public double C() {
        return this.k0;
    }
}
