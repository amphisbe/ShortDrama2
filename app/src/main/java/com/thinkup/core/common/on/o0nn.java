package com.thinkup.core.common.on;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class o0nn {
    public String m;
    public int n;
    public String o;
    private final String o0;
    private final o0mm om;
    private final double oo;

    public final void o(double d) {
        o0mm o0mmVar = this.om;
        if (o0mmVar != null) {
            o0mmVar.nmn(2);
            this.om.mm(d);
        }
    }

    private String n() {
        return this.o;
    }

    private String o0() {
        return this.m;
    }

    private int oo() {
        return this.n;
    }

    public final String m() {
        return this.o0;
    }

    public String toString() {
        return "{channelId='" + this.o + "', bidType='" + this.o0 + "', price=" + this.oo + ", adnPlacementId='" + this.m + "', filterType=" + this.n + AbstractJsonLexerKt.END_OBJ;
    }

    public o0nn(int i, String str, String str2, double d, String str3, o0mm o0mmVar) {
        this.n = i;
        this.o = str;
        this.m = str3;
        this.oo = d;
        this.o0 = str2;
        this.om = o0mmVar;
    }

    public final void o(String str) {
        o0mm o0mmVar = this.om;
        if (o0mmVar != null) {
            o0mmVar.o00(str);
        }
    }

    public final double o() {
        return this.oo;
    }
}
