package com.bytedance.sdk.openadsdk.Wm.pFY;

import android.view.View;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ofk extends pFY {
    private int gq;

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public int cHk() {
        return 200;
    }

    public Ofk(Integer num, View view, bwT bwt, jK.gb gbVar) {
        super(num, view, bwt, 2000, gbVar);
        this.gq = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public boolean Rct() {
        int i = this.gq;
        boolean z = i == 2 || i == 0;
        if (z) {
            this.ax.set(false);
        }
        return !z || super.Rct();
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public boolean ax() {
        return cHk.gb(this.gb.get(), this.pFY.qX()) && this.gq == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public void gb() {
        if (this.gq != 1) {
            return;
        }
        super.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public void gq() {
        super.gq();
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public void pFY(int i) {
        if (!id()) {
            if (i == 6 || i == 5) {
                this.gq = 0;
                Ofk();
            }
            if (i == 3 || i == 2) {
                this.gq = 2;
                Ofk();
            }
            if (this.gq != 1 && i == 0) {
                this.gq = 1;
                gb();
            }
        }
    }
}
