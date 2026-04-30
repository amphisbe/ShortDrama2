package com.thinkup.core.common.on;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class mm0 {
    private String m;
    private String n;
    private String o;
    private int o0;
    private String om;
    private int oo;

    public final String m() {
        return this.m;
    }

    public final String n() {
        return this.n;
    }

    public final String o() {
        return this.o;
    }

    public final int o0() {
        return this.o0;
    }

    private static mm0 on() {
        return new mm0();
    }

    public final void m(String str) {
        this.m = str;
    }

    public final void n(String str) {
        this.n = str;
    }

    public final void o(String str) {
        this.o = str;
    }

    public final void o0(String str) {
        this.om = str;
    }

    public final String om() {
        return this.om;
    }

    public final int oo() {
        return this.oo;
    }

    public final String toString() {
        return "EcpmEncDecInfo{uniqueId='" + this.o + "', ecpmEncryptInfo='" + this.m + "', ecpmEncPubKey='" + this.n + "', ecpmDecPvtKeyServerId=" + this.o0 + ", ecpmDecPvtKeyClientId=" + this.oo + ", ecpmRmbEncryptInfo='" + this.om + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public final void m(int i) {
        this.oo = i;
    }

    public final void o(int i) {
        this.o0 = i;
    }
}
