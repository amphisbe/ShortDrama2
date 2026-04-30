package com.bytedance.sdk.openadsdk.mediation.pFY;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq {
    private int Czi;
    private String Is;
    private String LQ;
    private String Ofk;
    private String Rct;
    private String ax;
    private String cHk;
    private int gb;
    private String gq;
    private String id;
    private String jK;
    private String pFY;

    public void Czi(String str) {
        this.id = str;
    }

    public void ax(String str) {
        this.gq = str;
    }

    public void cHk(String str) {
        this.Ofk = str;
    }

    public void gb(String str) {
        this.pFY = str;
    }

    public void gq(String str) {
        this.cHk = str;
    }

    public void jK(String str) {
        this.jK = str;
    }

    public void pFY(String str) {
        this.ax = str;
    }

    public String Czi() {
        return this.Rct;
    }

    public void LQ(String str) {
        this.Rct = str;
    }

    public void Ofk(String str) {
        this.LQ = str;
    }

    public String ax() {
        return this.cHk;
    }

    public String cHk() {
        return this.Is;
    }

    public void gb(int i) {
        this.gb = i;
    }

    public int gq() {
        return this.Czi;
    }

    public void id(String str) {
        this.Is = str;
    }

    public String jK() {
        return this.LQ;
    }

    public String pFY() {
        return TextUtils.isEmpty(this.ax) ? this.pFY : this.ax;
    }

    public String toString() {
        return "{mSdkNum='" + this.gb + "', mSlotId='" + this.gq + "', mLevelTag='" + this.jK + "', mEcpm=" + this.cHk + ", mReqBiddingType=" + this.Czi + "', mRequestId=" + this.id + AbstractJsonLexerKt.END_OBJ;
    }

    public String gb() {
        return this.gq;
    }

    public void pFY(int i) {
        this.Czi = i;
    }
}
