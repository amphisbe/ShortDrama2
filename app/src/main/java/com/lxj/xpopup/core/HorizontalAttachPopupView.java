package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.lLi1LL;
import ii1IlLLL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class HorizontalAttachPopupView extends AttachPopupView {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f27679iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f8105li11;

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ int f8106L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8108ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f8109;

        public IL1Iii(boolean z, int i, int i2) {
            this.f8108ill = z;
            this.f8109 = i;
            this.f8106L11 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f;
            float fM7372ILl;
            if (this.f8108ill) {
                HorizontalAttachPopupView horizontalAttachPopupView = HorizontalAttachPopupView.this;
                if (horizontalAttachPopupView.f8054IIiI) {
                    fM7372ILl = (lLi1LL.m7372ILl(horizontalAttachPopupView.getContext()) - HorizontalAttachPopupView.this.popupInfo.f8127L11I.x) + r2.f8061;
                } else {
                    fM7372ILl = ((lLi1LL.m7372ILl(horizontalAttachPopupView.getContext()) - HorizontalAttachPopupView.this.popupInfo.f8127L11I.x) - r2.getPopupContentView().getMeasuredWidth()) - HorizontalAttachPopupView.this.f8061;
                }
                horizontalAttachPopupView.f8105li11 = -fM7372ILl;
            } else {
                HorizontalAttachPopupView horizontalAttachPopupView2 = HorizontalAttachPopupView.this;
                if (horizontalAttachPopupView2.m7323il()) {
                    f = (HorizontalAttachPopupView.this.popupInfo.f8127L11I.x - this.f8109) - r1.f8061;
                } else {
                    f = HorizontalAttachPopupView.this.popupInfo.f8127L11I.x + r1.f8061;
                }
                horizontalAttachPopupView2.f8105li11 = f;
            }
            HorizontalAttachPopupView horizontalAttachPopupView3 = HorizontalAttachPopupView.this;
            horizontalAttachPopupView3.f27679iIilII1 = (horizontalAttachPopupView3.popupInfo.f8127L11I.y - (this.f8106L11 * 0.5f)) + horizontalAttachPopupView3.f8059ill;
            horizontalAttachPopupView3.getPopupContentView().setTranslationX(HorizontalAttachPopupView.this.f8105li11);
            HorizontalAttachPopupView.this.getPopupContentView().setTranslationY(HorizontalAttachPopupView.this.f27679iIilII1);
            HorizontalAttachPopupView.this.m7314iILLL1();
        }
    }

    public class ILil implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ int f8111L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ int f8112LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8113ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Rect f8114;

        public ILil(boolean z, Rect rect, int i, int i2) {
            this.f8113ill = z;
            this.f8114 = rect;
            this.f8111L11 = i;
            this.f8112LlIl = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8113ill) {
                HorizontalAttachPopupView horizontalAttachPopupView = HorizontalAttachPopupView.this;
                horizontalAttachPopupView.f8105li11 = -(horizontalAttachPopupView.f8054IIiI ? (lLi1LL.m7372ILl(horizontalAttachPopupView.getContext()) - this.f8114.left) + HorizontalAttachPopupView.this.f8061 : ((lLi1LL.m7372ILl(horizontalAttachPopupView.getContext()) - this.f8114.right) - HorizontalAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - HorizontalAttachPopupView.this.f8061);
            } else {
                HorizontalAttachPopupView horizontalAttachPopupView2 = HorizontalAttachPopupView.this;
                horizontalAttachPopupView2.f8105li11 = horizontalAttachPopupView2.m7323il() ? (this.f8114.left - this.f8111L11) - HorizontalAttachPopupView.this.f8061 : this.f8114.right + HorizontalAttachPopupView.this.f8061;
            }
            HorizontalAttachPopupView horizontalAttachPopupView3 = HorizontalAttachPopupView.this;
            Rect rect = this.f8114;
            float fHeight = rect.top + ((rect.height() - this.f8112LlIl) / 2.0f);
            HorizontalAttachPopupView horizontalAttachPopupView4 = HorizontalAttachPopupView.this;
            horizontalAttachPopupView3.f27679iIilII1 = fHeight + horizontalAttachPopupView4.f8059ill;
            horizontalAttachPopupView4.getPopupContentView().setTranslationX(HorizontalAttachPopupView.this.f8105li11);
            HorizontalAttachPopupView.this.getPopupContentView().setTranslationY(HorizontalAttachPopupView.this.f27679iIilII1);
            HorizontalAttachPopupView.this.m7314iILLL1();
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo7315lLi1LL() {
        int iM7372ILl;
        int i;
        float fM7372ILl;
        int i2;
        if (this.popupInfo == null) {
            return;
        }
        boolean zM7386lL = lLi1LL.m7386lL(getContext());
        int measuredWidth = getPopupContentView().getMeasuredWidth();
        int measuredHeight = getPopupContentView().getMeasuredHeight();
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil.f8127L11I == null) {
            Rect rectIL1Iii = iLil.IL1Iii();
            rectIL1Iii.left -= getActivityContentLeft();
            int activityContentLeft = rectIL1Iii.right - getActivityContentLeft();
            rectIL1Iii.right = activityContentLeft;
            this.f8054IIiI = (rectIL1Iii.left + activityContentLeft) / 2 > lLi1LL.m7372ILl(getContext()) / 2;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (zM7386lL) {
                iM7372ILl = this.f8054IIiI ? rectIL1Iii.left : lLi1LL.m7372ILl(getContext()) - rectIL1Iii.right;
                i = this.f8053I1L11L;
            } else {
                iM7372ILl = this.f8054IIiI ? rectIL1Iii.left : lLi1LL.m7372ILl(getContext()) - rectIL1Iii.right;
                i = this.f8053I1L11L;
            }
            int i3 = iM7372ILl - i;
            if (getPopupContentView().getMeasuredWidth() > i3) {
                layoutParams.width = Math.max(i3, getPopupWidth());
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new ILil(zM7386lL, rectIL1Iii, measuredWidth, measuredHeight));
            return;
        }
        PointF pointF = LlIILI.IL1Iii.f2078IiL;
        if (pointF != null) {
            iLil.f8127L11I = pointF;
        }
        iLil.f8127L11I.x -= getActivityContentLeft();
        this.f8054IIiI = this.popupInfo.f8127L11I.x > ((float) lLi1LL.m7372ILl(getContext())) / 2.0f;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (zM7386lL) {
            fM7372ILl = this.f8054IIiI ? this.popupInfo.f8127L11I.x : lLi1LL.m7372ILl(getContext()) - this.popupInfo.f8127L11I.x;
            i2 = this.f8053I1L11L;
        } else {
            fM7372ILl = this.f8054IIiI ? this.popupInfo.f8127L11I.x : lLi1LL.m7372ILl(getContext()) - this.popupInfo.f8127L11I.x;
            i2 = this.f8053I1L11L;
        }
        int i4 = (int) (fM7372ILl - i2);
        if (getPopupContentView().getMeasuredWidth() > i4) {
            layoutParams2.width = Math.max(i4, getPopupWidth());
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new IL1Iii(zM7386lL, measuredWidth, measuredHeight));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m7323il() {
        return (this.f8054IIiI || this.popupInfo.f8134lIlii == PopupPosition.Left) && this.popupInfo.f8134lIlii != PopupPosition.Right;
    }

    public HorizontalAttachPopupView(@NonNull Context context) {
        super(context);
        this.f8105li11 = 0.0f;
        this.f27679iIilII1 = 0.0f;
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        if (m7323il()) {
            return new ii1IlLLL.lLi1LL(getPopupContentView(), getAnimationDuration(), PopupAnimation.ScrollAlphaFromRight);
        }
        return new ii1IlLLL.lLi1LL(getPopupContentView(), getAnimationDuration(), PopupAnimation.ScrollAlphaFromLeft);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        this.f8059ill = iLil.f81441;
        int iILL = iLil.f8141l;
        if (iILL == 0) {
            iILL = lLi1LL.ILL(getContext(), 2.0f);
        }
        this.f8061 = iILL;
    }
}
