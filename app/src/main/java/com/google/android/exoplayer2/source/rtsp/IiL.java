package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IiL implements RtpDataChannel.Factory {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f26042IL1Iii;

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    public /* synthetic */ RtpDataChannel.Factory createFallbackDataChannelFactory() {
        return p142iLl.IL1Iii.IL1Iii(this);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    public RtpDataChannel createAndOpenDataChannel(int i) {
        iILLL1 iilll1 = new iILLL1(this.f26042IL1Iii);
        iilll1.open(RtpUtils.getIncomingRtpDataSpec(i * 2));
        return iilll1;
    }

    public IiL(long j) {
        this.f26042IL1Iii = j;
    }
}
