package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class gb implements Is, jK, gb.InterfaceC0192gb {
    private final List<com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float>> Db;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> Is;
    private final float[] LQ;
    private final com.bytedance.adsdk.pFY.id Ofk;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Integer> Rct;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> YM;
    private com.bytedance.adsdk.pFY.gb.pFY.ax ZMn;
    float ax;
    protected final com.bytedance.adsdk.pFY.ax.ax.gb gb;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> kf;
    final Paint pFY;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> pn;
    private final PathMeasure gq = new PathMeasure();
    private final Path jK = new Path();
    private final Path cHk = new Path();
    private final RectF Czi = new RectF();
    private final List<C0191gb> id = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.gb.gb.gb$gb, reason: collision with other inner class name */
    public static final class C0191gb {
        private final List<Db> gb;
        private final eo pFY;

        private C0191gb(eo eoVar) {
            this.gb = new ArrayList();
            this.pFY = eoVar;
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.Ofk.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(java.util.List<com.bytedance.adsdk.pFY.gb.gb.ax> r8, java.util.List<com.bytedance.adsdk.pFY.gb.gb.ax> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            com.bytedance.adsdk.pFY.gb.gb.ax r3 = (com.bytedance.adsdk.pFY.gb.gb.ax) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.pFY.gb.gb.eo
            if (r4 == 0) goto L1f
            com.bytedance.adsdk.pFY.gb.gb.eo r3 = (com.bytedance.adsdk.pFY.gb.gb.eo) r3
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r4 = r3.pFY()
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r5 = com.bytedance.adsdk.pFY.ax.pFY.BPf.gb.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.gb(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            com.bytedance.adsdk.pFY.gb.gb.ax r3 = (com.bytedance.adsdk.pFY.gb.gb.ax) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.pFY.gb.gb.eo
            if (r4 == 0) goto L55
            r4 = r3
            com.bytedance.adsdk.pFY.gb.gb.eo r4 = (com.bytedance.adsdk.pFY.gb.gb.eo) r4
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r5 = r4.pFY()
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r6 = com.bytedance.adsdk.pFY.ax.pFY.BPf.gb.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<com.bytedance.adsdk.pFY.gb.gb.gb$gb> r3 = r7.id
            r3.add(r0)
        L4c:
            com.bytedance.adsdk.pFY.gb.gb.gb$gb r0 = new com.bytedance.adsdk.pFY.gb.gb.gb$gb
            r0.<init>(r4)
            r4.gb(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof com.bytedance.adsdk.pFY.gb.gb.Db
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            com.bytedance.adsdk.pFY.gb.gb.gb$gb r0 = new com.bytedance.adsdk.pFY.gb.gb.gb$gb
            r0.<init>(r2)
        L60:
            java.util.List r4 = com.bytedance.adsdk.pFY.gb.gb.gb.C0191gb.gb(r0)
            com.bytedance.adsdk.pFY.gb.gb.Db r3 = (com.bytedance.adsdk.pFY.gb.gb.Db) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<com.bytedance.adsdk.pFY.gb.gb.gb$gb> r8 = r7.id
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.gb.gb.gb.gb(java.util.List, java.util.List):void");
    }

    public gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.pFY.ax.gb.gq gqVar, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, List<com.bytedance.adsdk.pFY.ax.gb.pFY> list, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2) {
        com.bytedance.adsdk.pFY.gb.gb gbVar2 = new com.bytedance.adsdk.pFY.gb.gb(1);
        this.pFY = gbVar2;
        this.ax = 0.0f;
        this.Ofk = idVar;
        this.gb = gbVar;
        gbVar2.setStyle(Paint.Style.STROKE);
        gbVar2.setStrokeCap(cap);
        gbVar2.setStrokeJoin(join);
        gbVar2.setStrokeMiter(f);
        this.Rct = gqVar.gb();
        this.Is = pfy.gb();
        if (pfy2 == null) {
            this.pn = null;
        } else {
            this.pn = pfy2.gb();
        }
        this.Db = new ArrayList(list.size());
        this.LQ = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.Db.add(list.get(i).gb());
        }
        gbVar.gb(this.Rct);
        gbVar.gb(this.Is);
        for (int i2 = 0; i2 < this.Db.size(); i2++) {
            gbVar.gb(this.Db.get(i2));
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> gbVar3 = this.pn;
        if (gbVar3 != null) {
            gbVar.gb(gbVar3);
        }
        this.Rct.gb(this);
        this.Is.gb(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.Db.get(i3).gb(this);
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> gbVar4 = this.pn;
        if (gbVar4 != null) {
            gbVar4.gb(this);
        }
        if (gbVar.LQ() != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb = gbVar.LQ().gb().gb();
            this.YM = gbVarGb;
            gbVarGb.gb(this);
            gbVar.gb(this.YM);
        }
        if (gbVar.Is() != null) {
            this.ZMn = new com.bytedance.adsdk.pFY.gb.pFY.ax(this, gbVar, gbVar.Is());
        }
    }

    public void gb(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.pFY.jK.gb("StrokeContent#draw");
        if (com.bytedance.adsdk.pFY.cHk.cHk.pFY(matrix)) {
            com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#draw");
            return;
        }
        this.pFY.setAlpha(com.bytedance.adsdk.pFY.cHk.jK.gb((int) ((((i / 255.0f) * ((com.bytedance.adsdk.pFY.gb.pFY.cHk) this.Rct).id()) / 100.0f) * 255.0f), 0, 255));
        this.pFY.setStrokeWidth(((com.bytedance.adsdk.pFY.gb.pFY.gq) this.Is).id() * com.bytedance.adsdk.pFY.cHk.cHk.gb(matrix));
        if (this.pFY.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#draw");
            return;
        }
        gb(matrix);
        com.bytedance.adsdk.pFY.gb.pFY.gb<ColorFilter, ColorFilter> gbVar = this.kf;
        if (gbVar != null) {
            this.pFY.setColorFilter(gbVar.Czi());
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVar2 = this.YM;
        if (gbVar2 != null) {
            float fFloatValue = gbVar2.Czi().floatValue();
            if (fFloatValue == 0.0f) {
                this.pFY.setMaskFilter(null);
            } else if (fFloatValue != this.ax) {
                this.pFY.setMaskFilter(this.gb.pFY(fFloatValue));
            }
            this.ax = fFloatValue;
        }
        com.bytedance.adsdk.pFY.gb.pFY.ax axVar = this.ZMn;
        if (axVar != null) {
            axVar.gb(this.pFY);
        }
        for (int i2 = 0; i2 < this.id.size(); i2++) {
            C0191gb c0191gb = this.id.get(i2);
            if (c0191gb.pFY != null) {
                gb(canvas, c0191gb, matrix);
            } else {
                com.bytedance.adsdk.pFY.jK.gb("StrokeContent#buildPath");
                this.jK.reset();
                for (int size = c0191gb.gb.size() - 1; size >= 0; size--) {
                    this.jK.addPath(((Db) c0191gb.gb.get(size)).gq(), matrix);
                }
                com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#buildPath");
                com.bytedance.adsdk.pFY.jK.gb("StrokeContent#drawPath");
                canvas.drawPath(this.jK, this.pFY);
                com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(android.graphics.Canvas r17, com.bytedance.adsdk.pFY.gb.gb.gb.C0191gb r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.gb.gb.gb.gb(android.graphics.Canvas, com.bytedance.adsdk.pFY.gb.gb.gb$gb, android.graphics.Matrix):void");
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        com.bytedance.adsdk.pFY.jK.gb("StrokeContent#getBounds");
        this.jK.reset();
        for (int i = 0; i < this.id.size(); i++) {
            C0191gb c0191gb = this.id.get(i);
            for (int i2 = 0; i2 < c0191gb.gb.size(); i2++) {
                this.jK.addPath(((Db) c0191gb.gb.get(i2)).gq(), matrix);
            }
        }
        this.jK.computeBounds(this.Czi, false);
        float fId = ((com.bytedance.adsdk.pFY.gb.pFY.gq) this.Is).id();
        RectF rectF2 = this.Czi;
        float f = fId / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.Czi);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#getBounds");
    }

    private void gb(Matrix matrix) {
        com.bytedance.adsdk.pFY.jK.gb("StrokeContent#applyDashPattern");
        if (this.Db.isEmpty()) {
            com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#applyDashPattern");
            return;
        }
        float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb(matrix);
        for (int i = 0; i < this.Db.size(); i++) {
            this.LQ[i] = this.Db.get(i).Czi().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.LQ;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.LQ;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.LQ;
            fArr3[i] = fArr3[i] * fGb;
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> gbVar = this.pn;
        this.pFY.setPathEffect(new DashPathEffect(this.LQ, gbVar == null ? 0.0f : fGb * gbVar.Czi().floatValue()));
        com.bytedance.adsdk.pFY.jK.pFY("StrokeContent#applyDashPattern");
    }
}
