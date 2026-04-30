package com.smartdigimkt.p3;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a implements ISDMDirectlyOfferSetting {
    private volatile String a;
    private volatile Drawable b;
    private WeakReference<View> c;
    private WeakReference<View> d;
    private Boolean e;

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public Drawable getDirectlySplashAdCTAButtongBgDrawable() {
        return this.b;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public String getDirectlySplashAdShakeIconString() {
        return this.a;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public View getDirectlySplashCTAButton() {
        View view;
        WeakReference<View> weakReference = this.c;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return null;
        }
        return view;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public Boolean getDirectlySplashMuteIconVisible() {
        return this.e;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public View getDirectlySplashShakeButton() {
        View view;
        WeakReference<View> weakReference = this.d;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return null;
        }
        return view;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public void setDirectlySplashAdCTAButtongBgDrawable(Drawable drawable) {
        this.b = drawable;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public void setDirectlySplashAdShakeIconString(String str) {
        this.a = str;
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public void setDirectlySplashCTAButton(View view) {
        if (view != null) {
            this.c = new WeakReference<>(view);
        }
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public void setDirectlySplashShakeButton(View view) {
        if (view != null) {
            this.d = new WeakReference<>(view);
        }
    }

    @Override // com.smartdigimkt.sdk.api.ISDMDirectlyOfferSetting
    public void setDirectlySplashMuteIconVisible(boolean z) {
        this.e = Boolean.valueOf(z);
    }
}
