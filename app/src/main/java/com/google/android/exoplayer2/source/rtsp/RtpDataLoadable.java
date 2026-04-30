package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class RtpDataLoadable implements Loader.Loadable {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final EventListener f26049I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26050IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final I1I f26051ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ExtractorOutput f5778IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public volatile boolean f5779IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public p142iLl.I1I f5781iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final RtpDataChannel.Factory f5782lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public volatile long f5783il;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Handler f26052Ilil = Util.createHandlerForCurrentLooper();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public volatile long f5780L11I = -9223372036854775807L;

    public interface EventListener {
        void onTransportReady(String str, RtpDataChannel rtpDataChannel);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f5779IiL = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() {
        final RtpDataChannel rtpDataChannelCreateAndOpenDataChannel = null;
        try {
            rtpDataChannelCreateAndOpenDataChannel = this.f5782lLi1LL.createAndOpenDataChannel(this.f26050IL1Iii);
            final String transport = rtpDataChannelCreateAndOpenDataChannel.getTransport();
            this.f26052Ilil.post(new Runnable() { // from class: i丨丨Ll.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16633ill.f26049I1I.onTransportReady(transport, rtpDataChannelCreateAndOpenDataChannel);
                }
            });
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput((DataReader) Assertions.checkNotNull(rtpDataChannelCreateAndOpenDataChannel), 0L, -1L);
            p142iLl.I1I i1i = new p142iLl.I1I(this.f26051ILil.f26023IL1Iii, this.f26050IL1Iii);
            this.f5781iILLL1 = i1i;
            i1i.init(this.f5778IL);
            while (!this.f5779IiL) {
                if (this.f5780L11I != -9223372036854775807L) {
                    this.f5781iILLL1.seek(this.f5783il, this.f5780L11I);
                    this.f5780L11I = -9223372036854775807L;
                }
                if (this.f5781iILLL1.read(defaultExtractorInput, new PositionHolder()) == -1) {
                    break;
                }
            }
            DataSourceUtil.closeQuietly(rtpDataChannelCreateAndOpenDataChannel);
        } catch (Throwable th) {
            DataSourceUtil.closeQuietly(rtpDataChannelCreateAndOpenDataChannel);
            throw th;
        }
    }

    public void I1I(long j, long j2) {
        this.f5780L11I = j;
        this.f5783il = j2;
    }

    public void ILil() {
        ((p142iLl.I1I) Assertions.checkNotNull(this.f5781iILLL1)).I1I();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5208IL(int i) {
        if (((p142iLl.I1I) Assertions.checkNotNull(this.f5781iILLL1)).ILil()) {
            return;
        }
        this.f5781iILLL1.m11144IL(i);
    }

    public RtpDataLoadable(int i, I1I i1i, EventListener eventListener, ExtractorOutput extractorOutput, RtpDataChannel.Factory factory) {
        this.f26050IL1Iii = i;
        this.f26051ILil = i1i;
        this.f26049I1I = eventListener;
        this.f5778IL = extractorOutput;
        this.f5782lLi1LL = factory;
    }

    public void Ilil(long j) {
        if (j != -9223372036854775807L && !((p142iLl.I1I) Assertions.checkNotNull(this.f5781iILLL1)).ILil()) {
            this.f5781iILLL1.Ilil(j);
        }
    }
}
