package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ZMn extends gb {
    private CJb Db;
    private FrameLayout gb;
    private FrameLayout pn;

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, CJb cJb, ViewGroup viewGroup) {
        if (bwt == null) {
            return;
        }
        setBackgroundColor(-1);
        this.ax = bwt;
        this.Db = cJb;
        if (bwt.azh() == 7) {
            this.cHk = "rewarded_video";
        } else {
            this.cHk = "fullscreen_interstitial_ad";
        }
        pFY();
        if (com.bytedance.sdk.openadsdk.core.model.CJb.ax(bwt)) {
            this.Db.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.Db.addView(this, layoutParams);
        }
        int i = com.bytedance.sdk.openadsdk.utils.YM.zAq;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(str, viewFindViewById);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void ax() {
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(this.pFY);
        this.gb = axVar;
        addView(axVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(this.pFY);
        this.pn = axVar2;
        this.gb.addView(axVar2, new FrameLayout.LayoutParams(-1, -1));
        this.pn.removeAllViews();
    }

    private void pFY() {
        this.Czi = Lb.pFY(this.pFY, this.Db.getExpectExpressWidth());
        this.Ofk = Lb.pFY(this.pFY, this.Db.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.Czi, this.Ofk);
        }
        layoutParams.width = this.Czi;
        layoutParams.height = this.Ofk;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.ax.gX();
        ax();
    }

    public View getBackupContainerBackgroundView() {
        return this.gb;
    }

    public FrameLayout getVideoContainer() {
        return this.pn;
    }

    public ZMn(@NonNull Context context) {
        super(context);
        this.pFY = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb(View view, int i, com.bytedance.sdk.openadsdk.core.model.YM ym) {
        CJb cJb = this.Db;
        if (cJb != null) {
            cJb.gb(view, i, ym);
        }
    }
}
