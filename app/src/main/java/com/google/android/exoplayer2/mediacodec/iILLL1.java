package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class iILLL1 extends MediaCodec.Callback {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Handler f25836I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public long f25838ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HandlerThread f25839ILil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public MediaFormat f5445IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f5446Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public MediaFormat f5447L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IllegalStateException f5449lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public MediaCodec.CodecException f5451il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f25837IL1Iii = new Object();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C1907il f5444IL = new C1907il();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C1907il f25840Ilil = new C1907il();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ArrayDeque f5450lLi1LL = new ArrayDeque();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ArrayDeque f5448iILLL1 = new ArrayDeque();

    public int I1I() {
        synchronized (this.f25837IL1Iii) {
            try {
                int iIlil = -1;
                if (m5007L11I()) {
                    return -1;
                }
                m5011il();
                if (!this.f5444IL.m5012IL()) {
                    iIlil = this.f5444IL.Ilil();
                }
                return iIlil;
            } finally {
            }
        }
    }

    public final void ILL() {
        IllegalStateException illegalStateException = this.f5449lIiI;
        if (illegalStateException == null) {
            return;
        }
        this.f5449lIiI = null;
        throw illegalStateException;
    }

    public final void ILil(MediaFormat mediaFormat) {
        this.f25840Ilil.IL1Iii(-2);
        this.f5448iILLL1.add(mediaFormat);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m5003ILl(IllegalStateException illegalStateException) {
        synchronized (this.f25837IL1Iii) {
            this.f5449lIiI = illegalStateException;
        }
    }

    public void Ilil(final MediaCodec mediaCodec) {
        synchronized (this.f25837IL1Iii) {
            this.f25838ILL++;
            ((Handler) Util.castNonNull(this.f25836I1I)).post(new Runnable() { // from class: com.google.android.exoplayer2.mediacodec.l丨Li1LL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5452ill.m5009lIiI(mediaCodec);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m5004IL(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f25837IL1Iii) {
            try {
                if (m5007L11I()) {
                    return -1;
                }
                m5011il();
                if (this.f25840Ilil.m5012IL()) {
                    return -1;
                }
                int iIlil = this.f25840Ilil.Ilil();
                if (iIlil >= 0) {
                    Assertions.checkStateNotNull(this.f5445IiL);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f5450lLi1LL.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iIlil == -2) {
                    this.f5445IiL = (MediaFormat) this.f5448iILLL1.remove();
                }
                return iIlil;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m5005IiL(MediaCodec mediaCodec) {
        Assertions.checkState(this.f25836I1I == null);
        this.f25839ILil.start();
        Handler handler = new Handler(this.f25839ILil.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f25836I1I = handler;
    }

    public void Lil() {
        synchronized (this.f25837IL1Iii) {
            this.f5446Ll1 = true;
            this.f25839ILil.quit();
            m5010lLi1LL();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m5006Ll1() {
        MediaCodec.CodecException codecException = this.f5451il;
        if (codecException == null) {
            return;
        }
        this.f5451il = null;
        throw codecException;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m5007L11I() {
        return this.f25838ILL > 0 || this.f5446Ll1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public MediaFormat m5008iILLL1() {
        MediaFormat mediaFormat;
        synchronized (this.f25837IL1Iii) {
            try {
                mediaFormat = this.f5445IiL;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m5009lIiI(MediaCodec mediaCodec) {
        synchronized (this.f25837IL1Iii) {
            try {
                if (this.f5446Ll1) {
                    return;
                }
                long j = this.f25838ILL - 1;
                this.f25838ILL = j;
                if (j > 0) {
                    return;
                }
                if (j < 0) {
                    m5003ILl(new IllegalStateException());
                    return;
                }
                m5010lLi1LL();
                if (mediaCodec != null) {
                    try {
                        try {
                            mediaCodec.start();
                        } catch (Exception e) {
                            m5003ILl(new IllegalStateException(e));
                        }
                    } catch (IllegalStateException e2) {
                        m5003ILl(e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m5010lLi1LL() {
        if (!this.f5448iILLL1.isEmpty()) {
            this.f5447L11I = (MediaFormat) this.f5448iILLL1.getLast();
        }
        this.f5444IL.ILil();
        this.f25840Ilil.ILil();
        this.f5450lLi1LL.clear();
        this.f5448iILLL1.clear();
        this.f5451il = null;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f25837IL1Iii) {
            this.f5451il = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f25837IL1Iii) {
            this.f5444IL.IL1Iii(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f25837IL1Iii) {
            try {
                MediaFormat mediaFormat = this.f5447L11I;
                if (mediaFormat != null) {
                    ILil(mediaFormat);
                    this.f5447L11I = null;
                }
                this.f25840Ilil.IL1Iii(i);
                this.f5450lLi1LL.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f25837IL1Iii) {
            ILil(mediaFormat);
            this.f5447L11I = null;
        }
    }

    public iILLL1(HandlerThread handlerThread) {
        this.f25839ILil = handlerThread;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m5011il() {
        ILL();
        m5006Ll1();
    }
}
