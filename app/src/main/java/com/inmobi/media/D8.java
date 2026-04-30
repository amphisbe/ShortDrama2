package com.inmobi.media;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.activity.Ll1;
import com.facebook.share.internal.ShareConstants;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.D8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class D8 {
    public final AdConfig a;
    public final T7 b;
    public final C2357p8 c;
    public final C2468w8 d;
    public final C2452v8 e;
    public final InterfaceC2513z5 f;
    public final String g;
    public final Handler h;
    public final WeakReference i;
    public L8 j;
    public int k;
    public final C2123b1 l;
    public final D9 m;
    public boolean n;
    public GestureDetectorOnGestureListenerC2185ec o;
    public C2484x8 p;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.ViewGroup a(android.view.ViewGroup r4, com.inmobi.media.C2229h8 r5) {
        /*
            r3 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.ref.WeakReference r0 = r3.i
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L23
            com.inmobi.media.D9 r1 = r3.m
            com.inmobi.commons.core.configs.AdConfig r2 = r3.a
            android.view.View r0 = r1.a(r0, r5, r2)
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L23
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 != 0) goto L27
            return r0
        L27:
            java.util.HashMap r1 = com.inmobi.media.D9.c
            android.view.ViewGroup$LayoutParams r4 = com.inmobi.media.C2326n9.a(r5, r4)
            r0.setLayoutParams(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.D8.a(android.view.ViewGroup, com.inmobi.media.h8):android.view.ViewGroup");
    }

    public final void b(View view, final C2164d8 c2164d8) {
        if (c2164d8.f) {
            view.setOnClickListener(new View.OnClickListener() { // from class: i丨l.丨IiIi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    D8.a(this.f16479ill, c2164d8, view2);
                }
            });
        }
    }

    public D8(Context context, AdConfig adConfig, T7 nativeAdContainer, C2357p8 dataModel, C2468w8 viewEventListener, C2452v8 clickEventListener, C2484x8 timerFinishListener, InterfaceC2513z5 interfaceC2513z5) {
        D9 d9;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        Intrinsics.checkNotNullParameter(nativeAdContainer, "nativeAdContainer");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        Intrinsics.checkNotNullParameter(viewEventListener, "viewEventListener");
        Intrinsics.checkNotNullParameter(clickEventListener, "clickEventListener");
        Intrinsics.checkNotNullParameter(timerFinishListener, "timerFinishListener");
        this.a = adConfig;
        this.b = nativeAdContainer;
        this.c = dataModel;
        this.d = viewEventListener;
        this.e = clickEventListener;
        this.f = interfaceC2513z5;
        this.g = D8.class.getSimpleName();
        this.h = new Handler(Looper.getMainLooper());
        this.i = new WeakReference(context);
        this.l = new C2123b1();
        HashMap map = D9.c;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference weakReference = D9.d;
        D9 d92 = weakReference != null ? (D9) weakReference.get() : null;
        if (d92 == null) {
            synchronized (D9.class) {
                try {
                    WeakReference weakReference2 = D9.d;
                    if (weakReference2 == null || (d9 = (D9) weakReference2.get()) == null) {
                        d9 = new D9(context);
                        D9.d = new WeakReference(d9);
                    }
                    Intrinsics.checkNotNull(d9);
                } catch (Throwable th) {
                    throw th;
                }
            }
            d92 = d9;
        }
        this.m = d92;
        this.p = timerFinishListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, com.inmobi.media.K8] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44, types: [int] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    public final ViewGroup b(ViewGroup viewGroup, C2229h8 c2229h8) {
        View viewA;
        Object obj;
        RelativeLayout.LayoutParams layoutParams;
        double dA;
        double dA2;
        ?? r5;
        char c;
        D8 inflater = this;
        ViewGroup viewGroup2 = viewGroup;
        C2229h8 c2229h82 = c2229h8;
        ?? r9 = 1;
        b((View) viewGroup, (C2164d8) c2229h8);
        boolean z = false;
        int i = 0;
        while (i < c2229h82.B) {
            try {
                int i2 = i + 1;
                C2164d8 c2164d8 = (C2164d8) c2229h82.A.get(i);
                Intrinsics.checkNotNull(c2164d8);
                nativeRecyclerViewAdapter = null;
                L8 nativeRecyclerViewAdapter = null;
                if (Intrinsics.areEqual("CONTAINER", c2164d8.c)) {
                    if (StringsKt.equals(c2164d8.b, "card_scrollable", r9)) {
                        Context context = (Context) inflater.i.get();
                        View viewA2 = context != null ? inflater.m.a(context, c2164d8, inflater.a) : null;
                        if (viewA2 instanceof K8) {
                            ?? r4 = (K8) viewA2;
                            byte type = r4.getType();
                            C2357p8 dataModel = inflater.c;
                            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
                            Intrinsics.checkNotNullParameter(inflater, "inflater");
                            if (type == 0) {
                                nativeRecyclerViewAdapter = new C2373q8(dataModel, inflater);
                            } else if (type == r9) {
                                try {
                                    nativeRecyclerViewAdapter = new NativeRecyclerViewAdapter(dataModel, inflater);
                                } catch (NoClassDefFoundError e) {
                                    AbstractC2228h7.a((byte) r9, "InMobi", "Error rendering ad! RecyclerView not found. Please check if the recyclerview support library was included");
                                    S5 s5 = S5.a;
                                    C2191f2 event = new C2191f2(e);
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    S5.d.a(event);
                                }
                            }
                            inflater.j = nativeRecyclerViewAdapter;
                            if (nativeRecyclerViewAdapter != null) {
                                Intrinsics.checkNotNull(c2164d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeContainerAsset");
                                L8 l8 = nativeRecyclerViewAdapter;
                                C2229h8 c2229h83 = (C2229h8) c2164d8;
                                int i3 = inflater.k;
                                if (i3 == 0) {
                                    c = 3;
                                } else if (i3 == inflater.c.d() - r9) {
                                    c = 5;
                                } else {
                                    r5 = r9;
                                    r4.a(c2229h83, l8, i3, r5, inflater);
                                    HashMap map = D9.c;
                                    r4.setLayoutParams(C2326n9.a(c2164d8, viewGroup2));
                                    inflater.a(viewA2, c2164d8);
                                    viewGroup2.addView(viewA2);
                                }
                                r5 = c;
                                r4.a(c2229h83, l8, i3, r5, inflater);
                                HashMap map2 = D9.c;
                                r4.setLayoutParams(C2326n9.a(c2164d8, viewGroup2));
                                inflater.a(viewA2, c2164d8);
                                viewGroup2.addView(viewA2);
                            }
                        }
                    } else {
                        Context context2 = (Context) inflater.i.get();
                        View viewA3 = context2 != null ? inflater.m.a(context2, c2164d8, inflater.a) : null;
                        if (viewA3 instanceof ViewGroup) {
                            Intrinsics.checkNotNull(c2164d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeContainerAsset");
                            ViewGroup viewGroupB = inflater.b((ViewGroup) viewA3, (C2229h8) c2164d8);
                            HashMap map3 = D9.c;
                            viewGroupB.setLayoutParams(C2326n9.a(c2164d8, viewGroup2));
                            inflater.a(viewGroupB, c2164d8);
                            viewGroup2.addView(viewGroupB);
                        }
                    }
                } else {
                    if (Intrinsics.areEqual("WEBVIEW", c2164d8.c)) {
                        Intrinsics.checkNotNull(c2164d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeWebViewAsset");
                        F9 f9 = (F9) c2164d8;
                        if (f9.z && (viewA = inflater.o) != null) {
                            ViewParent parent = viewA.getParent();
                            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(viewA);
                            }
                            inflater.o = null;
                        } else {
                            if (Intrinsics.areEqual("UNKNOWN", f9.y)) {
                            }
                            viewA = null;
                        }
                    } else {
                        if (Intrinsics.areEqual(ShareConstants.IMAGE_URL, c2164d8.c) && c2164d8.e == null) {
                        }
                        viewA = null;
                    }
                    if (viewA == null) {
                        Context context3 = (Context) inflater.i.get();
                        viewA = context3 != null ? inflater.m.a(context3, c2164d8, inflater.a) : null;
                    }
                    if (viewA != null) {
                        final WeakReference weakReference = new WeakReference(viewA);
                        if (c2164d8.n == -1) {
                            obj = "WEBVIEW";
                            if (c2164d8.o != -1) {
                                inflater.h.postDelayed(new Runnable() { // from class: i丨l.丨IlL1ll1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        D8.a(weakReference);
                                    }
                                }, c2164d8.o * 1000);
                            }
                        } else {
                            viewA.setVisibility(4);
                            obj = "WEBVIEW";
                            inflater.h.postDelayed(new Runnable() { // from class: i丨l.LLi丨l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    D8.b(weakReference);
                                }
                            }, c2164d8.n * 1000);
                        }
                        HashMap map4 = D9.c;
                        viewA.setLayoutParams(C2326n9.a(c2164d8, viewGroup2));
                        inflater.a(viewA, c2164d8);
                        viewGroup2.addView(viewA);
                        if (Intrinsics.areEqual(ShareConstants.VIDEO_URL, c2164d8.c)) {
                            Intrinsics.checkNotNull(c2164d8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                            C2148c9 c2148c9 = (C2148c9) c2164d8;
                            C2294l9 videoView = ((C2310m9) viewA).getVideoView();
                            C2229h8 c2229h84 = c2148c9.r;
                            if (!Ll1.IL1Iii(c2229h84)) {
                                c2229h84 = null;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (c2229h84 != null) {
                                long j = c2229h84.y;
                                if (0 == j) {
                                    j = jCurrentTimeMillis;
                                }
                                c2229h84.y = j;
                            }
                            videoView.setClickable(z);
                            videoView.setId(Integer.MAX_VALUE);
                            videoView.a(c2148c9);
                            C2164d8 c2164d82 = c2148c9.w;
                            if (c2164d82 instanceof C2148c9) {
                                c2148c9.a((C2148c9) c2164d82);
                            }
                            inflater = this;
                            videoView.setQuartileCompletedListener(new C2516z8(inflater, c2148c9));
                            videoView.setPlaybackEventListener(new A8(inflater, c2148c9));
                            videoView.setMediaErrorListener(new B8(inflater, c2148c9));
                            T7 t7 = inflater.b;
                            if (!t7.t && (t7 instanceof C2114a9)) {
                                try {
                                    ((C2114a9) t7).b(c2148c9, videoView);
                                } catch (Exception e2) {
                                    InterfaceC2513z5 interfaceC2513z5 = inflater.f;
                                    if (interfaceC2513z5 != null) {
                                        String str = inflater.g;
                                        ((A5) interfaceC2513z5).b(str, rf.a(e2, H6.a(str, "TAG", "SDK encountered unexpected error in handling the onVideoViewCreated event; ")));
                                    }
                                }
                            }
                        }
                        inflater.b(viewA, c2164d8);
                        if (Intrinsics.areEqual("TIMER", c2164d8.c)) {
                            viewA.setTag("timerView");
                            if ((c2164d8 instanceof Q8) && (viewA instanceof T8)) {
                                ((T8) viewA).setTimerEventsListener(new C8(inflater, (Q8) c2164d8));
                            }
                        }
                        if (Intrinsics.areEqual(ShareConstants.VIDEO_URL, c2164d8.c)) {
                            C2310m9 c2310m9 = viewA instanceof C2310m9 ? (C2310m9) viewA : null;
                            if (c2310m9 != null) {
                                Object tag = c2310m9.getVideoView().getTag();
                                C2148c9 c2148c92 = tag instanceof C2148c9 ? (C2148c9) tag : null;
                                if (c2148c92 != null) {
                                    try {
                                        Ve veD = c2148c92.d();
                                        String strB = veD != null ? ((Ue) veD).b() : null;
                                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                        mediaMetadataRetriever.setDataSource(strB);
                                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                        ?? r13 = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : z;
                                        ?? r14 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : z;
                                        mediaMetadataRetriever.release();
                                        Point point = c2148c92.d.a;
                                        HashMap map5 = D9.c;
                                        double d = (double) r13;
                                        double d2 = (double) r14;
                                        if (((double) C2326n9.a(point.x)) / ((double) C2326n9.a(point.y)) > d / d2) {
                                            dA = ((((double) C2326n9.a(point.y)) * 1.0d) / d2) * d;
                                            dA2 = C2326n9.a(point.y);
                                        } else {
                                            dA = C2326n9.a(point.x);
                                            dA2 = ((((double) C2326n9.a(point.x)) * 1.0d) / d) * d2;
                                        }
                                        layoutParams = new RelativeLayout.LayoutParams((int) dA, (int) dA2);
                                    } catch (Exception e3) {
                                        Intrinsics.checkNotNullExpressionValue(c2310m9.a, "TAG");
                                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                                        S5 s52 = S5.a;
                                        S5.d.a(AbstractC2465w5.a(e3, "event"));
                                        layoutParams = layoutParams2;
                                    }
                                    layoutParams.addRule(13);
                                    c2310m9.getVideoView().setLayoutParams(layoutParams);
                                }
                            }
                        }
                        if (Intrinsics.areEqual(obj, c2164d8.c) && (viewA instanceof GestureDetectorOnGestureListenerC2185ec)) {
                            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) viewA;
                            boolean z2 = c2164d8 instanceof F9;
                            if (z2) {
                                gestureDetectorOnGestureListenerC2185ec.setScrollable(((F9) c2164d8).x);
                            }
                            gestureDetectorOnGestureListenerC2185ec.setReferenceContainer(inflater.b.v);
                            T7 t72 = inflater.b;
                            S7 s7 = t72.L;
                            if (s7 == null) {
                                s7 = new S7(t72);
                                t72.L = s7;
                            }
                            gestureDetectorOnGestureListenerC2185ec.setRenderViewEventListener(s7);
                            gestureDetectorOnGestureListenerC2185ec.setPlacementId(inflater.b.e);
                            gestureDetectorOnGestureListenerC2185ec.setAllowAutoRedirection(inflater.b.f);
                            gestureDetectorOnGestureListenerC2185ec.setCreativeId(inflater.b.getCreativeId());
                            gestureDetectorOnGestureListenerC2185ec.setImpressionId(inflater.b.getImpressionId());
                            if (z2 && ((F9) c2164d8).z) {
                                T7 t73 = inflater.b;
                                InterfaceC2513z5 interfaceC2513z52 = t73.j;
                                if (interfaceC2513z52 != null) {
                                    String TAG = t73.m;
                                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                                    ((A5) interfaceC2513z52).c(TAG, "setHTMLTrackedView");
                                }
                                if (t73.K == 0 && t73.I == null && t73.H == null) {
                                    t73.I = gestureDetectorOnGestureListenerC2185ec;
                                }
                            }
                        }
                    }
                }
                viewGroup2 = viewGroup;
                c2229h82 = c2229h8;
                i = i2;
                r9 = 1;
                z = false;
            } catch (IndexOutOfBoundsException e4) {
                throw new NoSuchElementException(e4.getMessage());
            }
        }
        return viewGroup;
    }

    public final J8 a(J8 j8, final ViewGroup parent, GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.o = gestureDetectorOnGestureListenerC2185ec;
        final J8 j8A = a(j8, parent);
        this.h.post(new Runnable() { // from class: i丨l.丨丨l丨1L
            @Override // java.lang.Runnable
            public final void run() {
                D8.a(this.f16546ill, j8A, parent);
            }
        });
        return j8A;
    }

    public static final void a(D8 this$0, J8 container, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(parent, "$parent");
        if (this$0.n) {
            return;
        }
        C2229h8 root = this$0.c.e;
        if (container == null || root == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(root, "root");
        this$0.b((ViewGroup) container, root);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.inmobi.media.J8 a(com.inmobi.media.J8 r6, android.view.ViewGroup r7) {
        /*
            r5 = this;
            r0 = -1
            com.inmobi.media.p8 r1 = r5.c
            com.inmobi.media.h8 r1 = r1.e
            if (r6 != 0) goto L24
            java.lang.ref.WeakReference r2 = r5.i
            java.lang.Object r2 = r2.get()
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L22
            if (r1 == 0) goto L22
            com.inmobi.media.D9 r3 = r5.m
            com.inmobi.commons.core.configs.AdConfig r4 = r5.a
            android.view.View r2 = r3.a(r2, r1, r4)
            boolean r3 = r2 instanceof com.inmobi.media.J8
            if (r3 == 0) goto L22
            com.inmobi.media.J8 r2 = (com.inmobi.media.J8) r2
            goto L25
        L22:
            r2 = 0
            goto L25
        L24:
            r2 = r6
        L25:
            if (r2 == 0) goto L60
            if (r6 == 0) goto L60
            android.view.ViewParent r6 = r2.getParent()
            boolean r3 = r6 instanceof android.view.ViewGroup
            if (r3 == 0) goto L36
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r6.removeView(r2)
        L36:
            com.inmobi.media.D9 r6 = r5.m
            r6.getClass()
            java.lang.String r3 = "viewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            int r3 = r2.getChildCount()
            int r3 = r3 + (-1)
        L46:
            if (r0 >= r3) goto L57
            android.view.View r4 = r2.getChildAt(r3)
            r2.removeViewAt(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r6.a(r4)
            int r3 = r3 + r0
            goto L46
        L57:
            if (r1 == 0) goto L60
            java.util.HashMap r6 = com.inmobi.media.D9.c
            com.inmobi.media.e8 r6 = r1.d
            com.inmobi.media.C2326n9.a(r2, r6)
        L60:
            if (r1 == 0) goto L6f
            com.inmobi.media.D9 r6 = r5.m
            com.inmobi.media.e8 r0 = r1.d
            android.graphics.Point r0 = r0.a
            int r0 = r0.x
            r6.getClass()
            com.inmobi.media.D9.g = r0
        L6f:
            if (r2 == 0) goto L7c
            if (r1 == 0) goto L7c
            java.util.HashMap r6 = com.inmobi.media.D9.c
            android.view.ViewGroup$LayoutParams r6 = com.inmobi.media.C2326n9.a(r1, r7)
            r2.setLayoutParams(r6)
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.D8.a(com.inmobi.media.J8, android.view.ViewGroup):com.inmobi.media.J8");
    }

    public final void a(View view, C2164d8 nativeAsset) {
        boolean z = false;
        C2123b1 c2123b1 = this.l;
        c2123b1.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(nativeAsset, "nativeAsset");
        ArrayList arrayList = new ArrayList();
        try {
            HashMap map = D9.c;
            float fA = C2326n9.a(nativeAsset.d.c.x);
            float fA2 = C2326n9.a(nativeAsset.d.d.x);
            if (fA != fA2) {
                arrayList.add(C2123b1.a(C2123b1.a(view, fA, fA2), nativeAsset));
            }
            float fA3 = C2326n9.a(nativeAsset.d.c.y);
            float fA4 = C2326n9.a(nativeAsset.d.d.y);
            if (fA3 != fA4) {
                arrayList.add(C2123b1.a(C2123b1.b(view, fA3, fA4), nativeAsset));
            }
            float fA5 = C2326n9.a(nativeAsset.d.a.x);
            float fA6 = C2326n9.a(nativeAsset.d.b.x);
            if (fA5 != fA6) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", fA6 / fA5);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                arrayList.add(C2123b1.a(objectAnimatorOfFloat, nativeAsset));
            }
            float fA7 = C2326n9.a(nativeAsset.d.a.y);
            float fA8 = C2326n9.a(nativeAsset.d.b.y);
            if (fA7 != fA8) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", fA8 / fA7);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                arrayList.add(C2123b1.a(objectAnimatorOfFloat2, nativeAsset));
            }
        } catch (Exception unused) {
            String TAG = c2123b1.a;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        Intrinsics.checkNotNullParameter("creativeView", "eventType");
        Iterator it = nativeAsset.s.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (Intrinsics.areEqual("creativeView", ((U8) it.next()).b)) {
                z = true;
                break;
            }
        }
        if (arrayList != null || z) {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC2500y8(this, arrayList, nativeAsset));
        }
    }

    public static final void a(WeakReference childViewRef) {
        Intrinsics.checkNotNullParameter(childViewRef, "$childViewRef");
        View view = (View) childViewRef.get();
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final void a(D8 this$0, C2164d8 asset, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(asset, "$asset");
        C2452v8 c2452v8 = this$0.e;
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2484x8 c2484x8 = c2452v8.a;
        if (c2484x8.a) {
            return;
        }
        c2484x8.b.a(view, asset);
        c2452v8.a.b.a(asset, false);
    }

    public static final void b(WeakReference childViewRef) {
        Intrinsics.checkNotNullParameter(childViewRef, "$childViewRef");
        View view = (View) childViewRef.get();
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
