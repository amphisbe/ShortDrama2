package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Rct extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        int i;
        int i2;
        this.ax.setTag(2097610711, Integer.valueOf(this.pFY.gq()));
        View view = this.ax;
        if (view == null || !com.bytedance.sdk.component.adexpress.gq.pFY.gb(view.getContext())) {
            i = 0;
            i2 = 1;
        } else {
            i2 = 0;
            i = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "shineValue", i, i2).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        return arrayList;
    }

    public Rct(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
