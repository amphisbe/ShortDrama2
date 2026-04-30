package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vA;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class gq implements vA {
    public View ax;
    com.bytedance.sdk.component.adexpress.dynamic.gq.gb pFY;
    private Set<ScheduledFuture<?>> gq = new HashSet();
    public List<ObjectAnimator> gb = gb();

    public class gb implements Runnable {
        ObjectAnimator gb;
        ScheduledFuture<?> pFY;

        public gb(ObjectAnimator objectAnimator) {
            this.gb = objectAnimator;
        }

        public void gb(ScheduledFuture<?> scheduledFuture) {
            this.pFY = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null) {
                com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().ax().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq.gb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gb.this.gb.resume();
                    }
                });
                if (this.pFY != null) {
                    gq.this.gq.remove(this.pFY);
                }
            }
        }
    }

    public abstract List<ObjectAnimator> gb();

    public void ax() {
        List<ObjectAnimator> list = this.gb;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.pFY.ZMn() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        gb gbVar = gq.this.new gb(objectAnimator);
                        ScheduledFuture<?> scheduledFutureGb = com.bytedance.sdk.component.adexpress.gq.gq.gb(gbVar, (long) (gq.this.pFY.ZMn() * 1000.0d), TimeUnit.MILLISECONDS);
                        gbVar.gb(scheduledFutureGb);
                        gq.this.gq.add(scheduledFutureGb);
                    }
                });
            }
        }
    }

    public ObjectAnimator gb(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.pFY.pn() * 1000.0d));
        if (this.pFY.kf() > 0) {
            objectAnimator.setRepeatCount(this.pFY.kf() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.pFY.YM())) {
            if ("alternate".equals(this.pFY.YM()) || "alternate-reverse".equals(this.pFY.YM())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.pFY.Db())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.pFY.YM())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.pFY.YM())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    gq.this.ax.setVisibility(0);
                    if (gq.this.ax.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk) {
                        ((View) gq.this.ax.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vA
    public void pFY() {
        List<ObjectAnimator> list = this.gb;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.gq.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    public gq(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        this.ax = view;
        this.pFY = gbVar;
    }
}
