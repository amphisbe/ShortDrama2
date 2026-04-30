package com.smartdigimkt.z3;

import android.media.MediaCodec;
import androidx.media3.decoder.I1I;
import com.smartdigimkt.p4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class b {
    public byte[] a;
    public byte[] b;
    public int c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    private final MediaCodec.CryptoInfo i;
    private final C0919b j;

    /* JADX INFO: renamed from: com.smartdigimkt.z3.b$b, reason: collision with other inner class name */
    public static final class C0919b {
        private final MediaCodec.CryptoInfo a;
        private final MediaCodec.CryptoInfo.Pattern b;

        private C0919b(MediaCodec.CryptoInfo cryptoInfo) {
            this.a = cryptoInfo;
            this.b = I1I.IL1Iii(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2) {
            this.b.set(i, i2);
            this.a.setPattern(this.b);
        }
    }

    public void a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f = i;
        this.d = iArr;
        this.e = iArr2;
        this.b = bArr;
        this.a = bArr2;
        this.c = i2;
        this.g = i3;
        this.h = i4;
        if (f0.a >= 16) {
            c();
        }
    }

    private MediaCodec.CryptoInfo b() {
        return new MediaCodec.CryptoInfo();
    }

    private void c() {
        MediaCodec.CryptoInfo cryptoInfo = this.i;
        cryptoInfo.numSubSamples = this.f;
        cryptoInfo.numBytesOfClearData = this.d;
        cryptoInfo.numBytesOfEncryptedData = this.e;
        cryptoInfo.key = this.b;
        cryptoInfo.iv = this.a;
        cryptoInfo.mode = this.c;
        if (f0.a >= 24) {
            this.j.a(this.g, this.h);
        }
    }

    public b() {
        MediaCodec.CryptoInfo cryptoInfoB;
        int i = f0.a;
        byte b = 0;
        if (i >= 16) {
            cryptoInfoB = b();
        } else {
            cryptoInfoB = null;
        }
        this.i = cryptoInfoB;
        this.j = i >= 24 ? new C0919b(cryptoInfoB) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.i;
    }
}
