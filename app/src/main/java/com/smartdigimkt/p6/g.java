package com.smartdigimkt.p6;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class g {
    private String a;
    private String b;
    private String c;
    private int d;
    private String e;

    public String a() {
        return TextUtils.isEmpty(this.b) ? "" : this.b;
    }

    public String b() {
        return TextUtils.isEmpty(this.e) ? "" : this.e;
    }

    public String c() {
        return TextUtils.isEmpty(this.c) ? "" : this.c;
    }

    public String d() {
        return TextUtils.isEmpty(this.a) ? "" : this.a;
    }

    public int e() {
        return this.d;
    }

    public String toString() {
        return "AdxOfferTrackingRecordBean{placementId='" + this.a + "', dspId='" + this.b + "', offerId='" + this.c + "', tkType=" + this.d + ", extraInfo='" + this.e + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void a(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public void d(String str) {
        this.a = str;
    }

    public void a(int i) {
        this.d = i;
    }
}
