package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.inmobi.media.Y3;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Y3 extends RelativeLayout {
    public final Activity a;
    public int b;
    public C2225h4 c;
    public InterfaceC2126b4 d;
    public Fe e;
    public InterfaceC2513z5 f;
    public Df g;

    public final void a(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2495y3 c2495y3 = new C2495y3(context, (byte) 4, this.f);
        c2495y3.setId(65503);
        c2495y3.setOnTouchListener(new View.OnTouchListener() { // from class: i丨l.L11Li丨
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Y3.a(this.f16197ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y3, layoutParams);
    }

    public final void b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2495y3 c2495y3 = new C2495y3(context, (byte) 2, this.f);
        c2495y3.setId(65516);
        c2495y3.setOnTouchListener(new View.OnTouchListener() { // from class: i丨l.li丨1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Y3.b(this.f16427ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y3, layoutParams);
    }

    public final void c(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2495y3 c2495y3 = new C2495y3(context, (byte) 6, this.f);
        c2495y3.setId(1048283);
        c2495y3.setOnTouchListener(new View.OnTouchListener() { // from class: i丨l.liIl丨il
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Y3.c(this.f16414ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y3, layoutParams);
    }

    public final void d(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2495y3 c2495y3 = new C2495y3(context, (byte) 3, this.f);
        c2495y3.setId(65502);
        c2495y3.setOnTouchListener(new View.OnTouchListener() { // from class: i丨l.i11LI
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Y3.d(this.f16278ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y3, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y3(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = -1;
    }

    @Nullable
    public final Fe getUserLeftApplicationListener() {
        return this.e;
    }

    public final void setEmbeddedBrowserUpdateListener(@NotNull InterfaceC2126b4 browserUpdateListener) {
        Intrinsics.checkNotNullParameter(browserUpdateListener, "browserUpdateListener");
        this.d = browserUpdateListener;
    }

    public final void setLogger(@NotNull InterfaceC2513z5 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f = logger;
    }

    public final void setUserLeftApplicationListener(@Nullable Fe fe) {
        this.e = fe;
    }

    public static final boolean a(Y3 this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C2225h4 c2225h4 = this$0.c;
        if (c2225h4 == null) {
            InterfaceC2126b4 interfaceC2126b4 = this$0.d;
            if (interfaceC2126b4 != null) {
                C2258j5.a(((C2242i5) interfaceC2126b4).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (c2225h4.canGoBack()) {
                c2225h4.goBack();
            } else {
                InterfaceC2126b4 interfaceC2126b42 = this$0.d;
                if (interfaceC2126b42 != null) {
                    C2258j5.a(((C2242i5) interfaceC2126b42).a);
                }
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean b(Y3 this$0, View view, MotionEvent motionEvent) {
        C2143c4 c2143c4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            C2225h4 c2225h4 = this$0.c;
            if (c2225h4 != null && (c2143c4 = c2225h4.h) != null) {
                C2143c4.a(c2143c4, 5, true, null, 12);
            }
            InterfaceC2126b4 interfaceC2126b4 = this$0.d;
            if (interfaceC2126b4 != null) {
                C2258j5.a(((C2242i5) interfaceC2126b4).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(Y3 this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C2225h4 c2225h4 = this$0.c;
        if (c2225h4 == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (c2225h4.canGoForward()) {
                c2225h4.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(Y3 this$0, View view, MotionEvent motionEvent) {
        C2143c4 c2143c4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            C2225h4 c2225h4 = this$0.c;
            if (c2225h4 != null && (c2143c4 = c2225h4.h) != null) {
                C2143c4.a(c2143c4, 6, true, null, 12);
            }
            C2225h4 c2225h42 = this$0.c;
            if (c2225h42 != null) {
                c2225h42.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}
