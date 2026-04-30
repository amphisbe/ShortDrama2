package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        float fFw = this.pFY.fw() / 100.0f;
        float fBPf = this.pFY.BPf() / 100.0f;
        if ("reverse".equals(this.pFY.YM()) && this.pFY.pn() <= 0.0d) {
            fBPf = fFw;
            fFw = fBPf;
        }
        this.ax.setAlpha(fFw);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "alpha", fFw, fBPf).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        return arrayList;
    }

    public gb(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
