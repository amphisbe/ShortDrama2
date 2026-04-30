package com.bytedance.sdk.component.gb;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class YM {
    public final String Czi;
    public final String Ofk;
    public final String ax;
    public final String cHk;
    public final int gb;
    public final String gq;
    public final String jK;
    public final String pFY;

    public static final class gb {
        private String Czi;
        private String ax;
        private String cHk;
        private String gb;
        private String gq;
        private String jK;
        private String pFY;

        private gb() {
        }

        public gb Czi(String str) {
            this.Czi = str;
            return this;
        }

        public gb ax(String str) {
            this.ax = str;
            return this;
        }

        public gb cHk(String str) {
            this.cHk = str;
            return this;
        }

        public gb gb(String str) {
            this.gb = str;
            return this;
        }

        public gb gq(String str) {
            this.gq = str;
            return this;
        }

        public gb jK(String str) {
            this.jK = str;
            return this;
        }

        public gb pFY(String str) {
            this.pFY = str;
            return this;
        }

        public YM gb() {
            return new YM(this);
        }
    }

    public static gb gb() {
        return new gb();
    }

    private YM(String str, int i) {
        this.pFY = null;
        this.ax = null;
        this.gq = null;
        this.jK = null;
        this.cHk = str;
        this.Czi = null;
        this.gb = i;
        this.Ofk = null;
    }

    public static YM gb(String str, int i) {
        return new YM(str, i);
    }

    public String toString() {
        return "methodName: " + this.gq + ", params: " + this.jK + ", callbackId: " + this.cHk + ", type: " + this.ax + ", version: " + this.pFY + ", ";
    }

    public static boolean gb(YM ym) {
        return ym == null || ym.gb != 1 || TextUtils.isEmpty(ym.gq) || TextUtils.isEmpty(ym.jK);
    }

    private YM(gb gbVar) {
        this.pFY = gbVar.gb;
        this.ax = gbVar.pFY;
        this.gq = gbVar.ax;
        this.jK = gbVar.gq;
        this.cHk = gbVar.jK;
        this.Czi = gbVar.cHk;
        this.gb = 1;
        this.Ofk = gbVar.Czi;
    }
}
