package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pn {
    private boolean ax;
    private final List<com.bytedance.adsdk.pFY.ax.gb> gb;
    private PointF pFY;

    public pn(PointF pointF, boolean z, List<com.bytedance.adsdk.pFY.ax.gb> list) {
        this.pFY = pointF;
        this.ax = z;
        this.gb = new ArrayList(list);
    }

    public void gb(float f, float f2) {
        if (this.pFY == null) {
            this.pFY = new PointF();
        }
        this.pFY.set(f, f2);
    }

    public List<com.bytedance.adsdk.pFY.ax.gb> ax() {
        return this.gb;
    }

    public boolean pFY() {
        return this.ax;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.gb.size() + "closed=" + this.ax + AbstractJsonLexerKt.END_OBJ;
    }

    public PointF gb() {
        return this.pFY;
    }

    public pn() {
        this.gb = new ArrayList();
    }

    public void gb(boolean z) {
        this.ax = z;
    }

    public void gb(pn pnVar, pn pnVar2, float f) {
        if (this.pFY == null) {
            this.pFY = new PointF();
        }
        this.ax = pnVar.pFY() || pnVar2.pFY();
        if (pnVar.ax().size() != pnVar2.ax().size()) {
            pnVar.ax().size();
            pnVar2.ax().size();
        }
        int iMin = Math.min(pnVar.ax().size(), pnVar2.ax().size());
        if (this.gb.size() < iMin) {
            for (int size = this.gb.size(); size < iMin; size++) {
                this.gb.add(new com.bytedance.adsdk.pFY.ax.gb());
            }
        } else if (this.gb.size() > iMin) {
            for (int size2 = this.gb.size() - 1; size2 >= iMin; size2--) {
                List<com.bytedance.adsdk.pFY.ax.gb> list = this.gb;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFGb = pnVar.gb();
        PointF pointFGb2 = pnVar2.gb();
        gb(com.bytedance.adsdk.pFY.cHk.jK.gb(pointFGb.x, pointFGb2.x, f), com.bytedance.adsdk.pFY.cHk.jK.gb(pointFGb.y, pointFGb2.y, f));
        for (int size3 = this.gb.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.pFY.ax.gb gbVar = pnVar.ax().get(size3);
            com.bytedance.adsdk.pFY.ax.gb gbVar2 = pnVar2.ax().get(size3);
            PointF pointFGb3 = gbVar.gb();
            PointF pointFPFY = gbVar.pFY();
            PointF pointFAx = gbVar.ax();
            PointF pointFGb4 = gbVar2.gb();
            PointF pointFPFY2 = gbVar2.pFY();
            PointF pointFAx2 = gbVar2.ax();
            this.gb.get(size3).gb(com.bytedance.adsdk.pFY.cHk.jK.gb(pointFGb3.x, pointFGb4.x, f), com.bytedance.adsdk.pFY.cHk.jK.gb(pointFGb3.y, pointFGb4.y, f));
            this.gb.get(size3).pFY(com.bytedance.adsdk.pFY.cHk.jK.gb(pointFPFY.x, pointFPFY2.x, f), com.bytedance.adsdk.pFY.cHk.jK.gb(pointFPFY.y, pointFPFY2.y, f));
            this.gb.get(size3).ax(com.bytedance.adsdk.pFY.cHk.jK.gb(pointFAx.x, pointFAx2.x, f), com.bytedance.adsdk.pFY.cHk.jK.gb(pointFAx.y, pointFAx2.y, f));
        }
    }
}
