package com.inmobi.media;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class tf {
    public final InterfaceC2513z5 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public final void a(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) this.b.get("default");
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            action.invoke(gestureDetectorOnGestureListenerC2185ec);
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "default")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            action.invoke((GestureDetectorOnGestureListenerC2185ec) ((Map.Entry) it.next()).getValue());
        }
    }

    public final void b(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ConcurrentHashMap concurrentHashMap = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (((GestureDetectorOnGestureListenerC2185ec) entry.getValue()) instanceof C2297lc) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNull(gestureDetectorOnGestureListenerC2185ec, "null cannot be cast to non-null type com.inmobi.ads.containers.companions.RenderViewSibling");
            action.invoke((C2297lc) gestureDetectorOnGestureListenerC2185ec);
        }
    }

    public tf(InterfaceC2513z5 interfaceC2513z5) {
        this.a = interfaceC2513z5;
    }

    public final GestureDetectorOnGestureListenerC2185ec a(Cc route, Context context, short s, Q adMetaData) {
        GestureDetectorOnGestureListenerC2185ec c2297lc;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adMetaData, "adMetaData");
        if (s == 0) {
            InterfaceC2513z5 interfaceC2513z5 = this.a;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("SiblingWebViewManager", "Creating standard WebView with ID: " + route.b);
            }
            c2297lc = new GestureDetectorOnGestureListenerC2185ec(context, adMetaData.o, adMetaData.p, adMetaData.q, false, adMetaData.s, 0L, adMetaData.t, adMetaData.u, route, this, adMetaData, 80);
        } else if (s == 1) {
            InterfaceC2513z5 interfaceC2513z52 = this.a;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("SiblingWebViewManager", "Creating Sibling WebView with ID: " + route.b);
            }
            c2297lc = new C2297lc(context, adMetaData.o, adMetaData.u, Q.a(adMetaData, null, 4194047), this, route);
        } else {
            InterfaceC2513z5 interfaceC2513z53 = this.a;
            if (interfaceC2513z53 != null) {
                ((A5) interfaceC2513z53).b("SiblingWebViewManager", "Unsupported WebView type: " + ((int) s));
            }
            throw new IllegalArgumentException("Unsupported WebView type: " + ((int) s));
        }
        String str = route.b;
        this.b.put(str, c2297lc);
        InterfaceC2513z5 interfaceC2513z54 = this.a;
        if (interfaceC2513z54 != null) {
            ((A5) interfaceC2513z54).a("SiblingWebViewManager", AbstractC2221h0.a("Registered bridge for WebView ID: ", str));
        }
        return c2297lc;
    }
}
