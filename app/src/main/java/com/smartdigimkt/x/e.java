package com.smartdigimkt.x;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class e implements Serializable, com.smartdigimkt.w1.a {
    private static final String F = "e";
    private static final long G = 1;
    public static final String H = "a";
    public static final String I = "pv_urls";
    public static final String J = "parent_session_id";
    public static final String K = "ad_type";
    public static final String L = "unit_size";
    public static final String M = "html_url";
    public static final String N = "only_impression_url";
    public static final String O = "ads";
    public static final String P = "template";
    public static final String Q = "frames";
    public static final String R = "end_screen_url";
    public static final String S = "jm_do";
    public static final String T = "rks";
    public static final String U = "vcn";
    public static final String V = "token_r";
    public static final String W = "encrypt_p";
    public static final String X = "irlfa";
    public static final String Y = "tk_tcp_port";
    public static final String Z = "csp";
    public static final String a0 = "do";
    public static final String b0 = "sh";
    public static final String c0 = "ia_icon";
    public static final String d0 = "ia_rst";
    public static final String e0 = "ia_url";
    public static final String f0 = "ia_ori";
    public static final String g0 = "ia_all_ext1";
    public static final String h0 = "ia_all_ext2";
    public static final String i0 = "cam_tpl_url";
    public static final String j0 = "cam_html";
    public static final String k0 = "cam_tpl_url";
    public static final String l0 = "cam_html";
    public static final String m0 = "nscpt";
    public static final String n0 = "mof_template_url";
    public static final String o0 = "mof_tplid";
    public static final String p0 = "req_ext_data";
    public static final String q0 = "replace_tmp";
    private int A;
    private int B;
    private int D;
    private String E;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private int i;
    private String j;
    private String k;
    private String l;
    private String m;
    private int n;
    private String o;
    private String p;
    private String q;
    public ArrayList<d> r;
    private int s;
    private List<com.smartdigimkt.f1.m> t;
    private HashMap<String, String> v;
    private HashMap<String, String> w;
    private String x;
    private String y;
    private String z;
    private String a = "";
    private StringBuffer u = new StringBuffer();
    private String C = "";

    public void a(HashMap<String, String> map) {
        this.w = map;
    }

    public void b(int i) {
        this.i = i;
    }

    public String c() {
        return this.c;
    }

    public void d(String str) {
        this.b = str;
    }

    public String e() {
        return this.b;
    }

    public void f(String str) {
        this.d = str;
    }

    public String g() {
        return this.e;
    }

    public String h() {
        return this.d;
    }

    public void i(String str) {
        this.C = str;
    }

    public String j() {
        return this.y;
    }

    public void k(String str) {
        this.j = str;
    }

    public void l(String str) {
        this.k = str;
    }

    public void m(String str) {
        this.f = str;
    }

    public void n(String str) {
        this.h = str;
    }

    public void o(String str) {
        this.a = str;
    }

    public String p() {
        return this.f;
    }

    public int q() {
        return this.i;
    }

    public int r() {
        return this.g;
    }

    public String s() {
        return this.h;
    }

    public int t() {
        return this.D;
    }

    public String A() {
        return this.l;
    }

    public String B() {
        return this.z;
    }

    public int C() {
        return this.s;
    }

    public int D() {
        int i = this.B;
        if (i == 1) {
            return i;
        }
        return 0;
    }

    public String E() {
        return this.o;
    }

    public int F() {
        int i = this.A;
        if (i > 1) {
            return i;
        }
        return 1;
    }

    public void a(List<com.smartdigimkt.f1.m> list) {
        this.t = list;
    }

    public void b(HashMap<String, String> map) {
        this.v = map;
    }

    public void c(String str) {
        this.c = str;
    }

    public void d(int i) {
        this.D = i;
    }

    public void e(String str) {
        this.e = str;
    }

    public void f(int i) {
        this.B = i;
    }

    public void g(int i) {
        this.A = i;
    }

    public void h(String str) {
        this.y = str;
    }

    public String i() {
        return this.x;
    }

    public void j(String str) {
        this.p = str;
    }

    public String k() {
        return this.C;
    }

    public HashMap<String, String> l() {
        return this.w;
    }

    public String m() {
        return this.p;
    }

    public String n() {
        return this.j;
    }

    public String o() {
        return this.k;
    }

    public void p(String str) {
        this.q = str;
    }

    public void q(String str) {
        this.m = str;
    }

    public void r(String str) {
        this.l = str;
    }

    public void s(String str) {
        this.z = str;
    }

    public void t(String str) {
        this.o = str;
    }

    public List<com.smartdigimkt.f1.m> u() {
        return this.t;
    }

    public String v() {
        return this.a;
    }

    public String w() {
        return this.q;
    }

    public String x() {
        return this.m;
    }

    public String y() {
        try {
            if (!TextUtils.isEmpty(this.E)) {
                return this.E;
            }
            if (TextUtils.isEmpty(this.q)) {
                return "";
            }
            Uri uri = Uri.parse(this.q);
            if (uri != null) {
                this.E = uri.getQueryParameter("k");
            }
            return this.E;
        } catch (Exception unused) {
            return "";
        }
    }

    public HashMap<String, String> z() {
        return this.v;
    }

    public void a(int i) {
        this.n = i;
    }

    public String b() {
        StringBuffer stringBuffer = this.u;
        if (stringBuffer != null && stringBuffer.length() > 0) {
            return this.u.toString();
        }
        try {
            String strY = com.smartdigimkt.n8.c.y();
            String strQ = com.smartdigimkt.n8.c.q(com.smartdigimkt.m6.b.p().k());
            String strP = com.smartdigimkt.n8.c.p(com.smartdigimkt.m6.b.p().k());
            String strValueOf = String.valueOf(com.smartdigimkt.v0.n.h(com.smartdigimkt.m6.b.p().k()));
            String str = com.smartdigimkt.v0.n.g(com.smartdigimkt.m6.b.p().k()) + "x" + com.smartdigimkt.v0.n.f(com.smartdigimkt.m6.b.p().k());
            StringBuffer stringBuffer2 = this.u;
            stringBuffer2.append(d());
            stringBuffer2.append("|");
            stringBuffer2.append(a("1"));
            stringBuffer2.append("|");
            stringBuffer2.append(a(Build.VERSION.RELEASE));
            stringBuffer2.append("|");
            stringBuffer2.append(a(com.smartdigimkt.f1.b.a));
            stringBuffer2.append("|");
            stringBuffer2.append(a(com.smartdigimkt.n8.c.D()));
            stringBuffer2.append("|");
            stringBuffer2.append(a(str));
            stringBuffer2.append("|");
            stringBuffer2.append(a(Integer.valueOf(com.smartdigimkt.v0.n.p(com.smartdigimkt.u.a.f().d()))));
            stringBuffer2.append("|");
            stringBuffer2.append(a(com.smartdigimkt.n8.c.o(com.smartdigimkt.u.a.f().d())));
            stringBuffer2.append("|");
            stringBuffer2.append(a(strValueOf));
            stringBuffer2.append("|");
            stringBuffer2.append(a(strP));
            stringBuffer2.append(a(strQ));
            stringBuffer2.append("|");
            stringBuffer2.append(a("at_device1"));
            stringBuffer2.append("|");
            stringBuffer2.append(a("at_device2"));
            stringBuffer2.append("|");
            stringBuffer2.append(a(com.smartdigimkt.n8.c.a(com.smartdigimkt.m6.b.p().k())));
            stringBuffer2.append("|");
            stringBuffer2.append(a(strY));
            stringBuffer2.append("|");
            stringBuffer2.append(a(""));
            stringBuffer2.append("|");
            stringBuffer2.append(a(com.smartdigimkt.n8.c.I()));
            stringBuffer2.append("|");
            stringBuffer2.append(a(""));
            stringBuffer2.append("|");
            stringBuffer2.append("");
            stringBuffer2.append("|");
            stringBuffer2.append(a(""));
            stringBuffer2.append("|");
            stringBuffer2.append(a(com.smartdigimkt.m6.b.p().r() + "," + com.smartdigimkt.m6.b.p().h()));
            stringBuffer2.append("|");
            this.u = stringBuffer2;
            com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
            if (cVarB != null) {
                return cVarB.fillCDataParam(this.u.toString());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        String string = this.u.toString();
        string.replaceAll("at_device1", "");
        string.replaceAll("at_device2", "");
        return string;
    }

    public void c(int i) {
        this.g = i;
    }

    public int d() {
        return this.n;
    }

    public void e(int i) {
        this.s = i;
    }

    public ArrayList<d> f() {
        return this.r;
    }

    public void g(String str) {
        this.x = str;
    }

    public void a(ArrayList<d> arrayList) {
        this.r = arrayList;
    }

    private Object a(Object obj) {
        return obj == null ? "" : obj;
    }

    public static e a(JSONObject jSONObject) {
        return a(jSONObject, "");
    }

    public static e a(JSONObject jSONObject, String str) {
        String str2;
        int i;
        ArrayList arrayList;
        String str3 = "ads";
        String str4 = "template";
        String str5 = "parent_session_id";
        String str6 = "a";
        String str7 = "only_impression_url";
        String str8 = "html_url";
        if (jSONObject != null) {
            try {
                e eVar = new e();
                try {
                    String strOptString = jSONObject.optString("rks");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        Iterator<String> itKeys = jSONObject2.keys();
                        HashMap<String, String> map = new HashMap<>();
                        while (itKeys != null && itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject2.optString(next));
                        }
                        eVar.b(map);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put("encrypt_p", "");
                        map2.put("irlfa", "");
                        eVar.a(map2);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("req_ext_data");
                    int iOptInt = jSONObject.optInt("nscpt", 1);
                    String strOptString2 = jSONObject.optString("mof_template_url", "");
                    int iOptInt2 = jSONObject.optInt("mof_tplid", 0);
                    String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "";
                    new JSONArray();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pv_urls");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        str2 = string;
                        i = iOptInt;
                        arrayList = null;
                    } else {
                        str2 = string;
                        ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                        i = iOptInt;
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            arrayList2.add(jSONArrayOptJSONArray.getString(i2));
                        }
                        arrayList = arrayList2;
                    }
                    com.smartdigimkt.w.a.a().a(jSONObject.optJSONObject("replace_tmp"), true);
                    eVar.r(jSONObject.optString("a"));
                    eVar.q(jSONObject.optString("parent_session_id"));
                    eVar.a(jSONObject.optInt("ad_type"));
                    eVar.t(jSONObject.optString("unit_size"));
                    eVar.j(jSONObject.optString("html_url"));
                    eVar.p(jSONObject.optString("only_impression_url"));
                    eVar.e(jSONObject.optInt("template"));
                    eVar.d(jSONObject.optInt("jm_do"));
                    eVar.m(jSONObject.optString("ia_icon"));
                    eVar.c(jSONObject.optInt("ia_rst"));
                    eVar.n(jSONObject.optString("ia_url"));
                    eVar.b(jSONObject.optInt("ia_ori"));
                    eVar.k(jSONObject.optString("ia_all_ext1"));
                    eVar.l(jSONObject.optString("ia_all_ext2"));
                    eVar.g(jSONObject.optInt("vcn"));
                    eVar.f(jSONObject.optInt("token_r"));
                    eVar.i(jSONObject.optString("encrypt_p"));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ads");
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("frames");
                    String str9 = "parse campaign error ,campaign is null";
                    String str10 = "end_screen_url";
                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                        ArrayList arrayList3 = new ArrayList();
                        int i3 = 0;
                        while (i3 < jSONArrayOptJSONArray3.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(i3);
                            int i4 = i3;
                            JSONArray jSONArray = jSONObjectOptJSONObject2.getJSONArray(str3);
                            String str11 = str3;
                            ArrayList arrayList4 = new ArrayList();
                            String str12 = str4;
                            JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                            int i5 = 0;
                            while (i5 < jSONArray.length()) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i5);
                                JSONArray jSONArray2 = jSONArrayOptJSONArray3;
                                String strOptString3 = jSONObject.optString(str7);
                                String str13 = str9;
                                String strOptString4 = jSONObject.optString(str8);
                                int i6 = i5;
                                String str14 = str10;
                                String strOptString5 = jSONObject.optString(str14);
                                JSONArray jSONArray3 = jSONArray;
                                String str15 = str2;
                                String str16 = str7;
                                ArrayList arrayList5 = arrayList3;
                                int i7 = i;
                                JSONObject jSONObject4 = jSONObject3;
                                String str17 = str6;
                                String str18 = str8;
                                String str19 = strOptString2;
                                ArrayList arrayList6 = arrayList;
                                int i8 = i4;
                                String str20 = str5;
                                d dVarA = d.a(jSONObjectOptJSONObject3, strOptString3, strOptString4, strOptString5, false, eVar, str);
                                if (dVarA != null) {
                                    dVarA.X(eVar.s());
                                    dVarA.O(eVar.q());
                                    dVarA.P(eVar.r());
                                    dVarA.W(eVar.p());
                                    dVarA.p(jSONObject.optInt("ad_type"));
                                    dVarA.Q(jSONObject.optString("ia_ext1"));
                                    dVarA.R(jSONObject.optString("ia_ext2"));
                                    dVarA.s0(eVar.F());
                                    dVarA.o0(eVar.D());
                                    dVarA.K(eVar.k());
                                    dVarA.T(iOptInt2);
                                    dVarA.c0(str19);
                                    dVarA.U(i7);
                                    dVarA.b(arrayList6);
                                    dVarA.o0(str15);
                                    arrayList4.add(dVarA);
                                } else {
                                    eVar.o(str13);
                                }
                                str2 = str15;
                                str7 = str16;
                                str9 = str13;
                                strOptString2 = str19;
                                str8 = str18;
                                str5 = str20;
                                jSONArrayOptJSONArray3 = jSONArray2;
                                jSONArray = jSONArray3;
                                str10 = str14;
                                arrayList3 = arrayList5;
                                jSONObject3 = jSONObject4;
                                i4 = i8;
                                arrayList = arrayList6;
                                str6 = str17;
                                i = i7;
                                i5 = i6 + 1;
                            }
                            ArrayList arrayList7 = arrayList3;
                            int i9 = i;
                            String str21 = str6;
                            ArrayList arrayList8 = arrayList;
                            int i10 = i4;
                            String str22 = str5;
                            com.smartdigimkt.f1.m mVar = new com.smartdigimkt.f1.m();
                            mVar.a(jSONObject.optString(str22));
                            mVar.b(jSONObject.optString(str21));
                            mVar.a(arrayList4);
                            mVar.a(jSONObject3.optInt(str12));
                            arrayList7.add(mVar);
                            i3 = i10 + 1;
                            str2 = str2;
                            str7 = str7;
                            i = i9;
                            arrayList = arrayList8;
                            strOptString2 = strOptString2;
                            str6 = str21;
                            str8 = str8;
                            str4 = str12;
                            str9 = str9;
                            str5 = str22;
                            arrayList3 = arrayList7;
                            str3 = str11;
                            jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                            str10 = str10;
                        }
                        eVar.a((List<com.smartdigimkt.f1.m>) arrayList3);
                    } else {
                        String str23 = str2;
                        String str24 = "only_impression_url";
                        String str25 = "html_url";
                        String str26 = "end_screen_url";
                        ArrayList arrayList9 = arrayList;
                        int i11 = i;
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            ArrayList<d> arrayList10 = new ArrayList<>();
                            int i12 = 0;
                            while (i12 < jSONArrayOptJSONArray2.length()) {
                                JSONArray jSONArray4 = jSONArrayOptJSONArray2;
                                String str27 = str24;
                                str24 = str27;
                                String str28 = str25;
                                String str29 = str26;
                                str25 = str28;
                                str26 = str29;
                                d dVarA2 = d.a(jSONArray4.optJSONObject(i12), jSONObject.optString(str27), jSONObject.optString(str28), jSONObject.optString(str29), false, eVar, str);
                                if (dVarA2 != null) {
                                    dVarA2.T(iOptInt2);
                                    dVarA2.c0(strOptString2);
                                    dVarA2.U(i11);
                                    dVarA2.b(arrayList9);
                                    dVarA2.o0(str23);
                                    dVarA2.s0(eVar.F());
                                    dVarA2.o0(eVar.D());
                                    dVarA2.K(eVar.k());
                                    arrayList10.add(dVarA2);
                                } else {
                                    eVar.o("parse campaign error ,campaign is null");
                                }
                                i12++;
                                jSONArrayOptJSONArray2 = jSONArray4;
                            }
                            eVar.a(arrayList10);
                        }
                    }
                } catch (Exception unused) {
                }
                return eVar;
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public static e b(JSONObject jSONObject) {
        return b(jSONObject, "");
    }

    public static e b(JSONObject jSONObject, String str) {
        return a(jSONObject, str);
    }

    public static e b(String str) {
        try {
            return a(new JSONObject(str), "");
        } catch (Throwable unused) {
            return null;
        }
    }
}
