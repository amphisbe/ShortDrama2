package com.bytedance.sdk.openadsdk.gb.pFY.gb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.Is.gq;
import com.bytedance.sdk.openadsdk.core.id.BPf;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gb.pFY.Ofk;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ax extends Ofk {
    protected String Is;
    protected CJb LQ;
    protected final Context Ofk;
    private boolean Rct;
    protected AdSlot id;

    public ax(@NonNull Context context, bwT bwt, AdSlot adSlot) {
        super(context, bwt, 5, true);
        this.Is = "embeded_ad";
        this.Rct = false;
        this.pFY.kf(1);
        this.gq.gb(this);
        this.Ofk = context;
        this.id = adSlot;
        gb();
        pFY();
    }

    private void pFY() {
        CJb cJb = this.LQ;
        if (cJb != null) {
            cJb.setBackupListener(new com.bytedance.sdk.component.adexpress.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.ax.1
                @Override // com.bytedance.sdk.component.adexpress.pFY.ax
                public boolean gb(ViewGroup viewGroup, int i) {
                    gb gbVar = new gb(ax.this.LQ.getContext());
                    gbVar.setExtraFuncationHelper(((Ofk) ax.this).gq);
                    gbVar.gb(ax.this.LQ);
                    return true;
                }
            });
        }
    }

    public void ax() {
        CJb cJb = this.LQ;
        if (cJb != null) {
            cJb.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.gb.pFY.gb.ax.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    if (!ax.this.LQ.eo()) {
                        ax.this.gb(f, f2);
                        if (ax.this.Rct) {
                            ax.this.LQ.fw();
                            return;
                        }
                        return;
                    }
                    ax axVar = ax.this;
                    Context context = axVar.Ofk;
                    bwT bwt = ((Ofk) axVar).pFY;
                    ax axVar2 = ax.this;
                    com.bytedance.sdk.openadsdk.gb.pFY.pFY pfy = new com.bytedance.sdk.openadsdk.gb.pFY.pFY(context, bwt, 5, axVar2.id, ((Ofk) axVar2).gq, ((Ofk) ax.this).gb);
                    ax axVar3 = ax.this;
                    if (axVar3 instanceof pFY) {
                        pfy.gb(((BPf) axVar3.gq()).getVideoAdListener());
                    }
                    ((Ofk) ax.this).gq.gb((com.bytedance.sdk.openadsdk.core.pFY.gb) ax.this.LQ.getClickCreativeListener());
                    PAGMediaView pAGMediaViewId = ((Ofk) ax.this).gq.id();
                    if (pAGMediaViewId == null) {
                        pAGMediaViewId = new PAGMediaView(ax.this.Ofk);
                    }
                    ax.this.LQ.addView(pAGMediaViewId);
                }
            });
        }
    }

    public CJb gq() {
        return this.LQ;
    }

    public void jK() {
        CJb cJb = this.LQ;
        if (cJb != null) {
            cJb.BPf();
        }
    }

    public void gb() {
        this.LQ = new CJb(this.Ofk, this.pFY, this.id, this.Is);
        ax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(float f, float f2) {
        CJb cJb = this.LQ;
        if (cJb != null && gq.gb(cJb.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.LQ.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.LQ.setLayoutParams(layoutParams);
            return;
        }
        int iPFY = Lb.pFY(this.Ofk, f);
        int iPFY2 = Lb.pFY(this.Ofk, f2);
        ViewGroup.LayoutParams layoutParams2 = this.LQ.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iPFY, iPFY2);
        } else {
            layoutParams2.width = iPFY;
            layoutParams2.height = iPFY2;
        }
        this.LQ.setLayoutParams(layoutParams2);
    }

    public void gb(boolean z) {
        this.Rct = z;
    }
}
