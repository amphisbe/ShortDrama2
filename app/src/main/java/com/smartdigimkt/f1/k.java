package com.smartdigimkt.f1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class k implements Serializable, com.smartdigimkt.w1.a, com.smartdigimkt.f0.c {
    private static final long u = 1;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    private double i;
    public String k;
    private Object l;
    private String n;
    private Drawable o;
    private Drawable p;
    private r q;
    private String a = "";
    private String b = "";
    private String c = "";
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";
    private long h = 0;
    private int j = 33333;
    private int m = 1;
    private int r = 0;
    private int s = 0;
    private int t = 0;

    @Override // com.smartdigimkt.f0.c
    public void a(String str, String str2) {
    }

    public void b(r rVar) {
        this.q = rVar;
        if (TextUtils.isEmpty(k())) {
            return;
        }
        com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(k(), this);
    }

    public void c(r rVar) {
        this.q = rVar;
    }

    public void d(String str) {
        this.c = str;
    }

    public String e() {
        return this.d;
    }

    public void f(String str) {
        this.a = str;
    }

    public Drawable g() {
        return this.p;
    }

    public Drawable h() {
        return this.o;
    }

    public String i() {
        return this.f;
    }

    public String j() {
        return this.a;
    }

    public void a(r rVar) {
        this.q = rVar;
        if (TextUtils.isEmpty(i())) {
            return;
        }
        com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(i(), this);
    }

    public void c(int i) {
        if (i > 0) {
            this.j = i;
        }
    }

    public void d(int i) {
        this.m = i;
    }

    public void e(String str) {
        this.f = str;
    }

    public String f() {
        return this.c;
    }

    public void g(String str) {
        this.g = str;
    }

    public void h(String str) {
        this.b = str;
    }

    public void i(String str) {
        this.e = str;
    }

    public void j(String str) {
        this.n = str;
    }

    public String k() {
        return this.g;
    }

    public Object l() {
        return this.l;
    }

    public int m() {
        return this.j;
    }

    public String n() {
        return this.b;
    }

    public double o() {
        return this.i;
    }

    public String p() {
        return this.e;
    }

    public String q() {
        return this.n;
    }

    public long r() {
        return this.h;
    }

    public int s() {
        return this.m;
    }

    public int t() {
        return this.t;
    }

    public void c(String str) {
        this.d = str;
    }

    public int d() {
        return this.r;
    }

    public void e(int i) {
        this.t = i;
    }

    public String b() {
        return this.k;
    }

    public int c() {
        return this.s;
    }

    @Override // com.smartdigimkt.f0.c
    public void a(Bitmap bitmap, String str) {
        if (!TextUtils.isEmpty(k()) && k().equals(str) && bitmap != null) {
            a(a(bitmap));
            r rVar = this.q;
            if (rVar != null) {
                rVar.a(a(bitmap), 3);
            }
        }
        if (TextUtils.isEmpty(i()) || i() == null || !i().equals(str) || bitmap == null) {
            return;
        }
        b(a(bitmap));
        r rVar2 = this.q;
        if (rVar2 != null) {
            rVar2.a(a(bitmap), 2);
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.k = str;
    }

    public void b(int i) {
        this.r = i;
    }

    public void b(Drawable drawable) {
        this.o = drawable;
    }

    public void a(double d) {
        this.i = d;
    }

    public void a(Object obj) {
        this.l = obj;
    }

    public void a(long j) {
        this.h = j;
    }

    public void a(int i) {
        this.s = i;
    }

    private Drawable a(Bitmap bitmap) {
        return new BitmapDrawable(bitmap);
    }

    public void a(Drawable drawable) {
        this.p = drawable;
    }
}
