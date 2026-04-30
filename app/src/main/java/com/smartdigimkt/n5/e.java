package com.smartdigimkt.n5;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e extends com.smartdigimkt.n5.a {
    private float e;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            View view = e.this.a;
            if (view != null && view.getVisibility() == 0) {
                e.this.a.setScaleX(fFloatValue);
                e.this.a.setScaleY(fFloatValue);
            }
        }
    }

    @Override // com.smartdigimkt.n5.a
    public ValueAnimator a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, this.e);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new a());
        return valueAnimatorOfFloat;
    }

    public e(View view) {
        super(view);
        this.e = 0.95f;
    }

    public void a(float f) {
        this.e = f;
    }
}
