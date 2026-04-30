package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.utils.ED;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.google.logging.type.LogSeverity;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK {
    private gb ax;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb gb;
    private final com.bytedance.sdk.openadsdk.component.reward.view.Ofk pFY;

    public interface gb {
        void gb(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy, int i);
    }

    public boolean ax(com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        boolean z;
        this.gb.Ofk = cHk();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        int i = gbVar.Ofk;
        if (gbVar.pFY.kf()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        int i2 = gbVar2.Ofk;
        if (i2 == -1) {
            if (gbVar2.yF == null && ixo.Ofk(gbVar2.pFY) && this.gb.MW.fw()) {
                pfy.Wm();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gb;
                if (gbVar3.yF == null && ixo.LQ(gbVar3.pFY) && this.gb.MW.fw()) {
                    pfy.Wm();
                } else {
                    pfy.kf();
                    z = true;
                }
            }
            z = false;
        } else {
            if (i2 >= 0) {
                gbVar2.eo.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.gb;
                messageObtain.arg1 = gbVar4.Ofk;
                gbVar4.jnv.sendMessage(messageObtain);
                if (!ixo.id(this.gb.pFY)) {
                    z = true;
                }
            }
            z = false;
        }
        if (this.gb.MW.lK() ? false : z) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar5 = this.gb;
            if (gbVar5.Kj == null || !gbVar5.gq()) {
                return true;
            }
            this.gb.Kj.gb(r6.Ofk);
        }
        return true;
    }

    public void gb() {
        this.pFY.gb();
    }

    public void gq() {
        gb(true);
    }

    public void pFY() {
        this.pFY.ax();
    }

    private void Czi() {
        if (ixo.fw(this.gb.pFY)) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            if (gbVar.td) {
                gbVar.vA.pFY(true);
                this.gb.lw.jK(true);
            }
        }
    }

    private int cHk() {
        int iSD = this.gb.pFY.sD();
        if (iSD <= 5000 && iSD >= 0) {
            if (iSD < 1000) {
                iSD += 1000;
            }
            int iGb = com.bytedance.sdk.openadsdk.core.ZMn.gq().gb(this.gb.pFY.ItR());
            if (iGb <= 5000 && iGb >= 0) {
                if (iGb < 1000) {
                    iGb += 1000;
                }
                return Math.min(iSD, iGb);
            }
        }
        return -1;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        this.pFY.gb(jKVar);
    }

    public boolean jK() {
        return this.pFY.jK();
    }

    public void pFY(com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        int iRiD = this.gb.pFY.riD();
        if (ixo.ZMn(this.gb.pFY)) {
            iRiD = (this.gb.pFY.cTe() + 1) * 1000;
        }
        if (iRiD == -1) {
            if (ixo.Ofk(this.gb.pFY)) {
                if (ixo.ED(this.gb.pFY) && this.gb.lw.Czi()) {
                    pfy.kf();
                    return;
                } else {
                    pfy.Wm();
                    return;
                }
            }
            pfy.kf();
        } else {
            if (iRiD < 0) {
                return;
            }
            this.gb.vA.gq(false);
            if (!ixo.Ofk(this.gb.pFY)) {
                this.gb.jnv.sendEmptyMessageDelayed(600, iRiD);
            } else {
                if (!ixo.ED(this.gb.pFY) || !this.gb.lw.Czi()) {
                    this.gb.jnv.sendEmptyMessageDelayed(1, iRiD);
                    return;
                }
                this.gb.jnv.sendEmptyMessageDelayed(600, iRiD);
            }
        }
        com.bytedance.sdk.openadsdk.utils.pn pnVar = this.gb.Kj;
        if (pnVar != null) {
            pnVar.gb(iRiD);
        }
    }

    public jK(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.gb = gbVar;
        this.pFY = new com.bytedance.sdk.openadsdk.component.reward.view.Ofk(gbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(boolean r10, boolean r11, boolean r12, com.bytedance.sdk.openadsdk.component.reward.pFY.pFY r13, int r14) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.gb.jK.gb(boolean, boolean, boolean, com.bytedance.sdk.openadsdk.component.reward.pFY.pFY, int):void");
    }

    private boolean pFY(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.view.gq gqVarGb;
        if (!CJb.ax(this.gb.pFY) || (gqVarGb = this.gb.lK.gb()) == null || gqVarGb.gq != 0 || z) {
            return true;
        }
        this.gb.vA.ax(false);
        return false;
    }

    public void ax() {
        this.pFY.gq();
    }

    public void gb(boolean z, com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        pn pnVar;
        if (ixo.ZMn(this.gb.pFY)) {
            return;
        }
        this.gb.fw.set(z);
        pfy.pn();
        if (this.gb.pFY.QU()) {
            this.gb.vA.gq(false);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            gbVar.vA.gq(ixo.ZMn(gbVar.pFY));
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        gbVar2.vA.ax(ixo.Czi(gbVar2.pFY));
        if (this.gb.pFY.jK() && ixo.Czi(this.gb.pFY) && z) {
            this.gb.vA.gq(true);
        }
        this.gb.MW.OR();
        CJb cJb = this.gb.Xia.kf;
        if (cJb != null) {
            cJb.jK();
        }
        this.gb.Xia.ax();
        com.bytedance.sdk.openadsdk.component.reward.view.LQ lq = this.gb.lK;
        if (lq != null) {
            lq.cHk();
        }
        Ofk ofk = this.gb.lw;
        if (ofk != null) {
            ofk.Czi(Ofk.pFY);
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gb;
        if (!TextUtils.isEmpty(bwT.gb(gbVar3.HzY, gbVar3.pFY))) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.gb;
            ED.gb(gbVar4.Lb, ixo.Db(gbVar4.pFY), this.gb.pFY, pFY.gb.ax);
            return;
        }
        if (bwT.ax(this.gb.pFY) && (pnVar = this.gb.nU) != null) {
            pnVar.cHk();
        }
        if (!bwT.gb(this.gb.pFY) && (bwT.ax(this.gb.pFY) || !this.gb.MW.Lb())) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar5 = this.gb;
            if (bwT.gb(gbVar5.pFY, gbVar5.MW.fw(), this.gb.MW.jnv(), this.gb.nU.Rct(), this.gb.MW.pst()) || ixo.Czi(this.gb.pFY)) {
                if (!bwT.gq(this.gb.pFY) && !ixo.Czi(this.gb.pFY) && !bwT.ax(this.gb.pFY)) {
                    this.gb.MW.gb(true, 0, (String) null);
                }
                if (ixo.Czi(this.gb.pFY)) {
                    if (ixo.ED(this.gb.pFY) && !this.gb.MW.Xia()) {
                        if (!this.gb.MW.fw()) {
                            if (this.gb.lw.gq() != null) {
                                this.gb.lw.gq().gb(2);
                            }
                            this.gb.lw.jK();
                            return;
                        } else {
                            if (this.gb.lw.gq() != null) {
                                this.gb.lw.gq().gb(-1);
                            }
                            this.gb.lw.cHk();
                            this.gb.vA.gq(false);
                            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar6 = this.gb;
                            gbVar6.lw.gb(gbVar6.ixo.jK());
                            return;
                        }
                    }
                    if (this.gb.MW.Xia() && this.gb.lw.gq() != null) {
                        this.gb.lw.gq().gb(1);
                    }
                    pFY(pfy);
                } else {
                    ax(pfy);
                }
                gb(pfy);
                return;
            }
        }
        gq();
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        this.gb.MW.gb(0.0f);
        this.gb.Xia.gb(0.0f);
        if (!bwT.ax(this.gb.pFY)) {
            this.gb.nU.gb(8);
            this.gb.MW.gb(0);
            this.gb.MW.Dy();
        } else {
            this.gb.MW.gb(8);
            this.gb.nU.gb(0);
            this.gb.nU.Czi();
        }
        if (this.gb.Czi) {
            Lb.gb((View) pfy.pn, 0);
            this.gb.Xia.cHk(8);
        }
        this.gb.Xia.gq(8);
        this.gb.Xia.Czi();
        if (bwT.ax(this.gb.pFY)) {
            this.gb.jnv.sendEmptyMessageDelayed(LogSeverity.EMERGENCY_VALUE, 100L);
            return;
        }
        this.gb.jnv.sendEmptyMessageDelayed(500, 100L);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        gbVar.MW.gb(gbVar.td, true);
        this.gb.MW.ax(true);
        this.gb.MW.pFY(true);
        nU nUVarRct = this.gb.MW.Rct();
        if (nUVarRct != null) {
            nUVarRct.gb("prerender_page_show", (JSONObject) null);
        }
    }

    public void gb(boolean z) {
        if (!bwT.gq(this.gb.pFY)) {
            this.gb.MW.gb(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.gb.MW.oD();
        this.gb.MW.gb(8);
        this.gb.nU.gb(8);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        if (gbVar.Czi) {
            Lb.gb((View) gbVar.FR.pn, 8);
            this.gb.Xia.cHk(0);
        }
        this.gb.Xia.gq(8);
        if (this.gb.pFY.QU()) {
            if (!this.pFY.gb(this.gb.bwT)) {
                this.gb.Lb.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.gb.yF;
            if (ofk != null) {
                this.pFY.gb(ofk.iwK().Czi());
            }
            this.pFY.pFY();
        }
        this.gb.Xia.Czi();
        if (z) {
            ax(this.gb.FR);
        }
        this.gb.vA.ax(false);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gb;
        gbVar2.ixo.gb(gbVar2.pFY.BQT());
    }

    public void gb(gb gbVar) {
        this.ax = gbVar;
    }
}
