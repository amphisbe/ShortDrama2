package com.smartdigimkt.u0;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class a {
    private String a;
    private MediaPlayer b;
    private volatile boolean c;
    private volatile MediaPlayer.OnPreparedListener e;
    Object f = new Object();
    private volatile boolean d = false;

    /* JADX INFO: renamed from: com.smartdigimkt.u0.a$a, reason: collision with other inner class name */
    public class C0892a implements MediaPlayer.OnPreparedListener {
        public C0892a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            synchronized (a.this.f) {
                try {
                    a.this.d = true;
                    if (a.this.e != null) {
                        a.this.e.onPrepared(mediaPlayer);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        boolean z;
        synchronized (this.f) {
            z = this.c;
        }
        return z;
    }

    public boolean d() {
        boolean z;
        synchronized (this.f) {
            z = this.d;
        }
        return z;
    }

    public void a(MediaPlayer mediaPlayer, String str) {
        this.b = mediaPlayer;
        this.a = str;
        this.c = true;
        this.b.setOnPreparedListener(new C0892a());
        try {
            this.b.prepareAsync();
        } catch (Throwable unused) {
        }
    }

    public void a(MediaPlayer.OnPreparedListener onPreparedListener) {
        synchronized (this.f) {
            this.e = onPreparedListener;
        }
    }

    public MediaPlayer a() {
        return this.b;
    }
}
