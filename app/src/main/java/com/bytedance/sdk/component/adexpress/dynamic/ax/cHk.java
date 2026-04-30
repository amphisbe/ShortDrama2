package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.BPf;
import com.bytedance.sdk.component.adexpress.cHk.CJb;
import com.bytedance.sdk.component.adexpress.cHk.ED;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk extends ZMn<com.bytedance.sdk.component.adexpress.cHk.cHk> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.ZMn
    public void gq() {
    }

    private void gb(int i, int i2, int i3, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        this.gb = new com.bytedance.sdk.component.adexpress.cHk.cHk(this.pFY, i, i2, i3, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, czi.td() > 0 ? czi.td() : com.bytedance.sdk.component.adexpress.gq.pFY() ? 0 : 120);
        this.gb.setLayoutParams(layoutParams);
        this.gb.setClipChildren(false);
        this.gb.setSlideText(this.gq.xQf());
        ED ed = this.gb;
        if (ed instanceof com.bytedance.sdk.component.adexpress.cHk.cHk) {
            ((com.bytedance.sdk.component.adexpress.cHk.cHk) ed).setShakeText(this.gq.jtD());
            final CJb shakeView = ((com.bytedance.sdk.component.adexpress.cHk.cHk) this.gb).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new BPf.gb() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.cHk.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.ax.getDynamicClickListener());
            }
        }
    }

    public cHk(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, jKVar, czi);
        this.pFY = context;
        this.gq = czi;
        this.ax = jKVar;
        gb(i, i2, i3, jSONObject, czi);
    }
}
