package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LQ extends gq {
    private float cHk;
    private gb gq;
    private float jK;

    public class gb {
        private View pFY;

        public gb(View view) {
            this.pFY = view;
        }

        public void gb(int i) {
            if (!ViewHierarchyConstants.DIMENSION_TOP_KEY.equals(LQ.this.pFY.gb())) {
                ViewGroup.LayoutParams layoutParams = this.pFY.getLayoutParams();
                layoutParams.height = i;
                this.pFY.setLayoutParams(layoutParams);
                this.pFY.requestLayout();
                return;
            }
            if (LQ.this.ax instanceof ViewGroup) {
                for (int i2 = 0; i2 < ((ViewGroup) LQ.this.ax).getChildCount(); i2++) {
                    ((ViewGroup) LQ.this.ax).getChildAt(i2).setTranslationY(i - LQ.this.jK);
                }
            }
            LQ lq = LQ.this;
            lq.ax.setTranslationY(lq.jK - i);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.gb.gq
    public List<ObjectAnimator> gb() {
        int i;
        String str;
        View view = this.ax;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK)) {
            this.ax = (View) this.ax.getParent();
        }
        this.ax.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.ax, "alpha", 0.0f, 1.0f).setDuration((int) (this.pFY.LQ() * 1000.0d));
        this.gq = new gb(this.ax);
        final int i2 = this.ax.getLayoutParams().height;
        this.jK = i2;
        this.cHk = this.ax.getLayoutParams().width;
        if ("left".equals(this.pFY.gb()) || "right".equals(this.pFY.gb())) {
            i = (int) this.cHk;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.gq, str, 0, i).setDuration((int) (this.pFY.LQ() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb(duration));
        arrayList.add(gb(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.gb.LQ.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LQ.this.gq.gb(i2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }
        });
        return arrayList;
    }

    public LQ(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        super(view, gbVar);
    }
}
