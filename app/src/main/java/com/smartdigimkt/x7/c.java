package com.smartdigimkt.x7;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c {
    private String a = "";
    private String b = "";

    public static c a() {
        return new c();
    }

    public String b() {
        return this.b;
    }

    public static c a(String str) {
        c cVar = new c();
        cVar.a = str;
        return cVar;
    }

    public void b(String str) {
        this.b = str;
    }

    public String c() {
        return this.a;
    }

    public String toString() {
        return "HttpReqEntity{urlType='" + this.a + "', interceptKey='" + this.b + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private c() {
    }

    public static c a(String str, String str2) {
        c cVar = new c();
        cVar.a = str;
        cVar.b = str2;
        return cVar;
    }
}
