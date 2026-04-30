package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        float f = this.ax.getLayoutParams().width;
        this.ax.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "translationX", f, 0.0f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.ax, "alpha", 0.0f, 1.0f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        arrayList.add(gb(duration2));
        return arrayList;
    }

    public cHk(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
