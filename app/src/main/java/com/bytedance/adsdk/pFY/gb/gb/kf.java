package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.pFY.gb.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class kf implements Db, Is, gb.InterfaceC0192gb {
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, PointF> Czi;
    private boolean Is;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> Ofk;
    private final String ax;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, PointF> cHk;
    private final boolean gq;
    private final com.bytedance.adsdk.pFY.id jK;
    private final Path gb = new Path();
    private final RectF pFY = new RectF();
    private final pFY id = new pFY();
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> LQ = null;

    private void pFY() {
        this.Is = false;
        this.jK.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        pFY();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(java.util.List<com.bytedance.adsdk.pFY.gb.gb.ax> r5, java.util.List<com.bytedance.adsdk.pFY.gb.gb.ax> r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            com.bytedance.adsdk.pFY.gb.gb.ax r0 = (com.bytedance.adsdk.pFY.gb.gb.ax) r0
            boolean r1 = r0 instanceof com.bytedance.adsdk.pFY.gb.gb.eo
            if (r1 == 0) goto L25
            r1 = r0
            com.bytedance.adsdk.pFY.gb.gb.eo r1 = (com.bytedance.adsdk.pFY.gb.gb.eo) r1
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r2 = r1.pFY()
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r3 = com.bytedance.adsdk.pFY.ax.pFY.BPf.gb.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            com.bytedance.adsdk.pFY.gb.gb.pFY r0 = r4.id
            r0.gb(r1)
            r1.gb(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof com.bytedance.adsdk.pFY.gb.gb.ZMn
            if (r1 == 0) goto L31
            com.bytedance.adsdk.pFY.gb.gb.ZMn r0 = (com.bytedance.adsdk.pFY.gb.gb.ZMn) r0
            com.bytedance.adsdk.pFY.gb.pFY.gb r0 = r0.pFY()
            r4.LQ = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.gb.gb.kf.gb(java.util.List, java.util.List):void");
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.Db
    public Path gq() {
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVar;
        if (this.Is) {
            return this.gb;
        }
        this.gb.reset();
        if (this.gq) {
            this.Is = true;
            return this.gb;
        }
        PointF pointFCzi = this.Czi.Czi();
        float f = pointFCzi.x / 2.0f;
        float f2 = pointFCzi.y / 2.0f;
        com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> gbVar2 = this.Ofk;
        float fId = gbVar2 == null ? 0.0f : ((com.bytedance.adsdk.pFY.gb.pFY.gq) gbVar2).id();
        if (fId == 0.0f && (gbVar = this.LQ) != null) {
            fId = Math.min(gbVar.Czi().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fId > fMin) {
            fId = fMin;
        }
        PointF pointFCzi2 = this.cHk.Czi();
        this.gb.moveTo(pointFCzi2.x + f, (pointFCzi2.y - f2) + fId);
        this.gb.lineTo(pointFCzi2.x + f, (pointFCzi2.y + f2) - fId);
        if (fId > 0.0f) {
            RectF rectF = this.pFY;
            float f3 = pointFCzi2.x;
            float f4 = fId * 2.0f;
            float f5 = pointFCzi2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.gb.arcTo(this.pFY, 0.0f, 90.0f, false);
        }
        this.gb.lineTo((pointFCzi2.x - f) + fId, pointFCzi2.y + f2);
        if (fId > 0.0f) {
            RectF rectF2 = this.pFY;
            float f6 = pointFCzi2.x;
            float f7 = pointFCzi2.y;
            float f8 = fId * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.gb.arcTo(this.pFY, 90.0f, 90.0f, false);
        }
        this.gb.lineTo(pointFCzi2.x - f, (pointFCzi2.y - f2) + fId);
        if (fId > 0.0f) {
            RectF rectF3 = this.pFY;
            float f9 = pointFCzi2.x;
            float f10 = pointFCzi2.y;
            float f11 = fId * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.gb.arcTo(this.pFY, 180.0f, 90.0f, false);
        }
        this.gb.lineTo((pointFCzi2.x + f) - fId, pointFCzi2.y - f2);
        if (fId > 0.0f) {
            RectF rectF4 = this.pFY;
            float f12 = pointFCzi2.x;
            float f13 = fId * 2.0f;
            float f14 = pointFCzi2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.gb.arcTo(this.pFY, 270.0f, 90.0f, false);
        }
        this.gb.close();
        this.id.gb(this.gb);
        this.Is = true;
        return this.gb;
    }

    public kf(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.Is is) {
        this.ax = is.gb();
        this.gq = is.jK();
        this.jK = idVar;
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb = is.gq().gb();
        this.cHk = gbVarGb;
        com.bytedance.adsdk.pFY.gb.pFY.gb<PointF, PointF> gbVarGb2 = is.ax().gb();
        this.Czi = gbVarGb2;
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb3 = is.pFY().gb();
        this.Ofk = gbVarGb3;
        gbVar.gb(gbVarGb);
        gbVar.gb(gbVarGb2);
        gbVar.gb(gbVarGb3);
        gbVarGb.gb(this);
        gbVarGb2.gb(this);
        gbVarGb3.gb(this);
    }
}
