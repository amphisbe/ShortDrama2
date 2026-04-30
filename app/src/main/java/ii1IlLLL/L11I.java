package ii1IlLLL;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* JADX INFO: renamed from: ii1IlLLL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L11I extends I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public float f15518IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f15519L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f15520iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f15521lLi1LL;

    /* JADX INFO: renamed from: ii1IlLLL.L丨1丨1丨I$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30177IL1Iii;

        static {
            int[] iArr = new int[PopupAnimation.values().length];
            f30177IL1Iii = iArr;
            try {
                iArr[PopupAnimation.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30177IL1Iii[PopupAnimation.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30177IL1Iii[PopupAnimation.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30177IL1Iii[PopupAnimation.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    private void m10304lLi1LL() {
        int i = IL1Iii.f30177IL1Iii[this.f30174Ilil.ordinal()];
        if (i == 1) {
            this.f30171I1I.setTranslationX((-r0.getRight()) + this.f30171I1I.getTranslationX());
            return;
        }
        if (i == 2) {
            this.f30171I1I.setTranslationY((-r0.getBottom()) + this.f30171I1I.getTranslationY());
        } else if (i == 3) {
            this.f30171I1I.setTranslationX((((View) r0.getParent()).getMeasuredWidth() - this.f30171I1I.getLeft()) + this.f30171I1I.getTranslationX());
        } else {
            if (i != 4) {
                return;
            }
            this.f30171I1I.setTranslationY((((View) r0.getParent()).getMeasuredHeight() - this.f30171I1I.getTop()) + this.f30171I1I.getTranslationY());
        }
    }

    @Override // ii1IlLLL.I1I
    public void I1I() {
        if (this.f30173ILil) {
            return;
        }
        this.f15518IiL = this.f30171I1I.getTranslationX();
        this.f15519L11I = this.f30171I1I.getTranslationY();
        m10304lLi1LL();
        this.f15521lLi1LL = this.f30171I1I.getTranslationX();
        this.f15520iILLL1 = this.f30171I1I.getTranslationY();
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        if (this.f30172IL1Iii) {
            return;
        }
        int i = IL1Iii.f30177IL1Iii[this.f30174Ilil.ordinal()];
        if (i == 1) {
            this.f15521lLi1LL = -this.f30171I1I.getRight();
            viewPropertyAnimatorTranslationX = this.f30171I1I.animate().translationX(this.f15521lLi1LL);
        } else if (i == 2) {
            this.f15520iILLL1 = -this.f30171I1I.getBottom();
            viewPropertyAnimatorTranslationX = this.f30171I1I.animate().translationY(this.f15520iILLL1);
        } else if (i == 3) {
            this.f15521lLi1LL = ((View) this.f30171I1I.getParent()).getMeasuredWidth() - this.f30171I1I.getLeft();
            viewPropertyAnimatorTranslationX = this.f30171I1I.animate().translationX(this.f15521lLi1LL);
        } else if (i != 4) {
            viewPropertyAnimatorTranslationX = null;
        } else {
            this.f15520iILLL1 = ((View) this.f30171I1I.getParent()).getMeasuredHeight() - this.f30171I1I.getTop();
            viewPropertyAnimatorTranslationX = this.f30171I1I.animate().translationY(this.f15520iILLL1);
        }
        if (viewPropertyAnimatorTranslationX != null) {
            Ilil(viewPropertyAnimatorTranslationX.setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) (((double) this.f15504IL) * 0.8d)).withLayer()).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // ii1IlLLL.I1I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ILil() {
        /*
            r3 = this;
            int[] r0 = ii1IlLLL.L11I.IL1Iii.f30177IL1Iii
            com.lxj.xpopup.enums.PopupAnimation r1 = r3.f30174Ilil
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L25
            r1 = 2
            if (r0 == r1) goto L18
            r1 = 3
            if (r0 == r1) goto L25
            r1 = 4
            if (r0 == r1) goto L18
            r0 = 0
            goto L31
        L18:
            android.view.View r0 = r3.f30171I1I
            android.view.ViewPropertyAnimator r0 = r0.animate()
            float r1 = r3.f15519L11I
            android.view.ViewPropertyAnimator r0 = r0.translationY(r1)
            goto L31
        L25:
            android.view.View r0 = r3.f30171I1I
            android.view.ViewPropertyAnimator r0 = r0.animate()
            float r1 = r3.f15518IiL
            android.view.ViewPropertyAnimator r0 = r0.translationX(r1)
        L31:
            if (r0 == 0) goto L4a
            androidx.interpolator.view.animation.FastOutSlowInInterpolator r1 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator
            r1.<init>()
            android.view.ViewPropertyAnimator r0 = r0.setInterpolator(r1)
            int r1 = r3.f15504IL
            long r1 = (long) r1
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r1)
            android.view.ViewPropertyAnimator r0 = r0.withLayer()
            r0.start()
        L4a:
            android.view.View r0 = r3.f30171I1I
            r0.getTranslationY()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ii1IlLLL.L11I.ILil():void");
    }

    public L11I(View view, int i, PopupAnimation popupAnimation) {
        super(view, i, popupAnimation);
    }
}
