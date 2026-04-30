package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Is extends gq {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        float f;
        float fIs = (float) this.pFY.Is();
        float fRct = (float) this.pFY.Rct();
        String strYM = this.pFY.YM();
        float f2 = 1.0f;
        if ("reverse".equals(strYM) || "alternate-reverse".equals(strYM)) {
            f = 1.0f;
        } else {
            f = fRct;
            fRct = 1.0f;
            f2 = fIs;
            fIs = 1.0f;
        }
        this.ax.setTag(2097610710, this.pFY.pFY());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "scaleX", fIs, f2).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.ax, "scaleY", fRct, f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        arrayList.add(gb(duration2));
        return arrayList;
    }

    public Is(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null && (viewGroup2 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK)) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
                if (viewGroup3 != null && (viewGroup3 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK)) {
                    viewGroup3.setClipChildren(false);
                    viewGroup3.setClipToPadding(false);
                }
            }
        }
    }
}
