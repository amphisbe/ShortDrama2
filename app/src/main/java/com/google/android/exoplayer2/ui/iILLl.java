package com.google.android.exoplayer2.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class iILLl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ViewGroup f26286I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final StyledPlayerControlView f26287IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final View f26288ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final View f26289ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final AnimatorSet f6107ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final ViewGroup f26290Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ViewGroup f6108IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ViewGroup f6109IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final AnimatorSet f26292Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final AnimatorSet f26293LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final AnimatorSet f6110Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ViewGroup f6111L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f6112LlLLL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ViewGroup f6113iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final AnimatorSet f6114lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean f6115lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final ValueAnimator f6116lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final ValueAnimator f6117llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ViewGroup f6118lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final View f6119il;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final Runnable f26294iIi1 = new Runnable() { // from class: com.google.android.exoplayer2.ui.I11L
        @Override // java.lang.Runnable
        public final void run() {
            this.f6023ill.m5436ili11();
        }
    };

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final Runnable f26295iIlLiL = new Runnable() { // from class: com.google.android.exoplayer2.ui.LL1IL
        @Override // java.lang.Runnable
        public final void run() {
            this.f6058ill.m5429L111();
        }
    };

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final Runnable f26285I11li1 = new Runnable() { // from class: com.google.android.exoplayer2.ui.L11丨丨丨1
        @Override // java.lang.Runnable
        public final void run() {
            this.f6057ill.m5438l1IIi1();
        }
    };

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Runnable f6120lL = new Runnable() { // from class: com.google.android.exoplayer2.ui.丨丨LLlI1
        @Override // java.lang.Runnable
        public final void run() {
            this.f6141ill.llI();
        }
    };

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final Runnable f26284I11L = new Runnable() { // from class: com.google.android.exoplayer2.ui.丨丨
        @Override // java.lang.Runnable
        public final void run() {
            this.f6140ill.m5444LLlI1();
        }
    };

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final View.OnLayoutChangeListener f26296llliI = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.llI
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f6097ill.m5428L11(view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    };

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public boolean f26291LL1IL = true;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f61221 = 0;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final List f6121l = new ArrayList();

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$I1I */
    public class I1I extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ StyledPlayerControlView f6123ill;

        public I1I(StyledPlayerControlView styledPlayerControlView) {
            this.f6123ill = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            iILLl.this.m5440li11(1);
            if (iILLl.this.f6115lIII) {
                this.f6123ill.post(iILLl.this.f26294iIi1);
                iILLl.this.f6115lIII = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            iILLl.this.m5440li11(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$IL1Iii */
    public class IL1Iii extends AnimatorListenerAdapter {
        public IL1Iii() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (iILLl.this.f26289ILil != null) {
                iILLl.this.f26289ILil.setVisibility(4);
            }
            if (iILLl.this.f26286I1I != null) {
                iILLl.this.f26286I1I.setVisibility(4);
            }
            if (iILLl.this.f26290Ilil != null) {
                iILLl.this.f26290Ilil.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(iILLl.this.f6119il instanceof DefaultTimeBar) || iILLl.this.f6112LlLLL) {
                return;
            }
            ((DefaultTimeBar) iILLl.this.f6119il).hideScrubber(250L);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$ILil */
    public class ILil extends AnimatorListenerAdapter {
        public ILil() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (iILLl.this.f26289ILil != null) {
                iILLl.this.f26289ILil.setVisibility(0);
            }
            if (iILLl.this.f26286I1I != null) {
                iILLl.this.f26286I1I.setVisibility(0);
            }
            if (iILLl.this.f26290Ilil != null) {
                iILLl.this.f26290Ilil.setVisibility(iILLl.this.f6112LlLLL ? 0 : 4);
            }
            if (!(iILLl.this.f6119il instanceof DefaultTimeBar) || iILLl.this.f6112LlLLL) {
                return;
            }
            ((DefaultTimeBar) iILLl.this.f6119il).showScrubber(250L);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$I丨L, reason: invalid class name */
    public class IL extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ StyledPlayerControlView f6127ill;

        public IL(StyledPlayerControlView styledPlayerControlView) {
            this.f6127ill = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            iILLl.this.m5440li11(2);
            if (iILLl.this.f6115lIII) {
                this.f6127ill.post(iILLl.this.f26294iIi1);
                iILLl.this.f6115lIII = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            iILLl.this.m5440li11(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$I丨iL, reason: invalid class name */
    public class IiL extends AnimatorListenerAdapter {
        public IiL() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            iILLl.this.m5440li11(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            iILLl.this.m5440li11(4);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends AnimatorListenerAdapter {
        public L11I() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (iILLl.this.f6118lLi1LL != null) {
                iILLl.this.f6118lLi1LL.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (iILLl.this.f6109IiL != null) {
                iILLl.this.f6109IiL.setVisibility(0);
                iILLl.this.f6109IiL.setTranslationX(iILLl.this.f6109IiL.getWidth());
                iILLl.this.f6109IiL.scrollTo(iILLl.this.f6109IiL.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AnimatorListenerAdapter {
        public iILLL1() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            iILLl.this.m5440li11(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            iILLl.this.m5440li11(4);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ StyledPlayerControlView f6132ill;

        public lLi1LL(StyledPlayerControlView styledPlayerControlView) {
            this.f6132ill = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            iILLl.this.m5440li11(2);
            if (iILLl.this.f6115lIII) {
                this.f6132ill.post(iILLl.this.f26294iIi1);
                iILLl.this.f6115lIII = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            iILLl.this.m5440li11(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨iI丨丨LLl$丨il, reason: invalid class name and case insensitive filesystem */
    public class C1921il extends AnimatorListenerAdapter {
        public C1921il() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (iILLl.this.f6109IiL != null) {
                iILLl.this.f6109IiL.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (iILLl.this.f6118lLi1LL != null) {
                iILLl.this.f6118lLi1LL.setVisibility(0);
            }
        }
    }

    public iILLl(StyledPlayerControlView styledPlayerControlView) {
        this.f26287IL1Iii = styledPlayerControlView;
        this.f26289ILil = styledPlayerControlView.findViewById(R.id.exo_controls_background);
        this.f26286I1I = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_center_controls);
        this.f26290Ilil = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_bottom_bar);
        this.f6108IL = viewGroup;
        this.f6111L11I = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_time);
        View viewFindViewById = styledPlayerControlView.findViewById(R.id.exo_progress);
        this.f6119il = viewFindViewById;
        this.f6118lLi1LL = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_basic_controls);
        this.f6113iILLL1 = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_extra_controls);
        this.f6109IiL = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = styledPlayerControlView.findViewById(R.id.exo_overflow_show);
        this.f26288ILL = viewFindViewById2;
        View viewFindViewById3 = styledPlayerControlView.findViewById(R.id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l1IIi1丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6094ill.m5426IIiI(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l1IIi1丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f6094ill.m5426IIiI(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.L丨1l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                iILLl.m5412IL(this.f6063ill, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new IL1Iii());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.llliI
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                iILLl.m5416iILLL1(this.f6098ill, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new ILil());
        Resources resources = styledPlayerControlView.getResources();
        int i = R.dimen.exo_styled_bottom_bar_height;
        float dimension = resources.getDimension(i) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(i);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f6110Ll1 = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new I1I(styledPlayerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(m5411IIi(0.0f, dimension, viewFindViewById)).with(m5411IIi(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f6114lIiI = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new IL(styledPlayerControlView));
        animatorSet2.play(m5411IIi(dimension, dimension2, viewFindViewById)).with(m5411IIi(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f6107ILl = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new lLi1LL(styledPlayerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(m5411IIi(0.0f, dimension2, viewFindViewById)).with(m5411IIi(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f26292Lil = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new iILLL1());
        animatorSet4.play(valueAnimatorOfFloat2).with(m5411IIi(dimension, 0.0f, viewFindViewById)).with(m5411IIi(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f26293LlLI1 = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new IiL());
        animatorSet5.play(valueAnimatorOfFloat2).with(m5411IIi(dimension2, 0.0f, viewFindViewById)).with(m5411IIi(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f6117llL1ii = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.L丨lLLL
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                iILLl.ILil(this.f6065ill, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new L11I());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f6116lIlii = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.lI丨II
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                iILLl.m5417lIiI(this.f6095ill, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new C1921il());
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m5444LLlI1() {
        m5440li11(2);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static ObjectAnimator m5411IIi(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static int m5418lIII(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static int m54241(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m5425I1L11L(boolean z) {
        this.f26291LL1IL = z;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m5427ILLIi(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setVisibility(8);
            this.f6121l.remove(view);
            return;
        }
        if (this.f6112LlLLL && iIilII1(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f6121l.add(view);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m5429L111() {
        this.f6107ILl.start();
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m5430LIl() {
        ViewGroup viewGroup = this.f26290Ilil;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f6112LlLLL ? 0 : 4);
        }
        View view = this.f6119il;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.f26287IL1Iii.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
            if (this.f6112LlLLL) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.f6119il.setLayoutParams(marginLayoutParams);
            View view2 = this.f6119il;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.f6112LlLLL) {
                    defaultTimeBar.hideScrubber(true);
                } else {
                    int i = this.f61221;
                    if (i == 1) {
                        defaultTimeBar.hideScrubber(false);
                    } else if (i != 3) {
                        defaultTimeBar.showScrubber();
                    }
                }
            }
        }
        for (View view3 : this.f6121l) {
            view3.setVisibility((this.f6112LlLLL && iIilII1(view3)) ? 4 : 0);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m5431LIll() {
        this.f26287IL1Iii.addOnLayoutChangeListener(this.f26296llliI);
    }

    public void LL1IL() {
        int i = this.f61221;
        if (i == 3 || i == 2) {
            return;
        }
        LLL();
        if (!this.f26291LL1IL) {
            m5444LLlI1();
        } else if (this.f61221 == 1) {
            m5438l1IIi1();
        } else {
            m5429L111();
        }
    }

    public void LLL() {
        this.f26287IL1Iii.removeCallbacks(this.f26284I11L);
        this.f26287IL1Iii.removeCallbacks(this.f26295iIlLiL);
        this.f26287IL1Iii.removeCallbacks(this.f6120lL);
        this.f26287IL1Iii.removeCallbacks(this.f26285I11li1);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m5432LlIl() {
        int i;
        if (this.f6118lLi1LL == null || this.f6113iILLL1 == null) {
            return;
        }
        int width = (this.f26287IL1Iii.getWidth() - this.f26287IL1Iii.getPaddingLeft()) - this.f26287IL1Iii.getPaddingRight();
        while (true) {
            if (this.f6113iILLL1.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f6113iILLL1.getChildCount() - 2;
            View childAt = this.f6113iILLL1.getChildAt(childCount);
            this.f6113iILLL1.removeViewAt(childCount);
            this.f6118lLi1LL.addView(childAt, 0);
        }
        View view = this.f26288ILL;
        if (view != null) {
            view.setVisibility(8);
        }
        int iM5418lIII = m5418lIII(this.f6111L11I);
        int childCount2 = this.f6118lLi1LL.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount2; i2++) {
            iM5418lIII += m5418lIII(this.f6118lLi1LL.getChildAt(i2));
        }
        if (iM5418lIII <= width) {
            ViewGroup viewGroup = this.f6109IiL;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f6116lIlii.isStarted()) {
                return;
            }
            this.f6117llL1ii.cancel();
            this.f6116lIlii.start();
            return;
        }
        View view2 = this.f26288ILL;
        if (view2 != null) {
            view2.setVisibility(0);
            iM5418lIII += m5418lIII(this.f26288ILL);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = this.f6118lLi1LL.getChildAt(i3);
            iM5418lIII -= m5418lIII(childAt2);
            arrayList.add(childAt2);
            if (iM5418lIII <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f6118lLi1LL.removeViews(0, arrayList.size());
        for (i = 0; i < arrayList.size(); i++) {
            this.f6113iILLL1.addView((View) arrayList.get(i), this.f6113iILLL1.getChildCount() - 1);
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean m5433L1l() {
        return this.f26291LL1IL;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m5434LlLLL(View view) {
        return view != null && this.f6121l.contains(view);
    }

    public void i1() {
        if (!this.f26287IL1Iii.isVisible()) {
            this.f26287IL1Iii.setVisibility(0);
            this.f26287IL1Iii.updateAll();
            this.f26287IL1Iii.requestPlayPauseFocus();
        }
        m5436ili11();
    }

    public final boolean iI() {
        int width = (this.f26287IL1Iii.getWidth() - this.f26287IL1Iii.getPaddingLeft()) - this.f26287IL1Iii.getPaddingRight();
        int height = (this.f26287IL1Iii.getHeight() - this.f26287IL1Iii.getPaddingBottom()) - this.f26287IL1Iii.getPaddingTop();
        int iM5418lIII = m5418lIII(this.f26286I1I);
        ViewGroup viewGroup = this.f26286I1I;
        int paddingLeft = iM5418lIII - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f26286I1I.getPaddingRight() : 0);
        int iM54241 = m54241(this.f26286I1I);
        ViewGroup viewGroup2 = this.f26286I1I;
        return width <= Math.max(paddingLeft, m5418lIII(this.f6111L11I) + m5418lIII(this.f26288ILL)) || height <= (iM54241 - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f26286I1I.getPaddingBottom() : 0)) + (m54241(this.f6108IL) * 2);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m5435iI1iI() {
        if (this.f61221 == 3) {
            return;
        }
        LLL();
        int showTimeoutMs = this.f26287IL1Iii.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f26291LL1IL) {
                m5439lliiI1(this.f26284I11L, showTimeoutMs);
            } else if (this.f61221 == 1) {
                m5439lliiI1(this.f26285I11li1, 2000L);
            } else {
                m5439lliiI1(this.f6120lL, showTimeoutMs);
            }
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m5436ili11() {
        if (!this.f26291LL1IL) {
            m5440li11(0);
            m5435iI1iI();
            return;
        }
        int i = this.f61221;
        if (i == 1) {
            this.f26292Lil.start();
        } else if (i == 2) {
            this.f26293LlLI1.start();
        } else if (i == 3) {
            this.f6115lIII = true;
        } else if (i == 4) {
            return;
        }
        m5435iI1iI();
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m5437ill() {
        this.f26287IL1Iii.removeOnLayoutChangeListener(this.f26296llliI);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m5438l1IIi1() {
        this.f6114lIiI.start();
    }

    public final void llI() {
        this.f6110Ll1.start();
        m5439lliiI1(this.f26285I11li1, 2000L);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m5439lliiI1(Runnable runnable, long j) {
        if (j >= 0) {
            this.f26287IL1Iii.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m5440li11(int i) {
        int i2 = this.f61221;
        this.f61221 = i;
        if (i == 2) {
            this.f26287IL1Iii.setVisibility(8);
        } else if (i2 == 2) {
            this.f26287IL1Iii.setVisibility(0);
        }
        if (i2 != i) {
            this.f26287IL1Iii.notifyOnVisibilityChange();
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m5441iILLl() {
        return this.f61221 == 0 && this.f26287IL1Iii.isVisible();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m5442l(float f) {
        if (this.f6109IiL != null) {
            this.f6109IiL.setTranslationX((int) (r0.getWidth() * (1.0f - f)));
        }
        ViewGroup viewGroup = this.f6111L11I;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup2 = this.f6118lLi1LL;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m5443() {
        int i = this.f61221;
        if (i == 3 || i == 2) {
            return;
        }
        LLL();
        m5444LLlI1();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m5445(boolean z, int i, int i2, int i3, int i4) {
        View view = this.f26289ILil;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public static /* synthetic */ void ILil(iILLl iilll, ValueAnimator valueAnimator) {
        iilll.getClass();
        iilll.m5442l(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ void m5412IL(iILLl iilll, ValueAnimator valueAnimator) {
        iilll.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = iilll.f26289ILil;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = iilll.f26286I1I;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = iilll.f26290Ilil;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m5416iILLL1(iILLl iilll, ValueAnimator valueAnimator) {
        iilll.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = iilll.f26289ILil;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = iilll.f26286I1I;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = iilll.f26290Ilil;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ void m5417lIiI(iILLl iilll, ValueAnimator valueAnimator) {
        iilll.getClass();
        iilll.m5442l(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m5426IIiI(View view) {
        m5435iI1iI();
        if (view.getId() == R.id.exo_overflow_show) {
            this.f6117llL1ii.start();
        } else if (view.getId() == R.id.exo_overflow_hide) {
            this.f6116lIlii.start();
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m5428L11(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        boolean zII = iI();
        if (this.f6112LlLLL != zII) {
            this.f6112LlLLL = zII;
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.丨l丨
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6139ill.m5430LIl();
                }
            });
        }
        if (i3 - i != i7 - i5) {
            z = true;
        } else {
            z = false;
        }
        if (!this.f6112LlLLL && z) {
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.丨丨丨1丨
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6142ill.m5432LlIl();
                }
            });
        }
    }

    public final boolean iIilII1(View view) {
        int id = view.getId();
        if (id != R.id.exo_bottom_bar && id != R.id.exo_prev && id != R.id.exo_next && id != R.id.exo_rew && id != R.id.exo_rew_with_amount && id != R.id.exo_ffwd && id != R.id.exo_ffwd_with_amount) {
            return false;
        }
        return true;
    }
}
