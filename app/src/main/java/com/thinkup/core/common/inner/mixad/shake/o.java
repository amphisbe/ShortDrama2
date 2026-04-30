package com.thinkup.core.common.inner.mixad.shake;

import android.content.Context;
import android.view.View;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.api.TUShakeViewListener;
import com.thinkup.core.common.mn.m;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oon;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class o implements m {
    private BaseAd m;
    private Context n;
    private final int[] o = {22, 8, 15};
    private oon o0;

    @Override // com.thinkup.core.common.mn.m
    public final com.thinkup.core.common.mn.o o(int i, int i2, TUShakeViewListener tUShakeViewListener) {
        Boolean boolIsShakeEnabled;
        BaseAd baseAd = this.m;
        if (baseAd == null || this.n == null) {
            return null;
        }
        n0 detail = baseAd.getDetail();
        int iN0n = detail != null ? detail.n0n() : 0;
        if (iN0n != 0 && (boolIsShakeEnabled = TUSDKGlobalSetting.isShakeEnabled(iN0n)) != null && !boolIsShakeEnabled.booleanValue()) {
            return null;
        }
        View shakeView = this.m.getShakeView(i, i2, tUShakeViewListener);
        if (shakeView != null) {
            return new MixNativeAdNetworkShakeView(this.n, shakeView, i, i2);
        }
        int[] iArr = this.o;
        if (iArr != null) {
            for (int i3 : iArr) {
                if (i3 == iN0n) {
                    return null;
                }
            }
        }
        MixNativeAdShakeView mixNativeAdShakeView = new MixNativeAdShakeView(this.n, this.o0, this.m.getNativeAdInteractionType());
        mixNativeAdShakeView.initView(i, i2, tUShakeViewListener);
        return mixNativeAdShakeView;
    }

    public o(Context context, BaseAd baseAd, oon oonVar) {
        this.n = context;
        this.m = baseAd;
        this.o0 = oonVar;
    }

    private static boolean o(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
