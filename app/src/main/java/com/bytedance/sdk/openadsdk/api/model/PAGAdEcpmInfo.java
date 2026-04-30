package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PAGAdEcpmInfo {
    private String Czi;
    private String Is;
    private String LQ;
    private String Ofk;
    private String Rct;
    private String ax;
    private int cHk;
    private String gb;
    private String gq;
    private String id;
    private String jK;
    private String pFY;

    public String getABTest() {
        return this.Rct;
    }

    public String getAdFormat() {
        return this.ax;
    }

    public String getAdUnit() {
        return this.pFY;
    }

    public String getAdnName() {
        return this.jK;
    }

    public int getBiddingType() {
        return this.cHk;
    }

    public String getCountry() {
        return this.gb;
    }

    public String getCpm() {
        return this.Ofk;
    }

    public String getCurrency() {
        return this.Czi;
    }

    public String getPlacement() {
        return this.gq;
    }

    public String getPrecision() {
        return this.LQ;
    }

    public String getRevenue() {
        return this.id;
    }

    public String getSegmentID() {
        return this.Is;
    }

    public PAGAdEcpmInfo(String str, String str2, String str3, String str4, String str5, int i, String str6, double d, String str7, String str8, String str9) {
        this.Ofk = "";
        this.id = "";
        this.LQ = "";
        this.Is = "";
        this.Rct = "";
        this.gb = str;
        this.pFY = str2;
        this.ax = str3;
        this.gq = str4;
        this.jK = str5;
        this.cHk = i;
        this.Czi = str6;
        this.Ofk = String.valueOf(d);
        this.id = String.valueOf(d / 1000.0d);
        this.LQ = str7;
        this.Is = str8;
        this.Rct = str9;
    }
}
