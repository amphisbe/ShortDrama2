package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.Db.gq.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class oD implements Handler.Callback, gb.InterfaceC0249gb {
    private boolean Czi;
    private int LQ;
    private boolean Ofk;
    private int Rct;
    private boolean cHk;
    private final com.bytedance.sdk.openadsdk.core.model.bwT gq;
    private boolean id;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb jK;
    private float gb = 1.0f;
    private int pFY = 1000;
    private final Handler ax = new Handler(Looper.getMainLooper(), this);
    private int Is = 0;

    public boolean gb() {
        return this.cHk;
    }

    public void ax() {
        if (this.cHk) {
            this.ax.removeMessages(1024);
            this.ax.sendEmptyMessage(1024);
            this.Czi = false;
        }
    }

    public void gb(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0d);
        if (this.Czi && !this.Ofk) {
            this.Is = iCeil;
            ax();
        } else {
            if (this.cHk || this.Ofk) {
                return;
            }
            this.Is = iCeil;
            this.cHk = true;
            pFY();
        }
    }

    public void gq() {
        if (!this.cHk || this.Czi) {
            return;
        }
        this.ax.removeMessages(1024);
        this.Czi = true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1024) {
            int i = this.LQ;
            int i2 = this.Is;
            int i3 = i - i2;
            this.jK.bwT.gb(((long) i2) * 1000);
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.Is + ", mRemainTimeInSeconds=" + i3);
            if (i3 > 0) {
                Activity activity = this.jK.Lb;
                if (activity instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) activity).pFY(((long) this.Is) * 1000, this.LQ);
                }
                com.bytedance.sdk.openadsdk.component.reward.view.LQ lq = this.jK.lK;
                boolean z = false;
                if (lq != null && lq.gb() != null) {
                    this.jK.lK.gb().setTime(String.valueOf(i3), this.Is, 0, false);
                }
                if (this.gq.BQT()) {
                    com.bytedance.sdk.openadsdk.component.reward.view.LQ lq2 = this.jK.lK;
                    if (lq2 != null) {
                        if (lq2.id() && this.Rct > 0) {
                            z = true;
                        }
                        this.id = z;
                    }
                    if (!this.id || this.Is < this.Rct || this.jK.pFY.HMo() == 5 || this.jK.pFY.HMo() == 33) {
                        this.jK.vA.gb(String.valueOf(i3), null);
                    } else {
                        this.jK.gb(true);
                        this.jK.vA.gb(String.valueOf(i3), TTAdDislikeToast.getSkipText());
                        this.jK.vA.jK(true);
                    }
                } else if (this.gq.dr() && (this.jK.lK.id() || this.jK.pFY.uSv())) {
                    Activity activity2 = this.jK.Lb;
                    if (activity2 instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) activity2).ax(this.Is);
                    }
                    this.jK.vA.gq(true);
                    this.jK.vA.gb(String.valueOf(i3), null);
                }
                this.Is++;
                if (this.jK.bwT.ax()) {
                    com.bytedance.sdk.openadsdk.core.model.OR orRs = this.jK.pFY.Rs();
                    if (orRs != null) {
                        float fGb = orRs.gb();
                        this.gb = fGb;
                        if (fGb <= 0.0f) {
                            this.gb = 1.0f;
                        }
                    }
                } else {
                    this.gb = 1.0f;
                }
                int i4 = (int) (1000.0f / this.gb);
                com.bytedance.sdk.component.utils.CJb.gb("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i4)));
                this.ax.sendEmptyMessageDelayed(message.what, i4);
            }
        }
        return true;
    }

    public void jK() {
        this.ax.removeMessages(1024);
        this.cHk = false;
        this.Ofk = true;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.jK;
        if (gbVar != null) {
            gbVar.bwT.pst();
        }
    }

    public void pFY() {
        this.ax.sendEmptyMessage(1024);
        this.Czi = false;
    }

    public oD(@NonNull com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar, @NonNull com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        this.LQ = 0;
        this.Rct = 0;
        this.jK = gbVar;
        this.gq = bwt;
        if (bwt.BQT()) {
            if (bwt.zU() >= 0) {
                this.Rct = bwt.zU();
            } else {
                this.Rct = com.bytedance.sdk.openadsdk.core.ZMn.gq().id(String.valueOf(bwt.ItR()));
            }
        } else if (bwt.dr()) {
            if (bwt.RuP() >= 0) {
                this.Rct = bwt.RuP();
            } else {
                this.Rct = com.bytedance.sdk.openadsdk.core.ZMn.gq().fw(String.valueOf(bwt.ItR()));
            }
        }
        this.LQ = (int) gbVar.bwT.UF();
        com.bytedance.sdk.component.utils.CJb.gb("TTAD.TopLayoutHelper", "totalTime: " + this.LQ + ", skipTime=" + this.Rct);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.gb.InterfaceC0249gb
    public void gb(int i) {
        com.bytedance.sdk.component.utils.CJb.gb("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i)));
        if (i == 1) {
            ax();
            return;
        }
        if (i == 2) {
            gq();
        } else if (i == 3 || i == 4) {
            jK();
        }
    }
}
