package com.smartdigimkt.l8;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c {
    private String a;
    private String b;
    private String c;
    private int d;
    private int e;
    private String f;

    public static c a() {
        return new c();
    }

    public void b(String str) {
        this.b = str;
    }

    public int c() {
        return this.d;
    }

    public void d(String str) {
        this.a = str;
    }

    public void a(String str) {
        this.c = str;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(String str) {
        this.f = str;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        return this.a;
    }

    public String toString() {
        return "EcpmEncDecInfo{uniqueId='" + this.a + "', ecpmEncryptInfo='" + this.b + "', ecpmEncPubKey='" + this.c + "', ecpmDecPvtKeyServerId=" + this.d + ", ecpmDecPvtKeyClientId=" + this.e + ", ecpmRmbEncryptInfo='" + this.f + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void a(int i) {
        this.e = i;
    }

    public int b() {
        return this.e;
    }
}
