package com.mbridge.msdk.out;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.l0;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public BannerSize(int i, int i2, int i3) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return;
                        }
                        this.height = i3;
                        this.width = i2;
                        return;
                    }
                    this.height = 50;
                    this.width = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
                    return;
                }
                setSmartMode();
                return;
            }
            this.height = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            this.width = 300;
            return;
        }
        this.height = 90;
        this.width = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
    }

    private void setSmartMode() {
        if (l0.m(c.m().d()) < 720) {
            this.height = 50;
            this.width = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        } else {
            this.height = 90;
            this.width = 728;
        }
    }
}
