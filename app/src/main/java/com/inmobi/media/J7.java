package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class J7 extends Thread {
    public final WeakReference a;
    public final /* synthetic */ T7 b;

    public J7(T7 t7, T7 originalContainer) {
        Intrinsics.checkNotNullParameter(originalContainer, "originalContainer");
        this.b = t7;
        this.a = new WeakReference(originalContainer);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.J7.run():void");
    }
}
