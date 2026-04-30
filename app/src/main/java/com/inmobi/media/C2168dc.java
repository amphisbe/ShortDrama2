package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2168dc extends Af {
    public final /* synthetic */ GestureDetectorOnGestureListenerC2185ec a;

    @Override // com.inmobi.media.Af
    public final boolean a() {
        return !Intrinsics.areEqual("Hidden", this.a.getViewState());
    }

    public C2168dc(GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
        this.a = gestureDetectorOnGestureListenerC2185ec;
    }

    @Override // com.inmobi.media.Af
    public final void a(EnumC2359pa orientation, Cf finalInsets) {
        JSONObject jSONObjectA;
        GestureDetectorOnGestureListenerC2185ec renderView;
        Bf bf;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(finalInsets, "finalInsets");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z5 != null) {
            String str = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z5).c(str, Ob.a(gestureDetectorOnGestureListenerC2185ec, str, "TAG", "fireOnSafeAreaChanged "));
        }
        StringBuilder sb = new StringBuilder("window.imraid.broadcastEvent('onSafeAreaChange', ");
        Intrinsics.checkNotNullParameter(finalInsets, "<this>");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        try {
            finalInsets.getClass();
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            bf = (Bf) finalInsets.a.get(orientation);
        } catch (Exception unused) {
        }
        if (bf != null) {
            jSONObjectA = bf.a();
            jSONObjectA.put("orientation", AbstractC2375qa.a(orientation));
        } else {
            jSONObjectA = null;
        }
        sb.append(jSONObjectA);
        sb.append(')');
        gestureDetectorOnGestureListenerC2185ec.c(sb.toString());
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
        finalInsets.getClass();
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Bf bf2 = (Bf) finalInsets.a.get(orientation);
        if (bf2 == null) {
            return;
        }
        if (bf2.b == 0 && bf2.c == 0) {
            return;
        }
        gestureDetectorOnGestureListenerC2185ec2.setCloseAssetArea(bf2);
        Lazy lazy = AbstractC2361pc.a;
        Intrinsics.checkNotNullParameter(gestureDetectorOnGestureListenerC2185ec2, "<this>");
        if (Intrinsics.areEqual(gestureDetectorOnGestureListenerC2185ec2.getRoute().b, "default")) {
            renderView = gestureDetectorOnGestureListenerC2185ec2;
        } else {
            tf webViewFactory = gestureDetectorOnGestureListenerC2185ec2.getWebViewFactory();
            webViewFactory.getClass();
            Intrinsics.checkNotNullParameter("default", "id");
            renderView = (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get("default");
        }
        if (renderView != null) {
            Intrinsics.checkNotNullParameter(renderView, "renderView");
            Bf insets = gestureDetectorOnGestureListenerC2185ec2.X0;
            Intrinsics.checkNotNullParameter(insets, "insets");
            View viewFindViewById = renderView.getRootView().findViewById(65531);
            C2495y3 c2495y3 = viewFindViewById instanceof C2495y3 ? (C2495y3) viewFindViewById : null;
            if (c2495y3 == null) {
                return;
            }
            View viewFindViewById2 = renderView.getRootView().findViewById(65531);
            C2495y3 c2495y32 = viewFindViewById2 instanceof C2495y3 ? (C2495y3) viewFindViewById2 : null;
            if (c2495y32 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = c2495y3.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = c2495y32.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null) {
                return;
            }
            layoutParams2.setMargins(0, insets.b, insets.c, 0);
            layoutParams4.setMargins(0, insets.b, insets.c, 0);
        }
    }
}
