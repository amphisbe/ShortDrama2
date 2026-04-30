package com.bytedance.sdk.openadsdk.core.Is.cHk;

import com.bytedance.adsdk.ugeno.core.fw;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb extends Db {
    private float ax;
    private JSONObject gb;
    private float gq;
    private fw pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Is.cHk.gb$gb, reason: collision with other inner class name */
    public static class C0253gb extends Db.gb {
        private float ax;
        private JSONObject gb;
        private float gq;
        private fw pFY;

        public C0253gb pFY(float f) {
            this.gq = f;
            return this;
        }

        public C0253gb gb(JSONObject jSONObject) {
            this.gb = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.pFY.Db.gb
        /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
        public gb gb() {
            return new gb(this);
        }

        public C0253gb gb(fw fwVar) {
            this.pFY = fwVar;
            return this;
        }

        public C0253gb gb(float f) {
            this.ax = f;
            return this;
        }
    }

    public fw MW() {
        return this.pFY;
    }

    public float OR() {
        return this.ax;
    }

    public JSONObject oD() {
        return this.gb;
    }

    public float pst() {
        return this.gq;
    }

    public gb(C0253gb c0253gb) {
        super(c0253gb);
        this.gb = c0253gb.gb;
        this.pFY = c0253gb.pFY;
        this.ax = c0253gb.ax;
        this.gq = c0253gb.gq;
    }
}
