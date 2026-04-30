package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.lK;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class cHk extends gb {
    private boolean Czi;
    private boolean Ofk;
    int cHk;

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void f_() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb
    public void jK() {
        final View viewLQ = this.ax.Xia.LQ();
        if (viewLQ != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.cHk.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/cHk$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_cHk$1_onClick_0a72dee50ab0103f6d96a754e6d57719(view);
                }

                public void safedk_cHk$1_onClick_0a72dee50ab0103f6d96a754e6d57719(View p0) {
                    if (cHk.this.ax.MW.lK() && cHk.this.ax.LQ.get()) {
                        boolean zDb = cHk.this.ax.nU.Db();
                        cHk.this.ax.MW.cHk(zDb);
                        cHk.this.ax.Xia.cHk(8);
                        cHk.this.ax.jnv.sendEmptyMessageDelayed(600, 5000L);
                        if (!bwT.ax(cHk.this.ax.pFY)) {
                            return;
                        }
                        if (bwT.ax(cHk.this.ax.pFY) && zDb) {
                            return;
                        }
                    }
                    cHk.this.ax.MW.rpe();
                    cHk.this.ax.nU.Is();
                    cHk.this.ax.ixo.cHk();
                    cHk.this.Dy();
                }
            };
            viewLQ.setOnClickListener(onClickListener);
            viewLQ.setTag(viewLQ.getId(), onClickListener);
        }
        this.ax.vA.gb(new com.bytedance.sdk.openadsdk.component.reward.top.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.cHk.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                if (ixo.Ofk(cHk.this.ax.pFY) && (ixo.ZMn(cHk.this.ax.pFY) || cHk.this.ax.LQ.get())) {
                    if (cHk.this.ax.lw.gb()) {
                        cHk.this.ax.lw.gb(5);
                        return;
                    } else {
                        cHk.this.ax.MW.Ofk();
                        return;
                    }
                }
                if (ixo.ZMn(cHk.this.ax.pFY) || (CJb.gb(cHk.this.ax.pFY) && !cHk.this.ax.YM.get())) {
                    if (!ixo.Ofk(cHk.this.ax.pFY) && cHk.this.ax.lw.gb()) {
                        cHk.this.ax.lw.gb(4);
                    }
                    cHk.this.Dy();
                    return;
                }
                cHk.this.ax.bwT.pst();
                kf.gb gbVar = new kf.gb();
                gbVar.pFY(cHk.this.ax.bwT.Rct());
                gbVar.gq(cHk.this.ax.bwT.lw());
                gbVar.ax(cHk.this.ax.bwT.YM());
                gbVar.ax(3);
                gbVar.gq(cHk.this.ax.bwT.Wm());
                gbVar.gb(cHk.this.ax.bwT.pFY());
                com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(cHk.this.ax.bwT.Ofk(), gbVar, cHk.this.ax.bwT.jK());
                lK.ax(cHk.this.ax.cHk);
                cHk.this.ax.bwT.gb("skip", false);
                cHk.this.ax.vA.gq(false);
                cHk chk = cHk.this;
                if (chk.ax.ax) {
                    chk.gb(true, 4);
                } else {
                    chk.Dy();
                }
                bwT bwt = cHk.this.ax.pFY;
                if (bwt != null && bwt.BuU() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = cHk.this.ax;
                    if (gbVar2.bwT != null && (gqVarGb = gbVar2.pFY.BuU().gb()) != null) {
                        gqVarGb.cHk(cHk.this.ax.bwT.Rct());
                        gqVarGb.jK(cHk.this.ax.bwT.Rct());
                    }
                }
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(cHk.this.ax.pFY, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gq(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void ax(View view) {
                View view2 = viewLQ;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void pFY(View view) {
                cHk.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view, String str) {
                cHk.this.gb(str);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.gb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pFY() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r0.pFY
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.bwT.jK(r0)
            r1 = 0
            if (r0 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            boolean r2 = r0.ax
            if (r2 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.gb.Db r0 = r0.vA
            java.lang.String r2 = "X"
            r0.gb(r1, r2)
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.Db r0 = r0.vA
            java.lang.String r2 = com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.getSkipText()
            r0.gb(r1, r2)
        L24:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.Db r0 = r0.vA
            r1 = 1
            r0.jK(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.cHk.pFY():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void c_() {
        this.ax.pst.gb(((gb) this).pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean d_() {
        return this.ax.td;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void e_() {
        if (this.ax.pFY.wIH() != 100.0f) {
            this.Czi = true;
        }
        QLD();
    }

    public cHk(pFY pfy, bwT bwt, int i, int i2, boolean z) {
        super(pfy, bwt, i, i2, z);
    }

    private void cHk(int i) {
        this.ax.vA.gb(null, new SpannableStringBuilder(String.format(com.bytedance.sdk.component.utils.bwT.gb(ZMn.gb(), "tt_skip_ad_time_text"), Integer.valueOf(i))));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb
    public void LQ() {
        jnv();
        if (this.id.jK()) {
            this.ax.lK.Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void UF() {
        super.UF();
        this.Ofk = false;
        this.ax.lK.pFY(false);
        this.ax.bwT.HzY();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.activity.Ofk
    public void gq() {
        super.gq();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar != null && pFY(gbVar.pFY) && !gb(this.ax.pFY)) {
            if (this.Czi) {
                this.Czi = false;
                Dy();
            } else if (this.ax.MW.nU()) {
                Dy();
            }
        }
    }

    private boolean gb(bwT bwt) {
        return bwt == null || bwt.wIH() == 100.0f;
    }

    private boolean pFY(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        return ZMn.gq().BPf(String.valueOf(this.ax.cHk));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK(int i) {
        int iRuP = this.ax.pFY.RuP();
        if (!ZMn.gq().jK(String.valueOf(this.ax.cHk)) || (!bwT.jK(this.ax.pFY) && !this.ax.ax)) {
            if (i >= iRuP) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
                if (!gbVar.sNp) {
                    gbVar.gb(true);
                }
                pFY();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.ax;
        if (!gbVar2.sNp) {
            gbVar2.gb(true);
        }
        if (i <= iRuP) {
            cHk(iRuP - i);
            this.ax.vA.jK(false);
        } else {
            pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(String str) {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        gbVar.td = !gbVar.td;
        LQ lq = gbVar.lK;
        if (lq != null && lq.gb() != null) {
            this.ax.lK.gb().setSoundMute(this.ax.td);
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = ((gb) this).pFY;
        if (pfy != null && pfy.gq() != null) {
            ((gb) this).pFY.gq().gb(this.ax.td);
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.ax;
        gbVar2.bwT.gb(gbVar2.td, str);
        if (!ixo.fw(this.ax.pFY) || this.ax.LQ.get()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.ax;
            gbVar3.MW.jK(gbVar3.td);
            bwT bwt = this.ax.pFY;
            if (bwt == null || (gqVarBuU = bwt.BuU()) == null || (gqVarGb = gqVarBuU.gb()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.ax;
            if (gbVar4.td) {
                gqVarGb.Ofk(gbVar4.bwT.Rct());
            } else {
                gqVarGb.id(gbVar4.bwT.Rct());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean gb(long r10, boolean r12) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.cHk.gb(long, boolean):boolean");
    }
}
