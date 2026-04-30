package com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.cHk.cHk;
import com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax extends cHk {
    private long nU;

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void jK() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public boolean n_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void pFY(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk2;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : list) {
            if (axVar != null) {
                chk2 = chk;
                pFY.gb().gb(this.cHk, new jK(axVar, chk2, this.nU, this.Ofk));
            } else {
                chk2 = chk;
            }
            chk = chk2;
        }
    }

    public ax(Context context, String str) {
        super(context, str);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, pFY.ax axVar2) {
        this.nU = SystemClock.currentThreadTimeMillis();
        pFY.gb().gb(this.cHk, this.nU);
        this.Ofk = axVar;
        this.lK = com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb(axVar);
        this.jnv = null;
        this.sF = axVar2;
        Ofk();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.cHk, com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK, com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        super.gb(gbVar, chk);
        pFY.gb().gb(this.cHk, chk.Db(), this.nU, gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void gb(List<kf> list) {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar;
        super.gb(list);
        Map<String, List<jK>> mapJK = pFY.gb().jK(this.cHk);
        if (mapJK == null || mapJK.keySet() == null) {
            return;
        }
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.ax.ax> copyOnWriteArrayList = new CopyOnWriteArrayList();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mapJK.keySet());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<jK> list2 = mapJK.get((String) it.next());
            if (list2 != null && list2.size() > 0) {
                for (jK jKVar : list2) {
                    if (jKVar != null && (axVar = jKVar.gb) != null && axVar.HzY()) {
                        copyOnWriteArrayList.add(jKVar.gb);
                    }
                }
            }
        }
        if (copyOnWriteArrayList.size() == 0) {
            return;
        }
        if (!Wm.gb(list)) {
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : copyOnWriteArrayList) {
                Iterator<kf> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        kf next = it2.next();
                        if (axVar2 != null && next != null && axVar2.lw().equals(next.YM())) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Handling pre-caching logic...Ads that have responded: " + axVar2.lw() + "It is not in the waterFall list of severBidding and needs to be removed");
                            copyOnWriteArrayList.remove(axVar2);
                            break;
                        }
                    }
                }
            }
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : copyOnWriteArrayList) {
                if (axVar3 != null) {
                    mapJK.remove(axVar3.lw());
                }
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "processing pre -cache logic ... uninvited ordinary advertisements, ordinary advertisements are filtered out");
    }
}
