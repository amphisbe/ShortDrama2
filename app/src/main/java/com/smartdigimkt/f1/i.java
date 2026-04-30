package com.smartdigimkt.f1;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i {
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    private int a;
    private int b;

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public i(int i, int i2, int i3) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return;
                        }
                        this.a = i3;
                        this.b = i2;
                        return;
                    }
                    this.a = 50;
                    this.b = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
                    return;
                }
                c();
                return;
            }
            this.a = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            this.b = 300;
            return;
        }
        this.a = 90;
        this.b = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
    }

    private void c() {
        if (com.smartdigimkt.v0.n.f(com.smartdigimkt.m6.b.p().k()) < 720) {
            this.a = 50;
            this.b = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        } else {
            this.a = 90;
            this.b = 728;
        }
    }
}
