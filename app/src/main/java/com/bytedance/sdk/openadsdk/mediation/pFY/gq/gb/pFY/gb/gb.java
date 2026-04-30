package com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY.gb;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    private final String ax;
    private final String gb;
    private final String gq;
    private final String jK;
    private final String pFY;

    public gb() {
        this.ax = "";
        this.gb = "";
        this.pFY = "";
        this.gq = "";
        this.jK = "";
    }

    public boolean ax() {
        return TextUtils.equals(this.jK, "1");
    }

    public String gb() {
        return this.ax;
    }

    public String pFY() {
        return this.gq;
    }

    public String toString() {
        return "GMCustomInitConfig{mAppId='" + this.gb + "', mAppKey='" + this.pFY + "', mADNName='" + this.ax + "', mAdnInitClassName='" + this.gq + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public gb(String str, String str2, String str3, String str4, String str5) {
        this.ax = str;
        this.gb = str2;
        this.pFY = str3;
        this.gq = str4;
        this.jK = str5;
    }
}
