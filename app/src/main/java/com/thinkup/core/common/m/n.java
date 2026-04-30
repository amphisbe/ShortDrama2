package com.thinkup.core.common.m;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class n {
    private long m;
    private boolean n;
    private String o;
    private String o0;
    private String om;
    private boolean oo;

    private n(String str, String str2, boolean z, long j, boolean z2) {
        this(str, str2, z, j, z2, null);
    }

    private n(String str, String str2, boolean z, long j, boolean z2, String str3) {
        this.o = str;
        this.om = str2;
        this.oo = z;
        this.m = j;
        this.n = z2;
        this.o0 = str3;
    }

    private String m() {
        return this.o;
    }

    private long n() {
        return this.m;
    }

    private boolean o0() {
        return this.n;
    }

    private String om() {
        return this.om;
    }

    private String oo() {
        return this.o0;
    }

    public final boolean o() {
        return this.oo;
    }

    public final String toString() {
        return "ApkInspectResult{pkgName='" + this.o + "', inspectTime=" + this.m + ", inspectResult=" + this.n + ", appVersion='" + this.o0 + "', isRealTimeInspect=" + this.oo + ", uploadKey='" + this.om + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
