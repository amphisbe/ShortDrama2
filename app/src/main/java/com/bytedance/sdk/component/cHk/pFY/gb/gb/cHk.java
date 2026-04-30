package com.bytedance.sdk.component.cHk.pFY.gb.gb;

import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.Czi;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class cHk implements gq {
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.cHk Czi;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Db;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Is;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb LQ;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Ofk;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb Rct;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.gb ax;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.ax cHk;
    jK gb = Ofk.Czi().gq();
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.pFY gq;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb id;
    private Czi jK;
    private com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.jK pFY;
    private Queue<String> pn;

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(int i, long j) {
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
        try {
            byte bGq = gbVar.gq();
            byte bJK = gbVar.jK();
            if (bGq == 0 && bJK == 1 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
                this.pFY.gb(gbVar);
                return;
            }
            if (bGq == 3 && bJK == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
                this.gq.gb(gbVar);
                return;
            }
            if (bGq == 0 && bJK == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
                this.ax.gb(gbVar);
                return;
            }
            if (bGq == 1 && bJK == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
                this.jK.gb(gbVar);
                return;
            }
            if (bGq == 1 && bJK == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
                this.cHk.gb(gbVar);
            } else if (bGq == 2 && bJK == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
                this.Czi.gb(gbVar);
            }
        } catch (Throwable unused) {
        }
    }

    public cHk(Queue<String> queue) {
        this.pn = queue;
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarRct = Ofk.Czi().Rct();
            this.Ofk = gbVarRct;
            this.pFY = new com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.jK(gbVarRct, queue);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
            if (Ofk.Czi().LQ() != null) {
                this.LQ = Ofk.Czi().LQ();
            } else {
                this.LQ = Ofk.Czi().Db();
            }
            this.gq = new com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.pFY(this.LQ, queue);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarDb = Ofk.Czi().Db();
            this.id = gbVarDb;
            this.ax = new com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.gb(gbVarDb, queue);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarDb2 = Ofk.Czi().Db();
            this.Is = gbVarDb2;
            this.jK = new Czi(gbVarDb2, queue);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarPn = Ofk.Czi().pn();
            this.Rct = gbVarPn;
            this.cHk = new com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.ax(gbVarPn, queue);
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVarKf = Ofk.Czi().kf();
            this.Db = gbVarKf;
            this.Czi = new com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.cHk(gbVarKf, queue);
        }
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(int i, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar = list.get(0);
        byte bJK = gbVar.jK();
        byte bGq = gbVar.gq();
        if (bGq == 0 && bJK == 1 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb()) {
            this.pFY.gb(i, list);
            return;
        }
        if (bGq == 3 && bJK == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK()) {
            this.gq.gb(i, list);
            return;
        }
        if (bGq == 0 && bJK == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY()) {
            this.ax.gb(i, list);
            return;
        }
        if (bGq == 1 && bJK == 2 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax()) {
            this.jK.gb(i, list);
            return;
        }
        if (bGq == 1 && bJK == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq()) {
            this.cHk.gb(i, list);
        } else if (bGq == 2 && bJK == 3 && com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk()) {
            this.Czi.gb(i, list);
        }
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(int i, int i2, List<String> list) {
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb;
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb2;
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb3;
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb4;
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb5;
        List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb6;
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb() && this.pFY.pFY(i, i2) && (listGb6 = this.pFY.gb(i, i2)) != null && listGb6.size() != 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.fw(), 1);
            return listGb6;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK() && this.gq.pFY(i, i2) && (listGb5 = this.gq.gb(i, i2)) != null && listGb5.size() != 0) {
            return listGb5;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY() && this.ax.pFY(i, i2) && (listGb4 = this.ax.gb(i, i2)) != null && listGb4.size() != 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.BPf(), 1);
            return listGb4;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax() && this.jK.pFY(i, i2) && (listGb3 = this.jK.gb(i, i2)) != null && listGb3.size() != 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.CJb(), 1);
            return listGb3;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq() && this.cHk.pFY(i, i2) && (listGb2 = this.cHk.gb(i, i2)) != null && listGb2.size() != 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.eo(), 1);
            return listGb2;
        }
        if (!com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk() || !this.Czi.pFY(i, i2) || (listGb = this.Czi.gb(i, i2)) == null || listGb.size() == 0) {
            return null;
        }
        return listGb;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public boolean gb(int i, boolean z) {
        com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.cHk chk;
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.ax axVar;
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar2;
        Czi czi;
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar3;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.gb gbVar4;
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar5;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.pFY pfy;
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar6;
        com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.jK jKVar;
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar7;
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb() && (jKVar = this.pFY) != null && (gbVar7 = this.Ofk) != null && jKVar.pFY(i, gbVar7.gb())) {
            return true;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.jK() && (pfy = this.gq) != null && (gbVar6 = this.LQ) != null && pfy.pFY(i, gbVar6.gb())) {
            return true;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.pFY() && (gbVar4 = this.ax) != null && (gbVar5 = this.id) != null && gbVar4.pFY(i, gbVar5.gb())) {
            return true;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.ax() && (czi = this.jK) != null && (gbVar3 = this.Is) != null && czi.pFY(i, gbVar3.gb())) {
            return true;
        }
        if (!com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gq() || (axVar = this.cHk) == null || (gbVar2 = this.Rct) == null || !axVar.pFY(i, gbVar2.gb())) {
            return com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.cHk() && (chk = this.Czi) != null && (gbVar = this.Db) != null && chk.pFY(i, gbVar.gb());
        }
        return true;
    }
}
