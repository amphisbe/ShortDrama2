package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ofk extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ((ViewGroup) this.ax.getParent()).setClipChildren(false);
        ((ViewGroup) this.ax.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.ax.getParent().getParent().getParent()).setClipChildren(false);
        this.ax.setTag(2097610712, this.pFY.Ofk());
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        return arrayList;
    }

    public Ofk(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
