package com.bytedance.adsdk.ugeno.gb.gb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class gb {
    private String ax;
    protected JSONObject gb;
    protected com.bytedance.adsdk.ugeno.pFY.ax pFY;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.gb.gb.gb$gb, reason: collision with other inner class name */
    public static class C0199gb {
        public static gb gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
            if (axVar == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.getClass();
            switch (strOptString) {
                case "stretch":
                    return new jK(axVar, jSONObject);
                case "ripple":
                    return new pFY(axVar, jSONObject);
                case "rub_in":
                    return new ax(axVar, jSONObject);
                case "shine":
                    return new gq(axVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public abstract List<PropertyValuesHolder> ax();

    public void gb() {
        this.ax = this.gb.optString("type");
        pFY();
    }

    public abstract void gb(int i, int i2);

    public abstract void gb(Canvas canvas);

    public abstract void pFY();

    public abstract void pFY(Canvas canvas);

    public String gq() {
        return this.ax;
    }

    public gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
        this.gb = jSONObject;
        this.pFY = axVar;
        gb();
    }
}
