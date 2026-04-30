package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.Ll1;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BPf {
    private com.bykv.vk.openvk.gb.gb.gb.ax.pFY Czi;
    private ViewGroup Ofk;
    private Context ax;
    private boolean cHk = false;
    private View gb;
    private com.bytedance.sdk.openadsdk.core.Db.pFY.gb gq;
    private pFY jK;
    private TextView pFY;

    public enum gb {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    public interface pFY {
        void Is();

        boolean LQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        if (this.ax == null) {
            return;
        }
        gq();
    }

    private void gq() {
        View view = this.gb;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void pFY() {
        this.Czi = null;
    }

    public void gb(Context context, ViewGroup viewGroup) {
        if (context == null || !Ll1.IL1Iii(viewGroup)) {
            return;
        }
        this.Ofk = viewGroup;
        this.ax = com.bytedance.sdk.openadsdk.core.ZMn.gb().getApplicationContext();
    }

    private void gb(Context context, View view, boolean z) {
        ViewGroup.LayoutParams layoutParamsGb;
        if (context == null || view == null || this.gb != null || (layoutParamsGb = gb(this.Ofk)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pn.kf kfVar = new com.bytedance.sdk.openadsdk.pn.kf(context);
        this.gb = kfVar;
        kfVar.setLayoutParams(layoutParamsGb);
        this.Ofk.addView(this.gb);
        this.pFY = (TextView) this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.f24976Ii);
        View viewFindViewById = this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.ZU);
        if (z) {
            viewFindViewById.setClickable(true);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.BPf.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/BPf$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_BPf$1_onClick_6104e901ffd55f1b71db5e87bdb35c56(view2);
                }

                public void safedk_BPf$1_onClick_6104e901ffd55f1b71db5e87bdb35c56(View p0) {
                    BPf.this.ax();
                    if (BPf.this.gq != null) {
                        BPf.this.gq.gb(gb.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
        }
    }

    private ViewGroup.LayoutParams gb(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.pFY.gb gbVar, pFY pfy) {
        this.jK = pfy;
        this.gq = gbVar;
    }

    public boolean gb(int i, com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy, boolean z) {
        Context context = this.ax;
        if (context == null || pfy == null) {
            return true;
        }
        gb(context, this.Ofk, z);
        this.Czi = pfy;
        if (i == 1 || i == 2) {
            return gb(i);
        }
        return true;
    }

    private boolean gb(int i) {
        pFY pfy;
        if (gb() || this.cHk) {
            return true;
        }
        if (this.gq != null && (pfy = this.jK) != null) {
            if (pfy.LQ()) {
                this.gq.jK(null, null);
            }
            this.gq.gb(gb.PAUSE_VIDEO, (String) null);
        }
        gb(this.Czi, true);
        return false;
    }

    public void gb(boolean z) {
        if (z) {
            pFY();
        }
        gq();
    }

    public boolean gb() {
        View view = this.gb;
        return view != null && view.getVisibility() == 0;
    }

    private void gb(com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy, boolean z) {
        View view;
        String str;
        View view2;
        if (pfy == null || (view = this.gb) == null || this.ax == null || view.getVisibility() == 0) {
            return;
        }
        pFY pfy2 = this.jK;
        if (pfy2 != null) {
            pfy2.Is();
        }
        double dCeil = Math.ceil((pfy.jK() * 1.0d) / 1048576.0d);
        if (z) {
            str = String.format(bwT.gb(this.ax, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(dCeil).floatValue()));
        } else {
            str = bwT.gb(this.ax, "tt_video_without_wifi_tips") + bwT.gb(this.ax, "tt_video_bytesize");
        }
        Lb.gb(this.gb, 0);
        Lb.gb(this.pFY, str);
        if (!Lb.gq(this.gb) || (view2 = this.gb) == null) {
            return;
        }
        view2.bringToFront();
    }
}
