package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.z8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2516z8 implements InterfaceC2230h9 {
    public final /* synthetic */ D8 a;
    public final /* synthetic */ C2148c9 b;

    public C2516z8(D8 d8, C2148c9 c2148c9) {
        this.a = d8;
        this.b = c2148c9;
    }

    public final void a(byte b) {
        T7 t7 = this.a.b;
        if (t7.t || !(t7 instanceof C2114a9)) {
            return;
        }
        C2114a9 c2114a9 = (C2114a9) t7;
        C2148c9 videoAsset = this.b;
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        if (!c2114a9.t) {
            if (b == 0) {
                videoAsset.a("firstQuartile", c2114a9.j(videoAsset), (L7) null, c2114a9.W);
                InterfaceC2513z5 interfaceC2513z5 = c2114a9.W;
                if (interfaceC2513z5 != null) {
                    String TAG = c2114a9.X;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).c(TAG, "onVideoQuartileEvent(Q1)");
                }
                We we = c2114a9.p;
                if (we != null) {
                    we.a((byte) 9);
                }
            } else if (b == 1) {
                videoAsset.a("midpoint", c2114a9.j(videoAsset), (L7) null, c2114a9.W);
                InterfaceC2513z5 interfaceC2513z52 = c2114a9.W;
                if (interfaceC2513z52 != null) {
                    String TAG2 = c2114a9.X;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    ((A5) interfaceC2513z52).c(TAG2, "onVideoQuartileEvent(Q2)");
                }
                We we2 = c2114a9.p;
                if (we2 != null) {
                    we2.a((byte) 10);
                }
            } else if (b == 2) {
                videoAsset.a("thirdQuartile", c2114a9.j(videoAsset), (L7) null, c2114a9.W);
                InterfaceC2513z5 interfaceC2513z53 = c2114a9.W;
                if (interfaceC2513z53 != null) {
                    String TAG3 = c2114a9.X;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    ((A5) interfaceC2513z53).c(TAG3, "onVideoQuartileEvent(Q3)");
                }
                We we3 = c2114a9.p;
                if (we3 != null) {
                    we3.a((byte) 11);
                }
            } else if (b == 3) {
                Object obj = videoAsset.t.get("didQ4Fire");
                if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.FALSE)) {
                    c2114a9.d(videoAsset);
                }
            } else {
                InterfaceC2513z5 interfaceC2513z54 = c2114a9.W;
                if (interfaceC2513z54 != null) {
                    String TAG4 = c2114a9.X;
                    Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                    ((A5) interfaceC2513z54).b(TAG4, "Unhandled quartileEvent ( " + ((int) b) + " ) for Native Video");
                }
            }
        }
        if (3 == b) {
            try {
                ((C2114a9) this.a.b).c(this.b);
            } catch (Exception e) {
                D8 d8 = this.a;
                InterfaceC2513z5 interfaceC2513z55 = d8.f;
                if (interfaceC2513z55 != null) {
                    String str = d8.g;
                    ((A5) interfaceC2513z55).b(str, rf.a(e, H6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoCompleted event; ")));
                }
            }
        }
    }
}
