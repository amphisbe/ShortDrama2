package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.widget.SmartDragLayout;
import ii1IlLLL.I1I;
import ii1IlLLL.L11I;
import p131iI1II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BottomPopupView extends BasePopupView {
    protected SmartDragLayout bottomPopupContainer;
    private L11I translateAnimator;

    public class IL1Iii implements SmartDragLayout.I1I {
        @Override // com.lxj.xpopup.widget.SmartDragLayout.I1I
        public void ILil() {
        }

        public IL1Iii() {
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.I1I
        public void IL1Iii(int i, float f, boolean z) {
            BottomPopupView bottomPopupView = BottomPopupView.this;
            com.lxj.xpopup.core.ILil iLil = bottomPopupView.popupInfo;
            if (iLil == null) {
                return;
            }
            lLi1LL lli1ll = iLil.f27690LlLI1;
            if (lli1ll != null) {
                lli1ll.onDrag(bottomPopupView, i, f, z);
            }
            if (!BottomPopupView.this.popupInfo.f8119IL.booleanValue() || BottomPopupView.this.popupInfo.f27686Ilil.booleanValue()) {
                return;
            }
            BottomPopupView bottomPopupView2 = BottomPopupView.this;
            bottomPopupView2.setBackgroundColor(bottomPopupView2.shadowBgAnimator.m10305iILLL1(f));
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.I1I
        public void onClose() {
            lLi1LL lli1ll;
            BottomPopupView.this.beforeDismiss();
            BottomPopupView bottomPopupView = BottomPopupView.this;
            com.lxj.xpopup.core.ILil iLil = bottomPopupView.popupInfo;
            if (iLil != null && (lli1ll = iLil.f27690LlLI1) != null) {
                lli1ll.beforeDismiss(bottomPopupView);
            }
            BottomPopupView.this.doAfterDismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomPopupView bottomPopupView = BottomPopupView.this;
            com.lxj.xpopup.core.ILil iLil = bottomPopupView.popupInfo;
            if (iLil != null) {
                lLi1LL lli1ll = iLil.f27690LlLI1;
                if (lli1ll != null) {
                    lli1ll.onClickOutside(bottomPopupView);
                }
                BottomPopupView bottomPopupView2 = BottomPopupView.this;
                if (bottomPopupView2.popupInfo.f27685ILil != null) {
                    bottomPopupView2.dismiss();
                }
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (!iLil.f8128LlLLL) {
            super.dismiss();
            return;
        }
        PopupStatus popupStatus = this.popupStatus;
        PopupStatus popupStatus2 = PopupStatus.Dismissing;
        if (popupStatus == popupStatus2) {
            return;
        }
        this.popupStatus = popupStatus2;
        if (iLil.f27689Lil.booleanValue()) {
            KeyboardUtils.I1I(this);
        }
        clearFocus();
        this.bottomPopupContainer.ILil();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doAfterDismiss() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (!iLil.f8128LlLLL) {
            super.doAfterDismiss();
            return;
        }
        if (iLil.f27689Lil.booleanValue()) {
            KeyboardUtils.I1I(this);
        }
        this.handler.removeCallbacks(this.doAfterDismissTask);
        this.handler.postDelayed(this.doAfterDismissTask, 0L);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doDismissAnimation() {
        ii1IlLLL.IL1Iii iL1Iii;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (!iLil.f8128LlLLL) {
            super.doDismissAnimation();
            return;
        }
        if (iLil.f27686Ilil.booleanValue() && (iL1Iii = this.blurAnimator) != null) {
            iL1Iii.IL1Iii();
        }
        this.bottomPopupContainer.ILil();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doShowAnimation() {
        ii1IlLLL.IL1Iii iL1Iii;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (!iLil.f8128LlLLL) {
            super.doShowAnimation();
            return;
        }
        if (iLil.f27686Ilil.booleanValue() && (iL1Iii = this.blurAnimator) != null) {
            iL1Iii.ILil();
        }
        this.bottomPopupContainer.m7399iILLL1();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_bottom_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        if (this.popupInfo == null) {
            return null;
        }
        if (this.translateAnimator == null) {
            this.translateAnimator = new L11I(getPopupContentView(), getAnimationDuration(), PopupAnimation.TranslateFromBottom);
        }
        if (this.popupInfo.f8128LlLLL) {
            return null;
        }
        return this.translateAnimator;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null && !iLil.f8128LlLLL && this.translateAnimator != null) {
            getPopupContentView().setTranslationX(this.translateAnimator.f15521lLi1LL);
            getPopupContentView().setTranslationY(this.translateAnimator.f15520iILLL1);
            this.translateAnimator.f30173ILil = true;
        }
        super.onDetachedFromWindow();
    }

    public BottomPopupView(@NonNull Context context) {
        super(context);
        this.bottomPopupContainer = (SmartDragLayout) findViewById(R$id.bottomPopupContainer);
    }

    public void addInnerContent() {
        this.bottomPopupContainer.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.bottomPopupContainer, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doMeasure() {
        super.doMeasure();
        com.lxj.xpopup.util.lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        if (this.bottomPopupContainer.getChildCount() == 0) {
            addInnerContent();
        }
        this.bottomPopupContainer.setDuration(getAnimationDuration());
        this.bottomPopupContainer.m7397IL(this.popupInfo.f8128LlLLL);
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil.f8128LlLLL) {
            iLil.f8129iILLL1 = null;
            getPopupImplView().setTranslationX(this.popupInfo.f8141l);
            getPopupImplView().setTranslationY(this.popupInfo.f81441);
        } else {
            getPopupContentView().setTranslationX(this.popupInfo.f8141l);
            getPopupContentView().setTranslationY(this.popupInfo.f81441);
        }
        this.bottomPopupContainer.I1I(this.popupInfo.f27685ILil.booleanValue());
        this.bottomPopupContainer.m7400lLi1LL(this.popupInfo.f8126L1l);
        com.lxj.xpopup.util.lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), null);
        this.bottomPopupContainer.setOnCloseListener(new IL1Iii());
        this.bottomPopupContainer.setOnClickListener(new ILil());
    }
}
