package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.kf;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.ixo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax {
    private TTAdDislikeToast ax;
    private final gb gb;
    private com.bytedance.sdk.openadsdk.common.kf pFY;

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        TTAdDislikeToast tTAdDislikeToast = this.ax;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        if (this.gb.Lb.isFinishing()) {
            return;
        }
        if (this.gb.Rct.get() || ((ofk = this.gb.yF) != null && ofk.iwK().ED())) {
            if (this.ax == null) {
                this.ax = new TTAdDislikeToast(this.gb.Lb);
                ((FrameLayout) this.gb.Lb.findViewById(R.id.content)).addView(this.ax);
            }
            this.ax.show(TTAdDislikeToast.getDislikeTip());
            this.gb.Rct.set(true);
            return;
        }
        if (this.pFY == null) {
            try {
                pFY(pfy);
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    public void pFY() {
        TTAdDislikeToast tTAdDislikeToast = this.ax;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    public ax(gb gbVar) {
        this.gb = gbVar;
    }

    private void pFY(final com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        if (this.pFY == null) {
            gb gbVar = this.gb;
            com.bytedance.sdk.openadsdk.common.kf kfVar = new com.bytedance.sdk.openadsdk.common.kf(gbVar.Lb, gbVar.pFY);
            this.pFY = kfVar;
            kfVar.setCallback(new kf.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ax.1
                @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                public void gb(View view) {
                    ax.this.gb.Is.set(true);
                    String str = "landing_page";
                    if (!CJb.pFY(ax.this.gb.pFY) && !CJb.gq(ax.this.gb.pFY) && !CJb.jK(ax.this.gb.pFY)) {
                        if (!ax.this.gb.LQ.get()) {
                            str = "video_player";
                        } else if (ixo.pFY(ax.this.gb.pFY)) {
                            str = "playable";
                        } else if (!ax.this.gb.pFY.bWe()) {
                            str = "endcard";
                        }
                    }
                    ax.this.pFY.setDislikeSource(str);
                    if (ax.this.gb.bwT.jK) {
                        if (ax.this.gb.lK != null) {
                            ax.this.gb.lK.gb(8, false);
                            return;
                        }
                        return;
                    }
                    pfy.YM();
                    if (ax.this.gb.bwT.cHk()) {
                        ax.this.gb.bwT.eo();
                    }
                    if ((ax.this.gb.yF instanceof com.bytedance.sdk.openadsdk.activity.jK) && !ax.this.gb.yF.Xia()) {
                        ax.this.gb.yF.iwK().pFY(ax.this.gb.yF, 2);
                    }
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(ax.this.gb.pFY, 8);
                    ax.this.gb.lw.pn();
                }

                @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                public void pFY(View view) {
                    ax.this.gb.Is.set(false);
                    if (ax.this.gb.bwT.jK) {
                        if (ax.this.gb.lK != null) {
                            ax.this.gb.lK.gb(0, true);
                            return;
                        }
                        return;
                    }
                    ax.this.gb.bwT.gb(pfy);
                    if (ax.this.gb.bwT.id()) {
                        ax.this.gb.bwT.CJb();
                    }
                    if ((ax.this.gb.yF instanceof com.bytedance.sdk.openadsdk.activity.jK) && !ax.this.gb.yF.Xia()) {
                        ax.this.gb.yF.iwK().pFY(ax.this.gb.yF, 1);
                    }
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(ax.this.gb.pFY, 4);
                    ax.this.gb.lw.jK(0);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                public void gb(FilterWord filterWord) {
                    if (ax.this.gb.Rct.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    ax.this.gb.Rct.set(true);
                    if (ax.this.gb.yF != null) {
                        ax.this.gb.yF.iwK().pFY(true);
                    }
                    ax.this.ax();
                }
            });
            ((FrameLayout) this.gb.Lb.findViewById(R.id.content)).addView(this.pFY);
        }
        if (this.ax == null) {
            this.ax = new TTAdDislikeToast(this.gb.Lb);
            ((FrameLayout) this.gb.Lb.findViewById(R.id.content)).addView(this.ax);
        }
    }

    public void gb() {
        TTAdDislikeToast tTAdDislikeToast = this.ax;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}
