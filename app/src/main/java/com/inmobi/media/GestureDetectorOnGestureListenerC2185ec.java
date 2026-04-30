package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.webkit.Profile;
import com.facebook.share.internal.ShareConstants;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.GestureDetectorOnGestureListenerC2185ec;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class GestureDetectorOnGestureListenerC2185ec extends X1 implements InterfaceC2475x, InterfaceC2141c2, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, InterfaceC2406sa, InterfaceC2503yb {
    public static final Gb Y0 = new Gb();
    public static final Eb Z0 = new Eb();
    public static final String a1 = GestureDetectorOnGestureListenerC2185ec.class.getSimpleName();
    public static final C2477x1 b1 = new C2477x1((Object) Boolean.FALSE, (Function0) Fb.a, false, true);
    public JSONObject A;
    public InterfaceC2109a4 A0;
    public boolean B;
    public String B0;
    public boolean C;
    public C2390ra C0;
    public boolean D;
    public C2333o0 D0;
    public boolean E;
    public final AtomicBoolean E0;
    public EnumC2171df F;
    public boolean F0;
    public boolean G;
    public I G0;
    public boolean H;
    public String H0;
    public String I;
    public boolean I0;
    public final AtomicBoolean J;
    public Df J0;
    public final Object K;
    public boolean K0;
    public final Object L;
    public Map L0;
    public boolean M;
    public final Jb M0;
    public final boolean N;
    public final C2168dc N0;
    public View O;
    public String O0;
    public WebChromeClient.CustomViewCallback P;
    public final Ub P0;
    public int Q;
    public final Pb Q0;
    public boolean R;
    public final Hb R0;
    public boolean S;
    public boolean S0;
    public long T;
    public C2176e3 T0;
    public String U;
    public final Vb U0;
    public final AtomicBoolean V;
    public final Xb V0;
    public C2329nc W;
    public final Wb W0;
    public Bf X0;
    public final Lazy a0;
    public final byte b;
    public Ia b0;
    public final Set c;
    public final Lazy c0;
    public String d;
    public String d0;
    public final boolean e;
    public Map e0;
    public String f;
    public InterfaceC2124b2 f0;
    public long g;
    public InterfaceC2475x g0;
    public final C2233hc h;
    public boolean h0;
    public final InterfaceC2513z5 i;
    public boolean i0;
    public final Cc j;
    public InterfaceC2105a0 j0;
    public final tf k;
    public Xe k0;
    public final Q l;
    public final boolean l0;
    public Ha m;
    public int m0;
    public byte n;
    public String n0;
    public final Bd o;
    public int[] o0;
    public final Lazy p;
    public long p0;
    public WeakReference q;
    public int q0;
    public WeakReference r;
    public final Ib r0;
    public AbstractC2217gc s;
    public final Sb s0;
    public final Zb t;
    public int t0;
    public String u;
    public int u0;
    public F7 v;
    public final C2515z7 v0;
    public AdConfig w;
    public final GestureDetector w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public JSONObject z;
    public C2143c4 z0;

    public static final void a(GestureDetectorOnGestureListenerC2185ec renderView, byte[] overlayBytes, WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(renderView, "this$0");
        Intrinsics.checkNotNullParameter(overlayBytes, "$overlayBytes");
        Intrinsics.checkNotNullParameter(watermarkData, "$watermarkData");
        if (renderView.V.get()) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5 = renderView.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "adding overlay to renderview");
        }
        Context context = renderView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FrameLayout overlayLayout = nf.a(context, overlayBytes, watermarkData.getAlpha());
        Intrinsics.checkNotNullParameter(overlayLayout, "overlayLayout");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (renderView.getParent() != null) {
            ViewParent parent = renderView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).addView(overlayLayout, 0);
        }
        renderView.getViewableAd().a(overlayLayout, FriendlyObstructionPurpose.NOT_VISIBLE);
        renderView.V.set(true);
    }

    public static /* synthetic */ void getAdType$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getCloseAssetArea$annotations() {
    }

    public static /* synthetic */ void getImpressionType$annotations() {
    }

    public static /* synthetic */ void getMarkupType$annotations() {
    }

    public static /* synthetic */ void getMarkupTypeAdUnit$annotations() {
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    public static /* synthetic */ void getViewState$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getWindowInsetListener$annotations() {
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "destroyContainer "));
        }
        h();
        this.k.b(Qb.a);
        removeAllViews();
        AdConfig.OmidConfig omidConfig = getMAdConfig().getViewability().getOmidConfig();
        if (this.l0 && omidConfig.isOmidEnabled()) {
            AbstractC2327na.a.getClass();
            if (Omid.isActive()) {
                new C2249ic(this, omidConfig.getWebViewRetainTime()).a();
                return;
            }
        }
        super.destroy();
    }

    public final void c(boolean z) {
        C2333o0 c2333o0;
        AdQualityControl adQualityControl;
        Activity activity;
        C2333o0 c2333o02;
        AdQualityControl adQualityControl2;
        EnumC2171df enumC2171df = z ? EnumC2171df.c : EnumC2171df.b;
        if (this.F == enumC2171df || this.M) {
            return;
        }
        this.F = enumC2171df;
        if (z) {
            getListener().i(this);
        }
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "fireViewableChange " + this + ' ' + z);
        }
        c("window.mraidview.broadcastEvent('viewableChange'," + z + ");");
        C2333o0 c2333o03 = this.D0;
        if (c2333o03 != null) {
            EnumC2171df adViewableStatus = this.F;
            Intrinsics.checkNotNullParameter(adViewableStatus, "adViewableStatus");
            c2333o03.h = adViewableStatus;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str = a1;
            StringBuilder sbA = H6.a(str, "TAG", "fireAQSession - ");
            sbA.append(getAdType());
            sbA.append(" type - sdk - ");
            sbA.append(Build.VERSION.SDK_INT);
            ((A5) interfaceC2513z52).a(str, sbA.toString());
        }
        if (!Intrinsics.areEqual(getAdType(), com.safedk.android.analytics.brandsafety.m.w) || Build.VERSION.SDK_INT < 29 || (activity = (Activity) this.q.get()) == null) {
            C2333o0 c2333o04 = this.D0;
            if (c2333o04 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityManager");
                c2333o0 = null;
            } else {
                c2333o0 = c2333o04;
            }
            c2333o0.getClass();
            Intrinsics.checkNotNullParameter(this, "adView");
            if (!c2333o0.a()) {
                c2333o0.a("session state invalid");
                return;
            }
            c2333o0.a("session start trigger...");
            c2333o0.c.set(true);
            AdQualityControl adQualityControl3 = c2333o0.g;
            if (adQualityControl3 == null || !adQualityControl3.getTakeScreenshot() || (adQualityControl = c2333o0.g) == null) {
                return;
            }
            c2333o0.a(this, (long) (adQualityControl.getScreenshotDelayInSeconds() * 1000), false, (Jb) null);
            return;
        }
        C2333o0 c2333o05 = this.D0;
        if (c2333o05 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adQualityManager");
            c2333o02 = null;
        } else {
            c2333o02 = c2333o05;
        }
        c2333o02.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!c2333o02.a()) {
            c2333o02.a("session state invalid");
            return;
        }
        c2333o02.a("session start trigger...");
        c2333o02.c.set(true);
        AdQualityControl adQualityControl4 = c2333o02.g;
        if (adQualityControl4 == null || !adQualityControl4.getTakeScreenshot() || (adQualityControl2 = c2333o02.g) == null) {
            return;
        }
        c2333o02.a(activity, (long) (adQualityControl2.getScreenshotDelayInSeconds() * 1000), false, (Jb) null);
    }

    public final void d(String str) {
        C2329nc c2329nc = this.W;
        if (c2329nc != null) {
            c2329nc.b();
        }
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z5).a(str2, Ob.a(this, str2, "TAG", "loadDataInWebView "));
        }
        this.M = false;
        if (this.J.get()) {
            return;
        }
        Intrinsics.checkNotNull(str);
        InMobiNetworkBridge.webviewLoadDataWithBaseURL(this, "", str, "text/html", "UTF-8", null);
    }

    @Override // com.inmobi.media.X1, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void e(String str) {
        C2329nc c2329nc = this.W;
        if (c2329nc != null) {
            c2329nc.b();
        }
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z5).a(str2, Ob.a(this, str2, "TAG", "loadUrlInWebView "));
        }
        this.M = false;
        if (this.J.get() || str == null) {
            return;
        }
        InMobiNetworkBridge.webviewLoadUrl(this, str);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.inmobi.media.M6, still in use, count: 2, list:
          (r0v2 com.inmobi.media.M6) from 0x008e: MOVE (r18v0 com.inmobi.media.M6) = (r0v2 com.inmobi.media.M6)
          (r0v2 com.inmobi.media.M6) from 0x0042: MOVE (r18v2 com.inmobi.media.M6) = (r0v2 com.inmobi.media.M6)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // com.inmobi.media.X1
    public final com.inmobi.media.M6 f() {
        /*
            r19 = this;
            r5 = r19
            com.inmobi.media.z5 r0 = r5.i
            if (r0 == 0) goto L15
            java.lang.String r1 = com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.a1
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "initLandingPageHandler "
            java.lang.String r2 = com.inmobi.media.Ob.a(r5, r1, r2, r3)
            com.inmobi.media.A5 r0 = (com.inmobi.media.A5) r0
            r0.a(r1, r2)
        L15:
            com.inmobi.media.N6 r2 = new com.inmobi.media.N6
            boolean r0 = r5.e
            java.lang.String r1 = r5.f
            com.inmobi.commons.core.configs.AdConfig r3 = r5.getAdConfig()
            boolean r3 = r3.getCctEnabled()
            com.inmobi.commons.core.configs.AdConfig r4 = r5.getAdConfig()
            boolean r4 = r4.getPartialTabsEnabled()
            r2.<init>(r0, r1, r3, r4)
            com.inmobi.media.M6 r0 = new com.inmobi.media.M6
            android.content.Context r1 = r5.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.inmobi.media.Pb r3 = r5.Q0
            com.inmobi.media.Ub r4 = r5.P0
            boolean r6 = r5.e
            if (r6 == 0) goto L46
            r6 = 0
            r18 = r0
            goto Lad
        L46:
            com.inmobi.media.S6 r7 = new com.inmobi.media.S6
            com.inmobi.media.hc r6 = r5.h
            if (r6 == 0) goto L55
            com.inmobi.media.Z r6 = r6.a
            if (r6 == 0) goto L55
            long r8 = r6.l()
            goto L57
        L55:
            r8 = 0
        L57:
            java.lang.String r6 = r5.getImpressionId()
            java.lang.String r10 = ""
            if (r6 != 0) goto L60
            r6 = r10
        L60:
            com.inmobi.media.hc r11 = r5.h
            if (r11 == 0) goto L6e
            com.inmobi.media.Z r11 = r11.a
            if (r11 == 0) goto L6e
            java.lang.String r11 = r11.m()
            if (r11 != 0) goto L6f
        L6e:
            r11 = r10
        L6f:
            com.inmobi.media.hc r12 = r5.h
            if (r12 == 0) goto L7d
            com.inmobi.media.Z r12 = r12.a
            if (r12 == 0) goto L7d
            java.lang.String r12 = r12.b()
            if (r12 != 0) goto L7e
        L7d:
            r12 = r10
        L7e:
            com.inmobi.media.hc r13 = r5.h
            if (r13 == 0) goto L86
            java.lang.String r14 = r13.b
            if (r14 != 0) goto L87
        L86:
            r14 = r10
        L87:
            if (r13 == 0) goto L8d
            java.lang.String r15 = r13.e
            if (r15 != 0) goto L8e
        L8d:
            r15 = r10
        L8e:
            r18 = r0
            if (r13 == 0) goto L98
            java.lang.String r0 = r13.c
            if (r0 != 0) goto L97
            goto L98
        L97:
            r10 = r0
        L98:
            if (r13 == 0) goto L9f
            boolean r0 = r13.g
        L9c:
            r16 = r0
            goto La1
        L9f:
            r0 = 0
            goto L9c
        La1:
            java.lang.String r0 = r5.f
            r17 = r0
            r13 = r14
            r14 = r15
            r15 = r10
            r10 = r6
            r7.<init>(r8, r10, r11, r12, r13, r14, r15, r16, r17)
            r6 = r7
        Lad:
            com.inmobi.media.z5 r7 = r5.i
            r0 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.f():com.inmobi.media.M6");
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @Nullable
    public Object getDataModel() {
        return null;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @Nullable
    public View getVideoContainerView() {
        return null;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(6)) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "fling gesture is disabled from config");
            }
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(motionEvent == null ? new JSONArray() : new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(motionEvent.getX())), Integer.valueOf(B2.c(motionEvent.getY()))})));
            jSONArray.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(e2.getX())), Integer.valueOf(B2.c(e2.getY()))})));
            jSONArray.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(f), Float.valueOf(f2)})));
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.i;
            if (interfaceC2513z52 != null) {
                String TAG2 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "Exception in onFling", e);
            }
        }
        c("window.imraidview.onGestureDetected('6', '" + jSONArray + "');");
        return false;
    }

    @Override // com.inmobi.media.X1, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        boolean z = this.e;
        if (z && !this.S) {
            this.S = true;
            SparseArray sparseArray = InMobiAdActivity.k;
            Y0.getClass();
            JSONObject jsonObject = Gb.a("IN_CUSTOM_BROWSER", "onScroll");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = InMobiAdActivity.l;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                gestureDetectorOnGestureListenerC2185ec.a(jsonObject);
            }
        } else if (!z) {
            C2170de scrollThrottler = getScrollThrottler();
            scrollThrottler.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - scrollThrottler.b < scrollThrottler.a) {
                scrollThrottler.b = jElapsedRealtime;
            } else {
                scrollThrottler.b = jElapsedRealtime;
                if (getRenderingConfig().getSupportedGestures().contains(8)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        jSONArray.put(motionEvent == null ? new JSONArray() : new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(motionEvent.getX())), Integer.valueOf(B2.c(motionEvent.getY()))})));
                        jSONArray.put(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(B2.c(e2.getX())), Integer.valueOf(B2.c(e2.getY()))})));
                    } catch (Exception e) {
                        InterfaceC2513z5 interfaceC2513z5 = this.i;
                        if (interfaceC2513z5 != null) {
                            String TAG = a1;
                            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                            ((A5) interfaceC2513z5).a(TAG, "Exception in onScroll", e);
                        }
                    }
                    c("window.imraidview.onGestureDetected('8', '" + jSONArray + "');");
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GestureDetectorOnGestureListenerC2185ec(Context context, byte b, Set set, String str, boolean z, String str2, long j, C2233hc c2233hc, InterfaceC2513z5 interfaceC2513z5, Cc route, tf webViewFactory, Q q, int i) {
        Set set2 = (i & 4) != 0 ? null : set;
        String str3 = (i & 8) != 0 ? null : str;
        boolean z2 = (i & 16) != 0 ? false : z;
        String landingScheme = (i & 32) != 0 ? "DEFAULT" : str2;
        long j2 = (i & 64) != 0 ? -1L : j;
        C2233hc c2233hc2 = (i & 128) != 0 ? null : c2233hc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(landingScheme, "landingScheme");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        super(applicationContext);
        this.b = b;
        this.c = set2;
        this.d = str3;
        this.e = z2;
        this.f = landingScheme;
        this.g = j2;
        this.h = c2233hc2;
        this.i = interfaceC2513z5;
        this.j = route;
        this.k = webViewFactory;
        this.l = q;
        this.m = new Yb(this);
        this.o = new Bd(interfaceC2513z5);
        this.p = LazyKt.lazy(new C2134bc(this));
        this.q = new WeakReference(null);
        this.t = new Zb();
        this.u = Profile.DEFAULT_PROFILE_NAME;
        this.B = true;
        this.C = true;
        this.E = true;
        this.F = EnumC2171df.a;
        this.J = new AtomicBoolean(false);
        this.K = new Object();
        this.L = new Object();
        this.N = true;
        this.Q = -1;
        this.T = Long.MIN_VALUE;
        this.V = new AtomicBoolean(false);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.a0 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new C2117ac(this));
        this.c0 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) Tb.a);
        this.r0 = new Ib(this);
        this.s0 = new Sb(this);
        this.t0 = Integer.MIN_VALUE;
        this.u0 = Integer.MIN_VALUE;
        this.E0 = new AtomicBoolean(true);
        this.M0 = new Jb(this);
        this.N0 = new C2168dc(this);
        this.O0 = "html";
        this.P0 = new Ub(this);
        this.Q0 = new Pb(this);
        this.R0 = new Hb(this);
        String TAG = a1;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        toString();
        Y0.getClass();
        b1.a();
        this.g0 = this;
        this.l0 = true;
        this.C0 = new C2390ra();
        this.v0 = new C2515z7(this);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        gestureDetector.setOnDoubleTapListener(this);
        gestureDetector.setIsLongpressEnabled(b == 1);
        this.w0 = gestureDetector;
        if (c2233hc2 != null) {
            this.W = new C2329nc(c2233hc2);
        }
        Cb.a(this, interfaceC2513z5);
        if (q != null) {
            setAdType(q.a);
            this.S0 = q.b;
            this.T = q.c;
            this.i0 = q.d;
            setCreativeId(q.e);
            this.j0 = q.i;
            this.n0 = q.j;
            String str4 = q.g;
            if (str4 != null) {
                this.O0 = str4;
            }
            String str5 = q.h;
            if (str5 != null) {
                setAdSize(str5);
            }
            setTelemetryManagerMap(q.k);
            String str6 = q.f;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "creativeType " + this + ' ' + str6);
            }
            this.B0 = str6;
        }
        this.U0 = new Vb(this);
        this.V0 = new Xb(this);
        this.W0 = new Wb(this);
        this.X0 = (this.S0 || B2.a(context)) ? new Bf(0, 44, 44, 0) : new Bf(0, 0, 0, 0);
    }

    private final TelemetryConfig.LandingPageConfig getLandingPageConfig() {
        return (TelemetryConfig.LandingPageConfig) this.c0.getValue();
    }

    private final C2170de getScrollThrottler() {
        return (C2170de) this.a0.getValue();
    }

    private final void setAdSize(String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z5).a(str2, Ob.a(this, str2, "TAG", "setAdSize "));
        }
        V3 v3 = U3.a;
        this.m0 = (int) (U3.b() * Integer.parseInt(((String[]) new Regex("x").split(str, 0).toArray(new String[0]))[0]));
        this.p0 = ((int) (U3.b() * Integer.parseInt(((String[]) new Regex("x").split(str, 0).toArray(new String[0]))[1]))) * this.m0;
    }

    public final void A() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "updateActivitiesOrientationProperties "));
        }
        Activity activity = (Activity) this.q.get();
        if (activity == null || !(activity instanceof InMobiAdActivity)) {
            return;
        }
        C2390ra orientationProperties = this.C0;
        Intrinsics.checkNotNullParameter(orientationProperties, "orientationProperties");
        C2290l5 c2290l5 = ((InMobiAdActivity) activity).a;
        if (c2290l5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orientationHandler");
            c2290l5 = null;
        }
        c2290l5.a(orientationProperties);
    }

    public final void B() {
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).execute(new Runnable() { // from class: i丨l.i丨I1丨II
            @Override // java.lang.Runnable
            public final void run() {
                GestureDetectorOnGestureListenerC2185ec.c(this.f16373ill);
            }
        });
    }

    public final void g() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "deferredDestroy "));
        }
        super.destroy();
    }

    @Nullable
    public final Q getAdMetaData() {
        return this.l;
    }

    @Nullable
    public final InterfaceC2105a0 getAdPodHandler() {
        return this.j0;
    }

    @NotNull
    public final C2333o0 getAdQualityManager() {
        C2333o0 c2333o0 = this.D0;
        if (c2333o0 != null) {
            return c2333o0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adQualityManager");
        return null;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @Nullable
    public String getAdType() {
        return this.d0;
    }

    public final boolean getAllowAutoRedirection() {
        return this.i0;
    }

    @Nullable
    public final String getBeaconUrl() {
        return this.H0;
    }

    @NotNull
    public final Bf getCloseAssetArea() {
        return this.X0;
    }

    public final long getConfiguredArea() {
        return this.p0;
    }

    @NotNull
    public Context getContainerContext() {
        Activity activity = (Activity) this.q.get();
        if (activity != null) {
            return activity;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Nullable
    public final String getContentURL() {
        return this.n0;
    }

    @Nullable
    public final C2176e3 getContextualDataHandler() {
        return this.T0;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @Nullable
    public String getCreativeId() {
        return this.U;
    }

    @NotNull
    public final String getCurrentPosition() {
        JSONObject jSONObject = this.A;
        String string = jSONObject != null ? jSONObject.toString() : null;
        return string == null ? "" : string;
    }

    @NotNull
    public final Object getCurrentPositionMonitor() {
        return this.L;
    }

    @WorkerThread
    public final int getCurrentRenderingPodAdIndex() {
        InterfaceC2105a0 interfaceC2105a0 = this.j0;
        if (interfaceC2105a0 != null) {
            return ((S0) interfaceC2105a0).l(this);
        }
        return 0;
    }

    @NotNull
    public final String getDefaultPosition() {
        JSONObject jSONObject = this.z;
        String string = jSONObject != null ? jSONObject.toString() : null;
        return string == null ? "" : string;
    }

    @NotNull
    public final Object getDefaultPositionMonitor() {
        return this.K;
    }

    @Nullable
    public final InterfaceC2109a4 getEmbeddedBrowserJsCallbacks() {
        return this.A0;
    }

    @Nullable
    public final I getExposureTracker() {
        return this.G0;
    }

    @Nullable
    public Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        return this.e0;
    }

    @Nullable
    public final Activity getFullScreenActivity() {
        return (Activity) this.q.get();
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @NotNull
    public InterfaceC2459w getFullScreenEventsListener() {
        return this.U0;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @Nullable
    public String getImpressionId() {
        return this.d;
    }

    public final byte getImpressionType() {
        return this.n;
    }

    @NotNull
    public final String getLandingScheme() {
        return this.f;
    }

    @NotNull
    public final AbstractC2217gc getListener() {
        AbstractC2217gc abstractC2217gc = this.s;
        if (abstractC2217gc != null) {
            return abstractC2217gc;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "listener getter "));
        }
        Eb eb = Z0;
        this.s = eb;
        return eb;
    }

    @NotNull
    public final AdConfig getMAdConfig() {
        AdConfig adConfig = this.w;
        if (adConfig != null) {
            return adConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdConfig");
        return null;
    }

    @Nullable
    public final String getMCreativeType() {
        return this.B0;
    }

    public final int getMImpressionMinPercentageViewed() {
        return this.u0;
    }

    public final int getMImpressionMinTimeViewed() {
        return this.t0;
    }

    @Nullable
    public final Xe getMViewableAd() {
        return this.k0;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @NotNull
    public String getMarkupType() {
        return this.O0;
    }

    @NotNull
    public final String getMarkupTypeAdUnit() {
        return this.O0;
    }

    @Nullable
    public final F7 getMediaProcessor() {
        return this.v;
    }

    public final int getMinimumPixelsPainted() {
        return this.q0;
    }

    @NotNull
    public final String getMraidJsString() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "mraidJsString getter "));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strA = new Sa(context, "mraid_js_store").a("mraid_js_string");
        if (strA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.i;
            if (interfaceC2513z52 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).a(TAG, "Returning default Mraid Js string.");
            }
            return "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var e=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,e=!0;return!b});return e};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(e){try{e.apply({},a)}catch(b){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(e){this.log(e)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(e){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var e=arguments[c],e=JSON.parse(e);b[c]=e}else b[c]=arguments[c];e=b[1];\"success\"!=e&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){e={};e.command=a;e.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);e.params=b}else for(var e=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(e+=\"?\",b=!1):e+=\"&\",e+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(e);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(e){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(e);return!1};a.popupBlocked=function(e){a.firePopupBlockedBeacon(e)};a.zeroPad=function(a){var c=\"\";10>a&&(c+=\"0\");return c+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"use CustomClose: \"+c)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.setOrientationProperties=function(e){try{e?(\"undefined\"!=typeof e.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=\ne.allowOrientationChange),\"undefined\"!=typeof e.forceOrientation&&(a.orientationProperties.forceOrientation=e.forceOrientation)):e=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(c){imraidview.showAlert(\"setOrientationProperties: \"+c+\", props = \"+e)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;\na.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"open: \"+c)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=function(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\n\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+a)}};a.isViewable=function(){if(imraidview.fallbackViewabilityEnabled())return imraidview.checkFallbackViewable();try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+\na)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var c=\"\";null!=a&&(c=a);try{sdkController.playVideo(\"window.mraidview\",c)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(c){if(\"undefined\"===\ntypeof JSON){var b=\"\",f;if(\"undefined\"==typeof c.length)return a.stringifyArg(c);for(f=0;f<c.length;f++)0<f&&(b+=\",\"),b+=a.stringifyArg(c[f]);return b+\"]\"}return JSON.stringify(c)};a.stringifyArg=function(a){var c,b,g;b=typeof a;c=\"\";if(\"number\"===b||\"boolean\"===b)c+=args;else if(a instanceof Array)c=c+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;c+=\"{\";for(g in a)null!==a[g]&&(b||(c+=\",\"),c=c+'\"'+g+'\":',b=typeof a[g],c=\"number\"===b||\"boolean\"===b?c+a[g]:\"function\"===typeof a[g]?c+'\"\"':a[g]instanceof\nObject?c+this.stringify(args[i][g]):c+'\"'+a[g]+'\"',b=!1);c+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),c=c+'\"'+a+'\"';imraidview.showAlert(\"json:\"+c);return c};getPID=function(a){var c=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(c=a.id);return c};a.storePicture=function(c){console.log(\"bridge: storePicture\");if(\"string\"!=typeof c)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?\n(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",c);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,c){};a.fireMediaErrorEvent=function(a,c){};a.fireMediaTimeUpdateEvent=function(a,c,b){};a.fireMediaCloseEvent=function(a,c,b){};a.fireMediaVolumeChangeEvent=function(a,c,b){};\na.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)};a.unload=function(){try{sdkController.unload(\"window.mraidview\")}catch(a){}};a.getCurrentAppOrientation=function(){var c;switch(a.orientation){case 0:case 180:c=\"portrait\";break;case 90:case 270:c=\"landscape\";break;default:c=\"none\"}return{orientation:c,locked:!1}};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"executeNativeExpand: \"+\nc+\", URL = \"+a)}};a.setExpandProperties=function(c){try{c?this.props=c:c=null;if(\"undefined\"!=typeof c.lockOrientation&&null!=c.lockOrientation&&\"undefined\"!=typeof c.orientation&&null!=c.orientation){var b={};b.allowOrientationChange=!c.lockOrientation;b.forceOrientation=c.orientation;a.setOrientationProperties(b)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(c))}catch(f){imraidview.showAlert(\"executeNativesetExpandProperties: \"+f+\", props = \"+c)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.resizeProps=null;a.setResizeProperties=function(c){var b,f;try{b=parseInt(c.width);f=parseInt(c.height);if(isNaN(b)||isNaN(f)||1>b||1>f)throw\"Invalid\";c.width=b;c.height=f;a.resizeProps=c;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(c))}catch(g){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+\nsdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(c){imraidview.showAlert(\"resize called in bridge\")}}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){imraidview.onUserInteraction();c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;c.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,c)}};b.getSdkVersionInt=function(){for(var a=imraid.getSdkVersion().split(\".\"),\nc=a.length,b=\"\",g=0;g<c;g++)b+=a[g];return parseInt(b)};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;inmobi.recordEvent(136,c)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\n\"Method not supported\",\"getExpandProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getExpandProperties is deprecated\",\"getExpandProperties\");return b.getExpandProperties()};a.setExpandProperties=function(c){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"setExpandProperties\"):(\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose),window.mraid.broadcastEvent(\"error\",\n\"MRAID setExpandProperties is deprecated\",\"setExpandProperties\"),b.setExpandProperties(c))};a.getResizeProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"getResizeProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getResizeProperties is deprecated\",\"getResizeProperties\");return b.getResizeProperties()};a.setResizeProperties=function(a){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\n\"setResizeProperties\"):(window.mraid.broadcastEvent(\"error\",\"MRAID setResizeProperties is deprecated\",\"setResizeProperties\"),b.setResizeProperties(a))};a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=function(a){try{1083<=b.getSdkVersionInt()?\"string\"===typeof a&&\"\"!==a.trim()?b.open(a):window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"expand\"):(window.mraid.broadcastEvent(\"error\",\"MRAID expand is deprecated\",\"expand\"),\nb.expand(a))}catch(c){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"open\"):b.open(c))};a.resize=function(){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"MRAID resize not supported\",\n\"resize\"):(window.mraid.broadcastEvent(\"error\",\"MRAID resize is deprecated\",\"resize\"),b.expand())}catch(a){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getVersion=function(){return\"3.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\n\"Request must specify a valid URL\",\"storePicture\"):b.storePicture(c)};a.unload=function(){b.unload()};a.getCurrentAppOrientation=b.getCurrentAppOrientation;a.getLocation=function(){return null};a.getAudioVolume=b.getAudioVolume})();\n(function(){var a=window.imraidview={},b=!1;a.setOrientationProperties=function(c){try{c?(\"undefined\"!=typeof c.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=c.allowOrientationChange),\"undefined\"!=typeof c.forceOrientation&&(mraidview.orientationProperties.forceOrientation=c.forceOrientation),\"undefined\"!=typeof c.direction&&(mraidview.orientationProperties.direction=c.direction)):c=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(b){a.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+c)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var d={};d.name=a;var f=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=b&&\"\"!=b)&&(f=f+\"_\"+b);window.imraid.broadcastEvent(f,d)};a.fireMediaErrorEvent=function(a,b){var d={name:\"error\"};d.code=b;var f=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(f=f+\"_\"+a);window.imraid.broadcastEvent(f,\nd)};a.fireMediaTimeUpdateEvent=function(a,b,d){var f={name:\"timeupdate\",target:{}};f.target.currentTime=b;f.target.duration=d;b=\"inmobi_media_\"+f.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,f)};a.saveContent=function(a,b,d){window.imraid.addEventListener(\"saveContent_\"+a,d);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",\na)};a.fireGalleryImageSelectedEvent=function(a,b,d){var f=new Image;f.src=\"data:image/jpeg;base64,\"+a;f.width=b;f.height=d;window.imraid.broadcastEvent(\"galleryImageSelected\",f)};a.fireCameraPictureCatpturedEvent=function(a,b,d){var f=new Image;f.src=\"data:image/jpeg;base64,\"+a;f.width=b;f.height=d;window.imraid.broadcastEvent(\"cameraPictureCaptured\",f)};a.fireMediaCloseEvent=function(a,b,d){var f={name:\"close\"};f.viaUserInteraction=b;f.target={};f.target.currentTime=d;b=\"inmobi_media_\"+f.name;\"undefined\"!=\ntypeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,f)};a.fireMediaVolumeChangeEvent=function(a,b,d){var f={name:\"volumechange\",target:{}};f.target.volume=b;f.target.muted=d;b=\"inmobi_media_\"+f.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,f)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=\nfunction(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(c,b){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",c,b):sdkController.openExternal(\"window.imraidview\",c)}catch(d){a.showAlert(\"openExternal: \"+d)}};a.log=function(c){try{sdkController.log(\"window.imraidview\",c)}catch(b){a.showAlert(\"log: \"+b)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(c){try{sdkController.asyncPing(\"window.imraidview\",\nc)}catch(b){a.showAlert(\"asyncPing: \"+b)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};a.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};\na.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=function(){for(var c=a.getSdkVersion().split(\".\"),b=c.length,d=\"\",f=0;f<b;f++)d+=c[f];return parseInt(d)};a.getSdkVersionInt=getSdkVersionInt;a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");\nif(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(c,b,d,f){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",\nJSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(c){a.showAlert(\"getOrientation: \"+c)}};a.acceptAction=function(c){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"acceptAction: \"+b+\", params = \"+c)}};a.rejectAction=function(c){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"rejectAction: \"+\nb+\", params = \"+c)}};a.updateToPassbook=function(c){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,\narguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};\na.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,d){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,d)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&\nsdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&\nsdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)};a.getRenderableAdIndexes=function(){try{if(917<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=\nfunction(){try{if(917<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{917<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};a.timeSinceShow=function(){try{if(917<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};a.getShowTimeStamp=function(){try{if(917<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};\na.closeAll=function(){try{917<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{917<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=function(a){try{917<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(917<=getSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"};a.openWithoutTracker=function(a){try{\"undefined\"==\ntypeof a&&(a=null),sdkController.openWithoutTracker(\"window.imraidview\",a)}catch(b){}};a.impressionRendered=function(){window.imraid.broadcastEvent(\"impressionRendered\")};a.customExpandInNative=function(a,b,d){try{void 0==a||\"string\"!=typeof a?console.log(\"url called with invalid params\"):void 0==b||\"number\"!=typeof b?console.log(\"screenPercentage called with invalid params\"):void 0==d||\"boolean\"!=typeof d?console.log(\"hideCloseButton called with invalid params\"):sdkController.customExpandInNative(\"window.imraidview\",\na,b,d)}catch(f){}};a.customExpand=function(b,e,d,f,g){try{void 0==d||\"number\"!=typeof d?console.log(\"screenPercentage called with invalid params\"):void 0==e||\"number\"!=typeof e?console.log(\"inputType called with invalid params\"):void 0==f||\"boolean\"!=typeof f?console.log(\"topNavBarVisible called with invalid params\"):void 0==g||\"boolean\"!=typeof g?console.log(\"bottomNavBarVisible called with invalid params\"):sdkController.customExpand(\"window.imraidview\",b,e,d,f,g)}catch(h){a.showAlert(\"executeNativeCustomExpand: \"+\nh+\", input = \"+b+\", inputType = \"+e+\", screenPercentage = \"+d+\", bottomNavBarVisible = \"+g+\", topNavBarVisible = \"+f)}};a.closeCustomExpand=function(){try{sdkController.closeCustomExpand(\"window.imraidview\")}catch(a){}};a.onGestureDetected=function(a,b){window.imraid.broadcastEvent(\"onGestureDetected\",a,b)};a.onUserLandingCompleted=function(){window.imraid.broadcastEvent(\"onUserLandingCompleted\")};a.onUserInteraction=function(){window.imraid.broadcastEvent(\"onUserInteraction\")};a.impressionFired=\nfunction(){try{sdkController.impressionFired(\"window.imraidview\")}catch(a){}};a.getMaxDeviceVolume=function(){try{return sdkController.getMaxDeviceVolume(\"window.imraidview\")}catch(a){return 15}};a.zoom=function(a){try{sdkController.zoom(\"window.imraidview\",a)}catch(b){}};a.onAudioStateChanged=function(a){try{sdkController.onAudioStateChanged(\"window.imraidview\",a)}catch(b){}};a.submitAdReport=function(a){try{sdkController.submitAdReport(\"window.imraidview\",void 0!=a.adQualityUrl?a.adQualityUrl:null,\nvoid 0!=a.enableUserAdReportScreenshot?a.enableUserAdReportScreenshot:null,void 0!=a.templateInfo?a.templateInfo:null)}catch(b){}};a.logTelemetryEvent=function(a){try{var b=void 0!=a.eventType?a.eventType:null,d=void 0!=a.payload?a.payload:null;a=null;null!=d&&(a=mraidview.stringify(d));sdkController.logTelemetryEvent(\"window.imraidview\",b,a)}catch(f){}};a.onUserAudioMuteInteraction=function(a){try{sdkController.onUserAudioMuteInteraction(\"window.imraidview\",a)}catch(b){}};a.enableFallbackViewabilityFunctionality=\nfunction(){b=!0;a.checkFallbackViewable()&&window.mraid.broadcastEvent(\"viewableChange\",!0);mraid.addEventListener(\"sizeChange\",function(){window.mraid.broadcastEvent(\"viewableChange\",a.checkFallbackViewable())})};a.checkFallbackViewable=function(){try{var b=mraidview.getCurrentPosition(),e=b.height;return 40<=b.width&&40<=e?!0:!1}catch(d){a.showAlert(\"checkFallbackViewable: \"+d)}};a.fallbackViewabilityEnabled=function(){return b};a.getSafeArea=function(){try{return JSON.parse(sdkController.getSafeArea(\"window.imraidview\"))}catch(a){return null}};\na.loadWebView=function(b,e){try{\"string\"!==typeof b?a.showAlert(\"loadWebView: id parameter should be a string\"):\"string\"!==typeof e?a.showAlert(\"loadWebView: html parameter should be a string\"):sdkController.loadWebView(\"window.imraidview\",b,e)}catch(d){a.showAlert(\"loadWebView: \"+d)}};a.showWebView=function(b){try{\"string\"!==typeof b?a.showAlert(\"showWebView: id parameter should be a string\"):sdkController.showWebView(\"window.imraidview\",b)}catch(e){a.showAlert(\"showWebView: \"+e)}};a.sendMessage=\nfunction(b,e){try{\"string\"!==typeof b?a.showAlert(\"sendMessage: id parameter should be a string\"):\"string\"!==typeof e?a.showAlert(\"sendMessage: message parameter should be a string\"):sdkController.sendMessage(\"window.imraidview\",b,e)}catch(d){a.showAlert(\"sendMessage: \"+d)}};a.destroyWebView=function(b){try{\"string\"!==typeof b?a.showAlert(\"destroyWebView: id parameter should be a string\"):sdkController.destroyWebView(\"window.imraidview\",b)}catch(e){a.showAlert(\"destroyWebView: \"+e)}};a.pingV2=function(b){if(\"object\"===\ntypeof b&&null!==b)try{sdkController.pingV2(\"window.imraidview\",JSON.stringify(b))}catch(e){a.showAlert(\"pingV2: \"+e)}else a.showAlert(\"pingV2: pingJson is not a valid JSON object\")}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,d,f){var g=arguments.length,h,k=null;if(3>g){if(\"function\"===typeof arguments[g-1])h=arguments[g-1];else return;k={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],k={reason:11,url:arguments[1]});\"function\"!==!h&&(k?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(k))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,d,f)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,c){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,c)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):\nb.updateToPassbook(c))};a.postToSocial=function(a,c,f,g){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||b.postToSocial(a,c,f,g)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.pingV2=b.pingV2;a.skoverlay=b.skoverlay;a.skoverlayWithSkan=b.skoverlayWithSkan;a.zoom=b.zoom;a.dismissSKOverlay=b.dismissSKOverlay;a.supports=function(a){return b.supports(a)};\na.isDeviceMuted=function(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;\na.showAd=b.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker;\na.openWithoutTracker=b.openWithoutTracker;a.impressionRendered=b.impressionRendered;a.onGestureDetected=b.onGestureDetected;a.onUserLandingCompleted=b.onUserLandingCompleted;a.customExpand=b.customExpand;a.closeCustomExpand=b.closeCustomExpand;a.customExpandInNative=b.customExpandInNative;a.impressionFired=b.impressionFired;a.getImraidVersion=b.getImraidVersion;a.getMaxDeviceVolume=b.getMaxDeviceVolume;a.onAudioStateChanged=b.onAudioStateChanged;a.onUserAudioMuteInteraction=b.onUserAudioMuteInteraction;\na.submitAdReport=b.submitAdReport;a.enableFallbackViewabilityFunctionality=b.enableFallbackViewabilityFunctionality;a.logTelemetryEvent=b.logTelemetryEvent;a.getSafeArea=b.getSafeArea;a.onReceviedSKANCallback=b.onReceviedSKANCallback;a.getOpenMode=b.getOpenMode;a.loadWebView=b.loadWebView;a.showWebView=b.showWebView;a.sendMessage=b.sendMessage;a.destroyWebView=b.destroyWebView;try{a.addEventListener(\"onUserLandingCompleted\",function(){1080>b.getSdkVersionInt()&&a.broadcastEvent(\"onUserLandingInitialized\")})}catch(c){}})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(e){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(f){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,e,d){if(!imIsObjValid(e)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+e+\",\"+d):a+(\"&u-tap-o=\"+e+\",\"+d));return a};b.performAdClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,f=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(f))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null,l=null,q=null,p=null;if(imIsObjValid(e))try{m=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(r){n=\nm=0}imIsObjValid(f)?imIsObjValid(d)?(l=f.url,q=f.fallbackUrl,p=f.urlType,g=d.url,h=d.pingWV,k=d.fr):(l=f.url,p=f.urlType):(l=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"number\"!=typeof p||null==p)p=0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");if(imIsObjValid(l))switch(imIsObjValid(g)||\n(l=b.appendTapParams(l,m,n)),p){case 1:b.openEmbedded(l);break;case 2:\"ios\"==d?b.ios.openItunesProductView(l):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(l,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,e){e=e||event;if(imIsObjValid(a)){var d=a.clickConfig,f=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(f))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null;if(imIsObjValid(e))try{m=e.changedTouches[0].pageX,n=e.changedTouches[0].pageY}catch(l){n=m=0}imIsObjValid(d)&&(g=d.url,h=d.pingWV,k=d.fr);try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=\n!0;if(0>h||1<h)h=!0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");b.onUserInteraction(f)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){console.log(\"openEmbedded is deprecated, will be removed in future version\");\nmraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};b.openExternal=function(b,e){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,e)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=\nfunction(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;b.fireAdFailed=a.fireAdFailed})();";
        }
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z53).a(TAG2, "Returning fetched Mraid Js string.");
        }
        return strA;
    }

    @NotNull
    public final C2390ra getOrientationProperties() {
        return this.C0;
    }

    public final long getPlacementId() {
        return this.T;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public byte getPlacementType() {
        return this.b;
    }

    @Nullable
    public InterfaceC2475x getReferenceContainer() {
        return this.g0;
    }

    @Nullable
    public final C2329nc getRenderViewTelemetry() {
        return this.W;
    }

    @WorkerThread
    @NotNull
    public final JSONArray getRenderableAdIndexes() {
        JSONArray jSONArrayN;
        InterfaceC2105a0 interfaceC2105a0 = this.j0;
        return (interfaceC2105a0 == null || (jSONArrayN = ((S0) interfaceC2105a0).N()) == null) ? new JSONArray() : jSONArrayN;
    }

    @NotNull
    public final Cc getRoute() {
        return this.j;
    }

    @Nullable
    public final JSONObject getSafeArea() {
        Df df = this.J0;
        if (df != null) {
            Integer numF = U3.f();
            Cf cf = (numF == null && (numF = U3.g) == null) ? null : (Cf) df.d.get(numF);
            if (cf != null) {
                return cf.a();
            }
        }
        return null;
    }

    public final boolean getShouldFireLandingPageBeacons() {
        return this.I0;
    }

    @WorkerThread
    public final long getShowTimeStamp() {
        InterfaceC2105a0 interfaceC2105a0 = this.j0;
        if (interfaceC2105a0 != null) {
            return ((S0) interfaceC2105a0).O();
        }
        return 0L;
    }

    @NotNull
    public final C2135bd getSiblingWebviewManager() {
        return (C2135bd) this.p.getValue();
    }

    @Nullable
    public Map<String, U0> getTelemetryManagerMap() {
        return this.L0;
    }

    @NotNull
    public Yd getTelemetryOnAdImpression() {
        Map<String, U0> telemetryManagerMap = getTelemetryManagerMap();
        return new Yd(telemetryManagerMap != null ? telemetryManagerMap.get("AdImpressionSuccessful") : null, this.B0, getCreativeId(), getMarkupType());
    }

    @VisibleForTesting
    public final boolean getUnloaded() {
        return this.K0;
    }

    @NotNull
    public final ef getVISIBILITY_CHANGE_LISTENER() {
        return this.R0;
    }

    @NotNull
    public final String getViewState() {
        return this.u;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public long getViewTouchTimestamp() {
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    @Override // com.inmobi.media.InterfaceC2475x
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.inmobi.media.Xe getViewableAd() {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.getViewableAd():com.inmobi.media.Xe");
    }

    @Nullable
    public final int[] getViewableFrameArray() {
        return this.o0;
    }

    @NotNull
    public final tf getWebViewFactory() {
        return this.k;
    }

    @NotNull
    public final Af getWindowInsetListener() {
        return this.N0;
    }

    @NotNull
    public final Bd getWvStateMachine() {
        return this.o;
    }

    public final void h() {
        if (this.J.get()) {
            return;
        }
        if (!this.E) {
            this.E = true;
            return;
        }
        this.J.set(true);
        tf tfVar = this.k;
        String id = this.j.b;
        tfVar.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        tfVar.b.remove(id);
        InterfaceC2513z5 interfaceC2513z5 = tfVar.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("SiblingWebViewManager", AbstractC2221h0.a("Unregistered bridge for WebView ID: ", id));
        }
        Df df = this.J0;
        if (df != null) {
            df.a();
        }
        C2176e3 c2176e3 = this.T0;
        if (c2176e3 != null) {
            c2176e3.b();
        }
        this.M = true;
        this.Q = -1;
        removeJavascriptInterface("sdkController");
        F7 f7 = this.v;
        if (f7 != null) {
            C2403s7 c2403s7 = f7.d;
            if (c2403s7 != null) {
                c2403s7.a();
            }
            f7.d = null;
            C2403s7 c2403s72 = f7.e;
            if (c2403s72 != null) {
                c2403s72.a();
            }
            f7.e = null;
            C2403s7 c2403s73 = f7.f;
            if (c2403s73 != null) {
                c2403s73.a();
            }
            f7.f = null;
        }
        this.q.clear();
        WeakReference weakReference = this.r;
        if (weakReference != null) {
            weakReference.clear();
        }
        Xe xe = this.k0;
        if (xe != null) {
            xe.e();
        }
        Xe xe2 = this.k0;
        if (xe2 != null) {
            xe2.a();
        }
        Ia ia = this.b0;
        if (ia != null) {
            C2127b5 c2127b5 = Aa.a;
            if (c2127b5 != null) {
                String id2 = ia.c;
                Intrinsics.checkNotNullParameter(id2, "id");
                c2127b5.b.remove(id2);
                Iterator it = c2127b5.b.entrySet().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (((WeakReference) ((Map.Entry) next).getValue()).get() == null) {
                        it.remove();
                    }
                }
            }
            F3 f3 = Aa.b;
            if (f3 != null) {
                String id3 = ia.c;
                Intrinsics.checkNotNullParameter(id3, "id");
                f3.b.remove(id3);
                Iterator it2 = f3.b.entrySet().iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    if (((WeakReference) ((Map.Entry) next2).getValue()).get() == null) {
                        it2.remove();
                    }
                }
            }
            ia.d.set(true);
        }
        this.b0 = null;
        x();
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str = a1;
            ((A5) interfaceC2513z52).a(str, Ob.a(this, str, "TAG", "stopTrackingAudioVolume "));
        }
        C2395s c2395s = C2395s.a;
        C2395s.c(this.i, this.r0);
        Map<View, FriendlyObstructionPurpose> friendlyViews = getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.clear();
        }
        setFriendlyViews(null);
        this.A0 = null;
        this.s = null;
        this.g0 = null;
        this.j0 = null;
        this.x0 = false;
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    public void i() {
        InterfaceC2105a0 interfaceC2105a0;
        Activity fullScreenActivity;
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "dismissCurrentViewContainer "));
        }
        F7 f7 = this.v;
        if (f7 != null) {
            C2451v7 c2451v7 = f7.c;
            if (c2451v7 != null) {
                c2451v7.b();
            }
            f7.c = null;
        }
        if (Intrinsics.areEqual(Profile.DEFAULT_PROFILE_NAME, this.u)) {
            setAndUpdateViewState("Hidden");
            ViewParent parent = getParent();
            boolean z = parent instanceof ViewGroup;
            if (z) {
                this.k.b(Rb.a);
            }
            if (1 == this.b) {
                InterfaceC2513z5 interfaceC2513z52 = this.i;
                if (interfaceC2513z52 != null) {
                    String str2 = a1;
                    ((A5) interfaceC2513z52).a(str2, Ob.a(this, str2, "TAG", "finishFullScreenActivity "));
                }
                SparseArray sparseArray = InMobiAdActivity.k;
                Intrinsics.checkNotNullParameter(this, "container");
                InMobiAdActivity.k.remove(hashCode());
                if (getFullScreenActivity() != null) {
                    InterfaceC2105a0 interfaceC2105a02 = this.j0;
                    if (interfaceC2105a02 == null || !interfaceC2105a02.a(this)) {
                        Activity fullScreenActivity2 = getFullScreenActivity();
                        Intrinsics.checkNotNull(fullScreenActivity2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                        ((InMobiAdActivity) fullScreenActivity2).e = true;
                        Activity fullScreenActivity3 = getFullScreenActivity();
                        if (fullScreenActivity3 != null) {
                            fullScreenActivity3.finish();
                        }
                        if (this.Q != -1 && (fullScreenActivity = getFullScreenActivity()) != null) {
                            fullScreenActivity.overridePendingTransition(0, this.Q);
                        }
                    }
                } else {
                    if (Intrinsics.areEqual(Profile.DEFAULT_PROFILE_NAME, this.u)) {
                        setAndUpdateViewState("Hidden");
                    }
                    z();
                }
            } else if (z) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        if (this.F != EnumC2171df.c || (interfaceC2105a0 = this.j0) == null) {
            return;
        }
        interfaceC2105a0.a(this, getFullScreenActivity());
    }

    public final void j() {
        if (this.K0) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).a(TAG, "fireAdFailed " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        this.y0 = true;
        C2329nc c2329nc = this.W;
        if (c2329nc != null) {
            Map mapA = c2329nc.a();
            long j = c2329nc.c;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            String strA = c2329nc.a("FireAdFailed");
            Pd pd = Pd.a;
            Pd.b(strA, mapA, Td.a);
        }
        getListener().g(this);
    }

    public final void k() {
        if (this.J.get()) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).b(TAG, "fireAdReady called on destroyed view");
                return;
            }
            return;
        }
        if (this.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.i;
            if (interfaceC2513z52 != null) {
                String TAG2 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "fireAdReady " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        C2329nc c2329nc = this.W;
        if (c2329nc != null) {
            Map mapA = c2329nc.a();
            long j = c2329nc.c;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            mapA.put("latency", Long.valueOf(jElapsedRealtime));
            c2329nc.h = jElapsedRealtime;
            String strA = c2329nc.a("FireAdReady");
            Pd pd = Pd.a;
            Pd.b(strA, mapA, Td.a);
        }
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String str = a1;
            ((A5) interfaceC2513z53).a(str, Ob.a(this, str, "TAG", "fireAdReady "));
        }
        this.x0 = true;
        if (this.n == 0) {
            m();
        }
        B();
        getListener().h(this);
    }

    public final void l() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "fireClickTrackers "));
        }
        C2176e3 c2176e3 = this.T0;
        if (c2176e3 != null && !c2176e3.g.get()) {
            c2176e3.d.g = 1;
            Intrinsics.checkNotNull(c2176e3.c);
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z52).a(str2, Ob.a(this, str2, "TAG", "fireOnUserInteraction "));
        }
        c("window.imraidview.onUserInteraction();");
        getListener().b(this);
    }

    public void m() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "fireImpression "));
        }
        if (Intrinsics.areEqual("video", this.B0) || Intrinsics.areEqual("audio", this.B0)) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z52).a(str2, Ob.a(this, str2, "TAG", "recordContextualData "));
        }
        C2176e3 c2176e3 = this.T0;
        if (c2176e3 != null) {
            c2176e3.a();
        }
        c("window.imraidview.impressionRendered();");
        getListener().c(this);
    }

    public void o() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "onImpressionFired "));
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z52).a(str2, Ob.a(this, str2, "TAG", "recordContextualData "));
        }
        C2176e3 c2176e3 = this.T0;
        if (c2176e3 != null) {
            c2176e3.a();
        }
        getListener().a(getTelemetryOnAdImpression());
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        Set<View> setKeySet;
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "onAttachedToWindow "));
        }
        super.onAttachedToWindow();
        F7 f7 = this.v;
        if (f7 != null) {
            C2403s7 c2403s7 = f7.d;
            if (c2403s7 != null) {
                c2403s7.b();
            }
            C2403s7 c2403s72 = f7.e;
            if (c2403s72 != null) {
                c2403s72.b();
            }
            C2403s7 c2403s73 = f7.f;
            if (c2403s73 != null) {
                c2403s73.b();
            }
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z52).c(str2, Ob.a(this, str2, "TAG", "setIsViewHardwareAccelerated "));
        }
        this.x = isHardwareAccelerated();
        Set mutableSet = null;
        if (this.r == null) {
            ViewParent parent = getParent();
            this.r = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        y();
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String str3 = a1;
            ((A5) interfaceC2513z53).a(str3, Ob.a(this, str3, "TAG", "startTrackingExposure "));
        }
        if (!n() || this.e) {
            gestureDetectorOnGestureListenerC2185ec = this;
            InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ec.i;
            if (interfaceC2513z54 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z54).b(TAG, "exposureTracker is already initialized");
            }
        } else {
            Map<View, FriendlyObstructionPurpose> friendlyViews = getFriendlyViews();
            if (friendlyViews != null && (setKeySet = friendlyViews.keySet()) != null) {
                mutableSet = CollectionsKt.toMutableSet(setKeySet);
            }
            gestureDetectorOnGestureListenerC2185ec = this;
            gestureDetectorOnGestureListenerC2185ec.G0 = new I(gestureDetectorOnGestureListenerC2185ec, mutableSet, getAdConfig().getMraid3().getExposureChangeInterval(), this.s0, this.i);
        }
        I i = gestureDetectorOnGestureListenerC2185ec.G0;
        if (i != null) {
            if (i.j.compareAndSet(false, true)) {
                Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(C2.a(new F(i)));
                if (thM11162exceptionOrNullimpl != null) {
                    InterfaceC2513z5 interfaceC2513z55 = i.e;
                    if (interfaceC2513z55 != null) {
                        ((A5) interfaceC2513z55).b("AdExposureTracker", "Error starting exposure tracking - " + thM11162exceptionOrNullimpl.getMessage());
                    }
                    i.j.set(false);
                    S5 s5 = S5.a;
                    C2191f2 event = new C2191f2(thM11162exceptionOrNullimpl);
                    Intrinsics.checkNotNullParameter(event, "event");
                    S5.d.a(event);
                }
            } else {
                InterfaceC2513z5 interfaceC2513z56 = i.e;
                if (interfaceC2513z56 != null) {
                    ((A5) interfaceC2513z56).c("AdExposureTracker", "Exposure tracking is already started");
                }
            }
        }
        InterfaceC2513z5 interfaceC2513z57 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z57 != null) {
            String str4 = a1;
            ((A5) interfaceC2513z57).a(str4, Ob.a(this, str4, "TAG", "startTrackingAudioVolume "));
        }
        if (n() && !gestureDetectorOnGestureListenerC2185ec.e) {
            C2395s c2395s = C2395s.a;
            C2395s.a(gestureDetectorOnGestureListenerC2185ec.i, gestureDetectorOnGestureListenerC2185ec.r0);
        }
        InterfaceC2513z5 interfaceC2513z58 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z58 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z58).a(TAG2, "==== CHECKPOINT REACHED - VISIBLE ====");
        }
        InterfaceC2513z5 interfaceC2513z59 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z59 != null) {
            ((A5) interfaceC2513z59).b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "onDetachedFromWindow "));
        }
        C2143c4 c2143c4 = this.z0;
        C2333o0 c2333o0 = null;
        if (c2143c4 != null) {
            C2143c4.a(c2143c4, 8, true, null, 12);
        }
        F7 f7 = this.v;
        if (f7 != null) {
            C2403s7 c2403s7 = f7.d;
            if (c2403s7 != null) {
                c2403s7.a();
            }
            C2403s7 c2403s72 = f7.e;
            if (c2403s72 != null) {
                c2403s72.a();
            }
            C2403s7 c2403s73 = f7.f;
            if (c2403s73 != null) {
                c2403s73.a();
            }
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, "Detached from window");
        }
        C2333o0 c2333o02 = this.D0;
        if (c2333o02 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adQualityManager");
        } else {
            c2333o0 = c2333o02;
        }
        if (c2333o0.d.get()) {
            c2333o0.a("session end is already triggered");
        } else if (!c2333o0.a.getEnabled()) {
            c2333o0.a("config kill switch - false. ad quality will skip");
        } else if (c2333o0.g == null) {
            c2333o0.a("setup not done. ignore trigger");
        } else {
            c2333o0.d.set(true);
            c2333o0.a(false);
        }
        if (this.E0.get()) {
            ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).schedule(new Runnable() { // from class: i丨l.I丨ll丨
                @Override // java.lang.Runnable
                public final void run() {
                    GestureDetectorOnGestureListenerC2185ec.a(this.f16195ill);
                }
            }, 1L, TimeUnit.SECONDS);
        }
        y();
        x();
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z53).a(str2, Ob.a(this, str2, "TAG", "stopTrackingAudioVolume "));
        }
        C2395s c2395s = C2395s.a;
        C2395s.c(this.i, this.r0);
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException e) {
            InterfaceC2513z5 interfaceC2513z54 = this.i;
            if (interfaceC2513z54 != null) {
                String str3 = a1;
                StringBuilder sbA = H6.a(str3, "TAG", "Detaching WebView from window encountered an error ( ");
                sbA.append(e.getMessage());
                sbA.append(" )");
                ((A5) interfaceC2513z54).b(str3, sbA.toString());
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(1)) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "Double tap gesture is disabled from config");
            }
            return false;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "onDoubleTapEvent detected \n " + e);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (e.getAction() == 1) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(B2.c(e.getX()));
                jSONArray.put(B2.c(e.getY()));
            } catch (JSONException e2) {
                InterfaceC2513z5 interfaceC2513z53 = this.i;
                if (interfaceC2513z53 != null) {
                    String TAG3 = a1;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z53).a(TAG3, "Exception in onDoubleTap", e2);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONArray);
            c("window.imraidview.onGestureDetected('1', '" + jSONArray2 + "');");
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(5)) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "LongPress gesture is disabled from config");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "onLongPress detected \n " + e);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(B2.c(e.getX()));
            jSONArray.put(B2.c(e.getY()));
        } catch (JSONException e2) {
            InterfaceC2513z5 interfaceC2513z53 = this.i;
            if (interfaceC2513z53 != null) {
                String TAG3 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                ((A5) interfaceC2513z53).a(TAG3, "Exception in onLongPress", e2);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        c("window.imraidview.onGestureDetected('5', '" + jSONArray2 + "');");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.e || !getRenderingConfig().getSupportedGestures().contains(0)) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "Click gesture is disabled from config");
            }
            return false;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "onSingleTapConfirmed detected \n " + e);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(B2.c(e.getX()));
            jSONArray.put(B2.c(e.getY()));
        } catch (JSONException e2) {
            InterfaceC2513z5 interfaceC2513z53 = this.i;
            if (interfaceC2513z53 != null) {
                String TAG3 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                ((A5) interfaceC2513z53).a(TAG3, "Exception in onSingleTapConfirmed", e2);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        c("window.imraidview.onGestureDetected('0', '" + jSONArray2 + "');");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "onSingleTapUp detected \n " + e);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "onSizeChanged "));
        }
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, "onSizeChanged (" + i + ", " + i2 + ')');
        }
        if (i == 0 || i2 == 0) {
            return;
        }
        int iB = B2.b(i / U3.b());
        int iB2 = B2.b(i2 / U3.b());
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z53).a(TAG2, "fireSizeChanged " + this + " w-" + iB + " h-" + iB2);
        }
        c("window.mraidview.broadcastEvent('sizeChange'," + iB + AbstractJsonLexerKt.COMMA + iB2 + ");");
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Float.isNaN(event.getX()) || Float.isNaN(event.getY())) {
            if (!this.F0) {
                InterfaceC2513z5 interfaceC2513z5 = this.i;
                if (interfaceC2513z5 != null) {
                    String TAG = a1;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).b(TAG, "onTouchEvent Invalid Coordinates " + event);
                }
                this.F0 = true;
            }
            return super.onTouchEvent(event);
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str = a1;
            ((A5) interfaceC2513z52).a(str, Ob.a(this, str, "TAG", "onTouchEvent "));
        }
        if (this.e && !this.R) {
            this.R = true;
            SparseArray sparseArray = InMobiAdActivity.k;
            Y0.getClass();
            JSONObject jsonObject = Gb.a("IN_CUSTOM_BROWSER", "onInteraction");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = InMobiAdActivity.l;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                gestureDetectorOnGestureListenerC2185ec.a(jsonObject);
            }
        }
        if (this.b == 1) {
            this.v0.a(event);
        }
        this.w0.onTouchEvent(event);
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onWindowFocusChanged(boolean r5) {
        /*
            r4 = this;
            com.inmobi.media.z5 r0 = r4.i
            if (r0 == 0) goto L26
            java.lang.String r1 = com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.a1
            java.lang.String r2 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onWindowFocusChanged "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r3 = " - "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            com.inmobi.media.A5 r0 = (com.inmobi.media.A5) r0
            r0.a(r1, r2)
        L26:
            super.onWindowFocusChanged(r5)
            r0 = 1
            if (r5 == 0) goto L48
            boolean r5 = r4.isShown()
            if (r5 == 0) goto L47
            com.inmobi.media.P4 r5 = com.inmobi.media.S4.k
            int r1 = r4.u0
            r2 = 0
            boolean r1 = r5.a(r4, r4, r1, r2)
            if (r1 == 0) goto L47
            int r1 = r4.u0
            boolean r5 = r5.a(r4, r4, r1)
            if (r5 == 0) goto L47
            r5 = r0
            goto L48
        L47:
            r5 = 0
        L48:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r1 <= r2) goto L5b
            android.app.Activity r1 = r4.getFullScreenActivity()
            if (r1 == 0) goto L5b
            boolean r1 = com.google.android.gms.ads.internal.util.IL.IL1Iii(r1)
            if (r1 != r0) goto L5b
            return
        L5b:
            r4.c(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.onWindowFocusChanged(boolean):void");
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onWindowVisibilityChanged " + this + ' ' + i);
        }
        super.onWindowVisibilityChanged(i);
        boolean z = false;
        boolean z2 = i == 0;
        if (z2) {
            int visibilityTrackingMinPercentage = getVisibilityTrackingMinPercentage();
            if (isShown()) {
                P4 p4 = S4.k;
                if (p4.a(this, this, visibilityTrackingMinPercentage, null) && p4.a(this, this, visibilityTrackingMinPercentage)) {
                    z = true;
                }
            }
        } else {
            z = z2;
        }
        c(z);
    }

    public final void p() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "onUserLandingCompleted "));
        }
        c("window.imraid.broadcastEvent('onUserLandingCompleted');");
    }

    public final void q() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "processUnload "));
        }
        if (this.J.get()) {
            InterfaceC2513z5 interfaceC2513z52 = this.i;
            if (interfaceC2513z52 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).b(TAG, "unload called on destroyed view");
                return;
            }
            return;
        }
        if (!n()) {
            InterfaceC2513z5 interfaceC2513z53 = this.i;
            if (interfaceC2513z53 != null) {
                String TAG2 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z53).b(TAG2, "mraid 3.0 is not enabled");
                return;
            }
            return;
        }
        if (this.y0) {
            InterfaceC2513z5 interfaceC2513z54 = this.i;
            if (interfaceC2513z54 != null) {
                String TAG3 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                ((A5) interfaceC2513z54).b(TAG3, "unload called on failed view");
                return;
            }
            return;
        }
        if (this.K0) {
            return;
        }
        this.K0 = true;
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        Runnable runnable = new Runnable() { // from class: i丨l.I1l丨
            @Override // java.lang.Runnable
            public final void run() {
                GestureDetectorOnGestureListenerC2185ec.b(this.f16133ill);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    public final void r() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setCurrentPosition "));
        }
        this.A = new JSONObject();
        getLocationOnScreen(new int[2]);
        try {
            JSONObject jSONObject = this.A;
            if (jSONObject != null) {
                jSONObject.put("x", B2.b(r0[0] / U3.b()));
            }
            JSONObject jSONObject2 = this.A;
            if (jSONObject2 != null) {
                jSONObject2.put("y", B2.b(r0[1] / U3.b()));
            }
            int iB = B2.b(getWidth() / U3.b());
            int iB2 = B2.b(getHeight() / U3.b());
            JSONObject jSONObject3 = this.A;
            if (jSONObject3 != null) {
                jSONObject3.put("width", iB);
            }
            JSONObject jSONObject4 = this.A;
            if (jSONObject4 != null) {
                jSONObject4.put("height", iB2);
            }
        } catch (JSONException unused) {
        }
        synchronized (this.L) {
            this.C = false;
            this.L.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void s() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setDefaultPosition "));
        }
        int[] iArr = new int[2];
        this.z = new JSONObject();
        if (this.r == null) {
            ViewParent parent = getParent();
            this.r = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        WeakReference weakReference = this.r;
        try {
            if ((weakReference != null ? (ViewGroup) weakReference.get() : null) != null) {
                WeakReference weakReference2 = this.r;
                if (weakReference2 != null && (viewGroup3 = (ViewGroup) weakReference2.get()) != null) {
                    viewGroup3.getLocationOnScreen(iArr);
                }
                JSONObject jSONObject = this.z;
                if (jSONObject != null) {
                    jSONObject.put("x", B2.b(iArr[0] / U3.b()));
                }
                JSONObject jSONObject2 = this.z;
                if (jSONObject2 != null) {
                    jSONObject2.put("y", B2.b(iArr[1] / U3.b()));
                }
                WeakReference weakReference3 = this.r;
                int iB = B2.b(((weakReference3 == null || (viewGroup2 = (ViewGroup) weakReference3.get()) == null) ? 0 : viewGroup2.getWidth()) / U3.b());
                WeakReference weakReference4 = this.r;
                int iB2 = B2.b(((weakReference4 == null || (viewGroup = (ViewGroup) weakReference4.get()) == null) ? 0 : viewGroup.getHeight()) / U3.b());
                JSONObject jSONObject3 = this.z;
                if (jSONObject3 != null) {
                    jSONObject3.put("width", iB);
                }
                JSONObject jSONObject4 = this.z;
                if (jSONObject4 != null) {
                    jSONObject4.put("height", iB2);
                }
            } else {
                JSONObject jSONObject5 = this.z;
                if (jSONObject5 != null) {
                    jSONObject5.put("x", 0);
                }
                JSONObject jSONObject6 = this.z;
                if (jSONObject6 != null) {
                    jSONObject6.put("y", 0);
                }
                JSONObject jSONObject7 = this.z;
                if (jSONObject7 != null) {
                    jSONObject7.put("width", 0);
                }
                JSONObject jSONObject8 = this.z;
                if (jSONObject8 != null) {
                    jSONObject8.put("height", 0);
                }
            }
        } catch (JSONException unused) {
        }
        synchronized (this.K) {
            this.B = false;
            this.K.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setAdPodHandler(@Nullable InterfaceC2105a0 interfaceC2105a0) {
        this.j0 = interfaceC2105a0;
    }

    public void setAdType(@Nullable String str) {
        this.d0 = str;
    }

    public final void setAllowAutoRedirection(boolean z) {
        this.i0 = z;
    }

    public final void setAndUpdateViewState(@NotNull String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setAndUpdateViewState "));
        }
        this.u = state;
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            StringBuilder sbA = H6.a(str2, "TAG", "set state:");
            sbA.append(this.u);
            ((A5) interfaceC2513z52).a(str2, sbA.toString());
        }
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = state.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z53).a(TAG, "fireStateChange " + this + ' ' + lowerCase);
        }
        c("window.mraidview.broadcastEvent('stateChange','" + lowerCase + "');");
    }

    public final void setBackButtonDisabled(boolean z) {
        this.H = z;
    }

    public final void setBeaconUrl(@Nullable String str) {
        this.H0 = str;
    }

    public final void setBlobProvider(@Nullable InterfaceC2124b2 interfaceC2124b2) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setBlobProvider "));
        }
        this.f0 = interfaceC2124b2;
    }

    public final void setCloseAssetArea(@NotNull Bf value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.S0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!B2.a(context)) {
                return;
            }
        }
        this.X0 = new Bf(0, value.b, value.c, 0);
    }

    public final void setCloseEndCardTracker(@Nullable String url) {
        Ve veD;
        Le le;
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setCloseEndCardTracker "));
        }
        InterfaceC2475x referenceContainer = getReferenceContainer();
        if (!(referenceContainer instanceof C2114a9) || url == null) {
            return;
        }
        C2114a9 c2114a9 = (C2114a9) referenceContainer;
        c2114a9.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z52 = c2114a9.W;
        if (interfaceC2513z52 != null) {
            String str2 = c2114a9.X;
            ((A5) interfaceC2513z52).c(str2, I6.a(str2, "TAG", "Setting close end tracker with URL : ", url));
        }
        View videoContainerView = c2114a9.getVideoContainerView();
        if (videoContainerView instanceof C2310m9) {
            Object tag = ((C2310m9) videoContainerView).getVideoView().getTag();
            C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
            if (c2148c9 == null || (veD = c2148c9.d()) == null || (le = ((Ue) veD).j) == null) {
                return;
            }
            U8 tracker = new U8(url, 0, "closeEndCard", null);
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            le.f.add(tracker);
        }
    }

    public final void setContentURL(@Nullable String str) {
        this.n0 = str;
    }

    public final void setContextualDataHandler(@Nullable C2176e3 c2176e3) {
        this.T0 = c2176e3;
    }

    public void setCreativeId(@Nullable String str) {
        this.U = str;
    }

    public final void setDisableBackButton(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setDisableBackButton "));
        }
        this.H = z;
    }

    public final void setEmbeddedBrowserJsCallbacks(@Nullable InterfaceC2109a4 interfaceC2109a4) {
        this.A0 = interfaceC2109a4;
    }

    public void setExitAnimation(int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setExitAnimation "));
        }
        this.Q = i;
    }

    public final void setExposureTracker(@Nullable I i) {
        this.G0 = i;
    }

    public void setFriendlyViews(@Nullable Map<View, FriendlyObstructionPurpose> map) {
        this.e0 = map;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public void setFullScreenActivityContext(@Nullable Activity activity) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setFullScreenActivityContext "));
        }
        this.q = new WeakReference(activity);
        A();
        if (this.e || activity == null) {
            return;
        }
        Df df = this.J0;
        if (df != null) {
            df.a();
        }
        this.J0 = new Df(activity, this.N0, this.i);
    }

    public final void setImmersiveMode(boolean z) {
        this.S0 = z;
    }

    public void setImpressionId(@Nullable String str) {
        this.d = str;
    }

    public final void setLandingPageTelemetryControlInfoOnWebViewClient(@Nullable R6 r6) {
        C2143c4 c2143c4 = this.z0;
        if (c2143c4 == null) {
            return;
        }
        c2143c4.j = r6;
        c2143c4.k = new O6(r6, c2143c4);
    }

    public final void setLandingScheme(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    public final void setMAdConfig(@NotNull AdConfig adConfig) {
        Intrinsics.checkNotNullParameter(adConfig, "<set-?>");
        this.w = adConfig;
    }

    public final void setMCreativeType(@Nullable String str) {
        this.B0 = str;
    }

    public final void setMImpressionMinPercentageViewed(int i) {
        this.u0 = i;
    }

    public final void setMImpressionMinTimeViewed(int i) {
        this.t0 = i;
    }

    public final void setMViewableAd(@Nullable Xe xe) {
        this.k0 = xe;
    }

    public final void setMarkupTypeAdUnit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.O0 = str;
    }

    public final void setOrientationProperties(@NotNull C2390ra c2390ra) {
        Intrinsics.checkNotNullParameter(c2390ra, "<set-?>");
        this.C0 = c2390ra;
    }

    @VisibleForTesting
    public final void setPingAckListener(@NotNull Ha pingAckListener) {
        Intrinsics.checkNotNullParameter(pingAckListener, "pingAckListener");
        this.m = pingAckListener;
    }

    @VisibleForTesting
    public final void setPingManager(@NotNull Ia pingManager) {
        Intrinsics.checkNotNullParameter(pingManager, "pingManager");
        this.b0 = pingManager;
    }

    public final void setPlacementId(long j) {
        this.T = j;
    }

    public final void setPreloadView(boolean z) {
        this.h0 = z;
    }

    public void setReferenceContainer(@Nullable InterfaceC2475x interfaceC2475x) {
        this.g0 = interfaceC2475x;
    }

    public final void setRenderViewEventListener(@Nullable AbstractC2217gc abstractC2217gc) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setRenderViewEventListener "));
        }
        this.s = abstractC2217gc;
    }

    public final void setRenderViewTelemetry(@Nullable C2329nc c2329nc) {
        this.W = c2329nc;
    }

    public final void setScrollable(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "setScrollable "));
        }
        setScrollContainer(z);
        setVerticalScrollBarEnabled(z);
        setHorizontalScrollBarEnabled(z);
    }

    public final void setShouldFireLandingPageBeacons(boolean z) {
        this.I0 = z;
    }

    public void setTelemetryManagerMap(@Nullable Map<String, U0> map) {
        this.L0 = map;
    }

    @VisibleForTesting
    public final void setUnloaded(boolean z) {
        this.K0 = z;
    }

    public final void setUseCustomClose(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "setUseCustomClose " + this + ' ' + z);
        }
        this.D = z;
    }

    public void setViewTouchTimestamp(long j) {
        this.g = j;
    }

    public final void setWatermark(@NotNull final WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        if (getAdConfig().getWatermarkEnabled()) {
            final byte[] bArrDecode = Base64.decode(watermarkData.getWatermarkBase64EncodedString(), 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: i丨l.ii1IlLLL
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GestureDetectorOnGestureListenerC2185ec.a(this.f16336ill, bArrDecode, watermarkData);
                }
            });
        } else {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "Watermark disabled from config. ignoring...");
            }
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "stopLoading "));
        }
        if (this.J.get()) {
            return;
        }
        super.stopLoading();
    }

    public final void t() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setFallbackImpressionMinPercentageViewed "));
        }
        int webImpressionMinPercentageViewed = Intrinsics.areEqual("video", this.B0) ? getMAdConfig().getViewability().getVideoImpressionMinPercentageViewed() : (Intrinsics.areEqual("audio", this.B0) && Intrinsics.areEqual("audio", getAdType())) ? getMAdConfig().getViewability().getAudioImpressionMinPercentageViewed() : getMAdConfig().getViewability().getWebImpressionMinPercentageViewed();
        this.u0 = webImpressionMinPercentageViewed;
    }

    public final void u() {
        int webImpressionMinTimeViewed = Intrinsics.areEqual("video", this.B0) ? getMAdConfig().getViewability().getVideoImpressionMinTimeViewed() : (Intrinsics.areEqual("audio", this.B0) && Intrinsics.areEqual("audio", getAdType())) ? getMAdConfig().getViewability().getAudioImpressionMinTimeViewed() : getMAdConfig().getViewability().getWebImpressionMinTimeViewed();
        this.t0 = webImpressionMinTimeViewed;
    }

    public final void v() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setFallbackImpressionParams "));
        }
        u();
        t();
        w();
    }

    public final void w() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setFallbackImpressionType "));
        }
        String adType = getAdType();
        this.n = Intrinsics.areEqual(adType, "banner") ? getMAdConfig().getViewability().getBannerImpressionType() : Intrinsics.areEqual(adType, "audio") ? getMAdConfig().getViewability().getAudioImpressionType() : getMAdConfig().getViewability().getInterstitialImpressionType();
    }

    public final void x() {
        InterfaceC2513z5 interfaceC2513z5;
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str = a1;
            ((A5) interfaceC2513z52).a(str, Ob.a(this, str, "TAG", "stopTrackingExposure "));
        }
        I i = this.G0;
        if (i != null) {
            if (!i.j.compareAndSet(true, false)) {
                InterfaceC2513z5 interfaceC2513z53 = i.e;
                if (interfaceC2513z53 != null) {
                    ((A5) interfaceC2513z53).c("AdExposureTracker", "Exposure tracking is already stopped");
                    return;
                }
                return;
            }
            Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(C2.a(new G(i)));
            if (thM11162exceptionOrNullimpl == null || (interfaceC2513z5 = i.e) == null) {
                return;
            }
            ((A5) interfaceC2513z5).b("AdExposureTracker", "Error stopping exposure tracking - " + thM11162exceptionOrNullimpl.getMessage());
        }
    }

    public final void y() {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        Lazy lazy = AbstractC2361pc.a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (Intrinsics.areEqual(getRoute().b, "default")) {
            gestureDetectorOnGestureListenerC2185ec = this;
        } else {
            tf webViewFactory = getWebViewFactory();
            webViewFactory.getClass();
            Intrinsics.checkNotNullParameter("default", "id");
            gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get("default");
        }
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            new A2(gestureDetectorOnGestureListenerC2185ec, !this.D, !this.G, this.i).a(this.X0);
        }
    }

    private final AdConfig.MraidConfig getMraidConfig() {
        return getMAdConfig().getMraid();
    }

    @Override // com.inmobi.media.InterfaceC2475x
    @NotNull
    public AdConfig getAdConfig() {
        return getMAdConfig();
    }

    public final int getArea() {
        return getHeight() * getWidth();
    }

    @NotNull
    public final String getCreativeID() {
        String creativeId = getCreativeId();
        if (creativeId == null) {
            return "";
        }
        return creativeId;
    }

    @NotNull
    public final AdConfig.RenderingConfig getRenderingConfig() {
        return getMAdConfig().getRendering();
    }

    public final int getVisibilityTrackingMinPercentage() {
        if (Intrinsics.areEqual("audio", getAdType())) {
            return getMAdConfig().getViewability().getAudioImpressionMinPercentageViewed();
        }
        return getMAdConfig().getViewability().getWebImpressionMinPercentageViewed();
    }

    public final boolean n() {
        if (!Intrinsics.areEqual(getAdType(), "banner") || !getAdConfig().getMraid3().getBannerEnabled()) {
            if (Intrinsics.areEqual(getAdType(), com.safedk.android.analytics.brandsafety.m.w) && getAdConfig().getMraid3().getInterstitialEnabled()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void setConfiguredArea(long j) {
        this.p0 = ((long) getWidth()) * ((long) getHeight());
    }

    public final void z() {
        getListener().d(this);
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "ad dismissed");
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a();
        }
        C2333o0 c2333o0 = this.D0;
        if (c2333o0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adQualityManager");
            c2333o0 = null;
        }
        if (c2333o0.d.get()) {
            c2333o0.a("session end is already triggered");
            return;
        }
        if (!c2333o0.a.getEnabled()) {
            c2333o0.a("config kill switch - false. ad quality will skip");
        } else if (c2333o0.g == null) {
            c2333o0.a("setup not done. ignore trigger");
        } else {
            c2333o0.d.set(true);
            c2333o0.a(false);
        }
    }

    public final void d(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "processDisableCloseRegionRequest " + this + ' ' + z);
        }
        this.G = z;
        y();
    }

    public final void e(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "processUseCustomCloseRequest " + this + ' ' + z);
        }
        setUseCustomClose(z);
        y();
    }

    public final void a(String url, String templateInfoStr, boolean z) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        Exception exc;
        Activity activity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(templateInfoStr, "templateInfoStr");
        try {
            JSONObject jSONObject = new JSONObject(templateInfoStr);
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                try {
                    String TAG = a1;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "report - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
                } catch (Exception e) {
                    exc = e;
                    gestureDetectorOnGestureListenerC2185ec = this;
                }
            }
            if (Intrinsics.areEqual(getAdType(), com.safedk.android.analytics.brandsafety.m.w) && Build.VERSION.SDK_INT >= 29 && (activity = (Activity) this.q.get()) != null) {
                ScheduledExecutorService scheduledExecutorService = C2189f0.a;
                try {
                    C2189f0.a(activity, this, url, z, jSONObject, this.M0);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    gestureDetectorOnGestureListenerC2185ec = this;
                }
            } else {
                gestureDetectorOnGestureListenerC2185ec = this;
                try {
                    ScheduledExecutorService scheduledExecutorService2 = C2189f0.a;
                    C2189f0.a(gestureDetectorOnGestureListenerC2185ec, this, url, z, jSONObject, gestureDetectorOnGestureListenerC2185ec.M0);
                    return;
                } catch (Exception e3) {
                    e = e3;
                }
            }
        } catch (Exception e4) {
            e = e4;
            gestureDetectorOnGestureListenerC2185ec = this;
        }
        exc = e;
        InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z52 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "issue wile reporting ad", exc);
        }
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final boolean d() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "canRedirectExternally Called");
        }
        if (getRenderingConfig().getAutoRedirectionEnforcement()) {
            return getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime();
        }
        return true;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "disableHardwareAcceleration called. "));
        }
        try {
            setLayerType(1, null);
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public static final void b(GestureDetectorOnGestureListenerC2185ec this$0, String js) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(js, "$js");
        try {
            if (this$0.J.get()) {
                return;
            }
            String str = "javascript:try{" + js + "}catch(e){}";
            InterfaceC2513z5 interfaceC2513z5 = this$0.i;
            if (interfaceC2513z5 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).a(TAG, "Injecting javascript");
            }
            InterfaceC2513z5 interfaceC2513z52 = this$0.i;
            if (interfaceC2513z52 != null) {
                String TAG2 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).c(TAG2, "evaluateScript " + this$0);
            }
            this$0.evaluateJavascript(str, null);
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z53 = this$0.i;
            if (interfaceC2513z53 != null) {
                String str2 = a1;
                ((A5) interfaceC2513z53).b(str2, rf.a(e, H6.a(str2, "TAG", "SDK encountered an unexpected error injecting JavaScript in the Ad container; ")));
            }
        }
    }

    public static final void a(GestureDetectorOnGestureListenerC2185ec this$0) {
        InterfaceC2513z5 interfaceC2513z5;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isAttachedToWindow() || (interfaceC2513z5 = this$0.i) == null) {
            return;
        }
        ((A5) interfaceC2513z5).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.inmobi.media.AbstractC2217gc r24, com.inmobi.commons.core.configs.AdConfig r25) {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.a(com.inmobi.media.gc, com.inmobi.commons.core.configs.AdConfig):void");
    }

    public final void b(String str, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z5).a(str2, Ob.a(this, str2, "TAG", "processMediaPlaybackRequest "));
        }
        if (this.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.i;
            if (interfaceC2513z52 != null) {
                String TAG = a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).b(TAG, "Media playback is not allowed after unload! Ignoring request ...");
                return;
            }
            return;
        }
        if (1 != this.b) {
            InterfaceC2513z5 interfaceC2513z53 = this.i;
            if (interfaceC2513z53 != null) {
                String TAG2 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z53).b(TAG2, "Media playback is only supported on full screen ads! Ignoring request ...");
                return;
            }
            return;
        }
        Activity activity = (Activity) this.q.get();
        if (activity == null) {
            InterfaceC2513z5 interfaceC2513z54 = this.i;
            if (interfaceC2513z54 != null) {
                String TAG3 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                ((A5) interfaceC2513z54).b(TAG3, "Media playback is  not allowed before it is visible! Ignoring request ...");
            }
            a(str, "Media playback is  not allowed before it is visible! Ignoring request ...", "playVideo");
            return;
        }
        F7 f7 = this.v;
        if (f7 != null) {
            f7.a(url, activity);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (r6.equals("html5video") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d7, code lost:
    
        if (r6.equals("inlineVideo") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dc, code lost:
    
        if (r5.x == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e0, code lost:
    
        if (r5.N == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e3, code lost:
    
        r6 = r5.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        if (r6 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e7, code lost:
    
        r2 = com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.a1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        ((com.inmobi.media.A5) r6).c(r2, "HTML5 video supported:" + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ff, code lost:
    
        return r0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.GestureDetectorOnGestureListenerC2185ec.f(java.lang.String):boolean");
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final boolean c() {
        return this.J.get();
    }

    public final void c(final String value) {
        Intrinsics.checkNotNullParameter(value, "js");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "injectJavaScript " + this + " - " + value);
        }
        Intrinsics.checkNotNullParameter(value, "value");
        new Handler(getContainerContext().getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: i丨l.i丨1i
            @Override // java.lang.Runnable
            public final void run() {
                GestureDetectorOnGestureListenerC2185ec.b(this.f16369ill, value);
            }
        });
    }

    public static final void b(GestureDetectorOnGestureListenerC2185ec this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getListener().j(this$0);
    }

    public final void b(String str, String contentId, String url) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z5).c(str2, Ob.a(this, str2, "TAG", "processSaveContentRequest "));
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, "saveContent called: content ID: " + contentId + "; URL: " + url);
        }
        if (!f("saveContent")) {
            InterfaceC2513z5 interfaceC2513z53 = this.i;
            if (interfaceC2513z53 != null) {
                String TAG2 = a1;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z53).b(TAG2, "saveContent called despite the fact that it is not supported");
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", url);
                jSONObject.put("reason", 7);
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            a(str, "sendSaveContentResult(\"saveContent_" + contentId + "\", 'failed', \"" + StringsKt.replace$default(string, "\"", "\\\"", false, 4, (Object) null) + "\");");
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(new C2487xb((byte) -1, url));
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C2268k c2268k = new C2268k(string2, hashSet, this.W0, contentId, 2);
        c2268k.c = str;
        C2413t1.a(c2268k);
    }

    public static final void c(GestureDetectorOnGestureListenerC2185ec this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.t) {
            try {
                if (Intrinsics.areEqual("Loading", this$0.u)) {
                    InterfaceC2513z5 interfaceC2513z5 = this$0.i;
                    if (interfaceC2513z5 != null) {
                        String TAG = a1;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ((A5) interfaceC2513z5).a(TAG, "updateWebViewLoaded " + this$0);
                    }
                    this$0.getListener().f(this$0);
                    this$0.setAndUpdateViewState(Profile.DEFAULT_PROFILE_NAME);
                    InterfaceC2513z5 interfaceC2513z52 = this$0.i;
                    if (interfaceC2513z52 != null) {
                        String TAG2 = a1;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        ((A5) interfaceC2513z52).a(TAG2, "updateWebViewLoaded state changed to " + this$0.u);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "fireNextAdShowComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adShowSuccess'," + z + ");";
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        c(str2);
    }

    public final void b(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (getAdConfig().getPingV2().getEnabled()) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String str = a1;
                ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "handlePing "));
            }
            if (this.b0 == null) {
                this.b0 = new Ia(this.m, this.W);
            }
            Ia ia = this.b0;
            Intrinsics.checkNotNull(ia);
            ia.b(json);
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z52).a(str2, Ob.a(this, str2, "TAG", "pings v2 is disabled "));
        }
        C2329nc c2329nc = this.W;
        if (c2329nc != null) {
            Intrinsics.checkNotNullParameter("unknown", "priority");
            Map mapA = c2329nc.a();
            mapA.put("errorCode", (short) 2257);
            mapA.put("trigger", "unknown");
            mapA.put("retryCount", String.valueOf(0));
            Oa.a("PingFailed", mapA);
        }
        Ha ha = this.m;
        EnumC2321n4[] enumC2321n4Arr = EnumC2321n4.a;
        ((Yb) ha).a("", -100, "Ping V2 is disabled from SDK config", System.currentTimeMillis(), 0);
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final void a(byte b, Map map) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "fireEvent " + this + " 2");
        }
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final void a(String mraidApi) {
        Intrinsics.checkNotNullParameter(mraidApi, "mraidApi");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "sendFraudBeaconAndTelemetryEvent "));
        }
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).a(TAG, "fireDetectAutoRedirectFraud " + this + ' ' + mraidApi);
        }
        c("window.mraidview.fireRedirectFraudBeacon('" + mraidApi + "')");
        String adType = getAdType();
        if (adType == null) {
            adType = "banner";
        }
        InterfaceC2513z5 interfaceC2513z53 = this.i;
        if (interfaceC2513z53 != null) {
            String TAG2 = a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z53).c(TAG2, "sendTelemetryForAutoRedirectFraud " + this + ' ' + mraidApi + ' ' + adType);
        }
        HashMap map = new HashMap();
        String creativeId = getCreativeId();
        if (creativeId != null) {
            map.put("creativeId", creativeId);
        }
        map.put("trigger", mraidApi);
        String impressionId = getImpressionId();
        if (impressionId != null) {
            map.put("impressionId", impressionId);
        }
        map.put("adType", adType);
        InterfaceC2513z5 interfaceC2513z54 = this.i;
        if (interfaceC2513z54 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z54).a(str2, Ob.a(this, str2, "TAG", "processTelemetryEvent "));
        }
        getListener().a("BlockAutoRedirection", map);
    }

    public final void a(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "fireNextAdLoadComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adLoadSuccess'," + z + ");";
        InterfaceC2513z5 interfaceC2513z52 = this.i;
        if (interfaceC2513z52 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z52).c(TAG, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        c(str2);
    }

    public final void a(String str, JSONObject message) {
        short s;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "fireError " + this + " - " + message);
        }
        c("window.imraidview.broadcastEvent('error','" + message + "', '" + str + "');");
        Object objA = C2.a(new C2151cc(message.optString("errorCode")));
        if (Result.m11166isSuccessimpl(objA)) {
            short sShortValue = ((Number) objA).shortValue();
            C2329nc c2329nc = this.W;
            if (c2329nc != null) {
                Map mapA = c2329nc.a();
                switch (sShortValue) {
                    case 101:
                        s = 2261;
                        break;
                    case 102:
                        s = 2262;
                        break;
                    case 103:
                        s = 2263;
                        break;
                    case 104:
                        s = 2267;
                        break;
                    case 105:
                        s = 2266;
                        break;
                    case 106:
                        s = 2265;
                        break;
                    case 107:
                        s = 2264;
                        break;
                    default:
                        switch (sShortValue) {
                            case 301:
                                s = 2268;
                                break;
                            case 302:
                                s = 2269;
                                break;
                            case 303:
                                s = 2270;
                                break;
                            case 304:
                                s = 2271;
                                break;
                            case 305:
                                s = 2272;
                                break;
                            case 306:
                                s = 2273;
                                break;
                            case 307:
                                s = 2274;
                                break;
                            case 308:
                                s = 2275;
                                break;
                            case 309:
                                s = 2276;
                                break;
                            case 310:
                                s = 2277;
                                break;
                            case 311:
                                s = 2278;
                                break;
                            case 312:
                                s = 2280;
                                break;
                            case 313:
                                s = 2281;
                                break;
                            default:
                                s = sShortValue;
                                break;
                        }
                        break;
                }
                mapA.put("errorCode", Short.valueOf(s));
                long j = c2329nc.c;
                ScheduledExecutorService scheduledExecutorService = Ie.a;
                mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
                Pd pd = Pd.a;
                Pd.b("CompanionWebViewLoadFailed", mapA, Td.a);
            }
        }
    }

    public final void a(String str, String message, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "fireError " + this + " - " + message + " - " + str2);
        }
        if (str == null || str2 == null) {
            return;
        }
        a(str, "broadcastEvent('error',\"" + message + "\", \"" + str2 + "\")");
    }

    public final void a(String str, String callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z5).a(str2, Ob.a(this, str2, "TAG", "fireJavaScriptCallback "));
        }
        if (str == null) {
            return;
        }
        c(str + FilenameUtils.EXTENSION_SEPARATOR + callback);
    }

    public void a(C2390ra orientationProperties) {
        Intrinsics.checkNotNullParameter(orientationProperties, "orientationProperties");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "setOrientationProperties "));
        }
        this.C0 = orientationProperties;
        A();
    }

    @Override // com.inmobi.media.InterfaceC2406sa
    public final void a(EnumC2359pa orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "onOrientationUpdate "));
        }
    }

    public static final boolean a(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, JsResult jsResult) {
        InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(gestureDetectorOnGestureListenerC2185ec, str, "TAG", "shouldRenderPopup "));
        }
        if (gestureDetectorOnGestureListenerC2185ec.getRenderingConfig().getShouldRenderPopup()) {
            return true;
        }
        jsResult.cancel();
        InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z52 != null) {
            String str2 = a1;
            ((A5) interfaceC2513z52).a(str2, Ob.a(gestureDetectorOnGestureListenerC2185ec, str2, "TAG", "firePopupBlockedEvent "));
        }
        gestureDetectorOnGestureListenerC2185ec.c("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final boolean a() {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            StringBuilder sbA = H6.a(str, "TAG", "hasUserInteracted ");
            sbA.append(getViewTouchTimestamp());
            sbA.append(' ');
            sbA.append(getRenderingConfig().getUserTouchResetTime());
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        if (!getRenderingConfig().getAutoRedirectionEnforcement() || this.i0) {
            return true;
        }
        return getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime();
    }

    public static final void a(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, String str, String str2, String str3) {
        InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "onUserLandingInitialized " + gestureDetectorOnGestureListenerC2185ec + " isInAppBrowser: " + gestureDetectorOnGestureListenerC2185ec.e);
        }
        gestureDetectorOnGestureListenerC2185ec.c("window.imraid.broadcastEvent('onUserLandingInitialized');");
        if (str2 == null) {
            return;
        }
        gestureDetectorOnGestureListenerC2185ec.a(str2, "broadcastEvent('" + str + "Successful','" + str3 + "');");
    }

    public final void a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (getLandingPageConfig().getEnableOnLpLifeCycleEvent()) {
            InterfaceC2513z5 interfaceC2513z5 = this.i;
            if (interfaceC2513z5 != null) {
                String str = a1;
                ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "onLpLifeCycleEvent "));
            }
            c("window.imraid.broadcastEvent('onLpLifeCycleEvent', " + jsonObject + ");");
        }
    }

    public final void a(String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).a(str, Ob.a(this, str, "TAG", "fireLandingPageTracker "));
        }
        getListener().a(this, trackerName, macros);
    }

    public final void a(boolean z, short s) {
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String TAG = a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "fireRenderProcessGoneTelemetry");
        }
        C2329nc c2329nc = this.W;
        if (c2329nc != null) {
            String strA = c2329nc.a("WebViewRenderProcessGoneEvent");
            String str = c2329nc.a.k;
            if (str == null) {
                str = "";
            }
            Pair pair = TuplesKt.to("trigger", str);
            long j = c2329nc.c;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            Map mapMutableMapOf = MapsKt.mutableMapOf(pair, TuplesKt.to("latency", Long.valueOf(SystemClock.elapsedRealtime() - j)), TuplesKt.to(ShareConstants.FEED_SOURCE_PARAM, "render_view_" + c2329nc.a.a.b()), TuplesKt.to("isCrashed", Boolean.valueOf(z)), TuplesKt.to("creativeId", c2329nc.a.f), TuplesKt.to("errorCode", Short.valueOf(s)));
            Pd pd = Pd.a;
            Pd.b(strA, mapMutableMapOf, Td.a);
        }
    }

    public final void a(GestureDetectorOnGestureListenerC2185ec sourceView, String targetId) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        InterfaceC2513z5 interfaceC2513z5 = this.i;
        if (interfaceC2513z5 != null) {
            String str = a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(this, str, "TAG", "fireShowWebViewSuccess "));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", targetId);
        sourceView.c("window.imraidview.broadcastEvent('webViewShown'," + jSONObject + ");");
    }
}
