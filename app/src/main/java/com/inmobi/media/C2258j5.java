package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.C2258j5;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2258j5 implements InterfaceC2406sa {
    public final WeakReference a;
    public InterfaceC2475x b;
    public P c;
    public RelativeLayout d;
    public Y3 e;
    public EnumC2359pa f;
    public float g;
    public InterfaceC2513z5 h;
    public final C2242i5 i;
    public final C2226h5 j;

    public final void a(Intent intent, SparseArray adContainers) {
        Y3 y3;
        Window window;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(adContainers, "adContainers");
        if (!intent.hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
            b();
            return;
        }
        InterfaceC2475x interfaceC2475x = (InterfaceC2475x) adContainers.get(intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
        if (interfaceC2475x == null) {
            b();
            return;
        }
        int intExtra = intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
        if (intExtra == 0) {
            InterfaceC2459w fullScreenEventsListener = interfaceC2475x.getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                fullScreenEventsListener.a();
            }
            b();
            return;
        }
        if (intent.getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false) && (this.a.get() instanceof InMobiAdActivity)) {
            Object obj = this.a.get();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
            if (!((InMobiAdActivity) obj).g) {
                Object obj2 = this.a.get();
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                ((InMobiAdActivity) obj2).g = true;
                if (!(interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec) ? false : ((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).S0) {
                    InterfaceC2513z5 interfaceC2513z5 = this.h;
                    if (interfaceC2513z5 != null) {
                        ((A5) interfaceC2513z5).a("InMobiActivityViewHandler", "showInImmersiveMode");
                    }
                    Object obj3 = this.a.get();
                    InMobiAdActivity inMobiAdActivity = obj3 instanceof InMobiAdActivity ? (InMobiAdActivity) obj3 : null;
                    if (inMobiAdActivity != null && (window = inMobiAdActivity.getWindow()) != null) {
                        L3 l3 = L3.a;
                        if (l3.z()) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.layoutInDisplayCutoutMode = 3;
                            window.setAttributes(attributes);
                            WindowCompat.setDecorFitsSystemWindows(window, false);
                        } else if (l3.x()) {
                            WindowManager.LayoutParams attributes2 = window.getAttributes();
                            attributes2.layoutInDisplayCutoutMode = 1;
                            window.setAttributes(attributes2);
                            WindowCompat.setDecorFitsSystemWindows(window, false);
                        }
                        if (l3.z()) {
                            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                            if (insetsController != null) {
                                insetsController.setSystemBarsBehavior(2);
                            }
                            if (insetsController != null) {
                                insetsController.hide(WindowInsetsCompat.Type.systemBars());
                            }
                            if (insetsController != null) {
                                insetsController.hide(WindowInsetsCompat.Type.displayCutout());
                            }
                        } else if (l3.F()) {
                            window.getDecorView().setSystemUiVisibility(5638);
                        }
                    }
                } else {
                    Activity activity = (Activity) this.a.get();
                    if (activity != null) {
                        Intrinsics.checkNotNullParameter(activity, "<this>");
                        try {
                            activity.requestWindowFeature(1);
                            activity.getWindow().setFlags(1024, 1024);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if ((200 == intExtra && !Intrinsics.areEqual("html", interfaceC2475x.getMarkupType())) || ((202 == intExtra && !Intrinsics.areEqual("htmlUrl", interfaceC2475x.getMarkupType())) || (201 == intExtra && !Intrinsics.areEqual("inmobiJson", interfaceC2475x.getMarkupType())))) {
            InterfaceC2459w fullScreenEventsListener2 = interfaceC2475x.getFullScreenEventsListener();
            if (fullScreenEventsListener2 != null) {
                fullScreenEventsListener2.a();
            }
            b();
            return;
        }
        try {
            this.b = interfaceC2475x;
            interfaceC2475x.setFullScreenActivityContext((Activity) this.a.get());
            a();
            Activity activity2 = (Activity) this.a.get();
            if (activity2 != null) {
                RelativeLayout relativeLayout = new RelativeLayout(activity2);
                relativeLayout.setId(65534);
                this.d = relativeLayout;
            }
            a(interfaceC2475x);
            P p = this.c;
            if (p != null) {
                p.f();
            }
            Activity activity3 = (Activity) this.a.get();
            if (activity3 != null) {
                FrameLayout frameLayout = (FrameLayout) activity3.findViewById(R.id.content);
                RelativeLayout relativeLayout2 = frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null;
                RelativeLayout relativeLayout3 = this.d;
                if (relativeLayout3 != null && relativeLayout2 != null) {
                    RelativeLayout relativeLayout4 = (RelativeLayout) relativeLayout2.findViewById(65534);
                    if (relativeLayout4 != null) {
                        relativeLayout2.removeView(relativeLayout4);
                    }
                    relativeLayout2.addView(relativeLayout3);
                    P p2 = this.c;
                    if (p2 != null) {
                        p2.e();
                    }
                }
            }
            if (interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec) {
                ((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).setEmbeddedBrowserJsCallbacks(this.j);
            }
            if ((interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec) && (y3 = this.e) != null) {
                y3.setUserLeftApplicationListener(((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).getListener());
            }
        } catch (Exception e) {
            interfaceC2475x.setFullScreenActivityContext(null);
            InterfaceC2459w fullScreenEventsListener3 = interfaceC2475x.getFullScreenEventsListener();
            if (fullScreenEventsListener3 != null) {
                fullScreenEventsListener3.a();
            }
            b();
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public C2258j5(InMobiAdActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new WeakReference(activity);
        this.f = AbstractC2375qa.a(U3.g());
        this.g = 1.0f;
        this.i = new C2242i5(this);
        this.j = new C2226h5(this);
    }

    public final void b() {
        Activity activity = (Activity) this.a.get();
        if (activity instanceof InMobiAdActivity) {
            ((InMobiAdActivity) activity).finish();
        }
    }

    public final void c() {
        V3 v3D;
        if (this.e == null) {
            return;
        }
        InterfaceC2475x interfaceC2475x = this.b;
        if (interfaceC2475x == null) {
            v3D = U3.d();
        } else {
            if (!(!(interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec) ? false : ((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).S0)) {
                Activity activity = (Activity) this.a.get();
                if (activity != null) {
                    Intrinsics.checkNotNull(activity);
                    if (B2.a(activity)) {
                    }
                }
                v3D = U3.d();
            }
            v3D = U3.h();
        }
        float f = v3D.a;
        float f2 = v3D.c;
        float f3 = f * f2;
        float f4 = v3D.b * f2;
        if (AbstractC2375qa.b(this.f)) {
            a(MathKt.roundToInt((1 - this.g) * f3), -1);
        } else {
            a(-1, MathKt.roundToInt((1 - this.g) * f4));
        }
    }

    public final void d() {
        try {
            final Y3 y3 = this.e;
            if (y3 != null) {
                ViewParent parent = y3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(y3);
                }
                ViewParent parent2 = y3.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.post(new Runnable() { // from class: i丨l.丨i1iIiI
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2258j5.a(y3);
                        }
                    });
                }
            }
            Y3 y32 = this.e;
            if (y32 != null) {
                C2225h4 c2225h4 = y32.c;
                if (c2225h4 != null) {
                    c2225h4.destroy();
                }
                y32.c = null;
                y32.d = null;
                y32.e = null;
                Df df = y32.g;
                if (df != null) {
                    df.a();
                }
                y32.removeAllViews();
            }
            this.e = null;
            GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
            a(Gb.a("IN_CUSTOM_EXPAND", "onClose"));
        } catch (Exception unused) {
        }
    }

    public final void a() {
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        if ((frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null) != null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setId(65519);
        relativeLayout.setBackgroundColor(0);
        frameLayout.removeAllViews();
        frameLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r1 = new com.inmobi.media.V4(r4.a, r5, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.inmobi.media.InterfaceC2475x r5) {
        /*
            r4 = this;
            java.lang.ref.WeakReference r0 = r4.a
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 != 0) goto Lb
            goto Lf
        Lb:
            android.widget.RelativeLayout r0 = r4.d
            if (r0 != 0) goto L10
        Lf:
            return
        L10:
            java.lang.String r1 = r5.getMarkupType()
            int r2 = r1.hashCode()
            r3 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r2 == r3) goto L40
            r3 = 3213227(0x3107ab, float:4.50269E-39)
            if (r2 == r3) goto L30
            r3 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r2 != r3) goto L67
            java.lang.String r2 = "htmlUrl"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
            goto L38
        L30:
            java.lang.String r2 = "html"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
        L38:
            com.inmobi.media.V4 r1 = new com.inmobi.media.V4
            java.lang.ref.WeakReference r2 = r4.a
            r1.<init>(r2, r5, r0)
            goto L4f
        L40:
            java.lang.String r2 = "inmobiJson"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
            com.inmobi.media.z6 r1 = new com.inmobi.media.z6
            java.lang.ref.WeakReference r2 = r4.a
            r1.<init>(r2, r5, r0)
        L4f:
            r4.c = r1
            com.inmobi.media.pa r0 = r4.f
            r1.a(r0)
            float r0 = r4.g
            r1.c = r0
            boolean r0 = r5 instanceof com.inmobi.media.GestureDetectorOnGestureListenerC2185ec
            if (r0 != 0) goto L60
            r5 = 0
            goto L64
        L60:
            com.inmobi.media.ec r5 = (com.inmobi.media.GestureDetectorOnGestureListenerC2185ec) r5
            boolean r5 = r5.S0
        L64:
            r1.d = r5
            return
        L67:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "InMobiActivityViewHandler: Unknown Markup type"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2258j5.a(com.inmobi.media.x):void");
    }

    public final void a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        InterfaceC2475x interfaceC2475x = this.b;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) interfaceC2475x : null;
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            gestureDetectorOnGestureListenerC2185ec.a(jsonObject);
        }
    }

    @Override // com.inmobi.media.InterfaceC2406sa
    public final void a(EnumC2359pa orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (((Activity) this.a.get()) == null) {
            return;
        }
        P p = this.c;
        if (p != null) {
            p.a(orientation);
        }
        EnumC2359pa enumC2359pa = this.f;
        if (enumC2359pa != orientation && AbstractC2375qa.b(enumC2359pa) != AbstractC2375qa.b(orientation)) {
            Objects.toString(orientation);
            this.f = orientation;
            P p2 = this.c;
            if (p2 != null) {
                p2.e();
            }
            c();
            return;
        }
        Objects.toString(orientation);
        this.f = orientation;
    }

    public static final void a(C2258j5 c2258j5) {
        c2258j5.g = 1.0f;
        P p = c2258j5.c;
        if (p != null) {
            p.c = 1.0f;
            p.e();
        }
        Y3 y3 = c2258j5.e;
        if (y3 != null) {
            y3.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        }
        c2258j5.d();
    }

    public static final void a(Y3 this_run) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this_run.getParent().requestLayout();
    }

    public final void a(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        AbstractC2375qa.b(this.f);
        if (AbstractC2375qa.b(this.f)) {
            layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(11);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(12);
        }
        RelativeLayout relativeLayout = (RelativeLayout) ((FrameLayout) activity.findViewById(R.id.content)).findViewById(65519);
        Intrinsics.checkNotNull(relativeLayout);
        if (((RelativeLayout) relativeLayout.findViewById(65518)) != null) {
            Y3 y3 = this.e;
            if (y3 == null) {
                return;
            }
            y3.setLayoutParams(layoutParams);
            return;
        }
        Y3 y32 = this.e;
        if (y32 != null) {
            relativeLayout.addView(y32, layoutParams);
        }
    }
}
