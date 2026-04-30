package com.drake.brv.utils;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/drake/brv/utils/BRV;", "", "()V", "clickThrottle", "", "getClickThrottle$annotations", "getClickThrottle", "()J", "setClickThrottle", "(J)V", "debounceClickInterval", "getDebounceClickInterval", "setDebounceClickInterval", "debounceGlobalEnabled", "", "getDebounceGlobalEnabled", "()Z", "setDebounceGlobalEnabled", "(Z)V", "lastDebounceClickTime", "getLastDebounceClickTime", "setLastDebounceClickTime", "modelId", "", "getModelId", "()I", "setModelId", "(I)V", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BRV {
    private static boolean debounceGlobalEnabled;
    private static long lastDebounceClickTime;
    public static final BRV INSTANCE = new BRV();
    private static int modelId = -1;
    private static long debounceClickInterval = 500;
    private static long clickThrottle = 500;

    @Deprecated(level = DeprecationLevel.ERROR, message = "命名规范", replaceWith = @ReplaceWith(expression = "BRV.debounceClickInterval", imports = {}))
    public static /* synthetic */ void getClickThrottle$annotations() {
    }

    public final long getClickThrottle() {
        return clickThrottle;
    }

    public final long getDebounceClickInterval() {
        return debounceClickInterval;
    }

    public final boolean getDebounceGlobalEnabled() {
        return debounceGlobalEnabled;
    }

    public final long getLastDebounceClickTime() {
        return lastDebounceClickTime;
    }

    public final int getModelId() {
        return modelId;
    }

    public final void setClickThrottle(long j) {
        clickThrottle = j;
    }

    public final void setDebounceClickInterval(long j) {
        debounceClickInterval = j;
    }

    public final void setDebounceGlobalEnabled(boolean z) {
        debounceGlobalEnabled = z;
    }

    public final void setLastDebounceClickTime(long j) {
        lastDebounceClickTime = j;
    }

    public final void setModelId(int i) {
        modelId = i;
    }

    private BRV() {
    }
}
