package com.luck.picture.lib.magical;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class MagicalView extends FrameLayout {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final p026I1L.lLi1LL f27645I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int f7966I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f7967IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f7968ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final View f7969I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f7970L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f27646L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f7971LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f27647LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f7972LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final FrameLayout f7973LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f27648i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f27649iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f7974iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f27650iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final boolean f7975iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final i1IlIiLI.ILil f7976iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f7977ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public float f7978ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public i1IlIiLI.I1I f27651lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f7979lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f7980li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f7981i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final long f7982;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) MagicalView.this.f7973LlLiLL.getParent(), new TransitionSet().setDuration(250L).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()));
            MagicalView.this.I11L(true);
            MagicalView.this.f7973LlLiLL.setTranslationX(0.0f);
            MagicalView.this.f7973LlLiLL.setTranslationY(0.0f);
            MagicalView.this.f7976iiIIi11.m9986IL(MagicalView.this.f7979lliiI1);
            MagicalView.this.f7976iiIIi11.IL1Iii(MagicalView.this.f7967IIiI);
            MagicalView.this.f7976iiIIi11.I1I(MagicalView.this.f7972LlIl);
            MagicalView.this.f7976iiIIi11.ILil(MagicalView.this.f7970L11);
            MagicalView.this.m7285l(true);
        }
    }

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MagicalView.this.m7281l1IIi1(fFloatValue, r0.f7972LlIl, MagicalView.this.f7968ILLIi, MagicalView.this.f7970L11, MagicalView.this.f27648i1, MagicalView.this.f7979lliiI1, MagicalView.this.f7980li11, MagicalView.this.f7967IIiI, MagicalView.this.f27650iIilII1);
        }
    }

    public class ILil extends AnimatorListenerAdapter {
        public ILil() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MagicalView.this.m7287LLlI1();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.magical.MagicalView$I丨L, reason: invalid class name */
    public class IL extends AnimatorListenerAdapter {
        public IL() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MagicalView.this.f27651lL != null) {
                MagicalView.this.f27651lL.I1I();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.magical.MagicalView$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f7987ill;

        public iILLL1(boolean z) {
            this.f7987ill = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MagicalView.this.f27649iI = false;
            if (!this.f7987ill || MagicalView.this.f27651lL == null) {
                return;
            }
            MagicalView.this.f27651lL.I1I();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.magical.MagicalView$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements ValueAnimator.AnimatorUpdateListener {
        public lLi1LL() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MagicalView.this.f27649iI = true;
            MagicalView.this.f7978ill = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MagicalView.this.f7969I.setAlpha(MagicalView.this.f7978ill);
            if (MagicalView.this.f27651lL != null) {
                MagicalView.this.f27651lL.mo7090IL(MagicalView.this.f7978ill);
            }
        }
    }

    public MagicalView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m7278L111() {
        this.f7973LlLiLL.getLocationOnScreen(new int[2]);
        this.f27648i1 = 0;
        int i = this.f27647LLL;
        int i2 = this.f7974iI1iI;
        float f = i / i2;
        int i3 = this.f7977ili11;
        int i4 = this.f7971LIl;
        if (f < i3 / i4) {
            this.f7980li11 = i;
            int i5 = (int) (i * (i4 / i3));
            this.f27650iIilII1 = i5;
            this.f7968ILLIi = (i2 - i5) / 2;
        } else {
            this.f27650iIilII1 = i2;
            int i6 = (int) (i2 * (i3 / i4));
            this.f7980li11 = i6;
            this.f7968ILLIi = 0;
            this.f27648i1 = (i - i6) / 2;
        }
        this.f7976iiIIi11.m9986IL(this.f7979lliiI1);
        this.f7976iiIIi11.IL1Iii(this.f7967IIiI);
        this.f7976iiIIi11.ILil(this.f7970L11);
        this.f7976iiIIi11.I1I(this.f7972LlIl);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m7281l1IIi1(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        m7279L1l(false, f, f2, f3, f4, f5, f6, f7, f8, f9);
    }

    public final void llI(float f, float f2, float f3, float f4) {
        m7279L1l(true, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, f3, 0.0f, f4);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m7287LLlI1() {
        this.f27649iI = false;
        m72881();
        i1IlIiLI.I1I i1i = this.f27651lL;
        if (i1i != null) {
            i1i.ILil(this, false);
        }
    }

    public MagicalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void I11L(boolean z) {
        if (z) {
            this.f27651lL.IL1Iii(true);
        }
    }

    public final void I11li1() {
        this.f7973LlLiLL.post(new I1I());
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m7277IIi(int i, int i2, boolean z) {
        this.f7977ili11 = i;
        this.f7971LIl = i2;
        this.f7970L11 = 0;
        this.f7972LlIl = 0;
        this.f7979lliiI1 = 0;
        this.f7967IIiI = 0;
        setVisibility(0);
        m7278L111();
        llI(this.f7968ILLIi, this.f27648i1, this.f7980li11, this.f27650iIilII1);
        if (z) {
            this.f7978ill = 1.0f;
            this.f7969I.setAlpha(1.0f);
        } else {
            this.f7978ill = 0.0f;
            this.f7969I.setAlpha(0.0f);
            this.f7973LlLiLL.setAlpha(0.0f);
            this.f7973LlLiLL.animate().alpha(1.0f).setDuration(250L).start();
            this.f7969I.animate().alpha(1.0f).setDuration(250L).start();
        }
        m7287LLlI1();
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m7279L1l(boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        if (z) {
            this.f7976iiIIi11.m9986IL(f7);
            this.f7976iiIIi11.IL1Iii(f9);
            this.f7976iiIIi11.ILil((int) f5);
            this.f7976iiIIi11.I1I((int) f3);
            return;
        }
        float f10 = (f5 - f4) * f;
        float f11 = (f7 - f6) * f;
        float f12 = (f9 - f8) * f;
        this.f7976iiIIi11.m9986IL(f6 + f11);
        this.f7976iiIIi11.IL1Iii(f8 + f12);
        this.f7976iiIIi11.ILil((int) (f4 + f10));
        this.f7976iiIIi11.I1I((int) (f2 + (f * (f3 - f2))));
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m7280LlLLL(int i, int i2, boolean z) {
        int i3;
        int i4;
        if (this.f7975iILilI || (i3 = this.f27647LLL) > (i4 = this.f7974iI1iI)) {
            return;
        }
        if (((int) (i3 / (i / i2))) > i4) {
            this.f7974iI1iI = this.f7966I1L11L;
            if (z) {
                this.f7976iiIIi11.m9986IL(i3);
                this.f7976iiIIi11.IL1Iii(this.f7974iI1iI);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.widget.FrameLayout r0 = r5.f7973LlLiLL
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 == 0) goto Le
            androidx.viewpager2.widget.ViewPager2 r0 = (androidx.viewpager2.widget.ViewPager2) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            int r1 = r6.getAction()
            r2 = 1
            if (r1 == 0) goto L53
            if (r1 == r2) goto L4d
            r3 = 2
            if (r1 == r3) goto L1f
            r3 = 3
            if (r1 == r3) goto L4d
            goto L66
        L1f:
            float r1 = r6.getX()
            int r1 = (int) r1
            float r3 = r6.getY()
            int r3 = (int) r3
            int r4 = r5.f7981i11i
            int r1 = r1 - r4
            int r1 = java.lang.Math.abs(r1)
            int r4 = r5.f27646L1iI1
            int r4 = r3 - r4
            int r4 = java.lang.Math.abs(r4)
            if (r1 <= r4) goto L40
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
            goto L66
        L40:
            if (r0 == 0) goto L66
            int r1 = r5.f27646L1iI1
            int r1 = r1 - r3
            boolean r1 = r5.canScrollVertically(r1)
            r0.setUserInputEnabled(r1)
            goto L66
        L4d:
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
            goto L66
        L53:
            float r1 = r6.getX()
            int r1 = (int) r1
            r5.f7981i11i = r1
            float r1 = r6.getY()
            int r1 = (int) r1
            r5.f27646L1iI1 = r1
            if (r0 == 0) goto L66
            r0.setUserInputEnabled(r2)
        L66:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.magical.MagicalView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void iIlLiL() {
        if (this.f27649iI) {
            return;
        }
        if (this.f7979lliiI1 == 0 || this.f7967IIiI == 0) {
            m7284lL();
            return;
        }
        i1IlIiLI.I1I i1i = this.f27651lL;
        if (i1i != null) {
            i1i.Ilil();
        }
        I11L(false);
        I11li1();
    }

    public final void llliI(boolean z) {
        if (z) {
            this.f7978ill = 1.0f;
            this.f7969I.setAlpha(1.0f);
            llI(this.f7968ILLIi, this.f27648i1, this.f7980li11, this.f27650iIilII1);
            m7287LLlI1();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new IL1Iii());
        valueAnimatorOfFloat.addListener(new ILil());
        this.f27645I1.getClass();
        valueAnimatorOfFloat.setDuration(250L).start();
        m7285l(false);
    }

    public void setBackgroundAlpha(float f) {
        this.f7978ill = f;
        this.f7969I.setAlpha(f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f7969I.setBackgroundColor(i);
    }

    public void setMagicalContent(View view) {
        this.f7973LlLiLL.addView(view);
    }

    public void setOnMojitoViewCallback(i1IlIiLI.I1I i1i) {
        this.f27651lL = i1i;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m7283iILLl(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
            this.f7978ill = 1.0f;
        } else {
            f = 0.0f;
        }
        this.f7978ill = f;
        this.f7969I.setAlpha(f);
        setVisibility(0);
        m7278L111();
        llliI(z);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m7284lL() {
        this.f7973LlLiLL.animate().alpha(0.0f).setDuration(250L).setListener(new IL()).start();
        this.f7969I.animate().alpha(0.0f).setDuration(250L).start();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m7285l(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f7978ill, z ? 0.0f : 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new lLi1LL());
        valueAnimatorOfFloat.addListener(new iILLL1(z));
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m7286(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f7977ili11 = i5;
        this.f7971LIl = i6;
        this.f7970L11 = i;
        this.f7972LlIl = i2;
        this.f7979lliiI1 = i3;
        this.f7967IIiI = i4;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m72881() {
        int i = this.f7974iI1iI;
        this.f27650iIilII1 = i;
        this.f7980li11 = this.f27647LLL;
        this.f7968ILLIi = 0;
        this.f7976iiIIi11.IL1Iii(i);
        this.f7976iiIIi11.m9986IL(this.f27647LLL);
        this.f7976iiIIi11.I1I(0);
        this.f7976iiIIi11.ILil(0);
    }

    public MagicalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7978ill = 0.0f;
        this.f7982 = 250L;
        this.f27649iI = false;
        p026I1L.lLi1LL lli1llM1103IL = p026I1L.iILLL1.I1I().m1103IL();
        this.f27645I1 = lli1llM1103IL;
        this.f7975iILilI = lli1llM1103IL.f651IIi;
        this.f7966I1L11L = LIIiL.lLi1LL.m1932IL(getContext());
        getScreenSize();
        View view = new View(context);
        this.f7969I = view;
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setAlpha(this.f7978ill);
        addView(view);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f7973LlLiLL = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.f7976iiIIi11 = new i1IlIiLI.ILil(frameLayout);
    }

    private void getScreenSize() {
        this.f27647LLL = LIIiL.lLi1LL.Ilil(getContext());
        if (this.f7975iILilI) {
            this.f7974iI1iI = LIIiL.lLi1LL.m1932IL(getContext());
        } else {
            this.f7974iI1iI = LIIiL.lLi1LL.m1935iILLL1(getContext());
        }
    }

    public void LL1IL(int i, int i2, boolean z) {
        getScreenSize();
        m7277IIi(i, i2, z);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m7282lIII() {
        getScreenSize();
        m7283iILLl(true);
    }
}
