package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class iIi1 {
    static {
        DrmSessionManager drmSessionManager = DrmSessionManager.DRM_UNSUPPORTED;
    }

    public static void I1I(DrmSessionManager drmSessionManager) {
    }

    public static void ILil(DrmSessionManager drmSessionManager) {
    }

    public static DrmSessionManager.DrmSessionReference IL1Iii(DrmSessionManager drmSessionManager, Looper looper, DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        return DrmSessionManager.DrmSessionReference.EMPTY;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static DrmSessionManager m4898IL() {
        return DrmSessionManager.DRM_UNSUPPORTED;
    }
}
