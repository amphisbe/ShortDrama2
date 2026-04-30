package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.ED;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ZMn<E extends ED> implements Czi<E> {
    protected com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK ax;
    protected ED gb;
    protected com.bytedance.sdk.component.adexpress.dynamic.gq.Czi gq;
    protected int jK;
    protected Context pFY;

    public ZMn(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, int i) {
        this.jK = i;
        this.pFY = context;
        this.ax = jKVar;
        this.gq = czi;
        gq();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }

    public void gq() {
        this.gb = new ED(this.pFY, this.gq.HzY());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, 100 - this.jK);
        this.gb.setLayoutParams(layoutParams);
        try {
            this.gb.setGuideText(this.gq.xQf());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    /* JADX INFO: renamed from: jK, reason: merged with bridge method [inline-methods] */
    public E ax() {
        return (E) this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.pFY();
    }

    public ZMn(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this(context, jKVar, czi, 0);
    }
}
