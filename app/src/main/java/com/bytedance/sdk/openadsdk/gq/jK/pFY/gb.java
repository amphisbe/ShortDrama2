package com.bytedance.sdk.openadsdk.gq.jK.pFY;

import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.ax;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb<T extends ax> {
    private JSONObject ax;
    private bwT gb;
    private T gq;
    private boolean jK = false;
    private String pFY;

    public bwT gb() {
        return this.gb;
    }

    public JSONObject ax() {
        if (this.ax == null) {
            this.ax = new JSONObject();
        }
        return this.ax;
    }

    public void gb(boolean z) {
        this.jK = z;
    }

    public T gq() {
        return this.gq;
    }

    public boolean jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }

    public gb(bwT bwt, String str, JSONObject jSONObject, T t) {
        this.gb = bwt;
        this.pFY = str;
        this.ax = jSONObject;
        this.gq = t;
    }
}
