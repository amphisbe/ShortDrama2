package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.BPf;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class kf implements Czi<com.bytedance.sdk.component.adexpress.cHk.BPf> {
    private int Czi;
    private int Ofk;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK ax;
    private int cHk;
    private com.bytedance.sdk.component.adexpress.cHk.BPf gb;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.Czi gq;
    private JSONObject id;
    private String jK;
    private Context pFY;

    private void jK() {
        final com.bytedance.sdk.component.adexpress.dynamic.cHk.gb dynamicClickListener = this.ax.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.jK)) {
            Context context = this.pFY;
            com.bytedance.sdk.component.adexpress.cHk.BPf bPf = new com.bytedance.sdk.component.adexpress.cHk.BPf(context, com.bytedance.sdk.component.adexpress.ax.gb.Ofk(context), this.cHk, this.Czi, this.Ofk, this.id);
            this.gb = bPf;
            if (bPf.getShakeLayout() != null) {
                this.gb.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.pFY;
            this.gb = new com.bytedance.sdk.component.adexpress.cHk.BPf(context2, com.bytedance.sdk.component.adexpress.ax.gb.Czi(context2), this.cHk, this.Czi, this.Ofk, this.id);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.gb.setGravity(17);
        layoutParams.gravity = 17;
        this.gb.setLayoutParams(layoutParams);
        this.gb.setTranslationY(com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, this.gq.FR()));
        this.gb.setShakeText(this.gq.xQf());
        this.gb.setClipChildren(false);
        this.gb.setOnShakeViewListener(new BPf.gb() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.kf.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.adexpress.cHk.BPf ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.clearAnimation();
    }

    public kf(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, String str, int i, int i2, int i3, JSONObject jSONObject) {
        this.pFY = context;
        this.ax = jKVar;
        this.gq = czi;
        this.jK = str;
        this.cHk = i;
        this.Czi = i2;
        this.Ofk = i3;
        this.id = jSONObject;
        jK();
    }
}
