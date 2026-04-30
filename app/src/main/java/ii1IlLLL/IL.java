package ii1IlLLL;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* JADX INFO: renamed from: ii1IlLLL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL extends ii1IlLLL.I1I {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f15511lLi1LL;

    /* JADX INFO: renamed from: ii1IlLLL.I丨L$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL.this.m10302iILLL1();
        }
    }

    /* JADX INFO: renamed from: ii1IlLLL.I丨L$ILil */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL.this.f30171I1I.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(IL.this.f15504IL).setInterpolator(new OvershootInterpolator(1.0f)).start();
        }
    }

    /* JADX INFO: renamed from: ii1IlLLL.I丨L$I1I */
    public static /* synthetic */ class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30175IL1Iii;

        static {
            int[] iArr = new int[PopupAnimation.values().length];
            f30175IL1Iii = iArr;
            try {
                iArr[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30175IL1Iii[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30175IL1Iii[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30175IL1Iii[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30175IL1Iii[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // ii1IlLLL.I1I
    public void I1I() {
        this.f30171I1I.setScaleX(this.f15511lLi1LL);
        this.f30171I1I.setScaleY(this.f15511lLi1LL);
        this.f30171I1I.setAlpha(0.0f);
        this.f30171I1I.post(new IL1Iii());
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
        if (this.f30172IL1Iii) {
            return;
        }
        Ilil(this.f30171I1I.animate().scaleX(this.f15511lLi1LL).scaleY(this.f15511lLi1LL).alpha(0.0f).setDuration(this.f15504IL).setInterpolator(new FastOutSlowInInterpolator())).start();
    }

    @Override // ii1IlLLL.I1I
    public void ILil() {
        this.f30171I1I.post(new ILil());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10302iILLL1() {
        int i = I1I.f30175IL1Iii[this.f30174Ilil.ordinal()];
        if (i == 1) {
            this.f30171I1I.setPivotX(r0.getMeasuredWidth() / 2.0f);
            this.f30171I1I.setPivotY(r0.getMeasuredHeight() / 2.0f);
            return;
        }
        if (i == 2) {
            this.f30171I1I.setPivotX(0.0f);
            this.f30171I1I.setPivotY(0.0f);
            return;
        }
        if (i == 3) {
            this.f30171I1I.setPivotX(r0.getMeasuredWidth());
            this.f30171I1I.setPivotY(0.0f);
        } else if (i == 4) {
            this.f30171I1I.setPivotX(0.0f);
            this.f30171I1I.setPivotY(r0.getMeasuredHeight());
        } else {
            if (i != 5) {
                return;
            }
            this.f30171I1I.setPivotX(r0.getMeasuredWidth());
            this.f30171I1I.setPivotY(r0.getMeasuredHeight());
        }
    }

    public IL(View view, int i, PopupAnimation popupAnimation) {
        super(view, i, popupAnimation);
        this.f15511lLi1LL = 0.95f;
    }
}
