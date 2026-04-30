package com.bytedance.sdk.openadsdk.mediation.Rct.gq;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private static volatile gb gb;
    private final Map<String, CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>> pFY = new ConcurrentHashMap();

    public void ax(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        axVar.ax(true);
        if (axVar.jK().BPf()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_remove_ad") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.2
                @Override // java.lang.Runnable
                public void run() {
                    List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> list;
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = axVar.jK();
                    if (pfyJK == null || (list = (List) gb.this.pFY.get(pfyJK.pFY())) == null || list.isEmpty()) {
                        return;
                    }
                    for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 : list) {
                        if (axVar2 != null && axVar2.LQ()) {
                            list.remove(axVar2);
                        }
                    }
                }
            });
        }
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public void pFY(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_preload") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = axVar;
                if (axVar2 == null) {
                    return;
                }
                final Is isGq = axVar2.gq();
                if (isGq == null) {
                    jK.gb(PAGMUserInfoForSegment.TAG, "request is null");
                    return;
                }
                if (isGq.pn() == 2 || isGq.BPf().eo() == 2 || isGq.BPf().eo() == 3) {
                    jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), "test mode or ad unit preload open");
                    return;
                }
                if (isGq.Is() == 1) {
                    jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), "banner can not preload");
                    return;
                }
                final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK = axVar.jK();
                if (pfyJK == null) {
                    jK.gb(PAGMUserInfoForSegment.TAG, "ad placement is null");
                    return;
                }
                if (!pfyJK.CJb() || !pfyJK.BPf() || pfyJK.eo()) {
                    jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), pfyJK.pFY(), "pre request not open");
                    return;
                }
                int iIs = isGq.Is();
                Is isGb = isGq.gb();
                cHk<?> chkGb = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gq.gb(iIs);
                if (chkGb != null) {
                    chkGb.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk(isGb, pfyJK), new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                        public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3) {
                            jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), pfyJK.pFY(), " pre load success");
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                        public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                            jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), pfyJK.pFY(), " pre load fail: ", Integer.valueOf(gbVar.gb()), gbVar.pFY());
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                        public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar3) {
                            jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), pfyJK.pFY(), " pre load success after timeout");
                        }
                    });
                } else {
                    jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), pfyJK.pFY(), "create adapter loader failed");
                }
            }
        });
    }

    private boolean gq(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        if (axVar.LQ()) {
            return false;
        }
        return axVar.CJb();
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyJK;
        if (axVar == null || (pfyJK = axVar.jK()) == null) {
            return;
        }
        if (!pfyJK.BPf() || pfyJK.eo()) {
            jK.gb(PAGMUserInfoForSegment.TAG, pfyJK.pFY(), "not open reuse");
            return;
        }
        jK.gb(PAGMUserInfoForSegment.TAG, pfyJK.pFY(), "save ad");
        String strPFY = pfyJK.pFY();
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> copyOnWriteArrayList = this.pFY.get(strPFY);
        if (copyOnWriteArrayList != null) {
            if (gb(copyOnWriteArrayList, axVar)) {
                return;
            }
            copyOnWriteArrayList.add(axVar);
        } else {
            CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList2.add(axVar);
            this.pFY.put(strPFY, copyOnWriteArrayList2);
        }
    }

    public synchronized com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, Is is) {
        if (pfy == null) {
            jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " config is null");
            return null;
        }
        if (pfy.BPf() && !pfy.eo()) {
            String strPFY = pfy.pFY();
            jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), strPFY, ": check has cache: ");
            CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> copyOnWriteArrayList = this.pFY.get(strPFY);
            if (copyOnWriteArrayList == null) {
                jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), strPFY, ": no cache");
                return null;
            }
            for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar = copyOnWriteArrayList.get(i);
                if (axVar != null && !axVar.id() && gb(axVar, is)) {
                    if (gq(axVar)) {
                        axVar.pFY(true);
                        jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), strPFY, ": hit cache");
                        return axVar;
                    }
                    copyOnWriteArrayList.remove(axVar);
                }
            }
            for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 = copyOnWriteArrayList.get(i2);
                if (axVar2 != null && axVar2.id() && gb(axVar2, is)) {
                    if (gq(axVar2)) {
                        jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), strPFY, ": hit cache2");
                        return axVar2;
                    }
                    copyOnWriteArrayList.remove(axVar2);
                }
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(is, pfy);
            jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), strPFY, ": filter no cache");
            return null;
        }
        jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " can not reused");
        return null;
    }

    private boolean gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar, Is is) {
        return axVar.gq().id() == is.id() && axVar.gq().LQ() == is.LQ() && axVar.gq().gq() == is.gq();
    }

    private boolean gb(List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> list, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar2 : list) {
            if (axVar != null && axVar2 == axVar) {
                return true;
            }
        }
        return false;
    }
}
