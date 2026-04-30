package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id extends gb {
    private final LongSparseArray<RadialGradient> Czi;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> Db;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<com.bytedance.adsdk.pFY.ax.pFY.gq, com.bytedance.adsdk.pFY.ax.pFY.gq> Is;
    private final int LQ;
    private final RectF Ofk;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> Rct;
    private final LongSparseArray<LinearGradient> cHk;
    private final String gq;
    private final com.bytedance.adsdk.pFY.ax.pFY.Czi id;
    private final boolean jK;
    private com.bytedance.adsdk.pFY.gb.pFY.ZMn pn;

    @Override // com.bytedance.adsdk.pFY.gb.gb.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        if (this.jK) {
            return;
        }
        gb(this.Ofk, matrix, false);
        Shader shaderPFY = this.id == com.bytedance.adsdk.pFY.ax.pFY.Czi.LINEAR ? pFY() : ax();
        shaderPFY.setLocalMatrix(matrix);
        this.pFY.setShader(shaderPFY);
        super.gb(canvas, matrix, i);
    }

    private int gq() {
        int iRound = Math.round(this.Rct.Ofk() * this.LQ);
        int iRound2 = Math.round(this.Db.Ofk() * this.LQ);
        int iRound3 = Math.round(this.Is.Ofk() * this.LQ);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    public id(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.cHk chk) {
        super(idVar, gbVar, chk.Ofk().gb(), chk.id().gb(), chk.Rct(), chk.gq(), chk.Czi(), chk.LQ(), chk.Is());
        this.cHk = new LongSparseArray<>();
        this.Czi = new LongSparseArray<>();
        this.Ofk = new RectF();
        this.gq = chk.gb();
        this.id = chk.pFY();
        this.jK = chk.Db();
        this.LQ = (int) (idVar.lK().jK() / 32.0f);
        com.bytedance.adsdk.pFY.gb.pFY.gb<com.bytedance.adsdk.pFY.ax.pFY.gq, com.bytedance.adsdk.pFY.ax.pFY.gq> gbVarGb = chk.ax().gb();
        this.Is = gbVarGb;
        gbVarGb.gb(this);
        gbVar.gb(gbVarGb);
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb2 = chk.jK().gb();
        this.Rct = gbVarGb2;
        gbVarGb2.gb(this);
        gbVar.gb(gbVarGb2);
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb3 = chk.cHk().gb();
        this.Db = gbVarGb3;
        gbVarGb3.gb(this);
        gbVar.gb(gbVarGb3);
    }

    private RadialGradient ax() {
        long jGq = gq();
        RadialGradient radialGradient = this.Czi.get(jGq);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFCzi = this.Rct.Czi();
        PointF pointFCzi2 = this.Db.Czi();
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVarCzi = this.Is.Czi();
        int[] iArrGb = gb(gqVarCzi.pFY());
        float[] fArrGb = gqVarCzi.gb();
        RadialGradient radialGradient2 = new RadialGradient(pointFCzi.x, pointFCzi.y, (float) Math.hypot(pointFCzi2.x - r7, pointFCzi2.y - r8), iArrGb, fArrGb, Shader.TileMode.CLAMP);
        this.Czi.put(jGq, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient pFY() {
        long jGq = gq();
        LinearGradient linearGradient = this.cHk.get(jGq);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFCzi = this.Rct.Czi();
        PointF pointFCzi2 = this.Db.Czi();
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVarCzi = this.Is.Czi();
        LinearGradient linearGradient2 = new LinearGradient(pointFCzi.x, pointFCzi.y, pointFCzi2.x, pointFCzi2.y, gb(gqVarCzi.pFY()), gqVarCzi.gb(), Shader.TileMode.CLAMP);
        this.cHk.put(jGq, linearGradient2);
        return linearGradient2;
    }

    private int[] gb(int[] iArr) {
        if (this.pn == null) {
            return iArr;
        }
        throw null;
    }
}
