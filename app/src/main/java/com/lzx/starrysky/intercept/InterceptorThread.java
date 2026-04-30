package com.lzx.starrysky.intercept;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/lzx/starrysky/intercept/InterceptorThread;", "", "<init>", "()V", InterceptorThread.UI, "", InterceptorThread.IO, "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterceptorThread {

    @NotNull
    public static final InterceptorThread INSTANCE = new InterceptorThread();

    @NotNull
    public static final String IO = "IO";

    @NotNull
    public static final String UI = "UI";

    private InterceptorThread() {
    }
}
