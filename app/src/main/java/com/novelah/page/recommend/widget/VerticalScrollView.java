package com.novelah.page.recommend.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.key.LiveDataConst;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.ruite.ad.utils.SPUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class VerticalScrollView extends NestedScrollView implements LifecycleOwner {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f9710I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public iILLL1 f9711IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f9712ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Runnable f9713I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f9714L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f9715LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final int f28152LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f9716LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public Runnable f9717LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public LifecycleRegistry f28153i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public long f28154iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Handler f9718iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public GuessLikeNovelsResp f28155iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public Runnable f9719iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ObjectAnimator f9720ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f9721ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f9722lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f9723li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f9724;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalScrollView.this.f9712ILLIi = false;
            VerticalScrollView.this.m8146lIiI();
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!VerticalScrollView.this.f9723li11 || !VerticalScrollView.this.canScrollVertically(1)) {
                VerticalScrollView.this.Lil();
            } else {
                VerticalScrollView.this.smoothScrollBy(0, 3);
                VerticalScrollView.this.f9718iI1iI.postDelayed(VerticalScrollView.this.f9717LlLiLL, 16L);
            }
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VerticalScrollView.this.f9710I1L11L) {
                VerticalScrollView.this.Lil();
                VerticalScrollView.this.f9710I1L11L = false;
                if (!VerticalScrollView.this.f9712ILLIi) {
                    VerticalScrollView.this.LlLI1();
                }
                VerticalScrollView.this.f9712ILLIi = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.widget.VerticalScrollView$I丨L, reason: invalid class name */
    public class IL implements Observer {
        public IL() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_TOP_GUIDE, true) || SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_LEFT_GUIDE, true) || SPUtils.getBoolean(BusKeyKt.SHOW_SCROLL_LONG_PRESS_GUIDE, true) || str == null || VerticalScrollView.this.f28155iIilII1 == null) {
                return;
            }
            if (str.equals(VerticalScrollView.this.f28155iIilII1.getNovelId() + "")) {
                VerticalScrollView.this.m8146lIiI();
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.widget.VerticalScrollView$iI丨LLL1, reason: invalid class name */
    public interface iILLL1 {
        void onClick(boolean z);

        void openDetail();

        void scrollBottom(boolean z);
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.widget.VerticalScrollView$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Observer {
        public lLi1LL() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (!bool.booleanValue()) {
                VerticalScrollView.this.m8146lIiI();
            } else {
                VerticalScrollView.this.Lil();
            }
        }
    }

    public VerticalScrollView(Context context) {
        super(context);
        this.f9722lliiI1 = false;
        this.f28152LLL = 200;
        this.f9718iI1iI = new Handler();
        this.f9710I1L11L = false;
        this.f9712ILLIi = false;
        this.f9723li11 = false;
        this.f28153i1 = new LifecycleRegistry(this);
        this.f9717LlLiLL = new IL1Iii();
        this.f9713I = new ILil();
        this.f9719iiIIi11 = new I1I();
    }

    public final void ILL(float f, float f2) {
    }

    public void Lil() {
        this.f9723li11 = false;
        this.f9722lliiI1 = true;
        ObjectAnimator objectAnimator = this.f9720ili11;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m8144ILl() {
        ObjectAnimator objectAnimator = this.f9720ili11;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f28153i1;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        this.f9721ill = i2;
        this.f9716LlIl = z2;
        super.onOverScrolled(i, i2, z, z2);
    }

    public void setCallBack(iILLL1 iilll1) {
        this.f9711IIiI = iilll1;
    }

    public void setNovelBean(GuessLikeNovelsResp guessLikeNovelsResp) {
        this.f28155iIilII1 = guessLikeNovelsResp;
    }

    public final void LlLI1() {
        ((Vibrator) getContext().getSystemService("vibrator")).vibrate(300L);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean m8145Ll1(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            int r4 = r5.getAction()
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L27
            if (r4 == r1) goto L1d
            r1 = 2
            if (r4 == r1) goto L11
            r5 = 3
            if (r4 == r5) goto L1d
            goto L32
        L11:
            float r4 = r5.getX()
            float r5 = r5.getY()
            r3.ILL(r4, r5)
            goto L32
        L1d:
            r3.f9710I1L11L = r0
            android.os.Handler r4 = r3.f9718iI1iI
            java.lang.Runnable r5 = r3.f9713I
            r4.removeCallbacks(r5)
            goto L32
        L27:
            r3.f9710I1L11L = r1
            android.os.Handler r4 = r3.f9718iI1iI
            java.lang.Runnable r5 = r3.f9713I
            r1 = 200(0xc8, double:9.9E-322)
            r4.postDelayed(r5, r1)
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.widget.VerticalScrollView.m8145Ll1(android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.widget.VerticalScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m8146lIiI() {
        Lil();
        this.f9723li11 = true;
        this.f9722lliiI1 = false;
        this.f9715LIl = (getChildAt(getChildCount() - 1).getBottom() + getPaddingBottom()) - (getScrollY() + getHeight());
        LogUtil.INSTANCE.e("bottom: " + this.f9715LIl + "- scrollY: " + getScrollY());
        int i = (int) (((float) (((this.f9715LIl / 30) / 2) * 1000)) / SPUtils.getFloat(MainConstant.HomeSpeedKey, 1.0f));
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "scrollY", getScrollY(), getScrollY() + this.f9715LIl);
        this.f9720ili11 = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        this.f9720ili11.setDuration((long) i);
        this.f9720ili11.start();
        iILLL1 iilll1 = this.f9711IIiI;
        if (iilll1 != null) {
            iilll1.onClick(true);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f28154iI = System.currentTimeMillis();
        this.f28153i1.setCurrentState(Lifecycle.State.CREATED);
        p2691lIii.IL1Iii.ILil(LiveDataConst.HOME_SELECT_BOOK.name(), String.class).mo15763IL(this, new IL());
        p2691lIii.IL1Iii.ILil(BusKeyKt.GuideState, Boolean.class).mo15763IL(this, new lLi1LL());
        this.f9718iI1iI.removeCallbacks(this.f9713I);
        this.f9718iI1iI.removeCallbacks(this.f9719iiIIi11);
        this.f9712ILLIi = false;
        scrollTo(0, 0);
        m8146lIiI();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m8144ILl();
        this.f9718iI1iI.removeCallbacks(this.f9717LlLiLL);
        this.f9718iI1iI.removeCallbacks(this.f9713I);
        this.f9718iI1iI.removeCallbacks(this.f9719iiIIi11);
        this.f28153i1.setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (getChildAt(getChildCount() - 1).getBottom() - (getHeight() + getScrollY()) == 0) {
            iILLL1 iilll1 = this.f9711IIiI;
            if (iilll1 != null) {
                iilll1.scrollBottom(true);
                m8144ILl();
                return;
            }
            return;
        }
        iILLL1 iilll12 = this.f9711IIiI;
        if (iilll12 != null) {
            iilll12.scrollBottom(false);
        }
    }

    public VerticalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9722lliiI1 = false;
        this.f28152LLL = 200;
        this.f9718iI1iI = new Handler();
        this.f9710I1L11L = false;
        this.f9712ILLIi = false;
        this.f9723li11 = false;
        this.f28153i1 = new LifecycleRegistry(this);
        this.f9717LlLiLL = new IL1Iii();
        this.f9713I = new ILil();
        this.f9719iiIIi11 = new I1I();
        setOnTouchListener(new View.OnTouchListener() { // from class: com.novelah.page.recommend.widget.ILil
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f9709ill.m8145Ll1(view, motionEvent);
            }
        });
    }
}
