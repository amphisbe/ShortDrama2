package com.thinkup.core.api;

import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class TUIBiddingResultListener {
    private boolean isNeedWait = false;

    public abstract void reportFailed(int i, String str, Map<String, Object> map);

    public abstract void reportSuccess(Map<String, Object> map);

    public final boolean isNeedWait() {
        return this.isNeedWait;
    }

    public final void setNeedWait(boolean z) {
        this.isNeedWait = z;
    }
}
