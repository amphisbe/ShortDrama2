package com.bytedance.sdk.openadsdk.multipro.pFY;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    public long Czi;
    public boolean ax;
    public long cHk;
    public boolean gb;
    public boolean gq;
    public long jK;
    public boolean pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.pFY.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0349gb {
        gb cHk();
    }

    public gb ax(boolean z) {
        this.pFY = z;
        return this;
    }

    public gb gb(boolean z) {
        this.gq = z;
        return this;
    }

    public gb pFY(boolean z) {
        this.gb = z;
        return this;
    }

    public gb ax(long j) {
        this.Czi = j;
        return this;
    }

    public gb gb(long j) {
        this.jK = j;
        return this;
    }

    public gb gq(boolean z) {
        this.ax = z;
        return this;
    }

    public gb pFY(long j) {
        this.cHk = j;
        return this;
    }

    public JSONObject gb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.gb);
            jSONObject.put("isFromVideoDetailPage", this.pFY);
            jSONObject.put("isFromDetailPage", this.ax);
            jSONObject.put("duration", this.jK);
            jSONObject.put("totalPlayDuration", this.cHk);
            jSONObject.put("currentPlayPosition", this.Czi);
            jSONObject.put("isAutoPlay", this.gq);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static gb gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        gb gbVar = new gb();
        gbVar.pFY(jSONObject.optBoolean("isCompleted"));
        gbVar.ax(jSONObject.optBoolean("isFromVideoDetailPage"));
        gbVar.gq(jSONObject.optBoolean("isFromDetailPage"));
        gbVar.gb(jSONObject.optLong("duration"));
        gbVar.pFY(jSONObject.optLong("totalPlayDuration"));
        gbVar.ax(jSONObject.optLong("currentPlayPosition"));
        gbVar.gb(jSONObject.optBoolean("isAutoPlay"));
        return gbVar;
    }
}
