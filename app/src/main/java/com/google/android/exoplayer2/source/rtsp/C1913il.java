package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C1913il implements RtpDataChannel.Factory {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f26089IL1Iii;

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    public RtpDataChannel createAndOpenDataChannel(int i) throws IOException {
        L11I l11i = new L11I(this.f26089IL1Iii);
        L11I l11i2 = new L11I(this.f26089IL1Iii);
        try {
            l11i.open(RtpUtils.getIncomingRtpDataSpec(0));
            int localPort = l11i.getLocalPort();
            boolean z = localPort % 2 == 0;
            l11i2.open(RtpUtils.getIncomingRtpDataSpec(z ? localPort + 1 : localPort - 1));
            if (z) {
                l11i.IL1Iii(l11i2);
                return l11i;
            }
            l11i2.IL1Iii(l11i);
            return l11i2;
        } catch (IOException e) {
            DataSourceUtil.closeQuietly(l11i);
            DataSourceUtil.closeQuietly(l11i2);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    public RtpDataChannel.Factory createFallbackDataChannelFactory() {
        return new IiL(this.f26089IL1Iii);
    }

    public C1913il(long j) {
        this.f26089IL1Iii = j;
    }
}
