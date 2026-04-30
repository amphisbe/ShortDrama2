package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq extends jK implements com.bytedance.sdk.openadsdk.mediation.gb.pFY.gb {
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.jK KiD;
    private boolean Kj;
    private AtomicBoolean WM;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY nU;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax wQM;

    private View ax(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        final View viewVsY;
        this.Bn = axVar;
        axVar.gb(true);
        this.Bn.gb(this.Ofk, true, true, false);
        if (this.Bn.Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, this.Bn.lw(), LQ())) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = this.Bn;
            gb(axVar2, axVar2.lw());
        }
        pFY(false);
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "show") + "The type of ad shown：" + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.Bn.Wm()) + ",slotId：" + this.Bn.lw() + ",slotType:" + this.Bn.QLD());
        try {
            ((PAGMBannerAd) this.Bn.gb()).pagmBannerAdCallback = (PAGMBannerAdCallback) this.jnv;
            viewVsY = ((PAGMBannerAd) this.Bn.gb()).getBannerView();
        } catch (Throwable unused) {
            viewVsY = this.Bn.VsY();
        }
        if (!this.Bn.wQM() && this.Bn.Is() == 4 && this.Bn.Rct() == 2 && this.KiD != null) {
            try {
                cHk(this.Bn);
                throw null;
            } catch (Throwable unused2) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- getGMBannerViewFromNativeAd() has an exception, the information is as follows:");
            }
        }
        if (this.Bn.TXb()) {
            new Object() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.gq.1
            };
        }
        return viewVsY;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public com.bytedance.sdk.openadsdk.mediation.pFY.gq cHk() {
        if (this.Kj) {
            return super.cHk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void jK() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax axVar = this.wQM;
        if (axVar != null) {
            axVar.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowed() {
        this.Kj = true;
        if (this.nU != null) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
            if (axVar == null || !"admob_m".equals(axVar.BPf())) {
                Db.gb().Czi(this.cHk);
                Db.gb().pFY(this.cHk);
                this.nU.onAdShowed();
            } else if (!this.WM.get()) {
                this.WM.set(true);
                Db.gb().Czi(this.cHk);
                Db.gb().pFY(this.cHk);
                this.nU.onAdShowed();
            }
        }
        if (this.Bn != null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "show_listen") + "adSlotId：" + this.Bn.lw() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(this.Bn.Wm()));
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is.gb().pFY(this.cHk, this.Bn.lw());
            Rct.gb().pFY(this.cHk, this.Bn.lw());
        }
        pFY(true);
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, 0, YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null, this.Bn.ax());
        com.bytedance.sdk.openadsdk.mediation.gq.Is.pFY.gb().gb(this.Bn.cP(), this.Bn.ixo());
    }

    public synchronized View pFY() {
        List<kf> listCp;
        View viewAx;
        List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> listGb;
        try {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(this.Ofk, jKVar != null ? jKVar.UF() : null);
            if (!this.we && !this.pFY.get()) {
                List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
                try {
                    listCp = Cp();
                } catch (Throwable unused) {
                    listCp = null;
                }
                if (listCp == null || listCp.size() <= 0) {
                    viewAx = null;
                } else {
                    HashMap<String, com.bytedance.sdk.openadsdk.mediation.ax.ax> mapJK = jK(listRpe);
                    viewAx = null;
                    for (kf kfVar : listCp) {
                        if (kfVar != null) {
                            String strYM = kfVar.YM();
                            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = mapJK.get(strYM);
                            if (axVar != null && axVar.YM(this.cHk) && !axVar.kf()) {
                                viewAx = ax(axVar);
                                if (viewAx != null) {
                                    break;
                                }
                            } else {
                                jK(axVar);
                            }
                            if (kfVar.fw() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, strYM, LQ()) && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(strYM, this.Ofk, false) == 3 && (listGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(strYM, this.Ofk)) != null && listGb.size() > 0) {
                                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = listGb.get(0).gb;
                                if (axVar2 != null && axVar2.YM(this.cHk) && !axVar2.kf()) {
                                    gq(axVar2);
                                    viewAx = ax(axVar2);
                                    if (viewAx != null) {
                                        break;
                                    }
                                } else {
                                    jK(axVar);
                                }
                            }
                        }
                    }
                }
                if (viewAx == null && listRpe != null && listRpe.size() > 0) {
                    for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : listRpe) {
                        if (axVar3 != null && axVar3.YM(this.cHk) && !axVar3.kf()) {
                            viewAx = ax(axVar3);
                            if (viewAx != null) {
                                break;
                            }
                        } else {
                            jK(axVar3);
                        }
                    }
                }
                if (viewAx == null) {
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(listRpe, this.Ofk);
                    gb(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
                    return null;
                }
                this.we = true;
                if (this.Bn != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.Bn);
                    pFY(arrayList);
                }
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, false);
                return viewAx;
            }
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, this.Ofk);
            gb(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax axVar2) {
        if (Czi()) {
            this.Ofk = axVar;
            if (axVar != null) {
                axVar.gq(1);
                this.Ofk.ax(1);
            }
            this.wQM = axVar2;
            this.jnv = this;
            this.lK = pfy;
            Ofk();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdClicked() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY pfy = this.nU;
        if (pfy != null) {
            pfy.onAdClicked();
        }
        String strPFY = YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(axVar, this.Ofk, 0, strPFY, axVar.gq());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdDismissed() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY pfy = this.nU;
        if (pfy != null) {
            pfy.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> map) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY pfy = this.nU;
        if (pfy != null) {
            pfy.onAdReturnRevenue(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()), 1, 0, YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null);
        gb(pAGMErrorModel);
    }

    public gq(Context context, String str) {
        super(context, str);
        this.Kj = false;
        this.WM = new AtomicBoolean(false);
    }

    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gq cHk(final com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        return new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gq() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.gq.3
        };
    }

    private void jK(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar != null) {
            axVar.gb(this.Ofk, false, axVar.YM(this.cHk), axVar.kf());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gq() {
        super.gq();
        this.nU = null;
        this.wQM = null;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.jK jKVar) {
        this.KiD = jKVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY pfy) {
        this.nU = pfy;
    }

    public void gb(boolean z) {
        this.CJb.put("allow_show_close_btn", Boolean.valueOf(z));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax axVar = this.wQM;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
    }

    private void gb(@NonNull final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.gq.2
            @Override // java.lang.Runnable
            public void run() {
                if (gq.this.nU != null) {
                    gq.this.nU.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }

    public boolean ax() {
        List<kf> listCp;
        try {
            listCp = Cp();
        } catch (Throwable unused) {
            listCp = null;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        return com.bytedance.sdk.openadsdk.mediation.Is.Db.gb(this.fw, this.ZMn, this.YM, this.Ofk, this.we, this.pFY, lw(), LQ(), listCp, jKVar != null ? jKVar.UF() : null);
    }

    private void pFY(boolean z) {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
        if (axVar != null && axVar.Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, this.Bn.lw(), LQ())) {
            com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(this.Bn.lw(), this.Ofk, this.CJb, z, this.HMo, this.lw, this.HzY, this.lK);
        }
    }
}
