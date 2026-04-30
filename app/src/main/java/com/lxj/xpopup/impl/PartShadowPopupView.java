package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.PartShadowContainer;
import ii1IlLLL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class PartShadowPopupView extends BasePopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f8221L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public PartShadowContainer f8222ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f8223;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PartShadowPopupView.this.m7345iILLL1();
            PartShadowPopupView.this.getPopupImplView().setAlpha(1.0f);
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PartShadowPopupView.this.m7346lLi1LL();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PartShadowPopupView.this.m7346lLi1LL();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.impl.PartShadowPopupView$I丨L, reason: invalid class name */
    public class IL implements p131iI1II.IL1Iii {
        public IL() {
        }

        @Override // p131iI1II.IL1Iii
        public void IL1Iii() {
            if (PartShadowPopupView.this.popupInfo.f27685ILil.booleanValue()) {
                PartShadowPopupView.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7345iILLL1() {
        if (this.f8223) {
            return;
        }
        this.f8223 = true;
        initAnimator();
        doShowAnimation();
        doAfterShow();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_partshadow_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new L11I(getPopupImplView(), getAnimationDuration(), this.f8221L11 ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        if (this.f8222ill.getChildCount() == 0) {
            addInnerContent();
        }
        if (this.popupInfo.f8119IL.booleanValue()) {
            this.shadowBgAnimator.f30171I1I = getPopupContentView();
        }
        getPopupImplView().setTranslationX(this.popupInfo.f8141l);
        getPopupImplView().setTranslationY(this.popupInfo.f81441);
        getPopupImplView().setAlpha(0.0f);
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new IL1Iii());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m7346lLi1LL() {
        if (this.popupInfo.f8136lLi1LL == null) {
            throw new IllegalArgumentException("atView() must be called before show()！");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getPopupContentView().getLayoutParams();
        Rect rectIL1Iii = this.popupInfo.IL1Iii();
        int iHeight = rectIL1Iii.top + (rectIL1Iii.height() / 2);
        View popupImplView = getPopupImplView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) popupImplView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        if ((iHeight > getMeasuredHeight() / 2 || this.popupInfo.f8134lIlii == PopupPosition.Top) && this.popupInfo.f8134lIlii != PopupPosition.Bottom) {
            marginLayoutParams.height = rectIL1Iii.top;
            this.f8221L11 = true;
            layoutParams.gravity = 80;
            if (getMaxHeight() > 0) {
                layoutParams.height = Math.min(popupImplView.getMeasuredHeight(), getMaxHeight());
            }
        } else {
            int measuredHeight = getMeasuredHeight();
            int i = rectIL1Iii.bottom;
            marginLayoutParams.height = measuredHeight - i;
            this.f8221L11 = false;
            marginLayoutParams.topMargin = i;
            layoutParams.gravity = 48;
            if (getMaxHeight() > 0) {
                layoutParams.height = Math.min(popupImplView.getMeasuredHeight(), getMaxHeight());
            }
        }
        getPopupContentView().setLayoutParams(marginLayoutParams);
        popupImplView.setLayoutParams(layoutParams);
        getPopupContentView().post(new I1I());
        PartShadowContainer partShadowContainer = this.f8222ill;
        partShadowContainer.f8309ill = this.popupInfo.f8116IIiI;
        partShadowContainer.setOnClickOutsideListener(new IL());
    }

    public PartShadowPopupView(@NonNull Context context) {
        super(context);
        this.f8223 = false;
        PartShadowContainer partShadowContainer = (PartShadowContainer) findViewById(R$id.attachPopupContainer);
        this.f8222ill = partShadowContainer;
        partShadowContainer.f8310 = this;
    }

    public void addInnerContent() {
        this.f8222ill.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f8222ill, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doMeasure() {
        super.doMeasure();
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new ILil());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        this.f8223 = false;
    }
}
