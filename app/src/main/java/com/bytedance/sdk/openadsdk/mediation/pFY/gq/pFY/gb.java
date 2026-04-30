package com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY;

import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb extends pFY {
    private String Czi;
    private int ax;
    private boolean cHk;
    private int gq;
    private int jK;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb$gb, reason: collision with other inner class name */
    public static class C0348gb extends pFY.gb {
        private int LQ = 640;
        private int Is = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private int Rct = 3;
        private boolean Db = false;
        private String pn = "";

        public C0348gb ax(boolean z) {
            this.ax = z;
            return this;
        }

        public C0348gb gb(String str) {
            this.pn = str;
            return this;
        }

        public C0348gb gq(boolean z) {
            this.Czi = z;
            return this;
        }

        public C0348gb pFY(boolean z) {
            this.gb = z;
            return this;
        }

        public C0348gb ax(int i) {
            this.cHk = i;
            return this;
        }

        public C0348gb gb(int i, int i2) {
            this.LQ = i;
            this.Is = i2;
            return this;
        }

        public C0348gb pFY(String str) {
            this.jK = str;
            return this;
        }

        public C0348gb ax(String str) {
            this.Ofk = str;
            return this;
        }

        public C0348gb pFY(int i) {
            Map<String, Object> map = this.gq;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public C0348gb gb(int i) {
            this.Rct = i;
            return this;
        }

        public C0348gb gb(boolean z) {
            this.Db = z;
            return this;
        }

        public C0348gb gb(float f) {
            this.pFY = f;
            return this;
        }

        public C0348gb gb(String str, Object obj) {
            Map<String, Object> map = this.gq;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public C0348gb gb(Map<String, String> map) {
            this.id = map;
            return this;
        }

        public gb gb() {
            return new gb(this);
        }
    }

    private gb(C0348gb c0348gb) {
        super(c0348gb);
        this.ax = c0348gb.LQ;
        this.gq = c0348gb.Is;
        this.jK = c0348gb.Rct;
        this.cHk = c0348gb.Db;
        this.Czi = c0348gb.pn;
    }

    public int ax() {
        return this.jK;
    }

    public int gb() {
        return this.ax;
    }

    public boolean gq() {
        return this.cHk;
    }

    public int pFY() {
        return this.gq;
    }
}
