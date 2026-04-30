package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class kf {
    private AnimatorSet Czi;
    private final Context ax;
    private com.bytedance.sdk.openadsdk.core.widget.Czi cHk;
    com.bytedance.sdk.openadsdk.core.widget.Ofk gb;
    private final int gq;
    private final gb jK;
    private final bwT pFY;

    public void pFY() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 80);
        valueAnimatorOfInt.setDuration(2000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.kf.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.Ofk ofk = kf.this.gb;
                if (ofk != null) {
                    ofk.setProgress(iIntValue);
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(81, 99);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.kf.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.Ofk ofk = kf.this.gb;
                if (ofk != null) {
                    ofk.setProgress(iIntValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.Czi = animatorSet;
        animatorSet.play(valueAnimatorOfInt).before(valueAnimatorOfInt2);
        this.Czi.start();
    }

    public void ax() {
        AnimatorSet animatorSet = this.Czi;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void gb() {
        try {
            if (ixo.ax(this.pFY)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.Czi czi = new com.bytedance.sdk.openadsdk.core.widget.Czi(this.ax);
            this.cHk = czi;
            this.gb = czi.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.jK.Ofk downloadButton = this.cHk.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.jK.ixo.jK());
            }
            this.cHk.gb(this.pFY, this.gq);
        } catch (Throwable unused) {
        }
    }

    public View gq() {
        return this.cHk;
    }

    public kf(gb gbVar) {
        this.ax = gbVar.HzY;
        this.pFY = gbVar.pFY;
        this.gq = gbVar.xQf;
        this.jK = gbVar;
    }
}
