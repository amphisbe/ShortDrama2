package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.id.Ofk;
import com.bytedance.sdk.openadsdk.core.id.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.pFY;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY extends ax {
    private final com.bytedance.sdk.openadsdk.component.cHk.pFY Db;
    private com.bytedance.sdk.openadsdk.component.id.Czi YM;
    private boolean kf;
    private com.bytedance.sdk.openadsdk.component.id.pFY pn;

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public void ax() {
        super.ax();
        com.bytedance.sdk.openadsdk.component.id.pFY pfy = this.pn;
        if (pfy != null) {
            pfy.Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public int gq() {
        return this.pn.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public void jK() {
        com.bytedance.sdk.openadsdk.component.id.pFY pfy = this.pn;
        if (pfy != null) {
            pfy.fw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public void pFY() {
        this.pn.BPf();
    }

    public pFY(Activity activity, bwT bwt, FrameLayout frameLayout, gb gbVar, int i, boolean z, com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar2, com.bytedance.sdk.openadsdk.component.cHk.pFY pfy) {
        super(activity, bwt, frameLayout, gbVar, i, z, gbVar2);
        this.Db = pfy;
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public void gb(ViewGroup viewGroup) {
        Pair<Float, Float> pairGb = com.bytedance.sdk.openadsdk.core.id.gb.gb.gb(this.gb.getWindow(), this.Czi);
        com.bytedance.sdk.openadsdk.component.id.pFY pfy = new com.bytedance.sdk.openadsdk.component.id.pFY(this.gb, this.pFY, new AdSlot.Builder().setCodeId(String.valueOf(this.pFY.ItR())).setExpressViewAcceptedSize(((Float) pairGb.first).floatValue(), ((Float) pairGb.second).floatValue()).build(), "open_ad", this.jK, this.Db, this.Rct);
        this.pn = pfy;
        pfy.setTopListener(this.jK);
        this.pn.setExpressVideoListenerProxy(this.jK);
        this.pn.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.pFY.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                pFY.this.jK.gq();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (pFY.this.pn.eo()) {
                    pFY.this.kf = true;
                    if (pFY.this.YM != null) {
                        pFY pfy2 = pFY.this;
                        if (pfy2.gq == pfy2.YM.getParent()) {
                            pFY pfy3 = pFY.this;
                            pfy3.gq.removeView(pfy3.YM);
                        }
                    }
                    pFY pfy4 = pFY.this;
                    pFY.super.gb((ViewGroup) pfy4.gq);
                    pFY.super.gb();
                    pFY.super.pFY();
                    return;
                }
                if (pFY.this.pFY.lw()) {
                    pFY.this.jK.ax();
                    return;
                }
                pFY pfy5 = pFY.this;
                if (!pfy5.ax) {
                    pfy5.jK.ax();
                } else if (!pfy5.gb(pfy5.pn.getVideoFrameLayout())) {
                    pFY.this.jK.gq();
                } else {
                    pFY.this.pn.setVideoManager(pFY.this.Czi());
                    pFY.this.jK.ax();
                }
            }
        });
        this.pFY.kf(1);
        this.gq.addView(this.pn, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.id.Czi czi = new com.bytedance.sdk.openadsdk.component.id.Czi(this.gb);
        this.YM = czi;
        this.gq.addView(czi);
        this.id = this.YM.getTopDislike();
        this.LQ = this.YM.getTopSkip();
        this.Is = this.YM.getTopCountDown();
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public void gb() {
        id idVarGb = com.bytedance.sdk.openadsdk.component.gb.pFY.gb(this.pFY, this.gb, this.Rct, this.pn);
        idVarGb.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.pFY.2
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i) {
                pFY.this.jK.jK();
            }
        });
        this.pn.setClickListener(idVarGb);
        Ofk ofkPFY = com.bytedance.sdk.openadsdk.component.gb.pFY.pFY(this.pFY, this.gb, this.Rct, this.pn);
        this.pn.setClickCreativeListener(ofkPFY);
        ofkPFY.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.pFY.3
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view, int i) {
                pFY.this.jK.jK();
            }
        });
        super.cHk();
        this.pn.setBackupListener(new com.bytedance.sdk.component.adexpress.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.component.pFY.4
            @Override // com.bytedance.sdk.component.adexpress.pFY.ax
            public boolean gb(ViewGroup viewGroup, int i) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i);
                sb.append("]");
                try {
                    ((CJb) viewGroup).CJb();
                    new com.bytedance.sdk.openadsdk.component.id.gb(pFY.this.gb).gb((CJb) pFY.this.pn);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public void gb(int i, boolean z) {
        super.gb(i, z);
    }

    @Override // com.bytedance.sdk.openadsdk.component.ax
    public JSONObject gb(JSONObject jSONObject) {
        return this.pn.gb(jSONObject, this.pFY);
    }

    public void gb(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.id.pFY pfy = this.pn;
        if (pfy != null) {
            pfy.gb(j, j2);
        }
    }
}
