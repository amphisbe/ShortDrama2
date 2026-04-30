package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.pFY.gb.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax implements gb.InterfaceC0192gb {
    private boolean Czi = true;
    private final gb<Float, Float> ax;
    private final gb<Float, Float> cHk;
    private final gb.InterfaceC0192gb gb;
    private final gb<Float, Float> gq;
    private final gb<Float, Float> jK;
    private final gb<Integer, Integer> pFY;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.Czi = true;
        this.gb.gb();
    }

    public ax(gb.InterfaceC0192gb interfaceC0192gb, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.jK.LQ lq) {
        this.gb = interfaceC0192gb;
        gb<Integer, Integer> gbVarGb = lq.gb().gb();
        this.pFY = gbVarGb;
        gbVarGb.gb(this);
        gbVar.gb(gbVarGb);
        gb<Float, Float> gbVarGb2 = lq.pFY().gb();
        this.ax = gbVarGb2;
        gbVarGb2.gb(this);
        gbVar.gb(gbVarGb2);
        gb<Float, Float> gbVarGb3 = lq.ax().gb();
        this.gq = gbVarGb3;
        gbVarGb3.gb(this);
        gbVar.gb(gbVarGb3);
        gb<Float, Float> gbVarGb4 = lq.gq().gb();
        this.jK = gbVarGb4;
        gbVarGb4.gb(this);
        gbVar.gb(gbVarGb4);
        gb<Float, Float> gbVarGb5 = lq.jK().gb();
        this.cHk = gbVarGb5;
        gbVarGb5.gb(this);
        gbVar.gb(gbVarGb5);
    }

    public void gb(Paint paint) {
        if (this.Czi) {
            this.Czi = false;
            double dFloatValue = ((double) this.gq.Czi().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.jK.Czi().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.pFY.Czi().intValue();
            paint.setShadowLayer(this.cHk.Czi().floatValue(), fSin, fCos, Color.argb(Math.round(this.ax.Czi().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
