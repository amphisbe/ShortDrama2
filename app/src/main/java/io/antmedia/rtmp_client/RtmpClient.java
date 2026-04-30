package io.antmedia.rtmp_client;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class RtmpClient {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public long f30676IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f30677ILil = 10000;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f30675I1I = 10000;

    public static class RtmpIOException extends IOException {
        public static final int CONNECTION_LOST = -14;
        public static final int DNS_NOT_REACHABLE = -6;
        public static final int HANDSHAKE_CONNECT_FAIL = -11;
        public static final int HANDSHAKE_FAIL = -12;
        public static final int NO_SSL_TLS_SUPP = -10;
        public static final int OPEN_ALLOC = -2;
        public static final int OPEN_CONNECT_STREAM = -3;
        public static final int RTMP_AMF_ENCODE_FAIL = -21;
        public static final int RTMP_CONNECT_FAIL = -13;
        public static final int RTMP_GENERIC_ERROR = -26;
        public static final int RTMP_IGNORED = -25;
        public static final int RTMP_KEYFRAME_TS_MISMATCH = -15;
        public static final int RTMP_MEM_ALLOC_FAIL = -17;
        public static final int RTMP_PACKET_TOO_SMALL = -19;
        public static final int RTMP_READ_CORRUPT_STREAM = -16;
        public static final int RTMP_SANITY_FAIL = -27;
        public static final int RTMP_SEND_PACKET_FAIL = -20;
        public static final int RTMP_STREAM_BAD_DATASIZE = -18;
        public static final int SOCKET_CONNECT_FAIL = -7;
        public static final int SOCKET_CREATE_FAIL = -9;
        public static final int SOCKS_NEGOTIATION_FAIL = -8;
        public static final int UNKNOWN_RTMP_AMF_TYPE = -5;
        public static final int UNKNOWN_RTMP_OPTION = -4;
        public static final int URL_INCORRECT_PORT = -24;
        public static final int URL_MISSING_HOSTNAME = -23;
        public static final int URL_MISSING_PROTOCOL = -22;
        public final int errorCode;

        public RtmpIOException(int i) {
            super("RTMP error: " + i);
            this.errorCode = i;
        }
    }

    private native long nativeAlloc();

    private native void nativeClose(long j);

    private native int nativeOpen(String str, boolean z, long j, int i, int i2);

    private native int nativeRead(byte[] bArr, int i, int i2, long j) throws IllegalStateException;

    static {
        System.loadLibrary("rtmp-jni");
    }

    public int I1I(byte[] bArr, int i, int i2) throws RtmpIOException {
        int iNativeRead = nativeRead(bArr, i, i2, this.f30676IL1Iii);
        if (iNativeRead >= 0 || iNativeRead == -1) {
            return iNativeRead;
        }
        throw new RtmpIOException(iNativeRead);
    }

    public void IL1Iii() {
        nativeClose(this.f30676IL1Iii);
        this.f30676IL1Iii = 0L;
    }

    public void ILil(String str, boolean z) throws RtmpIOException {
        long jNativeAlloc = nativeAlloc();
        this.f30676IL1Iii = jNativeAlloc;
        if (jNativeAlloc != 0) {
            int iNativeOpen = nativeOpen(str, z, jNativeAlloc, this.f30677ILil, this.f30675I1I);
            if (iNativeOpen == 0) {
                return;
            }
            this.f30676IL1Iii = 0L;
            throw new RtmpIOException(iNativeOpen);
        }
        throw new RtmpIOException(-2);
    }
}
