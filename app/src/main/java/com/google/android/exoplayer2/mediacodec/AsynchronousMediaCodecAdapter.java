package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.util.TraceUtil;
import java.nio.ByteBuffer;
import p016IiL.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f25810I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaCodec f25811IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f25812ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f25813Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f5428IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Surface f5429IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f5430iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f5431lLi1LL;

    public static final class Factory implements MediaCodecAdapter.Factory {
        private final lL callbackThreadSupplier;
        private final boolean enableImmediateCodecStartAfterFlush;
        private final lL queueingThreadSupplier;
        private final boolean synchronizeCodecInteractionsWithQueueing;

        public Factory(final int i, boolean z, boolean z2) {
            this(new lL() { // from class: com.google.android.exoplayer2.mediacodec.ILil
                @Override // p016IiL.lL
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.IL1Iii(i);
                }
            }, new lL() { // from class: com.google.android.exoplayer2.mediacodec.I1I
                @Override // p016IiL.lL
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.ILil(i);
                }
            }, z, z2);
        }

        @VisibleForTesting
        public Factory(lL lLVar, lL lLVar2, boolean z, boolean z2) {
            this.callbackThreadSupplier = lLVar;
            this.queueingThreadSupplier = lLVar2;
            this.synchronizeCodecInteractionsWithQueueing = z;
            this.enableImmediateCodecStartAfterFlush = z2;
        }

        public static /* synthetic */ HandlerThread IL1Iii(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.Ilil(i));
        }

        public static /* synthetic */ HandlerThread ILil(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m4984lLi1LL(i));
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory
        public AsynchronousMediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration configuration) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            String str = configuration.codecInfo.name;
            AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter = null;
            try {
                String strValueOf = String.valueOf(str);
                TraceUtil.beginSection(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter2 = new AsynchronousMediaCodecAdapter(mediaCodecCreateByCodecName, (HandlerThread) this.callbackThreadSupplier.get(), (HandlerThread) this.queueingThreadSupplier.get(), this.synchronizeCodecInteractionsWithQueueing, this.enableImmediateCodecStartAfterFlush);
                    try {
                        TraceUtil.endSection();
                        try {
                            asynchronousMediaCodecAdapter2.m4985IiL(configuration.mediaFormat, configuration.surface, configuration.crypto, configuration.flags, configuration.createInputSurface);
                            return asynchronousMediaCodecAdapter2;
                        } catch (Exception e) {
                            e = e;
                            asynchronousMediaCodecAdapter2 = asynchronousMediaCodecAdapter2;
                            exc = e;
                            asynchronousMediaCodecAdapter = asynchronousMediaCodecAdapter2;
                            if (asynchronousMediaCodecAdapter != null) {
                                asynchronousMediaCodecAdapter.release();
                                throw exc;
                            }
                            if (mediaCodecCreateByCodecName == null) {
                                throw exc;
                            }
                            mediaCodecCreateByCodecName.release();
                            throw exc;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    exc = e3;
                }
            } catch (Exception e4) {
                exc = e4;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void release() {
        try {
            if (this.f5430iILLL1 == 1) {
                this.f25810I1I.LlLI1();
                this.f25812ILil.Lil();
            }
            this.f5430iILLL1 = 2;
            Surface surface = this.f5429IiL;
            if (surface != null) {
                surface.release();
            }
            if (this.f5431lLi1LL) {
                return;
            }
            this.f25811IL1Iii.release();
            this.f5431lLi1LL = true;
        } catch (Throwable th) {
            Surface surface2 = this.f5429IiL;
            if (surface2 != null) {
                surface2.release();
            }
            if (!this.f5431lLi1LL) {
                this.f25811IL1Iii.release();
                this.f5431lLi1LL = true;
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i, boolean z) {
        this.f25811IL1Iii.releaseOutputBuffer(i, z);
    }

    public AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.f25811IL1Iii = mediaCodec;
        this.f25812ILil = new iILLL1(handlerThread);
        this.f25810I1I = new IL(mediaCodec, handlerThread2);
        this.f5428IL = z;
        this.f25813Ilil = z2;
        this.f5430iILLL1 = 0;
    }

    public static String Ilil(int i) {
        return m4983iILLL1(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m4983iILLL1(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m4984lLi1LL(int i) {
        return m4983iILLL1(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4985IiL(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i, boolean z) {
        this.f25812ILil.m5005IiL(this.f25811IL1Iii);
        TraceUtil.beginSection("configureCodec");
        this.f25811IL1Iii.configure(mediaFormat, surface, mediaCrypto, i);
        TraceUtil.endSection();
        if (z) {
            this.f5429IiL = this.f25811IL1Iii.createInputSurface();
        }
        this.f25810I1I.m4995llL1ii();
        TraceUtil.beginSection("startCodec");
        this.f25811IL1Iii.start();
        TraceUtil.endSection();
        this.f5430iILLL1 = 1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m4986L11I() {
        if (this.f5428IL) {
            try {
                this.f25810I1I.m4994lIlii();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public int dequeueInputBufferIndex() {
        return this.f25812ILil.I1I();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        return this.f25812ILil.m5004IL(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f25810I1I.m4991L11I();
        this.f25811IL1Iii.flush();
        if (!this.f25813Ilil) {
            this.f25812ILil.Ilil(this.f25811IL1Iii);
        } else {
            this.f25812ILil.Ilil(null);
            this.f25811IL1Iii.start();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public ByteBuffer getInputBuffer(int i) {
        return this.f25811IL1Iii.getInputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public Surface getInputSurface() {
        return this.f5429IiL;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public ByteBuffer getOutputBuffer(int i) {
        return this.f25811IL1Iii.getOutputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public MediaFormat getOutputFormat() {
        return this.f25812ILil.m5008iILLL1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.f25810I1I.m4993lIiI(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void queueSecureInputBuffer(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.f25810I1I.m4988ILl(i, i2, cryptoInfo, j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i, long j) {
        this.f25811IL1Iii.releaseOutputBuffer(i, j);
    }

    public static /* synthetic */ void IL1Iii(AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j, long j2) {
        asynchronousMediaCodecAdapter.getClass();
        onFrameRenderedListener.onFrameRendered(asynchronousMediaCodecAdapter, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setOnFrameRenderedListener(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        m4986L11I();
        this.f25811IL1Iii.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.IL1Iii
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                AsynchronousMediaCodecAdapter.IL1Iii(this.f25814IL1Iii, onFrameRenderedListener, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setOutputSurface(Surface surface) {
        m4986L11I();
        this.f25811IL1Iii.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setParameters(Bundle bundle) {
        m4986L11I();
        this.f25811IL1Iii.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i) {
        m4986L11I();
        this.f25811IL1Iii.setVideoScalingMode(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void signalEndOfInputStream() {
        m4986L11I();
        this.f25811IL1Iii.signalEndOfInputStream();
    }
}
