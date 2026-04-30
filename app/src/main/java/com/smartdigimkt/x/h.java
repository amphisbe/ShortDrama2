package com.smartdigimkt.x;

import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class h {
    private static final String A = "candidate failed";
    private static final String B = "v3 params invalid";
    private static final String C = "v3 request error";
    private static final String D = "v3 time out";
    private static final String E = "v3 response error";
    private static final String F = "video download error";
    private static final String G = "big template download error";
    private static final String H = "template download error";
    private static final String I = "endcard template download error";
    private static final String J = "big template render error";
    private static final String K = "template render error";
    private static final String L = " isready false error";
    private static final String M = " load time out error";
    private static final String N = " no fill";
    private static final String O = "current unit is loading";
    private static final String P = "app already install";
    private static final String Q = "adn no offer fill";
    private static final String R = "ad over cap ";
    private static final String S = " unknown error";
    private static final String T = "load exception";
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 4;
    public static final int m = 5;
    public static final int n = 6;
    public static final int o = 7;
    public static final int p = 8;
    public static final int q = 9;
    public static final int r = 10;
    public static final int s = 11;
    public static final int t = 15;
    public static final int u = 16;
    public static final int v = 18;
    public static final int w = 17;
    public static final int x = 19;
    public static final int y = 20;
    public static final int z = 21;
    private String a;
    private int b;
    private String c;
    private int d;
    private Map<String, String> e;
    private String f;
    private int g = -1;

    public h(int i2, String str, Map<String, String> map) {
        this.b = i2;
        this.c = str;
        this.e = map;
        g();
    }

    public String a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }

    public void c(int i2) {
        this.b = i2;
    }

    private void g() {
        try {
            switch (this.b) {
                case 0:
                    this.a = B;
                    break;
                case 1:
                    this.a = C;
                    break;
                case 2:
                    this.a = D;
                    break;
                case 3:
                    this.a = E;
                    break;
                case 4:
                    this.a = F;
                    break;
                case 5:
                    this.a = G;
                    break;
                case 6:
                    this.a = H;
                    break;
                case 7:
                    this.a = I;
                    break;
                case 8:
                    this.a = J;
                    break;
                case 9:
                    this.a = K;
                    break;
                case 10:
                    this.a = M;
                    break;
                case 11:
                    this.a = N;
                    break;
                case 15:
                    this.a = L;
                    break;
                case 16:
                    this.a = O;
                    break;
                case 17:
                    this.a = Q;
                    break;
                case 18:
                    this.a = P;
                    break;
                case 19:
                    this.a = R;
                    break;
                case 20:
                    this.a = T;
                    break;
                case 21:
                    this.a = A;
                    break;
            }
        } catch (Exception unused) {
            this.a = S;
        }
    }

    public void a(String str) {
        this.f = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public int c() {
        return this.d;
    }

    public Map<String, String> d() {
        return this.e;
    }

    public int e() {
        return this.b;
    }

    public String f() {
        return this.c;
    }

    public void a(int i2) {
        this.g = i2;
    }

    public void b(int i2) {
        this.d = i2;
    }

    public h(int i2, String str, boolean z2) {
        this.b = 0;
        if (z2) {
            if (i2 == 200) {
                this.b = 4;
            } else if (i2 == 201) {
                this.b = 7;
            } else if (i2 == 203) {
                this.b = 6;
            } else if (i2 == 205) {
                this.b = 5;
            }
        }
        this.c = str;
        g();
    }

    public h(int i2, String str) {
        this.b = i2;
        this.c = str;
        g();
    }
}
