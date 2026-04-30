package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2135bd {
    public final tf a;
    public final InterfaceC2513z5 b;

    public final GestureDetectorOnGestureListenerC2185ec a() {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a("default");
        if (gestureDetectorOnGestureListenerC2185ecA != null) {
            return gestureDetectorOnGestureListenerC2185ecA;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
            ((A5) interfaceC2513z5).b(com.smartdigimkt.b0.a.P, "AdRenderView is null, cannot initialize webview.");
        }
        return null;
    }

    public final void b(String sourceId, String targetId) {
        Object next;
        Context context;
        Xe viewableAd;
        Integer numA;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
            ((A5) interfaceC2513z5).a(com.smartdigimkt.b0.a.P, "showWebView " + this);
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a(sourceId);
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA2 = a(targetId);
        if (gestureDetectorOnGestureListenerC2185ecA2 == null) {
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", 304);
            gestureDetectorOnGestureListenerC2185ecA.a("showWebView", jSONObjectA);
            return;
        }
        if (Intrinsics.areEqual(targetId, "default")) {
            a(gestureDetectorOnGestureListenerC2185ecA, targetId, "showWebView");
            return;
        }
        if (!(gestureDetectorOnGestureListenerC2185ecA2 instanceof C2297lc)) {
            Lazy lazy2 = AbstractC2361pc.a;
            JSONObject jSONObjectA2 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA2.put("errorCode", 305);
            gestureDetectorOnGestureListenerC2185ecA.a("showWebView", jSONObjectA2);
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA3 = a();
        if (gestureDetectorOnGestureListenerC2185ecA3 != null && !gestureDetectorOnGestureListenerC2185ecA3.isAttachedToWindow()) {
            Lazy lazy3 = AbstractC2361pc.a;
            JSONObject jSONObjectA3 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA3.put("errorCode", 305);
            gestureDetectorOnGestureListenerC2185ecA.a("showWebView", jSONObjectA3);
            return;
        }
        Integer numA2 = gestureDetectorOnGestureListenerC2185ecA2.getWvStateMachine().a(5);
        if (numA2 != null) {
            int iIntValue = numA2.intValue();
            Lazy lazy4 = AbstractC2361pc.a;
            JSONObject jSONObjectA4 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA4.put("errorCode", iIntValue);
            gestureDetectorOnGestureListenerC2185ecA.a("showWebView", jSONObjectA4);
            return;
        }
        Iterator it = MapsKt.toMap(this.a.b).values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) next;
            if (gestureDetectorOnGestureListenerC2185ec.getWvStateMachine().b == 105 && !Intrinsics.areEqual(gestureDetectorOnGestureListenerC2185ec, gestureDetectorOnGestureListenerC2185ecA2) && !Intrinsics.areEqual(gestureDetectorOnGestureListenerC2185ec.getRoute().b, "default")) {
                break;
            }
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = (GestureDetectorOnGestureListenerC2185ec) next;
        if (gestureDetectorOnGestureListenerC2185ec2 != null && (numA = gestureDetectorOnGestureListenerC2185ec2.getWvStateMachine().a(7)) != null) {
            int iIntValue2 = numA.intValue();
            Lazy lazy5 = AbstractC2361pc.a;
            JSONObject jSONObjectA5 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA5.put("errorCode", iIntValue2);
            gestureDetectorOnGestureListenerC2185ecA.a("showWebView", jSONObjectA5);
        }
        C2297lc c2297lc = (C2297lc) gestureDetectorOnGestureListenerC2185ecA2;
        if (c2297lc.isAttachedToWindow()) {
            ViewParent parent = gestureDetectorOnGestureListenerC2185ecA2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                Lazy lazy6 = AbstractC2361pc.a;
                JSONObject jSONObjectA6 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
                jSONObjectA6.put("errorCode", 307);
                gestureDetectorOnGestureListenerC2185ecA.a("showWebView", jSONObjectA6);
                return;
            }
            if (viewGroup.indexOfChild(gestureDetectorOnGestureListenerC2185ecA2) != -1) {
                viewGroup.bringChildToFront(gestureDetectorOnGestureListenerC2185ecA2);
                InterfaceC2513z5 interfaceC2513z52 = this.b;
                if (interfaceC2513z52 != null) {
                    ((A5) interfaceC2513z52).a(com.smartdigimkt.b0.a.P, Ob.a(gestureDetectorOnGestureListenerC2185ecA2, com.smartdigimkt.b0.a.P, "TAG", "Sibling view brought to front: "));
                }
            } else {
                InterfaceC2513z5 interfaceC2513z53 = this.b;
                if (interfaceC2513z53 != null) {
                    ((A5) interfaceC2513z53).b(com.smartdigimkt.b0.a.P, Ob.a(gestureDetectorOnGestureListenerC2185ecA2, com.smartdigimkt.b0.a.P, "TAG", "Sibling view not found in parent: "));
                }
            }
            gestureDetectorOnGestureListenerC2185ecA.a(gestureDetectorOnGestureListenerC2185ecA, targetId);
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = this.b;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
            ((A5) interfaceC2513z54).a(com.smartdigimkt.b0.a.P, "setUpLayoutForAd " + this);
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA4 = a();
        Context containerContext = gestureDetectorOnGestureListenerC2185ecA4 != null ? gestureDetectorOnGestureListenerC2185ecA4.getContainerContext() : null;
        if (containerContext == null) {
            InterfaceC2513z5 interfaceC2513z55 = this.b;
            if (interfaceC2513z55 != null) {
                Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
                ((A5) interfaceC2513z55).b(com.smartdigimkt.b0.a.P, "Context is null, cannot initialize webview.");
            }
            context = null;
        } else {
            context = containerContext;
        }
        if (context != null) {
            if (context instanceof InMobiAdActivity) {
                c2297lc.setFullScreenActivityContext((Activity) context);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                InterfaceC2513z5 interfaceC2513z56 = this.b;
                if (interfaceC2513z56 != null) {
                    StringBuilder sbA = H6.a(com.smartdigimkt.b0.a.P, "TAG", "target View's Viewable ad - ");
                    sbA.append(c2297lc.getViewableAd());
                    ((A5) interfaceC2513z56).a(com.smartdigimkt.b0.a.P, sbA.toString());
                }
                View viewD = c2297lc.getViewableAd().d();
                ((ViewGroup) ((InMobiAdActivity) context).findViewById(65534)).addView(viewD, layoutParams);
                InterfaceC2513z5 interfaceC2513z57 = this.b;
                if (interfaceC2513z57 != null) {
                    Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
                    ((A5) interfaceC2513z57).a(com.smartdigimkt.b0.a.P, "Target View added - the inflatedView is - " + viewD);
                }
            } else {
                InterfaceC2513z5 interfaceC2513z58 = this.b;
                if (interfaceC2513z58 != null) {
                    Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
                    ((A5) interfaceC2513z58).b(com.smartdigimkt.b0.a.P, "Context is not an instance of InMobiAdActivity.");
                }
                a(gestureDetectorOnGestureListenerC2185ecA, c2297lc.getRoute().b, "loadWebView");
            }
        }
        InterfaceC2513z5 interfaceC2513z59 = this.b;
        if (interfaceC2513z59 != null) {
            Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
            ((A5) interfaceC2513z59).a(com.smartdigimkt.b0.a.P, "Add renderViewSibling as friendlyView for omsdkTracking  " + this);
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA5 = a();
        if (gestureDetectorOnGestureListenerC2185ecA5 != null && (viewableAd = gestureDetectorOnGestureListenerC2185ecA5.getViewableAd()) != null) {
            viewableAd.a(gestureDetectorOnGestureListenerC2185ecA2, FriendlyObstructionPurpose.OTHER);
        }
        Xe viewableAd2 = gestureDetectorOnGestureListenerC2185ecA2.getViewableAd();
        Map friendlyViews = gestureDetectorOnGestureListenerC2185ecA2.getFriendlyViews();
        if (friendlyViews == null) {
            friendlyViews = new HashMap();
        }
        viewableAd2.a(friendlyViews);
    }

    public C2135bd(tf wvFactory, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(wvFactory, "wvFactory");
        this.a = wvFactory;
        this.b = interfaceC2513z5;
    }

    public final GestureDetectorOnGestureListenerC2185ec a(String id) {
        tf tfVar = this.a;
        tfVar.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) tfVar.b.get(id);
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            return gestureDetectorOnGestureListenerC2185ec;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 == null) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
        ((A5) interfaceC2513z5).b(com.smartdigimkt.b0.a.P, "View with ID: " + id + " not found.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r33, java.lang.String r34, java.lang.String r35) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2135bd.a(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void a(String sourceId, String targetId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        GestureDetectorOnGestureListenerC2185ec sourceView = a(sourceId);
        if (sourceView == null) {
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a(targetId);
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", 304);
            sourceView.a("destroyWebView", jSONObjectA);
            return;
        }
        if (Intrinsics.areEqual(targetId, "default")) {
            a(sourceView, targetId, "destroyWebView");
            return;
        }
        Integer numA = gestureDetectorOnGestureListenerC2185ecA.getWvStateMachine().a(8);
        if (numA != null) {
            int iIntValue = numA.intValue();
            Lazy lazy2 = AbstractC2361pc.a;
            JSONObject jSONObjectA2 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA2.put("errorCode", iIntValue);
            sourceView.a("destroyWebView", jSONObjectA2);
            return;
        }
        gestureDetectorOnGestureListenerC2185ecA.b();
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        InterfaceC2513z5 interfaceC2513z5 = sourceView.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(sourceView, str, "TAG", "fireDestroyWebViewSuccess "));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", targetId);
        sourceView.c("window.imraidview.broadcastEvent('destroyWebView'," + jSONObject + ");");
        InterfaceC2513z5 interfaceC2513z52 = this.b;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
            ((A5) interfaceC2513z52).a(com.smartdigimkt.b0.a.P, "WebView with ID: " + targetId + " removed from parent.");
        }
    }

    public final void a(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, String str, String str2) {
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).b(com.smartdigimkt.b0.a.P, I6.a(com.smartdigimkt.b0.a.P, "TAG", "Cannot perform operations on default WebView with ID: ", str));
        }
        gestureDetectorOnGestureListenerC2185ec.a(str2, AbstractC2361pc.a(str, 303));
    }

    public final void b(String sourceId, String targetId, String message) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(message, "message");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a(sourceId);
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA2 = a(targetId);
        if (gestureDetectorOnGestureListenerC2185ecA2 == null) {
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA.put("errorCode", 304);
            gestureDetectorOnGestureListenerC2185ecA.a("sendMessage", jSONObjectA);
            return;
        }
        int i = gestureDetectorOnGestureListenerC2185ecA2.getWvStateMachine().b;
        if (!Intrinsics.areEqual(gestureDetectorOnGestureListenerC2185ecA2.getRoute().b, "default") && CollectionsKt.listOf((Object[]) new Integer[]{101, 104, 107}).contains(Integer.valueOf(i))) {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
                ((A5) interfaceC2513z5).b(com.smartdigimkt.b0.a.P, "WebView is not in state to receive messages: ".concat(targetId));
            }
            int i2 = gestureDetectorOnGestureListenerC2185ecA2.getWvStateMachine().b;
            Lazy lazy2 = AbstractC2361pc.a;
            JSONObject jSONObjectA2 = AbstractC2118ad.a(targetId, "targetViewId", "id", targetId);
            jSONObjectA2.put("errorCode", i2);
            gestureDetectorOnGestureListenerC2185ecA.a("sendMessage", jSONObjectA2);
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.b;
        if (interfaceC2513z52 != null) {
            Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.P, "TAG");
            ((A5) interfaceC2513z52).a(com.smartdigimkt.b0.a.P, "Sending message to WebView ID: ".concat(targetId));
        }
        gestureDetectorOnGestureListenerC2185ecA2.c(message);
    }
}
