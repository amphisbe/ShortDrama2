package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.id.gb;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Czi extends jK {
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax nU;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.pFY wQM;

    private void cHk(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList<com.bytedance.sdk.openadsdk.mediation.ax.ax> arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        list.clear();
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : arrayList) {
            if (axVar != null && !axVar.kf() && axVar.YM(lw())) {
                list.add(axVar);
            }
        }
    }

    private List<com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb> iwK() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Ofk;
        if (axVar == null) {
            return null;
        }
        int iEo = axVar.eo();
        cHk(this.fw);
        cHk(this.ZMn);
        cHk(this.YM);
        ax();
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
        return listRpe.size() >= iEo ? gb(listRpe, iEo) : gb(listRpe, iEo);
    }

    private boolean pFY(String str, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : list) {
            if (axVar != null && TextUtils.equals(str, axVar.lw())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void jK() {
        List<com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb> listIwK;
        if (this.nU == null || (listIwK = iwK()) == null || listIwK.size() <= 0) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "The number of ads returned to external developers: sumlist.size =" + listIwK.size());
        }
        for (com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar : listIwK) {
            if (gbVar != null) {
                if (gbVar instanceof com.bytedance.sdk.openadsdk.mediation.gq.id.gb) {
                    ((com.bytedance.sdk.openadsdk.mediation.gq.id.gb) gbVar).gb(true);
                }
                if (gbVar.Db() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, gbVar.Ofk(), LQ())) {
                    gb(gbVar.pFY(), gbVar.Ofk());
                }
            }
        }
        this.nU.gb(listIwK);
    }

    public Czi(Context context, String str) {
        super(context, str);
    }

    private void ax() {
        try {
            List<kf> listCp = Cp();
            if (listCp != null && listCp.size() > 0) {
                for (kf kfVar : listCp) {
                    if (kfVar != null) {
                        String strYM = kfVar.YM();
                        if (com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, strYM, LQ())) {
                            if (kfVar.ZMn() == 100) {
                                gb(strYM, this.fw);
                            } else if (kfVar.ZMn() == 0) {
                                gb(strYM, this.YM);
                            }
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.gb(this.fw, (Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null);
                com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.gb(this.YM, (Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null);
                com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.gb(this.ZMn, com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi.gb());
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- sorted ok");
            }
        } catch (Throwable unused) {
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi czi, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax axVar2) {
        this.nU = axVar2;
        gb(axVar, czi);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gq() {
        super.gq();
        this.nU = null;
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi czi) {
        if (Czi()) {
            this.Ofk = axVar;
            if (axVar != null) {
                axVar.gq(5);
                if (this.Ofk.eo() <= 0) {
                    this.Ofk.ax(1);
                } else if (this.Ofk.eo() > 3) {
                    this.Ofk.ax(3);
                }
            }
            this.lK = czi;
            Ofk();
        }
    }

    private void gb(String str, List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> listGb;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar;
        if (pFY(str, list) || com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(str, this.Ofk, false) != 3 || (listGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(str, this.Ofk)) == null || listGb.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar : listGb) {
            if (jKVar != null && (axVar = jKVar.gb) != null && !axVar.kf() && jKVar.gb.YM(this.cHk)) {
                list.add(jKVar.gb);
                gq(jKVar.gb);
            }
        }
    }

    private List<com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb> gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, int i) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = list.iterator();
        while (it.hasNext() && arrayList2.size() < i) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax next = it.next();
            arrayList.add(next);
            if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "");
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "show") + "Return to developer for final ad：slotId=" + next.lw() + ",slotType:" + next.QLD() + ",cpm=" + next.ixo() + ",advertisement type：" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(next.Wm()) + ",ImageMode=" + next.bwT() + ",showSort=" + next.we() + ",isExpressAd=" + next.ED());
            }
            arrayList2.add(new com.bytedance.sdk.openadsdk.mediation.gq.id.gb(next, this.Ofk, new gb.InterfaceC0345gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.Czi.1
                @Override // com.bytedance.sdk.openadsdk.mediation.gq.id.gb.InterfaceC0345gb
                public void gb() {
                    ((com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK) Czi.this).we = true;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.gq.id.gb.InterfaceC0345gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar) {
                    Czi.this.gb(gbVar, false);
                    Czi.this.gb(gbVar);
                }
            }));
            it.remove();
        }
        pFY(arrayList);
        return arrayList2;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVarPFY = gbVar.pFY();
        if (axVarPFY != null && axVarPFY.Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, gbVar.Ofk(), LQ())) {
            com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(gbVar.Ofk(), this.Ofk, this.CJb, z, this.HMo, this.lw, this.HzY, this.lK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVarPFY = gbVar.pFY();
        if (axVarPFY == null || axVarPFY.wQM() || (jKVar = this.gq) == null || jKVar.cHk()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().pFY(this.HzY, this.cHk, LQ());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax axVar = this.nU;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
        if (this.OR != 0 || this.ixo || this.wQM == null) {
            return;
        }
        this.OR = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        super.gb(list, gbVar);
        if (!(this.nU instanceof com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gq) || Wm.gb(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.bytedance.sdk.openadsdk.mediation.gq.id.gb(it.next(), this.Ofk, new gb.InterfaceC0345gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.Czi.2
                @Override // com.bytedance.sdk.openadsdk.mediation.gq.id.gb.InterfaceC0345gb
                public void gb() {
                    ((com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK) Czi.this).we = true;
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.gq.id.gb.InterfaceC0345gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar2) {
                    Czi.this.gb(gbVar2, false);
                }
            }));
        }
    }
}
