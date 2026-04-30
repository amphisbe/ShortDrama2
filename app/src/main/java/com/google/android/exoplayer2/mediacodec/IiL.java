package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IiL extends DecoderInputBuffer {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f5440L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public long f5441ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f5442;

    public IiL() {
        super(2);
        this.f5440L11 = 32;
    }

    public long I1I() {
        return this.timeUs;
    }

    public int Ilil() {
        return this.f5442;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m4998IL() {
        return this.f5441ill;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m4999iILLL1(int i) {
        Assertions.checkArgument(i > 0);
        this.f5440L11 = i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m5000lLi1LL() {
        return this.f5442 > 0;
    }

    public boolean IL1Iii(DecoderInputBuffer decoderInputBuffer) {
        Assertions.checkArgument(!decoderInputBuffer.isEncrypted());
        Assertions.checkArgument(!decoderInputBuffer.hasSupplementalData());
        Assertions.checkArgument(!decoderInputBuffer.isEndOfStream());
        if (!ILil(decoderInputBuffer)) {
            return false;
        }
        int i = this.f5442;
        this.f5442 = i + 1;
        if (i == 0) {
            this.timeUs = decoderInputBuffer.timeUs;
            if (decoderInputBuffer.isKeyFrame()) {
                setFlags(1);
            }
        }
        if (decoderInputBuffer.isDecodeOnly()) {
            setFlags(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = decoderInputBuffer.data;
        if (byteBuffer != null) {
            ensureSpaceForWrite(byteBuffer.remaining());
            this.data.put(byteBuffer);
        }
        this.f5441ill = decoderInputBuffer.timeUs;
        return true;
    }

    public final boolean ILil(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m5000lLi1LL()) {
            return true;
        }
        if (this.f5442 >= this.f5440L11 || decoderInputBuffer.isDecodeOnly() != isDecodeOnly()) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.data;
        if (byteBuffer2 == null || (byteBuffer = this.data) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, com.google.android.exoplayer2.decoder.Buffer
    public void clear() {
        super.clear();
        this.f5442 = 0;
    }
}
