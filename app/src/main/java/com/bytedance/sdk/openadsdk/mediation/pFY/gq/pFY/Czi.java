package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Czi extends pFY {
    private String Czi;
    private int ax;
    private int cHk;
    private int gq;
    private int jK;

    public static class gb extends pFY.gb {
        private int LQ = 640;
        private int Is = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private int Rct = 1;
        private int Db = 2;
        private String pn = "";

        public gb ax(int i) {
            Map<String, Object> map = this.gq;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public gb gb(int i, int i2) {
            this.LQ = i;
            this.Is = i2;
            return this;
        }

        public gb gq(int i) {
            this.cHk = i;
            return this;
        }

        public gb pFY(int i) {
            this.Db = i;
            return this;
        }

        public gb pFY(boolean z) {
            this.ax = z;
            return this;
        }

        public gb ax(boolean z) {
            this.Czi = z;
            return this;
        }

        public gb gb(int i) {
            this.Rct = i;
            return this;
        }

        public gb pFY(String str) {
            this.jK = str;
            return this;
        }

        public gb ax(String str) {
            this.Ofk = str;
            return this;
        }

        public gb gb(String str) {
            this.pn = str;
            return this;
        }

        public gb gb(boolean z) {
            this.gb = z;
            return this;
        }

        public gb gb(float f) {
            this.pFY = f;
            return this;
        }

        public gb gb(String str, Object obj) {
            Map<String, Object> map = this.gq;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public gb gb(Map<String, String> map) {
            this.id = map;
            return this;
        }

        public Czi gb() {
            return new Czi(this);
        }
    }

    private Czi(gb gbVar) {
        super(gbVar);
        this.ax = gbVar.LQ;
        this.gq = gbVar.Is;
        this.jK = gbVar.Rct;
        this.Czi = gbVar.pn;
        this.cHk = gbVar.Db;
    }

    public int ax() {
        return this.gq;
    }

    public int gb() {
        return this.ax;
    }

    public int gq() {
        int i = this.jK;
        if (i <= 0) {
            return 1;
        }
        if (i > 3) {
            return 3;
        }
        return i;
    }

    public int kf() {
        return this.cHk;
    }

    public String pFY() {
        return this.Czi;
    }
}
