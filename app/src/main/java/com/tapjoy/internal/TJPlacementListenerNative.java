package com.tapjoy.internal;

import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import p102iLLII.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@a0
public class TJPlacementListenerNative implements TJPlacementListener {
    public final long a;

    @a0
    @Deprecated
    private static native void onClickNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentDismissNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentReadyNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentShowNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onPurchaseRequestNative(long j, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4);

    @a0
    private static native void onRequestFailureNative(long j, TJPlacement tJPlacement, String str, int i, String str2);

    @a0
    private static native void onRequestSuccessNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onRewardRequestNative(long j, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4, int i);

    @Override // com.tapjoy.TJPlacementListener
    public /* synthetic */ void onClick(TJPlacement tJPlacement) {
        llL1ii.IL1Iii(this, tJPlacement);
    }

    @a0
    public static Object create(long j) {
        return new TJPlacementListenerNative(j);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentDismiss(TJPlacement tJPlacement) {
        onContentDismissNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentReady(TJPlacement tJPlacement) {
        onContentReadyNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentShow(TJPlacement tJPlacement) {
        onContentShowNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
        onPurchaseRequestNative(this.a, tJPlacement, tJPlacement.getName(), tJActionRequest, tJActionRequest.getRequestId(), tJActionRequest.getToken(), str);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        onRequestFailureNative(this.a, tJPlacement, tJPlacement.getName(), tJError.code, tJError.message);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestSuccess(TJPlacement tJPlacement) {
        onRequestSuccessNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i) {
        onRewardRequestNative(this.a, tJPlacement, tJPlacement.getName(), tJActionRequest, tJActionRequest.getRequestId(), tJActionRequest.getToken(), str, i);
    }

    public TJPlacementListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
