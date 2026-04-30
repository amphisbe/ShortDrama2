package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Db;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class LQ extends jK implements com.bytedance.sdk.openadsdk.mediation.gb.pFY.gq {
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.pFY KiD;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax Kj;
    private AtomicBoolean WM;
    private Context nU;
    private boolean wQM;

    public void ax() {
        if (this.Bn.Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, this.Bn.lw(), LQ())) {
            com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(this.Bn.lw(), this.Ofk, this.CJb, true, this.HMo, this.lw, this.nU, this.lK);
        }
    }

    public boolean pFY() {
        List<kf> listCp;
        try {
            listCp = Cp();
        } catch (Throwable unused) {
            listCp = null;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        return Db.gb(this.fw, this.ZMn, this.YM, this.Ofk, this.we, this.pFY, lw(), LQ(), listCp, jKVar != null ? jKVar.UF() : null);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id idVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK jKVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax axVar2, int i) {
        if (Czi()) {
            this.Ofk = axVar;
            if (axVar != null) {
                axVar.gq(3);
                this.Ofk.ax(1);
            }
            this.HMo = jKVar;
            this.Kj = axVar2;
            if (i != -1) {
                this.CJb.put("ad_load_timeout", Integer.valueOf(i));
            }
            this.jnv = this;
            this.lK = idVar;
            Ofk();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void jK() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax axVar = this.Kj;
        if (axVar != null) {
            axVar.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdClicked() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.pFY pfy = this.KiD;
        if (pfy != null) {
            pfy.onAdClicked();
        }
        String strPFY = YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(axVar, this.Ofk, 0, strPFY, axVar.gq());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdDismissed() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.pFY pfy = this.KiD;
        if (pfy != null) {
            pfy.onAdDismissed();
        }
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(this.nU, this.cHk, LQ());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> map) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.pFY pfy = this.KiD;
        if (pfy != null) {
            pfy.onAdReturnRevenue(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowFailed(PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()), 1, 0, YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null);
        gb(pAGMErrorModel);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowed() {
        if (this.KiD != null) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
            if (axVar == null || !"admob_m".equals(axVar.BPf())) {
                this.KiD.onAdShowed();
            } else if (!this.WM.get()) {
                this.WM.set(true);
                this.KiD.onAdShowed();
            }
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb().Czi(this.cHk);
        if (this.Bn != null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "show_listen") + "adSlotId：" + this.Bn.lw() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.Bn.Wm()));
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().pFY(this.cHk, this.Bn.lw());
        }
        ax();
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, 0, YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null, this.Bn.ax());
        com.bytedance.sdk.openadsdk.mediation.gq.Is.pFY.gb().gb(this.Bn.cP(), this.Bn.ixo());
    }

    public LQ(Context context, String str) {
        super(context, str);
        this.wQM = false;
        this.WM = new AtomicBoolean(false);
        this.nU = context;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.gb.jK, com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void Ofk() {
        if (com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().oD()) {
            JSONArray jSONArrayAx = com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.ax();
            if (jSONArrayAx != null && jSONArrayAx.length() != 0 && !com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().xQf()) {
                com.bytedance.sdk.openadsdk.mediation.LQ.gb.jK.gb().gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.LQ.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
                    public void gb() {
                        LQ.this.id();
                    }
                });
                return;
            } else {
                id();
                return;
            }
        }
        super.Ofk();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gq() {
        super.gq();
        this.nU = null;
        this.KiD = null;
        this.Kj = null;
    }

    private void ax(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar != null) {
            axVar.gb(this.Ofk, false, axVar.YM(this.cHk), axVar.kf());
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id idVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK jKVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax axVar2) {
        gb(axVar, idVar, jKVar, axVar2, -1);
    }

    public void gb(int i) {
        if (i != 0) {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
            if (jKVar != null) {
                jKVar.jK(i);
            }
            this.iwK = i;
        }
        this.CJb.put("ad_load_timeout", Integer.valueOf(i));
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.pFY pfy) {
        this.KiD = pfy;
    }

    public void gb(Activity activity, Map<String, Object> map) {
        boolean z;
        List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> listGb;
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        List<kf> listCp = null;
        String strUF = jKVar != null ? jKVar.UF() : null;
        if (map != null && (axVar = this.Ofk) != null) {
            try {
                axVar.gb((String) map.get(PAGMConst.KEY_SCENARIO));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("TTInterSplashAdManager", "setScenarioId error:" + th.getMessage());
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(this.Ofk, strUF);
        if (this.we) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, this.Ofk);
            gb(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
            return;
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
        if (activity != null && !this.pFY.get()) {
            try {
                listCp = Cp();
            } catch (Throwable unused) {
            }
            if (listCp == null || listCp.size() <= 0) {
                z = false;
            } else {
                HashMap<String, com.bytedance.sdk.openadsdk.mediation.ax.ax> mapJK = jK(listRpe);
                for (kf kfVar : listCp) {
                    if (kfVar != null) {
                        String strYM = kfVar.YM();
                        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = mapJK.get(strYM);
                        if (axVar2 != null && axVar2.YM(this.cHk) && !axVar2.kf()) {
                            gb(axVar2, activity, map);
                        } else {
                            ax(axVar2);
                            if (kfVar.fw() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, strYM, LQ()) && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(strYM, this.Ofk, false) == 3 && (listGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(strYM, this.Ofk)) != null && listGb.size() > 0) {
                                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 = listGb.get(0).gb;
                                if (axVar3 != null && axVar3.YM(this.cHk) && !axVar3.kf()) {
                                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "show") + "adSlotId: " + axVar3.lw() + ", ad type: " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar3.Wm()) + ",isReady():" + axVar3.YM(this.cHk));
                                    gq(axVar3);
                                    gb(axVar3, activity, map);
                                } else {
                                    ax(axVar3);
                                }
                            }
                        }
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            boolean z2 = z;
            if (!z && listRpe != null && listRpe.size() > 0) {
                Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = listRpe.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.mediation.ax.ax next = it.next();
                    if (next != null && next.YM(this.cHk) && !next.kf()) {
                        gb(next, activity, map);
                        z2 = true;
                        break;
                    }
                    ax(next);
                }
            }
            if (z2) {
                this.we = true;
                if (this.Bn != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.Bn);
                    pFY(arrayList);
                }
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, false);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(listRpe, this.Ofk);
            gb(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(listRpe, this.Ofk);
        gb(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
    }

    private void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, Activity activity, Map<String, Object> map) {
        this.Bn = axVar;
        axVar.gb(true);
        this.Bn.gb(this.Ofk, true, true, false);
        if (this.Bn.Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, this.Bn.lw(), LQ())) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = this.Bn;
            gb(axVar2, axVar2.lw());
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "show") + "show ad type：" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.Bn.Wm()) + ",slotId：" + this.Bn.lw() + ",slotType:" + this.Bn.QLD());
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db dbGb = com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db.gb();
        StringBuilder sb = new StringBuilder();
        sb.append(this.cHk);
        dbGb.pFY(sb.toString());
        Rct.gb().pFY(this.cHk, this.Bn.lw());
        try {
            ((PAGMAppOpenAd) this.Bn.gb()).pagmAppOpenAdCallback = (PAGMAppOpenAdCallback) this.jnv;
            if (map != null) {
                this.Bn.fw((String) map.get(PAGMConst.KEY_SCENARIO));
            }
            ((PAGMAppOpenAd) this.Bn.gb()).showAd(activity, map);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax axVar = this.Kj;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
    }

    private void gb(final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.LQ.2
            @Override // java.lang.Runnable
            public void run() {
                if (LQ.this.KiD != null) {
                    LQ.this.KiD.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }
}
