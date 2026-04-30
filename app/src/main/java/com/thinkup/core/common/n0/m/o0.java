package com.thinkup.core.common.n0.m;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class o0 {
    private String o = "";
    private String m = "";

    public static o0 o(String str) {
        o0 o0Var = new o0();
        o0Var.o = str;
        return o0Var;
    }

    public final String m() {
        return this.o;
    }

    private void m(String str) {
        this.m = str;
    }

    private static o0 n() {
        return new o0();
    }

    public final String toString() {
        return "HttpReqEntity{urlType='" + this.o + "', interceptKey='" + this.m + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private o0() {
    }

    public static o0 o(String str, String str2) {
        o0 o0Var = new o0();
        o0Var.o = str;
        o0Var.m = str2;
        return o0Var;
    }

    public final String o() {
        return this.m;
    }
}
