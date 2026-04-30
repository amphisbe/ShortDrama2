package com.lxj.xpopup.impl;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.ILil;
import com.lxj.xpopup.enums.PopupAnimation;
import ii1IlLLL.I1I;
import ii1IlLLL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class FullScreenPopupView extends BasePopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Rect f8206IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public FrameLayout f8207L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public L11I f27715LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Paint f8208LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ArgbEvaluator f8209ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f8210lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f8211;

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FullScreenPopupView.this.f8210lliiI1 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            FullScreenPopupView.this.postInvalidate();
        }
    }

    private void doStatusBarColorTransform(boolean z) {
        ILil iLil = this.popupInfo;
        if (iLil == null || !iLil.f27691iIi1.booleanValue()) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f8209ill, Integer.valueOf(z ? 0 : getStatusBarBgColor()), Integer.valueOf(z ? getStatusBarBgColor() : 0));
        valueAnimatorOfObject.addUpdateListener(new IL1Iii());
        valueAnimatorOfObject.setDuration(getAnimationDuration()).start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getInnerLayoutId() {
        return R$layout._xpopup_fullscreen_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        if (this.f27715LLL == null) {
            this.f27715LLL = new L11I(getPopupContentView(), getAnimationDuration(), PopupAnimation.TranslateFromBottom);
        }
        return this.f27715LLL;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (this.popupInfo != null && this.f27715LLL != null) {
            getPopupContentView().setTranslationX(this.f27715LLL.f15521lLi1LL);
            getPopupContentView().setTranslationY(this.f27715LLL.f15520iILLL1);
            this.f27715LLL.f30173ILil = true;
        }
        super.onDetachedFromWindow();
    }

    public FullScreenPopupView(@NonNull Context context) {
        super(context);
        this.f8209ill = new ArgbEvaluator();
        this.f8208LlIl = new Paint();
        this.f8210lliiI1 = 0;
        this.f8207L11 = (FrameLayout) findViewById(R$id.fullPopupContainer);
    }

    public void addInnerContent() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f8207L11, false);
        this.f8211 = viewInflate;
        this.f8207L11.addView(viewInflate);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ILil iLil = this.popupInfo;
        if (iLil != null && iLil.f27691iIi1.booleanValue()) {
            this.f8208LlIl.setColor(this.f8210lliiI1);
            Rect rect = new Rect(0, 0, getMeasuredWidth(), getStatusBarHeight());
            this.f8206IIiI = rect;
            canvas.drawRect(rect, this.f8208LlIl);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doDismissAnimation() {
        super.doDismissAnimation();
        doStatusBarColorTransform(false);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doShowAnimation() {
        super.doShowAnimation();
        doStatusBarColorTransform(true);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        if (this.f8207L11.getChildCount() == 0) {
            addInnerContent();
        }
        getPopupContentView().setTranslationX(this.popupInfo.f8141l);
        getPopupContentView().setTranslationY(this.popupInfo.f81441);
    }
}
