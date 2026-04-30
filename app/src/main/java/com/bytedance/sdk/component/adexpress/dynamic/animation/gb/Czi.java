package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Czi extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        this.ax.setTag(2097610709, Integer.valueOf(this.pFY.ax()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        return arrayList;
    }

    public Czi(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
