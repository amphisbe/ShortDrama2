package com.bytedance.sdk.openadsdk.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PAGRequest {
    private Map<String, Object> ax;
    private WeakReference<Activity> gb;
    private Bundle gq = null;
    private int jK = -1;
    private String pFY;

    public PAGRequest() {
    }

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.gq == null) {
            this.gq = new Bundle();
        }
        this.gq.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.pFY;
    }

    public WeakReference<Activity> getContext() {
        return this.gb;
    }

    public Map<String, Object> getExtraInfo() {
        return this.ax;
    }

    public int getMuteStatus() {
        return this.jK;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.gq;
    }

    public void setAdString(String str) {
        this.pFY = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.ax = map;
    }

    public void setMute(boolean z) {
        this.jK = z ? 1 : 0;
    }

    public PAGRequest(Context context) {
        if (context instanceof Activity) {
            this.gb = new WeakReference<>((Activity) context);
        }
    }
}
