package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.core.Rct;
import com.bytedance.adsdk.ugeno.gq.cHk;
import com.bytedance.adsdk.ugeno.gq.id;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends com.bytedance.adsdk.ugeno.pFY.gb<com.bytedance.adsdk.ugeno.cHk.pFY> implements com.bytedance.adsdk.ugeno.cHk.ax {
    private int AHb;
    private int Aqy;
    private float BbD;
    private String Bt;
    private String EHN;
    private int GwD;
    private float HSF;
    private float Id;
    private int Irz;
    private boolean Iye;
    private boolean Joy;
    private float Kq;
    private int Oft;
    private boolean Pi;
    private float Qyb;
    private int SMs;
    private boolean bzC;
    private boolean eE;
    private float hZZ;
    private JSONArray lbW;
    private String rQe;
    private float sS;
    private float xRg;
    private boolean xw;
    private float xz;
    private boolean yP;
    private float zC;

    private void Czi(int i) {
        if (this.yw == null) {
            return;
        }
        if (this.Oft == 0 && i == VsY() - 1) {
            this.yw.gb("SwiperView://reloop", 1);
        }
        if (this.Oft == VsY() - 1 && i == 0) {
            this.yw.gb("SwiperView://reloop", 0);
        }
    }

    private void Ofk(int i) {
        id idVar = this.yw;
        if (idVar == null) {
            return;
        }
        idVar.gb("SwiperView://slide", Integer.valueOf(this.Oft), Integer.valueOf(i), Integer.valueOf(!this.yP ? 1 : 0));
    }

    private void jtD() {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.size(); i++) {
            com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.get(i);
            if (axVar != null) {
                Rct rct = new Rct(this.pFY);
                gb(rct);
                rct.gb(this.ib);
                ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).gb(rct.gb(axVar.pst(), this.gq, (JSONObject) null));
            }
        }
    }

    private void HMo() {
        List<com.bytedance.adsdk.ugeno.pFY.ax<View>> list = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.pFY.ax<View> axVar = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.get(0);
        if (this.lbW == null) {
            return;
        }
        for (int i = 0; i < this.lbW.length(); i++) {
            Rct rct = new Rct(this.pFY);
            gb(rct);
            rct.gb(this.ib);
            try {
                JSONObject jSONObjectOptJSONObject = this.lbW.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.gq.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.gq.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).gb(rct.gb(axVar.pst(), this.gq, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private int VsY() {
        if (this.GwD == 1) {
            List<com.bytedance.adsdk.ugeno.pFY.ax<View>> list = ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.lbW;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public void ax() {
        ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).Db(((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).getCurrentItem() + 1);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public View gb() {
        com.bytedance.adsdk.ugeno.cHk.pFY pfy = new com.bytedance.adsdk.ugeno.cHk.pFY(this.pFY);
        this.jK = pfy;
        pfy.gb((gq) this);
        return this.jK;
    }

    public void gq() {
        ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).Db(((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).getCurrentItem() - 1);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).ax((int) this.xz).jK(this.Joy).gb(this.rQe).gb(this.Kq).pFY(this.BbD).ax(this.Id).gq(this.HSF).pFY(this.EHN).gb(this.Irz).pFY().gq(this.xw).gb(this.eE).pFY((int) this.xz).gq((int) this.hZZ).pFY(this.Iye).ax(this.bzC).cHk(this.AHb).jK(this.SMs).Ofk((int) this.sS).id((int) this.xRg).Czi((int) this.Qyb).jK(this.zC).ax(this.Bt).Db(this.Aqy);
        ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).setOnPageChangeListener(this);
        if (this.GwD == 1) {
            jtD();
        } else {
            HMo();
        }
        ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).ax();
    }

    public pFY(Context context) {
        super(context);
        this.Irz = 0;
        this.xw = true;
        this.eE = true;
        this.xz = 500.0f;
        this.hZZ = 2000.0f;
        this.Bt = "slide";
        this.rQe = TtmlNode.TEXT_EMPHASIS_MARK_DOT;
        this.Kq = 8.0f;
        this.BbD = 8.0f;
        this.Id = 50.0f;
        this.HSF = 90.0f;
        this.bzC = false;
        this.AHb = Color.parseColor("#666666");
        this.SMs = Color.parseColor("#ffffff");
        this.EHN = "row";
        this.zC = 1.0f;
        this.Qyb = 0.0f;
        this.sS = 0.0f;
        this.xRg = 0.0f;
        this.GwD = 0;
        this.Aqy = 0;
        this.Iye = true;
        this.Joy = false;
        this.Pi = true;
        float fGb = Ofk.gb(this.pFY, 8.0f);
        this.Kq = fGb;
        this.BbD = fGb;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (axVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.add(axVar);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, ViewGroup.LayoutParams layoutParams) {
        if (axVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.pFY.gb) this).gb.add(axVar);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "startIndex":
                this.Aqy = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0);
                break;
            case "indicatorColor":
                this.AHb = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2, this.AHb);
                break;
            case "indicatorStyle":
                this.rQe = str2;
                break;
            case "indicatorWidth":
                this.Kq = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.BbD = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 8.0f));
                break;
            case "nextMargin":
                this.xRg = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "driveMode":
                this.GwD = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0);
                break;
            case "effect":
                this.Bt = str2;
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
            case "disableOnInteraction":
                this.Joy = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                break;
            case "indicator":
                this.bzC = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                break;
            case "indicatorX":
                this.Id = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 50.0f);
                break;
            case "indicatorY":
                this.HSF = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 90.0f);
                break;
            case "previousMargin":
                this.sS = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "loop":
                this.xw = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case "delay":
                this.hZZ = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 2000.0f);
                break;
            case "speed":
                this.xz = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.EHN = str2;
                break;
            case "allowTouchMove":
                this.Iye = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case "pageCount":
                this.zC = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1.0f);
                break;
            case "pageMargin":
                this.Qyb = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.SMs = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2, this.SMs);
                break;
            case "autoplay":
                this.eE = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
            case "dataList":
                this.lbW = com.bytedance.adsdk.ugeno.Czi.pFY.gb(str2, (JSONArray) null);
                break;
        }
    }

    public void gb(int i) {
        if (((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).getCurrentItem() != i) {
            ((com.bytedance.adsdk.ugeno.cHk.pFY) this.jK).Db(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cHk.ax
    public void gb(boolean z, int i, float f, int i2) {
        gb(z, i, f);
    }

    @Override // com.bytedance.adsdk.ugeno.cHk.ax
    public void gb(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.Oft != i) {
            Czi(i);
            Ofk(i);
            this.Oft = i;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cHk.ax
    public void gb(boolean z, int i) {
        if (i != 0) {
            if (i != 1) {
                return;
            }
            this.yP = true;
        } else {
            if (!z) {
                this.Pi = true;
            }
            this.yP = false;
        }
    }

    private void gb(boolean z, int i, float f) {
        if (this.yw != null && !z && i == VsY() - 1 && f == 0.0f && this.Pi) {
            this.yw.gb("SwiperView://finish", new Object[0]);
            this.Pi = false;
        }
    }

    private void gb(Rct rct) {
        if (this.Joy) {
            rct.gb(new com.bytedance.adsdk.ugeno.core.jK() { // from class: com.bytedance.adsdk.ugeno.pFY.1
                @Override // com.bytedance.adsdk.ugeno.core.jK
                public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, List<cHk.gb> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.pFY.ax) pFY.this).jK != null) {
                        ((com.bytedance.adsdk.ugeno.cHk.pFY) ((com.bytedance.adsdk.ugeno.pFY.ax) pFY.this).jK).cHk();
                    }
                }
            });
        }
    }
}
