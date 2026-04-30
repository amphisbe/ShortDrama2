package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.k9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class TextureViewSurfaceTextureListenerC2278k9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C2294l9 a;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture texture) {
        Intrinsics.checkNotNullParameter(texture, "texture");
    }

    public TextureViewSurfaceTextureListenerC2278k9(C2294l9 c2294l9) {
        this.a = c2294l9;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture texture, int i, int i2) {
        Intrinsics.checkNotNullParameter(texture, "texture");
        this.a.b = new Surface(texture);
        this.a.e();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
        Intrinsics.checkNotNullParameter(texture, "texture");
        Surface surface = this.a.b;
        if (surface != null) {
            surface.release();
        }
        C2294l9 c2294l9 = this.a;
        c2294l9.b = null;
        C2182e9 c2182e9 = c2294l9.n;
        if (c2182e9 != null) {
            c2182e9.c();
        }
        this.a.g();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        G8 g8;
        Intrinsics.checkNotNullParameter(surface, "surface");
        G8 mediaPlayer = this.a.getMediaPlayer();
        boolean z = false;
        boolean z2 = mediaPlayer != null && mediaPlayer.b == 3;
        if (i > 0 && i2 > 0) {
            z = true;
        }
        if (z2 && z) {
            Object tag = this.a.getTag();
            if (tag instanceof C2148c9) {
                Object obj = ((C2148c9) tag).t.get("seekPosition");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue != 0) {
                    C2294l9 c2294l9 = this.a;
                    if (c2294l9.a() && (g8 = c2294l9.c) != null) {
                        g8.seekTo(iIntValue);
                    }
                }
            }
            this.a.start();
        }
    }
}
