package com.lxj.xpopup.core;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.util.KeyboardUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class BasePopupView extends FrameLayout implements LifecycleObserver, LifecycleOwner, ViewCompat.OnUnhandledKeyEventListenerCompat {
    protected ii1IlLLL.IL1Iii blurAnimator;
    public com.lxj.xpopup.core.IL1Iii dialog;
    Runnable dismissWithRunnable;
    protected Runnable doAfterDismissTask;
    protected Runnable doAfterShowTask;
    protected Handler handler;
    private boolean hasModifySoftMode;
    public boolean hasMoveUp;
    private final Runnable initTask;
    protected boolean isCreated;
    protected LifecycleRegistry lifecycleRegistry;
    protected ii1IlLLL.I1I popupContentAnimator;
    public com.lxj.xpopup.core.ILil popupInfo;
    public PopupStatus popupStatus;
    private int preSoftMode;
    protected ii1IlLLL.iILLL1 shadowBgAnimator;
    private lIiI showSoftInputTask;
    private final int touchSlop;
    private float x;
    private float y;

    public class I1I implements KeyboardUtils.ILil {

        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.lxj.xpopup.util.lLi1LL.llliI(BasePopupView.this);
            }
        }

        public I1I() {
        }

        @Override // com.lxj.xpopup.util.KeyboardUtils.ILil
        public void IL1Iii(int i) {
            p131iI1II.lLi1LL lli1ll;
            BasePopupView.this.onKeyboardHeightChange(i);
            BasePopupView basePopupView = BasePopupView.this;
            com.lxj.xpopup.core.ILil iLil = basePopupView.popupInfo;
            if (iLil != null && (lli1ll = iLil.f27690LlLI1) != null) {
                lli1ll.onKeyBoardStateChanged(basePopupView, i);
            }
            if (i == 0) {
                BasePopupView.this.post(new IL1Iii());
                BasePopupView.this.hasMoveUp = false;
                return;
            }
            BasePopupView basePopupView2 = BasePopupView.this;
            if ((basePopupView2 instanceof PartShadowPopupView) && basePopupView2.popupStatus == PopupStatus.Showing) {
                return;
            }
            com.lxj.xpopup.util.lLi1LL.m7387l(i, basePopupView2);
            BasePopupView.this.hasMoveUp = true;
        }
    }

    public class ILL implements Runnable {
        public ILL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.popupStatus = PopupStatus.Dismiss;
            basePopupView.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            com.lxj.xpopup.core.ILil iLil = BasePopupView.this.popupInfo;
            if (iLil == null) {
                return;
            }
            if (iLil.f27689Lil.booleanValue()) {
                BasePopupView basePopupView2 = BasePopupView.this;
                if (basePopupView2 instanceof PartShadowPopupView) {
                    KeyboardUtils.I1I(basePopupView2);
                }
            }
            BasePopupView.this.onDismiss();
            LlIILI.IL1Iii.f2078IiL = null;
            BasePopupView basePopupView3 = BasePopupView.this;
            p131iI1II.lLi1LL lli1ll = basePopupView3.popupInfo.f27690LlLI1;
            if (lli1ll != null) {
                lli1ll.onDismiss(basePopupView3);
            }
            Runnable runnable = BasePopupView.this.dismissWithRunnable;
            if (runnable != null) {
                runnable.run();
                BasePopupView.this.dismissWithRunnable = null;
            }
            BasePopupView basePopupView4 = BasePopupView.this;
            com.lxj.xpopup.core.ILil iLil2 = basePopupView4.popupInfo;
            if (iLil2.f27687LL1IL && iLil2.f8123LIll && basePopupView4.getWindowDecorView() != null && (viewFindViewById = BasePopupView.this.getWindowDecorView().findViewById(R.id.content)) != null) {
                viewFindViewById.setFocusable(true);
                viewFindViewById.setFocusableInTouchMode(true);
            }
            BasePopupView.this.m7316IL();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.ILil();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$I丨L, reason: invalid class name */
    public class IL implements Runnable {
        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.doMeasure();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$I丨iL, reason: invalid class name */
    public class IiL implements Runnable {
        public IiL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p131iI1II.lLi1LL lli1ll;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.popupStatus = PopupStatus.Show;
            basePopupView.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            BasePopupView.this.onShow();
            BasePopupView basePopupView2 = BasePopupView.this;
            if (basePopupView2 instanceof FullScreenPopupView) {
                basePopupView2.focusAndProcessBackPress();
            }
            BasePopupView basePopupView3 = BasePopupView.this;
            com.lxj.xpopup.core.ILil iLil = basePopupView3.popupInfo;
            if (iLil != null && (lli1ll = iLil.f27690LlLI1) != null) {
                lli1ll.onShow(basePopupView3);
            }
            if (BasePopupView.this.getHostWindow() == null || com.lxj.xpopup.util.lLi1LL.Lil(BasePopupView.this.getHostWindow()) <= 0) {
                return;
            }
            BasePopupView basePopupView4 = BasePopupView.this;
            if (basePopupView4.hasMoveUp) {
                return;
            }
            com.lxj.xpopup.util.lLi1LL.m7387l(com.lxj.xpopup.util.lLi1LL.Lil(basePopupView4.getHostWindow()), BasePopupView.this);
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$Ll丨1, reason: invalid class name */
    public class Ll1 implements View.OnKeyListener {
        public Ll1() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            return BasePopupView.this.processKeyEvent(i, keyEvent);
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements Runnable {
        public L11I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.delayDismiss(r0.getAnimationDuration() + 50);
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {
        public iILLL1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p131iI1II.lLi1LL lli1ll;
            if (BasePopupView.this.getHostWindow() == null) {
                return;
            }
            BasePopupView basePopupView = BasePopupView.this;
            com.lxj.xpopup.core.ILil iLil = basePopupView.popupInfo;
            if (iLil != null && (lli1ll = iLil.f27690LlLI1) != null) {
                lli1ll.beforeShow(basePopupView);
            }
            BasePopupView.this.beforeShow();
            BasePopupView.this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
            BasePopupView basePopupView2 = BasePopupView.this;
            if (!(basePopupView2 instanceof FullScreenPopupView)) {
                basePopupView2.focusAndProcessBackPress();
            }
            BasePopupView basePopupView3 = BasePopupView.this;
            if ((basePopupView3 instanceof AttachPopupView) || (basePopupView3 instanceof BubbleAttachPopupView) || (basePopupView3 instanceof PositionPopupView) || (basePopupView3 instanceof PartShadowPopupView)) {
                return;
            }
            basePopupView3.initAnimator();
            BasePopupView.this.doShowAnimation();
            BasePopupView.this.doAfterShow();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$lIi丨I, reason: invalid class name */
    public static class lIiI implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public View f8077ill;

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f8077ill;
            if (view != null) {
                KeyboardUtils.m7355lLi1LL(view);
            }
        }

        public lIiI(View view) {
            this.f8077ill = view;
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {
        public lLi1LL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.doMeasure();
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.core.BasePopupView$丨il, reason: invalid class name and case insensitive filesystem */
    public class RunnableC2530il implements Runnable {
        public RunnableC2530il() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.dismiss();
        }
    }

    public void applyDarkTheme() {
    }

    public void applyLightTheme() {
    }

    public void beforeDismiss() {
    }

    public void beforeShow() {
    }

    public int getActivityContentLeft() {
        return 0;
    }

    public int getImplLayoutId() {
        return -1;
    }

    public abstract int getInnerLayoutId();

    public List<String> getInternalFragmentNames() {
        return null;
    }

    public ii1IlLLL.I1I getPopupAnimator() {
        return null;
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public void initPopupContent() {
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onCreate() {
    }

    public void onDismiss() {
    }

    public void onKeyboardHeightChange(int i) {
    }

    public void onShow() {
    }

    public boolean processKeyEvent(int i, KeyEvent keyEvent) {
        p131iI1II.lLi1LL lli1ll;
        if (i != 4 || keyEvent.getAction() != 1 || this.popupInfo == null) {
            return false;
        }
        if (!onBackPressed() && this.popupInfo.f27683IL1Iii.booleanValue() && ((lli1ll = this.popupInfo.f27690LlLI1) == null || !lli1ll.onBackPressed(this))) {
            dismissOrHideSoftInput();
        }
        return true;
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27673IL1Iii;

        static {
            int[] iArr = new int[PopupAnimation.values().length];
            f27673IL1Iii = iArr;
            try {
                iArr[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateFromLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateFromTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateFromRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f27673IL1Iii[PopupAnimation.TranslateFromBottom.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f27673IL1Iii[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f27673IL1Iii[PopupAnimation.NoAnimation.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public final void I1I(MotionEvent motionEvent) {
        ArrayList arrayList = this.popupInfo.f8116IIiI;
        if (arrayList == null || arrayList.size() <= 0) {
            dismiss();
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (com.lxj.xpopup.util.lLi1LL.I11li1(motionEvent.getX(), motionEvent.getY(), (Rect) it.next())) {
                return;
            }
        }
        dismiss();
    }

    public final void ILil() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            throw new IllegalArgumentException("如果弹窗对象是复用的，则不要设置isDestroyOnDismiss(true)");
        }
        Lifecycle lifecycle = iLil.f8137lliiI1;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        } else if (getContext() instanceof FragmentActivity) {
            ((FragmentActivity) getContext()).getLifecycle().addObserver(this);
        }
        doMeasure();
        if (this.popupInfo.f8123LIll) {
            ViewGroup viewGroup = (ViewGroup) getActivity().getWindow().getDecorView();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            viewGroup.addView(this, getLayoutParams());
        } else {
            if (this.dialog == null) {
                this.dialog = new com.lxj.xpopup.core.IL1Iii(getContext()).m7324IL(this);
            }
            Activity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !this.dialog.isShowing()) {
                this.dialog.show();
            }
        }
        KeyboardUtils.m7353IL(getHostWindow(), this, new I1I());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m7316IL() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null || !iLil.f8123LIll) {
            com.lxj.xpopup.core.IL1Iii iL1Iii = this.dialog;
            if (iL1Iii != null) {
                iL1Iii.dismiss();
                return;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    public void delayDismiss(long j) {
        if (j < 0) {
            j = 0;
        }
        this.handler.postDelayed(new RunnableC2530il(), j);
    }

    public void delayDismissWith(long j, Runnable runnable) {
        this.dismissWithRunnable = runnable;
        delayDismiss(j);
    }

    public void dismiss() {
        p131iI1II.lLi1LL lli1ll;
        this.handler.removeCallbacks(this.initTask);
        PopupStatus popupStatus = this.popupStatus;
        PopupStatus popupStatus2 = PopupStatus.Dismissing;
        if (popupStatus == popupStatus2 || popupStatus == PopupStatus.Dismiss) {
            return;
        }
        this.popupStatus = popupStatus2;
        clearFocus();
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null && (lli1ll = iLil.f27690LlLI1) != null) {
            lli1ll.beforeDismiss(this);
        }
        beforeDismiss();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        doDismissAnimation();
        doAfterDismiss();
    }

    public void dismissWith(Runnable runnable) {
        this.dismissWithRunnable = runnable;
        dismiss();
    }

    public void doAfterDismiss() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null && iLil.f27689Lil.booleanValue() && !(this instanceof PartShadowPopupView)) {
            KeyboardUtils.I1I(this);
        }
        this.handler.removeCallbacks(this.doAfterDismissTask);
        this.handler.postDelayed(this.doAfterDismissTask, getAnimationDuration());
    }

    public void doAfterShow() {
        this.handler.removeCallbacks(this.doAfterShowTask);
        this.handler.postDelayed(this.doAfterShowTask, getAnimationDuration());
    }

    public void doDismissAnimation() {
        ii1IlLLL.IL1Iii iL1Iii;
        ii1IlLLL.iILLL1 iilll1;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (iLil.f8119IL.booleanValue() && !this.popupInfo.f27686Ilil.booleanValue() && (iilll1 = this.shadowBgAnimator) != null) {
            iilll1.IL1Iii();
        } else if (this.popupInfo.f27686Ilil.booleanValue() && (iL1Iii = this.blurAnimator) != null) {
            iL1Iii.IL1Iii();
        }
        ii1IlLLL.I1I i1i = this.popupContentAnimator;
        if (i1i != null) {
            i1i.IL1Iii();
        }
    }

    public void doShowAnimation() {
        ii1IlLLL.IL1Iii iL1Iii;
        ii1IlLLL.iILLL1 iilll1;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return;
        }
        if (iLil.f8119IL.booleanValue() && !this.popupInfo.f27686Ilil.booleanValue() && (iilll1 = this.shadowBgAnimator) != null) {
            iilll1.ILil();
        } else if (this.popupInfo.f27686Ilil.booleanValue() && (iL1Iii = this.blurAnimator) != null) {
            iL1Iii.ILil();
        }
        ii1IlLLL.I1I i1i = this.popupContentAnimator;
        if (i1i != null) {
            i1i.ILil();
        }
    }

    public void focusAndProcessBackPress() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null || !iLil.f27687LL1IL) {
            return;
        }
        setFocusableInTouchMode(true);
        setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            addOnUnhandledKeyListener(this);
        } else {
            setOnKeyListener(new Ll1());
        }
        ArrayList arrayList = new ArrayList();
        com.lxj.xpopup.util.lLi1LL.m7376Ll1(arrayList, (ViewGroup) getPopupContentView());
        if (arrayList.size() <= 0) {
            if (this.popupInfo.f27689Lil.booleanValue()) {
                showSoftInput(this);
                return;
            }
            return;
        }
        this.preSoftMode = getHostWindow().getAttributes().softInputMode;
        if (this.popupInfo.f8123LIll) {
            getHostWindow().setSoftInputMode(16);
            this.hasModifySoftMode = true;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            EditText editText = (EditText) arrayList.get(i);
            if (Build.VERSION.SDK_INT >= 28) {
                addOnUnhandledKeyListener(editText);
            } else if (!com.lxj.xpopup.util.lLi1LL.iIlLiL(editText)) {
                editText.setOnKeyListener(new Ll1());
            }
            if (i == 0) {
                com.lxj.xpopup.core.ILil iLil2 = this.popupInfo;
                if (iLil2.f8122L111) {
                    editText.setFocusable(true);
                    editText.setFocusableInTouchMode(true);
                    editText.requestFocus();
                    if (this.popupInfo.f27689Lil.booleanValue()) {
                        showSoftInput(editText);
                    }
                } else if (iLil2.f27689Lil.booleanValue()) {
                    showSoftInput(this);
                }
            }
        }
    }

    public ii1IlLLL.I1I genAnimatorByPopupType() {
        PopupAnimation popupAnimation;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null || (popupAnimation = iLil.f8129iILLL1) == null) {
            return null;
        }
        switch (IL1Iii.f27673IL1Iii[popupAnimation.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return new ii1IlLLL.IL(getPopupContentView(), getAnimationDuration(), this.popupInfo.f8129iILLL1);
            case 6:
            case 7:
            case 8:
            case 9:
                return new ii1IlLLL.IiL(getPopupContentView(), getAnimationDuration(), this.popupInfo.f8129iILLL1);
            case 10:
            case 11:
            case 12:
            case 13:
                return new ii1IlLLL.L11I(getPopupContentView(), getAnimationDuration(), this.popupInfo.f8129iILLL1);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return new ii1IlLLL.lLi1LL(getPopupContentView(), getAnimationDuration(), this.popupInfo.f8129iILLL1);
            case 22:
                return new ii1IlLLL.ILil(getPopupContentView(), getAnimationDuration());
            default:
                return null;
        }
    }

    public int getAnimationDuration() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        if (iLil.f8129iILLL1 == PopupAnimation.NoAnimation) {
            return 1;
        }
        int i = iLil.f8121L11;
        return i >= 0 ? i : LlIILI.IL1Iii.IL1Iii() + 1;
    }

    public Window getHostWindow() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null || !iLil.f8123LIll) {
            com.lxj.xpopup.core.IL1Iii iL1Iii = this.dialog;
            if (iL1Iii == null) {
                return null;
            }
            return iL1Iii.getWindow();
        }
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    public int getMaxHeight() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        return iLil.f27684ILL;
    }

    public int getMaxWidth() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        return iLil.f8139il;
    }

    public int getPopupHeight() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        return iLil.f8132lIiI;
    }

    public int getPopupWidth() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        return iLil.f8125Ll1;
    }

    public int getShadowBgColor() {
        int i;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        return (iLil == null || (i = iLil.f8145) == 0) ? LlIILI.IL1Iii.m2534IL() : i;
    }

    public int getStatusBarBgColor() {
        int i;
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        return (iLil == null || (i = iLil.f8124LlIl) == 0) ? LlIILI.IL1Iii.Ilil() : i;
    }

    public void init() {
        if (this.shadowBgAnimator == null) {
            this.shadowBgAnimator = new ii1IlLLL.iILLL1(this, getAnimationDuration(), getShadowBgColor());
        }
        if (this.popupInfo.f27686Ilil.booleanValue()) {
            ii1IlLLL.IL1Iii iL1Iii = new ii1IlLLL.IL1Iii(this, getShadowBgColor());
            this.blurAnimator = iL1Iii;
            iL1Iii.f15508L11I = this.popupInfo.f8119IL.booleanValue();
            this.blurAnimator.f15507IiL = com.lxj.xpopup.util.lLi1LL.m7388(getActivity().getWindow().getDecorView(), getActivityContentView().getHeight(), 5);
        }
        if ((this instanceof AttachPopupView) || (this instanceof BubbleAttachPopupView) || (this instanceof PartShadowPopupView) || (this instanceof PositionPopupView) || !this.isCreated) {
            initPopupContent();
        }
        if (!this.isCreated) {
            this.isCreated = true;
            onCreate();
            this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            p131iI1II.lLi1LL lli1ll = this.popupInfo.f27690LlLI1;
            if (lli1ll != null) {
                lli1ll.onCreated(this);
            }
        }
        this.handler.post(this.initTask);
    }

    public boolean isDismiss() {
        return this.popupStatus == PopupStatus.Dismiss;
    }

    public boolean isShow() {
        return this.popupStatus != PopupStatus.Dismiss;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r1 = r9.getPopupImplView()
            r1.getGlobalVisibleRect(r0)
            float r1 = r10.getX()
            float r2 = r10.getY()
            boolean r0 = com.lxj.xpopup.util.lLi1LL.I11li1(r1, r2, r0)
            r1 = 1
            if (r0 != 0) goto L9d
            int r0 = r10.getAction()
            if (r0 == 0) goto L83
            if (r0 == r1) goto L44
            r2 = 2
            if (r0 == r2) goto L2b
            r2 = 3
            if (r0 == r2) goto L44
            goto L9d
        L2b:
            com.lxj.xpopup.core.ILil r0 = r9.popupInfo
            if (r0 == 0) goto L9d
            java.lang.Boolean r0 = r0.f27685ILil
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3a
            r9.I1I(r10)
        L3a:
            com.lxj.xpopup.core.ILil r0 = r9.popupInfo
            boolean r0 = r0.f8142
            if (r0 == 0) goto L9d
            r9.passTouchThrough(r10)
            goto L9d
        L44:
            float r0 = r10.getX()
            float r2 = r9.x
            float r0 = r0 - r2
            float r2 = r10.getY()
            float r3 = r9.y
            float r2 = r2 - r3
            double r3 = (double) r0
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)
            double r7 = (double) r2
            double r5 = java.lang.Math.pow(r7, r5)
            double r3 = r3 + r5
            double r2 = java.lang.Math.sqrt(r3)
            float r0 = (float) r2
            r9.passTouchThrough(r10)
            int r2 = r9.touchSlop
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L7d
            com.lxj.xpopup.core.ILil r0 = r9.popupInfo
            if (r0 == 0) goto L7d
            java.lang.Boolean r0 = r0.f27685ILil
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7d
            r9.I1I(r10)
        L7d:
            r10 = 0
            r9.x = r10
            r9.y = r10
            goto L9d
        L83:
            float r0 = r10.getX()
            r9.x = r0
            float r0 = r10.getY()
            r9.y = r0
            com.lxj.xpopup.core.ILil r0 = r9.popupInfo
            if (r0 == 0) goto L9a
            i丨I1丨II.l丨Li1LL r0 = r0.f27690LlLI1
            if (r0 == 0) goto L9a
            r0.onClickOutside(r9)
        L9a:
            r9.passTouchThrough(r10)
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.core.BasePopupView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void passTouchThrough(MotionEvent motionEvent) {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null) {
            if (iLil.f8143LLlI1 || iLil.f8142) {
                if (!iLil.f8123LIll) {
                    getActivity().dispatchTouchEvent(motionEvent);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) getActivity().getWindow().getDecorView();
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (!(childAt instanceof BasePopupView)) {
                        childAt.dispatchTouchEvent(motionEvent);
                    }
                }
            }
        }
    }

    public void showSoftInput(View view) {
        if (this.popupInfo != null) {
            lIiI liii = this.showSoftInputTask;
            if (liii == null) {
                this.showSoftInputTask = new lIiI(view);
            } else {
                this.handler.removeCallbacks(liii);
            }
            this.handler.postDelayed(this.showSoftInputTask, 10L);
        }
    }

    public void smartDismiss() {
        this.handler.post(new L11I());
    }

    public BasePopupView(Context context) {
        super(context);
        this.popupStatus = PopupStatus.Dismiss;
        this.isCreated = false;
        this.hasModifySoftMode = false;
        this.preSoftMode = -1;
        this.hasMoveUp = false;
        this.handler = new Handler(Looper.getMainLooper());
        this.initTask = new iILLL1();
        this.doAfterShowTask = new IiL();
        this.doAfterDismissTask = new ILL();
        if (!(context instanceof Application)) {
            this.lifecycleRegistry = new LifecycleRegistry(this);
            this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            setId(View.generateViewId());
            View viewInflate = LayoutInflater.from(context).inflate(getInnerLayoutId(), (ViewGroup) this, false);
            viewInflate.setAlpha(0.0f);
            addView(viewInflate);
            return;
        }
        throw new IllegalArgumentException("XPopup的Context必须是Activity类型！");
    }

    public void addOnUnhandledKeyListener(View view) {
        ViewCompat.removeOnUnhandledKeyEventListener(view, this);
        ViewCompat.addOnUnhandledKeyEventListener(view, this);
    }

    public void destroy() {
        View view;
        View view2;
        ViewCompat.removeOnUnhandledKeyEventListener(this, this);
        if (this.isCreated) {
            this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
        this.lifecycleRegistry.removeObserver(this);
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null) {
            iLil.f8136lLi1LL = null;
            iLil.f27690LlLI1 = null;
            Lifecycle lifecycle = iLil.f8137lliiI1;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
                this.popupInfo.f8137lliiI1 = null;
            }
            ii1IlLLL.I1I i1i = this.popupInfo.f8120IiL;
            if (i1i != null) {
                View view3 = i1i.f30171I1I;
                if (view3 != null) {
                    view3.animate().cancel();
                    this.popupInfo.f8120IiL.f30171I1I = null;
                }
                this.popupInfo.f8120IiL = null;
            }
            if (this.popupInfo.f8123LIll) {
                tryRemoveFragments();
            }
            this.popupInfo = null;
        }
        com.lxj.xpopup.core.IL1Iii iL1Iii = this.dialog;
        if (iL1Iii != null) {
            if (iL1Iii.isShowing()) {
                this.dialog.dismiss();
            }
            this.dialog.f8115ill = null;
            this.dialog = null;
        }
        ii1IlLLL.iILLL1 iilll1 = this.shadowBgAnimator;
        if (iilll1 != null && (view2 = iilll1.f30171I1I) != null) {
            view2.animate().cancel();
        }
        ii1IlLLL.IL1Iii iL1Iii2 = this.blurAnimator;
        if (iL1Iii2 != null && (view = iL1Iii2.f30171I1I) != null) {
            view.animate().cancel();
            Bitmap bitmap = this.blurAnimator.f15507IiL;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.blurAnimator.f15507IiL.recycle();
                this.blurAnimator.f15507IiL = null;
            }
        }
    }

    public void dismissOrHideSoftInput() {
        if (com.lxj.xpopup.util.lLi1LL.Lil(getHostWindow()) == 0) {
            dismiss();
        } else {
            KeyboardUtils.I1I(this);
        }
    }

    public void doMeasure() {
        int left;
        if (getActivity() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        View activityContentView = getActivityContentView();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(activityContentView.getWidth(), activityContentView.getHeight());
        } else {
            marginLayoutParams.width = activityContentView.getWidth();
            marginLayoutParams.height = activityContentView.getHeight();
        }
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null && iLil.f8123LIll) {
            left = activityContentView.getLeft();
        } else {
            left = 0;
        }
        marginLayoutParams.leftMargin = left;
        marginLayoutParams.topMargin = activityContentView.getTop();
        setLayoutParams(marginLayoutParams);
    }

    public Activity getActivity() {
        return com.lxj.xpopup.util.lLi1LL.m7384lLi1LL(getContext());
    }

    public View getActivityContentView() {
        return ((ViewGroup) getActivity().getWindow().getDecorView()).getChildAt(0);
    }

    public int getNavBarHeight() {
        return com.lxj.xpopup.util.lLi1LL.LlLI1(getHostWindow());
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getStatusBarHeight() {
        return com.lxj.xpopup.util.lLi1LL.iIi1(getHostWindow());
    }

    public View getWindowDecorView() {
        if (getHostWindow() == null) {
            return null;
        }
        return (ViewGroup) getHostWindow().getDecorView();
    }

    public void initAnimator() {
        ii1IlLLL.IL1Iii iL1Iii;
        ii1IlLLL.I1I i1i;
        getPopupContentView().setAlpha(1.0f);
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null && (i1i = iLil.f8120IiL) != null) {
            this.popupContentAnimator = i1i;
            if (i1i.f30171I1I == null) {
                i1i.f30171I1I = getPopupContentView();
            }
        } else {
            ii1IlLLL.I1I i1iGenAnimatorByPopupType = genAnimatorByPopupType();
            this.popupContentAnimator = i1iGenAnimatorByPopupType;
            if (i1iGenAnimatorByPopupType == null) {
                this.popupContentAnimator = getPopupAnimator();
            }
        }
        com.lxj.xpopup.core.ILil iLil2 = this.popupInfo;
        if (iLil2 != null && iLil2.f8119IL.booleanValue()) {
            this.shadowBgAnimator.I1I();
        }
        com.lxj.xpopup.core.ILil iLil3 = this.popupInfo;
        if (iLil3 != null && iLil3.f27686Ilil.booleanValue() && (iL1Iii = this.blurAnimator) != null) {
            iL1Iii.I1I();
        }
        ii1IlLLL.I1I i1i2 = this.popupContentAnimator;
        if (i1i2 != null) {
            i1i2.I1I();
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        getActivityContentView().post(new IL());
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        init();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getActivityContentView().post(new lLi1LL());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        onDetachedFromWindow();
        m7316IL();
        destroy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        if (getWindowDecorView() != null) {
            KeyboardUtils.Ilil(getHostWindow(), this);
        }
        this.handler.removeCallbacksAndMessages(null);
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil != null) {
            if (iLil.f8123LIll && this.hasModifySoftMode) {
                getHostWindow().setSoftInputMode(this.preSoftMode);
                this.hasModifySoftMode = false;
            }
            if (this.popupInfo.f8138iILLl) {
                destroy();
            }
        }
        com.lxj.xpopup.core.ILil iLil2 = this.popupInfo;
        if (iLil2 != null && (lifecycle = iLil2.f8137lliiI1) != null) {
            lifecycle.removeObserver(this);
        } else if (getContext() != null && (getContext() instanceof FragmentActivity)) {
            ((FragmentActivity) getContext()).getLifecycle().removeObserver(this);
        }
        this.popupStatus = PopupStatus.Dismiss;
        this.showSoftInputTask = null;
        this.hasMoveUp = false;
    }

    @Override // androidx.core.view.ViewCompat.OnUnhandledKeyEventListenerCompat
    public boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
        return processKeyEvent(keyEvent.getKeyCode(), keyEvent);
    }

    public BasePopupView show() {
        com.lxj.xpopup.core.IL1Iii iL1Iii;
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            com.lxj.xpopup.core.ILil iLil = this.popupInfo;
            if (iLil != null) {
                PopupStatus popupStatus = this.popupStatus;
                PopupStatus popupStatus2 = PopupStatus.Showing;
                if (popupStatus != popupStatus2 && popupStatus != PopupStatus.Dismissing) {
                    this.popupStatus = popupStatus2;
                    if (iLil.f8123LIll || (iL1Iii = this.dialog) == null || !iL1Iii.isShowing()) {
                        activity.getWindow().getDecorView().findViewById(R.id.content).post(new ILil());
                        return this;
                    }
                }
            } else {
                throw new IllegalArgumentException("popupInfo is null, if your popup object is reused, do not set isDestroyOnDismiss(true) !");
            }
        }
        return this;
    }

    public void toggle() {
        if (isShow()) {
            dismiss();
        } else {
            show();
        }
    }

    public void tryRemoveFragments() {
        if (getContext() instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) getContext()).getSupportFragmentManager();
            List<Fragment> fragments = supportFragmentManager.getFragments();
            List<String> internalFragmentNames = getInternalFragmentNames();
            if (fragments != null && fragments.size() > 0 && internalFragmentNames != null) {
                for (int i = 0; i < fragments.size(); i++) {
                    if (internalFragmentNames.contains(fragments.get(i).getClass().getSimpleName())) {
                        supportFragmentManager.beginTransaction().remove(fragments.get(i)).commitAllowingStateLoss();
                    }
                }
            }
        }
    }
}
