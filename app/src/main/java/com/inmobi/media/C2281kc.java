package com.inmobi.media;

import com.inmobi.media.C2281kc;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2281kc extends AbstractC2217gc {
    public final /* synthetic */ C2297lc a;
    public final /* synthetic */ tf b;
    public final /* synthetic */ Cc c;

    public static final void b(tf webViewFactory, Cc route, C2297lc this$0, GestureDetectorOnGestureListenerC2185ec renderView) throws JSONException {
        Intrinsics.checkNotNullParameter(webViewFactory, "$webViewFactory");
        Intrinsics.checkNotNullParameter(route, "$route");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        String id = route.a;
        webViewFactory.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        GestureDetectorOnGestureListenerC2185ec sourceView = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get(id);
        if (sourceView == null) {
            InterfaceC2513z5 logger = this$0.getLogger();
            if (logger != null) {
                ((A5) logger).b(this$0.e1, "Source RenderView not found for id: " + route.a);
                return;
            }
            return;
        }
        Integer numA = renderView.getWvStateMachine().a(2);
        if (numA != null) {
            int iIntValue = numA.intValue();
            InterfaceC2513z5 logger2 = this$0.getLogger();
            if (logger2 != null) {
                ((A5) logger2).b(this$0.e1, "Failed to transition to FIRE_AD_READY state: " + iIntValue);
            }
            sourceView.a("loadWebView", AbstractC2361pc.a(renderView.getRoute().b, iIntValue));
            return;
        }
        String targetId = route.b;
        this$0.getClass();
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        InterfaceC2513z5 interfaceC2513z5 = this$0.i;
        if (interfaceC2513z5 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z5).c(TAG, "fireLoadWebViewSuccess " + this$0);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", targetId);
        C2329nc c2329nc = this$0.W;
        jSONObject.put("latency", c2329nc != null ? c2329nc.h : 0L);
        sourceView.c("window.imraidview.broadcastEvent('webViewLoaded', " + jSONObject + ");");
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(Yd telemetryOnAdImpression) {
        AbstractC2217gc listener;
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(telemetryOnAdImpression);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void c() {
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void e(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void f(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void i(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
    }

    public C2281kc(C2297lc c2297lc, tf tfVar, Cc cc) {
        this.a = c2297lc;
        this.b = tfVar;
        this.c = cc;
    }

    public static final void a(tf webViewFactory, Cc route, C2297lc this$0, GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(webViewFactory, "$webViewFactory");
        Intrinsics.checkNotNullParameter(route, "$route");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(renderView, "$renderView");
        String id = route.a;
        webViewFactory.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get(id);
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 logger = this$0.getLogger();
            if (logger != null) {
                ((A5) logger).b(this$0.e1, "Source RenderView not found for id: " + route.a);
                return;
            }
            return;
        }
        Integer numA = renderView.getWvStateMachine().a(3);
        if (numA != null) {
            int iIntValue = numA.intValue();
            InterfaceC2513z5 logger2 = this$0.getLogger();
            if (logger2 != null) {
                ((A5) logger2).b(this$0.e1, "Failed to transition to FIRE_AD_FAILED state: " + iIntValue);
            }
            gestureDetectorOnGestureListenerC2185ec.a("loadWebView", AbstractC2361pc.a(renderView.getRoute().b, iIntValue));
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void d(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().d(adRenderView);
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void g(final GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        final tf tfVar = this.b;
        final Cc cc = this.c;
        final C2297lc c2297lc = this.a;
        Runnable runnable = new Runnable() { // from class: i丨l.ilI丨L丨I
            @Override // java.lang.Runnable
            public final void run() {
                C2281kc.a(tfVar, cc, c2297lc, renderView);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void h(final GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        final tf tfVar = this.b;
        final Cc cc = this.c;
        final C2297lc c2297lc = this.a;
        Runnable runnable = new Runnable() { // from class: i丨l.I丨lL
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C2281kc.b(tfVar, cc, c2297lc, renderView);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void j(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().j(adRenderView);
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(HashMap params) {
        AbstractC2217gc listener;
        Intrinsics.checkNotNullParameter(params, "params");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(params);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(String eventType, Map kv) {
        AbstractC2217gc listener;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(eventType, kv);
    }

    @Override // com.inmobi.media.AbstractC2217gc, com.inmobi.media.Fe
    public final void a() {
        AbstractC2217gc listener;
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a();
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(GestureDetectorOnGestureListenerC2185ec renderView, String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().a(adRenderView, trackerName, macros);
        }
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(D1 audioStatusInternal) {
        AbstractC2217gc listener;
        Intrinsics.checkNotNullParameter(audioStatusInternal, "audioStatusInternal");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(audioStatusInternal);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(boolean z) {
        AbstractC2217gc listener;
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(z);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(String data) {
        AbstractC2217gc listener;
        Intrinsics.checkNotNullParameter(data, "data");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView == null || (listener = adRenderView.getListener()) == null) {
            return;
        }
        listener.a(data);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void a(GestureDetectorOnGestureListenerC2185ec renderView, final boolean z) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        final C2297lc c2297lc = this.a;
        final Cc cc = this.c;
        Runnable runnable = new Runnable() { // from class: i丨l.iIiII
            @Override // java.lang.Runnable
            public final void run() {
                C2281kc.a(c2297lc, cc, z);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    @Override // com.inmobi.media.AbstractC2217gc
    public final void b(GestureDetectorOnGestureListenerC2185ec renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        GestureDetectorOnGestureListenerC2185ec adRenderView = this.a.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().b(adRenderView);
        }
    }

    public static final void a(C2297lc this$0, Cc route, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(route, "$route");
        if (this$0.getWvStateMachine().a(4) != null) {
            this$0.a("loadWebView", AbstractC2361pc.a(route.b, 307));
        }
        GestureDetectorOnGestureListenerC2185ec adRenderView = this$0.getAdRenderView();
        if (adRenderView != null) {
            adRenderView.getListener().a(adRenderView, z);
        }
    }
}
