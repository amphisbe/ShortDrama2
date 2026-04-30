package androidx.media3.exoplayer.drm;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract /* synthetic */ class AbstractC1486il {
    public static boolean IL1Iii(DrmSession drmSession) {
        return false;
    }

    public static void ILil(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.acquire(null);
        }
        if (drmSession != null) {
            drmSession.release(null);
        }
    }
}
