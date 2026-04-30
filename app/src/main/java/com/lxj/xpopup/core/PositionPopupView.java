package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.DragOrientation;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.PositionPopupContainer;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PositionPopupView extends BasePopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public PositionPopupContainer f8171ill;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PositionPopupView.this.m7333lLi1LL();
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PositionPopupView.this.m7333lLi1LL();
        }
    }

    public class ILil implements PositionPopupContainer.ILil {
        public ILil() {
        }

        @Override // com.lxj.xpopup.widget.PositionPopupContainer.ILil
        public void onDismiss() {
            PositionPopupView.this.dismiss();
        }
    }

    public DragOrientation getDragOrientation() {
        return DragOrientation.DragToUp;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_position_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), getAnimationDuration(), PopupAnimation.ScaleAlphaFromCenter);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m7333lLi1LL() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (iLil.f8133lIII) {
            this.f8171ill.setTranslationX((!lLi1LL.m7386lL(getContext()) ? lLi1LL.m7372ILl(getContext()) - this.f8171ill.getMeasuredWidth() : -(lLi1LL.m7372ILl(getContext()) - this.f8171ill.getMeasuredWidth())) / 2.0f);
        } else {
            this.f8171ill.setTranslationX(iLil.f8141l);
        }
        this.f8171ill.setTranslationY(this.popupInfo.f81441);
        m7332iILLL1();
    }

    public PositionPopupView(@NonNull Context context) {
        super(context);
        this.f8171ill = (PositionPopupContainer) findViewById(R$id.positionPopupContainer);
        this.f8171ill.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f8171ill, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doMeasure() {
        super.doMeasure();
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new I1I());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7332iILLL1() {
        initAnimator();
        doShowAnimation();
        doAfterShow();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        setClipChildren(false);
        setClipToPadding(false);
        PositionPopupContainer positionPopupContainer = this.f8171ill;
        positionPopupContainer.f8338IIiI = this.popupInfo.f8128LlLLL;
        positionPopupContainer.f8344lliiI1 = getDragOrientation();
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new IL1Iii());
        this.f8171ill.setOnPositionDragChangeListener(new ILil());
    }
}
