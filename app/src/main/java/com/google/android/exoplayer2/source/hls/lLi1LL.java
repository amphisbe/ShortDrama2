package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lLi1LL implements SampleStream {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f5718L11 = -1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f5719ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final HlsSampleStreamWrapper f5720;

    public void I1I() {
        if (this.f5718L11 != -1) {
            this.f5720.m5127I1L11L(this.f5719ill);
            this.f5718L11 = -1;
        }
    }

    public void IL1Iii() {
        Assertions.checkArgument(this.f5718L11 == -1);
        this.f5718L11 = this.f5720.m5132IL(this.f5719ill);
    }

    public final boolean ILil() {
        int i = this.f5718L11;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
        if (this.f5718L11 != -3) {
            return ILil() && this.f5720.I11L(this.f5718L11);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws SampleQueueMappingException {
        int i = this.f5718L11;
        if (i == -2) {
            throw new SampleQueueMappingException(this.f5720.getTrackGroups().get(this.f5719ill).getFormat(0).sampleMimeType);
        }
        if (i == -1) {
            this.f5720.m51541();
        } else if (i != -3) {
            this.f5720.m5140LlLLL(i);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        if (this.f5718L11 == -3) {
            decoderInputBuffer.addFlag(4);
            return -4;
        }
        if (ILil()) {
            return this.f5720.m5150iILLl(this.f5718L11, formatHolder, decoderInputBuffer, i);
        }
        return -3;
    }

    public lLi1LL(HlsSampleStreamWrapper hlsSampleStreamWrapper, int i) {
        this.f5720 = hlsSampleStreamWrapper;
        this.f5719ill = i;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long j) {
        if (ILil()) {
            return this.f5720.m5141iI1iI(this.f5718L11, j);
        }
        return 0;
    }
}
