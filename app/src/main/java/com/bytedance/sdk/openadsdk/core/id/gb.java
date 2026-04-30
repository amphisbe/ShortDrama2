package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.core.OR;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class gb extends com.bytedance.sdk.openadsdk.core.jK.ax {
    protected int Czi;
    protected boolean Is;
    protected boolean LQ;
    protected int Ofk;
    protected String Rct;
    protected com.bytedance.sdk.openadsdk.core.model.bwT ax;
    protected String cHk;
    private com.bytedance.sdk.openadsdk.gq.Czi gb;
    protected com.bytedance.sdk.openadsdk.ax.ax gq;
    protected int id;
    protected TTDislikeDialogAbstract jK;
    protected Context pFY;

    public gb(@NonNull Context context) {
        super(context);
        this.cHk = "embeded_ad";
        this.LQ = true;
        this.Is = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.jK;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.ax.ax axVar = this.gq;
        if (axVar != null) {
            axVar.gb();
        } else {
            TTDelegateActivity.gb(this.ax, (String) null);
        }
    }

    public abstract void gb(View view, int i, com.bytedance.sdk.openadsdk.core.model.YM ym);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public String getDescription() {
        return !TextUtils.isEmpty(this.ax.Aqy()) ? this.ax.Aqy() : !TextUtils.isEmpty(this.ax.Iye()) ? this.ax.Iye() : "";
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.ax;
        return bwt == null ? "" : (bwt.pqc() == null || TextUtils.isEmpty(this.ax.pqc().pFY())) ? !TextUtils.isEmpty(this.ax.Bt()) ? this.ax.Bt() : "" : this.ax.pqc().pFY();
    }

    public float getRealHeight() {
        return Lb.ax(this.pFY, this.Ofk);
    }

    public float getRealWidth() {
        return Lb.ax(this.pFY, this.Czi);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        return (this.ax.pqc() == null || TextUtils.isEmpty(this.ax.pqc().pFY())) ? !TextUtils.isEmpty(this.ax.Bt()) ? this.ax.Bt() : !TextUtils.isEmpty(this.ax.Aqy()) ? this.ax.Aqy() : "" : this.ax.pqc().pFY();
    }

    public com.bytedance.sdk.openadsdk.core.Db.pFY.cHk getVideoView() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk;
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.ax;
        if (bwt != null && this.pFY != null) {
            if (com.bytedance.sdk.openadsdk.core.model.bwT.jK(bwt)) {
                try {
                    chk = new com.bytedance.sdk.openadsdk.core.Db.pFY.cHk(this.pFY, this.ax, this.cHk, true, false, this.gb);
                    chk.setVideoCacheUrl(this.Rct);
                    chk.setControllerStatusCallBack(new cHk.pFY() { // from class: com.bytedance.sdk.openadsdk.core.id.gb.2
                        @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.pFY
                        public void gb(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    chk.setIsAutoPlay(this.LQ);
                    chk.gb(this.Is, "bannerGetVideoView");
                } catch (Throwable unused) {
                    chk = null;
                }
                if (!com.bytedance.sdk.openadsdk.core.model.bwT.jK(this.ax) && chk != null && chk.gb(0L, true, false)) {
                    return chk;
                }
            } else {
                chk = null;
                if (!com.bytedance.sdk.openadsdk.core.model.bwT.jK(this.ax)) {
                }
            }
        }
        return null;
    }

    public void setDislikeInner(OR or) {
        if (or instanceof com.bytedance.sdk.openadsdk.ax.ax) {
            this.gq = (com.bytedance.sdk.openadsdk.ax.ax) or;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt;
        if (tTDislikeDialogAbstract != null && (bwt = this.ax) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(bwt.Ii(), this.ax.lka());
        }
        this.jK = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public gb(@NonNull Context context, String str) {
        super(context);
        this.cHk = "embeded_ad";
        this.LQ = true;
        this.Is = true;
        this.Rct = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void gb(View view, boolean z) {
        com.bytedance.sdk.openadsdk.core.pFY.pFY pfy;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.pFY;
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.ax;
            String str = this.cHk;
            pfy = new com.bytedance.sdk.openadsdk.core.pFY.gb(context, bwt, str, iwK.gb(str));
        } else {
            Context context2 = this.pFY;
            com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = this.ax;
            String str2 = this.cHk;
            pfy = new com.bytedance.sdk.openadsdk.core.pFY.pFY(context2, bwt2, str2, iwK.gb(str2));
        }
        view.setOnTouchListener(pfy);
        view.setOnClickListener(pfy);
        pfy.gb(new pFY() { // from class: com.bytedance.sdk.openadsdk.core.id.gb.1
            @Override // com.bytedance.sdk.openadsdk.core.id.pFY
            public void gb(View view2, int i, com.bytedance.sdk.openadsdk.core.model.YM ym) {
                gb.this.gb(view2, i, ym);
            }
        });
    }

    public void gb(int i) {
        this.Is = com.bytedance.sdk.openadsdk.core.ZMn.gq().pFY(String.valueOf(this.id));
        int iPFY = com.bytedance.sdk.openadsdk.core.ZMn.gq().pFY(i);
        if (3 == iPFY) {
            this.LQ = false;
            return;
        }
        int iAx = com.bytedance.sdk.component.utils.fw.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb());
        if (1 != iPFY || !iwK.gq(iAx)) {
            if (2 == iPFY) {
                if (iwK.jK(iAx) || iwK.gq(iAx) || iwK.cHk(iAx)) {
                    this.LQ = true;
                    return;
                }
                return;
            }
            if (5 != iPFY) {
                return;
            }
            if (!iwK.gq(iAx) && !iwK.cHk(iAx)) {
                return;
            }
        }
        this.LQ = true;
    }

    public void gb(View view) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.ax;
        if (bwt == null || bwt.hZZ() == null || view == null) {
            return;
        }
        gb(view, this.ax.Kj() == 1 && this.LQ);
    }
}
