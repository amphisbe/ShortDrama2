package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class id extends pFY {
    private int Czi;
    private boolean LQ;
    private int Ofk;
    private int ax;
    private boolean cHk;
    private int gq;
    private boolean id;
    private String jK;

    public static class gb extends pFY.gb {
        private String Rct;
        private boolean YM;
        private boolean ZMn;
        private int LQ = 1080;
        private int Is = 1920;
        private boolean Db = false;
        private int pn = 0;
        private int kf = 1;

        public gb ax(int i) {
            this.pn = i;
            return this;
        }

        public gb gb(boolean z) {
            this.ZMn = z;
            return this;
        }

        public gb gq(int i) {
            Map<String, Object> map = this.gq;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public gb jK(boolean z) {
            this.YM = z;
            return this;
        }

        public gb pFY(int i) {
            this.cHk = i;
            return this;
        }

        public gb ax(boolean z) {
            this.ax = z;
            return this;
        }

        public gb gb(int i) {
            this.kf = i;
            return this;
        }

        public gb pFY(boolean z) {
            this.gb = z;
            return this;
        }

        public gb ax(String str) {
            this.Ofk = str;
            return this;
        }

        public gb gb(int i, int i2) {
            this.LQ = i;
            this.Is = i2;
            return this;
        }

        public gb gq(boolean z) {
            this.Czi = z;
            return this;
        }

        public gb pFY(String str) {
            this.jK = str;
            return this;
        }

        public gb gb(String str) {
            this.Rct = str;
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

        public gb gb(@NonNull Map<String, String> map) {
            this.id = map;
            return this;
        }

        public id gb() {
            return new id(this);
        }
    }

    private id(gb gbVar) {
        super(gbVar);
        this.ax = gbVar.LQ;
        this.gq = gbVar.Is;
        this.jK = gbVar.Rct;
        this.cHk = gbVar.Db;
        this.Czi = gbVar.pn;
        this.Ofk = gbVar.kf;
        this.id = gbVar.YM;
        this.LQ = gbVar.ZMn;
    }

    public int YM() {
        return this.Ofk;
    }

    public boolean ZMn() {
        return this.id;
    }

    public String ax() {
        return this.jK;
    }

    public boolean fw() {
        return this.LQ;
    }

    public int gb() {
        return this.ax;
    }

    public boolean gq() {
        return this.cHk;
    }

    public int kf() {
        return this.Czi;
    }

    public int pFY() {
        return this.gq;
    }
}
