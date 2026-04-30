package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.CJb;
import com.bytedance.sdk.openadsdk.mediation.Is.Db;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class gq extends com.bytedance.sdk.openadsdk.mediation.gq.gb.jK {
    protected boolean nU;

    public interface gb {
        void gb();
    }

    public boolean ax() {
        return this.nU;
    }

    public void gb(boolean z) {
        this.nU = z;
    }

    public boolean iwK() {
        List<kf> listCp;
        try {
            listCp = Cp();
        } catch (Throwable unused) {
            listCp = null;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        return Db.gb(this.fw, this.ZMn, this.YM, this.Ofk, this.we, this.pFY, this.cHk, LQ(), listCp, jKVar != null ? jKVar.UF() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean gb(java.util.List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf> r17, java.util.List<com.bytedance.sdk.openadsdk.mediation.ax.ax> r18, boolean r19, android.app.Activity r20, java.util.Map<java.lang.String, java.lang.Object> r21) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.cHk.gq.gb(java.util.List, java.util.List, boolean, android.app.Activity, java.util.Map):boolean");
    }

    private void jK(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar != null) {
            axVar.gb(this.Ofk, false, axVar.YM(this.cHk), axVar.kf());
        }
    }

    public void Dy() {
        boolean z = ((this.Bn.cP() == 10 || this.Bn.cP() == 8 || this.Bn.cP() == 7) && this.Bn.Ah() && this.Bn.sF() && com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().pFY(this.cHk, LQ()) != 0) ? false : true;
        if (this.Bn.Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, this.Bn.lw(), LQ())) {
            com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(this.Bn.lw(), this.Ofk, this.CJb, z, this.HMo, this.lw, this.HzY, this.lK);
        }
    }

    public void ax(final com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.gq.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = axVar;
                if (axVar2 == null || !axVar2.Ah() || !axVar.sF() || gq.this.Bn.wQM()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.pFY(gq.this.cHk, axVar.lw()) + "triggered preloading during show【" + axVar.BPf() + "】, loadSort: " + axVar.td() + ", showSort: " + axVar.we());
                com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY pfyGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb();
                gq gqVar = gq.this;
                pfyGb.pFY(gqVar.HzY, gqVar.cHk, gqVar.LQ());
            }
        });
    }

    public gq(Context context, String str) {
        super(context, str);
        this.nU = false;
    }

    private boolean Kj() {
        boolean zJK = CJb.jK(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        boolean zGq = CJb.gq(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Whether the setting is executed on a weak network: " + com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ED() + ", the current network environment: 2G-type=" + zJK + ",3G-type=" + zGq);
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ED()) {
            if (zJK || zGq) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void Lb() {
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(this.HzY, this.cHk, LQ());
    }

    public void gb(Activity activity, Map<String, Object> map, gb gbVar) {
        gq gqVar;
        Activity activity2;
        Map<String, Object> map2;
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        List<kf> listCp = null;
        String strUF = jKVar != null ? jKVar.UF() : null;
        if (map != null && (axVar = this.Ofk) != null) {
            try {
                axVar.gb((String) map.get(PAGMConst.KEY_SCENARIO));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("TTAdHeaderBidingManager", "setScenarioId error:" + th.getMessage());
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(this.Ofk, strUF);
        if (!this.we && !this.pFY.get()) {
            boolean zKj = Kj();
            List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
            try {
                listCp = Cp();
            } catch (Throwable unused) {
            }
            List<kf> list = listCp;
            if (list == null || list.size() <= 0) {
                gqVar = this;
                activity2 = activity;
                map2 = map;
            } else {
                gqVar = this;
                activity2 = activity;
                map2 = map;
                if (gqVar.gb(list, listRpe, zKj, activity2, map2)) {
                    return;
                }
            }
            if (listRpe != null && listRpe.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : listRpe) {
                    if (axVar2 != null) {
                        if (zKj) {
                            if (axVar2.sF()) {
                                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.pFY(gqVar.cHk, axVar2.lw()) + "In the case of weak networks, it has cached a good advertisement, advertising type:" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar2.Wm()) + ", isReady ():" + axVar2.YM(gqVar.cHk));
                            } else {
                                continue;
                            }
                        }
                        if (axVar2.YM(gqVar.cHk) && !axVar2.kf()) {
                            gb(axVar2, activity2, map2);
                            return;
                        }
                        jK(axVar2);
                    }
                }
                if (zKj && gqVar.Bn == null) {
                    for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : listRpe) {
                        if (axVar3 != null && axVar3.YM(gqVar.cHk) && !axVar3.kf()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.pFY(gqVar.cHk, axVar3.lw()) + "There is no good advertisement in the case of weak networks, so directly displayed according to the priority, advertising type:" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar3.Wm()) + ", isReady ():" + axVar3.YM(gqVar.cHk));
                            gb(axVar3, activity2, map2);
                            return;
                        }
                        jK(axVar3);
                    }
                }
            }
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(listRpe, gqVar.Ofk);
            if (gbVar != null) {
                gbVar.gb();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, this.Ofk);
        if (gbVar != null) {
            gbVar.gb();
        }
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, final Activity activity, final Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.gq.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = axVar;
                if (axVar2 != null) {
                    gq.this.Bn = axVar2;
                    axVar2.gb(true);
                    gq gqVar = gq.this;
                    gqVar.Bn.gb(gqVar.Ofk, true, true, false);
                    if (gq.this.Bn.Xia()) {
                        com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb gbVarGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb();
                        gq gqVar2 = gq.this;
                        if (gbVarGb.gq(gqVar2.cHk, gqVar2.Bn.lw(), gq.this.LQ())) {
                            gq gqVar3 = gq.this;
                            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 = gqVar3.Bn;
                            gqVar3.gb(axVar3, axVar3.lw());
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(gq.this.cHk, "show"));
                    sb.append("Displayed advertising type:");
                    sb.append(com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(gq.this.Bn.Wm()));
                    sb.append(", slotid:");
                    sb.append(gq.this.Bn.lw());
                    sb.append(", slottype:");
                    sb.append(gq.this.Bn.QLD());
                    sb.append(", isready ():");
                    gq gqVar4 = gq.this;
                    sb.append(gqVar4.Bn.YM(gqVar4.cHk));
                    sb.append(", Whether it is a cache advertisement:");
                    sb.append(gq.this.Bn.sF());
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, sb.toString());
                    int iCP = gq.this.Bn.cP();
                    if (iCP == 7) {
                        PAGMRewardAd pAGMRewardAd = (PAGMRewardAd) gq.this.Bn.gb();
                        gq gqVar5 = gq.this;
                        pAGMRewardAd.pagmRewardAdCallback = (PAGMRewardAdCallback) gqVar5.jnv;
                        try {
                            Map map2 = map;
                            if (map2 != null) {
                                gqVar5.Bn.fw((String) map2.get(PAGMConst.KEY_SCENARIO));
                            }
                            ((PAGMRewardAd) gq.this.Bn.gb()).showAd(activity, map);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK(PAGMUserInfoForSegment.TAG, "showRewardAd() failed, ", th.getMessage());
                        }
                    } else if (iCP == 8) {
                        PAGMInterstitialAd pAGMInterstitialAd = (PAGMInterstitialAd) gq.this.Bn.gb();
                        gq gqVar6 = gq.this;
                        pAGMInterstitialAd.pagmInterstitialAdCallback = (PAGMInterstitialAdCallback) gqVar6.jnv;
                        try {
                            Map map3 = map;
                            if (map3 != null) {
                                gqVar6.Bn.fw((String) map3.get(PAGMConst.KEY_SCENARIO));
                            }
                            ((PAGMInterstitialAd) gq.this.Bn.gb()).showAd(activity, map);
                        } catch (Throwable th2) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK(PAGMUserInfoForSegment.TAG, "showInterstitialAd() failed, ", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().pFY(gq.this.cHk);
                    Rct rctGb = Rct.gb();
                    gq gqVar7 = gq.this;
                    rctGb.pFY(gqVar7.cHk, gqVar7.Bn.lw());
                    gq.this.we = true;
                    if (gq.this.Bn != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(gq.this.Bn);
                        gq.this.pFY(arrayList);
                    }
                    gq gqVar8 = gq.this;
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(gqVar8.Bn, gqVar8.Ofk, false);
                    com.bytedance.sdk.openadsdk.mediation.gq.gb.gb.gb(gq.this.Bn);
                    com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY pfyGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb();
                    gq gqVar9 = gq.this;
                    if (pfyGb.pFY(gqVar9.cHk, gqVar9.LQ()) == 3) {
                        if (iCP == 7 || iCP == 8) {
                            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY pfyGb2 = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb();
                            gq gqVar10 = gq.this;
                            pfyGb2.ax(gqVar10.HzY, gqVar10.cHk, gqVar10.LQ());
                        }
                    }
                }
            }
        });
    }
}
