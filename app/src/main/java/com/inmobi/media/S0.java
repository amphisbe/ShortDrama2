package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.facebook.appevents.UserDataStore;
import com.facebook.share.internal.ShareConstants;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.S0;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class S0 extends AbstractC2217gc implements InterfaceC2124b2, InterfaceC2187ee, Te, InterfaceC2105a0 {
    public static final /* synthetic */ int M = 0;
    public boolean A;
    public String B;
    public final A C;
    public N D;
    public C2211g6 E;
    public C2499y7 F;
    public final Handler G;
    public final LinkedHashMap H;
    public final U0 I;
    public WatermarkData J;
    public final Lazy K;
    public final K0 L;
    public byte a;
    public AdConfig b;
    public WeakReference c;
    public C2331ne d;
    public B0 e;
    public WeakReference f;
    public ArrayList g;
    public T7 h;
    public HashMap i;
    public InterfaceC2513z5 j;
    public byte k;
    public Handler l;
    public boolean m;
    public GestureDetectorOnGestureListenerC2185ec n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public C2149ca s;
    public Z t;
    public C2492y0 u;
    public C2219ge v;
    public int w;
    public int x;
    public long y;
    public TreeSet z;

    public static /* synthetic */ void R() {
    }

    public static /* synthetic */ void U() {
    }

    public static final tf c(S0 s0) {
        return (tf) s0.K.getValue();
    }

    public static final /* synthetic */ String e() {
        return "S0";
    }

    @Nullable
    public Integer F() {
        return null;
    }

    public abstract byte J();

    @Nullable
    public final String L() {
        return d(0);
    }

    @WorkerThread
    public abstract /* synthetic */ void a(int i, @NotNull GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec);

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, boolean z) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "onRenderProcessGone didCrash=" + z + " state=" + ((int) this.a));
        }
        byte b = this.a;
        if (b == 0) {
            short s = z ? (short) 2214 : (short) 2213;
            m0();
            renderView.a(z, s);
            return;
        }
        if (b == 1) {
            short s2 = z ? (short) 2216 : (short) 2215;
            m0();
            b(s2);
            F0 f0R = r();
            if (f0R != null) {
                f0R.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 3) {
            renderView.a(z, z ? (short) 2226 : (short) 2225);
            return;
        }
        if (b == 2) {
            m0();
            b(z ? (short) 2218 : (short) 2217);
            F0 f0R2 = r();
            if (f0R2 != null) {
                f0R2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 4 || b == 6 || b == 7 || b != 8) {
            return;
        }
        renderView.a(z, z ? (short) 2240 : (short) 2241);
    }

    @WorkerThread
    public abstract /* synthetic */ void b();

    public final void d(byte b) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "from ");
            sbA.append((int) this.a);
            sbA.append(" to ");
            sbA.append((int) b);
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).d("S0", sbA.toString());
        }
        this.a = b;
    }

    @UiThread
    public final void f(int i) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "initializeHtmlAdContainer ", this));
        }
        Context contextT = t();
        if (contextT == null) {
            return;
        }
        try {
            if (this.g.get(i) != null && ((gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.g.get(i)) == null || !gestureDetectorOnGestureListenerC2185ec.J.get())) {
                return;
            }
            C2220h c2220hB = b(i);
            Q qA = a(i);
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = ((tf) this.K.getValue()).a(new Cc("adUnit-" + i, "default"), contextT, (short) 0, qA);
            this.g.set(i, gestureDetectorOnGestureListenerC2185ecA);
            AdConfig adConfig = this.b;
            Intrinsics.checkNotNull(adConfig);
            gestureDetectorOnGestureListenerC2185ecA.a(this, adConfig);
            InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ecA.i;
            if (interfaceC2513z52 != null) {
                String str = GestureDetectorOnGestureListenerC2185ec.a1;
                ((A5) interfaceC2513z52).c(str, Ob.a(gestureDetectorOnGestureListenerC2185ecA, str, "TAG", "initContextualData "));
            }
            gestureDetectorOnGestureListenerC2185ecA.T0 = new C2176e3(c2220hB, gestureDetectorOnGestureListenerC2185ecA.T);
        } catch (Exception e) {
            a((GestureDetectorOnGestureListenerC2185ec) this.g.get(this.w), (short) 2136);
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).a("S0", "Exception while initializing WebView", e);
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public final void g(@Nullable F0 f0) {
        Boolean boolO;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "adUnitEventListener setter ", this));
        }
        WeakReference weakReference = new WeakReference(f0);
        this.f = weakReference;
        String strQ = q();
        C2492y0 c2492y0 = this.u;
        N n = new N(weakReference, strQ, (c2492y0 == null || (boolO = c2492y0.o()) == null) ? false : boolO.booleanValue());
        this.D = n;
        InterfaceC2513z5 logger = this.j;
        if (logger != null) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            n.f = logger;
        }
    }

    public final void h(int i) {
        this.w = i;
    }

    @WorkerThread
    @NotNull
    public final T h0() {
        String string;
        Integer num;
        Integer num2;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "prepareAdRequest ", this));
        }
        Context contextT = t();
        X9 x9 = null;
        Z9 z9 = contextT != null ? new Z9(contextT, this.j) : null;
        AdConfig adConfig = this.b;
        String url = adConfig != null ? adConfig.getUrl() : null;
        AdConfig adConfig2 = this.b;
        Intrinsics.checkNotNull(adConfig2);
        C2442ue c2442ue = new C2442ue(adConfig2.getIncludeIds());
        ArrayList arrayListA = Nc.a().a();
        if (arrayListA.isEmpty()) {
            string = null;
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(URLEncoder.encode(((C2252j) it.next()).b, "UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
            }
            string = jSONArray.toString();
        }
        Z z = this.t;
        if (z9 != null) {
            if (z9.d) {
                x9 = new X9(MapsKt.hashMapOf(TuplesKt.to("n-h-id", z9.c)));
            } else {
                InterfaceC2513z5 interfaceC2513z52 = z9.b;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).a("NovatiqDataHandler", "Novatiq disabled. skip");
                }
                x9 = new X9(MapsKt.emptyMap());
            }
        }
        X9 x92 = x9;
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        AdConfig adConfig3 = this.b;
        T t = new T(url, c2442ue, string, z, x92, interfaceC2513z53, adConfig3 != null ? adConfig3.getApplyGzipReq() : false);
        t.C = this.t.i();
        t.B = q();
        Intrinsics.checkNotNullParameter("unifiedSdkJson", "<set-?>");
        t.A = "unifiedSdkJson";
        t.D = o();
        C2499y7 c2499y7 = this.F;
        int iIntValue = 15000;
        t.p = (c2499y7 == null || (num2 = c2499y7.d) == null) ? 15000 : num2.intValue();
        C2499y7 c2499y72 = this.F;
        if (c2499y72 != null && (num = c2499y72.d) != null) {
            iIntValue = num.intValue();
        }
        t.q = iIntValue;
        t.o = X();
        return t;
    }

    public final void i(int i) {
        this.x = i;
    }

    @Nullable
    public final AdConfig j() {
        return this.b;
    }

    @UiThread
    public abstract void j0();

    @Nullable
    public final InterfaceC2475x k() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "adMarkupContainer getter ", this));
        }
        byte b = this.a;
        String strE = E();
        int iHashCode = strE.hashCode();
        if (iHashCode == -1084172778) {
            if (!strE.equals("inmobiJson") || b == 0 || 1 == b || 3 == b || 2 == b) {
                return null;
            }
            return this.h;
        }
        if (iHashCode == 3213227) {
            if (!strE.equals("html") || b == 0 || 1 == b || 3 == b || 8 == b) {
                return null;
            }
            return w();
        }
        if (iHashCode != 1236050372 || !strE.equals("htmlUrl") || b == 0 || 1 == b || 3 == b || 8 == b) {
            return null;
        }
        return w();
    }

    @Nullable
    public final AdMetaInfo l() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "adMetaInfo getter ", this));
        }
        C2220h c2220hM = m();
        if (c2220hM != null) {
            return c2220hM.d();
        }
        return null;
    }

    @Nullable
    public final C2220h m() {
        return b(0);
    }

    @Nullable
    public final String n() {
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null) {
            return c2492y0.c();
        }
        return null;
    }

    public HashMap o() {
        return new HashMap();
    }

    @NotNull
    public abstract String q();

    public S0(@NotNull Context context, @NotNull Z adPlacement, @Nullable F0 f0) {
        Boolean boolO;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPlacement, "adPlacement");
        this.g = new ArrayList();
        this.y = -1L;
        this.z = new TreeSet();
        this.C = A.a;
        this.G = new Handler(Looper.getMainLooper());
        this.H = new LinkedHashMap();
        this.I = new U0(this);
        this.K = LazyKt.lazy(new R0(this));
        this.L = new K0(this);
        Intrinsics.checkNotNullExpressionValue("S0", "TAG");
        toString();
        this.c = new WeakReference(context);
        this.t = adPlacement;
        WeakReference weakReference = new WeakReference(f0);
        this.f = weakReference;
        String strQ = q();
        C2492y0 c2492y0 = this.u;
        this.D = new N(weakReference, strQ, (c2492y0 == null || (boolO = c2492y0.o()) == null) ? false : boolO.booleanValue());
        n0();
    }

    public final int A() {
        return this.x;
    }

    @WorkerThread
    public long A0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "timeSincePodShow ", this));
        }
        if (this.A) {
            return System.currentTimeMillis() - this.y;
        }
        return -1L;
    }

    @NotNull
    public final TreeSet<Integer> B() {
        return this.z;
    }

    public final Ue B0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "trySetTheLocalVideoDescriptor ", this));
        }
        C2220h c2220hM = m();
        if (c2220hM == null) {
            throw new IllegalStateException("No ad");
        }
        if (!(c2220hM instanceof W8)) {
            return null;
        }
        W8 w8 = (W8) c2220hM;
        C2252j c2252jB = Nc.a().b(w8.a);
        if (c2252jB == null || !c2252jB.a()) {
            throw new IllegalStateException("Asset not available in cache");
        }
        String str = c2252jB.c;
        String str2 = w8.b;
        String str3 = w8.c;
        ArrayList arrayList = w8.d;
        ArrayList arrayList2 = w8.e;
        AdConfig adConfig = this.b;
        Intrinsics.checkNotNull(adConfig);
        return new Ue(str, str2, str3, arrayList, arrayList2, adConfig.getVastVideo());
    }

    public final long C() {
        return this.y;
    }

    public final void C0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).b("S0", "ad unloaded");
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).d("S0", "AdUnit " + this + " state - UNLOADED");
        }
        d((byte) 8);
    }

    @Nullable
    public final Handler D() {
        return this.l;
    }

    @NotNull
    public final String E() {
        String strU;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "markupType getter ", this));
        }
        C2220h c2220hM = m();
        return (c2220hM == null || (strU = c2220hM.u()) == null) ? "unknown" : strU;
    }

    @Nullable
    public final T7 G() {
        return this.h;
    }

    @Nullable
    public final C2149ca H() {
        return this.s;
    }

    @NotNull
    public final Z I() {
        return this.t;
    }

    @WorkerThread
    @Nullable
    public String K() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getPodAdContext ", this));
        }
        if (this.A) {
            return this.B;
        }
        return null;
    }

    @Nullable
    public final Map<String, String> M() {
        return this.t.f();
    }

    @WorkerThread
    @NotNull
    public JSONArray N() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getRenderableAdIndexes ", this));
        }
        JSONArray jSONArray = new JSONArray();
        for (Integer num : this.z) {
            Intrinsics.checkNotNull(num);
            jSONArray.put(num.intValue());
        }
        return jSONArray;
    }

    @WorkerThread
    public long O() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getShowTimeStamp ", this));
        }
        if (this.A) {
            return this.y;
        }
        return -1L;
    }

    @UiThread
    public final byte Q() {
        return this.a;
    }

    public final String S() {
        LinkedList<C2220h> linkedListF;
        C2220h c2220h;
        String strW;
        C2492y0 c2492y0 = this.u;
        return (c2492y0 == null || (linkedListF = c2492y0.f()) == null || (c2220h = (C2220h) CollectionsKt.firstOrNull((List) linkedListF)) == null || (strW = c2220h.w()) == null) ? "" : strW;
    }

    public final byte T() {
        return this.k;
    }

    public final void V() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "handleInterActive ", this));
        }
        A a = this.C;
        int iHashCode = hashCode();
        J0 j0 = new J0(this);
        a.getClass();
        A.a(iHashCode, j0);
    }

    public final boolean W() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "hasAdExpired ", this));
        }
        C2220h c2220hM = m();
        if (c2220hM == null) {
            return false;
        }
        AdConfig adConfig = this.b;
        Intrinsics.checkNotNull(adConfig);
        return c2220hM.a(adConfig.getCacheConfig(q()).getTimeToLive());
    }

    @VisibleForTesting
    public final boolean X() {
        AdConfig.RenderingConfig rendering;
        AdConfig adConfig = this.b;
        return adConfig != null && (rendering = adConfig.getRendering()) != null && rendering.getEnablePubMuteControl() && Uc.o();
    }

    public final boolean Y() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "isBlockingStateForLoadWithResponse getter " + this + " state=" + ((int) this.a));
        }
        if (!G4.a.a()) {
            g();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), true, (short) 2141);
            return true;
        }
        if (f0()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                StringBuilder sbA = H6.a("S0", "TAG", "Some of the dependency libraries for ");
                sbA.append(q());
                sbA.append(" not found");
                ((A5) interfaceC2513z52).b("S0", sbA.toString());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return true;
        }
        byte b = this.a;
        if (b == 1) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).b("S0", "load with reasponse called while loading");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, (short) 2001);
            return true;
        }
        if (b != 7) {
            return false;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z54).b("S0", "ad active before load");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2003);
        return true;
    }

    public final boolean Z() {
        return this.o;
    }

    public final boolean a0() {
        return this.m;
    }

    public final boolean b0() {
        return this.A;
    }

    @UiThread
    public void c0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "load  ", this));
        }
        U0 u0 = this.I;
        u0.getClass();
        u0.c = SystemClock.elapsedRealtime();
        a(new L0(this), new M0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d0() throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S0.d0():void");
    }

    public final void e(@Nullable C2492y0 c2492y0) {
        this.u = c2492y0;
    }

    public final void e0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "makeUnitActive ", this));
        }
        this.o = false;
    }

    public boolean f0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "missingPrerequisitesForAd ", this));
        }
        try {
            Reflection.getOrCreateKotlinClass(RecyclerView.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(CustomTabsClient.class).getSimpleName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public void g0() {
        U0 u0 = this.I;
        u0.getClass();
        u0.h = SystemClock.elapsedRealtime();
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void h(@NotNull final GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onRenderViewSignaledAdReady ", this));
        }
        if (this.o || t() == null) {
            b((short) 2186);
            return;
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: i丨l.丨ii丨111i
                @Override // java.lang.Runnable
                public final void run() {
                    S0.c(this.f16512ill, renderView);
                }
            });
        } else {
            b((short) 2187);
        }
    }

    public final void i() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "fireAdServedBeacon ", this));
        }
        InterfaceC2475x interfaceC2475xK = k();
        if (interfaceC2475xK == null) {
            return;
        }
        interfaceC2475xK.a((byte) 2, null);
    }

    @NotNull
    public C2331ne i0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "provideTimeoutConfigurations ", this));
        }
        C2331ne c2331ne = this.d;
        Intrinsics.checkNotNull(c2331ne);
        return c2331ne;
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void j(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        byte b = this.a;
        if (b == 2) {
            C0();
            b((byte) 1);
            F0 f0R = r();
            InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
            if (f0R != null) {
                f0R.a(this, inMobiAdRequestStatus);
            } else {
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).a();
                }
            }
            b((short) 2238);
            renderView.b();
            return;
        }
        if (b == 4) {
            n(renderView);
            renderView.b();
            b((byte) 4);
        } else {
            if (b == 6 || b == 7) {
                o(renderView);
                return;
            }
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                StringBuilder sbA = H6.a("S0", "TAG", "onUnloadCalled - invalid state - ");
                sbA.append((int) this.a);
                ((A5) interfaceC2513z52).b("S0", sbA.toString());
            }
        }
    }

    @CallSuper
    @UiThread
    public void k0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "resetContainersForNextAd ", this));
        }
        T7 t7 = this.h;
        if (t7 != null) {
            t7.b();
        }
        this.h = null;
        int size = this.g.size();
        int i = this.x;
        if (size <= i || this.g.get(i) == null) {
            return;
        }
        a(this.x, false);
    }

    public final S6 l0() {
        String strS;
        String strP;
        String strW;
        String str;
        String str2;
        String str3;
        boolean z;
        String strT;
        Boolean boolO;
        long jL = this.t.l();
        C2220h c2220hU = u();
        if (c2220hU == null || (strS = c2220hU.s()) == null) {
            strS = "";
        }
        String strValueOf = String.valueOf(this.t.m());
        String strQ = q();
        String strE = E();
        C2220h c2220hU2 = u();
        if (c2220hU2 == null || (strP = c2220hU2.p()) == null) {
            strP = "";
        }
        C2220h c2220hU3 = u();
        if (c2220hU3 == null || (strW = c2220hU3.w()) == null) {
            strW = "";
        }
        C2492y0 c2492y0 = this.u;
        boolean zBooleanValue = (c2492y0 == null || (boolO = c2492y0.o()) == null) ? false : boolO.booleanValue();
        C2220h c2220hU4 = u();
        if (c2220hU4 == null || (strT = c2220hU4.t()) == null) {
            boolean z2 = zBooleanValue;
            str = "";
            str2 = strP;
            str3 = strW;
            z = z2;
        } else {
            str2 = strP;
            str3 = strW;
            z = zBooleanValue;
            str = strT;
        }
        return new S6(jL, strS, strValueOf, strQ, strE, str2, str3, z, str);
    }

    public void m(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "Render view signaled ad ready, for index ");
            sbA.append(this.g.indexOf(gestureDetectorOnGestureListenerC2185ec));
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).a("S0", sbA.toString());
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).a("S0", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            ((A5) interfaceC2513z53).b();
        }
    }

    public final void m0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).d("S0", "AdUnit " + this + " state - FAILED");
        }
        d((byte) 3);
        b((byte) 1);
    }

    public void n(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        int iL2;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "onAdUnloadedAfterLoadSuccess");
        }
        if (!this.A || (iL2 = l(renderView)) <= this.x) {
            C0();
        } else {
            this.z.remove(Integer.valueOf(iL2));
        }
    }

    public final void n0() {
        Intrinsics.checkNotNullExpressionValue("S0", "TAG");
        toString();
        String strB = Uc.b();
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("ads", strB, null);
        this.b = configA instanceof AdConfig ? (AdConfig) configA : null;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "timeOutConfiguration getter ", this));
        }
        AdConfig adConfig = this.b;
        Intrinsics.checkNotNull(adConfig);
        this.d = adConfig.getTimeouts();
        d((byte) 0);
        this.e = new B0(this, this, this.t);
        this.i = new HashMap();
        this.k = (byte) -1;
        this.l = new Handler(Looper.getMainLooper());
        this.m = false;
        this.v = new C2219ge(this);
    }

    public void o(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "onAdUnloadedAfterShowSuccess");
        }
        renderView.i();
        b((byte) 4);
    }

    public final boolean o0() {
        Unit unit;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "shouldBlockLoadAd ", this));
        }
        C2220h c2220hM = m();
        if (c2220hM != null && 4 == this.a && !W()) {
            F0 f0R = r();
            if (f0R != null) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z52).a("S0", "ad is ready - load success");
                }
                f(f0R);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                b((short) 2188);
            }
            return true;
        }
        if (c2220hM == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2131);
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).b("S0", "ad no longer available");
            }
            return true;
        }
        if (2 != this.a) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2132);
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                StringBuilder sbA = H6.a("S0", "TAG", "ad no longer available. state - ");
                sbA.append((int) this.a);
                ((A5) interfaceC2513z54).b("S0", sbA.toString());
            }
            return true;
        }
        if (!W()) {
            return false;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2133);
        InterfaceC2513z5 interfaceC2513z55 = this.j;
        if (interfaceC2513z55 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z55).b("S0", "ad is expired");
        }
        return true;
    }

    @NotNull
    public final B0 p() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "adStore getter ", this));
        }
        if (this.e == null) {
            this.e = new B0(this, this, this.t);
        }
        B0 b0 = this.e;
        Intrinsics.checkNotNull(b0);
        return b0;
    }

    public final boolean p0() {
        AdConfig adConfig;
        return Intrinsics.areEqual(this.t.m(), "AB") && (adConfig = this.b) != null && adConfig.getSkipNetCheckHB();
    }

    public void q0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "signalAvailabilityChange ", this));
        }
    }

    @Nullable
    public final F0 r() {
        InterfaceC2513z5 interfaceC2513z5;
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c("S0", D0.a("S0", "TAG", "adUnitEventListener getter ", this));
        }
        F0 f0 = (F0) this.f.get();
        if (f0 == null && (interfaceC2513z5 = this.j) != null) {
            ((A5) interfaceC2513z5).b("InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return f0;
    }

    public void r0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "signalSuccess ", this));
        }
    }

    @NotNull
    public final U0 s() {
        return this.I;
    }

    @UiThread
    public final void s0() {
        LinkedList<C2220h> linkedListF;
        C2220h c2220h;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "startLoadingHTMLAd ", this));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = null;
        try {
            f(this.w);
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                StringBuilder sb = new StringBuilder("Loading ad with impressionId : ");
                C2492y0 c2492y0 = this.u;
                sb.append((c2492y0 == null || (linkedListF = c2492y0.f()) == null || (c2220h = linkedListF.get(this.w)) == null) ? null : c2220h.s());
                ((A5) interfaceC2513z52).a("S0", sb.toString());
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = (GestureDetectorOnGestureListenerC2185ec) this.g.get(this.w);
            String strE = E();
            if (Intrinsics.areEqual(strE, "html")) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z53).a("S0", "loading into weview for " + E());
                }
                if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                    gestureDetectorOnGestureListenerC2185ec2.d(d(this.w));
                }
            } else if (Intrinsics.areEqual(strE, "htmlUrl")) {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z54).a("S0", "loading into weview for " + E());
                }
                if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                    gestureDetectorOnGestureListenerC2185ec2.e(d(this.w));
                }
            }
            a(true, gestureDetectorOnGestureListenerC2185ec2);
            if (gestureDetectorOnGestureListenerC2185ec2 == null || !Intrinsics.areEqual(E(), "htmlUrl")) {
                return;
            }
            k(gestureDetectorOnGestureListenerC2185ec2);
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z55 = this.j;
            if (interfaceC2513z55 != null) {
                ((A5) interfaceC2513z55).a("S0", rf.a(e, H6.a("S0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            int i = this.w;
            if (i >= 0 && i < this.g.size()) {
                gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.g.get(this.w);
            }
            a(gestureDetectorOnGestureListenerC2185ec, (short) 2135);
        }
    }

    @Nullable
    public final Context t() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public final void t0() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdLoadCalled ", this));
        }
        HashMap map = new HashMap();
        c(map);
        c("AdLoadCalled", map);
    }

    public final C2220h u() {
        return this.A ? b(this.w) : m();
    }

    public final void u0() {
        Boolean boolO;
        String strP;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "submitAdLoadSuccessfulEvent ADunit markuptype : ");
            sbA.append(E());
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).c("S0", sbA.toString());
        }
        HashMap map = new HashMap();
        long j = this.I.c;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", E());
        C2220h c2220hU = u();
        if (c2220hU != null && (strP = c2220hU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        C2211g6 c2211g6 = this.E;
        if (c2211g6 != null) {
            map.put("retryCount", Integer.valueOf(c2211g6.b));
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c("AdLoadSuccessful", map);
    }

    @NotNull
    public final A v() {
        return this.C;
    }

    public final void v0() {
        String strP;
        Boolean boolO;
        HashMap map = new HashMap();
        c(map);
        map.put("markupType", E());
        long j = this.I.h;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("metadataBlob", S());
        C2211g6 c2211g6 = this.E;
        if (c2211g6 != null) {
            map.put("retryCount", Integer.valueOf(c2211g6.b));
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        C2220h c2220hU = u();
        if (c2220hU != null && (strP = c2220hU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        c("ParseSuccess", map);
    }

    @Nullable
    public GestureDetectorOnGestureListenerC2185ec w() {
        if (this.g.size() <= 0 || this.x >= this.g.size()) {
            return null;
        }
        return (GestureDetectorOnGestureListenerC2185ec) this.g.get(this.x);
    }

    public final void w0() {
        Boolean boolO;
        String strP;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdShowCalled ", this));
        }
        U0 u0 = this.I;
        u0.getClass();
        u0.e = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        map.put("markupType", E());
        long j = this.I.i;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        C2220h c2220hB = this.A ? b(this.x) : m();
        if (c2220hB != null && (strP = c2220hB.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c("AdShowCalled", map);
    }

    @Nullable
    public final GestureDetectorOnGestureListenerC2185ec x() {
        return this.n;
    }

    public final void x0() {
        Boolean boolO;
        String strP;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdShowSuccess ", this));
        }
        HashMap map = new HashMap();
        long j = this.I.e;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", E());
        C2220h c2220hB = this.A ? b(this.x) : m();
        if (c2220hB != null && (strP = c2220hB.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c("AdShowSuccessful", map);
    }

    @Nullable
    public final C2492y0 y() {
        return this.u;
    }

    public final void y0() {
        HashMap map = new HashMap();
        c(map);
        c("AdGetSignalsCalled", map);
    }

    public final int z() {
        return this.w;
    }

    public final void z0() {
        Boolean boolO;
        String strP;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "submitRenderSuccessEvent ADunit markuptype : ");
            sbA.append(E());
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).c("S0", sbA.toString());
        }
        HashMap map = new HashMap();
        long j = this.I.g;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", E());
        C2220h c2220hB = this.A ? b(this.x) : m();
        if (c2220hB != null && (strP = c2220hB.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        C2211g6 c2211g6 = this.E;
        if (c2211g6 != null) {
            map.put("retryCount", Integer.valueOf(c2211g6.b));
        }
        map.put("plType", Byte.valueOf(J()));
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c((Map) map);
        c("RenderSuccess", map);
    }

    @NotNull
    public final Unit P() {
        F0 f0R = r();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a(f0R, jCurrentTimeMillis)) {
            return Unit.INSTANCE;
        }
        this.r = true;
        if (this.s == null) {
            this.s = new C2149ca(this);
        }
        A a = this.C;
        int iHashCode = hashCode();
        H4 h4 = new H4(this, jCurrentTimeMillis, this.j);
        a.getClass();
        A.a(iHashCode, h4);
        return Unit.INSTANCE;
    }

    public final void b(boolean z) {
        this.m = z;
    }

    public final void c(boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "setIsAssetReady ", this));
        }
        this.p = z;
    }

    public final Set e(int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getViewabilityTrackers ", this));
        }
        HashMap map = this.i;
        if (map != null) {
            return (Set) map.get(Integer.valueOf(i));
        }
        return null;
    }

    @VisibleForTesting(otherwise = 2)
    public final boolean b(@Nullable C2220h c2220h) {
        C2380r0 c2380r0Q;
        AdConfig.RenderingConfig rendering;
        AdConfig adConfig = this.b;
        boolean z = false;
        boolean enableImmersive = (adConfig == null || (rendering = adConfig.getRendering()) == null) ? false : rendering.getEnableImmersive();
        boolean z2 = U3.i;
        boolean zA = (c2220h == null || (c2380r0Q = c2220h.q()) == null) ? false : c2380r0Q.a(false);
        if (enableImmersive && z2 && zA) {
            z = true;
        }
        if (!z) {
            b(enableImmersive, z2, zA);
        }
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).a("S0", "Immersive support - config, device, adResponse - (" + enableImmersive + ' ' + z2 + ' ' + zA + ')');
        }
        return z;
    }

    @Nullable
    public final String d(int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getPubContent ", this));
        }
        if (i > 0 && !this.A) {
            return "";
        }
        C2220h c2220hB = b(i);
        if (c2220hB != null) {
            return c2220hB.x();
        }
        return null;
    }

    @WorkerThread
    public int l(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getCurrentRenderingPodAdIndex ", this));
        }
        if (!this.A) {
            return -1;
        }
        int iIndexOf = this.g.indexOf(renderView);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c("S0", X8.a("S0", "TAG", "getCurrentRenderingPodAdIndex ", iIndexOf));
        }
        return iIndexOf;
    }

    public final boolean c(int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "getAllowAutoRedirectionForIndex " + this + " index - " + i);
        }
        C2220h c2220hB = b(i);
        return c2220hB != null && c2220hB.i();
    }

    public final void e(@NotNull F0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onFetchSuccess ", this));
        }
        v0();
        AdMetaInfo adMetaInfoL = l();
        if (adMetaInfoL == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).b("S0", "ad meta info null. fail");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2106);
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z53).a("S0", "callback - onAdFetchSuccess");
        }
        listener.b(adMetaInfoL);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void i(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "RenderView visible, for index ");
            sbA.append(this.g.indexOf(renderView));
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).a("S0", sbA.toString());
        }
    }

    @UiThread
    public final void h() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "destroyAllContainer ", this));
        }
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            a(this, i, false, 2, null);
        }
    }

    @UiThread
    public final void c(@NotNull C2492y0 adSet) {
        Intrinsics.checkNotNullParameter(adSet, "adSet");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAdFetchSuccessful ", this));
        }
        if (this.a == 1) {
            this.u = adSet;
        }
        if (!this.o && t() != null) {
            a(adSet);
            return;
        }
        b((short) 2185);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).b("S0", "adUnit is destroyed");
        }
    }

    @UiThread
    public void g() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "clear ", this));
        }
        if (this.o) {
            return;
        }
        this.o = true;
        Handler handler = this.l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a("S0", D0.a("S0", "TAG", "clearAdPods ", this));
        }
        if (this.A) {
            h();
            this.g.clear();
            this.w = 0;
            this.x = 0;
            this.z.clear();
        }
        C2211g6 c2211g6 = this.E;
        if (c2211g6 != null) {
            c2211g6.b = 0;
        }
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
        k0();
        d((byte) 0);
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z53).d("S0", "AdUnit " + this + " state - CREATED");
        }
        A a = this.C;
        int iHashCode = hashCode();
        a.getClass();
        SparseArray sparseArray = A.b;
        sparseArray.remove(iHashCode);
        Intrinsics.checkNotNullExpressionValue(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "TAG");
        sparseArray.size();
        this.q = false;
        this.n = null;
        this.m = false;
        this.p = false;
        this.r = false;
        this.u = null;
        this.A = false;
    }

    public final void d(@NotNull F0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAdDisplayed ", this));
        }
        AdMetaInfo adMetaInfoL = l();
        if (adMetaInfoL == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).b("S0", "callback onAdDisplayed failed. ad meta info is null");
            }
            a(listener, (short) 85);
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z53).a("S0", "callback - onAdDisplayed");
        }
        listener.a(adMetaInfoL);
    }

    public final void k(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        List<String> listC;
        int iIndexOf = this.g.indexOf(gestureDetectorOnGestureListenerC2185ec);
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).a("S0", "fireLoadAdTokenUrlSuccessful : " + iIndexOf + ' ' + this);
        }
        C2220h c2220hB = b(iIndexOf);
        if (c2220hB == null || (listC = c2220hB.c(C2220h.LOAD_AD_TOKEN_URL)) == null) {
            return;
        }
        Iterator<String> it = listC.iterator();
        while (it.hasNext()) {
            C2478x2.a.a(it.next(), true, this.j);
        }
    }

    @VisibleForTesting
    public final void b(boolean z, boolean z2, boolean z3) {
        Pair<String, Short> pairA = a(z, z2, z3);
        String strComponent1 = pairA.component1();
        short sShortValue = pairA.component2().shortValue();
        HashMap map = new HashMap();
        map.put("reason", strComponent1);
        map.put("errorCode", Short.valueOf(sShortValue));
        c("ImmersiveNotSupported", map);
    }

    public static final void e(S0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (6 == this$0.a) {
            this$0.a(true, (short) 2158);
        }
    }

    @Nullable
    public final C2220h b(int i) {
        Iterable iterableEmptyList;
        LinkedList<C2220h> linkedListF;
        LinkedList<C2220h> linkedListF2;
        Intrinsics.checkNotNullExpressionValue("S0", "TAG");
        toString();
        C2492y0 c2492y0 = this.u;
        if (c2492y0 == null || (linkedListF2 = c2492y0.f()) == null || (iterableEmptyList = CollectionsKt.getIndices(linkedListF2)) == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        if (CollectionsKt.contains(iterableEmptyList, Integer.valueOf(i))) {
            C2492y0 c2492y02 = this.u;
            if (c2492y02 == null || (linkedListF = c2492y02.f()) == null) {
                return null;
            }
            return linkedListF.get(i);
        }
        C2492y0 c2492y03 = this.u;
        if (c2492y03 != null) {
            return c2492y03.p();
        }
        return null;
    }

    public static final void a(Context context, S0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C2343oa c2343oa = AbstractC2327na.a;
        AdConfig adConfig = this$0.b;
        c2343oa.getClass();
        try {
            if (!Omid.isActive()) {
                Omid.activate(context);
            } else {
                c2343oa.a(adConfig);
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public void c(@NotNull String monetizationContext) {
        Intrinsics.checkNotNullParameter(monetizationContext, "monetizationContext");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "setMonetizationContext ", this));
        }
        this.t.b(monetizationContext);
    }

    @UiThread
    public final void d(@NotNull C2492y0 adSet) {
        Intrinsics.checkNotNullParameter(adSet, "adSet");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAuctionNotClosed ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c("S0", D0.a("S0", "TAG", "handleAuctionNotClosed ", this));
        }
        if (this.a == 1) {
            this.u = adSet;
            this.A = adSet != null ? adSet.n() : false;
            F0 f0R = r();
            if (f0R != null) {
                f0R.a(this.t, adSet);
            }
        }
    }

    @UiThread
    public final boolean e(byte b) {
        int iY;
        Integer num;
        long j;
        Integer num2;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "startTimer ", this));
        }
        if (b == 0) {
            C2499y7 c2499y7 = this.F;
            if (c2499y7 != null && (num2 = c2499y7.d) != null) {
                iY = num2.intValue();
                j = iY;
            }
            j = 15000;
        } else if (b == 1) {
            C2499y7 c2499y72 = this.F;
            if (c2499y72 != null) {
                iY = c2499y72.c;
                j = iY;
            }
            j = 15000;
        } else {
            if (b == 2) {
                C2499y7 c2499y73 = this.F;
                if (c2499y73 != null && (num = c2499y73.e) != null) {
                    iY = num.intValue();
                }
                j = 15000;
            } else if (b == 4) {
                C2331ne c2331ne = this.d;
                Intrinsics.checkNotNull(c2331ne);
                iY = c2331ne.Y();
            } else {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z52).b("S0", "Invalid value for timeOutScenario passed!. Please pass a valid value");
                }
                return false;
            }
            j = iY;
        }
        C2219ge c2219ge = this.v;
        if (c2219ge != null) {
            Intrinsics.checkNotNullExpressionValue(UserDataStore.GENDER, "TAG");
            if (c2219ge.b.containsKey(Byte.valueOf(b))) {
                Intrinsics.checkNotNullExpressionValue(UserDataStore.GENDER, "TAG");
                Timer timer = (Timer) c2219ge.b.get(Byte.valueOf(b));
                if (timer != null) {
                    timer.cancel();
                    c2219ge.b.remove(Byte.valueOf(b));
                }
            }
            try {
                Timer timer2 = new Timer(UserDataStore.GENDER);
                c2219ge.b.put(Byte.valueOf(b), timer2);
                timer2.schedule(new C2203fe(c2219ge, b), j);
                return true;
            } catch (InternalError e) {
                Intrinsics.checkNotNullExpressionValue(UserDataStore.GENDER, "TAG");
                e.toString();
            } catch (OutOfMemoryError unused) {
                Intrinsics.checkNotNullExpressionValue(UserDataStore.GENDER, "TAG");
                AbstractC2228h7.a((byte) 1, UserDataStore.GENDER, "Could not execute timer due to OutOfMemory.");
                c2219ge.a.c(b);
            }
        }
        return false;
    }

    public final int b(String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "parseViewabilityResponseValue ", this));
        }
        if (StringsKt.startsWith$default(str, "track_", false, 2, (Object) null)) {
            str = str.substring(6);
            Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).substring(startIndex)");
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final short c(@NotNull F0 adUnitEventListener) {
        HashMap mapA;
        short s;
        T7 t7;
        Intrinsics.checkNotNullParameter(adUnitEventListener, "adUnitEventListener");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "loadMarkupInContainerNative ", this));
        }
        WeakReference weakReference = new WeakReference(adUnitEventListener);
        try {
            byte bJ = J();
            JSONObject jSONObject = new JSONObject(L());
            AdConfig adConfig = this.b;
            Intrinsics.checkNotNull(adConfig);
            C2492y0 c2492y0 = this.u;
            if (c2492y0 == null) {
                mapA = null;
            } else {
                boolean z = T9.a;
                mapA = T9.a(c2492y0.h());
            }
            C2357p8 dataModel = new C2357p8(bJ, jSONObject, adConfig, mapA, B0(), this.j);
            C2220h c2220hM = m();
            if (!dataModel.f() || t() == null || c2220hM == null) {
                return (short) 20;
            }
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).a("S0", "creating native ad container");
            }
            Context context = t();
            Intrinsics.checkNotNull(context);
            byte bJ2 = J();
            String adImpressionId = c2220hM.s();
            Set setE = e(0);
            AdConfig adConfig2 = this.b;
            Intrinsics.checkNotNull(adConfig2);
            long jL = this.t.l();
            boolean zC = c(0);
            String creativeId = c2220hM.o();
            C2176e3 c2176e3 = new C2176e3(c2220hM, this.t.l());
            S6 s6L0 = l0();
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            Intrinsics.checkNotNullParameter(adImpressionId, "adImpressionId");
            Intrinsics.checkNotNullParameter(adConfig2, "adConfig");
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            if (dataModel.c().contains(ShareConstants.VIDEO_URL)) {
                s = 0;
                t7 = new C2114a9(context, bJ2, dataModel, adImpressionId, setE, adConfig2, jL, zC, creativeId, c2176e3, s6L0, interfaceC2513z53);
            } else {
                s = 0;
                t7 = new T7(context, bJ2, dataModel, adImpressionId, setE, adConfig2, jL, zC, creativeId, c2176e3, s6L0, interfaceC2513z53);
            }
            t7.w = new P0(this, weakReference);
            this.h = t7;
            t7.R = this.H;
            return s;
        } catch (IllegalStateException e) {
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z54).a("S0", "Error while setting video descriptor", e);
            }
            return (short) 83;
        } catch (JSONException e2) {
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e2);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
            return (short) 13;
        } catch (Exception e3) {
            InterfaceC2513z5 interfaceC2513z55 = this.j;
            if (interfaceC2513z55 != null) {
                ((A5) interfaceC2513z55).b("S0", rf.a(e3, H6.a("S0", "TAG", "Encountered unexpected error in loading ad markup into container: ")));
            }
            S5 s52 = S5.a;
            S5.d.a(AbstractC2465w5.a(e3, "event"));
            return (short) 88;
        }
    }

    public final void f(@NotNull F0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onLoadSuccess ", this));
        }
        AdMetaInfo adMetaInfoL = l();
        if (adMetaInfoL == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).b("S0", "load success - ad unit null");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2107);
            return;
        }
        b((byte) 1);
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z53).a("S0", "callback - onAdLoadSucceeded");
        }
        listener.c(adMetaInfoL);
    }

    @UiThread
    public final void b(@NotNull InMobiAdRequestStatus requestStatus, boolean z, short s) {
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).b("S0", "handleAdLoadFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.a == 1 && z) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("S0", X8.a("S0", "TAG", "load failed - ", s));
            }
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).d("S0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        F0 f0R = r();
        if (f0R != null) {
            f0R.a(this, requestStatus);
        } else {
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                ((A5) interfaceC2513z54).a();
            }
        }
        if (s != 0) {
            b(s);
        }
    }

    public static final void d(S0 s0) {
        int i;
        String str;
        InterfaceC2513z5 interfaceC2513z5 = s0.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "startAdFetchWorker ", s0));
        }
        U0 u0 = s0.I;
        u0.getClass();
        u0.d = SystemClock.elapsedRealtime();
        InterfaceC2513z5 interfaceC2513z52 = s0.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).a("S0", D0.a("S0", "TAG", "doAdLoadWork ", s0));
        }
        try {
            s0.d((byte) 1);
            InterfaceC2513z5 interfaceC2513z53 = s0.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).d("S0", "AdUnit " + s0 + " state - LOADING");
            }
            InterfaceC2513z5 interfaceC2513z54 = s0.j;
            if (interfaceC2513z54 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z54).c("S0", "printPublisherTestId " + s0);
            }
            C2426te.a.d();
            i = 0;
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z55 = s0.j;
            if (interfaceC2513z55 != null) {
                ((A5) interfaceC2513z55).b("S0", rf.a(e, H6.a("S0", "TAG", "Load failed with unexpected error: ")));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            s0.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2000);
        }
        if (s0.e((byte) 0)) {
            A a = s0.C;
            int iHashCode = s0.hashCode();
            L l = new L(s0, s0.j);
            a.getClass();
            A.a(iHashCode, l);
        } else {
            i = -2;
        }
        if (i == -2) {
            str = "Loading an ad resulted in an unexpected error";
        } else if (i == -1) {
            str = "Ad request skipped as monetization is disabled";
        } else if (i == 0) {
            str = "Fresh ad requested";
        } else if (i == 1) {
            str = "Returning pre-cached ad";
        } else if (i != 2) {
            str = "Unknown return value (" + i + ") from #doAdLoadWork()";
        } else {
            str = "Already Loading";
        }
        InterfaceC2513z5 interfaceC2513z56 = s0.j;
        if (interfaceC2513z56 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z56).c("S0", str);
        }
    }

    public final void a(@Nullable AdConfig adConfig) {
        this.b = adConfig;
    }

    public final void a(@Nullable Handler handler) {
        this.l = handler;
    }

    public final void a(@Nullable C2149ca c2149ca) {
        this.s = c2149ca;
    }

    public final void a(long j) {
        this.y = j;
    }

    public final void a(@NotNull TreeSet<Integer> treeSet) {
        Intrinsics.checkNotNullParameter(treeSet, "<set-?>");
        this.z = treeSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(@org.jetbrains.annotations.NotNull android.content.Context r13, @org.jetbrains.annotations.NotNull com.inmobi.media.Z r14, @org.jetbrains.annotations.Nullable com.inmobi.media.F0 r15) {
        /*
            Method dump skipped, instruction units count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S0.a(android.content.Context, com.inmobi.media.Z, com.inmobi.media.F0):void");
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void f(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "RenderView completed loading ad content, for index ");
            sbA.append(this.g.indexOf(renderView));
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).a("S0", sbA.toString());
        }
    }

    @UiThread
    public final void b(@NotNull C2492y0 adSet) {
        Intrinsics.checkNotNullParameter(adSet, "adSet");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "loadResponse ", this));
        }
        c(adSet);
    }

    public final void f() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "checkInteractiveAndSignal ", this));
        }
        if (this.m && this.p && this.q) {
            r0();
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void g(@NotNull final GestureDetectorOnGestureListenerC2185ec renderView) {
        Handler handler;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onRenderViewSignaledAdFailed ", this));
        }
        if (this.o || t() == null || (handler = this.l) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: i丨l.I丨1丨丨丨ii
            @Override // java.lang.Runnable
            public final void run() {
                S0.b(this.f16185ill, renderView);
            }
        });
    }

    @UiThread
    public void b(@Nullable F0 f0) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "handleAdScreenDisplayed ", this));
        }
    }

    public static final void b(S0 this$0, GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        this$0.a(renderView, (short) 2137);
    }

    public void b(@NotNull final GestureDetectorOnGestureListenerC2185ec renderView, final short s) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onRenderViewError ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        try {
            Handler handler = this.l;
            if (handler != null) {
                handler.post(new Runnable() { // from class: i丨l.丨LIL1li
                    @Override // java.lang.Runnable
                    public final void run() {
                        S0.a(this.f16489ill, renderView, s);
                    }
                });
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("S0", rf.a(e, H6.a("S0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
            }
        }
    }

    public final void g(int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "resetCurrentRenderingIndex ", this));
        }
        this.x = i;
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void b(@NotNull HashMap<Object, Object> rewards) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAdRewardActionCompleted ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).a("S0", "Ad reward action completed. Params:" + rewards);
        }
        F0 f0R = r();
        if (f0R != null) {
            f0R.b(rewards);
        }
    }

    @WorkerThread
    public void d(@NotNull String podAdContext) {
        Intrinsics.checkNotNullParameter(podAdContext, "podAdContext");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "setPodAdContext ", this));
        }
        if (this.A) {
            this.B = podAdContext;
        }
    }

    public final void b(short s) {
        long j;
        long jElapsedRealtime;
        Boolean boolO;
        String strP;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdLoadFailedEvent ", this));
        }
        HashMap map = new HashMap();
        if (s == 2138 || s == 2109) {
            j = this.I.d;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if (s == 2139) {
            j = this.I.g;
            ScheduledExecutorService scheduledExecutorService2 = Ie.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j = this.I.c;
            ScheduledExecutorService scheduledExecutorService3 = Ie.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        map.put("latency", Long.valueOf(jElapsedRealtime - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", E());
        C2220h c2220hU = u();
        if (c2220hU != null && (strP = c2220hU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        C2211g6 c2211g6 = this.E;
        if (c2211g6 != null) {
            map.put("retryCount", Integer.valueOf(c2211g6.b));
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c((Map) map);
        c("AdLoadFailed", map);
    }

    @VisibleForTesting
    public final void d(boolean z) {
        this.A = z;
    }

    public static final void c(S0 this$0, GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        this$0.m(renderView);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void c() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAdScreenDisplayFailed ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).b("S0", "Ad failed to display");
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: i丨l.iIli
                @Override // java.lang.Runnable
                public final void run() {
                    S0.e(this.f16309ill);
                }
            });
        }
    }

    public final void c(HashMap map) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "constructTelemetryPayload ", this));
        }
        map.put("adType", q());
        map.put("networkType", L3.q());
        map.put("plId", Long.valueOf(this.t.l()));
        String strM = this.t.m();
        if (strM != null) {
            map.put("plType", strM);
        }
    }

    public final void c(short s) {
        C2220h c2220hM;
        Boolean boolO;
        String strP;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdShowFailed ", this));
        }
        HashMap map = new HashMap();
        long j = this.I.e;
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", E());
        if (this.A) {
            c2220hM = b(this.x);
        } else {
            c2220hM = m();
        }
        if (c2220hM != null && (strP = c2220hM.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c((Map) map);
        c("AdShowFailed", map);
    }

    public final void b(@NotNull Map<String, Object> payload) {
        Boolean boolO;
        String strP;
        Intrinsics.checkNotNullParameter(payload, "payload");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitServerError ", this));
        }
        if (this.e == null) {
            return;
        }
        if (payload.get("reason") == null) {
            payload.put("reason", "");
        }
        C2220h c2220hU = u();
        if (c2220hU != null && (strP = c2220hU.p()) != null) {
            payload.put("creativeType", "\"" + strP + '\"');
        }
        C2211g6 c2211g6 = this.E;
        if (c2211g6 != null) {
            payload.put("retryCount", Integer.valueOf(c2211g6.b));
        }
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            payload.put("isRewarded", boolO);
        }
        c(payload);
        B0 b0 = this.e;
        Intrinsics.checkNotNull(b0);
        b0.a(payload);
    }

    public final void c(Map map) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "updateIdsInTelemetryPayload ", this));
        }
        C2220h c2220hM = m();
        if (c2220hM != null) {
            map.put("creativeId", "\"" + c2220hM.o() + '\"');
            map.put("impressionId", "\"" + c2220hM.s() + '\"');
        }
    }

    public final void b(long j) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdGetSignalsSucceeded ", this));
        }
        this.r = false;
        HashMap map = new HashMap();
        map.put("adType", q());
        map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
        map.put("networkType", L3.q());
        c("AdGetSignalsSucceeded", map);
    }

    @VisibleForTesting
    public final void c(@NotNull String eventType, @NotNull Map<String, Object> kv) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitTelemetryEvent ", this));
        }
        Pd pd = Pd.a;
        Pd.b(eventType, kv, Td.a);
    }

    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "setContext ", this));
        }
        this.c = new WeakReference(context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S0.b(java.lang.String, java.util.Map):void");
    }

    public void c(byte b) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).b("S0", D0.a("S0", "TAG", "onOOM ", this));
        }
        if (b == 0) {
            a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2110);
            return;
        }
        if (b == 2 || b == 1) {
            byte b2 = this.a;
            if (b2 == 0 || 1 == b2 || 2 == b2) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z52).a("S0", "onOOM INTERNAL_LOAD_TIME_OUT or PRE_LOAD_TIME_OUT");
                }
                this.G.removeCallbacksAndMessages(null);
                m0();
                b((short) 2112);
                F0 f0R = r();
                if (f0R != null) {
                    f0R.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
                    return;
                }
                return;
            }
            return;
        }
        if (b == 4) {
            F0 f0R2 = r();
            if (f0R2 != null) {
                f0R2.g();
                return;
            }
            return;
        }
        if (b == 3) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).a("S0", X8.a("S0", "TAG", "OOM Timeout scenario ignored for : ", b));
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            ((A5) interfaceC2513z54).a("S0", X8.a("S0", "TAG", "OOM Timeout scenario ignored for : ", b));
        }
    }

    public final void a(@NotNull InterfaceC2513z5 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.j = logger;
        B0 b0P = p();
        b0P.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        b0P.f = logger;
        N n = this.D;
        n.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        n.f = logger;
    }

    public final Q a(int i) {
        String strU;
        String strT;
        Boolean boolO;
        String strO;
        String strP;
        String strW;
        C2220h c2220hB = b(i);
        if (c2220hB == null || (strU = c2220hB.u()) == null) {
            strU = "html";
        }
        String str = strU;
        String strA = (Intrinsics.areEqual(this.t.b(), "banner") || Intrinsics.areEqual(this.t.b(), "audio")) ? this.t.a() : null;
        String strB = this.t.b();
        boolean zB = b(c2220hB);
        long jL = this.t.l();
        boolean zC = c(i);
        String strE = this.t.e();
        String strP2 = c2220hB != null ? c2220hB.p() : null;
        AdMetaInfo adMetaInfoL = l();
        String creativeID = adMetaInfoL != null ? adMetaInfoL.getCreativeID() : null;
        boolean zP = this.t.p();
        String str2 = creativeID;
        LinkedHashMap linkedHashMap = this.H;
        WatermarkData watermarkData = this.J;
        AdQualityControl adQualityControlE = c2220hB != null ? c2220hB.e() : null;
        byte bJ = J();
        HashMap map = this.i;
        Set set = map != null ? (Set) map.get(Integer.valueOf(i)) : null;
        C2220h c2220hB2 = b(i);
        String strS = c2220hB2 != null ? c2220hB2.s() : null;
        if (c2220hB == null || (strT = c2220hB.t()) == null) {
            strT = "DEFAULT";
        }
        LinkedHashMap linkedHashMap2 = O2.a;
        Set set2 = set;
        String str3 = strS;
        C2313mc c2313mc = new C2313mc(((TelemetryConfig) AbstractC2354p5.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", null)).getMaxTemplateEvents());
        Z z = this.t;
        String strE2 = E();
        String str4 = (c2220hB == null || (strW = c2220hB.w()) == null) ? "" : strW;
        C2211g6 c2211g6 = this.E;
        boolean zBooleanValue = false;
        int i2 = c2211g6 != null ? c2211g6.b : 0;
        C2220h c2220hU = u();
        String str5 = (c2220hU == null || (strP = c2220hU.p()) == null) ? "" : strP;
        C2220h c2220hU2 = u();
        String str6 = (c2220hU2 == null || (strO = c2220hU2.o()) == null) ? "" : strO;
        C2492y0 c2492y0 = this.u;
        if (c2492y0 != null && (boolO = c2492y0.o()) != null) {
            zBooleanValue = boolO.booleanValue();
        }
        return new Q(strB, zB, jL, zC, str2, strP2, str, strA, this, strE, linkedHashMap, Boolean.valueOf(zP), watermarkData, adQualityControlE, bJ, set2, str3, strT, new C2233hc(z, strE2, str4, i2, str5, str6, zBooleanValue, i, this.I.j, c2313mc, "default"), this.j, 2228224);
    }

    @UiThread
    public final void b(byte b) {
        C2219ge c2219ge;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "cancelTimer ", this));
        }
        if (b == 1 && (c2219ge = this.v) != null) {
            Intrinsics.checkNotNullExpressionValue(UserDataStore.GENDER, "TAG");
            Timer timer = (Timer) c2219ge.b.get((byte) 2);
            if (timer != null) {
                timer.cancel();
                c2219ge.b.remove((byte) 2);
            }
        }
        C2219ge c2219ge2 = this.v;
        if (c2219ge2 != null) {
            Intrinsics.checkNotNullExpressionValue(UserDataStore.GENDER, "TAG");
            Timer timer2 = (Timer) c2219ge2.b.get(Byte.valueOf(b));
            if (timer2 != null) {
                timer2.cancel();
                c2219ge2.b.remove(Byte.valueOf(b));
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void c(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        List<String> listC;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "fireImpressionTracker ", this));
        }
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        C2220h c2220hB = b(this.g.indexOf(renderView));
        if (((c2220hB != null ? c2220hB.p() : null) != null && Intrinsics.areEqual(c2220hB.p(), "video")) || c2220hB == null || (listC = c2220hB.c("impression")) == null) {
            return;
        }
        for (String str : listC) {
            Yd telemetryOnAdImpression = renderView.getTelemetryOnAdImpression();
            telemetryOnAdImpression.getClass();
            Intrinsics.checkNotNullParameter("adResponseTracker", "<set-?>");
            telemetryOnAdImpression.e = "adResponseTracker";
            C2478x2.a.b(str, true, (Z1) new M(this.D, telemetryOnAdImpression), this.j);
        }
    }

    public final void b(int i, boolean z) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "fireAdPodShowResult ", this));
        }
        ArrayList list = this.g;
        Intrinsics.checkNotNullParameter(list, "list");
        if (i < 0 || i >= list.size() || (gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.g.get(i)) == null) {
            return;
        }
        gestureDetectorOnGestureListenerC2185ec.b(z);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void b(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        List<String> listC;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "fireClickTracker ", this));
        }
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        C2220h c2220hB = b(this.g.indexOf(renderView));
        if (((c2220hB != null ? c2220hB.p() : null) != null && Intrinsics.areEqual(c2220hB.p(), "video")) || c2220hB == null || (listC = c2220hB.c("click")) == null) {
            return;
        }
        Iterator<String> it = listC.iterator();
        while (it.hasNext()) {
            C2478x2.a.a(it.next(), true, this.j);
        }
    }

    @VisibleForTesting
    @NotNull
    public final Pair<String, Short> a(boolean z, boolean z2, boolean z3) {
        Short sh;
        StringBuilder sb = new StringBuilder("Immersive not supported on");
        BitSet bitSet = new BitSet(3);
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.add(" config");
            bitSet.set(0);
        }
        if (!z2) {
            arrayList.add(" device");
            bitSet.set(1);
        }
        if (!z3) {
            arrayList.add(" ad");
            bitSet.set(2);
        }
        sb.append(CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNullParameter(bitSet, "bitSet");
        if (bitSet.get(0) && bitSet.get(1) && bitSet.get(2)) {
            sh = (short) 2202;
        } else if (bitSet.get(0) && bitSet.get(1)) {
            sh = (short) 2200;
        } else if (bitSet.get(0) && bitSet.get(2)) {
            sh = (short) 2199;
        } else if (bitSet.get(1) && bitSet.get(2)) {
            sh = (short) 2201;
        } else if (bitSet.get(0)) {
            sh = (short) 2196;
        } else if (bitSet.get(1)) {
            sh = (short) 2197;
        } else {
            sh = bitSet.get(2) ? (short) 2198 : null;
        }
        short sShortValue = sh != null ? sh.shortValue() : (short) -1;
        if (sShortValue == -1) {
            return new Pair<>("Invalid Reason", (short) -1);
        }
        return new Pair<>(sb.toString(), Short.valueOf(sShortValue));
    }

    public final void a(@NotNull F0 listener, short s) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onAdShowFailed ", this));
        }
        c(s);
        listener.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0340  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(@androidx.annotation.NonNull @org.jetbrains.annotations.NotNull com.inmobi.media.C2220h r29, int r30, boolean r31) {
        /*
            Method dump skipped, instruction units count: 855
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S0.a(com.inmobi.media.h, int, boolean):boolean");
    }

    public final HashMap a(JSONArray jSONArray) {
        JSONObject jSONObject;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "parseInMobiViewabilityParams ", this));
        }
        try {
            int length = jSONArray.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    jSONObject = null;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.has(PAGMConst.ADN_NAME_INMOBI)) {
                    jSONObject = jSONObject2.getJSONObject(PAGMConst.ADN_NAME_INMOBI);
                    break;
                }
                i++;
            }
            if (jSONObject != null) {
                HashMap map = new HashMap();
                String strOptString = jSONObject.optString("time");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                int iB = b(strOptString);
                if (iB != -1) {
                    map.put("time", Integer.valueOf(iB));
                }
                String strOptString2 = jSONObject.optString("view");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                int iB2 = b(strOptString2);
                if (iB2 != -1) {
                    map.put("view", Integer.valueOf(iB2));
                }
                String strOptString3 = jSONObject.optString("pixel");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                int iB3 = b(strOptString3);
                if (iB3 != -1) {
                    map.put("pixel", Integer.valueOf(iB3));
                }
                int iOptInt = jSONObject.optInt("type");
                if (iOptInt != -1) {
                    map.put("type", Integer.valueOf(iOptInt));
                    if (iOptInt == 2) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TypedValues.AttributesType.S_FRAME);
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 4) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(TypedValues.AttributesType.S_FRAME);
                            Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray2, "optJSONArray(...)");
                            map.put(TypedValues.AttributesType.S_FRAME, jSONArrayOptJSONArray2);
                            return map;
                        }
                        map.put(TypedValues.AttributesType.S_FRAME, new JSONArray("[0,0,0,0]"));
                    }
                }
                return map;
            }
        } catch (JSONException e) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).b("S0", E0.a(e, H6.a("S0", "TAG", "Exception while parsing MoatParams from response : ")));
            }
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
        return null;
    }

    @UiThread
    public void a(@NotNull Z placement, boolean z, short s) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onAssetAvailabilityChanged ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        if (s != 0) {
            b(s);
        }
        a(placement, z);
    }

    @WorkerThread
    public void a(int i, @NotNull GestureDetectorOnGestureListenerC2185ec renderView, @Nullable Context context) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "Show pod ad with index : " + i + " from creative: " + this.g.indexOf(renderView) + ' ' + this);
        }
        if (i >= 0) {
            this.x = i;
        } else {
            this.x++;
        }
    }

    @Override // com.inmobi.media.InterfaceC2105a0
    public void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, @Nullable Context context) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "closeCurrentPodAd ", this));
        }
    }

    public void a(Z placement, boolean z) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "handleAssetAvailabilityChanged ", this));
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).a("S0", "Asset availability changed (" + z + ") for placement ID (" + placement + ')');
        }
    }

    public void a(C2492y0 adSet) {
        LinkedList<C2220h> linkedListF;
        LinkedList<C2220h> linkedListF2;
        Intrinsics.checkNotNullParameter(adSet, "adSet");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "handleAdFetchSuccessful ", this));
        }
        if (this.a == 1) {
            this.u = adSet;
            int size = 0;
            this.A = adSet != null ? adSet.n() : false;
            C2492y0 c2492y0 = this.u;
            if (c2492y0 != null && (linkedListF2 = c2492y0.f()) != null) {
                size = linkedListF2.size();
            }
            this.g = new ArrayList(size);
            C2492y0 c2492y02 = this.u;
            if (c2492y02 != null && (linkedListF = c2492y02.f()) != null) {
                for (C2220h c2220h : linkedListF) {
                    this.g.add(null);
                }
            }
            C2220h c2220hP = adSet.p();
            if (c2220hP == null) {
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z52).b("S0", "top ad is null. failed.");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2119);
                return;
            }
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).a("S0", "starting executor. parsing ad response");
            }
            A a = this.C;
            int iHashCode = hashCode();
            C2438ua c2438ua = new C2438ua(this, c2220hP, adSet, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.j);
            a.getClass();
            A.a(iHashCode, c2438ua);
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "incorrect state - ");
            sbA.append((int) this.a);
            ((A5) interfaceC2513z54).b("S0", sbA.toString());
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2118);
    }

    @Override // com.inmobi.media.InterfaceC2105a0
    @WorkerThread
    public boolean a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 == null) {
            return false;
        }
        ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "hasNextAdInAdPod ", this));
        return false;
    }

    @UiThread
    public void a(boolean z, @NotNull InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onDidParseAfterFetch ", this));
        }
        if (z) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).a("S0", "Ad fetch successful");
            }
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).d("S0", "AdUnit " + this + " state - AVAILABLE");
            }
            d((byte) 2);
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z54).b("S0", "onComplete parse success");
        }
        b(status, true, (short) 0);
    }

    @Override // com.inmobi.media.InterfaceC2187ee
    @UiThread
    public void a(byte b) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onTimeOut ", this));
        }
        if (b == 0) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                StringBuilder sbA = H6.a("S0", "TAG", "AdRequestTimeOut by timer, Adstate=");
                sbA.append((int) this.a);
                ((A5) interfaceC2513z52).a("S0", sbA.toString());
            }
            if (this.a != 3) {
                a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2109);
                return;
            }
            return;
        }
        if (b != 2 && b != 1) {
            if (b == 4) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z53).a("S0", "Show RequestTimeOut by show timer");
                }
                F0 f0R = r();
                if (f0R != null) {
                    f0R.g();
                    return;
                }
                return;
            }
            if (b == 3) {
                InterfaceC2513z5 interfaceC2513z54 = this.j;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z54).a("S0", "Bitmap TimeOut not handled here");
                    return;
                }
                return;
            }
            InterfaceC2513z5 interfaceC2513z55 = this.j;
            if (interfaceC2513z55 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z55).a("S0", "Unknown TimeOut ignored");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z56 = this.j;
        if (interfaceC2513z56 != null) {
            StringBuilder sbA2 = H6.a("S0", "TAG", "Internal LoadTimeOut by timer, Adstate=");
            sbA2.append((int) this.a);
            ((A5) interfaceC2513z56).a("S0", sbA2.toString());
        }
        if (this.a != 3) {
            this.G.removeCallbacksAndMessages(null);
            InterfaceC2513z5 interfaceC2513z57 = this.j;
            if (interfaceC2513z57 != null) {
                StringBuilder sbA3 = H6.a("S0", "TAG", "adUnitEventListener=");
                sbA3.append(r());
                sbA3.append(", Adstate=");
                sbA3.append((int) this.a);
                ((A5) interfaceC2513z57).a("S0", sbA3.toString());
            }
            byte b2 = this.a;
            if (2 == b2) {
                m0();
                b(T9.a(false) == null ? (short) 2139 : (short) 2203);
                F0 f0R2 = r();
                if (f0R2 != null) {
                    f0R2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    return;
                }
                return;
            }
            if (1 == b2) {
                m0();
                b((short) 2138);
                F0 f0R3 = r();
                if (f0R3 != null) {
                    f0R3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
                }
            }
        }
    }

    @UiThread
    public final void a(@NotNull Z placement, @NotNull InMobiAdRequestStatus requestStatus, short s) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onAdFetchFailed ", this));
        }
        if (!this.o && t() != null && this.a != 3) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c("S0", D0.a("S0", "TAG", "handleMarkupFetchFailure ", this));
            }
            try {
                if (Intrinsics.areEqual(this.t, placement) && this.a == 1) {
                    InterfaceC2513z5 interfaceC2513z53 = this.j;
                    if (interfaceC2513z53 != null) {
                        Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                        ((A5) interfaceC2513z53).b("S0", "Failed to fetch ad for placement id: " + placement + ", reason - " + requestStatus.getMessage());
                    }
                    String str = "MarkupFetch failed reason is: " + requestStatus.getMessage();
                    InterfaceC2513z5 interfaceC2513z54 = this.j;
                    if (interfaceC2513z54 != null) {
                        Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                        ((A5) interfaceC2513z54).b("S0", str);
                    }
                    InterfaceC2513z5 interfaceC2513z55 = this.j;
                    if (interfaceC2513z55 != null) {
                        Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                        ((A5) interfaceC2513z55).d("S0", "AdUnit " + this + " state - FAILED");
                    }
                    d((byte) 3);
                    b((byte) 1);
                    if (s != 0) {
                        a(s);
                    }
                    F0 f0R = r();
                    if (f0R != null) {
                        f0R.a(requestStatus);
                        return;
                    }
                    InterfaceC2513z5 interfaceC2513z56 = this.j;
                    if (interfaceC2513z56 != null) {
                        ((A5) interfaceC2513z56).a();
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z57 = this.j;
                if (interfaceC2513z57 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z57).a("S0", "onAdFetchFailed with error: ", e);
                }
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
                return;
            }
        }
        InterfaceC2513z5 interfaceC2513z58 = this.j;
        if (interfaceC2513z58 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "callback ignored - isDestroyed - ");
            sbA.append(this.o);
            sbA.append(" context - ");
            sbA.append(t());
            sbA.append(" state- ");
            sbA.append((int) this.a);
            ((A5) interfaceC2513z58).b("S0", sbA.toString());
        }
    }

    @UiThread
    public final void a(boolean z, short s) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).b("S0", "handleAdShowFailure " + this + " errorCode - " + ((int) s));
        }
        if (z) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).d("S0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 4);
        }
        F0 f0R = r();
        if (f0R != null) {
            f0R.d();
        }
        if (s != 0) {
            c(s);
        }
    }

    @UiThread
    public final void a(@NotNull InMobiAdRequestStatus requestStatus, boolean z, short s) {
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).b("S0", "handleAdFetchFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.a == 3 && z) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).d("S0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        F0 f0R = r();
        if (f0R != null) {
            f0R.a(this, requestStatus);
        }
        if (s != 0) {
            a(s);
        }
    }

    public final void a(@Nullable Map<String, String> map) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).c("S0", "setPublisherSuppliedExtras " + this + " - " + map);
        }
        this.t.a(map);
    }

    public final void a(@NotNull final JSONObject responseJson) {
        Intrinsics.checkNotNullParameter(responseJson, "responseJson");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAuctionClosed ", this));
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.LLL1
            @Override // java.lang.Runnable
            public final void run() {
                S0.a(this.f16228ill, responseJson);
            }
        });
    }

    public static final void a(S0 this$0, JSONObject responseJson) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(responseJson, "$responseJson");
        A a = this$0.C;
        int iHashCode = this$0.hashCode();
        C2493y1 c2493y1 = new C2493y1(this$0, responseJson, this$0.j);
        a.getClass();
        A.a(iHashCode, c2493y1);
    }

    public final void a(final Function0 onSuccess, final Function1 onMaxRetryReached) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onMaxRetryReached, "onMaxRetryReached");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        Object c2324n7 = null;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "loadWithRetry ");
            C2211g6 c2211g6 = this.E;
            sbA.append(c2211g6 != null ? Integer.valueOf(c2211g6.b) : null);
            ((A5) interfaceC2513z5).c("S0", sbA.toString());
        }
        C2211g6 c2211g62 = this.E;
        if (c2211g62 != null) {
            EnumC2337o4 enumC2337o4A = T9.a(false);
            if (enumC2337o4A == null) {
                c2324n7 = C2422ta.a;
            } else {
                int i = c2211g62.b + 1;
                c2211g62.b = i;
                if (i >= c2211g62.a.b) {
                    c2324n7 = new C2324n7(enumC2337o4A);
                } else {
                    c2324n7 = C2471wb.a;
                }
            }
        }
        if (c2324n7 instanceof C2324n7) {
            onMaxRetryReached.invoke(((C2324n7) c2324n7).a);
            return;
        }
        if (c2324n7 instanceof C2422ta) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).c("S0", "load with retry success");
            }
            onSuccess.invoke();
            return;
        }
        if (!(c2324n7 instanceof C2471wb)) {
            if (c2324n7 == null) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z53).c("S0", "shouldProceedToLoad result null. starting as if we have internet.");
                }
                onSuccess.invoke();
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z54).c("S0", "load failed, retrying");
        }
        this.G.postDelayed(new Runnable() { // from class: i丨l.i丨L丨iiI
            @Override // java.lang.Runnable
            public final void run() {
                S0.a(this.f16376ill, onSuccess, onMaxRetryReached);
            }
        }, this.F != null ? r7.a : 1000L);
    }

    public static final void a(S0 this$0, Function0 onSuccess, Function1 onMaxRetryReached) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onSuccess, "$onSuccess");
        Intrinsics.checkNotNullParameter(onMaxRetryReached, "$onMaxRetryReached");
        InterfaceC2513z5 interfaceC2513z5 = this$0.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "Loading from retry Handler ");
            C2211g6 c2211g6 = this$0.E;
            sbA.append(c2211g6 != null ? Integer.valueOf(c2211g6.b) : null);
            ((A5) interfaceC2513z5).c("S0", sbA.toString());
        }
        this$0.a(onSuccess, onMaxRetryReached);
    }

    @UiThread
    public void a(@Nullable byte[] bArr) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "load response ", this));
        }
        U0 u0 = this.I;
        u0.getClass();
        u0.c = SystemClock.elapsedRealtime();
        U0 u02 = this.I;
        u02.getClass();
        u02.h = SystemClock.elapsedRealtime();
        if (Y()) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).a("S0", "isBlockingStateForLoadWithResponse - blocking");
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            if (this.s == null) {
                this.s = new C2149ca(this);
            }
            O0 o0 = new O0(this, bArr);
            if (p0()) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                    ((A5) interfaceC2513z53).a("S0", "skipping internet check on load(byte[])");
                }
                o0.invoke();
                return;
            }
            InterfaceC2513z5 interfaceC2513z54 = this.j;
            if (interfaceC2513z54 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z54).a("S0", "starting load with retry");
            }
            a(o0, new N0(this));
            return;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, (short) 2143);
        InterfaceC2513z5 interfaceC2513z55 = this.j;
        if (interfaceC2513z55 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z55).a("S0", "null response. failing");
        }
    }

    @UiThread
    public final void a(@NotNull InMobiAdRequestStatus requestStatus, short s) {
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).b("S0", "loadResponseFailed " + this + " errorCode - " + ((int) s));
        }
        b(requestStatus, true, s);
    }

    @VisibleForTesting
    public final boolean a(@Nullable F0 f0, long j) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "isBlockingStateForGetSignals ", this));
        }
        if (this.r) {
            AbstractC2228h7.a((byte) 2, "InMobi", "getSignals() call is already in progress. Please wait for its execution to get complete");
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).b("S0", "getSignals() call is already in progress. Please wait for its execution to get complete");
            }
            return true;
        }
        if (!f0()) {
            return false;
        }
        if (f0 != null) {
            f0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
        }
        a(2007, j);
        return true;
    }

    public final void a(@NotNull WeakReference<F0> listenerWeakReference, short s, @NotNull InMobiAdRequestStatus status) {
        Intrinsics.checkNotNullParameter(listenerWeakReference, "listenerWeakReference");
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "onLoadAdMarkupFailed ", this));
        }
        d((byte) 3);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).d("S0", "AdUnit " + this + " state - FAILED");
        }
        b((byte) 1);
        if (this.o) {
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).b("S0", "AdUnit destroyed while onLoadAdMarkupFailed");
                return;
            }
            return;
        }
        F0 f0 = listenerWeakReference.get();
        if (f0 != null) {
            if (Intrinsics.areEqual(com.safedk.android.analytics.brandsafety.m.w, q())) {
                a(f0, s);
                return;
            } else {
                b(s);
                f0.a(this, status);
                return;
            }
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z54).b("S0", "Listener was garbage collected.Unable to give callback");
        }
    }

    @UiThread
    public void a(@Nullable F0 f0) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "handleAdScreenDismissed ", this));
        }
    }

    public final void a(@NotNull WatermarkData watermarkData) {
        Intrinsics.checkNotNullParameter(watermarkData, "watermarkData");
        this.J = watermarkData;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecW = w();
        if (gestureDetectorOnGestureListenerC2185ecW != null) {
            gestureDetectorOnGestureListenerC2185ecW.setWatermark(watermarkData);
        }
    }

    public static /* synthetic */ void a(S0 s0, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroyContainer");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        s0.a(i, z);
    }

    @UiThread
    public final void a(int i, boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).a("S0", "Destroying container for index " + i + ' ' + this);
        }
        ArrayList list = this.g;
        Intrinsics.checkNotNullParameter(list, "list");
        if (i < 0 || i >= list.size()) {
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.g.get(i);
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            gestureDetectorOnGestureListenerC2185ec.E0.set(z);
            gestureDetectorOnGestureListenerC2185ec.stopLoading();
            gestureDetectorOnGestureListenerC2185ec.b();
        }
        this.g.set(i, null);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, @NotNull String trackerName, @NotNull Map<String, String> macros) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z5).a("S0", "fireLandingPageTracker " + trackerName + ' ' + this);
        }
        C2220h c2220hB = b(this.g.indexOf(renderView));
        if (c2220hB != null) {
            List<String> listC = c2220hB.c(trackerName);
            if (listC == null) {
                return;
            }
            for (String str : listC) {
                String strReplace$default = str;
                for (Map.Entry<String, String> entry : macros.entrySet()) {
                    strReplace$default = StringsKt.replace$default(strReplace$default, entry.getKey(), entry.getValue(), false, 4, (Object) null);
                }
                C2478x2.a.a(strReplace$default, true, this.j);
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).a("S0", "fireLandingPageTracker failed");
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        F0 f0R = r();
        if (f0R != null) {
            f0R.a(log);
        }
    }

    @VisibleForTesting
    public final void a(@NotNull GestureDetectorOnGestureListenerC2185ec renderView, int i) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        this.g.add(i, renderView);
        this.z.add(Integer.valueOf(i));
    }

    public void a(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, short s) {
        List<String> listC;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "Render view signaled ad failed, for index ");
            sbA.append(this.g.indexOf(gestureDetectorOnGestureListenerC2185ec));
            sbA.append(' ');
            sbA.append(this);
            ((A5) interfaceC2513z5).b("S0", sbA.toString());
        }
        if (gestureDetectorOnGestureListenerC2185ec == null || !Intrinsics.areEqual(gestureDetectorOnGestureListenerC2185ec.getMarkupType(), "htmlUrl")) {
            return;
        }
        int iIndexOf = this.g.indexOf(gestureDetectorOnGestureListenerC2185ec);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).b("S0", "fireLoadAdTokenUrlFailed : " + iIndexOf + ' ' + this);
        }
        C2220h c2220hB = b(iIndexOf);
        if (c2220hB == null || (listC = c2220hB.c(C2220h.LOAD_AD_TOKEN_URL_FAILURE)) == null) {
            return;
        }
        Iterator<String> it = listC.iterator();
        while (it.hasNext()) {
            C2478x2.a.a(it.next(), true, this.j);
        }
    }

    public static final void a(S0 this$0, GestureDetectorOnGestureListenerC2185ec renderView, short s) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        this$0.a(renderView, s);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull HashMap<Object, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onAdInteraction ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).a("S0", "Ad interaction. Params: " + params);
        }
        F0 f0R = r();
        if (f0R != null) {
            f0R.a(params);
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull final Yd telemetryOnAdImpression) {
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onImpressionFiredFromTemplate ", this));
        }
        telemetryOnAdImpression.getClass();
        Intrinsics.checkNotNullParameter("imraid_impressionFired", "<set-?>");
        telemetryOnAdImpression.e = "imraid_impressionFired";
        if (!this.o && t() != null) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z52).a("S0", "onImpressionFiredFromTemplate");
            }
            Handler handler = this.l;
            if (handler != null) {
                handler.post(new Runnable() { // from class: i丨l.ililL1L1
                    @Override // java.lang.Runnable
                    public final void run() {
                        S0.a(this.f16359ill, telemetryOnAdImpression);
                    }
                });
                return;
            }
            return;
        }
        telemetryOnAdImpression.b();
    }

    public static final void a(S0 this$0, Yd telemetryOnAdImpression) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "$telemetryOnAdImpression");
        this$0.D.a(telemetryOnAdImpression);
    }

    @Override // com.inmobi.media.AbstractC2217gc, com.inmobi.media.Fe
    public void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onUserLeaveApplication ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue("S0", "TAG");
            ((A5) interfaceC2513z52).a("S0", "User left application");
        }
        F0 f0R = r();
        if (f0R != null) {
            f0R.h();
        }
    }

    public final void a(short s) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdLoadDroppedAtSDK ", this));
        }
        HashMap map = new HashMap();
        map.put("errorCode", Short.valueOf(s));
        c(map);
        c("AdLoadDroppedAtSDK", map);
    }

    public final void a(int i, long j) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "submitAdGetSignalsFailed ", this));
        }
        this.r = false;
        HashMap map = new HashMap();
        map.put("adType", q());
        map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
        map.put("networkType", L3.q());
        map.put("errorCode", Integer.valueOf(i));
        c("AdGetSignalsFailed", map);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public void a(@NotNull String eventType, @NotNull Map<String, Object> kv) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onRenderViewRequestedAction ", this));
        }
        c(eventType, kv);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x040a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0268 A[Catch: Exception -> 0x00c8, TRY_LEAVE, TryCatch #3 {Exception -> 0x00c8, blocks: (B:32:0x00b9, B:34:0x00bd, B:37:0x00cb, B:41:0x011b, B:43:0x0146, B:44:0x0151, B:46:0x0157, B:48:0x0167, B:50:0x016b, B:52:0x018f, B:54:0x0195, B:56:0x01ae, B:55:0x01a2, B:58:0x01bb, B:62:0x01cc, B:65:0x01d6, B:67:0x01fb, B:69:0x0230, B:75:0x0241, B:77:0x0268, B:66:0x01e9, B:40:0x010f), top: B:152:0x00b9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(@org.jetbrains.annotations.NotNull com.inmobi.media.C2220h r39) {
        /*
            Method dump skipped, instruction units count: 1089
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.S0.a(com.inmobi.media.h):void");
    }

    public final C2164d8 a(C2357p8 c2357p8) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "isSkippableVideo ", this));
        }
        Iterator it = c2357p8.c().iterator();
        while (it.hasNext()) {
            C2164d8 c2164d8 = (C2164d8) c2357p8.n((String) it.next()).get(0);
            if (2 == c2164d8.k) {
                return c2164d8;
            }
        }
        return null;
    }

    public final void a(boolean z, @Nullable GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        Set<C2379qe> setE;
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2;
        C2215ga c2215gaA;
        AdConfig.ViewabilityConfig viewability;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("S0", D0.a("S0", "TAG", "omidSessionForHtmlMarkup ", this));
        }
        AdConfig adConfig = this.b;
        AdConfig.OmidConfig omidConfig = (adConfig == null || (viewability = adConfig.getViewability()) == null) ? null : viewability.getOmidConfig();
        if (omidConfig == null || omidConfig.isOmidEnabled()) {
            AbstractC2327na.a.getClass();
            if (Omid.isActive() && (setE = e(this.g.indexOf(gestureDetectorOnGestureListenerC2185ec))) != null) {
                for (C2379qe c2379qe : setE) {
                    if (3 == c2379qe.a) {
                        try {
                            String str = (String) c2379qe.a("creativeType", String.class);
                            String str2 = (String) c2379qe.a("customReferenceData", String.class);
                            Boolean bool = (Boolean) c2379qe.a("isolateVerificationScripts", Boolean.class);
                            Byte b = (Byte) c2379qe.a("impressionType", Byte.class);
                            if (str == null || bool == null || b == null) {
                                gestureDetectorOnGestureListenerC2185ec2 = gestureDetectorOnGestureListenerC2185ec;
                                c2215gaA = null;
                            } else {
                                boolean zBooleanValue = bool.booleanValue();
                                String strE = this.t.e();
                                byte bByteValue = b.byteValue();
                                gestureDetectorOnGestureListenerC2185ec2 = gestureDetectorOnGestureListenerC2185ec;
                                try {
                                    c2215gaA = AbstractC2263ja.a(str, gestureDetectorOnGestureListenerC2185ec2, zBooleanValue, strE, bByteValue, str2);
                                } catch (Exception e) {
                                    e = e;
                                    Exception exc = e;
                                    InterfaceC2513z5 interfaceC2513z52 = this.j;
                                    if (interfaceC2513z52 != null) {
                                        ((A5) interfaceC2513z52).b("S0", rf.a(exc, H6.a("S0", "TAG", "Setting up impression tracking for IAB encountered an unexpected error: ")));
                                    }
                                    S5 s5 = S5.a;
                                    S5.d.a(AbstractC2465w5.a(exc, "event"));
                                }
                            }
                            if (c2215gaA != null) {
                                c2379qe.b.put("omidAdSession", c2215gaA);
                                c2379qe.b.put("deferred", Boolean.valueOf(z));
                                InterfaceC2513z5 interfaceC2513z53 = this.j;
                                if (interfaceC2513z53 != null) {
                                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                                    ((A5) interfaceC2513z53).a("S0", "OMID ad session created and WebView container registered with OMID");
                                }
                            } else {
                                InterfaceC2513z5 interfaceC2513z54 = this.j;
                                if (interfaceC2513z54 != null) {
                                    Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                                    ((A5) interfaceC2513z54).a("S0", "Ignoring IAB meta data for this ad markup");
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            gestureDetectorOnGestureListenerC2185ec2 = gestureDetectorOnGestureListenerC2185ec;
                        }
                        gestureDetectorOnGestureListenerC2185ec = gestureDetectorOnGestureListenerC2185ec2;
                    }
                }
            }
        }
    }

    public static final void a(S0 s0, C2220h c2220h, String str) {
        InterfaceC2513z5 interfaceC2513z5 = s0.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "updateAdForBlob ", s0));
        }
        c2220h.e(str);
        InterfaceC2513z5 interfaceC2513z52 = s0.j;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).c("S0", D0.a("S0", "TAG", "updateAd ", s0));
        }
        C2492y0 c2492y0 = s0.u;
        if (c2492y0 != null) {
            c2492y0.a(c2220h);
        }
    }

    public void a(@NotNull String blob, @Nullable String str) {
        Intrinsics.checkNotNullParameter(blob, "blob");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "saveBlob ", this));
        }
        A a = this.C;
        int iHashCode = hashCode();
        Q0 q0 = new Q0(this, str, blob);
        a.getClass();
        A.a(iHashCode, q0);
    }

    public void a(@NotNull String jsCallbackNamespace, @NotNull String callback, @NotNull InterfaceC2141c2 receiver, @Nullable String str) {
        Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "getBlob ", this));
        }
        A a = this.C;
        int iHashCode = hashCode();
        I0 i0 = new I0(this, str, receiver, jsCallbackNamespace, callback);
        a.getClass();
        A.a(iHashCode, i0);
    }

    @Override // com.inmobi.media.Te
    @UiThread
    public void a(@NotNull C2220h primaryAd, boolean z, short s) {
        C2492y0 c2492y0;
        Intrinsics.checkNotNullParameter(primaryAd, "ad");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("S0", D0.a("S0", "TAG", "onVastProcessCompleted ", this));
        }
        C2220h c2220hM = m();
        if (c2220hM == null || W()) {
            c2220hM = null;
        }
        if (c2220hM == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            StringBuilder sbA = H6.a("S0", "TAG", "Vast processing completed for ad with impressionId : ");
            sbA.append(c2220hM.s());
            ((A5) interfaceC2513z52).c("S0", sbA.toString());
        }
        String strU = c2220hM.u();
        int iHashCode = strU.hashCode();
        if (iHashCode != -1084172778) {
            if (iHashCode != 3213227) {
                if (iHashCode == 1236050372 && strU.equals("htmlUrl")) {
                    return;
                }
            } else if (strU.equals("html")) {
                return;
            }
        } else if (strU.equals("inmobiJson")) {
            if (this.a == 2 && (c2492y0 = this.u) != null) {
                c2492y0.a(primaryAd);
                B0 b0P = p();
                String clientReqId = c2492y0.k();
                b0P.getClass();
                Intrinsics.checkNotNullParameter(primaryAd, "primaryAd");
                Intrinsics.checkNotNullParameter(clientReqId, "clientReqId");
                Set<C2487xb> setY = primaryAd.y();
                if (setY.isEmpty()) {
                    b0P.a.a(b0P.c, true, (short) 0);
                    return;
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C2268k c2268k = new C2268k(string, setY, b0P.g, null, 16);
                String strF = primaryAd.f();
                if (strF != null) {
                    C2413t1.a(c2268k, strF);
                    return;
                }
                return;
            }
            InterfaceC2513z5 interfaceC2513z53 = this.j;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("S0", "TAG");
                ((A5) interfaceC2513z53).b("S0", "Found inconsistent state after vast processing");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            StringBuilder sbA2 = H6.a("S0", "TAG", "Can not handle fallback for");
            sbA2.append(c2220hM.u());
            ((A5) interfaceC2513z54).b("S0", sbA2.toString());
        }
        throw new IllegalStateException("Can not handle fallback for markup type: " + c2220hM.u());
    }
}
