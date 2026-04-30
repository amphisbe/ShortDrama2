package com.smartdigimkt.y6;

import com.smartdigimkt.sdk.api.SDMAdConst;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    protected boolean a;
    public double b;
    protected double c;
    protected double d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    private String j;
    public int k;
    public SDMAdConst.CURRENCY l;
    public Object m;
    public double n;

    public a(boolean z, double d, String str, String str2, String str3, String str4, String str5, SDMAdConst.CURRENCY currency) {
        this.k = 1;
        this.a = z;
        this.b = d;
        this.c = d;
        this.d = d;
        this.e = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.f = str5;
        this.l = currency;
    }

    public void a(double d) {
        this.c = d;
    }

    public void b(double d) {
        this.d = d;
    }

    public void a(Object obj) {
        this.m = obj;
    }

    public String b() {
        return this.f;
    }

    public Object c() {
        return this.m;
    }

    public double d() {
        return this.b;
    }

    public String e() {
        return this.j;
    }

    public double f() {
        return this.c;
    }

    public double g() {
        return this.n;
    }

    public double h() {
        return this.d;
    }

    public boolean i() {
        return this.a;
    }

    public boolean j() {
        return this.d == this.b;
    }

    public boolean k() {
        return this.a && this.k == 1;
    }

    public void a(String str) {
        this.j = str;
    }

    public SDMAdConst.CURRENCY a() {
        return this.l;
    }

    public a(boolean z, double d, String str, String str2, SDMAdConst.CURRENCY currency) {
        this.k = 1;
        this.a = z;
        this.b = d;
        this.c = d;
        this.d = d;
        this.e = str;
        this.f = str2;
        this.l = currency;
    }

    public a(boolean z, double d, double d2, String str, String str2, SDMAdConst.CURRENCY currency) {
        this(z, d2, str, str2, currency);
        this.d = d;
    }
}
