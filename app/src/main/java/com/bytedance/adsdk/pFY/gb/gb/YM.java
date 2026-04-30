package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class YM implements Db, Is, LQ, jK, gb.InterfaceC0192gb {
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> Czi;
    private gq LQ;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> Ofk;
    private final com.bytedance.adsdk.pFY.id ax;
    private final boolean cHk;
    private final com.bytedance.adsdk.pFY.ax.ax.gb gq;
    private final com.bytedance.adsdk.pFY.gb.pFY.YM id;
    private final String jK;
    private final Matrix gb = new Matrix();
    private final Path pFY = new Path();

    @Override // com.bytedance.adsdk.pFY.gb.gb.LQ
    public void gb(ListIterator<ax> listIterator) {
        if (this.LQ != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.LQ = new gq(this.ax, this.gq, "Repeater", this.cHk, arrayList, null);
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.Db
    public Path gq() {
        Path pathGq = this.LQ.gq();
        this.pFY.reset();
        float fFloatValue = this.Czi.Czi().floatValue();
        float fFloatValue2 = this.Ofk.Czi().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.gb.set(this.id.pFY(i + fFloatValue2));
            this.pFY.addPath(pathGq, this.gb);
        }
        return this.pFY;
    }

    public YM(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.Rct rct) {
        this.ax = idVar;
        this.gq = gbVar;
        this.jK = rct.gb();
        this.cHk = rct.jK();
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb = rct.pFY().gb();
        this.Czi = gbVarGb;
        gbVar.gb(gbVarGb);
        gbVarGb.gb(this);
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb2 = rct.ax().gb();
        this.Ofk = gbVarGb2;
        gbVar.gb(gbVarGb2);
        gbVarGb2.gb(this);
        com.bytedance.adsdk.pFY.gb.pFY.YM ymLQ = rct.gq().LQ();
        this.id = ymLQ;
        ymLQ.gb(gbVar);
        ymLQ.gb(this);
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
        this.LQ.gb(list, list2);
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.Czi.Czi().floatValue();
        float fFloatValue2 = this.Ofk.Czi().floatValue();
        float fFloatValue3 = this.id.pFY().Czi().floatValue() / 100.0f;
        float fFloatValue4 = this.id.ax().Czi().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.gb.set(matrix);
            float f = i2;
            this.gb.preConcat(this.id.pFY(f + fFloatValue2));
            this.LQ.gb(canvas, this.gb, (int) (i * com.bytedance.adsdk.pFY.cHk.jK.gb(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        this.LQ.gb(rectF, matrix, z);
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.ax.invalidateSelf();
    }
}
