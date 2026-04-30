package com.smartdigimkt.w3;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.f0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public interface w {
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 3;
    public static final int s = 4;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void onLoadingChanged(boolean z);

        void onPlaybackParametersChanged(v vVar);

        void onPlayerError(com.smartdigimkt.w3.g gVar);

        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onTimelineChanged(e0 e0Var, @Nullable Object obj, int i);

        void onTracksChanged(f0 f0Var, com.smartdigimkt.m4.g gVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public interface e {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public interface g {
        int A();

        void C();

        void a(Surface surface);

        void a(SurfaceHolder surfaceHolder);

        void a(SurfaceView surfaceView);

        void a(TextureView textureView);

        void a(com.smartdigimkt.q4.g gVar);

        void b(int i);

        void b(Surface surface);

        void b(SurfaceHolder surfaceHolder);

        void b(SurfaceView surfaceView);

        void b(TextureView textureView);

        void b(com.smartdigimkt.q4.g gVar);
    }

    boolean B();

    int D();

    com.smartdigimkt.m4.g E();

    long F();

    @Nullable
    e G();

    @Nullable
    g a();

    void a(int i2);

    void a(int i2, long j2);

    void a(long j2);

    void a(@Nullable v vVar);

    void a(c cVar);

    void a(boolean z);

    v b();

    void b(c cVar);

    void b(boolean z);

    void c(int i2);

    void c(boolean z);

    boolean c();

    int d(int i2);

    boolean d();

    long e();

    int f();

    @Nullable
    Object g();

    long h();

    boolean i();

    int j();

    int k();

    int l();

    @Nullable
    com.smartdigimkt.w3.g m();

    int o();

    boolean p();

    void q();

    int r();

    void release();

    int s();

    void stop();

    int t();

    boolean u();

    f0 v();

    int w();

    long x();

    @Nullable
    Object y();

    e0 z();

    public static abstract class a implements c {
        @Deprecated
        public void a(e0 e0Var, @Nullable Object obj) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onLoadingChanged(boolean z) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onPlaybackParametersChanged(v vVar) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onPlayerError(com.smartdigimkt.w3.g gVar) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onPlayerStateChanged(boolean z, int i) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onPositionDiscontinuity(int i) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onRepeatModeChanged(int i) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onSeekProcessed() {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onTracksChanged(f0 f0Var, com.smartdigimkt.m4.g gVar) {
        }

        @Override // com.smartdigimkt.w3.w.c
        public void onTimelineChanged(e0 e0Var, @Nullable Object obj, int i) {
            a(e0Var, obj);
        }
    }
}
