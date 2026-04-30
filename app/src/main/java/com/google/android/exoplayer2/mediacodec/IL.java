package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.L11I;
import androidx.media3.exoplayer.mediacodec.iILLL1;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Handler f25816I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaCodec f25817IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HandlerThread f25818ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final ConditionVariable f25819Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final AtomicReference f5436IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f5437lLi1LL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final ArrayDeque f5435iILLL1 = new ArrayDeque();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final Object f5434IiL = new Object();

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.I丨L$IL1Iii */
    public class IL1Iii extends Handler {
        public IL1Iii(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            IL.this.m4996lLi1LL(message);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.I丨L$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f25821I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f25822IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f25823ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f25824Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final MediaCodec.CryptoInfo f5438IL = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f5439lLi1LL;

        public void IL1Iii(int i, int i2, int i3, long j, int i4) {
            this.f25822IL1Iii = i;
            this.f25823ILil = i2;
            this.f25821I1I = i3;
            this.f25824Ilil = j;
            this.f5439lLi1LL = i4;
        }
    }

    public IL(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new ConditionVariable());
    }

    public IL(MediaCodec mediaCodec, HandlerThread handlerThread, ConditionVariable conditionVariable) {
        this.f25817IL1Iii = mediaCodec;
        this.f25818ILil = handlerThread;
        this.f25819Ilil = conditionVariable;
        this.f5436IL = new AtomicReference();
    }

    public static void I1I(CryptoInfo cryptoInfo, MediaCodec.CryptoInfo cryptoInfo2) {
        cryptoInfo2.numSubSamples = cryptoInfo.numSubSamples;
        cryptoInfo2.numBytesOfClearData = Ilil(cryptoInfo.numBytesOfClearData, cryptoInfo2.numBytesOfClearData);
        cryptoInfo2.numBytesOfEncryptedData = Ilil(cryptoInfo.numBytesOfEncryptedData, cryptoInfo2.numBytesOfEncryptedData);
        cryptoInfo2.key = (byte[]) Assertions.checkNotNull(m4987IL(cryptoInfo.key, cryptoInfo2.key));
        cryptoInfo2.iv = (byte[]) Assertions.checkNotNull(m4987IL(cryptoInfo.iv, cryptoInfo2.iv));
        cryptoInfo2.mode = cryptoInfo.mode;
        if (Util.SDK_INT >= 24) {
            iILLL1.IL1Iii();
            cryptoInfo2.setPattern(androidx.media3.decoder.I1I.IL1Iii(cryptoInfo.encryptedBlocks, cryptoInfo.clearBlocks));
        }
    }

    public static ILil ILL() {
        ArrayDeque arrayDeque = f5435iILLL1;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new ILil();
                }
                return (ILil) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int[] Ilil(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static byte[] m4987IL(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static void Lil(ILil iLil) {
        ArrayDeque arrayDeque = f5435iILLL1;
        synchronized (arrayDeque) {
            arrayDeque.add(iLil);
        }
    }

    public final void ILil() throws InterruptedException {
        this.f25819Ilil.close();
        ((Handler) Assertions.checkNotNull(this.f25816I1I)).obtainMessage(2).sendToTarget();
        this.f25819Ilil.block();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4989IiL(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            synchronized (f5434IiL) {
                this.f25817IL1Iii.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            L11I.IL1Iii(this.f5436IL, null, e);
        }
    }

    public void LlLI1() {
        if (this.f5437lLi1LL) {
            m4991L11I();
            this.f25818ILil.quit();
        }
        this.f5437lLi1LL = false;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4990Ll1() {
        RuntimeException runtimeException = (RuntimeException) this.f5436IL.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m4991L11I() {
        if (this.f5437lLi1LL) {
            try {
                m4997il();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m4992iILLL1(int i, int i2, int i3, long j, int i4) {
        try {
            this.f25817IL1Iii.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            L11I.IL1Iii(this.f5436IL, null, e);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m4995llL1ii() {
        if (this.f5437lLi1LL) {
            return;
        }
        this.f25818ILil.start();
        this.f25816I1I = new IL1Iii(this.f25818ILil.getLooper());
        this.f5437lLi1LL = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4996lLi1LL(android.os.Message r9) {
        /*
            r8 = this;
            int r2 = r9.what
            if (r2 == 0) goto L37
            r3 = 1
            if (r2 == r3) goto L22
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L1c
            java.util.concurrent.atomic.AtomicReference r2 = r8.f5436IL
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            int r1 = r9.what
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r3.<init>(r1)
            androidx.lifecycle.L11I.IL1Iii(r2, r4, r3)
            goto L4b
        L1c:
            com.google.android.exoplayer2.util.ConditionVariable r1 = r8.f25819Ilil
            r1.open()
            goto L4b
        L22:
            java.lang.Object r1 = r9.obj
            r7 = r1
            com.google.android.exoplayer2.mediacodec.I丨L$ILil r7 = (com.google.android.exoplayer2.mediacodec.IL.ILil) r7
            int r1 = r7.f25822IL1Iii
            int r2 = r7.f25823ILil
            android.media.MediaCodec$CryptoInfo r3 = r7.f5438IL
            long r4 = r7.f25824Ilil
            int r6 = r7.f5439lLi1LL
            r0 = r8
            r0.m4989IiL(r1, r2, r3, r4, r6)
        L35:
            r4 = r7
            goto L4b
        L37:
            java.lang.Object r0 = r9.obj
            r7 = r0
            com.google.android.exoplayer2.mediacodec.I丨L$ILil r7 = (com.google.android.exoplayer2.mediacodec.IL.ILil) r7
            int r1 = r7.f25822IL1Iii
            int r2 = r7.f25823ILil
            int r3 = r7.f25821I1I
            long r4 = r7.f25824Ilil
            int r6 = r7.f5439lLi1LL
            r0 = r8
            r0.m4992iILLL1(r1, r2, r3, r4, r6)
            goto L35
        L4b:
            if (r4 == 0) goto L50
            Lil(r4)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.IL.m4996lLi1LL(android.os.Message):void");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m4997il() throws InterruptedException {
        ((Handler) Assertions.checkNotNull(this.f25816I1I)).removeCallbacksAndMessages(null);
        ILil();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m4988ILl(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        m4990Ll1();
        ILil iLilILL = ILL();
        iLilILL.IL1Iii(i, i2, 0, j, i3);
        I1I(cryptoInfo, iLilILL.f5438IL);
        ((Handler) Util.castNonNull(this.f25816I1I)).obtainMessage(1, iLilILL).sendToTarget();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m4993lIiI(int i, int i2, int i3, long j, int i4) {
        m4990Ll1();
        ILil iLilILL = ILL();
        iLilILL.IL1Iii(i, i2, i3, j, i4);
        ((Handler) Util.castNonNull(this.f25816I1I)).obtainMessage(0, iLilILL).sendToTarget();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m4994lIlii() throws InterruptedException {
        ILil();
    }
}
