package com.bytedance.sdk.openadsdk.kf.gb;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {
    float Czi;
    float Db;
    float Is;
    int LQ;
    float Ofk;
    float Rct;
    float YM;
    int ZMn;
    float ax;
    int cHk;
    String gb;
    float gq;
    float id;
    float jK;
    String kf;
    int pFY;
    int pn;
    int fw = -1;
    String BPf = "";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.kf.gb.gb$gb, reason: collision with other inner class name */
    public static class C0290gb {
        gb gb = new gb();

        public C0290gb ax(float f) {
            this.gb.ax(f);
            return this;
        }

        public C0290gb gb(String str) {
            this.gb.pFY(str);
            return this;
        }

        public C0290gb pFY(float f) {
            this.gb.pFY(f);
            return this;
        }

        public C0290gb Czi(float f) {
            this.gb.Czi(f);
            return this;
        }

        public C0290gb LQ(float f) {
            this.gb.LQ(f);
            return this;
        }

        public C0290gb Ofk(float f) {
            this.gb.Ofk(f);
            return this;
        }

        public C0290gb ax(int i) {
            this.gb.cHk(i);
            return this;
        }

        public C0290gb cHk(float f) {
            this.gb.cHk(f);
            return this;
        }

        public C0290gb gb(int i) {
            this.gb.pFY(i);
            return this;
        }

        public C0290gb gq(float f) {
            this.gb.gq(f);
            return this;
        }

        public C0290gb id(float f) {
            this.gb.id(f);
            return this;
        }

        public C0290gb jK(float f) {
            this.gb.jK(f);
            return this;
        }

        public C0290gb pFY(int i) {
            this.gb.jK(i);
            return this;
        }

        public C0290gb gb(float f) {
            this.gb.gb(f);
            return this;
        }

        public C0290gb pFY(String str) {
            this.gb.ax(str);
            return this;
        }

        public gb gb() {
            return this.gb;
        }
    }

    public float Czi() {
        return this.jK;
    }

    public float LQ() {
        return this.Ofk;
    }

    public int Ofk() {
        return this.cHk;
    }

    public String ax() {
        return this.gb;
    }

    public float cHk() {
        return this.gq;
    }

    public int gb() {
        return this.fw;
    }

    public int gq() {
        return this.pFY;
    }

    public float id() {
        return this.Czi;
    }

    public float jK() {
        return this.ax;
    }

    public String pFY() {
        return this.BPf;
    }

    public int BPf() {
        return this.ZMn;
    }

    public void Czi(float f) {
        this.Is = f;
    }

    public float Db() {
        return this.Is;
    }

    public float Is() {
        return this.id;
    }

    public void LQ(float f) {
        this.YM = f;
    }

    public void Ofk(float f) {
        this.Rct = f;
    }

    public int Rct() {
        return this.LQ;
    }

    public int YM() {
        return this.pn;
    }

    public String ZMn() {
        return this.kf;
    }

    public void ax(float f) {
        this.jK = f;
    }

    public void cHk(float f) {
        this.id = f;
    }

    public float fw() {
        return this.YM;
    }

    public void gb(int i) {
        this.fw = i;
    }

    public void gq(float f) {
        this.Czi = f;
    }

    public void id(float f) {
        this.Db = f;
    }

    public void jK(float f) {
        this.Ofk = f;
    }

    public BigDecimal kf() {
        return new BigDecimal(this.Db).setScale(3, RoundingMode.HALF_UP);
    }

    public void pFY(String str) {
        this.gb = str;
    }

    public float pn() {
        return this.Rct;
    }

    public void ax(int i) {
        this.cHk = i;
    }

    public void cHk(int i) {
        this.ZMn = i;
    }

    public void gb(String str) {
        this.BPf = str;
    }

    public void gq(int i) {
        this.LQ = i;
    }

    public void jK(int i) {
        this.pn = i;
    }

    public void pFY(int i) {
        this.pFY = i;
    }

    public void ax(String str) {
        this.kf = str;
    }

    public void gb(float f) {
        this.ax = f;
    }

    public void pFY(float f) {
        this.gq = f;
    }
}
