package com.thinkup.core.common.on;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class o0n0 {
    long o;

    public o0n0(long j, long j2) {
        this.o = j + j2;
    }

    public final boolean o() {
        if (System.currentTimeMillis() > this.o) {
            return false;
        }
        return true;
    }
}
