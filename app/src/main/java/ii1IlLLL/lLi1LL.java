package ii1IlLLL;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* JADX INFO: renamed from: ii1IlLLL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class lLi1LL extends ii1IlLLL.I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f15528IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f15529L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15530iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IntEvaluator f15531lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f15532il;

    /* JADX INFO: renamed from: ii1IlLLL.l丨Li1LL$I1I */
    public class I1I implements ValueAnimator.AnimatorUpdateListener {
        public I1I() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float f = 1.0f - animatedFraction;
            lLi1LL.this.f30171I1I.setAlpha(f);
            lLi1LL lli1ll = lLi1LL.this;
            lli1ll.f30171I1I.scrollTo(lli1ll.f15531lLi1LL.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(lLi1LL.this.f15530iILLL1)).intValue(), lLi1LL.this.f15531lLi1LL.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(lLi1LL.this.f15528IiL)).intValue());
            lLi1LL.this.m10312Ll1(f);
        }
    }

    /* JADX INFO: renamed from: ii1IlLLL.l丨Li1LL$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lLi1LL.this.ILL();
            lLi1LL lli1ll = lLi1LL.this;
            lli1ll.f30171I1I.scrollTo(lli1ll.f15530iILLL1, lLi1LL.this.f15528IiL);
        }
    }

    /* JADX INFO: renamed from: ii1IlLLL.l丨Li1LL$ILil */
    public class ILil implements Runnable {

        /* JADX INFO: renamed from: ii1IlLLL.l丨Li1LL$ILil$IL1Iii */
        public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
            public IL1Iii() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                lLi1LL.this.f30171I1I.setAlpha(animatedFraction);
                lLi1LL lli1ll = lLi1LL.this;
                lli1ll.f30171I1I.scrollTo(lli1ll.f15531lLi1LL.evaluate(animatedFraction, Integer.valueOf(lLi1LL.this.f15530iILLL1), (Integer) 0).intValue(), lLi1LL.this.f15531lLi1LL.evaluate(animatedFraction, Integer.valueOf(lLi1LL.this.f15528IiL), (Integer) 0).intValue());
                lLi1LL.this.m10312Ll1(animatedFraction);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new IL1Iii());
            valueAnimatorOfFloat.setDuration(lLi1LL.this.f15504IL).setInterpolator(new FastOutSlowInInterpolator());
            valueAnimatorOfFloat.start();
        }

        public ILil() {
        }
    }

    /* JADX INFO: renamed from: ii1IlLLL.l丨Li1LL$I丨L, reason: invalid class name */
    public static /* synthetic */ class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30178IL1Iii;

        static {
            int[] iArr = new int[PopupAnimation.values().length];
            f30178IL1Iii = iArr;
            try {
                iArr[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30178IL1Iii[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ILL() {
        switch (IL.f30178IL1Iii[this.f30174Ilil.ordinal()]) {
            case 1:
                this.f30171I1I.setPivotX(0.0f);
                this.f30171I1I.setPivotY(r0.getMeasuredHeight() / 2);
                this.f15530iILLL1 = this.f30171I1I.getMeasuredWidth();
                this.f15528IiL = 0;
                this.f30171I1I.setScaleX(this.f15532il);
                break;
            case 2:
                this.f30171I1I.setPivotX(0.0f);
                this.f30171I1I.setPivotY(0.0f);
                this.f15530iILLL1 = this.f30171I1I.getMeasuredWidth();
                this.f15528IiL = this.f30171I1I.getMeasuredHeight();
                this.f30171I1I.setScaleX(this.f15532il);
                this.f30171I1I.setScaleY(this.f15532il);
                break;
            case 3:
                this.f30171I1I.setPivotX(r0.getMeasuredWidth() / 2);
                this.f30171I1I.setPivotY(0.0f);
                this.f15528IiL = this.f30171I1I.getMeasuredHeight();
                this.f30171I1I.setScaleY(this.f15532il);
                break;
            case 4:
                this.f30171I1I.setPivotX(r0.getMeasuredWidth());
                this.f30171I1I.setPivotY(0.0f);
                this.f15530iILLL1 = -this.f30171I1I.getMeasuredWidth();
                this.f15528IiL = this.f30171I1I.getMeasuredHeight();
                this.f30171I1I.setScaleX(this.f15532il);
                this.f30171I1I.setScaleY(this.f15532il);
                break;
            case 5:
                this.f30171I1I.setPivotX(r0.getMeasuredWidth());
                this.f30171I1I.setPivotY(r0.getMeasuredHeight() / 2);
                this.f15530iILLL1 = -this.f30171I1I.getMeasuredWidth();
                this.f30171I1I.setScaleX(this.f15532il);
                break;
            case 6:
                this.f30171I1I.setPivotX(r0.getMeasuredWidth());
                this.f30171I1I.setPivotY(r0.getMeasuredHeight());
                this.f15530iILLL1 = -this.f30171I1I.getMeasuredWidth();
                this.f15528IiL = -this.f30171I1I.getMeasuredHeight();
                this.f30171I1I.setScaleX(this.f15532il);
                this.f30171I1I.setScaleY(this.f15532il);
                break;
            case 7:
                this.f30171I1I.setPivotX(r0.getMeasuredWidth() / 2);
                this.f30171I1I.setPivotY(r0.getMeasuredHeight());
                this.f15528IiL = -this.f30171I1I.getMeasuredHeight();
                this.f30171I1I.setScaleY(this.f15532il);
                break;
            case 8:
                this.f30171I1I.setPivotX(0.0f);
                this.f30171I1I.setPivotY(r0.getMeasuredHeight());
                this.f15530iILLL1 = this.f30171I1I.getMeasuredWidth();
                this.f15528IiL = -this.f30171I1I.getMeasuredHeight();
                this.f30171I1I.setScaleX(this.f15532il);
                this.f30171I1I.setScaleY(this.f15532il);
                break;
        }
    }

    @Override // ii1IlLLL.I1I
    public void I1I() {
        this.f30171I1I.setAlpha(this.f15529L11I);
        this.f30171I1I.post(new IL1Iii());
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
        if (this.f30172IL1Iii) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        m10300IL(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new I1I());
        valueAnimatorOfFloat.setDuration(this.f15504IL).setInterpolator(new FastOutSlowInInterpolator());
        valueAnimatorOfFloat.start();
    }

    @Override // ii1IlLLL.I1I
    public void ILil() {
        this.f30171I1I.post(new ILil());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m10312Ll1(float f) {
        switch (IL.f30178IL1Iii[this.f30174Ilil.ordinal()]) {
            case 1:
            case 5:
                this.f30171I1I.setScaleX(f);
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                this.f30171I1I.setScaleX(f);
                this.f30171I1I.setScaleY(f);
                break;
            case 3:
            case 7:
                this.f30171I1I.setScaleY(f);
                break;
        }
    }

    public lLi1LL(View view, int i, PopupAnimation popupAnimation) {
        super(view, i, popupAnimation);
        this.f15531lLi1LL = new IntEvaluator();
        this.f15529L11I = 0.0f;
        this.f15532il = 0.0f;
    }
}
