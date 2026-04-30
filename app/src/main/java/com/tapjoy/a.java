package com.tapjoy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class a implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ TJActivity b;

    public a(TJActivity tJActivity, boolean z) {
        this.b = tJActivity;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            this.b.d.setVisibility(0);
        } else {
            this.b.d.setVisibility(4);
        }
    }
}
