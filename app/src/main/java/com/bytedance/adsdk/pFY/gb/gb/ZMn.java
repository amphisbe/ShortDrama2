package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.PointF;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ZMn implements BPf, gb.InterfaceC0192gb {
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> ax;
    private final com.bytedance.adsdk.pFY.id gb;
    private com.bytedance.adsdk.pFY.ax.pFY.pn gq;
    private final String pFY;

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
    }

    public com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> pFY() {
        return this.ax;
    }

    private com.bytedance.adsdk.pFY.ax.pFY.pn pFY(com.bytedance.adsdk.pFY.ax.pFY.pn pnVar) {
        List<com.bytedance.adsdk.pFY.ax.gb> listAx = pnVar.ax();
        boolean zPFY = pnVar.pFY();
        int size = listAx.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.pFY.ax.gb gbVar = listAx.get(size);
            com.bytedance.adsdk.pFY.ax.gb gbVar2 = listAx.get(gb(size - 1, listAx.size()));
            PointF pointFAx = (size != 0 || zPFY) ? gbVar2.ax() : pnVar.gb();
            i = (((size != 0 || zPFY) ? gbVar2.pFY() : pointFAx).equals(pointFAx) && gbVar.gb().equals(pointFAx) && !(!pnVar.pFY() && size == 0 && size == listAx.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.pFY.ax.pFY.pn pnVar2 = this.gq;
        if (pnVar2 == null || pnVar2.ax().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.pFY.ax.gb());
            }
            this.gq = new com.bytedance.adsdk.pFY.ax.pFY.pn(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.gq.gb(zPFY);
        return this.gq;
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.gb.invalidateSelf();
    }

    public ZMn(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.Db db) {
        this.gb = idVar;
        this.pFY = db.gb();
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb = db.pFY().gb();
        this.ax = gbVarGb;
        gbVar.gb(gbVarGb);
        gbVarGb.gb(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    @Override // com.bytedance.adsdk.pFY.gb.gb.BPf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.adsdk.pFY.ax.pFY.pn gb(com.bytedance.adsdk.pFY.ax.pFY.pn r19) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.gb.gb.ZMn.gb(com.bytedance.adsdk.pFY.ax.pFY.pn):com.bytedance.adsdk.pFY.ax.pFY.pn");
    }

    private static int pFY(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int gb(int i, int i2) {
        return i - (pFY(i, i2) * i2);
    }
}
