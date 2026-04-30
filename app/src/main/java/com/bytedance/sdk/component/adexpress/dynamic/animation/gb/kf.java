package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class kf extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        float f;
        float fGb = com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.pFY.cHk());
        float fGb2 = com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), this.pFY.Czi());
        float f2 = 0.0f;
        if ("reverse".equals(this.pFY.YM())) {
            f = fGb2;
            fGb2 = 0.0f;
            f2 = fGb;
            fGb = 0.0f;
        } else {
            f = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.gq.pFY.gb(this.ax.getContext())) {
            fGb = -fGb;
            f2 = -f2;
        }
        this.ax.setTranslationX(fGb);
        this.ax.setTranslationY(fGb2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "translationX", fGb, f2).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.ax, "translationY", fGb2, f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        arrayList.add(gb(duration2));
        return arrayList;
    }

    public kf(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
