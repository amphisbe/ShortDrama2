package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Ofk extends pFY {
    private String ax;
    private int cHk;
    private int gq;
    private String jK;

    public static class gb extends pFY.gb {
        private int Db;
        private String LQ = "";
        private int Is = 0;
        private String Rct = "";

        public gb ax(int i) {
            Map<String, Object> map = this.gq;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public gb gb(@NonNull String str) {
            this.LQ = str;
            return this;
        }

        public gb gq(int i) {
            this.cHk = i;
            return this;
        }

        public gb pFY(String str) {
            this.Rct = str;
            return this;
        }

        public gb gb(int i) {
            this.Is = i;
            return this;
        }

        public gb gq(String str) {
            this.Ofk = str;
            return this;
        }

        public gb pFY(int i) {
            this.Db = i;
            return this;
        }

        public gb ax(String str) {
            this.jK = str;
            return this;
        }

        public gb gb(@NonNull Map<String, String> map) {
            this.id = map;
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

        public Ofk gb() {
            return new Ofk(this);
        }
    }

    private Ofk(gb gbVar) {
        super(gbVar);
        this.ax = gbVar.LQ;
        this.gq = gbVar.Is;
        this.jK = gbVar.Rct;
        this.cHk = gbVar.Db;
    }

    public String ax() {
        return this.jK;
    }

    public String gb() {
        return this.ax;
    }

    public int gq() {
        return this.cHk;
    }

    public int pFY() {
        return this.gq;
    }
}
