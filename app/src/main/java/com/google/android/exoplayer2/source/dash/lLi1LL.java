package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.dash.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lLi1LL implements SampleStream {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public EventStream f5642IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public long[] f5643L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f25953LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f5644LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Format f5646ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f5647lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EventMessageEncoder f5648 = new EventMessageEncoder();

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f5645iI1iI = -9223372036854775807L;

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() {
    }

    public void I1I(EventStream eventStream, boolean z) {
        int i = this.f25953LLL;
        long j = i == 0 ? -9223372036854775807L : this.f5643L11[i - 1];
        this.f5644LlIl = z;
        this.f5642IIiI = eventStream;
        long[] jArr = eventStream.presentationTimesUs;
        this.f5643L11 = jArr;
        long j2 = this.f5645iI1iI;
        if (j2 != -9223372036854775807L) {
            ILil(j2);
        } else if (j != -9223372036854775807L) {
            this.f25953LLL = Util.binarySearchCeil(jArr, j, false, false);
        }
    }

    public String IL1Iii() {
        return this.f5642IIiI.id();
    }

    public void ILil(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f5643L11, j, true, false);
        this.f25953LLL = iBinarySearchCeil;
        if (!this.f5644LlIl || iBinarySearchCeil != this.f5643L11.length) {
            j = -9223372036854775807L;
        }
        this.f5645iI1iI = j;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        int i2 = this.f25953LLL;
        boolean z = i2 == this.f5643L11.length;
        if (z && !this.f5644LlIl) {
            decoderInputBuffer.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f5647lliiI1) {
            formatHolder.format = this.f5646ill;
            this.f5647lliiI1 = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        this.f25953LLL = i2 + 1;
        byte[] bArrEncode = this.f5648.encode(this.f5642IIiI.events[i2]);
        decoderInputBuffer.ensureSpaceForWrite(bArrEncode.length);
        decoderInputBuffer.data.put(bArrEncode);
        decoderInputBuffer.timeUs = this.f5643L11[i2];
        decoderInputBuffer.setFlags(1);
        return -4;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long j) {
        int iMax = Math.max(this.f25953LLL, Util.binarySearchCeil(this.f5643L11, j, true, false));
        int i = iMax - this.f25953LLL;
        this.f25953LLL = iMax;
        return i;
    }

    public lLi1LL(EventStream eventStream, Format format, boolean z) {
        this.f5646ill = format;
        this.f5642IIiI = eventStream;
        this.f5643L11 = eventStream.presentationTimesUs;
        I1I(eventStream, z);
    }
}
