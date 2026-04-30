package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.core.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LQ {
    private String Czi;
    private AnimatorSet ax = new AnimatorSet();
    private int cHk;
    Paint gb;
    private View gq;
    private int jK;
    private gb pFY;

    public void gb() {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        List<gb.C0197gb> listAx = this.pFY.ax();
        if (listAx == null || listAx.size() <= 0) {
            return;
        }
        for (gb.C0197gb c0197gb : listAx) {
            if (c0197gb != null) {
                objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0197gb.gb());
                if (TextUtils.equals(c0197gb.jK(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0197gb.jK(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0197gb.jK());
                }
                objectAnimator.setStartDelay(c0197gb.gq());
                objectAnimator.setTarget(this.gq);
                if (TextUtils.equals(c0197gb.jK(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) c0197gb.cHk(), (int) c0197gb.Czi());
                    c0197gb.cHk();
                    c0197gb.Czi();
                } else {
                    objectAnimator.setFloatValues(c0197gb.cHk(), c0197gb.Czi());
                }
                int iPFY = (int) this.pFY.pFY();
                if (iPFY != 0) {
                    objectAnimator.setRepeatCount(iPFY);
                } else {
                    objectAnimator.setRepeatCount((int) c0197gb.pFY());
                }
                if (TextUtils.equals(c0197gb.jK(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strCHk = this.pFY.cHk();
                if (TextUtils.isEmpty(strCHk)) {
                    strCHk = c0197gb.ax();
                }
                if (TextUtils.equals(strCHk, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0197gb.Ofk() != null && c0197gb.Ofk().length > 0) {
                    objectAnimator.setFloatValues(c0197gb.Ofk());
                }
                if (TextUtils.equals(c0197gb.jK(), "rotationX")) {
                    this.gq.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.LQ.1
                        @Override // java.lang.Runnable
                        public void run() {
                            LQ.this.gq.setPivotX(LQ.this.gq.getWidth() / 2.0f);
                            LQ.this.gq.setPivotY(LQ.this.gq.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0197gb.jK(), "ripple")) {
                    this.Czi = c0197gb.LQ();
                }
                String strId = c0197gb.id();
                strId.getClass();
                switch (strId) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.pFY.gq() != 0) {
            this.ax.setDuration(this.pFY.gq());
        }
        this.ax.setStartDelay(this.pFY.jK());
        if (TextUtils.equals(this.pFY.gb(), "sequentially")) {
            this.ax.playSequentially(arrayList);
        } else {
            this.ax.playTogether(arrayList);
        }
        this.ax.start();
    }

    public void pFY() {
        AnimatorSet animatorSet = this.ax;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public LQ(View view, gb gbVar) {
        this.gq = view;
        this.pFY = gbVar;
        Paint paint = new Paint();
        this.gb = paint;
        paint.setAntiAlias(true);
    }

    public void gb(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.Czi)) {
                return;
            }
            this.gb.setColor(com.bytedance.adsdk.ugeno.Czi.gb.gb(this.Czi));
            this.gb.setAlpha(90);
            ((ViewGroup) this.gq.getParent()).setClipChildren(true);
            canvas.drawCircle(this.jK, this.cHk, Math.min(r0, r2) * 2 * iAnimation.getRipple(), this.gb);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void gb(int i, int i2) {
        this.jK = i / 2;
        this.cHk = i2 / 2;
    }
}
