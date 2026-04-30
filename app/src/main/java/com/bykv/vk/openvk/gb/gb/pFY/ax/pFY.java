package com.bykv.vk.openvk.gb.gb.pFY.ax;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY extends com.bykv.vk.openvk.gb.gb.pFY.ax.gb {
    private volatile boolean Czi;
    private final gb ax;
    private final Object cHk;
    private com.bykv.vk.openvk.gb.gb.pFY.gb.gb gq;
    private Surface jK;
    private final MediaPlayer pFY;

    public static class gb implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<pFY> gb;

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    return pfy.gb(i, i2);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    return pfy.pFY(i, i2);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    pfy.gb(i);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    pfy.ax();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    pfy.pFY();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    pfy.gq();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                pFY pfy = this.gb.get();
                if (pfy != null) {
                    pfy.gb(i, i2, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }

        public gb(pFY pfy) {
            this.gb = new WeakReference<>(pfy);
        }
    }

    private void gb(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.bykv.vk.openvk.gb.gb.gb.ax.gb(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable unused) {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused2) {
        }
    }

    private void YM() {
        com.bykv.vk.openvk.gb.gb.pFY.gb.gb gbVar = this.gq;
        if (gbVar != null) {
            try {
                gbVar.close();
            } catch (Throwable unused) {
            }
            this.gq = null;
        }
    }

    private void ZMn() {
        this.pFY.setOnPreparedListener(this.ax);
        this.pFY.setOnBufferingUpdateListener(this.ax);
        this.pFY.setOnCompletionListener(this.ax);
        this.pFY.setOnSeekCompleteListener(this.ax);
        this.pFY.setOnVideoSizeChangedListener(this.ax);
        this.pFY.setOnErrorListener(this.ax);
        this.pFY.setOnInfoListener(this.ax);
    }

    private void fw() {
        try {
            Surface surface = this.jK;
            if (surface != null) {
                surface.release();
                this.jK = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void Czi() throws Throwable {
        this.pFY.stop();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void Db() throws Throwable {
        try {
            this.pFY.reset();
        } catch (Throwable unused) {
        }
        YM();
        gb();
        ZMn();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public long Is() {
        try {
            return this.pFY.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public long LQ() {
        try {
            return this.pFY.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void Ofk() throws Throwable {
        this.pFY.pause();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void Rct() throws Throwable {
        synchronized (this.cHk) {
            try {
                if (!this.Czi) {
                    this.pFY.release();
                    this.Czi = true;
                    fw();
                    YM();
                    gb();
                    ZMn();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void ax(boolean z) throws Throwable {
        this.pFY.setLooping(z);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void cHk() throws Throwable {
        this.pFY.start();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gq(boolean z) throws Throwable {
        MediaPlayer mediaPlayer = this.pFY;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void id() {
        MediaPlayer mediaPlayer = this.pFY;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public PlaybackParams jK() throws IllegalStateException {
        return this.pFY.getPlaybackParams();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public int kf() {
        MediaPlayer mediaPlayer = this.pFY;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void pFY(boolean z) throws Throwable {
        this.pFY.setScreenOnWhilePlaying(z);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public int pn() {
        MediaPlayer mediaPlayer = this.pFY;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    public pFY() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.cHk = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.pFY = mediaPlayer;
        }
        gb(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.ax = new gb(this);
        ZMn();
    }

    public void finalize() throws Throwable {
        super.finalize();
        fw();
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gb(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.cHk) {
            try {
                if (!this.Czi && surfaceHolder != null && surfaceHolder.getSurface() != null && this.gb) {
                    this.pFY.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gb(Surface surface) {
        fw();
        this.jK = surface;
        this.pFY.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    @RequiresApi(api = 23)
    public void gb(com.bykv.vk.openvk.gb.gb.gb.pFY pfy) throws Throwable {
        this.pFY.setPlaybackParams(this.pFY.getPlaybackParams().setSpeed(pfy.gb()));
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gb(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.pFY.setDataSource(uri.getPath());
        } else {
            this.pFY.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gb(FileDescriptor fileDescriptor) throws Throwable {
        this.pFY.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    @RequiresApi(api = 23)
    public synchronized void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        this.gq = com.bykv.vk.openvk.gb.gb.pFY.gb.gb.gb(com.bykv.vk.openvk.gb.gb.gb.ax.gb(), axVar);
        com.bykv.vk.openvk.gb.gb.pFY.gb.pFY.ax.gb(axVar);
        this.pFY.setDataSource(this.gq);
    }

    @Override // com.bykv.vk.openvk.gb.gb.pFY.ax.ax
    public void gb(long j, int i) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            this.pFY.seekTo((int) j);
            return;
        }
        if (i == 0) {
            this.pFY.seekTo((int) j, 0);
            return;
        }
        if (i == 1) {
            this.pFY.seekTo((int) j, 1);
            return;
        }
        if (i == 2) {
            this.pFY.seekTo((int) j, 2);
        } else if (i == 3) {
            this.pFY.seekTo((int) j, 3);
        } else {
            this.pFY.seekTo((int) j);
        }
    }
}
