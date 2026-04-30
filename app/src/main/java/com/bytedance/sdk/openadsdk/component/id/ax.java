package com.bytedance.sdk.openadsdk.component.id;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ax extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    com.bytedance.sdk.openadsdk.core.jK.Ofk Czi;
    com.bytedance.sdk.openadsdk.core.jK.Ofk Is;
    com.bytedance.sdk.openadsdk.core.jK.Ofk LQ;
    final Czi Ofk;
    com.bytedance.sdk.openadsdk.core.widget.ax Rct;
    com.bytedance.sdk.openadsdk.core.jK.gq ax;
    ZMn cHk;
    com.bytedance.sdk.openadsdk.core.jK.gq gb;
    PAGLogoView gq;
    ZMn id;
    com.bytedance.sdk.openadsdk.core.jK.Ofk jK;
    com.bytedance.sdk.openadsdk.core.jK.ax pFY;

    @Override // com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public abstract com.bytedance.sdk.openadsdk.core.jK.gq getAdIconView();

    public abstract com.bytedance.sdk.openadsdk.core.jK.Ofk getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.jK.jK getOverlayLayout() {
        return null;
    }

    public abstract YM getScoreBar();

    public abstract View getUserInfo();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public PAGLogoView getAdLogo() {
        return this.gq;
    }

    public com.bytedance.sdk.openadsdk.core.jK.gq getBackImage() {
        return this.gb;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getClickButton() {
        return this.jK;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getContent() {
        return this.Is;
    }

    public com.bytedance.sdk.openadsdk.core.widget.ax getDspAdChoice() {
        return this.Rct;
    }

    public ZMn getHostAppIcon() {
        return this.cHk;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getHostAppName() {
        return this.Czi;
    }

    public ZMn getIconOnlyView() {
        return this.id;
    }

    public com.bytedance.sdk.openadsdk.core.jK.gq getImageView() {
        return this.ax;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getTitle() {
        return this.LQ;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getTopCountDown() {
        Czi czi = this.Ofk;
        if (czi != null) {
            return czi.getTopCountDown();
        }
        return null;
    }

    public View getTopDisLike() {
        Czi czi = this.Ofk;
        if (czi != null) {
            return czi.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.jK.gq getTopSkip() {
        Czi czi = this.Ofk;
        if (czi != null) {
            return czi.getTopSkip();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.jK.ax getVideoContainer() {
        return this.pFY;
    }

    public ax(Context context) {
        super(context);
        this.Ofk = new Czi(context);
    }
}
