package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Czi implements Is, jK, gb.InterfaceC0192gb {
    private final List<Db> Czi;
    private com.bytedance.adsdk.pFY.gb.pFY.ax Db;
    private final com.bytedance.adsdk.pFY.id Is;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> LQ;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> Ofk;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> Rct;
    private final Paint ax;
    private final boolean cHk;
    float gb;
    private final com.bytedance.adsdk.pFY.ax.ax.gb gq;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> id;
    private final String jK;
    private final Path pFY;

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.Is.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
        for (int i = 0; i < list2.size(); i++) {
            ax axVar = list2.get(i);
            if (axVar instanceof Db) {
                this.Czi.add((Db) axVar);
            }
        }
    }

    public Czi(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.kf kfVar) {
        Path path = new Path();
        this.pFY = path;
        this.ax = new com.bytedance.adsdk.pFY.gb.gb(1);
        this.Czi = new ArrayList();
        this.gq = gbVar;
        this.jK = kfVar.gb();
        this.cHk = kfVar.jK();
        this.Is = idVar;
        if (gbVar.LQ() != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb = gbVar.LQ().gb().gb();
            this.Rct = gbVarGb;
            gbVarGb.gb(this);
            gbVar.gb(this.Rct);
        }
        if (gbVar.Is() != null) {
            this.Db = new com.bytedance.adsdk.pFY.gb.pFY.ax(this, gbVar, gbVar.Is());
        }
        if (kfVar.pFY() != null && kfVar.ax() != null) {
            path.setFillType(kfVar.gq());
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVarGb2 = kfVar.pFY().gb();
            this.Ofk = gbVarGb2;
            gbVarGb2.gb(this);
            gbVar.gb(gbVarGb2);
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVarGb3 = kfVar.ax().gb();
            this.id = gbVarGb3;
            gbVarGb3.gb(this);
            gbVar.gb(gbVarGb3);
            return;
        }
        this.Ofk = null;
        this.id = null;
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        if (this.cHk) {
            return;
        }
        com.bytedance.adsdk.pFY.jK.gb("FillContent#draw");
        this.ax.setColor((com.bytedance.adsdk.pFY.cHk.jK.gb((int) ((((i / 255.0f) * this.id.Czi().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.bytedance.adsdk.pFY.gb.pFY.pFY) this.Ofk).id() & ViewCompat.MEASURED_SIZE_MASK));
        com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> gbVar = this.LQ;
        if (gbVar != null) {
            this.ax.setColorFilter(gbVar.Czi());
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVar2 = this.Rct;
        if (gbVar2 != null) {
            float fFloatValue = gbVar2.Czi().floatValue();
            if (fFloatValue == 0.0f) {
                this.ax.setMaskFilter(null);
            } else if (fFloatValue != this.gb) {
                this.ax.setMaskFilter(this.gq.pFY(fFloatValue));
            }
            this.gb = fFloatValue;
        }
        com.bytedance.adsdk.pFY.gb.pFY.ax axVar = this.Db;
        if (axVar != null) {
            axVar.gb(this.ax);
        }
        this.pFY.reset();
        for (int i2 = 0; i2 < this.Czi.size(); i2++) {
            this.pFY.addPath(this.Czi.get(i2).gq(), matrix);
        }
        canvas.drawPath(this.pFY, this.ax);
        com.bytedance.adsdk.pFY.jK.pFY("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        this.pFY.reset();
        for (int i = 0; i < this.Czi.size(); i++) {
            this.pFY.addPath(this.Czi.get(i).gq(), matrix);
        }
        this.pFY.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
