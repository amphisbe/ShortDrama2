package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.pFY.ax.pFY.BPf;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk implements Db, Is, gb.InterfaceC0192gb {
    private boolean Ofk;
    private final com.bytedance.adsdk.pFY.id ax;
    private final com.bytedance.adsdk.pFY.ax.pFY.pFY cHk;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, PointF> gq;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, PointF> jK;
    private final String pFY;
    private final Path gb = new Path();
    private final pFY Czi = new pFY();

    private void pFY() {
        this.Ofk = false;
        this.ax.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        pFY();
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
        for (int i = 0; i < list.size(); i++) {
            ax axVar = list.get(i);
            if (axVar instanceof eo) {
                eo eoVar = (eo) axVar;
                if (eoVar.pFY() == BPf.gb.SIMULTANEOUSLY) {
                    this.Czi.gb(eoVar);
                    eoVar.gb(this);
                }
            }
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.Db
    public Path gq() {
        if (this.Ofk) {
            return this.gb;
        }
        this.gb.reset();
        if (this.cHk.jK()) {
            this.Ofk = true;
            return this.gb;
        }
        PointF pointFCzi = this.gq.Czi();
        float f = pointFCzi.x / 2.0f;
        float f2 = pointFCzi.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.gb.reset();
        if (this.cHk.gq()) {
            float f5 = -f2;
            this.gb.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.gb.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.gb.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.gb.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.gb.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.gb.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.gb.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.gb.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.gb.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.gb.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFCzi2 = this.jK.Czi();
        this.gb.offset(pointFCzi2.x, pointFCzi2.y);
        this.gb.close();
        this.Czi.gb(this.gb);
        this.Ofk = true;
        return this.gb;
    }

    public cHk(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.pFY pfy) {
        this.pFY = pfy.gb();
        this.ax = idVar;
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb = pfy.ax().gb();
        this.gq = gbVarGb;
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb2 = pfy.pFY().gb();
        this.jK = gbVarGb2;
        this.cHk = pfy;
        gbVar.gb(gbVarGb);
        gbVar.gb(gbVarGb2);
        gbVarGb.gb(this);
        gbVarGb2.gb(this);
    }
}
