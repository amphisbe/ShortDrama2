package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2237i0 implements Va {
    public final /* synthetic */ C2333o0 a;
    public final /* synthetic */ boolean b;

    public C2237i0(C2333o0 c2333o0, boolean z) {
        this.a = c2333o0;
        this.b = z;
    }

    @Override // com.inmobi.media.Va
    public final void a(Object obj) {
        ((Boolean) obj).getClass();
        this.a.a("result pushed to queue");
        if (this.b) {
            C2333o0 c2333o0 = this.a;
            c2333o0.a("session end - cleanup");
            c2333o0.g = null;
            c2333o0.f.clear();
            c2333o0.c.set(false);
            c2333o0.d.set(false);
        }
    }

    @Override // com.inmobi.media.Va
    public final void onError(Exception exc) {
        this.a.a(exc, "error in pushing to queue");
    }
}
