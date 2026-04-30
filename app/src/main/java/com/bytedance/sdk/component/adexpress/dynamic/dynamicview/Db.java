package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db extends cHk {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public void cHk() {
        com.bytedance.sdk.component.adexpress.pFY.Db renderRequest = this.pn.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.rpe())) {
            super.cHk();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Czi, this.Ofk);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    public Db(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        TextView textView = new TextView(context);
        this.kf = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.kf, getWidgetLayoutParams());
    }

    private boolean gb() {
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            return false;
        }
        if ((TextUtils.isEmpty(this.Rct.pFY) || !this.Rct.pFY.contains("adx:")) && !com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean id() {
        /*
            r4 = this;
            super.id()
            android.view.View r0 = r4.kf
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r1 = r4.Rct
            int r1 = r1.Ofk()
            r0.setTextAlignment(r1)
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r1 = r4.Rct
            int r1 = r1.Czi()
            r0.setTextColor(r1)
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r1 = r4.Rct
            float r1 = r1.jK()
            r0.setTextSize(r1)
            boolean r0 = com.bytedance.sdk.component.adexpress.gq.pFY()
            if (r0 == 0) goto L8a
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            r0.setIncludeFontPadding(r1)
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.Context r2 = com.bytedance.sdk.component.adexpress.gq.gb()
            int r3 = r4.Ofk
            float r3 = (float) r3
            int r2 = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(r2, r3)
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r3 = r4.Rct
            int r3 = r3.pFY()
            int r2 = r2 - r3
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r3 = r4.Rct
            int r3 = r3.gb()
            int r2 = r2 - r3
            float r2 = (float) r2
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 - r3
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r3 = r4.Rct
            float r3 = r3.jK()
            float r2 = java.lang.Math.min(r2, r3)
            r0.setTextSize(r2)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r0 = r4.pn
            if (r0 == 0) goto L80
            com.bytedance.sdk.component.adexpress.pFY.Db r0 = r0.getRenderRequest()
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.ixo()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L80
            android.view.View r2 = r4.kf
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setText(r0)
            goto L82
        L80:
            r1 = 8
        L82:
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setVisibility(r1)
            goto Lc3
        L8a:
            boolean r0 = r4.gb()
            if (r0 == 0) goto Lb2
            boolean r0 = com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY()
            if (r0 == 0) goto La2
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.jK.Is.gb()
            r0.setText(r1)
            goto Lc3
        La2:
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.gq.Czi r1 = r4.Rct
            java.lang.String r1 = r1.pFY
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.jK.Is.gb(r1)
            r0.setText(r1)
            goto Lc3
        Lb2:
            android.view.View r0 = r4.kf
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "tt_logo_cn"
            int r1 = com.bytedance.sdk.component.utils.bwT.pFY(r1, r2)
            r0.setText(r1)
        Lc3:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Db.id():boolean");
    }
}
