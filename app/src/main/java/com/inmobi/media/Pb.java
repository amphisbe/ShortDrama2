package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Pb implements InterfaceC2175e2 {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(String url, String api, R6 r6) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(api, "api");
        this.a.getLandingPageHandler().a(url, api, r6);
    }

    public Pb(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(F6 funnelState, R6 r6, Integer num) {
        Intrinsics.checkNotNullParameter(funnelState, "landingPageFunnelState");
        M6 landingPageHandler = this.a.getLandingPageHandler();
        landingPageHandler.getClass();
        Intrinsics.checkNotNullParameter(funnelState, "funnelState");
        J6.a(funnelState, r6, num, new L6(landingPageHandler));
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onCCTScreenDisplayed");
        }
        this.a.getListener().e(this.a);
        GestureDetectorOnGestureListenerC2185ec.a(this.a, null, null, null);
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void c() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onCCTPageLoadedSuccessfully");
        }
        this.a.p();
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onCCTScreenDismissed");
        }
        this.a.z();
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(int i, int i2, int i3, int i4, int i5) throws JSONException {
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onCCTLayout");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("event", "customTabLayout");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("left", B2.a(i));
        jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, B2.a(i2));
        jSONObject.put("right", B2.a(i3));
        jSONObject.put("bottom", B2.a(i4));
        jSONObject.put("state", i5);
        Unit unit = Unit.INSTANCE;
        jsonObject.put("layout", jSONObject);
        gestureDetectorOnGestureListenerC2185ec.getClass();
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z52 != null) {
            String str2 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z52).a(str2, Ob.a(gestureDetectorOnGestureListenerC2185ec, str2, "TAG", "onCTLifeCycleEvent "));
        }
        gestureDetectorOnGestureListenerC2185ec.c("window.imraid.broadcastEvent('onCTLifeCycleEvent', " + jsonObject + ");");
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        InterfaceC2513z5 interfaceC2513z5 = this.a.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5).a(str, "onCCTLifeCycleEvent");
        }
        this.a.a(jsonObject);
    }
}
