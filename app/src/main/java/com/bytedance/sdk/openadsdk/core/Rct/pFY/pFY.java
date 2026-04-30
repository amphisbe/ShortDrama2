package com.bytedance.sdk.openadsdk.core.Rct.pFY;

import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY extends ax implements Comparable<pFY> {
    private final float gb;

    public static class gb {
        private final String gb;
        private final float pFY;
        private ax.EnumC0264ax ax = ax.EnumC0264ax.TRACKING_URL;
        private boolean gq = false;

        public pFY gb() {
            return new pFY(this.pFY, this.gb, this.ax, Boolean.valueOf(this.gq));
        }

        public gb(String str, float f) {
            this.gb = str;
            this.pFY = f;
        }
    }

    public boolean gb(float f) {
        return this.gb <= f && !jK();
    }

    private pFY(float f, String str, ax.EnumC0264ax enumC0264ax, Boolean bool) {
        super(str, enumC0264ax, bool);
        this.gb = f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(pFY pfy) {
        if (pfy == null) {
            return 1;
        }
        float f = this.gb;
        float f2 = pfy.gb;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }

    public JSONObject pFY() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", ax());
        jSONObject.put("trackingFraction", this.gb);
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Rct.pFY.ax
    public void m_() {
        super.m_();
    }

    public String toString() {
        return super.toString();
    }
}
