package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.component.reward.gb.Db;
import com.bytedance.sdk.openadsdk.component.reward.gb.YM;
import com.bytedance.sdk.openadsdk.component.reward.gb.ZMn;
import com.bytedance.sdk.openadsdk.component.reward.view.Rct;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    protected final ZMn Czi;
    protected rpe LQ;
    protected final Db Ofk;
    protected int ax;
    protected final Rct cHk;
    protected com.bytedance.sdk.openadsdk.component.reward.gb.gb gb;
    protected int gq;
    protected com.bytedance.sdk.openadsdk.core.Db.gq.pFY id;
    protected final YM jK;
    protected bwT pFY;

    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy, rpe rpeVar) {
        this.id = pfy;
        this.LQ = rpeVar;
    }

    public void ax() {
        if (ixo.pFY(this.gb.pFY) && DeviceUtils.Czi() == 0) {
            this.gb.td = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        gbVar.vA.pFY(gbVar.td);
    }

    public boolean pFY() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        if (gbVar.yF == null && gbVar.bwT.Czi() && (CJb.ax(this.gb.pFY) || !bwT.jK(this.gb.pFY))) {
            return false;
        }
        if (!CJb.pFY(this.gb.pFY) || !this.gb.BPf.get()) {
            return (this.gb.LQ.get() || this.gb.Is.get() || ixo.ZMn(this.gb.pFY)) ? false : true;
        }
        FrameLayout frameLayoutCHk = this.gb.Xia.cHk();
        frameLayoutCHk.setVisibility(4);
        frameLayoutCHk.setVisibility(0);
        return false;
    }

    public gb(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.gb = gbVar;
        this.pFY = gbVar.pFY;
        this.ax = gbVar.jtD;
        this.gq = gbVar.VsY;
        this.jK = gbVar.bwT;
        this.cHk = gbVar.Xia;
        this.Czi = gbVar.MW;
        this.Ofk = gbVar.vA;
    }

    public boolean gb() {
        return this.gb.pFY.QU() || this.gb.pFY.ZU() == 15 || this.gb.pFY.ZU() == 5 || this.gb.pFY.ZU() == 50;
    }

    public void gb(boolean z) {
        if (this.gb.LQ.get()) {
            return;
        }
        bwT bwt = this.pFY;
        if (bwt != null && bwt.uSv()) {
            this.Ofk.ax(false);
            this.Ofk.gb(true);
            this.gb.Xia.pFY(8);
            this.gb.Xia.gq(8);
            return;
        }
        if (!z) {
            this.Ofk.ax(false);
            this.Ofk.gb(false);
            this.Ofk.gq(false);
            this.gb.Xia.cHk(8);
        } else {
            this.Ofk.gb(this.gb.pFY.EIm());
            if (ixo.ZMn(this.gb.pFY) || gb()) {
                this.Ofk.ax(true);
            }
            if (!gb() && (!(this instanceof Czi) || !this.gb.pFY.jK())) {
                this.Ofk.jK();
                this.gb.Xia.cHk(0);
            } else {
                this.Ofk.gq(true);
            }
        }
        if (z) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            if (gbVar.HMo != com.bytedance.sdk.openadsdk.component.reward.view.gq.gb) {
                gbVar.Xia.pFY(8);
                this.gb.Xia.gq(8);
                return;
            } else {
                gbVar.Xia.pFY(0);
                this.gb.Xia.ax(0);
                this.gb.Xia.gq(0);
                return;
            }
        }
        this.gb.Xia.pFY(4);
        this.gb.Xia.ax(8);
        this.gb.Xia.gq(8);
    }
}
