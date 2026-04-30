package com.bytedance.sdk.openadsdk.mediation.pFY;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY {
    private String ax;
    private String cHk;
    private String gb;
    private String gq;
    private int jK;
    private String pFY;

    public pFY gb(String str) {
        this.gq = str;
        return this;
    }

    public pFY ax(String str) {
        this.pFY = str;
        return this;
    }

    public pFY gb(int i) {
        this.jK = i;
        return this;
    }

    public pFY gq(String str) {
        this.ax = str;
        return this;
    }

    public pFY jK(String str) {
        this.cHk = str;
        return this;
    }

    public pFY pFY(String str) {
        this.gb = str;
        return this;
    }

    public String toString() {
        return "{mediationRit='" + this.gb + "', adnName='" + this.pFY + "', customAdnName='" + this.ax + "', adType='" + this.gq + "', errCode=" + this.jK + ", errMsg=" + this.cHk + AbstractJsonLexerKt.END_OBJ;
    }
}
