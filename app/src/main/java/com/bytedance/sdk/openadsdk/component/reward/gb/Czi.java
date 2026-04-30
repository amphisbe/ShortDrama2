package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi extends LQ implements Handler.Callback {
    private final Handler BPf;
    int ax;
    boolean cHk;
    boolean gb;
    int gq;
    int jK;
    long pFY;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.Czi && ixo.ax(this.Is.pFY) && !this.fw.get()) {
            int i = message.arg1;
            if (i > 0) {
                this.Is.vA.gq(true);
                int i2 = this.jK - (this.gq - i);
                if (i2 == i) {
                    this.Is.vA.gb(String.valueOf(i), null);
                } else if (i2 > 0) {
                    this.Is.vA.gb(String.valueOf(i), String.format(bwT.gb(this.Is.Lb.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i2)));
                } else {
                    this.cHk = true;
                    if (ixo.LQ(this.Is.pFY)) {
                        this.Is.vA.ax();
                        this.Is.vA.jK(true);
                    } else {
                        this.Is.BPf.set(true);
                        this.Is.FR.kf();
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                int i3 = i - 1;
                messageObtain.arg1 = i3;
                this.BPf.sendMessageDelayed(messageObtain, 1000L);
                this.ax = i3;
            } else {
                this.cHk = true;
                if (!ixo.LQ(this.id) || (ixo.ED(this.id) && this.ZMn.jK())) {
                    this.Is.vA.gq(false);
                    this.Is.BPf.set(true);
                    this.Is.FR.kf();
                } else {
                    this.Is.vA.ax();
                    this.Is.vA.jK(true);
                }
                com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.ZMn;
                if (gbVar == null || gbVar.jK()) {
                    this.pn = true;
                }
            }
            Rct();
        }
        return true;
    }

    public int Czi() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void Ofk() {
        if (this.Db) {
            this.BPf.removeMessages(900);
            this.BPf.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void ax() {
        if (this.Db) {
            this.Czi = true;
            this.ZMn.gb();
            if (ixo.LQ(this.id)) {
                this.Is.MW.cHk();
            }
            this.gq = this.id.cTe();
            this.jK = com.bytedance.sdk.openadsdk.core.ZMn.gq().gb(String.valueOf(this.Is.cHk), this.id.BQT());
            this.pFY = System.currentTimeMillis();
            if (!this.Is.KiD) {
                Handler handler = this.BPf;
                handler.sendMessage(handler.obtainMessage(900, this.gq, 0));
            }
            this.Is.Dy.YM();
            com.bytedance.sdk.openadsdk.component.reward.Is is = this.Is.gX;
            if (is != null) {
                is.gb(this.gq);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void cHk() {
        if (this.Db && !this.kf) {
            super.cHk();
            this.BPf.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void gb() {
        if (this.Db && !this.Rct) {
            super.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void gq() {
        com.bytedance.sdk.openadsdk.core.widget.pFY pfy;
        if (this.Db) {
            super.gq();
            if (DeviceUtils.Czi() == 0) {
                this.Is.td = true;
            }
            gb gbVar = this.Is;
            if (gbVar.td) {
                gbVar.vA.pFY(true);
                ax(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy2 = this.Is.FR;
            if ((pfy2 == null || (pfy = pfy2.Db) == null || !pfy.isShowing()) && Czi() > 0) {
                gb(0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public boolean id() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void jK() {
        if (this.Db) {
            super.jK();
            if (ixo.ax(this.Is.pFY)) {
                this.Is.jnv.removeMessages(600);
            }
            this.BPf.removeMessages(900);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public com.bytedance.sdk.openadsdk.Rct.cHk pFY() {
        return new com.bytedance.sdk.openadsdk.Rct.cHk() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Czi.1
            @Override // com.bytedance.sdk.openadsdk.Rct.cHk
            public void gb() {
                Czi.this.Rct();
            }
        };
    }

    public Czi(gb gbVar) {
        super(gbVar);
        this.BPf = new Handler(this);
        this.gb = false;
        this.pFY = 0L;
        this.ax = 0;
        this.gq = 0;
        this.jK = 0;
        this.cHk = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rct() {
        boolean z;
        boolean zCHk;
        boolean z2 = false;
        if ((1.0f - (this.ax / this.gq)) * 100.0f >= com.bytedance.sdk.openadsdk.core.ZMn.gq().lw(String.valueOf(this.Is.cHk)).cHk) {
            z = true;
        } else {
            z = false;
        }
        int iGb = com.bytedance.sdk.openadsdk.core.ZMn.gq().gb(String.valueOf(this.Is.cHk));
        if (iGb == 0) {
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.ZMn;
            if (gbVar != null) {
                zCHk = gbVar.cHk();
            } else {
                zCHk = false;
            }
            if (this.pn) {
                zCHk = true;
            }
            if (z && zCHk) {
                z2 = true;
            }
        } else if (iGb == 1) {
            z2 = z;
        }
        if (z2) {
            this.Is.Dy.pFY(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void gb(boolean z) {
        if (this.YM != null) {
            try {
                com.bytedance.sdk.openadsdk.CJb.gb.pFY pfyGb = com.bytedance.sdk.openadsdk.CJb.gb.gq.gb().gb(this.id, this.YM, pFY());
                this.ZMn = pfyGb;
                pfyGb.gb(this.Is.Dy);
            } catch (Throwable th) {
                CJb.ax("RVIVPlayableNewManager", "PreRender injection exception" + th.getMessage());
            }
            if (this.ZMn == null) {
                super.gb(z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void gb(int i) {
        this.ax = i;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.LQ
    public void gb(long j) {
        if (this.Db && this.Czi && !this.Is.Is.get()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = Czi();
            this.BPf.sendMessageDelayed(messageObtain, j);
        }
    }
}
