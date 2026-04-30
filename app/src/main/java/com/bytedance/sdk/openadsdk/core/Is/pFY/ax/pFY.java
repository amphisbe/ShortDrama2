package com.bytedance.sdk.openadsdk.core.Is.pFY.ax;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.Rct;
import com.bytedance.adsdk.ugeno.gq;
import com.bytedance.adsdk.ugeno.pFY.ax;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY extends com.bytedance.adsdk.ugeno.pFY.gb<gb> {
    private int Irz;
    private int eE;
    private JSONArray xw;

    private void gq() {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.size(); i++) {
            ax<View> axVar = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.get(i);
            if (axVar != null) {
                Rct rct = new Rct(this.pFY);
                rct.gb(this.ib);
                ((gb) this.jK).gb(rct.gb(axVar.pst(), this.gq, (JSONObject) null));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T extends android.view.View, android.view.View] */
    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public View gb() {
        try {
            gb gbVar = new gb(this.pFY);
            this.jK = gbVar;
            gbVar.gb((gq) this);
        } catch (Throwable unused) {
            this.jK = new View(this.pFY);
        }
        return this.jK;
    }

    private void ax() {
        List<ax<View>> list = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb;
        if (list == null || list.isEmpty()) {
            return;
        }
        ax<View> axVar = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.get(0);
        if (this.xw == null) {
            return;
        }
        for (int i = 0; i < this.xw.length(); i++) {
            Rct rct = new Rct(this.pFY);
            rct.gb(this.ib);
            try {
                JSONObject jSONObjectOptJSONObject = this.xw.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.gq.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.gq.put("$item", jSONObjectOptJSONObject);
                    }
                    ((gb) this.jK).gb(rct.gb(axVar.pst(), this.gq, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public pFY(Context context) {
        super(context);
        this.Irz = 0;
        this.eE = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        T t = this.jK;
        if (!(t instanceof gb)) {
            return;
        }
        ((gb) t).setOrientation(this.Irz);
        ((gb) this.jK).gb(this);
        if (this.eE == 1) {
            gq();
        } else {
            ax();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "driveMode":
                this.eE = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0);
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.Irz = 1;
                    break;
                } else {
                    this.Irz = 0;
                    break;
                }
                break;
            case "dataList":
                this.xw = com.bytedance.adsdk.ugeno.Czi.pFY.gb(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(ax axVar) {
        if (axVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.add(axVar);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(ax axVar, ViewGroup.LayoutParams layoutParams) {
        if (axVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.add(axVar);
    }
}
