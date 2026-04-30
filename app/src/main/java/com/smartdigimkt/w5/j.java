package com.smartdigimkt.w5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.smartdigimkt.sdk.basead.ui.BaseShakeView;
import com.smartdigimkt.sdk.basead.ui.ShakeNativeBorderThumbView;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.g;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class j extends com.smartdigimkt.w5.c {
    BaseShakeView n;
    BaseShakeView o;
    long v;
    private final int i = 12;
    private final int j = 252;
    private final int k = Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE;
    private final int l = 48;
    private final int m = 86;
    private boolean p = false;
    final long q = 3000;
    final long r = 500;
    boolean s = false;
    boolean t = false;
    boolean u = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: com.smartdigimkt.w5.j$a$a, reason: collision with other inner class name */
        public class C0904a implements ValueAnimator.AnimatorUpdateListener {
            public C0904a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (j.this.o != null) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    j jVar = j.this;
                    if (jVar.n != null && jVar.o.getParent() == null) {
                        j.this.n.setAlpha(fFloatValue);
                    }
                    if (j.this.o.getParent() != null) {
                        j.this.o.setAlpha(fFloatValue);
                    }
                }
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                int iIndexOfChild;
                super.onAnimationRepeat(animator);
                try {
                    j jVar = j.this;
                    if (jVar.o != null && jVar.c()) {
                        com.smartdigimkt.j7.c.a(j.this.o);
                        j jVar2 = j.this;
                        RelativeLayout relativeLayout = (RelativeLayout) jVar2.d.findViewById(com.smartdigimkt.n8.h.a(jVar2.a, "myoffer_end_card_id", "id"));
                        if (relativeLayout != null) {
                            relativeLayout.addView(j.this.o);
                        } else {
                            j jVar3 = j.this;
                            View view = jVar3.g;
                            if (view != null && jVar3.d.indexOfChild(view) > 0) {
                                j jVar4 = j.this;
                                iIndexOfChild = jVar4.d.indexOfChild(jVar4.g);
                            } else {
                                iIndexOfChild = -1;
                            }
                            j jVar5 = j.this;
                            jVar5.d.addView(jVar5.o, iIndexOfChild);
                        }
                        j.this.o.setAlpha(0.2f);
                        j.this.n.setVisibility(8);
                    }
                } catch (Throwable unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.c()) {
                try {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.2f);
                    valueAnimatorOfFloat.setDuration(500L);
                    valueAnimatorOfFloat.setRepeatCount(1);
                    valueAnimatorOfFloat.setRepeatMode(2);
                    valueAnimatorOfFloat.addUpdateListener(new C0904a());
                    valueAnimatorOfFloat.addListener(new b());
                    valueAnimatorOfFloat.start();
                } catch (Throwable unused) {
                    if (j.this.c()) {
                        BaseShakeView baseShakeView = j.this.o;
                        if (baseShakeView == null || baseShakeView.getParent() == null) {
                            j.this.n.setVisibility(0);
                        } else {
                            j.this.n.setVisibility(8);
                            j.this.o.setVisibility(0);
                        }
                    }
                }
            }
        }

        public a() {
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.a aVar = j.this.h;
            if (aVar != null) {
                aVar.a(1, 5);
            }
        }
    }

    public class c implements BaseShakeView.o {
        public c() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.BaseShakeView.o
        public boolean a() {
            if (!j.this.b()) {
                return false;
            }
            c.a aVar = j.this.h;
            if (aVar == null) {
                return true;
            }
            aVar.a(4, 5);
            return true;
        }
    }

    private void b(Map<String, Object> map) {
        BaseShakeView baseShakeView;
        View view = this.g;
        int iIndexOfChild = (view == null || this.d.indexOfChild(view) <= 0) ? -1 : this.d.indexOfChild(this.g);
        int i = this.e;
        RelativeLayout relativeLayout = null;
        if (i == 1 || i == 2) {
            try {
                relativeLayout = (RelativeLayout) this.d.findViewById(com.smartdigimkt.n8.h.a(this.a, "myoffer_end_card_id", "id"));
            } catch (Throwable unused) {
            }
            BaseShakeView baseShakeView2 = this.n;
            if (baseShakeView2 != null) {
                com.smartdigimkt.j7.c.a(baseShakeView2);
                this.n.setVisibility(8);
                if (relativeLayout != null) {
                    relativeLayout.addView(this.n);
                    return;
                } else {
                    this.d.addView(this.n, iIndexOfChild);
                    return;
                }
            }
            return;
        }
        if (i == 3) {
            BaseShakeView baseShakeView3 = this.n;
            if (baseShakeView3 != null) {
                com.smartdigimkt.j7.c.a(baseShakeView3);
                this.n.setVisibility(0);
                if (iIndexOfChild > 0) {
                    iIndexOfChild++;
                }
                this.d.addView(this.n, iIndexOfChild);
                return;
            }
            return;
        }
        if (i != 5 && i != 6) {
            if (i == 100 && (baseShakeView = this.n) != null) {
                com.smartdigimkt.j7.c.a(baseShakeView);
                this.n.setVisibility(0);
                this.d.addView(this.n);
                return;
            }
            return;
        }
        BaseShakeView baseShakeView4 = this.n;
        if (baseShakeView4 != null) {
            com.smartdigimkt.j7.c.a(baseShakeView4);
            Object obj = map != null ? map.get(g.a.b) : null;
            if (obj != null && (obj instanceof ViewGroup)) {
                BaseShakeView baseShakeView5 = this.n;
                if (baseShakeView5 instanceof ShakeNativeBorderThumbView) {
                    ((ShakeNativeBorderThumbView) baseShakeView5).changeBackground();
                    if (obj instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        this.n.setLayoutParams(layoutParams);
                    }
                }
                ((ViewGroup) obj).addView(this.n);
                return;
            }
            if (this.d.getMeasuredWidth() < i.a().b(this.a) || this.d.getMeasuredHeight() < i.a().a(this.a)) {
                Object obj2 = map.get(g.a.c);
                if (obj2 == null || !(obj2 instanceof com.smartdigimkt.f5.h)) {
                    return;
                }
                ((com.smartdigimkt.f5.h) obj2).a(1);
                return;
            }
            if (this.d instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 21;
                this.n.setLayoutParams(layoutParams2);
            }
            this.d.addView(this.n);
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        return (this.e == 1 && com.smartdigimkt.m3.i.g(this.b, this.c) && this.s) ? false : true;
    }

    private void e() {
        BaseShakeView baseShakeView = this.n;
        if (baseShakeView != null) {
            baseShakeView.setVisibility(8);
        }
        BaseShakeView baseShakeView2 = this.o;
        if (baseShakeView2 != null) {
            baseShakeView2.setVisibility(8);
        }
    }

    private void f() {
        if (this.n == null || this.o == null || this.p || !c()) {
            return;
        }
        this.p = true;
        this.n.setVisibility(0);
        this.n.postDelayed(new a(), 3000L);
    }

    private void d() {
        e();
        if (this.o != null && this.e == 1 && !com.smartdigimkt.m3.i.c(this.b) && !com.smartdigimkt.m3.i.a(this.b)) {
            if (this.c.t.T() == 0 || com.smartdigimkt.n8.c.K(this.a) == 2) {
                this.o.setAlpha(1.0f);
                this.o.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    @Override // com.smartdigimkt.w5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r14, com.smartdigimkt.w6.f r15, com.smartdigimkt.v6.a r16, android.view.ViewGroup r17, android.widget.RelativeLayout r18, android.view.View r19, int r20, com.smartdigimkt.w5.c.a r21) {
        /*
            Method dump skipped, instruction units count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.w5.j.a(android.content.Context, com.smartdigimkt.w6.f, com.smartdigimkt.v6.a, android.view.ViewGroup, android.widget.RelativeLayout, android.view.View, int, com.smartdigimkt.w5.c$a):void");
    }

    public boolean b() {
        if (!com.smartdigimkt.a6.b.a(this.v, this.c)) {
            return false;
        }
        int i = this.e;
        if (i == 1 || i == 2) {
            return this.t;
        }
        if (i != 3) {
            return true;
        }
        return !this.u;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    @Override // com.smartdigimkt.w5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.w5.j.a(int, java.util.Map):void");
    }

    private void a(BaseShakeView baseShakeView, boolean z) {
        if (z) {
            baseShakeView.setOnClickListener(new b());
        }
        baseShakeView.setOnShakeListener(new c(), this.c.t);
    }
}
