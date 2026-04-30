package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK extends pFY {
    private int ax;
    private int gq;

    public static class gb extends pFY.gb {
        private int LQ = 640;
        private int Is = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;

        public gb ax(boolean z) {
            this.Czi = z;
            return this;
        }

        public gb gb(int i, int i2) {
            this.LQ = i;
            this.Is = i2;
            return this;
        }

        public gb pFY(boolean z) {
            this.ax = z;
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

        public gb gb(String str) {
            this.jK = str;
            return this;
        }

        public gb gb(int i) {
            this.cHk = i;
            return this;
        }

        public gb gb(Map<String, String> map) {
            this.id = map;
            return this;
        }

        public jK gb() {
            return new jK(this);
        }
    }

    private jK(gb gbVar) {
        super(gbVar);
        this.ax = gbVar.LQ;
        this.gq = gbVar.Is;
    }

    public int gb() {
        return this.ax;
    }

    public int pFY() {
        return this.gq;
    }
}
