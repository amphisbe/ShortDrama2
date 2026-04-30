package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LQ {
    protected volatile boolean Czi;
    protected boolean Db;
    protected final gb Is;
    protected final String LQ;
    protected final Activity Ofk;
    protected boolean Rct;
    protected FrameLayout YM;
    protected com.bytedance.sdk.openadsdk.CJb.gb.gb ZMn;
    protected AtomicBoolean fw = new AtomicBoolean(false);

    @NonNull
    protected final bwT id;
    protected boolean kf;
    protected boolean pn;

    public void Ofk() {
    }

    public void ax() {
        if (this.Db) {
            this.Czi = true;
            ax(this.Is.td);
            this.ZMn.gb();
            Czi();
            if (ixo.LQ(this.id)) {
                this.Is.MW.cHk();
            }
        }
    }

    public void gb(int i) {
    }

    public boolean id() {
        return false;
    }

    public void pFY(boolean z) {
        if (this.Db) {
            gb gbVar = this.Is;
            if (gbVar.QLD) {
                this.YM = (FrameLayout) gbVar.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.RU);
                gb(z);
            }
        }
    }

    private void Czi() {
        int iRiD = this.id.riD();
        if (iRiD == -1) {
            if (ixo.id(this.id)) {
                com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.ZMn;
                if (gbVar == null || !gbVar.jK()) {
                    this.Is.FR.Wm();
                    return;
                } else {
                    this.Is.BPf.set(true);
                    this.Is.FR.kf();
                }
            } else {
                this.Is.BPf.set(true);
                this.Is.FR.kf();
            }
        } else {
            if (iRiD < 0) {
                return;
            }
            this.Is.vA.gq(false);
            if (ixo.id(this.id)) {
                com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar2 = this.ZMn;
                if (gbVar2 == null || !gbVar2.jK()) {
                    this.Is.jnv.sendEmptyMessageDelayed(1, iRiD);
                    return;
                }
                this.Is.jnv.sendEmptyMessageDelayed(600, iRiD);
            } else {
                this.Is.jnv.sendEmptyMessageDelayed(600, iRiD);
            }
        }
        gb gbVar3 = this.Is;
        if (gbVar3.Kj == null || !gbVar3.gq()) {
            return;
        }
        this.Is.Kj.gb(iRiD);
    }

    public void Is() {
        if (!this.fw.compareAndSet(false, true)) {
            this.Is.MW.id();
            return;
        }
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.ZMn;
        if (gbVar != null) {
            gbVar.gb(true);
        }
        this.Is.MW.Czi(true);
        gb gbVar2 = this.Is;
        gbVar2.UF.gb(true, gbVar2.FR);
        if (this.Is.UF.jK()) {
            this.Is.Kj.gb(r0.Ofk);
            return;
        }
        gb gbVar3 = this.Is;
        gbVar3.MW.gb(gbVar3.td, true);
        this.Is.MW.ax(true);
        this.Is.MW.pFY(true);
        this.Is.jnv.removeMessages(600);
    }

    public boolean LQ() {
        return this.Czi;
    }

    public void cHk() {
        if (this.Db && !this.kf) {
            this.kf = true;
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.ZMn;
            if (gbVar != null) {
                gbVar.gq();
            }
            FrameLayout frameLayout = this.YM;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public void gb(long j) {
    }

    public void gq() {
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar;
        if (!this.Db || this.fw.get() || (gbVar = this.ZMn) == null) {
            return;
        }
        gbVar.pFY();
    }

    public void jK() {
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar;
        if (!this.Db || this.fw.get() || (gbVar = this.ZMn) == null) {
            return;
        }
        gbVar.ax();
    }

    public LQ(gb gbVar) {
        this.Is = gbVar;
        this.Ofk = gbVar.Lb;
        this.LQ = gbVar.jK;
        bwT bwt = gbVar.pFY;
        this.id = bwt;
        this.Db = ixo.jK(bwt);
    }

    public void gb() {
        if (this.Db && !this.Rct) {
            this.Rct = true;
        }
    }

    public com.bytedance.sdk.openadsdk.Rct.cHk pFY() {
        return new com.bytedance.sdk.openadsdk.Rct.cHk() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.LQ.1
            @Override // com.bytedance.sdk.openadsdk.Rct.cHk
            public void gb() {
                LQ.this.Is.Dy.pFY(false);
            }
        };
    }

    public void gb(boolean z) {
        FrameLayout frameLayout = this.YM;
        if (frameLayout != null) {
            gb gbVar = this.Is;
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar2 = new com.bytedance.sdk.openadsdk.CJb.gb.gb(gbVar.HzY, this.id, gbVar.xQf, z, frameLayout);
            this.ZMn = gbVar2;
            gbVar2.gb(this.Is.Dy);
            this.ZMn.gb(true, pFY());
        }
    }

    public void ax(boolean z) {
        if (this.Db && this.ZMn != null && this.Czi) {
            this.ZMn.gb(z);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar;
        if (this.Db && (gbVar = this.ZMn) != null) {
            gbVar.gb(jKVar);
        }
    }
}
