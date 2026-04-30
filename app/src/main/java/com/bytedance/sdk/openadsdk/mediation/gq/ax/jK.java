package com.bytedance.sdk.openadsdk.mediation.gq.ax;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.LQ;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.ax.gq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class jK implements gq {
    @Override // com.bytedance.sdk.openadsdk.mediation.gq.ax.gq
    public void gb(Map<String, com.bytedance.sdk.openadsdk.mediation.gb.jK> map, Context context, final pFY pfy, final gq.gb gbVar) {
        if (pfy != null && pfy.gb != null && pfy.gq != null && !Wm.gb(pfy.pFY)) {
            String strUF = pfy.gq.UF();
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(pfy.gb.kf()) + "start server bidding network request...");
            cHk.gb(pfy.gb, strUF);
            final id idVar = new id();
            final int[] iArr = {4};
            com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.gb().gb(map, context, pfy.gb, pfy.pFY, pfy.ax, pfy.gq, pfy.jK, pfy.cHk, idVar, new gb.InterfaceC0338gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.ax.jK.1
                @Override // com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.InterfaceC0338gb
                public void gb(LQ lq) {
                    jK jKVar = jK.this;
                    id idVar2 = idVar;
                    pFY pfy2 = pfy;
                    jKVar.gb(idVar2, pfy2.gb, pfy2.gq, iArr[0], lq, gbVar);
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.gq.LQ.gb.InterfaceC0338gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                    jK.this.gb(idVar, iArr[0], gbVar2, pfy.gb, gbVar);
                }
            });
            return;
        }
        gbVar.gb(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(id idVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar, int i, LQ lq, gq.gb gbVar) {
        int i2;
        gb gbVar2;
        int i3;
        kf kfVarCHk;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response.......");
        long jJK = idVar.jK();
        if (jKVar != null && lq != null && !Wm.gb(lq.gb())) {
            List<Is> listGb = lq.gb();
            gbVar2 = new gb();
            gbVar2.Ofk = listGb.size();
            gbVar2.id = listGb;
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("winners : {");
            for (Is is : listGb) {
                if (is != null && (kfVarCHk = jKVar.cHk(is.id())) != null) {
                    kf kfVarGq = kfVarCHk.gq();
                    sb.append(" [ AdnName:" + kfVarGq.pn() + ",slotId:" + kfVarGq.YM() + ",loadSort:" + kfVarGq.ED() + ",showSort:" + kfVarGq.bwT() + "] ");
                    kfVarGq.gb(is);
                    is.gb(kfVarCHk.Xia());
                    arrayList.add(kfVarGq);
                }
            }
            sb.append("}");
            if (Wm.gb(arrayList)) {
                i2 = Wm.gb(lq.jK()) ? i : 2;
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response failed...: data is returned, but no winner data...");
            } else {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response successfully...:" + sb.toString());
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.addAll(arrayList);
                List<kf> listGb2 = gb(lq.jK(), jKVar);
                if (listGb2 != null && listGb2.size() > 0) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response is successful...waterfall+server bidding material...");
                    copyOnWriteArrayList.addAll(listGb2);
                    i3 = 1;
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response is successful...server bidding material...");
                    i3 = 3;
                }
                gbVar2.gb = copyOnWriteArrayList;
                i2 = i3;
            }
        } else {
            i2 = (lq == null || Wm.gb(lq.jK())) ? i : 2;
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response failed...no serverBiddingModel related data was returned");
            gbVar2 = null;
        }
        if (lq != null) {
            String strAx = lq.ax();
            if (!TextUtils.isEmpty(strAx)) {
                if (gbVar2 == null) {
                    gbVar2 = new gb();
                }
                gbVar2.ax = strAx;
            }
            if (lq.gq()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding found that the config has expired, and the configuration needs to be pulled again...:");
                if (gbVar2 == null) {
                    gbVar2 = new gb();
                }
                gbVar2.pFY = true;
            }
            if (!Wm.gb(lq.pFY())) {
                if (gbVar2 == null) {
                    gbVar2 = new gb();
                }
                gbVar2.gq = lq.pFY();
            }
        }
        if (gbVar2 == null) {
            gbVar2 = new gb();
        }
        gbVar2.jK = i2;
        gbVar2.cHk = jJK;
        if (gbVar != null) {
            gbVar.gb(gbVar2, idVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(id idVar, int i, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, gq.gb gbVar2) {
        int i2 = (gbVar == null || gbVar.gb != -1) ? 5 : 4;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(axVar.kf()) + "server bidding network request response failed...onFail result:" + i2);
        gb gbVar3 = new gb();
        gbVar3.jK = i2;
        gbVar3.cHk = idVar.jK();
        gbVar3.Czi = gbVar;
        if (gbVar2 != null) {
            gbVar2.gb(gbVar3, idVar);
        }
    }

    private List<kf> gb(List<kf> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar) {
        ArrayList arrayList = null;
        if (list != null && list.size() != 0 && jKVar != null && jKVar.vA() != null && jKVar.vA().size() != 0) {
            arrayList = new ArrayList();
            for (kf kfVar : jKVar.vA()) {
                Iterator<kf> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        kf next = it.next();
                        if (kfVar != null && next != null && kfVar.ZMn() == 0 && !TextUtils.isEmpty(kfVar.YM()) && kfVar.YM().equals(next.YM())) {
                            arrayList.add(kfVar);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
