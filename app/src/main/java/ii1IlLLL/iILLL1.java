package ii1IlLLL;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* JADX INFO: renamed from: ii1IlLLL.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLL1 extends I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f15522IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f15523L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15524iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ArgbEvaluator f15525lLi1LL;

    /* JADX INFO: renamed from: ii1IlLLL.iI丨LLL1$IL1Iii */
    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            iILLL1.this.f30171I1I.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: renamed from: ii1IlLLL.iI丨LLL1$ILil */
    public class ILil implements ValueAnimator.AnimatorUpdateListener {
        public ILil() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            iILLL1.this.f30171I1I.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    @Override // ii1IlLLL.I1I
    public void I1I() {
        this.f30171I1I.setBackgroundColor(this.f15524iILLL1);
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
        if (this.f30172IL1Iii) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f15525lLi1LL, Integer.valueOf(this.f15523L11I), Integer.valueOf(this.f15524iILLL1));
        valueAnimatorOfObject.addUpdateListener(new ILil());
        m10300IL(valueAnimatorOfObject);
        valueAnimatorOfObject.setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfObject.setDuration(this.f15522IiL ? 0L : this.f15504IL).start();
    }

    @Override // ii1IlLLL.I1I
    public void ILil() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f15525lLi1LL, Integer.valueOf(this.f15524iILLL1), Integer.valueOf(this.f15523L11I));
        valueAnimatorOfObject.addUpdateListener(new IL1Iii());
        valueAnimatorOfObject.setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfObject.setDuration(this.f15522IiL ? 0L : this.f15504IL).start();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m10305iILLL1(float f) {
        return ((Integer) this.f15525lLi1LL.evaluate(f, Integer.valueOf(this.f15524iILLL1), Integer.valueOf(this.f15523L11I))).intValue();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10306lLi1LL(float f) {
        this.f30171I1I.setBackgroundColor(m10305iILLL1(f));
    }

    public iILLL1(View view, int i, int i2) {
        super(view, i);
        this.f15525lLi1LL = new ArgbEvaluator();
        this.f15524iILLL1 = 0;
        this.f15522IiL = false;
        this.f15523L11I = i2;
    }
}
