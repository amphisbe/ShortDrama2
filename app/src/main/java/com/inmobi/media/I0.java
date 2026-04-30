package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class I0 extends G1 {
    public final /* synthetic */ S0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ InterfaceC2141c2 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(S0 s0, String str, InterfaceC2141c2 interfaceC2141c2, String str2, String str3) {
        super(s0);
        this.d = s0;
        this.e = str;
        this.f = interfaceC2141c2;
        this.g = str2;
        this.h = str3;
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        S0 s0 = (S0) this.b.get();
        if (s0 != null) {
            try {
                C2220h c2220hM = s0.m();
                if (c2220hM == null || !Intrinsics.areEqual(c2220hM.s(), this.e)) {
                    InterfaceC2513z5 interfaceC2513z5 = this.d.j;
                    if (interfaceC2513z5 != null) {
                        String strE = S0.e();
                        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                        ((A5) interfaceC2513z5).c(strE, "Returning blob as empty string");
                    }
                    InterfaceC2141c2 interfaceC2141c2 = this.f;
                    String jsCallbackNamespace = this.g;
                    String callback = this.h;
                    GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) interfaceC2141c2;
                    gestureDetectorOnGestureListenerC2185ec.getClass();
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Intrinsics.checkNotNullParameter("", "blob");
                    InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
                    if (interfaceC2513z52 != null) {
                        String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ((A5) interfaceC2513z52).a(TAG, "retrievedBlob");
                    }
                    gestureDetectorOnGestureListenerC2185ec.a(jsCallbackNamespace, callback + "();");
                    return;
                }
                String blob = c2220hM.F();
                InterfaceC2141c2 interfaceC2141c22 = this.f;
                String jsCallbackNamespace2 = this.g;
                String callback2 = this.h;
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = (GestureDetectorOnGestureListenerC2185ec) interfaceC2141c22;
                gestureDetectorOnGestureListenerC2185ec2.getClass();
                Intrinsics.checkNotNullParameter(jsCallbackNamespace2, "jsCallbackNamespace");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                Intrinsics.checkNotNullParameter(blob, "blob");
                InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec2.i;
                if (interfaceC2513z53 != null) {
                    String TAG2 = GestureDetectorOnGestureListenerC2185ec.a1;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z53).a(TAG2, "retrievedBlob");
                }
                gestureDetectorOnGestureListenerC2185ec2.a(jsCallbackNamespace2, callback2 + '(' + blob + ");");
                InterfaceC2513z5 interfaceC2513z54 = this.d.j;
                if (interfaceC2513z54 != null) {
                    String strE2 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                    ((A5) interfaceC2513z54).c(strE2, "Returning blob " + blob);
                }
            } catch (Exception e) {
                InterfaceC2513z5 interfaceC2513z55 = this.d.j;
                if (interfaceC2513z55 != null) {
                    String strE3 = S0.e();
                    Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                    ((A5) interfaceC2513z55).a(strE3, "Exception while getBlob", e);
                }
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
            }
        }
    }
}
