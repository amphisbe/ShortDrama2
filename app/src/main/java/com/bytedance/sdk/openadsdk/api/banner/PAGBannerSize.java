package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class PAGBannerSize {
    private int ax = 1;
    private int gb;
    private int gq;
    private int pFY;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);
    public static final PAGBannerSize BANNER_W_320_H_100 = new PAGBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 100);
    public static final PAGBannerSize BANNER_W_468_H_60 = new PAGBannerSize(468, 60);

    public static PAGBannerSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context context, int i) {
        int iGb = ax.gb(context, i, 0);
        if (iGb == ax.gb) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, iGb);
        pAGBannerSize.ax = 2;
        return pAGBannerSize;
    }

    public static PAGBannerSize getCurrentOrientationInlineAdaptiveBannerAdSize(Context context, int i) {
        int iGb = ax.gb(context, 0);
        if (iGb == ax.gb) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, 0);
        pAGBannerSize.gq = iGb;
        pAGBannerSize.ax = 3;
        return pAGBannerSize;
    }

    public static PAGBannerSize getInlineAdaptiveBannerAdSize(int i, int i2) {
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, 0);
        pAGBannerSize.gq = i2;
        pAGBannerSize.ax = 3;
        return pAGBannerSize;
    }

    public int getHeight() {
        return this.pFY;
    }

    public int getMaxHeight() {
        return this.gq;
    }

    public int getType() {
        return this.ax;
    }

    public int getWidth() {
        return this.gb;
    }

    public PAGBannerSize(int i, int i2) {
        this.gb = i;
        this.pFY = i2;
    }
}
