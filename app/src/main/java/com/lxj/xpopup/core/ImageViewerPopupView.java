package com.lxj.xpopup.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.util.XPermission;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ImageViewerPopupView extends BasePopupView implements p131iI1II.ILil, View.OnClickListener {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f27695I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f8146I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f8147IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Rect f8148ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f8149I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BlankView f8150L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f8151LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ArgbEvaluator f27696LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f8152LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f8153LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f27697i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f27698iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f8154iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public PhotoView f27699iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public View f8155iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f8156iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f8157ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public FrameLayout f8158ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public HackyViewPager f8159lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ImageView f8160li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public PhotoViewContainer f8161;

    public class I1I implements Runnable {

        public class IL1Iii extends TransitionListenerAdapter {
            public IL1Iii() {
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                ImageViewerPopupView.this.f8159lliiI1.setScaleX(1.0f);
                ImageViewerPopupView.this.f8159lliiI1.setScaleY(1.0f);
                ImageViewerPopupView.this.f27699iIilII1.setScaleX(1.0f);
                ImageViewerPopupView.this.f27699iIilII1.setScaleY(1.0f);
                ImageViewerPopupView.this.f8150L11.setVisibility(4);
                ImageViewerPopupView.this.f27699iIilII1.setTranslationX(r3.f8148ILLIi.left);
                ImageViewerPopupView.this.f27699iIilII1.setTranslationY(r3.f8148ILLIi.top);
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                lLi1LL.m7389LLlI1(imageViewerPopupView.f27699iIilII1, imageViewerPopupView.f8148ILLIi.width(), ImageViewerPopupView.this.f8148ILLIi.height());
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition) {
                super.onTransitionStart(transition);
                ImageViewerPopupView.this.doAfterDismiss();
            }
        }

        public class ILil extends AnimatorListenerAdapter {
            public ILil() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view = ImageViewerPopupView.this.f8155iILilI;
                if (view != null) {
                    view.setVisibility(4);
                }
            }
        }

        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) ImageViewerPopupView.this.f27699iIilII1.getParent(), new TransitionSet().setDuration(ImageViewerPopupView.this.getAnimationDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new IL1Iii()));
            ImageViewerPopupView.this.f27699iIilII1.setScaleX(1.0f);
            ImageViewerPopupView.this.f27699iIilII1.setScaleY(1.0f);
            ImageViewerPopupView.this.f27699iIilII1.setTranslationX(r0.f8148ILLIi.left);
            ImageViewerPopupView.this.f27699iIilII1.setTranslationY(r0.f8148ILLIi.top);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f27699iIilII1.setScaleType(imageViewerPopupView.f8160li11.getScaleType());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            lLi1LL.m7389LLlI1(imageViewerPopupView2.f27699iIilII1, imageViewerPopupView2.f8148ILLIi.width(), ImageViewerPopupView.this.f8148ILLIi.height());
            ImageViewerPopupView.this.m7328IiL(0);
            View view = ImageViewerPopupView.this.f8155iILilI;
            if (view != null) {
                view.animate().alpha(0.0f).setDuration(ImageViewerPopupView.this.getAnimationDuration()).setListener(new ILil()).start();
            }
        }
    }

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: com.lxj.xpopup.core.ImageViewerPopupView$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0507IL1Iii extends TransitionListenerAdapter {
            public C0507IL1Iii() {
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                ImageViewerPopupView.this.f8159lliiI1.setVisibility(0);
                ImageViewerPopupView.this.f27699iIilII1.setVisibility(4);
                ImageViewerPopupView.this.ILL();
                ImageViewerPopupView.this.f8161.f8318lliiI1 = false;
            }
        }

        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) ImageViewerPopupView.this.f27699iIilII1.getParent(), new TransitionSet().setDuration(ImageViewerPopupView.this.getAnimationDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new C0507IL1Iii()));
            ImageViewerPopupView.this.f27699iIilII1.setTranslationY(0.0f);
            ImageViewerPopupView.this.f27699iIilII1.setTranslationX(0.0f);
            ImageViewerPopupView.this.f27699iIilII1.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            lLi1LL.m7389LLlI1(imageViewerPopupView.f27699iIilII1, imageViewerPopupView.f8161.getWidth(), ImageViewerPopupView.this.f8161.getHeight());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            imageViewerPopupView2.m7328IiL(imageViewerPopupView2.f27695I1);
            View view = ImageViewerPopupView.this.f8155iILilI;
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(ImageViewerPopupView.this.getAnimationDuration()).start();
            }
        }
    }

    public class ILil implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8168ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f8169;

        public ILil(int i, int i2) {
            this.f8168ill = i;
            this.f8169 = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f8161.setBackgroundColor(((Integer) imageViewerPopupView.f27696LLL.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.f8168ill), Integer.valueOf(this.f8169))).intValue());
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.ImageViewerPopupView$I丨L, reason: invalid class name */
    public class IL implements XPermission.IL1Iii {
        @Override // com.lxj.xpopup.util.XPermission.IL1Iii
        public void IL1Iii() {
        }

        public IL() {
        }

        @Override // com.lxj.xpopup.util.XPermission.IL1Iii
        public void onGranted() {
            Context context = ImageViewerPopupView.this.getContext();
            ImageViewerPopupView.this.getClass();
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            lLi1LL.m7381lIII(context, null, imageViewerPopupView.f8154iI1iI.get(imageViewerPopupView.getRealPosition()));
        }
    }

    public class PhotoViewAdapter extends PagerAdapter implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return obj == view;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        public PhotoViewAdapter() {
        }

        public final FrameLayout IL1Iii(Context context) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        public final ProgressBar ILil(Context context) {
            ProgressBar progressBar = new ProgressBar(context);
            progressBar.setIndeterminate(true);
            int iILL = lLi1LL.ILL(ImageViewerPopupView.this.f8158ill.getContext(), 40.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iILL, iILL);
            layoutParams.gravity = 17;
            progressBar.setLayoutParams(layoutParams);
            progressBar.setVisibility(8);
            return progressBar;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            if (imageViewerPopupView.f8156iiIIi11) {
                return 100000;
            }
            return imageViewerPopupView.f8154iI1iI.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            if (imageViewerPopupView.f8156iiIIi11) {
                i %= imageViewerPopupView.f8154iI1iI.size();
            }
            IL1Iii(viewGroup.getContext());
            ILil(viewGroup.getContext());
            ImageViewerPopupView.this.getClass();
            ImageViewerPopupView.this.f8154iI1iI.get(i);
            PhotoView photoView = ImageViewerPopupView.this.f27699iIilII1;
            throw null;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f8146I1L11L = i;
            imageViewerPopupView.ILL();
            ImageViewerPopupView.this.getClass();
        }
    }

    @Override // p131iI1II.ILil
    public void IL1Iii(int i, float f, float f2) {
        float f3 = 1.0f - f2;
        this.f8152LlIl.setAlpha(f3);
        View view = this.f8155iILilI;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f8153LlLiLL) {
            this.f8147IIiI.setAlpha(f3);
        }
        this.f8161.setBackgroundColor(((Integer) this.f27696LLL.evaluate(f2 * 0.8f, Integer.valueOf(this.f27695I1), 0)).intValue());
    }

    public final void ILL() {
        if (this.f8154iI1iI.size() > 1) {
            int realPosition = getRealPosition();
            this.f8152LlIl.setText((realPosition + 1) + "/" + this.f8154iI1iI.size());
        }
        if (this.f8153LlLiLL) {
            this.f8147IIiI.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m7328IiL(int i) {
        int color = ((ColorDrawable) this.f8161.getBackground()).getColor();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ILil(color, i));
        valueAnimatorOfFloat.setDuration(getAnimationDuration()).setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        if (this.popupStatus != PopupStatus.Show) {
            return;
        }
        this.popupStatus = PopupStatus.Dismissing;
        doDismissAnimation();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doDismissAnimation() {
        if (this.f8160li11 != null) {
            this.f8152LlIl.setVisibility(4);
            this.f8147IIiI.setVisibility(4);
            this.f8159lliiI1.setVisibility(4);
            this.f8161.f8318lliiI1 = true;
            this.f27699iIilII1.setVisibility(0);
            this.f27699iIilII1.post(new I1I());
            return;
        }
        this.f8161.setBackgroundColor(0);
        doAfterDismiss();
        this.f8159lliiI1.setVisibility(4);
        this.f8150L11.setVisibility(4);
        View view = this.f8155iILilI;
        if (view != null) {
            view.setAlpha(0.0f);
            this.f8155iILilI.setVisibility(4);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doShowAnimation() {
        if (this.f8160li11 != null) {
            this.f8161.f8318lliiI1 = true;
            View view = this.f8155iILilI;
            if (view != null) {
                view.setVisibility(0);
            }
            this.f27699iIilII1.setVisibility(0);
            doAfterShow();
            this.f27699iIilII1.post(new IL1Iii());
            return;
        }
        this.f8161.setBackgroundColor(this.f27695I1);
        this.f8159lliiI1.setVisibility(0);
        ILL();
        this.f8161.f8318lliiI1 = false;
        doAfterShow();
        View view2 = this.f8155iILilI;
        if (view2 != null) {
            view2.setAlpha(1.0f);
            this.f8155iILilI.setVisibility(0);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_image_viewer_popup_view;
    }

    public int getRealPosition() {
        return this.f8156iiIIi11 ? this.f8146I1L11L % this.f8154iI1iI.size() : this.f8146I1L11L;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m7330iILLL1() {
        if (this.f8160li11 == null) {
            return;
        }
        if (this.f27699iIilII1 == null) {
            PhotoView photoView = new PhotoView(getContext());
            this.f27699iIilII1 = photoView;
            photoView.setEnabled(false);
            this.f8161.addView(this.f27699iIilII1);
            this.f27699iIilII1.setScaleType(this.f8160li11.getScaleType());
            this.f27699iIilII1.setTranslationX(this.f8148ILLIi.left);
            this.f27699iIilII1.setTranslationY(this.f8148ILLIi.top);
            lLi1LL.m7389LLlI1(this.f27699iIilII1, this.f8148ILLIi.width(), this.f8148ILLIi.height());
        }
        this.f27699iIilII1.setTag(Integer.valueOf(getRealPosition()));
        m7331il();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f8147IIiI) {
            m7329L11I();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m7331il() {
        this.f8150L11.setVisibility(this.f27697i1 ? 0 : 4);
        if (this.f27697i1) {
            int i = this.f8157ili11;
            if (i != -1) {
                this.f8150L11.f8263LlIl = i;
            }
            int i2 = this.f27698iI;
            if (i2 != -1) {
                this.f8150L11.f8262L11 = i2;
            }
            int i3 = this.f8151LIl;
            if (i3 != -1) {
                this.f8150L11.f8261IIiI = i3;
            }
            lLi1LL.m7389LLlI1(this.f8150L11, this.f8148ILLIi.width(), this.f8148ILLIi.height());
            this.f8150L11.setTranslationX(this.f8148ILLIi.left);
            this.f8150L11.setTranslationY(this.f8148ILLIi.top);
            this.f8150L11.invalidate();
        }
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        this.f27696LLL = new ArgbEvaluator();
        this.f8154iI1iI = new ArrayList();
        this.f8148ILLIi = null;
        this.f27697i1 = true;
        this.f8157ili11 = Color.parseColor("#f1f1f1");
        this.f8151LIl = -1;
        this.f27698iI = -1;
        this.f8153LlLiLL = true;
        this.f8149I = true;
        this.f8156iiIIi11 = false;
        this.f27695I1 = Color.rgb(32, 36, 46);
        this.f8158ill = (FrameLayout) findViewById(R$id.container);
        if (getImplLayoutId() > 0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f8158ill, false);
            this.f8155iILilI = viewInflate;
            viewInflate.setVisibility(4);
            this.f8155iILilI.setAlpha(0.0f);
            this.f8158ill.addView(this.f8155iILilI);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m7329L11I() {
        XPermission.m7360lIiI(getContext(), "STORAGE").m7364Ll1(new IL()).m7370l();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void destroy() {
        super.destroy();
        HackyViewPager hackyViewPager = this.f8159lliiI1;
        hackyViewPager.removeOnPageChangeListener((PhotoViewAdapter) hackyViewPager.getAdapter());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        this.f8152LlIl = (TextView) findViewById(R$id.tv_pager_indicator);
        this.f8147IIiI = (TextView) findViewById(R$id.tv_save);
        this.f8150L11 = (BlankView) findViewById(R$id.placeholderView);
        PhotoViewContainer photoViewContainer = (PhotoViewContainer) findViewById(R$id.photoViewContainer);
        this.f8161 = photoViewContainer;
        photoViewContainer.setOnDragChangeListener(this);
        this.f8159lliiI1 = (HackyViewPager) findViewById(R$id.pager);
        PhotoViewAdapter photoViewAdapter = new PhotoViewAdapter();
        this.f8159lliiI1.setAdapter(photoViewAdapter);
        this.f8159lliiI1.setCurrentItem(this.f8146I1L11L);
        this.f8159lliiI1.setVisibility(4);
        m7330iILLL1();
        this.f8159lliiI1.setOffscreenPageLimit(2);
        this.f8159lliiI1.addOnPageChangeListener(photoViewAdapter);
        if (!this.f8149I) {
            this.f8152LlIl.setVisibility(8);
        }
        if (!this.f8153LlLiLL) {
            this.f8147IIiI.setVisibility(8);
        } else {
            this.f8147IIiI.setOnClickListener(this);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        this.f8160li11 = null;
    }

    @Override // p131iI1II.ILil
    public void onRelease() {
        dismiss();
    }
}
