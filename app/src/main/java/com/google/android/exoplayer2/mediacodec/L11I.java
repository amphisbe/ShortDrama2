package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25828I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public long f25829IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f25830ILil;

    public void I1I() {
        this.f25829IL1Iii = 0L;
        this.f25830ILil = 0L;
        this.f25828I1I = false;
    }

    public final long IL1Iii(long j) {
        return this.f25829IL1Iii + Math.max(0L, ((this.f25830ILil - 529) * 1000000) / j);
    }

    public long ILil(Format format) {
        return IL1Iii(format.sampleRate);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m5001IL(Format format, DecoderInputBuffer decoderInputBuffer) {
        if (this.f25830ILil == 0) {
            this.f25829IL1Iii = decoderInputBuffer.timeUs;
        }
        if (this.f25828I1I) {
            return decoderInputBuffer.timeUs;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.data);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer.get(i2) & 255);
        }
        int mpegAudioFrameSampleCount = MpegAudioUtil.parseMpegAudioFrameSampleCount(i);
        if (mpegAudioFrameSampleCount != -1) {
            long jIL1Iii = IL1Iii(format.sampleRate);
            this.f25830ILil += (long) mpegAudioFrameSampleCount;
            return jIL1Iii;
        }
        this.f25828I1I = true;
        this.f25830ILil = 0L;
        this.f25829IL1Iii = decoderInputBuffer.timeUs;
        Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return decoderInputBuffer.timeUs;
    }
}
