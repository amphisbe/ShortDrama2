package com.smartdigimkt.x;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.v0.v;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class t {
    public static final int A0 = 5;
    public static final String A1 = "8";
    public static final int B0 = 6;
    public static int B1 = 1;
    public static final int C0 = 1;
    public static int C1 = 0;
    public static final int D0 = 2;
    public static final int E0 = 3;
    public static final int F0 = 4;
    public static final String G0 = "key";
    public static final String H0 = "network_type";
    public static final String I0 = "network_str";
    public static final String J0 = "is_complete_view";
    private static final String K = "VideoReportData";
    public static final String K0 = "watched_millis";
    public static final String L = "2000020";
    public static final String L0 = "video_length";
    public static final String M = "2000021";
    public static final String M0 = "offer_url";
    public static final String N = "2000054";
    public static final String N0 = "reason";
    public static final String O = "2000022";
    public static final String O0 = "case";
    public static final String P = "2000023";
    public static final String P0 = "time";
    public static final String Q = "2000024";
    public static final String Q0 = "platform";
    public static final String R = "2000025";
    public static final String R0 = "duration";
    public static final String S = "2000030";
    public static final String S0 = "result";
    public static final String T = "2000037";
    public static final String T0 = "video_size";
    public static final String U = "2000039";
    public static final String U0 = "ctype";
    public static final String V = "2000043";
    public static final String V0 = "unit_id";
    public static final String W = "2000044";
    public static final String W0 = "cid";
    public static final String X = "2000045";
    public static final String X0 = "endscreen_type";
    public static final String Y = "2000060";
    public static final String Y0 = "error";
    public static final String Z = "2000059";
    public static final String Z0 = "template_url";
    public static final String a0 = "2000063";
    public static final String a1 = "template";
    public static final String b0 = "2000061";
    public static final String b1 = "aback";
    public static final String c0 = "2000062";
    public static final String c1 = "event";
    public static final String d0 = "2000073";
    public static final String d1 = "layout";
    public static final String e0 = "2000074";
    public static final String e1 = "type";
    public static final String f0 = "2000075";
    public static final String f1 = "endcard_url";
    public static final String g0 = "2000076";
    public static final String g1 = "video_url";
    public static final int h0 = 14;
    public static final String h1 = "template_url";
    public static final int i0 = 2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final String f29330i1 = "rid";
    public static final int j0 = 3;
    public static final String j1 = "rid_n";
    public static final int k0 = 20;
    public static final String k1 = "image_url";
    public static final int l0 = 22;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final String f29331l1 = "ad_type";
    public static final int m0 = 21;
    public static final String m1 = "resource_type";
    public static final int n0 = 10;
    public static final String n1 = "devid";
    public static final int o0 = 11;
    public static final String o1 = "creative";
    public static final int p0 = 12;
    public static final String p1 = "mraid_type";
    public static final String q0 = "1";
    public static final String q1 = "adspace_t";
    public static final String r0 = "2";
    public static final String r1 = "1";
    public static final int s0 = 1;
    public static final String s1 = "2";
    public static final int t0 = 2;
    public static final String t1 = "1";
    public static final int u0 = 3;
    public static final String u1 = "2";
    public static final int v0 = 0;
    public static final String v1 = "3";
    public static final int w0 = 1;
    public static final String w1 = "4";
    public static final int x0 = 2;
    public static final String x1 = "5";
    public static final int y0 = 3;
    public static final String y1 = "6";
    public static final int z0 = 4;
    public static final String z1 = "7";
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private int I;
    private int J;
    private String a;
    private String b;
    private String c;
    private String d;
    private int e;
    private String f;
    private int g;
    private int h;
    private int i;
    private String j;
    private String k;
    private int l;
    private int m;
    private String n;
    private long o;
    private int p;
    private int q;
    private String r;
    private String s;
    private String t;
    private String u;
    private int v;
    private String w;
    private String x;
    private String y;
    private String z;

    public t(String str, int i, int i2, int i3, int i4, String str2, String str3, int i5, String str4, int i6, String str5) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.e = i;
        this.f = str5;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.j = URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.k = str3;
        this.m = i5;
        this.n = str4;
        this.o = i6;
    }

    public String a() {
        return this.H;
    }

    public void b(int i) {
        this.l = i;
    }

    public int c() {
        return this.l;
    }

    public void d(String str) {
        this.b = str;
    }

    public String e() {
        return this.c;
    }

    public String f() {
        return this.b;
    }

    public void g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.E = URLEncoder.encode(str, com.smartdigimkt.b0.a.R1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String h() {
        return this.D;
    }

    public String i() {
        return this.E;
    }

    public void j(String str) {
        this.C = str;
    }

    public void k(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.G = URLEncoder.encode(str, com.smartdigimkt.b0.a.R1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void l(int i) {
        this.q = i;
    }

    public void m(String str) {
        this.B = str;
    }

    public String n() {
        return this.G;
    }

    public void o(String str) {
        this.j = str;
    }

    public String p() {
        return this.d;
    }

    public String q() {
        return this.B;
    }

    public int r() {
        return this.I;
    }

    public void s(String str) {
        this.z = str;
    }

    public void t(String str) {
        this.a = str;
    }

    public void u(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.w = URLEncoder.encode(str, com.smartdigimkt.b0.a.R1);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public void v(String str) {
        this.x = str;
    }

    public String w() {
        return this.r;
    }

    public void x(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.F = URLEncoder.encode(str, com.smartdigimkt.b0.a.R1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int A() {
        return this.m;
    }

    public String B() {
        return this.w;
    }

    public String C() {
        return this.x;
    }

    public int D() {
        return this.p;
    }

    public String E() {
        return this.t;
    }

    public int F() {
        return this.i;
    }

    public long G() {
        return this.o;
    }

    public String H() {
        return this.F;
    }

    public int I() {
        return this.h;
    }

    public int J() {
        return this.q;
    }

    public void a(String str) {
        this.H = str;
    }

    public int b() {
        return this.J;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.c = URLEncoder.encode(str);
    }

    public String d() {
        return this.u;
    }

    public void e(int i) {
        this.I = i;
    }

    public void f(String str) {
        this.D = str;
    }

    public void h(int i) {
        this.p = i;
    }

    public void i(String str) {
        this.A = str;
    }

    public int j() {
        return this.v;
    }

    public String l() {
        return this.A;
    }

    public String m() {
        return this.C;
    }

    public void n(String str) {
        this.f = str;
    }

    public int o() {
        return this.g;
    }

    public void p(String str) {
        this.k = str;
    }

    public void q(String str) {
        this.r = str;
    }

    public void r(String str) {
        this.s = str;
    }

    public int s() {
        return this.e;
    }

    public String t() {
        return this.f;
    }

    public String toString() {
        return "RewardReportData [key=" + this.d + ", networkType=" + this.e + ", isCompleteView=" + this.g + ", watchedMillis=" + this.h + ", videoLength=" + this.i + ", offerUrl=" + this.j + ", reason=" + this.k + ", result=" + this.m + ", duration=" + this.n + ", videoSize=" + this.o + "]";
    }

    public String v() {
        return TextUtils.isEmpty(this.k) ? "" : this.k;
    }

    public void w(String str) {
        this.t = str;
    }

    public String y() {
        return this.z;
    }

    public String z() {
        return this.a;
    }

    public void a(int i) {
        this.J = i;
    }

    public void b(String str) {
        this.u = str;
    }

    public void d(int i) {
        this.g = i;
    }

    public void e(String str) {
        this.n = str;
    }

    public void f(int i) {
        this.e = i;
    }

    public void h(String str) {
        this.y = str;
    }

    public void i(int i) {
        this.i = i;
    }

    public void j(int i) {
        this.o = i;
    }

    public void l(String str) {
        this.d = str;
    }

    public static String a(List<t> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (t tVar : list) {
            stringBuffer.append("key=" + tVar.p() + "&");
            stringBuffer.append("result=" + tVar.A() + "&");
            stringBuffer.append("duration=" + tVar.g() + "&");
            stringBuffer.append("endcard_url=" + tVar.i() + "&");
            stringBuffer.append("cid=" + tVar.d() + "&");
            stringBuffer.append("unit_id=" + tVar.E() + "&");
            stringBuffer.append("reason=" + tVar.v() + "&");
            stringBuffer.append("ad_type=" + tVar.a() + "&");
            stringBuffer.append("rid=" + tVar.w() + "&");
            stringBuffer.append("rid_n=" + tVar.x() + "&");
            stringBuffer.append("type=" + tVar.h() + "&");
            StringBuilder sb = new StringBuilder();
            sb.append("adspace_t=");
            sb.append(tVar.b());
            stringBuffer.append(sb.toString());
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuffer.toString();
    }

    public static String b(List<t> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<t> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().m());
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static String d(t tVar) {
        if (tVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + tVar.p() + "&");
        stringBuffer.append("result=" + tVar.A() + "&");
        stringBuffer.append("duration=" + tVar.g() + "&");
        stringBuffer.append("cid=" + tVar.d() + "&");
        stringBuffer.append("unit_id=" + tVar.E() + "&");
        stringBuffer.append("reason=" + tVar.v() + "&");
        stringBuffer.append("ad_type=" + tVar.a() + "&");
        stringBuffer.append("rid=" + tVar.w() + "&");
        stringBuffer.append("rid_n=" + tVar.x() + "&");
        stringBuffer.append("network_type=" + tVar.s() + "&");
        stringBuffer.append("mraid_type=" + tVar.r() + "&");
        stringBuffer.append("devid=" + tVar.f() + "&");
        if (tVar.z() != null) {
            stringBuffer.append("resource_type=" + tVar.z() + "&");
        }
        if (!TextUtils.isEmpty(tVar.i())) {
            stringBuffer.append("endcard_url=" + tVar.i() + "&");
        }
        stringBuffer.append("type=" + tVar.h());
        return stringBuffer.toString();
    }

    public static String e(t tVar) {
        if (tVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + tVar.p() + "&");
        stringBuffer.append("cid=" + tVar.d() + "&");
        stringBuffer.append("unit_id=" + tVar.E() + "&");
        stringBuffer.append("network_type=" + tVar.s() + "&");
        stringBuffer.append("mraid_type=" + tVar.r() + "&");
        stringBuffer.append("rid_n=" + tVar.x() + "&");
        StringBuilder sb = new StringBuilder();
        sb.append("rid=");
        sb.append(tVar.w());
        stringBuffer.append(sb.toString());
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        return stringBuffer.toString();
    }

    public static String f(t tVar) {
        if (tVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + tVar.p() + "&");
        stringBuffer.append("result=" + tVar.A() + "&");
        stringBuffer.append("duration=" + tVar.g() + "&");
        stringBuffer.append("cid=" + tVar.d() + "&");
        stringBuffer.append("reason=" + tVar.v() + "&");
        stringBuffer.append("ad_type=" + tVar.a() + "&");
        stringBuffer.append("unit_id=" + tVar.E() + "&");
        stringBuffer.append("devid=" + tVar.f() + "&");
        stringBuffer.append("mraid_type=" + tVar.r() + "&");
        stringBuffer.append("network_type=" + tVar.s() + "&");
        if (!TextUtils.isEmpty(tVar.i())) {
            stringBuffer.append("endcard_url=" + tVar.i() + "&");
        }
        if (!TextUtils.isEmpty(tVar.h())) {
            stringBuffer.append("type=" + tVar.h() + "&");
        }
        if (tVar.z() != null) {
            stringBuffer.append("resource_type=" + tVar.z() + "&");
        }
        stringBuffer.append("rid_n=" + tVar.x() + "&");
        StringBuilder sb = new StringBuilder();
        sb.append("rid=");
        sb.append(tVar.w());
        stringBuffer.append(sb.toString());
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        return stringBuffer.toString();
    }

    public void c(int i) {
        this.v = i;
    }

    public String g() {
        return this.n;
    }

    public String k() {
        return this.y;
    }

    public String u() {
        return this.j;
    }

    public String x() {
        return this.s;
    }

    public static String c(t tVar) {
        if (tVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + tVar.p() + "&");
        stringBuffer.append("cid=" + tVar.d() + "&");
        stringBuffer.append("unit_id=" + tVar.E() + "&");
        stringBuffer.append("network_type=" + tVar.s() + "&");
        stringBuffer.append("rid=" + tVar.w() + "&");
        stringBuffer.append("rid_n=" + tVar.x() + "&");
        StringBuilder sb = new StringBuilder();
        sb.append("reason=");
        sb.append(tVar.v());
        stringBuffer.append(sb.toString());
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        return stringBuffer.toString();
    }

    public void g(int i) {
        this.m = i;
    }

    public void k(int i) {
        this.h = i;
    }

    public static String g(t tVar) {
        String str;
        if (tVar == null) {
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=" + tVar.p() + "&");
            stringBuffer.append("error=" + v.a(tVar.k()) + "&");
            stringBuffer.append("template_url=" + v.a(tVar.B()) + "&");
            stringBuffer.append("unit_id=" + v.a(tVar.E()) + "&");
            stringBuffer.append("cid=" + v.a(tVar.d()) + "&");
            String str2 = "";
            if (TextUtils.isEmpty(tVar.t())) {
                str = "";
            } else {
                str = "network_str=" + tVar.t() + "&";
            }
            stringBuffer.append(str);
            if (!TextUtils.isEmpty(tVar.t())) {
                str2 = "network_type=" + tVar.s();
            }
            stringBuffer.append(str2);
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(t tVar) {
        if (tVar != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=" + tVar.p() + "&");
            stringBuffer.append("cid=" + tVar.d() + "&");
            stringBuffer.append("rid=" + tVar.w() + "&");
            stringBuffer.append("rid_n=" + tVar.x() + "&");
            stringBuffer.append("unit_id=" + tVar.E() + "&");
            stringBuffer.append("reason=" + tVar.v() + "&");
            stringBuffer.append("case=" + tVar.c() + "&");
            StringBuilder sb = new StringBuilder();
            sb.append("network_type=");
            sb.append(tVar.s());
            stringBuffer.append(sb.toString());
            return stringBuffer.toString();
        }
        return "";
    }

    public t() {
        this.q = 0;
        this.I = 0;
    }

    public t(String str, int i, int i2, String str2, int i3, int i4, String str3) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.e = i;
        this.f = str3;
        this.i = i2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.j = URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.p = i3;
        this.q = i4;
    }

    public static String a(t tVar) {
        if (tVar != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=" + tVar.p() + "&");
            stringBuffer.append("cid=" + tVar.d() + "&");
            stringBuffer.append("rid=" + tVar.w() + "&");
            stringBuffer.append("rid_n=" + tVar.x() + "&");
            stringBuffer.append("unit_id=" + tVar.E() + "&");
            stringBuffer.append("network_type=" + tVar.s() + "&");
            stringBuffer.append("mraid_type=" + tVar.r() + "&");
            stringBuffer.append("platform=1");
            return stringBuffer.toString();
        }
        return "";
    }

    public t(String str, int i, int i2, int i3, int i4, String str2, int i5, String str3) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.f = str3;
        this.e = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.j = URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.q = i5;
    }

    public t(String str, int i, String str2, String str3, String str4) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.f = str4;
        this.e = i;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.j = URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.k = str3;
    }

    public t(String str, int i, int i2, String str2, int i3, String str3, int i4, String str4) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.e = i;
        this.f = str4;
        this.i = i2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.j = URLEncoder.encode(str2, com.smartdigimkt.b0.a.R1);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.m = i3;
        this.n = str3;
        this.o = i4;
    }

    public t(Context context, d dVar, int i, String str, long j, int i2) {
        this.q = 0;
        this.I = 0;
        if (i2 == 1 || i2 == 287 || i2 == 94) {
            this.d = O;
        } else if (i2 == 95) {
            this.d = R;
        }
        int iH = com.smartdigimkt.v0.n.h(context);
        this.e = iH;
        this.f = com.smartdigimkt.v0.n.a(context, iH);
        this.i = dVar.t();
        this.r = dVar.N1();
        this.s = dVar.O1();
        if (!TextUtils.isEmpty(this.j)) {
            try {
                this.j = URLEncoder.encode(dVar.r1() == null ? dVar.p0() : dVar.r1(), com.smartdigimkt.b0.a.R1);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.m = i;
        this.n = str;
        this.o = j == 0 ? dVar.t2() : j;
    }

    public t(String str, String str2, String str3, String str4, int i, String str5, int i2, String str6) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.r = str2;
        this.s = str3;
        this.t = str4;
        this.e = i;
        this.f = str6;
        this.u = str5;
        this.v = i2;
    }

    public t(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.A = str2;
        this.x = str3;
        this.B = str4;
        this.t = str5;
        this.u = str6;
        this.e = i;
        this.f = str7;
    }

    public t(String str) {
        this.q = 0;
        this.I = 0;
        this.C = str;
    }

    public t(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.m = i;
        this.n = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.E = URLEncoder.encode(str3, com.smartdigimkt.b0.a.R1);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.u = str4;
        this.t = str5;
        this.k = str6;
        this.D = str7;
        if (Integer.valueOf(str2).intValue() > com.smartdigimkt.b0.a.u2) {
            this.m = 2;
        }
    }

    public t(String str, String str2, String str3, String str4, String str5, int i) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.u = str2;
        this.r = str3;
        this.s = str4;
        this.t = str5;
        this.e = i;
    }

    public t(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6) {
        this.q = 0;
        this.I = 0;
        this.d = str;
        this.u = str2;
        this.r = str3;
        this.s = str4;
        this.t = str5;
        this.e = i;
        this.k = str6;
        this.l = i2;
    }
}
