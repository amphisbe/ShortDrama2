package com.inmobi.media;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.Ll1;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.share.internal.ShareConstants;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.T7;
import com.smartdigimkt.m6.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class T7 implements InterfaceC2475x, Application.ActivityLifecycleCallbacks {
    public boolean A;
    public int B;
    public T7 C;
    public boolean D;
    public C2164d8 E;
    public String F;
    public Intent G;
    public GestureDetectorOnGestureListenerC2185ec H;
    public GestureDetectorOnGestureListenerC2185ec I;
    public T7 J;
    public byte K;
    public S7 L;
    public final A M;
    public final P7 N;
    public final L7 O;
    public final Q7 P;
    public final K7 Q;
    public LinkedHashMap R;
    public final String S;
    public final O7 T;
    public final byte a;
    public final C2357p8 b;
    public final String c;
    public final Set d;
    public final long e;
    public final boolean f;
    public final String g;
    public final C2176e3 h;
    public final S6 i;
    public final InterfaceC2513z5 j;
    public final Lazy k;
    public final R7 l;
    public final String m;
    public final HashSet n;
    public final ArrayList o;
    public We p;
    public D8 q;
    public boolean r;
    public final AdConfig s;
    public boolean t;
    public boolean u;
    public T7 v;
    public P0 w;
    public WeakReference x;
    public int y;
    public WeakReference z;

    public final C2164d8 a(C2357p8 c2357p8, C2164d8 asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        if (c2357p8 == null) {
            return null;
        }
        String str = asset.h;
        if (str.length() == 0) {
            asset.k = (byte) 0;
            return asset;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        if (strArr.length == 1) {
            asset.k = a(strArr[0]);
            return asset;
        }
        C2164d8 c2164d8M = c2357p8.m(strArr[0]);
        if (c2164d8M == null) {
            return a(c2357p8.g, asset);
        }
        if (Intrinsics.areEqual(c2164d8M, asset)) {
            return null;
        }
        c2164d8M.k = a(strArr[1]);
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String str2 = this.m;
            StringBuilder sbA = H6.a(str2, "TAG", "Referenced asset (");
            sbA.append(c2164d8M.b);
            sbA.append(')');
            ((A5) interfaceC2513z5).a(str2, sbA.toString());
        }
        return c2164d8M;
    }

    public final C2164d8 b(C2357p8 c2357p8, C2164d8 c2164d8) {
        InterfaceC2513z5 interfaceC2513z5;
        if (c2357p8 == null) {
            return null;
        }
        String str = c2164d8.p;
        String str2 = c2164d8.q;
        C2164d8 c2164d8A = a(c2164d8, c2357p8, str);
        if (c2164d8A == null) {
            c2164d8A = a(c2164d8, c2357p8, str2);
        }
        if (c2164d8A != null && (interfaceC2513z5 = this.j) != null) {
            String str3 = this.m;
            StringBuilder sbA = H6.a(str3, "TAG", "Referenced asset (");
            sbA.append(c2164d8A.b);
            sbA.append(')');
            ((A5) interfaceC2513z5).a(str3, sbA.toString());
        }
        return c2164d8A;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final boolean c() {
        return this.t;
    }

    public final Context d() {
        Activity activityF = f();
        return activityF != null ? activityF : (Context) this.x.get();
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final void e() {
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public View getVideoContainerView() {
        return null;
    }

    public final Context j() {
        return (1 == this.a || k()) ? f() : (Context) this.x.get();
    }

    public boolean n() {
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public T7(Context context, byte b, C2357p8 mNativeDataModel, String impressionId, Set set, AdConfig adConfig, long j, boolean z, String creativeId, C2176e3 c2176e3, S6 s6, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mNativeDataModel, "mNativeDataModel");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.a = b;
        this.b = mNativeDataModel;
        this.c = impressionId;
        this.d = set;
        this.e = j;
        this.f = z;
        this.g = creativeId;
        this.h = c2176e3;
        this.i = s6;
        this.j = interfaceC2513z5;
        this.k = LazyKt.lazy(N7.a);
        this.l = new R7(this);
        this.m = T7.class.getSimpleName();
        this.n = new HashSet();
        this.o = new ArrayList();
        this.s = adConfig;
        this.v = this;
        this.x = new WeakReference(null);
        this.y = -1;
        this.N = new P7(this);
        this.O = new L7(this);
        this.P = new Q7(this);
        this.Q = new K7(this);
        this.x = new WeakReference(context);
        Uc.a(context, this);
        C2229h8 c2229h8 = mNativeDataModel.e;
        if (c2229h8 != null) {
            c2229h8.y = System.currentTimeMillis();
        }
        this.K = (byte) -1;
        this.M = A.a;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.ll1l
            @Override // java.lang.Runnable
            public final void run() {
                T7.a(this.f16437ill);
            }
        });
        this.S = "native";
        this.T = new O7(this);
    }

    public static final void d(T7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.A = true;
        this$0.b((C2164d8) null);
    }

    public void c(C2164d8 asset) {
        T8 t8A;
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(asset, "asset");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "triggerAssetAction");
        }
        byte b = asset.k;
        if (b == 0 || b == 5) {
            return;
        }
        if (b == 2) {
            this.A = true;
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.H;
            if (gestureDetectorOnGestureListenerC2185ec != null) {
                InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
                if (interfaceC2513z52 != null) {
                    String TAG2 = GestureDetectorOnGestureListenerC2185ec.a1;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).a(TAG2, "skipToInterActive");
                }
                gestureDetectorOnGestureListenerC2185ec.c("window.imraid.broadcastEvent('skip');");
            }
            T8 t8A2 = a(g());
            if (t8A2 != null) {
                t8A2.b();
            }
            b(asset);
            C2176e3 c2176e3 = this.h;
            if (c2176e3 == null || c2176e3.g.get()) {
                return;
            }
            c2176e3.d.h = 1;
            Intrinsics.checkNotNull(c2176e3.c);
            return;
        }
        if (b == 3) {
            try {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.H;
                if (gestureDetectorOnGestureListenerC2185ec2 != null) {
                    InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec2.i;
                    if (interfaceC2513z53 != null) {
                        String TAG3 = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                        ((A5) interfaceC2513z53).a(TAG3, "replayToInterActive");
                    }
                    gestureDetectorOnGestureListenerC2185ec2.c("window.imraid.broadcastEvent('replay');");
                }
                View viewG = g();
                if (viewG != null) {
                    ViewParent parent = viewG.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(viewG);
                    }
                }
                T7 t7 = this.v;
                T7 t72 = Ll1.IL1Iii(t7) ? t7 : null;
                if (t72 != null && (t8A = a(t72.g())) != null && (valueAnimator = t8A.n) != null && valueAnimator.isRunning()) {
                    valueAnimator.setCurrentPlayTime(t8A.f * ((long) 1000));
                    t8A.l = 360 * 1.0f;
                    t8A.invalidate();
                }
                if (!Intrinsics.areEqual(ShareConstants.VIDEO_URL, asset.c)) {
                    InterfaceC2513z5 interfaceC2513z54 = this.j;
                    if (interfaceC2513z54 != null) {
                        String TAG4 = this.m;
                        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                        ((A5) interfaceC2513z54).b(TAG4, "Action 3 not valid for asset of type: " + asset.c);
                        return;
                    }
                    return;
                }
                if (t7 instanceof C2114a9) {
                    View videoContainerView = ((C2114a9) t7).getVideoContainerView();
                    C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                    if (c2310m9 != null) {
                        C2294l9 videoView = c2310m9.getVideoView();
                        Object tag = videoView.getTag();
                        C2148c9 c2148c9 = tag instanceof C2148c9 ? (C2148c9) tag : null;
                        if (c2148c9 != null) {
                            if (c2148c9.c()) {
                                videoView.k();
                            } else {
                                videoView.c();
                            }
                        } else if (1 == this.a) {
                            videoView.k();
                        } else {
                            videoView.c();
                        }
                        if (c2148c9 != null) {
                            a(c2148c9);
                        }
                        videoView.start();
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z55 = this.j;
                if (interfaceC2513z55 != null) {
                    String str = this.m;
                    ((A5) interfaceC2513z55).b(str, rf.a(e, H6.a(str, "TAG", "Encountered unexpected error in handling replay action on video: ")));
                }
                AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in replaying video");
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
                return;
            }
        }
        if (b == 1) {
            try {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec3 = this.H;
                if (gestureDetectorOnGestureListenerC2185ec3 != null) {
                    InterfaceC2513z5 interfaceC2513z56 = gestureDetectorOnGestureListenerC2185ec3.i;
                    if (interfaceC2513z56 != null) {
                        String TAG5 = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                        ((A5) interfaceC2513z56).a(TAG5, "closeToInterActive");
                    }
                    gestureDetectorOnGestureListenerC2185ec3.c("window.imraid.broadcastEvent('close');");
                }
                a();
                return;
            } catch (Exception e2) {
                InterfaceC2513z5 interfaceC2513z57 = this.j;
                if (interfaceC2513z57 != null) {
                    String str2 = this.m;
                    ((A5) interfaceC2513z57).b(str2, rf.a(e2, H6.a(str2, "TAG", "Encountered unexpected error in handling exit action on video: ")));
                }
                AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
                S5 s52 = S5.a;
                S5.d.a(AbstractC2465w5.a(e2, "event"));
                return;
            }
        }
        if (b != 4) {
            this.A = true;
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec4 = this.H;
            if (gestureDetectorOnGestureListenerC2185ec4 != null) {
                InterfaceC2513z5 interfaceC2513z58 = gestureDetectorOnGestureListenerC2185ec4.i;
                if (interfaceC2513z58 != null) {
                    String TAG6 = GestureDetectorOnGestureListenerC2185ec.a1;
                    Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
                    ((A5) interfaceC2513z58).a(TAG6, "skipToInterActive");
                }
                gestureDetectorOnGestureListenerC2185ec4.c("window.imraid.broadcastEvent('skip');");
            }
            T8 t8A3 = a(g());
            if (t8A3 != null) {
                t8A3.b();
            }
            b(asset);
            return;
        }
        try {
            if (this.a == 0) {
                InterfaceC2513z5 interfaceC2513z59 = this.j;
                if (interfaceC2513z59 != null) {
                    String TAG7 = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG7, "TAG");
                    ((A5) interfaceC2513z59).c(TAG7, "launchFullscreen");
                }
                T7 t7C = c(this);
                if (t7C == null) {
                    return;
                }
                P0 p0 = t7C.w;
                if (p0 != null) {
                    p0.e();
                }
                A a = this.M;
                int iHashCode = hashCode();
                M7 m7 = new M7(this, t7C);
                a.getClass();
                A.a(iHashCode, m7);
            }
        } catch (Exception e3) {
            InterfaceC2513z5 interfaceC2513z510 = this.j;
            if (interfaceC2513z510 != null) {
                String str3 = this.m;
                ((A5) interfaceC2513z510).b(str3, rf.a(e3, H6.a(str3, "TAG", "Encountered unexpected error in handling fullscreen action ")));
            }
            AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in launching fullscreen ad");
            S5 s53 = S5.a;
            S5.d.a(AbstractC2465w5.a(e3, "event"));
        }
    }

    public final Activity f() {
        WeakReference weakReference = this.z;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final View g() {
        We we = this.p;
        if (we != null) {
            return we.b();
        }
        return null;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final AdConfig getAdConfig() {
        return this.s;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final String getAdType() {
        return this.S;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public String getCreativeId() {
        return this.g;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final Object getDataModel() {
        return this.b;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public InterfaceC2459w getFullScreenEventsListener() {
        return this.N;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public String getImpressionId() {
        return this.c;
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final String getMarkupType() {
        return "inmobiJson";
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final byte getPlacementType() {
        return this.a;
    }

    public final D8 h() {
        We we = this.p;
        C2484x8 c2484x8C = we != null ? we.c() : null;
        C2484x8 c2484x8 = Ll1.IL1Iii(c2484x8C) ? c2484x8C : null;
        if (c2484x8 != null) {
            this.q = c2484x8.e;
        }
        return this.q;
    }

    public ef i() {
        return this.T;
    }

    public boolean k() {
        return this.a == 0 && f() != null;
    }

    public void l() {
        We we;
        C2123b1 c2123b1;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onPause");
        }
        this.u = true;
        T8 t8A = a(g());
        if (t8A != null) {
            t8A.b();
        }
        D8 d8H = h();
        if (d8H != null && (c2123b1 = d8H.l) != null) {
            c2123b1.a();
        }
        Context contextD = d();
        if (contextD == null || (we = this.p) == null) {
            return;
        }
        we.a(contextD, (byte) 1);
    }

    public final void m() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "reportFirstPageRendered");
        }
        C2229h8 c2229h8B = this.b.b(0);
        if (this.n.contains(0) || c2229h8B == null || this.t) {
            return;
        }
        this.n.add(0);
        c2229h8B.y = System.currentTimeMillis();
        if (!this.r) {
            this.o.add(c2229h8B);
            return;
        }
        HashMap mapA = a(c2229h8B);
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            String TAG2 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "Page-view impression record request");
        }
        c2229h8B.a("page_view", mapA, (L7) null, this.j);
    }

    public final void o() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.丨Lill丨IL
            @Override // java.lang.Runnable
            public final void run() {
                T7.d(this.f16499ill);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "onActivityDestroyed");
        }
        We we = this.p;
        if (we != null) {
            we.a(activity, (byte) 2);
        }
        C2176e3 c2176e3 = this.h;
        if (c2176e3 != null) {
            c2176e3.b();
        }
        Context context = (Context) this.x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        We we;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(d(), activity)) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String TAG = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "onResume");
            }
            this.u = false;
            T8 t8A = a(g());
            if (t8A != null) {
                t8A.c();
            }
            p();
            Context contextD = d();
            if (contextD == null || (we = this.p) == null) {
                return;
            }
            we.a(contextD, (byte) 0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(d(), activity)) {
            l();
        }
    }

    public final void q() {
        P0 p0;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "unlockRewards");
        }
        if (n()) {
            this.A = true;
            HashMap rewards = this.b.h;
            if (rewards == null || (p0 = this.w) == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(rewards, "rewards");
            InterfaceC2513z5 interfaceC2513z52 = p0.a.j;
            if (interfaceC2513z52 != null) {
                String strE = S0.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                ((A5) interfaceC2513z52).a(strE, "onAdRewardsUnlocked");
            }
            if (p0.a.Z()) {
                return;
            }
            F0 f0 = (F0) p0.b.get();
            if (f0 != null) {
                f0.b(new HashMap(rewards));
                return;
            }
            InterfaceC2513z5 interfaceC2513z53 = p0.a.j;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).b("InMobi", "Listener was garbage collected.Unable to give callback");
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final void setFullScreenActivityContext(Activity activity) {
        this.z = new WeakReference(activity);
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public Xe getViewableAd() {
        C2215ga c2215ga;
        We c2295la;
        Context contextJ = j();
        if (this.p == null && contextJ != null) {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String TAG = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "fireLoadedAndServedBeacons");
            }
            C2229h8 c2229h8 = this.b.e;
            if (c2229h8 != null) {
                HashMap mapA = a(c2229h8);
                a((byte) 1, mapA);
                a((byte) 2, mapA);
            }
            this.p = new M5(contextJ, this, new C2137bf(this, this.H, this.j), this.j);
            Set<C2379qe> set = this.d;
            if (set != null) {
                for (C2379qe c2379qe : set) {
                    try {
                        if (c2379qe.a == 3) {
                            InterfaceC2513z5 interfaceC2513z52 = this.j;
                            if (interfaceC2513z52 != null) {
                                String TAG2 = this.m;
                                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                                ((A5) interfaceC2513z52).a(TAG2, "OMID tracker");
                            }
                            Object obj = c2379qe.b.get("omidAdSession");
                            if (obj instanceof C2215ga) {
                                c2215ga = (C2215ga) obj;
                            } else {
                                c2215ga = null;
                            }
                            We we = this.p;
                            if (c2215ga != null && we != null) {
                                if (this.K == 0) {
                                    c2295la = new C2279ka(this, we, c2215ga, this.j);
                                } else {
                                    c2295la = new C2295la(this, we, c2215ga, this.j);
                                }
                                this.p = c2295la;
                            } else {
                                InterfaceC2513z5 interfaceC2513z53 = this.j;
                                if (interfaceC2513z53 != null) {
                                    String TAG3 = this.m;
                                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                                    ((A5) interfaceC2513z53).b(TAG3, "Did not find a OMID ad session; the OMID decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e) {
                        InterfaceC2513z5 interfaceC2513z54 = this.j;
                        if (interfaceC2513z54 != null) {
                            String str = this.m;
                            ((A5) interfaceC2513z54).b(str, rf.a(e, H6.a(str, "TAG", "Exception occurred while creating the Display viewable ad : ")));
                        }
                        S5 s5 = S5.a;
                        S5.d.a(AbstractC2465w5.a(e, "event"));
                    }
                }
            }
        }
        return this.p;
    }

    public final void p() {
        C2123b1 c2123b1;
        D8 d8H = h();
        if (d8H != null && (c2123b1 = d8H.l) != null && !c2123b1.c) {
            c2123b1.c = true;
            c2123b1.a(c2123b1.b);
        }
    }

    public void b(View view) {
        P0 p0;
        if (this.r || this.t) {
            return;
        }
        this.r = true;
        C2176e3 c2176e3 = this.h;
        if (c2176e3 != null) {
            c2176e3.a();
        }
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "A viewable impression is reported on ad view.");
        }
        C2229h8 c2229h8 = this.b.e;
        if (c2229h8 != null) {
            c2229h8.a("Impression", a(c2229h8), this.O, this.j);
        }
        m();
        for (C2164d8 c2164d8 : this.o) {
            HashMap mapA = a(c2164d8);
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "Page-view impression record request");
            }
            c2164d8.a("page_view", mapA, (L7) null, this.j);
        }
        this.o.clear();
        We we = this.p;
        if (we != null) {
            we.a((byte) 0);
        }
        T7 t7C = c(this);
        if (t7C == null || (p0 = t7C.w) == null) {
            return;
        }
        p0.f();
    }

    public final void a(Context context) {
        this.x = new WeakReference(context);
        Uc.a(context, this);
    }

    public static final void a(T7 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        A a = this$0.M;
        int iHashCode = this$0.hashCode();
        Q7 q7 = this$0.P;
        a.getClass();
        A.a(iHashCode, q7);
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public final void a(byte b, Map map) {
        C2229h8 c2229h8;
        if (this.t || b == 0 || b == 3) {
            return;
        }
        if (b == 1) {
            C2229h8 c2229h82 = this.b.e;
            if (c2229h82 != null) {
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    String TAG = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "reportAdLoad");
                }
                c2229h82.a(a.r.v, (HashMap) map, (L7) null, this.j);
                return;
            }
            return;
        }
        if (b != 2 || (c2229h8 = this.b.e) == null) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            String TAG2 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).a(TAG2, "reportAdServed");
        }
        c2229h8.a("client_fill", (HashMap) map, (L7) null, this.j);
    }

    public static final void b(T7 it) {
        Intrinsics.checkNotNullParameter(it, "$it");
        A a = it.M;
        int iHashCode = it.hashCode();
        Q7 q7 = it.P;
        a.getClass();
        A.a(iHashCode, q7);
    }

    public final void a(View view, C2164d8 asset) {
        String strA;
        P0 p0;
        Intrinsics.checkNotNullParameter(asset, "asset");
        if (this.t) {
            return;
        }
        m();
        C2164d8 c2164d8B = b(this.b, asset);
        if (c2164d8B != null) {
            HashMap mapA = a(c2164d8B);
            a(c2164d8B, mapA);
            if (!Intrinsics.areEqual(c2164d8B, asset)) {
                a(asset, mapA);
            }
        } else {
            InterfaceC2513z5 interfaceC2513z5 = this.j;
            if (interfaceC2513z5 != null) {
                String TAG = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).b(TAG, "Couldn't find an asset reference for this asset click URL");
            }
            a(asset, a(asset));
        }
        T7 t7C = c(this);
        if (t7C == null) {
            return;
        }
        String str = asset.p;
        if (str != null) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            strA = I7.a(length, 1, str, i);
        } else {
            strA = null;
        }
        if (B2.a(strA) && (p0 = t7C.w) != null) {
            p0.a();
        }
        C2164d8 c2164d8A = a(this.b, asset);
        if (c2164d8A != null) {
            if (view != null && Intrinsics.areEqual(ShareConstants.VIDEO_URL, c2164d8A.c) && 5 == c2164d8A.k) {
                view.setVisibility(4);
                asset.v = 4;
            }
            c(c2164d8A);
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.j;
        if (interfaceC2513z52 != null) {
            String TAG2 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z52).b(TAG2, "Couldn't find an asset reference for this asset action! Ignoring the asset action ...");
        }
    }

    public final void b(C2164d8 c2164d8) {
        Xe viewableAd;
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "showEndCard");
        }
        T7 t7 = this.J;
        if (t7 != null && g() != null) {
            try {
                View viewG = g();
                ViewGroup viewGroup = viewG instanceof ViewGroup ? (ViewGroup) viewG : null;
                View viewA = (viewGroup == null || (viewableAd = t7.getViewableAd()) == null) ? null : viewableAd.a(null, viewGroup, false);
                if (viewA != null) {
                    if (viewGroup != null) {
                        viewGroup.addView(viewA);
                    }
                    viewA.setClickable(true);
                    t7.p();
                    if (c2164d8 instanceof C2148c9) {
                        Ve veD = ((C2148c9) c2164d8).d();
                        Le le = veD != null ? ((Ue) veD).j : null;
                        if (le == null) {
                            return;
                        }
                        le.g = true;
                        return;
                    }
                    return;
                }
                InterfaceC2513z5 interfaceC2513z52 = this.j;
                if (interfaceC2513z52 != null) {
                    String TAG2 = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).b(TAG2, "Could not inflate the end card. Closing the ad");
                }
                a();
                return;
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    String TAG3 = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z53).a(TAG3, "Failed to show end card Exception", e);
                }
                a();
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
                return;
            }
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            String TAG4 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            ((A5) interfaceC2513z54).b(TAG4, "End card container is null; end card will not be shown");
        }
        AbstractC2228h7.a((byte) 2, "InMobi", "Failed to show end card");
        a();
    }

    @Override // com.inmobi.media.InterfaceC2475x
    public void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "destroyContainer");
        }
        if (this.t) {
            return;
        }
        this.t = true;
        C2176e3 c2176e3 = this.h;
        if (c2176e3 != null) {
            c2176e3.b();
        }
        this.y = -1;
        T7 t7 = this.C;
        if (t7 != null) {
            t7.a();
        }
        this.w = null;
        D8 d8H = h();
        if (d8H != null) {
            C2123b1 c2123b1 = d8H.l;
            Iterator it = c2123b1.b.iterator();
            while (it.hasNext()) {
                ((C2106a1) it.next()).a.cancel();
            }
            c2123b1.b.clear();
            d8H.n = true;
            d8H.i.clear();
            d8H.p = null;
            L8 l8 = d8H.j;
            if (l8 != null) {
                l8.destroy();
            }
            d8H.j = null;
        }
        this.q = null;
        this.o.clear();
        We we = this.p;
        if (we != null) {
            we.e();
        }
        We we2 = this.p;
        if (we2 != null) {
            we2.a();
        }
        Context context = (Context) this.x.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
        this.x.clear();
        WeakReference weakReference = this.z;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.H = null;
        T7 t72 = this.J;
        if (t72 != null) {
            t72.b();
        }
        this.J = null;
        A a = this.M;
        int iHashCode = hashCode();
        a.getClass();
        SparseArray sparseArray = A.b;
        sparseArray.remove(iHashCode);
        Intrinsics.checkNotNullExpressionValue(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "TAG");
        sparseArray.size();
    }

    public final C2164d8 a(C2164d8 c2164d8, C2357p8 c2357p8, String str) {
        if (AbstractC2510z2.a((Context) this.x.get(), str) || str == null || str.length() == 0) {
            return c2164d8;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        C2164d8 c2164d8M = c2357p8.m(strArr[0]);
        if (c2164d8M == null) {
            return b(c2357p8.g, c2164d8);
        }
        if (Intrinsics.areEqual(c2164d8M, c2164d8)) {
            return null;
        }
        if (strArr.length <= 2) {
            c2164d8M.l = (byte) 1;
            return c2164d8M;
        }
        c2164d8M.l = AbstractC2309m8.a(strArr[2]);
        return c2164d8M;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte a(java.lang.String r7) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r7 = r7.toLowerCase(r0)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            int r0 = r7.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
            r4 = r3
        L19:
            if (r3 > r0) goto L3e
            if (r4 != 0) goto L1f
            r5 = r3
            goto L20
        L1f:
            r5 = r0
        L20:
            char r5 = r7.charAt(r5)
            r6 = 32
            int r5 = kotlin.jvm.internal.Intrinsics.compare(r5, r6)
            if (r5 > 0) goto L2e
            r5 = r1
            goto L2f
        L2e:
            r5 = r2
        L2f:
            if (r4 != 0) goto L38
            if (r5 != 0) goto L35
            r4 = r1
            goto L19
        L35:
            int r3 = r3 + 1
            goto L19
        L38:
            if (r5 != 0) goto L3b
            goto L3e
        L3b:
            int r0 = r0 + (-1)
            goto L19
        L3e:
            java.lang.String r7 = com.inmobi.media.I7.a(r0, r1, r7, r3)
            int r0 = r7.hashCode()
            switch(r0) {
                case -934641255: goto L84;
                case -934524953: goto L7b;
                case 0: goto L75;
                case 3127582: goto L6b;
                case 3443508: goto L60;
                case 3532159: goto L55;
                case 110066619: goto L4a;
                default: goto L49;
            }
        L49:
            goto L8c
        L4a:
            java.lang.String r0 = "fullscreen"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L53
            goto L8c
        L53:
            r7 = 4
            return r7
        L55:
            java.lang.String r0 = "skip"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L5e
            goto L8c
        L5e:
            r7 = 2
            return r7
        L60:
            java.lang.String r0 = "play"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L69
            goto L8c
        L69:
            r7 = 5
            return r7
        L6b:
            java.lang.String r0 = "exit"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L74
            goto L8c
        L74:
            return r1
        L75:
            java.lang.String r0 = ""
            r7.equals(r0)
            goto L8c
        L7b:
            java.lang.String r0 = "replay"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8d
            goto L8c
        L84:
            java.lang.String r0 = "reload"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L8d
        L8c:
            return r2
        L8d:
            r7 = 3
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.T7.a(java.lang.String):byte");
    }

    public final void a(C2164d8 asset, boolean z) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2357p8 c2357p8 = this.b;
        if (!c2357p8.q || this.t) {
            return;
        }
        C2164d8 c2164d8B = b(c2357p8, asset);
        if (c2164d8B != null) {
            HashMap mapA = a(c2164d8B);
            String str = asset.g;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2164d8B.g = str;
            String strA = null;
            R6 r6 = ((TelemetryConfig.LandingPageConfig) this.k.getValue()).getNativeEnabled() ? new R6(this.i, J6.a(c2164d8B.p), 0, 12) : null;
            J6.a(F6.d, r6, (Integer) null, 12);
            if (Intrinsics.areEqual(ShareConstants.VIDEO_URL, c2164d8B.c) || c2164d8B.f) {
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    String TAG = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "Asset interaction requested");
                }
                String str2 = c2164d8B.g;
                We we = this.p;
                if (we != null) {
                    we.a((byte) 4);
                }
                if (Intrinsics.areEqual("NO_ACTION", str2)) {
                    J6.a(F6.e, r6, (Integer) 10, 8);
                    return;
                }
                String str3 = c2164d8B.p;
                if (2 == c2164d8B.l) {
                    Intrinsics.checkNotNull(c2164d8B, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                    Ve veD = ((C2148c9) c2164d8B).d();
                    Le le = veD != null ? ((Ue) veD).j : null;
                    String str4 = le != null ? le.c : null;
                    if (str4 != null) {
                        int length = str4.length() - 1;
                        int i = 0;
                        boolean z2 = false;
                        while (i <= length) {
                            boolean z3 = Intrinsics.compare((int) str4.charAt(!z2 ? i : length), 32) <= 0;
                            if (z2) {
                                if (!z3) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z3) {
                                i++;
                            } else {
                                z2 = true;
                            }
                        }
                        strA = I7.a(length, 1, str4, i);
                    }
                    if (B2.a(strA)) {
                        str3 = str4;
                    }
                }
                if (!AbstractC2510z2.a(d(), str3)) {
                    InterfaceC2513z5 interfaceC2513z52 = this.j;
                    if (interfaceC2513z52 != null) {
                        String TAG2 = this.m;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        ((A5) interfaceC2513z52).b(TAG2, "Invalid url:" + str3 + " will use fallback");
                    }
                    str3 = c2164d8B.q;
                    if (!AbstractC2510z2.a(d(), str3)) {
                        InterfaceC2513z5 interfaceC2513z53 = this.j;
                        if (interfaceC2513z53 != null) {
                            String str5 = this.m;
                            ((A5) interfaceC2513z53).b(str5, I6.a(str5, "TAG", "Invalid fallback url:", str3));
                        }
                        J6.a(F6.e, r6, (Integer) 3, 8);
                        return;
                    }
                }
                boolean z4 = T9.a;
                Intrinsics.checkNotNull(str3);
                String strA2 = T9.a(str3, mapA);
                C2176e3 c2176e3 = this.h;
                if (c2176e3 != null && !c2176e3.g.get()) {
                    c2176e3.d.g = 1;
                    Intrinsics.checkNotNull(c2176e3.c);
                }
                if (this.D && !z) {
                    T7 t7C = c(this);
                    if (t7C == null) {
                        return;
                    }
                    P0 p0 = t7C.w;
                    if (p0 != null) {
                        if (Intrinsics.areEqual("INAPP", str2) && AbstractC2510z2.a(strA2)) {
                            p0.e();
                        } else {
                            p0.g();
                        }
                    }
                    this.E = c2164d8B;
                    this.F = strA2;
                    return;
                }
                a(c2164d8B, str2, strA2, r6);
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.j;
        if (interfaceC2513z54 != null) {
            String TAG3 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            ((A5) interfaceC2513z54).b(TAG3, "Couldn't find an asset reference for this asset click URL");
        }
    }

    public static T7 c(T7 t7) {
        if (t7 == null) {
            return null;
        }
        if (t7.f() != null || Intrinsics.areEqual(t7, t7.v)) {
            return t7;
        }
        T7 t72 = t7.v;
        return c(Ll1.IL1Iii(t72) ? t72 : null);
    }

    public final void a(C2164d8 c2164d8, HashMap map) {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "Click impression record requested");
        }
        if (2 == c2164d8.l) {
            C2148c9 c2148c9 = c2164d8 instanceof C2148c9 ? (C2148c9) c2164d8 : null;
            Ve veD = c2148c9 != null ? c2148c9.d() : null;
            Le le = veD != null ? ((Ue) veD).j : null;
            if ((le != null ? le.c : null) != null && c2164d8.p != null) {
                if (le.f.isEmpty()) {
                    return;
                }
                Iterator it = le.a("click").iterator();
                while (it.hasNext()) {
                    C2164d8.a((U8) it.next(), map, (L7) null, this.j);
                }
                return;
            }
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "reportAdClick");
            }
            c2164d8.a("click", map, (L7) null, this.j);
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.j;
        if (interfaceC2513z53 != null) {
            String TAG3 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            ((A5) interfaceC2513z53).a(TAG3, "reportAdClick");
        }
        c2164d8.a("click", map, (L7) null, this.j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0034, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.HashMap a(com.inmobi.media.C2164d8 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 4
            r0.<init>(r1)
            boolean r1 = r8.t
            if (r1 == 0) goto L10
            return r0
        L10:
            java.lang.String r1 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            boolean r1 = r9 instanceof com.inmobi.media.C2229h8
            r2 = 1
            java.lang.String r3 = "card_scrollable"
            if (r1 == 0) goto L28
            r1 = r9
            com.inmobi.media.h8 r1 = (com.inmobi.media.C2229h8) r1
            java.lang.String r4 = r1.b
            boolean r4 = kotlin.text.StringsKt.equals(r3, r4, r2)
            if (r4 == 0) goto L28
            goto L49
        L28:
            com.inmobi.media.h8 r9 = r9.r
            boolean r1 = androidx.activity.Ll1.IL1Iii(r9)
            r4 = 0
            if (r1 == 0) goto L33
            r1 = r9
            goto L34
        L33:
            r1 = r4
        L34:
            if (r1 == 0) goto L48
            java.lang.String r9 = r1.b
            boolean r9 = kotlin.text.StringsKt.equals(r3, r9, r2)
            if (r9 == 0) goto L3f
            goto L49
        L3f:
            com.inmobi.media.h8 r1 = r1.r
            boolean r9 = androidx.activity.Ll1.IL1Iii(r1)
            if (r9 == 0) goto L33
            goto L34
        L48:
            r1 = r4
        L49:
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 0
            if (r1 == 0) goto L58
            long r6 = r1.y
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 == 0) goto L58
            r2 = r6
        L58:
            com.inmobi.media.p8 r9 = r8.b
            com.inmobi.media.h8 r9 = r9.e
            if (r9 == 0) goto L60
            long r4 = r9.y
        L60:
            java.lang.String r9 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "$LTS"
            r0.put(r1, r9)
            java.lang.String r9 = java.lang.String.valueOf(r2)
            java.lang.String r1 = "$STS"
            r0.put(r1, r9)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.String r9 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "$TS"
            r0.put(r1, r9)
            com.inmobi.media.p8 r9 = r8.b
            java.util.Map r9 = r9.t
            if (r9 != 0) goto L8a
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
        L8a:
            r0.putAll(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.T7.a(com.inmobi.media.d8):java.util.HashMap");
    }

    public static T8 a(View view) {
        View viewFindViewWithTag = view != null ? view.findViewWithTag("timerView") : null;
        if (viewFindViewWithTag instanceof T8) {
            return (T8) viewFindViewWithTag;
        }
        return null;
    }

    public final void a(C2148c9 c2148c9) {
        Ve veD = c2148c9.d();
        Le le = veD != null ? ((Ue) veD).j : null;
        if (le == null || !le.g) {
            return;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).a(TAG, "Invoking close end card trackers.");
        }
        Iterator it = le.a("closeEndCard").iterator();
        while (it.hasNext()) {
            C2164d8.a((U8) it.next(), a((C2164d8) c2148c9), (L7) null, this.j);
        }
        le.g = false;
    }

    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "dismissCurrentViewContainer");
        }
        if (this.t) {
            return;
        }
        try {
            T7 container = c(this);
            if (container == null) {
                return;
            }
            container.q();
            SparseArray sparseArray = InMobiAdActivity.k;
            Intrinsics.checkNotNullParameter(container, "container");
            InMobiAdActivity.k.remove(container.hashCode());
            if (container instanceof C2114a9) {
                View videoContainerView = container.getVideoContainerView();
                C2310m9 c2310m9 = videoContainerView instanceof C2310m9 ? (C2310m9) videoContainerView : null;
                if (c2310m9 != null) {
                    C2294l9 videoView = c2310m9.getVideoView();
                    Object tag = videoView.getTag();
                    if (tag instanceof C2148c9) {
                        HashMap map = ((C2148c9) tag).t;
                        map.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                        map.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                        C2164d8 c2164d8 = ((C2148c9) tag).w;
                        if (c2164d8 instanceof C2148c9) {
                            ((C2148c9) c2164d8).a((C2148c9) tag);
                        }
                        a((C2148c9) tag);
                    }
                }
            }
            WeakReference weakReference = container.z;
            Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).e = true;
                ((InMobiAdActivity) activity).finish();
                int i = this.y;
                if (i != -1) {
                    ((InMobiAdActivity) activity).overridePendingTransition(0, i);
                }
            }
            final T7 t7 = this.v;
            if (!Ll1.IL1Iii(t7)) {
                t7 = null;
            }
            if (t7 != null) {
                t7.C = null;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.丨lilI
                    @Override // java.lang.Runnable
                    public final void run() {
                        T7.b(this.f16518ill);
                    }
                });
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String str = this.m;
                ((A5) interfaceC2513z52).b(str, rf.a(e, H6.a(str, "TAG", "Encountered unexpected error in handling exit action on video: ")));
            }
            AbstractC2228h7.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public final void a(C2164d8 asset, String interactionMode, String url, R6 r6) {
        Unit unit;
        P0 p0;
        Unit unit2;
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(interactionMode, "interactionMode");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.j;
        if (interfaceC2513z5 != null) {
            String TAG = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "openUrl");
        }
        if (Intrinsics.areEqual("EMBEDDED", interactionMode)) {
            if (r6 != null) {
                r6.g = "IN_CUSTOM";
            }
            Integer numA = a(url, asset, r6);
            if (numA != null) {
                J6.a(F6.g, r6, Integer.valueOf(numA.intValue()), 8);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                J6.a(F6.f, r6, (Integer) null, 12);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("INAPP", interactionMode)) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).c(TAG2, "openUrlInCCT");
            }
            Context context = (Context) this.x.get();
            if (context == null) {
                return;
            }
            if (f() == null && (p0 = this.w) != null) {
                p0.e();
            }
            String strA = AbstractC2479x3.a(context);
            try {
                boolean cctEnabled = this.s.getCctEnabled();
                if (strA != null && cctEnabled) {
                    new C2271k2(url, null, context, this.Q, this.l, r6, "NATIVE").a();
                    return;
                }
                InterfaceC2513z5 interfaceC2513z53 = this.j;
                if (interfaceC2513z53 != null) {
                    String TAG3 = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z53).a(TAG3, "ChromeCustomTab fallback to Embedded");
                }
                if (r6 != null) {
                    r6.g = "IN_CUSTOM";
                }
                Integer numA2 = a(url, asset, r6);
                if (numA2 != null) {
                    J6.a(F6.g, r6, Integer.valueOf(numA2.intValue()), 8);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    J6.a(F6.f, r6, (Integer) null, 12);
                    return;
                }
                return;
            } catch (Exception e) {
                try {
                    AbstractC2510z2.a(context, url, this.l, "NATIVE");
                    if (r6 != null) {
                        r6.g = "EX_NATIVE";
                    }
                    J6.a(F6.f, r6, (Integer) null, 12);
                } catch (Exception e2) {
                    InterfaceC2513z5 interfaceC2513z54 = this.j;
                    if (interfaceC2513z54 != null) {
                        String TAG4 = this.m;
                        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                        ((A5) interfaceC2513z54).a(TAG4, "Exception occurred while opening External ", e2);
                    }
                    J6.a(F6.g, r6, (Integer) 9, 8);
                }
                InterfaceC2513z5 interfaceC2513z55 = this.j;
                if (interfaceC2513z55 != null) {
                    String TAG5 = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                    ((A5) interfaceC2513z55).a(TAG5, "Fallback to External while opening cct", e);
                    return;
                }
                return;
            }
        }
        String str = asset.q;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(asset, "asset");
        InterfaceC2513z5 interfaceC2513z56 = this.j;
        if (interfaceC2513z56 != null) {
            String TAG6 = this.m;
            Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
            ((A5) interfaceC2513z56).c(TAG6, "openUrlUsingExternalBrowser");
        }
        if (this.x.get() == null) {
            return;
        }
        if (r6 != null) {
            r6.g = "EX_NATIVE";
        }
        String strA2 = AbstractC2510z2.a((Context) this.x.get(), this.l, url, str);
        if (strA2 != null) {
            T7 t7C = c(this);
            if (t7C == null) {
                return;
            }
            P0 p02 = t7C.w;
            if (!this.D && p02 != null) {
                p02.g();
            }
            if (Intrinsics.areEqual(strA2, str)) {
                asset.a("TRACKER_EVENT_TYPE_FALLBACK_URL", a(asset), (L7) null, this.j);
            }
            J6.a(F6.f, r6, (Integer) null, 12);
            return;
        }
        J6.a(F6.g, r6, (Integer) 6, 8);
    }

    public final Integer a(String url, C2164d8 asset, R6 r6) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(asset, "asset");
        try {
            Context context = (Context) this.x.get();
            if (context == null) {
                return 7;
            }
            if (AbstractC2510z2.a(url)) {
                InterfaceC2513z5 interfaceC2513z5 = this.j;
                if (interfaceC2513z5 != null) {
                    String TAG = this.m;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).c(TAG, "openUrlUsingEmbeddedBrowser");
                }
                InMobiAdActivity.l = null;
                S7 s7 = this.L;
                if (s7 == null) {
                    s7 = new S7(this);
                    this.L = s7;
                }
                InMobiAdActivity.m = s7;
                Intent intent = new Intent(context, (Class<?>) InMobiAdActivity.class);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
                intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", url);
                intent.putExtra(com.smartdigimkt.f3.b.v, this.e);
                intent.putExtra("creativeId", getCreativeId());
                intent.putExtra("impressionId", getImpressionId());
                intent.putExtra("allowAutoRedirection", this.f);
                if (r6 != null) {
                    intent.putExtra("lpTelemetryControlInfo", r6);
                }
                if (asset.i) {
                    intent.putExtra("supportLockScreen", true);
                }
                Uc.a.a(context, intent);
                return null;
            }
            return 10;
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z52 = this.j;
            if (interfaceC2513z52 != null) {
                String TAG2 = this.m;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z52).a(TAG2, "Error while opening Embedded Browser", e);
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            return 9;
        }
    }
}
