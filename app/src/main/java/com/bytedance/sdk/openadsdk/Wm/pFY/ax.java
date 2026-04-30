package com.bytedance.sdk.openadsdk.Wm.pFY;

import android.view.View;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax extends pFY {
    private int gq;

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public void pFY(int i) {
    }

    public ax(Integer num, View view, bwT bwt, jK.gb gbVar) {
        super(num, view, bwt, 1000, gbVar);
        this.gq = -1;
        pFY(view);
    }

    private void pFY(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.gq = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public boolean ax() {
        WeakReference<View> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.gb.get();
        if (this.gq == -1) {
            pFY(view);
        }
        return cHk.gb(view, this.gq == 1, this.pFY.qX());
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public int cHk() {
        bwT bwt = this.pFY;
        return (bwt != null && bwt.iwK() && this.pFY.azh() == 1) ? 1000 : 100;
    }

    @Override // com.bytedance.sdk.openadsdk.Wm.pFY.pFY
    public void gq() {
        super.gq();
    }
}
