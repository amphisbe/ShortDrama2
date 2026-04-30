package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Path;
import com.bytedance.adsdk.pFY.gb.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class fw implements Db, gb.InterfaceC0192gb {
    private final boolean ax;
    private boolean cHk;
    private final com.bytedance.adsdk.pFY.id gq;
    private final com.bytedance.adsdk.pFY.gb.pFY.Db jK;
    private final String pFY;
    private final Path gb = new Path();
    private final pFY Czi = new pFY();

    private void pFY() {
        this.cHk = false;
        this.gq.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        pFY();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(java.util.List<com.bytedance.adsdk.pFY.gb.gb.ax> r6, java.util.List<com.bytedance.adsdk.pFY.gb.gb.ax> r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L39
            java.lang.Object r1 = r6.get(r0)
            com.bytedance.adsdk.pFY.gb.gb.ax r1 = (com.bytedance.adsdk.pFY.gb.gb.ax) r1
            boolean r2 = r1 instanceof com.bytedance.adsdk.pFY.gb.gb.eo
            if (r2 == 0) goto L26
            r2 = r1
            com.bytedance.adsdk.pFY.gb.gb.eo r2 = (com.bytedance.adsdk.pFY.gb.gb.eo) r2
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r3 = r2.pFY()
            com.bytedance.adsdk.pFY.ax.pFY.BPf$gb r4 = com.bytedance.adsdk.pFY.ax.pFY.BPf.gb.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            com.bytedance.adsdk.pFY.gb.gb.pFY r1 = r5.Czi
            r1.gb(r2)
            r2.gb(r5)
            goto L36
        L26:
            boolean r2 = r1 instanceof com.bytedance.adsdk.pFY.gb.gb.BPf
            if (r2 == 0) goto L36
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            com.bytedance.adsdk.pFY.gb.gb.BPf r1 = (com.bytedance.adsdk.pFY.gb.gb.BPf) r1
            r7.add(r1)
        L36:
            int r0 = r0 + 1
            goto L2
        L39:
            com.bytedance.adsdk.pFY.gb.pFY.Db r6 = r5.jK
            r6.gb(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.gb.gb.fw.gb(java.util.List, java.util.List):void");
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.Db
    public Path gq() {
        if (this.cHk) {
            return this.gb;
        }
        this.gb.reset();
        if (this.ax) {
            this.cHk = true;
            return this.gb;
        }
        Path pathCzi = this.jK.Czi();
        if (pathCzi == null) {
            return this.gb;
        }
        this.gb.set(pathCzi);
        this.gb.setFillType(Path.FillType.EVEN_ODD);
        this.Czi.gb(this.gb);
        this.cHk = true;
        return this.gb;
    }

    public fw(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.ZMn zMn) {
        this.pFY = zMn.gb();
        this.ax = zMn.ax();
        this.gq = idVar;
        com.bytedance.adsdk.pFY.gb.pFY.Db dbGb = zMn.pFY().gb();
        this.jK = dbGb;
        gbVar.gb(dbGb);
        dbGb.gb(this);
    }
}
