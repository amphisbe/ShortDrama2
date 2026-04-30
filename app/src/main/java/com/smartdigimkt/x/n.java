package com.smartdigimkt.x;

import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class n {
    public static final String k = "key";
    public static final String l = "time";
    public static final String m = "ad_source_id";
    public static final String n = "num";
    public static final String o = "unit_id";
    public static final String p = "fb";
    public static final String q = "timeout";
    public static final String r = "network_type";
    public static final String s = "network_str";
    public static final String t = "2000006";
    public static final String u = "hb";
    private int a;
    private String b;
    private int c;
    private String d;
    private int e;
    private int f;
    private int g;
    private String h;
    private int i;
    private String j;

    public n(int i, String str, int i2, String str2, int i3, int i4, int i5) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.e;
    }

    public void c(int i) {
        this.i = i;
    }

    public void d(String str) {
        this.d = str;
    }

    public void e(int i) {
        this.c = i;
    }

    public int f() {
        return this.c;
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.e = i;
    }

    public void c(String str) {
        this.b = str;
    }

    public void d(int i) {
        this.g = i;
    }

    public int e() {
        return this.g;
    }

    public void f(int i) {
        this.f = i;
    }

    public String g() {
        return this.b;
    }

    public int h() {
        return this.f;
    }

    public String i() {
        return this.d;
    }

    public int j() {
        return this.i;
    }

    public void a(String str) {
        this.j = str;
    }

    public void b(String str) {
        this.h = str;
    }

    public String c() {
        return this.j;
    }

    public String d() {
        return this.h;
    }

    public static String a(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            stringBuffer.append("ad_source_id=" + nVar.a());
            stringBuffer.append("&time=" + nVar.g());
            stringBuffer.append("&num=" + nVar.f());
            stringBuffer.append("&unit_id=" + nVar.i());
            stringBuffer.append("&key=2000006");
            stringBuffer.append("&fb=" + nVar.b());
            if (nVar.j() == 1) {
                stringBuffer.append("&hb=1");
            }
            stringBuffer.append("&timeout=" + nVar.h() + IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuffer.toString();
    }

    public n() {
    }
}
