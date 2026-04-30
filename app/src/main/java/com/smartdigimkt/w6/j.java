package com.smartdigimkt.w6;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class j {
    private int a;
    private String b;
    private long c;
    private int d;
    private int e;

    public j() {
    }

    public void a(String str) {
        this.b = str;
    }

    public long b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public j(int i, String str) {
        this.a = i;
        this.b = str;
        this.d = 0;
        this.e = 0;
        this.c = -1L;
    }

    public void a(long j) {
        this.c = j;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(int i) {
        this.a = i;
    }

    public int d() {
        return this.a;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return "unitId:" + e() + ",showCount:" + c() + ",clickCount:" + a() + ",expireTime:" + b();
    }

    public int a() {
        return this.e;
    }

    public void a(int i) {
        this.e = i;
    }
}
