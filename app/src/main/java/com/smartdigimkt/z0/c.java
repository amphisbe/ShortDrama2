package com.smartdigimkt.z0;

import android.text.TextUtils;
import com.smartdigimkt.v0.n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class c {
    public static final String k = "2000067";
    public static final String l = "2000068";
    public static final String m = "2000069";
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private int i;
    private boolean j;

    public static c b() {
        return new c();
    }

    public c a(boolean z) {
        this.j = z;
        return this;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.c;
    }

    public c g(String str) {
        this.f = str;
        return this;
    }

    public c h(String str) {
        this.b = str;
        return this;
    }

    public c a(String str) {
        this.d = str;
        return this;
    }

    public c b(String str) {
        this.a = str;
        return this;
    }

    public c c(String str) {
        this.g = str;
        return this;
    }

    public c d(String str) {
        this.c = str;
        return this;
    }

    public c e(String str) {
        this.h = str;
        return this;
    }

    public c f(String str) {
        this.e = str;
        return this;
    }

    public String g() {
        return this.h;
    }

    public String h() {
        return this.e;
    }

    public String i() {
        return this.f;
    }

    public int j() {
        return this.i;
    }

    public String k() {
        return this.b;
    }

    private c() {
    }

    public c a(int i) {
        this.i = i;
        return this;
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.b)) {
            sb.append("unit_id=");
            sb.append(this.b);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.d)) {
            sb.append("cid=");
            sb.append(this.d);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.e)) {
            sb.append("rid=");
            sb.append(this.e);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.f)) {
            sb.append("rid_n=");
            sb.append(this.f);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.g)) {
            sb.append("creative_id=");
            sb.append(this.g);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.h)) {
            sb.append("reason=");
            sb.append(this.h);
            sb.append("&");
        }
        if (this.i != 0) {
            sb.append("result=");
            sb.append(this.i);
            sb.append("&");
        }
        if (this.j) {
            sb.append("hb=1");
            sb.append("&");
        }
        sb.append("network_type=");
        sb.append(n.h(com.smartdigimkt.m6.b.p().k()));
        sb.append("&");
        if (!TextUtils.isEmpty(this.a)) {
            sb.append("key=");
            sb.append(this.a);
        }
        return sb.toString();
    }
}
