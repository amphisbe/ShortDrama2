package com.smartdigimkt.r6;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b {
    private String a;
    private long b;
    private boolean c;
    private String d;
    private boolean e;
    private String f;

    public b(String str, String str2, boolean z, long j, boolean z2) {
        this(str, str2, z, j, z2, null);
    }

    public b(String str, String str2, boolean z, long j, boolean z2, String str3) {
        this.a = str;
        this.f = str2;
        this.e = z;
        this.b = j;
        this.c = z2;
        this.d = str3;
    }

    public String a() {
        return this.d;
    }

    public boolean b() {
        return this.c;
    }

    public long c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.f;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "ApkInspectResult{pkgName='" + this.a + "', inspectTime=" + this.b + ", inspectResult=" + this.c + ", appVersion='" + this.d + "', isRealTimeInspect=" + this.e + ", uploadKey='" + this.f + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
