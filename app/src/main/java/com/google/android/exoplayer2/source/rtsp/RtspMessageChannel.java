package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.exoplayer.rtsp.ILL;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class RtspMessageChannel implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final Charset f26064LLL = p016IiL.lLi1LL.f21440I1I;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Socket f5801IIiI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lLi1LL f5803LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MessageListener f5804ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public volatile boolean f5805lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Loader f5806 = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Map f5802L11 = Collections.synchronizedMap(new HashMap());

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f26065I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26066IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26067ILil = 1;

        public final ImmutableList ILil(byte[] bArr) {
            Assertions.checkArgument(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f26064LLL);
            this.f26066IL1Iii.add(str);
            int i = this.f26067ILil;
            if (i == 1) {
                if (!RtspMessageUtil.Ilil(str)) {
                    return null;
                }
                this.f26067ILil = 2;
                return null;
            }
            if (i != 2) {
                throw new IllegalStateException();
            }
            long jM5260lLi1LL = RtspMessageUtil.m5260lLi1LL(str);
            if (jM5260lLi1LL != -1) {
                this.f26065I1I = jM5260lLi1LL;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f26065I1I > 0) {
                this.f26067ILil = 3;
                return null;
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f26066IL1Iii);
            Ilil();
            return immutableListCopyOf;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static byte[] m5250IL(byte b, DataInputStream dataInputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {b, dataInputStream.readByte()};
            byteArrayOutputStream.write(bArr);
            while (true) {
                if (bArr[0] == 13 && bArr[1] == 10) {
                    return byteArrayOutputStream.toByteArray();
                }
                bArr[0] = bArr[1];
                byte b2 = dataInputStream.readByte();
                bArr[1] = b2;
                byteArrayOutputStream.write(b2);
            }
        }

        public final ImmutableList IL1Iii(byte[] bArr) {
            Assertions.checkState(this.f26067ILil == 3);
            if (bArr.length <= 0 || bArr[bArr.length - 1] != 10) {
                throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
            }
            this.f26066IL1Iii.add((bArr.length <= 1 || bArr[bArr.length + (-2)] != 13) ? new String(bArr, 0, bArr.length - 1, RtspMessageChannel.f26064LLL) : new String(bArr, 0, bArr.length - 2, RtspMessageChannel.f26064LLL));
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f26066IL1Iii);
            Ilil();
            return immutableListCopyOf;
        }

        public final void Ilil() {
            this.f26066IL1Iii.clear();
            this.f26067ILil = 1;
            this.f26065I1I = 0L;
        }

        public ImmutableList I1I(byte b, DataInputStream dataInputStream) throws IOException {
            boolean z;
            ImmutableList immutableListILil = ILil(m5250IL(b, dataInputStream));
            while (immutableListILil == null) {
                if (this.f26067ILil == 3) {
                    long j = this.f26065I1I;
                    if (j > 0) {
                        int iIlil = L11I.Ilil(j);
                        if (iIlil != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Assertions.checkState(z);
                        byte[] bArr = new byte[iIlil];
                        dataInputStream.readFully(bArr, 0, iIlil);
                        immutableListILil = IL1Iii(bArr);
                    } else {
                        throw new IllegalStateException("Expects a greater than zero Content-Length.");
                    }
                } else {
                    immutableListILil = ILil(m5250IL(dataInputStream.readByte(), dataInputStream));
                }
            }
            return immutableListILil;
        }
    }

    public final class ILil implements Loader.Callback {
        public ILil() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onLoadCanceled(IL il2, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void onLoadCompleted(IL il2, long j, long j2) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction onLoadError(IL il2, long j, long j2, IOException iOException, int i) {
            if (!RtspMessageChannel.this.f5805lliiI1) {
                RtspMessageChannel.this.f5804ill.onReceivingFailed(iOException);
            }
            return Loader.DONT_RETRY;
        }
    }

    public interface InterleavedBinaryDataListener {
        void onInterleavedBinaryDataReceived(byte[] bArr);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.RtspMessageChannel$I丨L, reason: invalid class name */
    public final class IL implements Loader.Loadable {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public volatile boolean f26068I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final DataInputStream f26069IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final I1I f26070ILil = new I1I();

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void cancelLoad() {
            this.f26068I1I = true;
        }

        public IL(InputStream inputStream) {
            this.f26069IL1Iii = new DataInputStream(inputStream);
        }

        public final void IL1Iii() throws IOException {
            int unsignedByte = this.f26069IL1Iii.readUnsignedByte();
            int unsignedShort = this.f26069IL1Iii.readUnsignedShort();
            byte[] bArr = new byte[unsignedShort];
            this.f26069IL1Iii.readFully(bArr, 0, unsignedShort);
            InterleavedBinaryDataListener interleavedBinaryDataListener = (InterleavedBinaryDataListener) RtspMessageChannel.this.f5802L11.get(Integer.valueOf(unsignedByte));
            if (interleavedBinaryDataListener == null || RtspMessageChannel.this.f5805lliiI1) {
                return;
            }
            interleavedBinaryDataListener.onInterleavedBinaryDataReceived(bArr);
        }

        public final void ILil(byte b) {
            if (RtspMessageChannel.this.f5805lliiI1) {
                return;
            }
            RtspMessageChannel.this.f5804ill.onRtspMessageReceived(this.f26070ILil.I1I(b, this.f26069IL1Iii));
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        public void load() throws IOException {
            while (!this.f26068I1I) {
                byte b = this.f26069IL1Iii.readByte();
                if (b == 36) {
                    IL1Iii();
                } else {
                    ILil(b);
                }
            }
        }
    }

    public interface MessageListener {
        void onReceivingFailed(Exception exc);

        void onRtspMessageReceived(List<String> list);

        void onSendingFailed(List<String> list, Exception exc);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.RtspMessageChannel$l丨Li1LL, reason: invalid class name */
    public final class lLi1LL implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Handler f5809L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final OutputStream f5811ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final HandlerThread f5812;

        public lLi1LL(OutputStream outputStream) {
            this.f5811ill = outputStream;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
            this.f5812 = handlerThread;
            handlerThread.start();
            this.f5809L11 = new Handler(handlerThread.getLooper());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Handler handler = this.f5809L11;
            HandlerThread handlerThread = this.f5812;
            Objects.requireNonNull(handlerThread);
            handler.post(new ILL(handlerThread));
            try {
                this.f5812.join();
            } catch (InterruptedException unused) {
                this.f5812.interrupt();
            }
        }

        public static /* synthetic */ void ILil(lLi1LL lli1ll, byte[] bArr, List list) {
            lli1ll.getClass();
            try {
                lli1ll.f5811ill.write(bArr);
            } catch (Exception e) {
                if (!RtspMessageChannel.this.f5805lliiI1) {
                    RtspMessageChannel.this.f5804ill.onSendingFailed(list, e);
                }
            }
        }

        public void I1I(final List list) {
            final byte[] bArrIL1Iii = RtspMessageUtil.IL1Iii(list);
            this.f5809L11.post(new Runnable() { // from class: i丨丨Ll.IL丨丨l
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMessageChannel.lLi1LL.ILil(this.f16636ill, bArrIL1Iii, list);
                }
            });
        }
    }

    public void Ilil(Socket socket) {
        this.f5801IIiI = socket;
        this.f5803LlIl = new lLi1LL(socket.getOutputStream());
        this.f5806.startLoading(new IL(socket.getInputStream()), new ILil(), 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f5805lliiI1) {
            return;
        }
        try {
            lLi1LL lli1ll = this.f5803LlIl;
            if (lli1ll != null) {
                lli1ll.close();
            }
            this.f5806.release();
            Socket socket = this.f5801IIiI;
            if (socket != null) {
                socket.close();
            }
            this.f5805lliiI1 = true;
        } catch (Throwable th) {
            this.f5805lliiI1 = true;
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m5248iILLL1(List list) {
        Assertions.checkStateNotNull(this.f5803LlIl);
        this.f5803LlIl.I1I(list);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5249lLi1LL(int i, InterleavedBinaryDataListener interleavedBinaryDataListener) {
        this.f5802L11.put(Integer.valueOf(i), interleavedBinaryDataListener);
    }

    public RtspMessageChannel(MessageListener messageListener) {
        this.f5804ill = messageListener;
    }
}
