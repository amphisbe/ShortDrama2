package com.smartdigimkt.x;

import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g {
    public static final String A = "exception";
    public static final String B = "header";
    public static final String C = "content";
    public static final String D = "network_type";
    public static final String E = "rid";
    public static final String F = "key";
    public static final String G = "rid_n";
    public static final String H = "unit_id";
    public static final String I = "landing_type";
    public static final String J = "link_type";
    public static final String K = "click_time";
    public static final String L = "market_result";
    public static final String M = "2000013";
    public static final String N = "2000012";
    public static final String s = "cid";
    public static final String t = "click_type";
    public static final String u = "network_type";
    public static final String v = "network_str";
    public static final String w = "click_duration";
    public static final String x = "last_url";
    public static final String y = "type";
    public static final String z = "code";
    private int a;
    private String b;
    private String c;
    private String d;
    private String e;
    private int f;
    private String g;
    private String h;
    private String i;
    private int j;
    private int k;
    private String l;
    private int m;
    private int n;
    private String o;
    private int p;
    private String q;
    private int r;

    public g() {
    }

    public void a(int i) {
        this.k = i;
    }

    public String b() {
        return this.o;
    }

    public int c() {
        return this.k;
    }

    public void d(int i) {
        this.m = i;
    }

    public void e(int i) {
        this.n = i;
    }

    public void f(int i) {
        this.r = i;
    }

    public void g(int i) {
        this.p = i;
    }

    public void h(String str) {
        this.q = str;
    }

    public int i() {
        return this.a;
    }

    public void j(String str) {
        this.l = str;
    }

    public g(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, int i2, int i3, String str8, int i4, int i5, String str9, int i6, int i7, String str10) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = i2;
        this.k = i3;
        this.l = str8;
        this.m = i4;
        this.n = i5;
        this.o = str9;
        this.p = i6;
        this.q = str10;
        this.r = i7;
    }

    public String a() {
        return this.c;
    }

    public void b(String str) {
        this.o = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.i = str;
    }

    public void e(String str) {
        this.g = str;
    }

    public void f(String str) {
        this.h = str;
    }

    public String g() {
        return this.g;
    }

    public String h() {
        return this.h;
    }

    public void i(String str) {
        this.b = str;
    }

    public int j() {
        return this.m;
    }

    public String k() {
        return this.e;
    }

    public int l() {
        return this.n;
    }

    public int m() {
        return this.r;
    }

    public String n() {
        return this.q;
    }

    public int o() {
        return this.p;
    }

    public String p() {
        return this.b;
    }

    public int q() {
        return this.j;
    }

    public String r() {
        return this.l;
    }

    public String toString() {
        return "ClickTime [campaignId=" + this.c + ", click_duration=" + this.d + ", lastUrl=" + this.e + ", code=" + this.f + ", excepiton=" + this.g + ", header=" + this.h + ", content=" + this.i + ", type=" + this.j + ", click_type=" + this.k + "]";
    }

    public void a(String str) {
        this.c = str;
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(int i) {
        this.a = i;
    }

    public String d() {
        return this.d;
    }

    public int e() {
        return this.f;
    }

    public String f() {
        return this.i;
    }

    public void g(String str) {
        this.e = str;
    }

    public void h(int i) {
        this.j = i;
    }

    public static String a(List<g> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (g gVar : list) {
            sb.append("rid_n=" + gVar.p());
            sb.append("&cid=" + gVar.a());
            sb.append("&click_type=" + gVar.c());
            sb.append("&type=" + gVar.q());
            sb.append("&click_duration=" + gVar.d());
            sb.append("&key=2000013");
            sb.append("&unit_id=" + gVar.r());
            sb.append("&last_url=" + gVar.k());
            sb.append("&content=" + gVar.f());
            sb.append("&code=" + gVar.e());
            sb.append("&exception=" + gVar.g());
            sb.append("&header=" + gVar.h());
            sb.append("&landing_type=" + gVar.j());
            sb.append("&link_type=" + gVar.l());
            sb.append("&click_time=" + gVar.b() + IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }

    public static String a(g gVar) {
        if (gVar == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String strK = gVar.k();
        sb.append("rid_n=" + gVar.p());
        sb.append("&click_type=" + gVar.c());
        sb.append("&type=" + gVar.q());
        sb.append("&cid=" + gVar.a());
        sb.append("&click_duration=" + gVar.d());
        sb.append("&key=2000012");
        sb.append("&unit_id=" + gVar.r());
        sb.append("&last_url=" + strK);
        sb.append("&code=" + gVar.e());
        sb.append("&exception=" + gVar.g());
        sb.append("&landing_type=" + gVar.j());
        sb.append("&link_type=" + gVar.l());
        sb.append("&click_time=" + gVar.b() + IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }
}
