package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        View view = this.ax;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Is)) {
            View view2 = (View) this.ax.getParent();
            this.ax = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.ax.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        return arrayList;
    }

    public Db(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
