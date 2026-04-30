package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.BubbleLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class BubbleAttachPopupView extends BasePopupView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f8081I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f8082IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f8083ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BubbleLayout f8084L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f27676LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f8085LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f8086iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f8087ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f8088lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f8089;

    public class I1I implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8090ill;

        public I1I(boolean z) {
            this.f8090ill = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView bubbleAttachPopupView = BubbleAttachPopupView.this;
            com.lxj.xpopup.core.ILil iLil = bubbleAttachPopupView.popupInfo;
            if (iLil == null) {
                return;
            }
            if (iLil.f8133lIII) {
                bubbleAttachPopupView.f8088lliiI1 = (iLil.f8127L11I.x + bubbleAttachPopupView.f8089) - (bubbleAttachPopupView.getPopupContentView().getMeasuredWidth() / 2.0f);
            } else if (this.f8090ill) {
                bubbleAttachPopupView.f8088lliiI1 = -(((lLi1LL.m7372ILl(bubbleAttachPopupView.getContext()) - BubbleAttachPopupView.this.popupInfo.f8127L11I.x) - r2.f8089) - (r2.getPopupContentView().getMeasuredWidth() / 2.0f));
            } else {
                bubbleAttachPopupView.f8088lliiI1 = ((iLil.f8127L11I.x + bubbleAttachPopupView.f8089) - bubbleAttachPopupView.getPopupContentView().getMeasuredWidth()) + BubbleAttachPopupView.this.f8084L11.getShadowRadius();
            }
            if (BubbleAttachPopupView.this.m7317iILLL1()) {
                BubbleAttachPopupView bubbleAttachPopupView2 = BubbleAttachPopupView.this;
                bubbleAttachPopupView2.f27676LLL = (bubbleAttachPopupView2.popupInfo.f8127L11I.y - bubbleAttachPopupView2.getPopupContentView().getMeasuredHeight()) - BubbleAttachPopupView.this.f8087ill;
            } else {
                BubbleAttachPopupView bubbleAttachPopupView3 = BubbleAttachPopupView.this;
                bubbleAttachPopupView3.f27676LLL = bubbleAttachPopupView3.popupInfo.f8127L11I.y + bubbleAttachPopupView3.f8087ill;
            }
            BubbleAttachPopupView bubbleAttachPopupView4 = BubbleAttachPopupView.this;
            if (bubbleAttachPopupView4.popupInfo.f8133lIII) {
                bubbleAttachPopupView4.f8084L11.setLookPositionCenter(true);
            } else if (bubbleAttachPopupView4.m7317iILLL1()) {
                BubbleAttachPopupView.this.f8084L11.setLook(BubbleLayout.Look.BOTTOM);
            } else {
                BubbleAttachPopupView.this.f8084L11.setLook(BubbleLayout.Look.TOP);
            }
            BubbleAttachPopupView bubbleAttachPopupView5 = BubbleAttachPopupView.this;
            bubbleAttachPopupView5.f8084L11.setLookPosition(Math.max(0, (int) (((bubbleAttachPopupView5.popupInfo.f8127L11I.x - bubbleAttachPopupView5.f8089) - bubbleAttachPopupView5.f8088lliiI1) - (r1.f27750iIilII1 / 2))));
            BubbleAttachPopupView.this.f8084L11.invalidate();
            BubbleAttachPopupView.this.getPopupContentView().setTranslationX(BubbleAttachPopupView.this.f8088lliiI1);
            BubbleAttachPopupView.this.getPopupContentView().setTranslationY(BubbleAttachPopupView.this.f27676LLL);
            BubbleAttachPopupView.this.m7318lLi1LL();
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView.this.Ilil();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView.this.Ilil();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BubbleAttachPopupView$I丨L, reason: invalid class name */
    public class IL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Rect f8095ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8096;

        public IL(Rect rect, boolean z) {
            this.f8095ill = rect;
            this.f8096 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleAttachPopupView bubbleAttachPopupView = BubbleAttachPopupView.this;
            com.lxj.xpopup.core.ILil iLil = bubbleAttachPopupView.popupInfo;
            if (iLil == null) {
                return;
            }
            if (iLil.f8133lIII) {
                Rect rect = this.f8095ill;
                bubbleAttachPopupView.f8088lliiI1 = (((rect.left + rect.right) / 2.0f) + bubbleAttachPopupView.f8089) - (bubbleAttachPopupView.getPopupContentView().getMeasuredWidth() / 2.0f);
            } else if (this.f8096) {
                if (bubbleAttachPopupView.f8082IIiI) {
                    int iM7372ILl = lLi1LL.m7372ILl(bubbleAttachPopupView.getContext()) - this.f8095ill.right;
                    BubbleAttachPopupView bubbleAttachPopupView2 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView.f8088lliiI1 = -((iM7372ILl - bubbleAttachPopupView2.f8089) - bubbleAttachPopupView2.f8084L11.getShadowRadius());
                } else {
                    int iM7372ILl2 = lLi1LL.m7372ILl(bubbleAttachPopupView.getContext()) - this.f8095ill.left;
                    BubbleAttachPopupView bubbleAttachPopupView3 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView.f8088lliiI1 = -(((iM7372ILl2 + bubbleAttachPopupView3.f8089) + bubbleAttachPopupView3.f8084L11.getShadowRadius()) - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth());
                }
            } else if (bubbleAttachPopupView.f8082IIiI) {
                bubbleAttachPopupView.f8088lliiI1 = ((this.f8095ill.right + bubbleAttachPopupView.f8089) - bubbleAttachPopupView.getPopupContentView().getMeasuredWidth()) + BubbleAttachPopupView.this.f8084L11.getShadowRadius();
            } else {
                bubbleAttachPopupView.f8088lliiI1 = (this.f8095ill.left + bubbleAttachPopupView.f8089) - bubbleAttachPopupView.f8084L11.getShadowRadius();
            }
            if (BubbleAttachPopupView.this.m7317iILLL1()) {
                BubbleAttachPopupView.this.f27676LLL = (this.f8095ill.top - r0.getPopupContentView().getMeasuredHeight()) - BubbleAttachPopupView.this.f8087ill;
            } else {
                BubbleAttachPopupView.this.f27676LLL = this.f8095ill.bottom + r0.f8087ill;
            }
            if (BubbleAttachPopupView.this.m7317iILLL1()) {
                BubbleAttachPopupView.this.f8084L11.setLook(BubbleLayout.Look.BOTTOM);
            } else {
                BubbleAttachPopupView.this.f8084L11.setLook(BubbleLayout.Look.TOP);
            }
            BubbleAttachPopupView bubbleAttachPopupView4 = BubbleAttachPopupView.this;
            if (bubbleAttachPopupView4.popupInfo.f8133lIII) {
                bubbleAttachPopupView4.f8084L11.setLookPositionCenter(true);
            } else if (!this.f8096) {
                BubbleLayout bubbleLayout = bubbleAttachPopupView4.f8084L11;
                Rect rect2 = this.f8095ill;
                bubbleLayout.setLookPosition(Math.max(0, (int) (((rect2.right - (rect2.width() / 2)) - BubbleAttachPopupView.this.f8088lliiI1) - (r3.f8084L11.f27750iIilII1 / 2))));
            } else if (bubbleAttachPopupView4.f8082IIiI) {
                BubbleLayout bubbleLayout2 = bubbleAttachPopupView4.f8084L11;
                float fWidth = (-bubbleAttachPopupView4.f8088lliiI1) - (this.f8095ill.width() / 2);
                BubbleAttachPopupView bubbleAttachPopupView5 = BubbleAttachPopupView.this;
                bubbleLayout2.setLookPosition(Math.max(0, (int) ((fWidth - bubbleAttachPopupView5.f8089) + (bubbleAttachPopupView5.f8084L11.f27750iIilII1 / 2))));
            } else {
                BubbleLayout bubbleLayout3 = bubbleAttachPopupView4.f8084L11;
                int iWidth = this.f8095ill.width() / 2;
                BubbleAttachPopupView bubbleAttachPopupView6 = BubbleAttachPopupView.this;
                bubbleLayout3.setLookPosition(Math.max(0, (iWidth - bubbleAttachPopupView6.f8089) + (bubbleAttachPopupView6.f8084L11.f27750iIilII1 / 2)));
            }
            BubbleAttachPopupView.this.f8084L11.invalidate();
            BubbleAttachPopupView.this.getPopupContentView().setTranslationX(BubbleAttachPopupView.this.f8088lliiI1);
            BubbleAttachPopupView.this.getPopupContentView().setTranslationY(BubbleAttachPopupView.this.f27676LLL);
            BubbleAttachPopupView.this.m7318lLi1LL();
        }
    }

    public void Ilil() {
        int iM7383llL1ii;
        int i;
        float fM7383llL1ii;
        int i2;
        if (this.popupInfo == null) {
            return;
        }
        this.f8086iI1iI = lLi1LL.m7380lIiI(getContext()) - this.f8081I1L11L;
        boolean zM7386lL = lLi1LL.m7386lL(getContext());
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil.f8127L11I != null) {
            PointF pointF = LlIILI.IL1Iii.f2078IiL;
            if (pointF != null) {
                iLil.f8127L11I = pointF;
            }
            iLil.f8127L11I.x -= getActivityContentLeft();
            float f = this.popupInfo.f8127L11I.y;
            this.f8083ILLIi = f;
            if (f + getPopupContentView().getMeasuredHeight() > this.f8086iI1iI) {
                this.f8085LlIl = this.popupInfo.f8127L11I.y > ((float) lLi1LL.m7383llL1ii(getContext())) / 2.0f;
            } else {
                this.f8085LlIl = false;
            }
            this.f8082IIiI = this.popupInfo.f8127L11I.x > ((float) lLi1LL.m7372ILl(getContext())) / 2.0f;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (m7317iILLL1()) {
                fM7383llL1ii = this.popupInfo.f8127L11I.y - getStatusBarHeight();
                i2 = this.f8081I1L11L;
            } else {
                fM7383llL1ii = lLi1LL.m7383llL1ii(getContext()) - this.popupInfo.f8127L11I.y;
                i2 = this.f8081I1L11L;
            }
            int i3 = (int) (fM7383llL1ii - i2);
            int iM7372ILl = (int) ((this.f8082IIiI ? this.popupInfo.f8127L11I.x : lLi1LL.m7372ILl(getContext()) - this.popupInfo.f8127L11I.x) - this.f8081I1L11L);
            if (getPopupContentView().getMeasuredHeight() > i3) {
                layoutParams.height = i3;
            }
            if (getPopupContentView().getMeasuredWidth() > iM7372ILl) {
                layoutParams.width = iM7372ILl;
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new I1I(zM7386lL));
            return;
        }
        Rect rectIL1Iii = iLil.IL1Iii();
        rectIL1Iii.left -= getActivityContentLeft();
        int activityContentLeft = rectIL1Iii.right - getActivityContentLeft();
        rectIL1Iii.right = activityContentLeft;
        int i4 = (rectIL1Iii.left + activityContentLeft) / 2;
        boolean z = ((float) (rectIL1Iii.bottom + getPopupContentView().getMeasuredHeight())) > this.f8086iI1iI;
        this.f8083ILLIi = (rectIL1Iii.top + rectIL1Iii.bottom) / 2.0f;
        if (z) {
            this.f8085LlIl = true;
        } else {
            this.f8085LlIl = false;
        }
        this.f8082IIiI = i4 > lLi1LL.m7372ILl(getContext()) / 2;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (m7317iILLL1()) {
            iM7383llL1ii = rectIL1Iii.top - getStatusBarHeight();
            i = this.f8081I1L11L;
        } else {
            iM7383llL1ii = lLi1LL.m7383llL1ii(getContext()) - rectIL1Iii.bottom;
            i = this.f8081I1L11L;
        }
        int i5 = iM7383llL1ii - i;
        int iM7372ILl2 = (this.f8082IIiI ? rectIL1Iii.right : lLi1LL.m7372ILl(getContext()) - rectIL1Iii.left) - this.f8081I1L11L;
        if (getPopupContentView().getMeasuredHeight() > i5) {
            layoutParams2.height = i5;
        }
        if (getPopupContentView().getMeasuredWidth() > iM7372ILl2) {
            layoutParams2.width = iM7372ILl2;
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new IL(rectIL1Iii, zM7386lL));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_bubble_attach_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new ii1IlLLL.IL(getPopupContentView(), getAnimationDuration(), PopupAnimation.ScaleAlphaFromCenter);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m7317iILLL1() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        return iLil.f8118IIi ? this.f8083ILLIi > ((float) (lLi1LL.m7380lIiI(getContext()) / 2)) : (this.f8085LlIl || iLil.f8134lIlii == PopupPosition.Top) && iLil.f8134lIlii != PopupPosition.Bottom;
    }

    public BubbleAttachPopupView(@NonNull Context context) {
        super(context);
        this.f8087ill = 0;
        this.f8089 = 0;
        this.f8088lliiI1 = 0.0f;
        this.f27676LLL = 0.0f;
        this.f8086iI1iI = lLi1LL.m7380lIiI(getContext());
        this.f8081I1L11L = lLi1LL.ILL(getContext(), 10.0f);
        this.f8083ILLIi = 0.0f;
        this.f8084L11 = (BubbleLayout) findViewById(R$id.bubbleContainer);
    }

    public void addInnerContent() {
        this.f8084L11.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f8084L11, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doMeasure() {
        super.doMeasure();
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new ILil());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        if (this.f8084L11.getChildCount() == 0) {
            addInnerContent();
        }
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil.f8136lLi1LL == null && iLil.f8127L11I == null) {
            throw new IllegalArgumentException("atView() or watchView() must be called for BubbleAttachPopupView before show()！");
        }
        this.f8084L11.setElevation(lLi1LL.ILL(getContext(), 10.0f));
        this.f8084L11.setShadowRadius(lLi1LL.ILL(getContext(), 0.0f));
        com.lxj.xpopup.core.ILil iLil2 = this.popupInfo;
        this.f8087ill = iLil2.f81441;
        this.f8089 = iLil2.f8141l;
        lLi1LL.Ilil((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new IL1Iii());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m7318lLi1LL() {
        initAnimator();
        doShowAnimation();
        doAfterShow();
    }
}
