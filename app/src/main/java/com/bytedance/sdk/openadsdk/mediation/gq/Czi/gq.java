package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class gq {
    protected String ax;
    private boolean cHk;
    protected String gb;
    protected String gq;
    protected int jK;
    protected String pFY;

    public int Czi() {
        return this.jK;
    }

    public boolean LQ() {
        return this.jK == 2;
    }

    public boolean Ofk() {
        int i = this.jK;
        return i == 1 || i == 2;
    }

    public String ax() {
        return this.pFY;
    }

    public String cHk() {
        return this.gq;
    }

    public boolean gb() {
        return this.cHk;
    }

    public String gq() {
        if (TextUtils.isEmpty(this.pFY)) {
            return this.gb;
        }
        return this.gb + "_" + this.pFY;
    }

    public boolean id() {
        return this.jK == 1;
    }

    public String jK() {
        return this.ax;
    }

    public String pFY() {
        return this.gb;
    }

    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.gb + "', showRulesVersion='" + this.ax + "', timingMode=" + this.jK + AbstractJsonLexerKt.END_OBJ;
    }

    public gq(String str, String str2, String str3, String str4, int i) {
        this.gb = str;
        this.ax = str3;
        this.jK = i;
        this.pFY = str2;
        this.cHk = !TextUtils.isEmpty(str2);
        this.gq = str4;
    }
}
