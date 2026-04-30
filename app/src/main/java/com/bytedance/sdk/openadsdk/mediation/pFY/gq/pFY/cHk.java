package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.jK;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class cHk extends pFY {
    private String Czi;
    private int Ofk;
    private int ax;
    private int cHk;
    private int gq;
    private String jK;

    public static class gb extends pFY.gb {
        private int Db;
        private String Rct;
        private int kf;
        private String pn;
        private int LQ = 640;
        private int Is = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;

        public gb ax(String str) {
            this.jK = str;
            return this;
        }

        public gb gb(String str) {
            this.Rct = str;
            return this;
        }

        public gb pFY(@NonNull String str) {
            this.pn = str;
            return this;
        }

        public gb ax(int i) {
            this.cHk = i;
            return this;
        }

        public gb gb(int i) {
            this.Db = i;
            return this;
        }

        public gb pFY(int i) {
            this.kf = i;
            return this;
        }

        public gb ax(boolean z) {
            this.Czi = z;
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

        public gb gb(int i, int i2) {
            this.LQ = i;
            this.Is = i2;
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

        public cHk gb() {
            return new cHk(this);
        }
    }

    private cHk(gb gbVar) {
        super(gbVar);
        this.ax = gbVar.LQ;
        this.gq = gbVar.Is;
        this.jK = gbVar.Rct;
        this.cHk = gbVar.Db;
        this.Czi = gbVar.pn;
        this.Ofk = gbVar.kf;
    }

    public int YM() {
        return this.cHk;
    }

    public String ZMn() {
        return this.Czi;
    }

    public int ax() {
        return this.ax;
    }

    public int fw() {
        return this.Ofk;
    }

    public gq gb() {
        gq gqVarGb = new gq.gb().pFY(this.jK).pFY(this.cHk).gb(Czi()).gb(Ofk()).pFY(id()).ax(Is()).gq(Rct()).ax(jK()).gb(ZMn()).gb(fw()).gb(pn()).gb();
        if (gqVarGb.LQ() != null && LQ() != null) {
            gqVarGb.LQ().putAll(LQ());
        }
        return gqVarGb;
    }

    public int gq() {
        return this.gq;
    }

    public String kf() {
        return this.jK;
    }

    public jK pFY() {
        jK jKVarGb = new jK.gb().gb(ax(), gq()).gb(Czi()).gb(Ofk()).pFY(id()).gb(Is()).gb(Rct()).ax(jK()).gb();
        if (jKVarGb.LQ() != null && LQ() != null) {
            jKVarGb.LQ().putAll(LQ());
        }
        return jKVarGb;
    }
}
