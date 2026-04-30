package com.inmobi.media;

import android.os.Debug;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class RunnableC2104a implements Runnable {
    public final /* synthetic */ C2121b a;

    public RunnableC2104a(C2121b c2121b) {
        this.a = c2121b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.d.get()) {
            if (this.a.f.hasMessages(2023)) {
                this.a.f.removeMessages(2023);
                this.a.getClass();
                if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.a.e.get()) {
                    StackTraceElement[] stackTraceElementArrA = C2121b.a(this.a);
                    H3 h3 = this.a.a;
                    Intrinsics.checkNotNull(stackTraceElementArrA);
                    h3.a(new mf(stackTraceElementArrA));
                }
            }
            this.a.e.getAndSet(true);
            this.a.f.sendEmptyMessage(2023);
        }
    }
}
