package com.thinkup.core.api;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TUAdStatusInfo {
    private boolean mIsLoading;
    private boolean mIsReady;
    private TUAdInfo mTUTopAdInfo;

    public TUAdInfo getTUTopAdInfo() {
        return this.mTUTopAdInfo;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public boolean isReady() {
        return this.mIsReady;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TUAdStatusInfo{isLoading=");
        sb.append(this.mIsLoading);
        sb.append(", isReady=");
        sb.append(this.mIsReady);
        sb.append(", topAdInfo=");
        Object obj = this.mTUTopAdInfo;
        if (obj == null) {
            obj = AbstractJsonLexerKt.NULL;
        }
        sb.append(obj);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public TUAdStatusInfo(boolean z, boolean z2, TUAdInfo tUAdInfo) {
        this.mIsLoading = z;
        this.mIsReady = z2;
        this.mTUTopAdInfo = tUAdInfo;
    }
}
