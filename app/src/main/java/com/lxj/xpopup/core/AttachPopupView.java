package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AttachPopupView extends BasePopupView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f8053I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f8054IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f8055ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public FrameLayout f8056L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f27671LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f8057LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f8058iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f8059ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f8060lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f8061;

    public class I1I implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8062ill;

        public I1I(boolean z) {
            this.f8062ill = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM7372ILl;
            AttachPopupView attachPopupView = AttachPopupView.this;
            com.lxj.xpopup.core.ILil iLil = attachPopupView.popupInfo;
            if (iLil == null) {
                return;
            }
            if (this.f8062ill) {
                if (attachPopupView.f8054IIiI) {
                    fM7372ILl = ((lLi1LL.m7372ILl(attachPopupView.getContext()) - AttachPopupView.this.popupInfo.f8127L11I.x) - r2.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f8061;
                } else {
                    fM7372ILl = (lLi1LL.m7372ILl(attachPopupView.getContext()) - AttachPopupView.this.popupInfo.f8127L11I.x) + r2.f8061;
                }
                attachPopupView.f8060lliiI1 = -fM7372ILl;
            } else {
                boolean z = attachPopupView.f8054IIiI;
                float f = iLil.f8127L11I.x;
                attachPopupView.f8060lliiI1 = z ? f + attachPopupView.f8061 : (f - attachPopupView.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f8061;
            }
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            if (attachPopupView2.popupInfo.f8133lIII) {
                if (attachPopupView2.f8054IIiI) {
                    if (this.f8062ill) {
                        attachPopupView2.f8060lliiI1 += attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                    } else {
                        attachPopupView2.f8060lliiI1 -= attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                    }
                } else if (this.f8062ill) {
                    attachPopupView2.f8060lliiI1 -= attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                } else {
                    attachPopupView2.f8060lliiI1 += attachPopupView2.getPopupContentView().getMeasuredWidth() / 2.0f;
                }
            }
            if (AttachPopupView.this.m7313IiL()) {
                AttachPopupView attachPopupView3 = AttachPopupView.this;
                attachPopupView3.f27671LLL = (attachPopupView3.popupInfo.f8127L11I.y - attachPopupView3.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f8059ill;
            } else {
                AttachPopupView attachPopupView4 = AttachPopupView.this;
                attachPopupView4.f27671LLL = attachPopupView4.popupInfo.f8127L11I.y + attachPopupView4.f8059ill;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f8060lliiI1);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f27671LLL);
            AttachPopupView.this.m7314iILLL1();
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.mo7315lLi1LL();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.mo7315lLi1LL();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.AttachPopupView$I丨L, reason: invalid class name */
    public class IL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8067ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Rect f8068;

        public IL(boolean z, Rect rect) {
            this.f8067ill = z;
            this.f8068 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView = AttachPopupView.this;
            if (attachPopupView.popupInfo == null) {
                return;
            }
            if (this.f8067ill) {
                attachPopupView.f8060lliiI1 = -(attachPopupView.f8054IIiI ? ((lLi1LL.m7372ILl(attachPopupView.getContext()) - this.f8068.left) - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f8061 : (lLi1LL.m7372ILl(attachPopupView.getContext()) - this.f8068.right) + AttachPopupView.this.f8061);
            } else {
                attachPopupView.f8060lliiI1 = attachPopupView.f8054IIiI ? this.f8068.left + attachPopupView.f8061 : (this.f8068.right - attachPopupView.getPopupContentView().getMeasuredWidth()) - AttachPopupView.this.f8061;
            }
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            if (attachPopupView2.popupInfo.f8133lIII) {
                if (attachPopupView2.f8054IIiI) {
                    if (this.f8067ill) {
                        attachPopupView2.f8060lliiI1 -= (this.f8068.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    } else {
                        attachPopupView2.f8060lliiI1 += (this.f8068.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    }
                } else if (this.f8067ill) {
                    attachPopupView2.f8060lliiI1 += (this.f8068.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                } else {
                    attachPopupView2.f8060lliiI1 -= (this.f8068.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                }
            }
            if (AttachPopupView.this.m7313IiL()) {
                AttachPopupView.this.f27671LLL = (this.f8068.top - r0.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f8059ill;
            } else {
                AttachPopupView.this.f27671LLL = this.f8068.bottom + r0.f8059ill;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f8060lliiI1);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f27671LLL);
            AttachPopupView.this.m7314iILLL1();
        }
    }

    public void Ilil() {
        Drawable.ConstantState constantState;
        if (this.isCreated) {
            return;
        }
        if (getPopupImplView().getBackground() != null && (constantState = getPopupImplView().getBackground().getConstantState()) != null) {
            this.f8056L11.setBackground(constantState.newDrawable(getResources()));
            getPopupImplView().setBackground(null);
        }
        this.f8056L11.setElevation(lLi1LL.ILL(getContext(), 10.0f));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m7313IiL() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        return iLil.f8118IIi ? this.f8055ILLIi > ((float) (lLi1LL.m7380lIiI(getContext()) / 2)) : (this.f8057LlIl || iLil.f8134lIlii == PopupPosition.Top) && iLil.f8134lIlii != PopupPosition.Bottom;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo7315lLi1LL() {
        if (this.popupInfo == null) {
            return;
        }
        int navBarHeight = getNavBarHeight();
        this.f8058iI1iI = (lLi1LL.m7380lIiI(getContext()) - this.f8053I1L11L) - navBarHeight;
        boolean zM7386lL = lLi1LL.m7386lL(getContext());
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil.f8127L11I != null) {
            PointF pointF = LlIILI.IL1Iii.f2078IiL;
            if (pointF != null) {
                iLil.f8127L11I = pointF;
            }
            iLil.f8127L11I.x -= getActivityContentLeft();
            float f = this.popupInfo.f8127L11I.y;
            this.f8055ILLIi = f;
            if (f + getPopupContentView().getMeasuredHeight() > this.f8058iI1iI) {
                this.f8057LlIl = this.popupInfo.f8127L11I.y > ((float) lLi1LL.m7383llL1ii(getContext())) / 2.0f;
            } else {
                this.f8057LlIl = false;
            }
            this.f8054IIiI = this.popupInfo.f8127L11I.x < ((float) lLi1LL.m7372ILl(getContext())) / 2.0f;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            int statusBarHeight = (int) (m7313IiL() ? (this.popupInfo.f8127L11I.y - getStatusBarHeight()) - this.f8053I1L11L : ((lLi1LL.m7383llL1ii(getContext()) - this.popupInfo.f8127L11I.y) - this.f8053I1L11L) - navBarHeight);
            int iM7372ILl = (int) ((this.f8054IIiI ? lLi1LL.m7372ILl(getContext()) - this.popupInfo.f8127L11I.x : this.popupInfo.f8127L11I.x) - this.f8053I1L11L);
            if (getPopupContentView().getMeasuredHeight() > statusBarHeight) {
                layoutParams.height = statusBarHeight;
            }
            if (getPopupContentView().getMeasuredWidth() > iM7372ILl) {
                layoutParams.width = Math.max(iM7372ILl, getPopupWidth());
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new I1I(zM7386lL));
            return;
        }
        Rect rectIL1Iii = iLil.IL1Iii();
        rectIL1Iii.left -= getActivityContentLeft();
        int activityContentLeft = rectIL1Iii.right - getActivityContentLeft();
        rectIL1Iii.right = activityContentLeft;
        int i = (rectIL1Iii.left + activityContentLeft) / 2;
        boolean z = ((float) (rectIL1Iii.bottom + getPopupContentView().getMeasuredHeight())) > this.f8058iI1iI;
        int i2 = rectIL1Iii.top;
        this.f8055ILLIi = (rectIL1Iii.bottom + i2) / 2.0f;
        if (z) {
            int statusBarHeight2 = (i2 - getStatusBarHeight()) - this.f8053I1L11L;
            if (getPopupContentView().getMeasuredHeight() > statusBarHeight2) {
                this.f8057LlIl = ((float) statusBarHeight2) > this.f8058iI1iI - ((float) rectIL1Iii.bottom);
            } else {
                this.f8057LlIl = true;
            }
        } else {
            this.f8057LlIl = false;
        }
        this.f8054IIiI = i < lLi1LL.m7372ILl(getContext()) / 2;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        int statusBarHeight3 = m7313IiL() ? (rectIL1Iii.top - getStatusBarHeight()) - this.f8053I1L11L : ((lLi1LL.m7383llL1ii(getContext()) - rectIL1Iii.bottom) - this.f8053I1L11L) - navBarHeight;
        int iM7372ILl2 = (this.f8054IIiI ? lLi1LL.m7372ILl(getContext()) - rectIL1Iii.left : rectIL1Iii.right) - this.f8053I1L11L;
        if (getPopupContentView().getMeasuredHeight() > statusBarHeight3) {
            layoutParams2.height = statusBarHeight3;
        }
        if (getPopupContentView().getMeasuredWidth() > iM7372ILl2) {
            layoutParams2.width = Math.max(iM7372ILl2, getPopupWidth());
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new IL(zM7386lL, rectIL1Iii));
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.f8059ill = 0;
        this.f8061 = 0;
        this.f8060lliiI1 = 0.0f;
        this.f27671LLL = 0.0f;
        this.f8058iI1iI = lLi1LL.m7380lIiI(getContext());
        this.f8053I1L11L = lLi1LL.ILL(getContext(), 10.0f);
        this.f8055ILLIi = 0.0f;
        this.f8056L11 = (FrameLayout) findViewById(R$id.attachPopupContainer);
    }

    public void addInnerContent() {
        this.f8056L11.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f8056L11, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doMeasure() {
        super.doMeasure();
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new ILil());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        PopupAnimation popupAnimation;
        PopupAnimation popupAnimation2;
        if (m7313IiL()) {
            View popupContentView = getPopupContentView();
            int animationDuration = getAnimationDuration();
            if (this.f8054IIiI) {
                popupAnimation2 = PopupAnimation.ScrollAlphaFromLeftBottom;
            } else {
                popupAnimation2 = PopupAnimation.ScrollAlphaFromRightBottom;
            }
            return new ii1IlLLL.lLi1LL(popupContentView, animationDuration, popupAnimation2);
        }
        View popupContentView2 = getPopupContentView();
        int animationDuration2 = getAnimationDuration();
        if (this.f8054IIiI) {
            popupAnimation = PopupAnimation.ScrollAlphaFromLeftTop;
        } else {
            popupAnimation = PopupAnimation.ScrollAlphaFromRightTop;
        }
        return new ii1IlLLL.lLi1LL(popupContentView2, animationDuration2, popupAnimation);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7314iILLL1() {
        initAnimator();
        doShowAnimation();
        doAfterShow();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        if (this.f8056L11.getChildCount() == 0) {
            addInnerContent();
        }
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil.f8136lLi1LL == null && iLil.f8127L11I == null) {
            throw new IllegalArgumentException("atView() or watchView() must be called for AttachPopupView before show()！");
        }
        this.f8059ill = iLil.f81441;
        int i = iLil.f8141l;
        this.f8061 = i;
        this.f8056L11.setTranslationX(i);
        this.f8056L11.setTranslationY(this.popupInfo.f81441);
        Ilil();
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new IL1Iii());
    }
}
