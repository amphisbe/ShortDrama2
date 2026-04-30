package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2055lIII {
    public static void IL1Iii(Throwable th) {
        p016IiL.LlLI1.m416llL1ii(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
