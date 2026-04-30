package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.gb.kf;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Rct {
    private final String BPf;
    private int CJb;
    View Czi;
    private jK ED;
    RelativeLayout Is;
    ImageView LQ;
    View Ofk;
    kf Rct;
    com.bytedance.sdk.openadsdk.core.jK.cHk YM;
    protected final com.bytedance.sdk.openadsdk.component.reward.gb.gb ax;

    @Nullable
    private com.bytedance.sdk.openadsdk.core.widget.Is bwT;
    FrameLayout cHk;
    private boolean eo;
    private final boolean fw;
    final bwT gq;
    PAGLogoView id;
    ImageView jK;
    public CJb kf;
    final Activity pFY;
    int gb = 3;
    protected int Db = 0;
    protected final AtomicBoolean pn = new AtomicBoolean(false);
    Runnable ZMn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Rct.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                bwT bwt = Rct.this.gq;
                if ((bwt == null || !bwt.uSv()) && (imageView = Rct.this.jK) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    Rct.this.ax.vA.gb(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public void ax() {
        this.cHk.removeAllViews();
    }

    public FrameLayout cHk() {
        return this.cHk;
    }

    public boolean gb() {
        return true;
    }

    public void gq() {
        if (this.ax.pFY.le() && ixo.ax(this.ax.pFY)) {
            return;
        }
        Lb.gb((View) this.cHk, 8);
        Lb.gb((View) this.bwT, 8);
        Lb.gb(this.Czi, 8);
        Lb.gb(this.Ofk, 8);
        pFY(8);
        Lb.gb((View) this.jK, 8);
        Lb.gb((View) this.id, 8);
        Lb.gb((View) this.Is, 8);
        Lb.gb((View) this.LQ, 8);
    }

    public void jK() {
        int iOsh = this.gq.osh();
        this.gb = iOsh;
        if (iOsh == -200) {
            this.gb = ZMn.gq().pn(String.valueOf(this.gq.ItR()));
        }
        if (this.gb != -1 || gb()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax.FR;
        if ((pfy instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.gq) || (pfy instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.ax)) {
            return;
        }
        pFY(0);
    }

    public void pFY() {
        if (this.eo) {
            return;
        }
        this.eo = true;
        this.CJb = this.ax.xQf;
        if (gb()) {
            kf kfVar = new kf(this.ax);
            this.Rct = kfVar;
            kfVar.gb();
        }
        fw();
        Activity activity = this.pFY;
        bwT bwt = this.gq;
        String str = this.BPf;
        FrameLayout frameLayout = this.cHk;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        CJb cJb = new CJb(activity, bwt, str, frameLayout, gbVar.Dy, gbVar.iwK);
        this.kf = cJb;
        cJb.gb();
    }

    private void fw() {
        RelativeLayout relativeLayout;
        jK jKVar = (jK) this.ax.iwK.findViewById(YM.Rct);
        this.ED = jKVar;
        jKVar.gb(this.ax);
        com.bytedance.sdk.openadsdk.core.widget.Is is = (com.bytedance.sdk.openadsdk.core.widget.Is) this.ax.iwK.findViewById(YM.Xr);
        this.bwT = is;
        if (is != null) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
            is.gb(gbVar.pFY, gbVar.jK, null);
        }
        this.id = (PAGLogoView) this.ax.iwK.findViewById(520093757);
        this.LQ = (ImageView) this.ax.iwK.findViewById(YM.PQ);
        this.jK = (ImageView) this.ax.iwK.findViewById(520093708);
        this.cHk = (FrameLayout) this.ax.iwK.findViewById(YM.Is);
        this.Czi = this.ax.iwK.findViewById(YM.ZMn);
        this.Ofk = this.ax.iwK.findViewById(YM.ib);
        this.Is = (RelativeLayout) this.ax.iwK.findViewById(YM.LJu);
        kf kfVar = this.Rct;
        if (kfVar == null || kfVar.gq() == null || (relativeLayout = this.Is) == null) {
            return;
        }
        relativeLayout.addView(this.Rct.gq(), new LinearLayout.LayoutParams(-1, -1));
        this.Rct.pFY();
    }

    public void Czi() {
        if (this.LQ.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.LQ.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.LQ.setLayoutParams(marginLayoutParams);
        }
    }

    public void Db() {
        try {
            Activity activity = this.ax.Lb;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, com.bytedance.sdk.component.utils.bwT.id(activity, "tt_fade_out"));
            if (animationLoadAnimation == null) {
                this.ax.Xia.Rct();
            } else {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Rct.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        Rct.this.ax.Xia.Rct();
                    }
                });
                this.ax.Xia.gb(animationLoadAnimation);
            }
        } catch (Throwable unused) {
            this.ax.Xia.Rct();
        }
    }

    public View Is() {
        return this.ED;
    }

    public View LQ() {
        return this.jK;
    }

    public void Ofk() {
        jK jKVar = this.ED;
        if (jKVar == null) {
            return;
        }
        jKVar.gb();
    }

    public void Rct() {
        try {
            kf kfVar = this.Rct;
            if (kfVar != null) {
                kfVar.ax();
            }
            RelativeLayout relativeLayout = this.Is;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.Is;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void YM() {
        CJb cJb = this.kf;
        if (cJb != null) {
            cJb.Ofk();
        }
    }

    public void ZMn() {
        com.bytedance.sdk.openadsdk.core.pFY.jK jKVarJK = this.ax.ixo.jK();
        View view = this.ED;
        if (view == null) {
            view = this.ax.iwK;
        }
        jKVarJK.onClick(view);
    }

    public void ax(int i) {
        bwT bwt = this.gq;
        if (bwt != null && bwt.le() && ixo.ax(this.gq)) {
            Lb.gb((View) this.bwT, i);
        }
    }

    public void cHk(int i) {
        Lb.gb((View) this.jK, i);
        if (i == 0 && !this.ax.LQ.get() && ixo.Czi(this.ax.pFY)) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
            com.bytedance.sdk.openadsdk.gq.ax.gb(gbVar.pFY, gbVar.jK, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.ax.sF);
        }
    }

    public boolean id() {
        ImageView imageView = this.jK;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void kf() {
        CJb cJb = this.kf;
        if (cJb != null) {
            cJb.Czi();
        }
    }

    public void pn() {
        CJb cJb = this.kf;
        if (cJb != null) {
            cJb.cHk();
        }
        ImageView imageView = this.jK;
        if (imageView != null) {
            imageView.removeCallbacks(this.ZMn);
        }
    }

    public Rct(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.ax = gbVar;
        this.pFY = gbVar.Lb;
        this.gq = gbVar.pFY;
        this.BPf = gbVar.jK;
        this.fw = gbVar.gq;
    }

    public void gb(boolean z) {
        Lb.gb((View) this.id, ixo.ax(this.gq) ? 8 : 0);
        Lb.gb((View) this.LQ, (this.gq.QU() && this.gq.fw()) ? 0 : 8);
        pFY(z);
        if (this.fw) {
            jK();
        }
    }

    public void jK(int i) {
        int i2 = this.gb;
        if (i2 == -1 || i != i2 || this.pn.get()) {
            return;
        }
        pFY(0);
        this.pn.set(true);
        Ofk();
    }

    public void gb(int i) {
        if (this.YM == null) {
            this.YM = new com.bytedance.sdk.openadsdk.core.jK.cHk(this.ax.Lb);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.YM.setLayoutParams(layoutParams);
            this.YM.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(this.ax.Lb, "tt_video_loading_progress_bar"));
            this.ax.Xia.cHk().addView(this.YM);
        }
        this.YM.setVisibility(i);
    }

    public void pFY(boolean z) {
        ImageView imageView;
        int iGb;
        if (this.CJb != 1 && (imageView = this.jK) != null && z) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (iGb = gb("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iGb > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = iGb;
                }
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax.FR;
        if ((pfy instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.gq) || (pfy instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.ax)) {
            return;
        }
        pFY(0);
    }

    public void gq(int i) {
        Lb.gb((View) this.id, i);
    }

    public void gb(int i, int i2) {
        FrameLayout frameLayout;
        if (this.gq.gX() == 1 && (frameLayout = this.cHk) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int iAx = Lb.ax((Context) this.pFY);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.cHk.getLayoutParams();
            layoutParams.width = iAx;
            int i3 = (iAx * 9) / 16;
            layoutParams.height = i3;
            this.cHk.setLayoutParams(layoutParams);
            this.Db = (Lb.jK(this.pFY) - i3) / 2;
        }
    }

    public void pFY(int i) {
        bwT bwt = this.gq;
        if (bwt != null && bwt.QU() && com.bytedance.sdk.openadsdk.core.model.kf.gb(this.gq)) {
            Lb.gb((View) this.ED, 8);
        } else {
            Lb.gb((View) this.ED, i);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.ax axVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        bwT bwt;
        if (this.cHk != null && (bwt = this.gq) != null && bwt.JCb() != null) {
            if (this.gq.JCb().cHk && !CJb.pFY(this.gq)) {
                gb((View.OnClickListener) axVar);
                gb(axVar);
            } else {
                gb(onClickListener);
            }
        }
        bwT bwt2 = this.gq;
        if (bwt2 != null && bwt2.gX() == 1) {
            if (this.gq.JCb() != null && (view2 = this.Czi) != null) {
                Lb.gb(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.Czi.getLayoutParams();
                layoutParams.height = this.Db;
                this.Czi.setLayoutParams(layoutParams);
                if (this.gq.JCb().pFY) {
                    this.Czi.setOnClickListener(axVar);
                    this.Czi.setOnTouchListener(onTouchListener);
                } else {
                    this.Czi.setOnClickListener(onClickListener);
                }
            }
            if (this.gq.JCb() != null && (view = this.Ofk) != null) {
                Lb.gb(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.Ofk.getLayoutParams();
                layoutParams2.height = this.Db;
                this.Ofk.setLayoutParams(layoutParams2);
                if (this.gq.JCb().gq) {
                    this.Ofk.setOnClickListener(axVar);
                    this.Ofk.setOnTouchListener(onTouchListener);
                } else {
                    this.Ofk.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.id;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Rct.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/Rct$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view3);
                    safedk_Rct$1_onClick_c5d7dc98d930e3374d69e155b5d638a7(view3);
                }

                public void safedk_Rct$1_onClick_c5d7dc98d930e3374d69e155b5d638a7(View p0) {
                    try {
                        Rct rct = Rct.this;
                        TTWebsiteActivity.gb(rct.pFY, rct.gq, rct.BPf);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.CJb.ax("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.LQ;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb((int) Lb.gb(ZMn.gb(), 14.0f, true), this.LQ, this.ax.pFY);
        }
    }

    private int gb(String str) {
        Resources resources = this.pFY.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void gb(View.OnClickListener onClickListener) {
        Lb.gb(this.cHk, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void gb(com.bytedance.sdk.openadsdk.core.pFY.ax axVar) {
        Lb.gb((View) this.cHk, (View.OnTouchListener) axVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void gb(float f) {
        Lb.gb(this.jK, f);
    }

    public void gb(Animation animation) {
        RelativeLayout relativeLayout = this.Is;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void gb(int i, pn pnVar) {
        CJb cJb = this.kf;
        if (cJb != null) {
            cJb.gb(i, pnVar);
        }
    }
}
