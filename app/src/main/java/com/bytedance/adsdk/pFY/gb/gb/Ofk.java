package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk implements Is, jK, gb.InterfaceC0192gb {
    private final int BPf;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> CJb;
    private final Path Czi;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> Db;
    private final com.bytedance.adsdk.pFY.ax.pFY.Czi Is;
    private final List<Db> LQ;
    private final Paint Ofk;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<com.bytedance.adsdk.pFY.ax.pFY.gq, com.bytedance.adsdk.pFY.ax.pFY.gq> Rct;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> YM;
    private com.bytedance.adsdk.pFY.gb.pFY.ZMn ZMn;
    private final boolean ax;
    private com.bytedance.adsdk.pFY.gb.pFY.ax eo;
    private final com.bytedance.adsdk.pFY.id fw;
    float gb;
    private final com.bytedance.adsdk.pFY.ax.ax.gb gq;
    private final RectF id;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> kf;
    private final String pFY;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> pn;
    private final LongSparseArray<LinearGradient> jK = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> cHk = new LongSparseArray<>();

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.fw.invalidateSelf();
    }

    private int gq() {
        int iRound = Math.round(this.pn.Ofk() * this.BPf);
        int iRound2 = Math.round(this.kf.Ofk() * this.BPf);
        int iRound3 = Math.round(this.Rct.Ofk() * this.BPf);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
        for (int i = 0; i < list2.size(); i++) {
            ax axVar = list2.get(i);
            if (axVar instanceof Db) {
                this.LQ.add((Db) axVar);
            }
        }
    }

    public Ofk(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.jK jKVar) {
        Path path = new Path();
        this.Czi = path;
        this.Ofk = new com.bytedance.adsdk.pFY.gb.gb(1);
        this.id = new RectF();
        this.LQ = new ArrayList();
        this.gb = 0.0f;
        this.gq = gbVar;
        this.pFY = jKVar.gb();
        this.ax = jKVar.Ofk();
        this.fw = idVar;
        this.Is = jKVar.pFY();
        path.setFillType(jKVar.ax());
        this.BPf = (int) (czi.jK() / 32.0f);
        com.bytedance.adsdk.pFY.gb.pFY.gb<com.bytedance.adsdk.pFY.ax.pFY.gq, com.bytedance.adsdk.pFY.ax.pFY.gq> gbVarGb = jKVar.gq().gb();
        this.Rct = gbVarGb;
        gbVarGb.gb(this);
        gbVar.gb(gbVarGb);
        com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVarGb2 = jKVar.jK().gb();
        this.Db = gbVarGb2;
        gbVarGb2.gb(this);
        gbVar.gb(gbVarGb2);
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb3 = jKVar.cHk().gb();
        this.pn = gbVarGb3;
        gbVarGb3.gb(this);
        gbVar.gb(gbVarGb3);
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb4 = jKVar.Czi().gb();
        this.kf = gbVarGb4;
        gbVarGb4.gb(this);
        gbVar.gb(gbVarGb4);
        if (gbVar.LQ() != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb5 = gbVar.LQ().gb().gb();
            this.CJb = gbVarGb5;
            gbVarGb5.gb(this);
            gbVar.gb(this.CJb);
        }
        if (gbVar.Is() != null) {
            this.eo = new com.bytedance.adsdk.pFY.gb.pFY.ax(this, gbVar, gbVar.Is());
        }
    }

    private RadialGradient ax() {
        long jGq = gq();
        RadialGradient radialGradient = this.cHk.get(jGq);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFCzi = this.pn.Czi();
        PointF pointFCzi2 = this.kf.Czi();
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVarCzi = this.Rct.Czi();
        int[] iArrGb = gb(gqVarCzi.pFY());
        float[] fArrGb = gqVarCzi.gb();
        float f = pointFCzi.x;
        float f2 = pointFCzi.y;
        float fHypot = (float) Math.hypot(pointFCzi2.x - f, pointFCzi2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrGb, fArrGb, Shader.TileMode.CLAMP);
        this.cHk.put(jGq, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient pFY() {
        long jGq = gq();
        LinearGradient linearGradient = this.jK.get(jGq);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFCzi = this.pn.Czi();
        PointF pointFCzi2 = this.kf.Czi();
        com.bytedance.adsdk.pFY.ax.pFY.gq gqVarCzi = this.Rct.Czi();
        LinearGradient linearGradient2 = new LinearGradient(pointFCzi.x, pointFCzi.y, pointFCzi2.x, pointFCzi2.y, gb(gqVarCzi.pFY()), gqVarCzi.gb(), Shader.TileMode.CLAMP);
        this.jK.put(jGq, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        Shader shaderAx;
        if (this.ax) {
            return;
        }
        com.bytedance.adsdk.pFY.jK.gb("GradientFillContent#draw");
        this.Czi.reset();
        for (int i2 = 0; i2 < this.LQ.size(); i2++) {
            this.Czi.addPath(this.LQ.get(i2).gq(), matrix);
        }
        this.Czi.computeBounds(this.id, false);
        if (this.Is == com.bytedance.adsdk.pFY.ax.pFY.Czi.LINEAR) {
            shaderAx = pFY();
        } else {
            shaderAx = ax();
        }
        shaderAx.setLocalMatrix(matrix);
        this.Ofk.setShader(shaderAx);
        com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> gbVar = this.YM;
        if (gbVar != null) {
            this.Ofk.setColorFilter(gbVar.Czi());
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVar2 = this.CJb;
        if (gbVar2 != null) {
            float fFloatValue = gbVar2.Czi().floatValue();
            if (fFloatValue == 0.0f) {
                this.Ofk.setMaskFilter(null);
            } else if (fFloatValue != this.gb) {
                this.Ofk.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.gb = fFloatValue;
        }
        com.bytedance.adsdk.pFY.gb.pFY.ax axVar = this.eo;
        if (axVar != null) {
            axVar.gb(this.Ofk);
        }
        this.Ofk.setAlpha(com.bytedance.adsdk.pFY.cHk.jK.gb((int) ((((i / 255.0f) * this.Db.Czi().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.Czi, this.Ofk);
        com.bytedance.adsdk.pFY.jK.pFY("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        this.Czi.reset();
        for (int i = 0; i < this.LQ.size(); i++) {
            this.Czi.addPath(this.LQ.get(i).gq(), matrix);
        }
        this.Czi.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] gb(int[] iArr) {
        if (this.ZMn == null) {
            return iArr;
        }
        throw null;
    }
}
