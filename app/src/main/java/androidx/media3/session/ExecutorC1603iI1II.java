package androidx.media3.session;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.media3.session.i丨I1丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final /* synthetic */ class ExecutorC1603iI1II implements Executor {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ MediaLibrarySessionImpl f3330ill;

    public /* synthetic */ ExecutorC1603iI1II(MediaLibrarySessionImpl mediaLibrarySessionImpl) {
        this.f3330ill = mediaLibrarySessionImpl;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f3330ill.postOrRunOnApplicationHandler(runnable);
    }
}
