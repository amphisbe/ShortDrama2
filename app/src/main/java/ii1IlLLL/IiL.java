package ii1IlLLL;

import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* JADX INFO: renamed from: ii1IlLLL.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL extends I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public float f15514IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f15515L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f15516iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f15517lLi1LL;

    /* JADX INFO: renamed from: ii1IlLLL.I丨iL$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30176IL1Iii;

        static {
            int[] iArr = new int[PopupAnimation.values().length];
            f30176IL1Iii = iArr;
            try {
                iArr[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30176IL1Iii[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30176IL1Iii[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30176IL1Iii[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // ii1IlLLL.I1I
    public void I1I() {
        this.f15514IiL = this.f30171I1I.getTranslationX();
        this.f15515L11I = this.f30171I1I.getTranslationY();
        this.f30171I1I.setAlpha(0.0f);
        m10303lLi1LL();
        this.f15517lLi1LL = this.f30171I1I.getTranslationX();
        this.f15516iILLL1 = this.f30171I1I.getTranslationY();
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
        if (this.f30172IL1Iii) {
            return;
        }
        Ilil(this.f30171I1I.animate().translationX(this.f15517lLi1LL).translationY(this.f15516iILLL1).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(this.f15504IL).withLayer()).start();
    }

    @Override // ii1IlLLL.I1I
    public void ILil() {
        this.f30171I1I.animate().translationX(this.f15514IiL).translationY(this.f15515L11I).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(this.f15504IL).withLayer().start();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10303lLi1LL() {
        int i = IL1Iii.f30176IL1Iii[this.f30174Ilil.ordinal()];
        if (i == 1) {
            this.f30171I1I.setTranslationX(-r0.getMeasuredWidth());
            return;
        }
        if (i == 2) {
            this.f30171I1I.setTranslationY(-r0.getMeasuredHeight());
        } else if (i == 3) {
            this.f30171I1I.setTranslationX(r0.getMeasuredWidth());
        } else {
            if (i != 4) {
                return;
            }
            this.f30171I1I.setTranslationY(r0.getMeasuredHeight());
        }
    }

    public IiL(View view, int i, PopupAnimation popupAnimation) {
        super(view, i, popupAnimation);
    }
}
