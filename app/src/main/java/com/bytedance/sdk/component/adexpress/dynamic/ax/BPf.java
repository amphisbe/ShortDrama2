package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.lK;
import com.bytedance.sdk.component.utils.bwT;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BPf implements Czi<lK> {
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK ax;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.LQ cHk;
    private lK gb;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.Czi gq;
    private String jK;
    private Context pFY;

    private void jK() {
        int iTd = this.gq.td();
        final com.bytedance.sdk.component.adexpress.dynamic.cHk.gb dynamicClickListener = this.ax.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.jK)) {
            Context context = this.pFY;
            lK lKVar = new lK(context, com.bytedance.sdk.component.adexpress.ax.gb.id(context), this.cHk);
            this.gb = lKVar;
            if (lKVar.getWriggleLayout() != null) {
                this.gb.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.gb.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.gq.wQM())) {
                    this.gb.getTopTextView().setText(bwT.pFY(this.pFY, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.gb.getTopTextView().setText(this.gq.wQM());
                }
            }
        } else {
            Context context2 = this.pFY;
            this.gb = new lK(context2, com.bytedance.sdk.component.adexpress.ax.gb.id(context2), this.cHk);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.gb.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.pFY, iTd)));
        this.gb.setLayoutParams(layoutParams);
        this.gb.setShakeText(this.gq.xQf());
        this.gb.setClipChildren(false);
        final View wriggleProgressIv = this.gb.getWriggleProgressIv();
        this.gb.setOnShakeViewListener(new lK.gb() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.BPf.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public lK ax() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.clearAnimation();
    }

    public BPf(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, String str, com.bytedance.sdk.component.adexpress.dynamic.gq.LQ lq) {
        this.pFY = context;
        this.ax = jKVar;
        this.gq = czi;
        this.jK = str;
        this.cHk = lq;
        jK();
    }
}
