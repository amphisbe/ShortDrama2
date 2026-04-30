package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.pFY.gb.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class YM {
    private gb<?, PointF> Czi;
    private gb<?, Float> Db;
    private gq Is;
    private gb<Integer, Integer> LQ;
    private gb<com.bytedance.adsdk.pFY.Czi.ax, com.bytedance.adsdk.pFY.Czi.ax> Ofk;
    private gq Rct;
    private final Matrix ax;
    private gb<PointF, PointF> cHk;
    private final Matrix gb = new Matrix();
    private final Matrix gq;
    private gb<Float, Float> id;
    private final float[] jK;
    private final Matrix pFY;
    private gb<?, Float> pn;

    private void jK() {
        for (int i = 0; i < 9; i++) {
            this.jK[i] = 0.0f;
        }
    }

    public void gb(com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        gbVar.gb(this.LQ);
        gbVar.gb(this.Db);
        gbVar.gb(this.pn);
        gbVar.gb(this.cHk);
        gbVar.gb(this.Czi);
        gbVar.gb(this.Ofk);
        gbVar.gb(this.id);
        gbVar.gb(this.Is);
        gbVar.gb(this.Rct);
    }

    public gb<?, Float> pFY() {
        return this.Db;
    }

    public gb<?, Float> ax() {
        return this.pn;
    }

    public Matrix gq() {
        PointF pointFCzi;
        PointF pointFCzi2;
        this.gb.reset();
        gb<?, PointF> gbVar = this.Czi;
        if (gbVar != null && (pointFCzi2 = gbVar.Czi()) != null) {
            float f = pointFCzi2.x;
            if (f != 0.0f || pointFCzi2.y != 0.0f) {
                this.gb.preTranslate(f, pointFCzi2.y);
            }
        }
        gb<Float, Float> gbVar2 = this.id;
        if (gbVar2 != null) {
            float fFloatValue = gbVar2 instanceof ZMn ? gbVar2.Czi().floatValue() : ((gq) gbVar2).id();
            if (fFloatValue != 0.0f) {
                this.gb.preRotate(fFloatValue);
            }
        }
        if (this.Is != null) {
            float fCos = this.Rct == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.id()) + 90.0f));
            float fSin = this.Rct == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.id()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.id()));
            jK();
            float[] fArr = this.jK;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.pFY.setValues(fArr);
            jK();
            float[] fArr2 = this.jK;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.ax.setValues(fArr2);
            jK();
            float[] fArr3 = this.jK;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.gq.setValues(fArr3);
            this.ax.preConcat(this.pFY);
            this.gq.preConcat(this.ax);
            this.gb.preConcat(this.gq);
        }
        gb<com.bytedance.adsdk.pFY.Czi.ax, com.bytedance.adsdk.pFY.Czi.ax> gbVar3 = this.Ofk;
        if (gbVar3 != null) {
            com.bytedance.adsdk.pFY.Czi.ax axVarCzi = gbVar3.Czi();
            if (axVarCzi.gb() != 1.0f || axVarCzi.pFY() != 1.0f) {
                this.gb.preScale(axVarCzi.gb(), axVarCzi.pFY());
            }
        }
        gb<PointF, PointF> gbVar4 = this.cHk;
        if (gbVar4 != null && (((pointFCzi = gbVar4.Czi()) != null && pointFCzi.x != 0.0f) || pointFCzi.y != 0.0f)) {
            this.gb.preTranslate(-pointFCzi.x, -pointFCzi.y);
        }
        return this.gb;
    }

    public Matrix pFY(float f) {
        gb<?, PointF> gbVar = this.Czi;
        PointF pointFCzi = gbVar == null ? null : gbVar.Czi();
        gb<com.bytedance.adsdk.pFY.Czi.ax, com.bytedance.adsdk.pFY.Czi.ax> gbVar2 = this.Ofk;
        com.bytedance.adsdk.pFY.Czi.ax axVarCzi = gbVar2 == null ? null : gbVar2.Czi();
        this.gb.reset();
        if (pointFCzi != null) {
            this.gb.preTranslate(pointFCzi.x * f, pointFCzi.y * f);
        }
        if (axVarCzi != null) {
            double d = f;
            this.gb.preScale((float) Math.pow(axVarCzi.gb(), d), (float) Math.pow(axVarCzi.pFY(), d));
        }
        gb<Float, Float> gbVar3 = this.id;
        if (gbVar3 != null) {
            float fFloatValue = gbVar3.Czi().floatValue();
            gb<PointF, PointF> gbVar4 = this.cHk;
            PointF pointFCzi2 = gbVar4 != null ? gbVar4.Czi() : null;
            this.gb.preRotate(fFloatValue * f, pointFCzi2 == null ? 0.0f : pointFCzi2.x, pointFCzi2 != null ? pointFCzi2.y : 0.0f);
        }
        return this.gb;
    }

    public YM(com.bytedance.adsdk.pFY.ax.gb.Rct rct) {
        gb<PointF, PointF> gbVarGb;
        gb<PointF, PointF> gbVarGb2;
        gb<com.bytedance.adsdk.pFY.Czi.ax, com.bytedance.adsdk.pFY.Czi.ax> gbVarGb3;
        gb<Float, Float> gbVarGb4;
        gq gqVar;
        gq gqVar2;
        if (rct.gb() == null) {
            gbVarGb = null;
        } else {
            gbVarGb = rct.gb().gb();
        }
        this.cHk = gbVarGb;
        if (rct.pFY() == null) {
            gbVarGb2 = null;
        } else {
            gbVarGb2 = rct.pFY().gb();
        }
        this.Czi = gbVarGb2;
        if (rct.ax() == null) {
            gbVarGb3 = null;
        } else {
            gbVarGb3 = rct.ax().gb();
        }
        this.Ofk = gbVarGb3;
        if (rct.gq() == null) {
            gbVarGb4 = null;
        } else {
            gbVarGb4 = rct.gq().gb();
        }
        this.id = gbVarGb4;
        if (rct.Ofk() == null) {
            gqVar = null;
        } else {
            gqVar = (gq) rct.Ofk().gb();
        }
        this.Is = gqVar;
        if (gqVar != null) {
            this.pFY = new Matrix();
            this.ax = new Matrix();
            this.gq = new Matrix();
            this.jK = new float[9];
        } else {
            this.pFY = null;
            this.ax = null;
            this.gq = null;
            this.jK = null;
        }
        if (rct.id() == null) {
            gqVar2 = null;
        } else {
            gqVar2 = (gq) rct.id().gb();
        }
        this.Rct = gqVar2;
        if (rct.jK() != null) {
            this.LQ = rct.jK().gb();
        }
        if (rct.cHk() != null) {
            this.Db = rct.cHk().gb();
        } else {
            this.Db = null;
        }
        if (rct.Czi() != null) {
            this.pn = rct.Czi().gb();
        } else {
            this.pn = null;
        }
    }

    public void gb(gb.InterfaceC0192gb interfaceC0192gb) {
        gb<Integer, Integer> gbVar = this.LQ;
        if (gbVar != null) {
            gbVar.gb(interfaceC0192gb);
        }
        gb<?, Float> gbVar2 = this.Db;
        if (gbVar2 != null) {
            gbVar2.gb(interfaceC0192gb);
        }
        gb<?, Float> gbVar3 = this.pn;
        if (gbVar3 != null) {
            gbVar3.gb(interfaceC0192gb);
        }
        gb<PointF, PointF> gbVar4 = this.cHk;
        if (gbVar4 != null) {
            gbVar4.gb(interfaceC0192gb);
        }
        gb<?, PointF> gbVar5 = this.Czi;
        if (gbVar5 != null) {
            gbVar5.gb(interfaceC0192gb);
        }
        gb<com.bytedance.adsdk.pFY.Czi.ax, com.bytedance.adsdk.pFY.Czi.ax> gbVar6 = this.Ofk;
        if (gbVar6 != null) {
            gbVar6.gb(interfaceC0192gb);
        }
        gb<Float, Float> gbVar7 = this.id;
        if (gbVar7 != null) {
            gbVar7.gb(interfaceC0192gb);
        }
        gq gqVar = this.Is;
        if (gqVar != null) {
            gqVar.gb(interfaceC0192gb);
        }
        gq gqVar2 = this.Rct;
        if (gqVar2 != null) {
            gqVar2.gb(interfaceC0192gb);
        }
    }

    public void gb(float f) {
        gb<Integer, Integer> gbVar = this.LQ;
        if (gbVar != null) {
            gbVar.gb(f);
        }
        gb<?, Float> gbVar2 = this.Db;
        if (gbVar2 != null) {
            gbVar2.gb(f);
        }
        gb<?, Float> gbVar3 = this.pn;
        if (gbVar3 != null) {
            gbVar3.gb(f);
        }
        gb<PointF, PointF> gbVar4 = this.cHk;
        if (gbVar4 != null) {
            gbVar4.gb(f);
        }
        gb<?, PointF> gbVar5 = this.Czi;
        if (gbVar5 != null) {
            gbVar5.gb(f);
        }
        gb<com.bytedance.adsdk.pFY.Czi.ax, com.bytedance.adsdk.pFY.Czi.ax> gbVar6 = this.Ofk;
        if (gbVar6 != null) {
            gbVar6.gb(f);
        }
        gb<Float, Float> gbVar7 = this.id;
        if (gbVar7 != null) {
            gbVar7.gb(f);
        }
        gq gqVar = this.Is;
        if (gqVar != null) {
            gqVar.gb(f);
        }
        gq gqVar2 = this.Rct;
        if (gqVar2 != null) {
            gqVar2.gb(f);
        }
    }

    public gb<?, Integer> gb() {
        return this.LQ;
    }
}
