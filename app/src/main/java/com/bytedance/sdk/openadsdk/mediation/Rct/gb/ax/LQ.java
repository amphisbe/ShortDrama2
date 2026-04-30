package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LQ extends id {
    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id
    public void gq() {
        if (gb()) {
            return;
        }
        for (int i = 0; i < this.LQ; i++) {
            int i2 = this.id.get(i).gb;
            if (i2 == 0) {
                return;
            }
            if (i2 == 1) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "wf has best fill");
                this.cHk = 1;
                this.gb.gb();
                return;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "wf all failed");
        this.cHk = 2;
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id
    public void gb(boolean z, final int i) {
        if (z) {
            this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.LQ.1
                @Override // java.lang.Runnable
                public void run() {
                    LQ lq = LQ.this;
                    lq.Rct = true;
                    if (i < lq.id.size()) {
                        LQ.this.id.get(i).gb(1);
                    }
                    LQ.this.gq();
                }
            });
        } else {
            this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.LQ.2
                @Override // java.lang.Runnable
                public void run() {
                    if (i < LQ.this.id.size()) {
                        LQ.this.id.get(i).gb(2);
                    }
                    LQ.this.gq();
                    LQ lq = LQ.this;
                    int i2 = lq.Is + 1;
                    lq.Is = i2;
                    lq.gb(i2);
                }
            });
        }
    }

    public LQ(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, gb.pFY pfy, gb gbVar) {
        super(is, chk, axVar, gqVar, pfy, gbVar);
    }
}
