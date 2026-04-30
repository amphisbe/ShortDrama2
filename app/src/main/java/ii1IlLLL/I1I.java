package ii1IlLLL;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.lxj.xpopup.enums.PopupAnimation;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public View f30171I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f30172IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f30173ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public PopupAnimation f30174Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f15504IL;

    public class IL1Iii extends AnimatorListenerAdapter {
        public IL1Iii() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            I1I.this.f30172IL1Iii = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            I1I.this.f30172IL1Iii = true;
        }
    }

    public class ILil extends AnimatorListenerAdapter {
        public ILil() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            I1I.this.f30172IL1Iii = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            I1I.this.f30172IL1Iii = true;
        }
    }

    public I1I(View view, int i) {
        this(view, i, null);
    }

    public abstract void I1I();

    public abstract void IL1Iii();

    public abstract void ILil();

    public I1I(View view, int i, PopupAnimation popupAnimation) {
        this.f30172IL1Iii = false;
        this.f30173ILil = false;
        this.f30171I1I = view;
        this.f15504IL = i;
        this.f30174Ilil = popupAnimation;
    }

    public ViewPropertyAnimator Ilil(ViewPropertyAnimator viewPropertyAnimator) {
        viewPropertyAnimator.setListener(new ILil());
        return viewPropertyAnimator;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ValueAnimator m10300IL(ValueAnimator valueAnimator) {
        valueAnimator.removeAllListeners();
        valueAnimator.addListener(new IL1Iii());
        return valueAnimator;
    }
}
