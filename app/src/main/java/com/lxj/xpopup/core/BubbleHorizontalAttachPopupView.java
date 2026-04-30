package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.BubbleLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BubbleHorizontalAttachPopupView extends BubbleAttachPopupView {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f27677iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f8097li11;

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8098ill;

        public IL1Iii(boolean z) {
            this.f8098ill = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            float measuredWidth;
            float fM7372ILl;
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView = BubbleHorizontalAttachPopupView.this;
            if (bubbleHorizontalAttachPopupView.popupInfo == null) {
                return;
            }
            if (this.f8098ill) {
                if (bubbleHorizontalAttachPopupView.f8082IIiI) {
                    fM7372ILl = (lLi1LL.m7372ILl(bubbleHorizontalAttachPopupView.getContext()) - BubbleHorizontalAttachPopupView.this.popupInfo.f8127L11I.x) + r2.f8089;
                } else {
                    fM7372ILl = ((lLi1LL.m7372ILl(bubbleHorizontalAttachPopupView.getContext()) - BubbleHorizontalAttachPopupView.this.popupInfo.f8127L11I.x) - r2.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f8089;
                }
                bubbleHorizontalAttachPopupView.f8097li11 = -fM7372ILl;
            } else {
                if (bubbleHorizontalAttachPopupView.ILL()) {
                    measuredWidth = (BubbleHorizontalAttachPopupView.this.popupInfo.f8127L11I.x - r1.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f8089;
                } else {
                    measuredWidth = BubbleHorizontalAttachPopupView.this.popupInfo.f8127L11I.x + r1.f8089;
                }
                bubbleHorizontalAttachPopupView.f8097li11 = measuredWidth;
            }
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView2 = BubbleHorizontalAttachPopupView.this;
            float measuredHeight = bubbleHorizontalAttachPopupView2.popupInfo.f8127L11I.y - (bubbleHorizontalAttachPopupView2.getPopupContentView().getMeasuredHeight() * 0.5f);
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView3 = BubbleHorizontalAttachPopupView.this;
            bubbleHorizontalAttachPopupView2.f27677iIilII1 = measuredHeight + bubbleHorizontalAttachPopupView3.f8087ill;
            bubbleHorizontalAttachPopupView3.m7321il();
        }
    }

    public class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f8101ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Rect f8102;

        public ILil(boolean z, Rect rect) {
            this.f8101ill = z;
            this.f8102 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8101ill) {
                BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView = BubbleHorizontalAttachPopupView.this;
                bubbleHorizontalAttachPopupView.f8097li11 = -(bubbleHorizontalAttachPopupView.f8082IIiI ? (lLi1LL.m7372ILl(bubbleHorizontalAttachPopupView.getContext()) - this.f8102.left) + BubbleHorizontalAttachPopupView.this.f8089 : ((lLi1LL.m7372ILl(bubbleHorizontalAttachPopupView.getContext()) - this.f8102.right) - BubbleHorizontalAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f8089);
            } else {
                BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView2 = BubbleHorizontalAttachPopupView.this;
                bubbleHorizontalAttachPopupView2.f8097li11 = bubbleHorizontalAttachPopupView2.ILL() ? (this.f8102.left - BubbleHorizontalAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - BubbleHorizontalAttachPopupView.this.f8089 : this.f8102.right + BubbleHorizontalAttachPopupView.this.f8089;
            }
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView3 = BubbleHorizontalAttachPopupView.this;
            Rect rect = this.f8102;
            float fHeight = rect.top + ((rect.height() - BubbleHorizontalAttachPopupView.this.getPopupContentView().getMeasuredHeight()) / 2.0f);
            BubbleHorizontalAttachPopupView bubbleHorizontalAttachPopupView4 = BubbleHorizontalAttachPopupView.this;
            bubbleHorizontalAttachPopupView3.f27677iIilII1 = fHeight + bubbleHorizontalAttachPopupView4.f8087ill;
            bubbleHorizontalAttachPopupView4.m7321il();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ILL() {
        return (this.f8082IIiI || this.popupInfo.f8134lIlii == PopupPosition.Left) && this.popupInfo.f8134lIlii != PopupPosition.Right;
    }

    @Override // com.lxj.xpopup.core.BubbleAttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        this.f8084L11.setLook(BubbleLayout.Look.LEFT);
        super.initPopupContent();
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        this.f8087ill = iLil.f81441;
        int iILL = iLil.f8141l;
        if (iILL == 0) {
            iILL = lLi1LL.ILL(getContext(), 2.0f);
        }
        this.f8089 = iILL;
    }

    public BubbleHorizontalAttachPopupView(@NonNull Context context) {
        super(context);
        this.f8097li11 = 0.0f;
        this.f27677iIilII1 = 0.0f;
    }

    @Override // com.lxj.xpopup.core.BubbleAttachPopupView
    public void Ilil() {
        int iM7372ILl;
        int i;
        float fM7372ILl;
        int i2;
        boolean zM7386lL = lLi1LL.m7386lL(getContext());
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        boolean z = false;
        if (iLil.f8127L11I != null) {
            PointF pointF = LlIILI.IL1Iii.f2078IiL;
            if (pointF != null) {
                iLil.f8127L11I = pointF;
            }
            iLil.f8127L11I.x -= getActivityContentLeft();
            if (this.popupInfo.f8127L11I.x > lLi1LL.m7372ILl(getContext()) / 2.0f) {
                z = true;
            }
            this.f8082IIiI = z;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (zM7386lL) {
                if (this.f8082IIiI) {
                    fM7372ILl = this.popupInfo.f8127L11I.x;
                } else {
                    fM7372ILl = lLi1LL.m7372ILl(getContext()) - this.popupInfo.f8127L11I.x;
                }
                i2 = this.f8081I1L11L;
            } else {
                if (this.f8082IIiI) {
                    fM7372ILl = this.popupInfo.f8127L11I.x;
                } else {
                    fM7372ILl = lLi1LL.m7372ILl(getContext()) - this.popupInfo.f8127L11I.x;
                }
                i2 = this.f8081I1L11L;
            }
            int i3 = (int) (fM7372ILl - i2);
            if (getPopupContentView().getMeasuredWidth() > i3) {
                layoutParams.width = Math.max(i3, getPopupWidth());
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new IL1Iii(zM7386lL));
            return;
        }
        Rect rectIL1Iii = iLil.IL1Iii();
        rectIL1Iii.left -= getActivityContentLeft();
        int activityContentLeft = rectIL1Iii.right - getActivityContentLeft();
        rectIL1Iii.right = activityContentLeft;
        if ((rectIL1Iii.left + activityContentLeft) / 2 > lLi1LL.m7372ILl(getContext()) / 2) {
            z = true;
        }
        this.f8082IIiI = z;
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (zM7386lL) {
            if (this.f8082IIiI) {
                iM7372ILl = rectIL1Iii.left;
            } else {
                iM7372ILl = lLi1LL.m7372ILl(getContext()) - rectIL1Iii.right;
            }
            i = this.f8081I1L11L;
        } else {
            if (this.f8082IIiI) {
                iM7372ILl = rectIL1Iii.left;
            } else {
                iM7372ILl = lLi1LL.m7372ILl(getContext()) - rectIL1Iii.right;
            }
            i = this.f8081I1L11L;
        }
        int i4 = iM7372ILl - i;
        if (getPopupContentView().getMeasuredWidth() > i4) {
            layoutParams2.width = Math.max(i4, getPopupWidth());
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new ILil(zM7386lL, rectIL1Iii));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m7321il() {
        if (ILL()) {
            this.f8084L11.setLook(BubbleLayout.Look.RIGHT);
        } else {
            this.f8084L11.setLook(BubbleLayout.Look.LEFT);
        }
        if (this.f8087ill == 0) {
            this.f8084L11.setLookPositionCenter(true);
        } else {
            this.f8084L11.setLookPosition(Math.max(0, (int) (((r0.getMeasuredHeight() / 2.0f) - this.f8087ill) - (this.f8084L11.f27748i1 / 2))));
        }
        this.f8084L11.invalidate();
        getPopupContentView().setTranslationX(this.f8097li11);
        getPopupContentView().setTranslationY(this.f27677iIilII1);
        m7318lLi1LL();
    }
}
