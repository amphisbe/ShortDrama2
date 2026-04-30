package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.kf;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class fw {
    private final Context Czi;
    private com.bytedance.sdk.openadsdk.core.jK.cHk LQ;
    private ImageView Ofk;
    private boolean Rct;
    private final bwT cHk;
    kf gb;
    private TextView id;
    private final RelativeLayout jK;
    TTAdDislikeToast pFY;
    final AtomicBoolean ax = new AtomicBoolean(false);
    final AtomicBoolean gq = new AtomicBoolean(false);
    private final int Is = Lb.pFY(com.bytedance.sdk.openadsdk.core.ZMn.gb(), 44.0f);

    private void Czi() {
        this.pFY.show(TTAdDislikeToast.getDislikeTip());
    }

    private void cHk() {
        try {
            if (this.gb == null) {
                kf kfVar = new kf(this.Czi, this.cHk);
                this.gb = kfVar;
                kfVar.setDislikeSource("landing_page");
                this.gb.setCallback(new kf.gb() { // from class: com.bytedance.sdk.openadsdk.common.fw.6
                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void gb(View view) {
                        fw.this.ax.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void gb(FilterWord filterWord) {
                        if (fw.this.gq.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        fw.this.gq.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void pFY(View view) {
                        fw.this.ax.set(false);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.jK.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.gb);
            if (this.pFY == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.Czi);
                this.pFY = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    private void jK() {
        this.Ofk = (ImageView) this.jK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.FR);
        this.id = (TextView) this.jK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.wQM);
        ImageView imageView = (ImageView) this.jK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.Kj);
        this.LQ = (com.bytedance.sdk.openadsdk.core.jK.cHk) this.jK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.KiD);
        bwT bwt = this.cHk;
        if (bwt != null) {
            this.id.setText(TextUtils.isEmpty(bwt.Aqy()) ? com.bytedance.sdk.component.utils.bwT.gb(this.Czi, "tt_web_title_default") : this.cHk.Aqy());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.fw.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/fw$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_fw$1_onClick_83a282a19d44d4c5b82f96544f7cabee(view);
            }

            public void safedk_fw$1_onClick_83a282a19d44d4c5b82f96544f7cabee(View p0) {
                fw.this.gq();
            }
        });
    }

    public ImageView ax() {
        return this.Ofk;
    }

    public void gq() {
        if (this.gq.get()) {
            Czi();
            return;
        }
        if (this.gb == null) {
            cHk();
        }
        kf kfVar = this.gb;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    public void pFY() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.jK.getLayoutParams();
            if (this.Rct || marginLayoutParams.topMargin != 0) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.Is);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.fw.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    fw.this.jK.setLayoutParams(marginLayoutParams);
                }
            });
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.fw.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    fw.this.Rct = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    fw.this.Rct = true;
                }
            });
            valueAnimatorOfInt.start();
        } catch (Throwable unused) {
        }
    }

    public fw(Context context, RelativeLayout relativeLayout, bwT bwt) {
        this.Czi = context;
        this.jK = relativeLayout;
        this.cHk = bwt;
        jK();
    }

    public void gb(int i) {
        if (i == 100) {
            this.LQ.setVisibility(8);
        } else {
            this.LQ.setVisibility(0);
            this.LQ.setProgress(i);
        }
    }

    public void gb() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.jK.getLayoutParams();
            if (this.Rct) {
                return;
            }
            int i = marginLayoutParams.topMargin;
            int i2 = this.Is;
            if (i == (-i2)) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-i2, 0);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.fw.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        fw.this.jK.setLayoutParams(marginLayoutParams);
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.fw.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        fw.this.Rct = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        fw.this.Rct = true;
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable unused) {
        }
    }
}
