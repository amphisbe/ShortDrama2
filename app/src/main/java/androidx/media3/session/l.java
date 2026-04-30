package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ MediaController f3377ill;

    public /* synthetic */ l(MediaController mediaController) {
        this.f3377ill = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3377ill.release();
    }
}
