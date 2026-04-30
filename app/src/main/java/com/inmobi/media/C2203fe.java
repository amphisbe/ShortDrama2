package com.inmobi.media;

import java.util.TimerTask;

/* JADX INFO: renamed from: com.inmobi.media.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2203fe extends TimerTask {
    public final /* synthetic */ C2219ge a;
    public final /* synthetic */ byte b;

    public C2203fe(C2219ge c2219ge, byte b) {
        this.a = c2219ge;
        this.b = b;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
