package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class YM extends com.bytedance.sdk.openadsdk.core.Db.pFY.cHk implements View.OnClickListener {
    private boolean ZMn;

    public YM(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, com.bytedance.sdk.openadsdk.gq.Czi czi, boolean z) {
        super(context, bwt, false, str, false, false, czi);
        this.ZMn = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk
    public void gb(boolean z) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/YM;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked(h.u, view);
        safedk_YM_onClick_e1ff7b30ff963cd8a4098ff20d1c382a(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void fw() {
        Lb.gb((View) this.Czi, 0);
        Lb.gb((View) this.Ofk, 0);
        Lb.gb((View) this.LQ, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk
    public void ax() {
        if (this.ZMn) {
            super.ax();
        }
    }

    public void gb(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.Db.pFY.ax axVar = this.pFY;
        if (axVar != null) {
            axVar.pFY(i, i2);
        }
    }

    public void gq() {
        ImageView imageView = this.LQ;
        if (imageView != null) {
            Lb.gb((View) imageView, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.id;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            BPf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.id;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            BPf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk
    public void pFY() {
        if (!this.jK || !Wm.pFY(this.Rct)) {
            this.gq = false;
        }
        super.pFY();
    }

    public void safedk_YM_onClick_e1ff7b30ff963cd8a4098ff20d1c382a(View p0) {
        View p02 = this.id;
        if (p02 != null && p02.getVisibility() == 0) {
            View p03 = this.Czi;
            Lb.jK(p03);
        }
        ax();
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.ZMn = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        com.bytedance.sdk.openadsdk.core.Db.pFY.ax axVar = this.pFY;
        if (axVar != null) {
            axVar.jK(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.Db.pFY.jK jKVarRct;
        com.bytedance.sdk.openadsdk.core.Db.pFY.ax axVar = this.pFY;
        if (axVar == null || (jKVarRct = axVar.Rct()) == null) {
            return;
        }
        jKVarRct.gb(z);
    }

    private void BPf() {
        Czi();
        RelativeLayout relativeLayout = this.Czi;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.gb.hZZ().LQ(), this.gb.hZZ().ax(), this.gb.hZZ().pFY(), this.Ofk, this.gb);
            }
        }
        fw();
    }

    public void jK() {
        Czi();
        Lb.gb((View) this.Czi, 0);
    }
}
