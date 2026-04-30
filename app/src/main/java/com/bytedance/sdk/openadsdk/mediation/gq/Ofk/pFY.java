package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import com.bytedance.sdk.openadsdk.mediation.pFY.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    private String Czi;
    private int LQ;
    private String Ofk;
    private int ax;
    private int cHk;
    private String id;
    private String pFY;
    private int gq = 1;
    private int jK = 0;
    public int gb = 0;
    private boolean Is = false;
    private double Rct = -1.0d;
    private String Db = "0";
    private String pn = "";

    public static com.bytedance.sdk.openadsdk.mediation.pFY.ax gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null) {
            return null;
        }
        ax.gb gbVar = new ax.gb();
        gbVar.gb(axVar.fw(), axVar.BPf()).ax(axVar.CJb()).gq(axVar.eo()).pFY(axVar.ED()).jK(axVar.bwT()).ax(axVar.Wm()).gb(axVar.lw()).gq(axVar.lK()).cHk(axVar.rpe()).Czi(axVar.ixo()).gb(axVar.Rct()).gb(axVar.Db()).Ofk(axVar.pn()).ax(axVar.Is()).gb(axVar.Ofk()).pFY(axVar.id()).pFY(axVar.Czi()).jK(axVar.cHk()).jK(axVar.LQ()).gq(axVar.OR());
        return gbVar.gb();
    }

    public void Czi(String str) {
        this.Czi = str;
    }

    public void Ofk(String str) {
        this.pFY = str;
    }

    public void cHk(String str) {
        this.Ofk = str;
    }

    public void jK(String str) {
        this.id = str;
    }

    public void Czi(int i) {
        this.ax = i;
    }

    public boolean Dy() {
        return this.Is;
    }

    public double HzY() {
        return this.Rct;
    }

    public int Lb() {
        return this.jK;
    }

    public String MW() {
        return this.Ofk;
    }

    public void Ofk(int i) {
        this.gq = i;
    }

    public String QLD() {
        return this.pn;
    }

    public String UF() {
        return this.Czi;
    }

    public String Xia() {
        return this.pFY;
    }

    public void cHk(int i) {
        this.cHk = i;
    }

    public void id(int i) {
        this.jK = i;
    }

    public int iwK() {
        return this.gq;
    }

    public void jK(int i) {
        this.gb = i;
    }

    public String jnv() {
        return this.Db;
    }

    public int nU() {
        return this.gb;
    }

    public String oD() {
        return this.id;
    }

    public int pst() {
        return this.LQ;
    }

    public int vA() {
        return this.cHk;
    }

    public void gq(String str) {
        this.LQ = com.bytedance.sdk.openadsdk.mediation.Is.kf.gb(str);
    }

    public void gb(jK jKVar) {
        if (jKVar != null) {
            this.Is = jKVar.HzY();
            this.Rct = jKVar.cP();
            this.Db = String.valueOf(jKVar.we());
            this.pn = jKVar.td();
        }
    }
}
