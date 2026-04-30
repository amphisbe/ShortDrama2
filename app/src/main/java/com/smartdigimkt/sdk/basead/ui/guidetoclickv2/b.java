package com.smartdigimkt.sdk.basead.ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View;
import com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b {
    Context a;
    private f b;
    private com.smartdigimkt.v6.a c;
    RelativeLayout d;
    View e;
    private int f;
    private int g;
    private BaseG2CV2View.c h;
    private BaseG2CV2View i;
    private long j;
    private long k;
    private long l;
    private String m;
    private int n;
    private c.a o;
    Runnable p;
    private boolean q = false;
    private int r;
    private long s;
    private long t;

    public class a implements Runnable {
        final /* synthetic */ int X;

        public a(int i) {
            this.X = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.i == null) {
                b bVar = b.this;
                bVar.i = bVar.a(bVar.g);
                if (b.this.i != null) {
                    b.this.s = System.currentTimeMillis();
                    b.this.i.init(b.this.l, this.X, b.this.n, b.this.o, b.this.h);
                    b bVar2 = b.this;
                    RelativeLayout relativeLayout = bVar2.d;
                    if (relativeLayout != null) {
                        relativeLayout.addView(bVar2.i);
                    }
                    b bVar3 = b.this;
                    bVar3.c(bVar3.g);
                }
            }
            b.this.i.resumeAnimPlay();
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b$b, reason: collision with other inner class name */
    public class RunnableC0877b implements Runnable {
        final /* synthetic */ BaseG2CV2View X;

        public RunnableC0877b(BaseG2CV2View baseG2CV2View) {
            this.X = baseG2CV2View;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout relativeLayout = b.this.d;
            if (relativeLayout == null || relativeLayout.getMeasuredHeight() <= h.a(b.this.a, 90.0f)) {
                return;
            }
            ((FingerG2CV2View) this.X).setFingerViewMode(506);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ FullOrientationG2CV2View X;

        public c(FullOrientationG2CV2View fullOrientationG2CV2View) {
            this.X = fullOrientationG2CV2View;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            if (bVar.d != null) {
                int iA = h.a(bVar.a, 120.0f);
                int iMin = Math.min(b.this.d.getMeasuredWidth(), b.this.d.getMeasuredHeight());
                if (iMin < iA) {
                    this.X.updateSize(iMin);
                    b.this.e.setVisibility(0);
                }
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ View Y;

        public d(int i, View view) {
            this.X = i;
            this.Y = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X != 11) {
                RelativeLayout relativeLayout = b.this.d;
                if (relativeLayout != null && ((relativeLayout.getMeasuredHeight() < 100 || b.this.d.getMeasuredWidth() < 200) && b.this.h != null)) {
                    b.this.h.a();
                    return;
                }
            } else {
                RelativeLayout relativeLayout2 = b.this.d;
                if (relativeLayout2 != null && ((relativeLayout2.getMeasuredHeight() < h.a(b.this.d.getContext(), a.b.a) || b.this.d.getMeasuredWidth() < h.a(b.this.d.getContext(), a.b.b)) && b.this.h != null)) {
                    b.this.h.a();
                    return;
                }
            }
            this.Y.setVisibility(0);
        }
    }

    public static class e {
        public int a;
        public int b;
        public long c;
        public long d;
        private String e;
        private int f;

        public e(int i, int i2, long j, long j2, String str, int i3) {
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = j2;
            this.e = str;
            this.f = i3;
        }
    }

    private void d() {
        if (this.s > 0) {
            com.smartdigimkt.v6.a aVar = this.c;
            f fVar = this.b;
            com.smartdigimkt.i7.d.a(aVar, fVar, i.g(fVar, aVar), this.r, this.g, this.s, this.t);
        }
    }

    public void c() {
        if (this.q) {
            return;
        }
        this.q = true;
        this.j = SystemClock.elapsedRealtime();
        com.smartdigimkt.l7.b.a().b(this.p, this.k);
    }

    public b(Context context, f fVar, com.smartdigimkt.v6.a aVar, int i, e eVar, RelativeLayout relativeLayout, View view, c.a aVar2, BaseG2CV2View.c cVar) {
        this.k = 0L;
        this.l = 5000L;
        this.m = "";
        this.n = 1;
        this.a = context;
        this.b = fVar;
        this.c = aVar;
        this.d = relativeLayout;
        this.e = view;
        this.f = i;
        this.o = aVar2;
        this.h = cVar;
        this.g = eVar.b;
        this.l = eVar.c;
        this.k = eVar.d;
        this.m = eVar.e;
        this.n = eVar.f;
        this.r = eVar.a;
        this.p = new a(i);
    }

    public void b() {
        this.t = System.currentTimeMillis() - this.s;
        d();
        com.smartdigimkt.l7.b.a().a(this.p);
        BaseG2CV2View baseG2CV2View = this.i;
        if (baseG2CV2View != null) {
            baseG2CV2View.release();
            com.smartdigimkt.j7.c.a(this.i);
        }
        View view = this.e;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor("#80000000"));
            this.e.setVisibility(8);
        }
    }

    public void a() {
        if (this.q) {
            this.q = false;
            long j = this.k;
            if (j > 0) {
                this.k = Math.max(j - (SystemClock.elapsedRealtime() - this.j), 0L);
            }
            com.smartdigimkt.l7.b.a().a(this.p);
            BaseG2CV2View baseG2CV2View = this.i;
            if (baseG2CV2View != null) {
                baseG2CV2View.pauseAnimPlay();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        if (i != 3 && i != 4 && i != 6 && i != 13) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.e;
        if (view2 != null) {
            if (i == 13) {
                view2.setBackgroundResource(h.a(this.a, "myoffer_mask_half_shadow_bg", k.d));
            }
            this.e.setVisibility(0);
        }
    }

    private RelativeLayout.LayoutParams b(int i) {
        if (i != 13) {
            switch (i) {
                case 1:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 2:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 3:
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13);
                    return layoutParams;
                case 4:
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                    if (this.f != 2 && this.n == 1) {
                        layoutParams2.setMargins(0, 0, 0, h.a(this.d.getContext(), 290.0f));
                        layoutParams2.addRule(12);
                        return layoutParams2;
                    }
                    layoutParams2.addRule(13);
                    return layoutParams2;
                case 5:
                    if (this.f == 2) {
                        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, h.a(this.d.getContext(), 48.0f));
                        layoutParams3.setMargins(h.a(this.d.getContext(), 36.0f), 0, h.a(this.d.getContext(), 36.0f), 0);
                        layoutParams3.addRule(13);
                        return layoutParams3;
                    }
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(h.a(this.d.getContext(), 300.0f), h.a(this.d.getContext(), 48.0f));
                    if (this.n == 2) {
                        layoutParams4.setMargins(0, 0, h.a(this.d.getContext(), 24.0f), h.a(this.d.getContext(), 96.0f));
                        layoutParams4.addRule(11);
                        layoutParams4.addRule(12);
                        return layoutParams4;
                    }
                    layoutParams4.setMargins(0, 0, 0, h.a(this.d.getContext(), 290.0f));
                    layoutParams4.addRule(14);
                    layoutParams4.addRule(12);
                    return layoutParams4;
                case 6:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 7:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 8:
                case 9:
                case 10:
                    return new RelativeLayout.LayoutParams(-1, -1);
                default:
                    return new RelativeLayout.LayoutParams(-2, -2);
            }
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        int i2 = this.f;
        if (i2 == 3) {
            layoutParams5.addRule(12);
            return layoutParams5;
        }
        if (i2 == 2) {
            layoutParams5.addRule(12);
            return layoutParams5;
        }
        if (i2 == 1) {
            layoutParams5.addRule(12);
        }
        return layoutParams5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseG2CV2View a(int i) {
        String strR;
        BaseG2CV2View baseG2CV2View;
        BaseG2CV2View baseG2CV2View2;
        int i2 = 502;
        switch (i) {
            case 1:
                GestureG2CV2View gestureG2CV2View = new GestureG2CV2View(this.a);
                gestureG2CV2View.setLayoutParams(b(i));
                gestureG2CV2View.setVerticalLandscape(this.e == null);
                baseG2CV2View2 = gestureG2CV2View;
                break;
            case 2:
                PicVerifyG2CV2View picVerifyG2CV2View = new PicVerifyG2CV2View(this.a);
                picVerifyG2CV2View.loadImage(this.b.s());
                picVerifyG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = picVerifyG2CV2View;
                break;
            case 3:
                QuestionDialogG2CV2View questionDialogG2CV2View = new QuestionDialogG2CV2View(this.a);
                questionDialogG2CV2View.setLayoutParams(b(i));
                if (!TextUtils.isEmpty(this.b.g0())) {
                    strR = this.b.g0();
                } else if (!TextUtils.isEmpty(this.b.r())) {
                    strR = this.b.r();
                } else {
                    strR = "";
                }
                questionDialogG2CV2View.setQuestionAnswer(strR, this.m);
                baseG2CV2View2 = questionDialogG2CV2View;
                break;
            case 4:
                HintTextG2CV2View hintTextG2CV2View = new HintTextG2CV2View(this.a);
                hintTextG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = hintTextG2CV2View;
                break;
            case 5:
                JumpConfirmG2CV2View jumpConfirmG2CV2View = new JumpConfirmG2CV2View(this.a);
                jumpConfirmG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = jumpConfirmG2CV2View;
                break;
            case 6:
                FingerG2CV2View fingerG2CV2View = new FingerG2CV2View(this.a);
                switch (this.f) {
                    case 1:
                    default:
                        i2 = 501;
                        break;
                    case 2:
                        if (this.e == null) {
                            i2 = 503;
                        }
                        break;
                    case 3:
                        i2 = 507;
                        break;
                    case 4:
                        this.d.post(new RunnableC0877b(fingerG2CV2View));
                        i2 = 505;
                        break;
                    case 5:
                    case 6:
                        i2 = 504;
                        break;
                }
                fingerG2CV2View.setFingerViewMode(i2);
                fingerG2CV2View.setLayoutParams(b(i));
                baseG2CV2View = fingerG2CV2View;
                baseG2CV2View2 = baseG2CV2View;
                break;
            case 7:
                FullOrientationG2CV2View fullOrientationG2CV2View = new FullOrientationG2CV2View(this.a);
                switch (this.f) {
                    case 1:
                    default:
                        i2 = 501;
                        break;
                    case 2:
                        break;
                    case 3:
                        i2 = 507;
                        break;
                    case 4:
                        a(fullOrientationG2CV2View);
                        i2 = 505;
                        break;
                    case 5:
                    case 6:
                        a(fullOrientationG2CV2View);
                        i2 = 504;
                        break;
                }
                fullOrientationG2CV2View.setViewMode(i2);
                fullOrientationG2CV2View.setLayoutParams(b(i));
                baseG2CV2View = fullOrientationG2CV2View;
                baseG2CV2View2 = baseG2CV2View;
                break;
            case 8:
                LuckyBagG2CV2View luckyBagG2CV2View = new LuckyBagG2CV2View(this.a);
                luckyBagG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = luckyBagG2CV2View;
                break;
            case 9:
                ChopOnceG2CV2View chopOnceG2CV2View = new ChopOnceG2CV2View(this.a);
                chopOnceG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = chopOnceG2CV2View;
                break;
            case 10:
                PuzzleV2G2CV2View puzzleV2G2CV2View = new PuzzleV2G2CV2View(this.a);
                puzzleV2G2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = puzzleV2G2CV2View;
                break;
            case 11:
                GestureNewG2CV2View gestureNewG2CV2View = new GestureNewG2CV2View(this.a);
                gestureNewG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = gestureNewG2CV2View;
                break;
            case 12:
                FingerNewG2CV2View fingerNewG2CV2View = new FingerNewG2CV2View(this.a);
                fingerNewG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = fingerNewG2CV2View;
                break;
            case 13:
                FingerSlideUpG2CV2View fingerSlideUpG2CV2View = new FingerSlideUpG2CV2View(this.a);
                fingerSlideUpG2CV2View.setLayoutParams(b(i));
                baseG2CV2View2 = fingerSlideUpG2CV2View;
                if (this.f == 2) {
                    baseG2CV2View2 = fingerSlideUpG2CV2View;
                    if (!i.a(this.b)) {
                        fingerSlideUpG2CV2View.updateIsEmptyHalfInterLayout();
                        baseG2CV2View2 = fingerSlideUpG2CV2View;
                    }
                }
                break;
            default:
                baseG2CV2View2 = null;
                break;
        }
        a(i, baseG2CV2View2);
        return baseG2CV2View2;
    }

    private void a(FullOrientationG2CV2View fullOrientationG2CV2View) {
        this.d.post(new c(fullOrientationG2CV2View));
    }

    private void a(int i, View view) {
        int i2 = this.f;
        if (i2 == 5 || i2 == 6) {
            view.setVisibility(4);
            this.d.post(new d(i, view));
        }
    }
}
