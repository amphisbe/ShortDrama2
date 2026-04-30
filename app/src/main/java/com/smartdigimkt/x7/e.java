package com.smartdigimkt.x7;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e {
    private String a;
    private int b;
    private long c;
    private boolean d;
    private int e;
    private Object f;

    public static e a() {
        return new e();
    }

    public int b() {
        return this.b;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(int i) {
        this.e = i;
    }

    public Object c() {
        return this.f;
    }

    public int d() {
        return this.e;
    }

    public long e() {
        return this.c;
    }

    public String f() {
        return this.a;
    }

    public boolean g() {
        return this.d;
    }

    public String toString() {
        return "HttpRespEntity{urlKey='" + this.a + "', statusCode=" + this.b + ", reqNextTime=" + this.c + ", isIntercept=" + this.d + ", interceptStatusCode=" + this.e + ", interceptResult=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }

    private e() {
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(long j) {
        this.c = j;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void a(Object obj) {
        this.f = obj;
    }
}
