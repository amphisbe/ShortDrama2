package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.core.Rct;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Deprecated
public class ax extends com.bytedance.adsdk.ugeno.pFY.gb<com.bytedance.adsdk.ugeno.cHk.pFY> {
    private float AHb;
    private int BbD;
    private String Bt;
    private float EHN;
    private JSONArray HSF;
    private float Id;
    private String Irz;
    private int Kq;
    private float SMs;
    private com.bytedance.adsdk.ugeno.pFY.ax bzC;
    private boolean eE;
    private float hZZ;
    private boolean rQe;
    private boolean xw;
    private float xz;

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public View gb() {
        com.bytedance.adsdk.ugeno.cHk.pFY pfy = new com.bytedance.adsdk.ugeno.cHk.pFY(this.pFY);
        this.jK = pfy;
        pfy.gb((gq) this);
        return this.jK;
    }

    public ax(Context context) {
        super(context);
        this.xw = true;
        this.eE = true;
        this.xz = 0.0f;
        this.hZZ = 2000.0f;
        this.Bt = "normal";
        this.rQe = true;
        this.Kq = Color.parseColor("#666666");
        this.BbD = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        JSONArray jSONArray = this.HSF;
        if (jSONArray != null && jSONArray.length() > 0) {
            ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).Czi((int) this.AHb).Ofk((int) this.SMs).id((int) this.EHN).ax(this.rQe).jK(this.BbD).cHk(this.Kq).ax(this.Bt).gq(this.xw).jK(this.Id).gb(this.eE).gq((int) this.hZZ).ax(this.rQe);
            for (int i = 0; i < this.HSF.length(); i++) {
                Rct rct = new Rct(this.pFY);
                rct.gb(this.ib);
                com.bytedance.adsdk.ugeno.pFY.ax<View> axVarPFY = rct.pFY(this.bzC.pst(), null);
                rct.pFY(this.HSF.optJSONObject(i));
                ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).gb(axVarPFY);
            }
            if (this.eE) {
                ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).ax();
            }
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.cHk.ax axVar) {
        T t = this.jK;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.cHk.pFY) t).setOnPageChangeListener(axVar);
        }
    }

    public void gb(int i) {
        T t = this.jK;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.cHk.pFY) t).Db(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.bzC = axVar;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "delayStart":
                this.xz = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "indicatorColor":
                this.Kq = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                break;
            case "nextMargin":
                this.EHN = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "effect":
                this.Bt = str2;
                break;
            case "direction":
                this.Irz = str2;
                break;
            case "indicator":
                this.rQe = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case "previousMargin":
                this.SMs = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "loop":
                this.xw = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case "speed":
                this.hZZ = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 500.0f);
                break;
            case "pageCount":
                this.Id = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1.0f);
                break;
            case "pageMargin":
                this.AHb = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.BbD = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                break;
            case "autoplay":
                this.eE = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case "dataList":
                this.HSF = com.bytedance.adsdk.ugeno.Czi.pFY.gb(str2, (JSONArray) null);
                break;
        }
    }
}
