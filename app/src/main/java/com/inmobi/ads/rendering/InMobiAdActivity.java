package com.inmobi.ads.rendering;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.A5;
import com.inmobi.media.AbstractC2217gc;
import com.inmobi.media.B2;
import com.inmobi.media.C2143c4;
import com.inmobi.media.C2225h4;
import com.inmobi.media.C2258j5;
import com.inmobi.media.C2290l5;
import com.inmobi.media.C2322n5;
import com.inmobi.media.C2390ra;
import com.inmobi.media.C2495y3;
import com.inmobi.media.Df;
import com.inmobi.media.Gb;
import com.inmobi.media.GestureDetectorOnGestureListenerC2185ec;
import com.inmobi.media.InterfaceC2459w;
import com.inmobi.media.InterfaceC2475x;
import com.inmobi.media.InterfaceC2513z5;
import com.inmobi.media.L3;
import com.inmobi.media.P;
import com.inmobi.media.U3;
import com.inmobi.media.Y3;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/inmobi/ads/rendering/InMobiAdActivity;", "Landroid/app/Activity;", "<init>", "()V", "com/inmobi/media/m5", "media_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobiAdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobiAdActivity.kt\ncom/inmobi/ads/rendering/InMobiAdActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,632:1\n1#2:633\n*E\n"})
public final class InMobiAdActivity extends Activity {
    public static final SparseArray k = new SparseArray();
    public static GestureDetectorOnGestureListenerC2185ec l;
    public static AbstractC2217gc m;
    public C2290l5 a;
    public C2258j5 b;
    public GestureDetectorOnGestureListenerC2185ec c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public InterfaceC2513z5 h;
    public Df i;
    public OnBackInvokedCallback j;

    public static final void a(InMobiAdActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.i, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x013d, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0192 A[PHI: r13
  0x0192: PHI (r13v5 com.inmobi.commons.core.configs.AdConfig) = (r13v4 com.inmobi.commons.core.configs.AdConfig), (r13v12 com.inmobi.commons.core.configs.AdConfig) binds: [B:56:0x0173, B:58:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r34) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.rendering.InMobiAdActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        C2258j5 c2258j5;
        C2290l5 c2290l5;
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "multiWindow mode - " + z);
        }
        super.onMultiWindowModeChanged(z);
        if (z || (c2258j5 = this.b) == null) {
            return;
        }
        InterfaceC2475x interfaceC2475x = c2258j5.b;
        C2390ra orientationProperties = (interfaceC2475x == null || !(interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec)) ? null : ((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).getOrientationProperties();
        if (orientationProperties == null || (c2290l5 = this.a) == null) {
            return;
        }
        c2290l5.a(orientationProperties);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onNewIntent");
        }
        super.onNewIntent(intent);
        this.f = false;
        this.c = null;
        setIntent(intent);
        C2258j5 c2258j5 = this.b;
        if (c2258j5 != null) {
            SparseArray adContainers = k;
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(adContainers, "adContainers");
            c2258j5.a(intent, adContainers);
            P p = c2258j5.c;
            if (p != null) {
                p.g();
            }
        }
    }

    public static final boolean b(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        C2143c4 c2143c4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this$0.c;
        if (gestureDetectorOnGestureListenerC2185ec != null && (c2143c4 = gestureDetectorOnGestureListenerC2185ec.z0) != null) {
            C2143c4.a(c2143c4, 6, true, null, 12);
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this$0.c;
        if (gestureDetectorOnGestureListenerC2185ec2 != null) {
            gestureDetectorOnGestureListenerC2185ec2.reload();
        }
        return true;
    }

    public static final boolean c(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        C2143c4 c2143c4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this$0.c;
        if (gestureDetectorOnGestureListenerC2185ec == null || !gestureDetectorOnGestureListenerC2185ec.canGoBack()) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this$0.c;
            if (gestureDetectorOnGestureListenerC2185ec2 != null && (c2143c4 = gestureDetectorOnGestureListenerC2185ec2.z0) != null) {
                C2143c4.a(c2143c4, 5, true, null, 12);
            }
            this$0.e = true;
            this$0.finish();
        } else {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec3 = this$0.c;
            if (gestureDetectorOnGestureListenerC2185ec3 != null) {
                gestureDetectorOnGestureListenerC2185ec3.goBack();
            }
        }
        return true;
    }

    public static final boolean d(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this$0.c;
        if (gestureDetectorOnGestureListenerC2185ec2 != null && gestureDetectorOnGestureListenerC2185ec2.canGoForward() && (gestureDetectorOnGestureListenerC2185ec = this$0.c) != null) {
            gestureDetectorOnGestureListenerC2185ec.goForward();
        }
        return true;
    }

    public final void a(RelativeLayout relativeLayout) {
        float f = U3.d().c;
        LinearLayout linearLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (48 * f));
        linearLayout.setOrientation(0);
        linearLayout.setId(65533);
        linearLayout.setWeightSum(100.0f);
        linearLayout.setBackgroundResource(R.drawable.bottom_bar);
        linearLayout.setBackgroundColor(-7829368);
        relativeLayout.setBackgroundColor(-7829368);
        layoutParams.addRule(12);
        if (B2.a(this)) {
            Df df = this.i;
            if (df != null) {
                df.a();
            }
            this.i = new Df(this, new C2322n5(layoutParams), this.h);
        }
        relativeLayout.addView(linearLayout, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 25.0f;
        C2495y3 c2495y3 = new C2495y3(this, (byte) 2, this.h);
        c2495y3.setOnTouchListener(new View.OnTouchListener() { // from class: 丨l丨l.IL1Iii
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.a(this.f20333ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y3, layoutParams2);
        C2495y3 c2495y32 = new C2495y3(this, (byte) 3, this.h);
        c2495y32.setOnTouchListener(new View.OnTouchListener() { // from class: 丨l丨l.ILil
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.b(this.f20334ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y32, layoutParams2);
        C2495y3 c2495y33 = new C2495y3(this, (byte) 4, this.h);
        c2495y33.setOnTouchListener(new View.OnTouchListener() { // from class: 丨l丨l.I1I
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.c(this.f20332ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y33, layoutParams2);
        C2495y3 c2495y34 = new C2495y3(this, (byte) 6, this.h);
        c2495y34.setOnTouchListener(new View.OnTouchListener() { // from class: 丨l丨l.I丨L
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.d(this.f20335ill, view, motionEvent);
            }
        });
        linearLayout.addView(c2495y34, layoutParams2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onConfigChanged");
        }
        super.onConfigurationChanged(newConfig);
        C2290l5 c2290l5 = this.a;
        if (c2290l5 != null) {
            c2290l5.b();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C2258j5 c2258j5;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        C2143c4 c2143c4;
        InterfaceC2459w fullScreenEventsListener;
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onDestroy");
        }
        int i = this.d;
        if (100 == i) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = l;
            if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                gestureDetectorOnGestureListenerC2185ec2.a(Gb.a("IN_CUSTOM_BROWSER", "onClose"));
            }
        } else if (102 == i && (c2258j5 = this.b) != null && c2258j5.e != null) {
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            c2258j5.a(Gb.a("IN_CUSTOM_EXPAND", "onClose"));
        }
        if (this.e) {
            int i2 = this.d;
            if (100 == i2) {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec3 = this.c;
                if (gestureDetectorOnGestureListenerC2185ec3 != null && (fullScreenEventsListener = gestureDetectorOnGestureListenerC2185ec3.getFullScreenEventsListener()) != null) {
                    try {
                        fullScreenEventsListener.b(this.c);
                        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec4 = this.c;
                        Intrinsics.checkNotNull(gestureDetectorOnGestureListenerC2185ec4);
                        gestureDetectorOnGestureListenerC2185ec4.b();
                        C2290l5 c2290l5 = this.a;
                        if (c2290l5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("orientationHandler");
                            c2290l5 = null;
                        }
                        GestureDetectorOnGestureListenerC2185ec orientationListener = this.c;
                        Intrinsics.checkNotNull(orientationListener);
                        c2290l5.getClass();
                        Intrinsics.checkNotNullParameter(orientationListener, "orientationListener");
                        c2290l5.b.remove(orientationListener);
                        c2290l5.a();
                        this.c = null;
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i2) {
                C2258j5 orientationListener2 = this.b;
                if (orientationListener2 != null) {
                    C2290l5 c2290l52 = this.a;
                    if (c2290l52 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("orientationHandler");
                        c2290l52 = null;
                    }
                    c2290l52.getClass();
                    Intrinsics.checkNotNullParameter(orientationListener2, "orientationListener");
                    c2290l52.b.remove(orientationListener2);
                    c2290l52.a();
                    P p = orientationListener2.c;
                    if (p != null) {
                        p.b();
                    }
                    RelativeLayout relativeLayout = orientationListener2.d;
                    if (relativeLayout != null) {
                        relativeLayout.removeAllViews();
                    }
                    Y3 y3 = orientationListener2.e;
                    if (y3 != null) {
                        C2225h4 c2225h4 = y3.c;
                        if (c2225h4 != null) {
                            c2225h4.destroy();
                        }
                        y3.c = null;
                        y3.d = null;
                        y3.e = null;
                        Df df = y3.g;
                        if (df != null) {
                            df.a();
                        }
                        y3.removeAllViews();
                    }
                    orientationListener2.a.clear();
                    orientationListener2.b = null;
                    orientationListener2.c = null;
                    orientationListener2.d = null;
                    orientationListener2.e = null;
                }
                this.b = null;
            }
        } else {
            int i3 = this.d;
            if (100 != i3 && 102 == i3) {
                C2258j5 orientationListener3 = this.b;
                if (orientationListener3 != null) {
                    C2290l5 c2290l53 = this.a;
                    if (c2290l53 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("orientationHandler");
                        c2290l53 = null;
                    }
                    c2290l53.getClass();
                    Intrinsics.checkNotNullParameter(orientationListener3, "orientationListener");
                    c2290l53.b.remove(orientationListener3);
                    c2290l53.a();
                    P p2 = orientationListener3.c;
                    if (p2 != null) {
                        p2.b();
                    }
                    RelativeLayout relativeLayout2 = orientationListener3.d;
                    if (relativeLayout2 != null) {
                        relativeLayout2.removeAllViews();
                    }
                    Y3 y32 = orientationListener3.e;
                    if (y32 != null) {
                        C2225h4 c2225h42 = y32.c;
                        if (c2225h42 != null) {
                            c2225h42.destroy();
                        }
                        y32.c = null;
                        y32.d = null;
                        y32.e = null;
                        Df df2 = y32.g;
                        if (df2 != null) {
                            df2.a();
                        }
                        y32.removeAllViews();
                    }
                    orientationListener3.a.clear();
                    orientationListener3.b = null;
                    orientationListener3.c = null;
                    orientationListener3.d = null;
                    orientationListener3.e = null;
                }
                this.b = null;
            }
            if (100 == this.d && (gestureDetectorOnGestureListenerC2185ec = this.c) != null && (c2143c4 = gestureDetectorOnGestureListenerC2185ec.z0) != null) {
                C2143c4.a(c2143c4, 9, true, null, 12);
            }
        }
        Df df3 = this.i;
        if (df3 != null) {
            df3.a();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        P p;
        InterfaceC2459w fullScreenEventsListener;
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onResume");
        }
        super.onResume();
        if (this.e) {
            return;
        }
        int i = this.d;
        if (100 == i) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.c;
            if (gestureDetectorOnGestureListenerC2185ec != null && (fullScreenEventsListener = gestureDetectorOnGestureListenerC2185ec.getFullScreenEventsListener()) != null) {
                try {
                    if (!this.f) {
                        this.f = true;
                        fullScreenEventsListener.a(this.c);
                    }
                } catch (Exception unused) {
                }
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = l;
            if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                gestureDetectorOnGestureListenerC2185ec2.a(Gb.a("IN_CUSTOM_BROWSER", "onVisible"));
                return;
            }
            return;
        }
        if (102 == i) {
            C2258j5 c2258j5 = this.b;
            if (c2258j5 != null && (p = c2258j5.c) != null) {
                p.c();
            }
            C2258j5 c2258j52 = this.b;
            if (c2258j52 == null || c2258j52.e == null) {
                return;
            }
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            c2258j52.a(Gb.a("IN_CUSTOM_EXPAND", "onVisible"));
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        C2258j5 c2258j5;
        Window window;
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onStart");
        }
        super.onStart();
        L3 l3 = L3.a;
        if (l3.B()) {
            if (this.j == null) {
                this.j = new OnBackInvokedCallback() { // from class: 丨l丨l.l丨Li1LL
                    public final void onBackInvoked() {
                        InMobiAdActivity.a(this.f33966IL1Iii);
                    }
                };
            }
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
        }
        if (this.e || 102 != this.d || (c2258j5 = this.b) == null) {
            return;
        }
        P p = c2258j5.c;
        if (p != null) {
            p.g();
        }
        InterfaceC2475x interfaceC2475x = c2258j5.b;
        if (interfaceC2475x != null) {
            if ((interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec ? ((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).S0 : false) && !l3.z() && l3.F()) {
                Object obj = c2258j5.a.get();
                InMobiAdActivity inMobiAdActivity = obj instanceof InMobiAdActivity ? (InMobiAdActivity) obj : null;
                if (inMobiAdActivity == null || (window = inMobiAdActivity.getWindow()) == null) {
                    return;
                }
                window.getDecorView().setSystemUiVisibility(5638);
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        C2258j5 c2258j5;
        P p;
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onStop");
        }
        super.onStop();
        if (L3.a.B() && this.j != null) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
        if (this.e || (c2258j5 = this.b) == null || (p = c2258j5.c) == null) {
            return;
        }
        p.d();
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a();
    }

    @Override // android.app.Activity
    public final void onPause() {
        C2258j5 c2258j5;
        super.onPause();
        int i = this.d;
        if (100 == i) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = l;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                gestureDetectorOnGestureListenerC2185ec.a(Gb.a("IN_CUSTOM_BROWSER", "onHidden"));
                return;
            }
            return;
        }
        if (102 == i && (c2258j5 = this.b) != null && c2258j5.e != null) {
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            c2258j5.a(Gb.a("IN_CUSTOM_EXPAND", "onHidden"));
        }
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onMultiWindowModeChanged(z, newConfig);
        onMultiWindowModeChanged(z);
    }

    public static final boolean a(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        C2143c4 c2143c4;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this$0.c;
            if (gestureDetectorOnGestureListenerC2185ec != null && (c2143c4 = gestureDetectorOnGestureListenerC2185ec.z0) != null) {
                C2143c4.a(c2143c4, 5, true, null, 12);
            }
            this$0.e = true;
            this$0.finish();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public final void a() {
        C2143c4 c2143c4;
        P p;
        InterfaceC2513z5 interfaceC2513z5 = this.h;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
            ((A5) interfaceC2513z5).c("InMobiAdActivity", "onBackPressed");
        }
        int i = this.d;
        if (i == 102) {
            InterfaceC2513z5 interfaceC2513z52 = this.h;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
                ((A5) interfaceC2513z52).c("InMobiAdActivity", "back pressed on ad");
            }
            C2258j5 c2258j5 = this.b;
            if (c2258j5 == null || (p = c2258j5.c) == null) {
                return;
            }
            p.a();
            return;
        }
        if (i == 100) {
            InterfaceC2513z5 interfaceC2513z53 = this.h;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("InMobiAdActivity", "TAG");
                ((A5) interfaceC2513z53).c("InMobiAdActivity", "back pressed in browser");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.c;
            if (gestureDetectorOnGestureListenerC2185ec != null && (c2143c4 = gestureDetectorOnGestureListenerC2185ec.z0) != null) {
                C2143c4.a(c2143c4, 7, true, null, 12);
            }
            this.e = true;
            finish();
        }
    }
}
