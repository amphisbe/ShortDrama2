package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.ILil;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.source.rtsp.RtspMessageUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.LllL;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;
import org.apache.commons.io.IOUtils;
import p016IiL.C1168il;
import p016IiL.I11li1;
import p142iLl.IiL;
import p142iLl.Lil;
import p142iLl.LlLI1;
import p142iLl.iIi1;
import p142iLl.lIiI;
import p142iLl.lIlii;
import p142iLl.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class RtspClient implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public RtspMessageUtil.RtspAuthUserInfo f5786ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f5787L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f5788LIl;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean f5789LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public com.google.android.exoplayer2.source.rtsp.IL1Iii f26054i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f26055iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Uri f5791iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ILil f26056iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final SessionInfoListener f5793ill;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f5795li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PlaybackEventListener f5796;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ArrayDeque f5785IIiI = new ArrayDeque();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final SparseArray f5794lliiI1 = new SparseArray();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final IL f26053LLL = new IL();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public RtspMessageChannel f5784I1L11L = new RtspMessageChannel(new I1I());

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public long f5790LlLiLL = -9223372036854775807L;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f5792ili11 = -1;

    public final class I1I implements RtspMessageChannel.MessageListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Handler f26057IL1Iii = Util.createHandlerForCurrentLooper();

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        public /* synthetic */ void onReceivingFailed(Exception exc) {
            lIiI.IL1Iii(this, exc);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        public /* synthetic */ void onSendingFailed(List list, Exception exc) {
            lIiI.ILil(this, list, exc);
        }

        public I1I() {
        }

        public final void I1I(List list) {
            RtspClient.this.f26053LLL.m5240IL(Integer.parseInt((String) Assertions.checkNotNull(RtspMessageUtil.m5261il(list).f26075I1I.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ))));
        }

        public final void ILil(List list) {
            RtspClient.this.m5230IIiI(list);
            if (RtspMessageUtil.m5252IL(list)) {
                m5235IL(list);
            } else {
                I1I(list);
            }
        }

        public final void Ilil(IiL iiL) {
            lIlii liliiM11145IL = lIlii.f30889I1I;
            String str = (String) iiL.f30879ILil.f26079IL1Iii.get(androidx.media3.exoplayer.rtsp.SessionDescription.ATTR_RANGE);
            if (str != null) {
                try {
                    liliiM11145IL = lIlii.m11145IL(str);
                } catch (ParserException e) {
                    RtspClient.this.f5793ill.onSessionTimelineRequestFailed("SDP format error.", e);
                    return;
                }
            }
            ImmutableList<com.google.android.exoplayer2.source.rtsp.I1I> immutableListM5221ill = RtspClient.m5221ill(iiL.f30879ILil, RtspClient.this.f5791iI1iI);
            if (immutableListM5221ill.isEmpty()) {
                RtspClient.this.f5793ill.onSessionTimelineRequestFailed("No playable track.", null);
            } else {
                RtspClient.this.f5793ill.onSessionTimelineUpdated(liliiM11145IL, immutableListM5221ill);
                RtspClient.this.f5788LIl = true;
            }
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m5236IiL(LlLI1 llLI1) {
            Assertions.checkState(RtspClient.this.f5792ili11 == 1);
            RtspClient.this.f5792ili11 = 2;
            if (RtspClient.this.f26056iIilII1 == null) {
                RtspClient rtspClient = RtspClient.this;
                rtspClient.f26056iIilII1 = rtspClient.new ILil(30000L);
                RtspClient.this.f26056iIilII1.ILil();
            }
            RtspClient.this.f5796.onPlaybackStarted(Util.msToUs(llLI1.f30884ILil.f30890IL1Iii), llLI1.f30882I1I);
            RtspClient.this.f5790LlLiLL = -9223372036854775807L;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m5237L11I(com.google.android.exoplayer2.source.rtsp.IL il2) {
            Assertions.checkState(RtspClient.this.f5792ili11 != -1);
            RtspClient.this.f5792ili11 = 1;
            RtspClient.this.f5795li11 = il2.f26041ILil.sessionId;
            RtspClient.this.m5234();
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m5238iILLL1() {
            Assertions.checkState(RtspClient.this.f5792ili11 == 2);
            RtspClient.this.f5792ili11 = 1;
            if (RtspClient.this.f5790LlLiLL != -9223372036854775807L) {
                RtspClient rtspClient = RtspClient.this;
                rtspClient.i1(Util.usToMs(rtspClient.f5790LlLiLL));
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m5239lLi1LL(Lil lil) {
            if (RtspClient.this.f26056iIilII1 != null) {
                return;
            }
            if (RtspClient.m5209ILLIi(lil.f30881ILil)) {
                RtspClient.this.f26053LLL.I1I(RtspClient.this.f5791iI1iI, RtspClient.this.f5795li11);
            } else {
                RtspClient.this.f5793ill.onSessionTimelineRequestFailed("DESCRIBE not supported.", null);
            }
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.MessageListener
        public void onRtspMessageReceived(final List list) {
            this.f26057IL1Iii.post(new Runnable() { // from class: i丨丨Ll.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16639ill.ILil(list);
                }
            });
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m5235IL(List list) {
            lIlii liliiM11145IL;
            ImmutableList immutableListIL1Iii;
            llL1ii lll1iiILL = RtspMessageUtil.ILL(list);
            int i = Integer.parseInt((String) Assertions.checkNotNull(lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ)));
            RtspRequest rtspRequest = (RtspRequest) RtspClient.this.f5794lliiI1.get(i);
            if (rtspRequest != null) {
                RtspClient.this.f5794lliiI1.remove(i);
                int i2 = rtspRequest.f26077ILil;
                try {
                    int i3 = lll1iiILL.f30893IL1Iii;
                    if (i3 != 200) {
                        if (i3 != 401) {
                            if (i3 == 301 || i3 == 302) {
                                if (RtspClient.this.f5792ili11 != -1) {
                                    RtspClient.this.f5792ili11 = 0;
                                }
                                String strM5246IL = lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.LOCATION);
                                if (strM5246IL == null) {
                                    RtspClient.this.f5793ill.onSessionTimelineRequestFailed("Redirection without new location.", null);
                                    return;
                                }
                                Uri uri = Uri.parse(strM5246IL);
                                RtspClient.this.f5791iI1iI = RtspMessageUtil.Lil(uri);
                                RtspClient.this.f5786ILLIi = RtspMessageUtil.m5257lIiI(uri);
                                RtspClient.this.f26053LLL.I1I(RtspClient.this.f5791iI1iI, RtspClient.this.f5795li11);
                                return;
                            }
                        } else if (RtspClient.this.f5786ILLIi != null && !RtspClient.this.f26055iI) {
                            String strM5246IL2 = lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.WWW_AUTHENTICATE);
                            if (strM5246IL2 != null) {
                                RtspClient.this.f26054i1 = RtspMessageUtil.m5251ILl(strM5246IL2);
                                RtspClient.this.f26053LLL.ILil();
                                RtspClient.this.f26055iI = true;
                                return;
                            }
                            throw ParserException.createForMalformedManifest("Missing WWW-Authenticate header in a 401 response.", null);
                        }
                        RtspClient rtspClient = RtspClient.this;
                        String strIIi1 = RtspMessageUtil.iIi1(i2);
                        int i4 = lll1iiILL.f30893IL1Iii;
                        StringBuilder sb = new StringBuilder(String.valueOf(strIIi1).length() + 12);
                        sb.append(strIIi1);
                        sb.append(" ");
                        sb.append(i4);
                        rtspClient.m5231L11(new RtspMediaSource.RtspPlaybackException(sb.toString()));
                        return;
                    }
                    switch (i2) {
                        case 1:
                        case 3:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                            return;
                        case 2:
                            Ilil(new IiL(i3, lLi1LL.ILil(lll1iiILL.f30892I1I)));
                            return;
                        case 4:
                            m5239lLi1LL(new Lil(i3, RtspMessageUtil.m5255L11I(lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.PUBLIC))));
                            return;
                        case 5:
                            m5238iILLL1();
                            return;
                        case 6:
                            String strM5246IL3 = lll1iiILL.f30894ILil.m5246IL("Range");
                            if (strM5246IL3 == null) {
                                liliiM11145IL = lIlii.f30889I1I;
                            } else {
                                liliiM11145IL = lIlii.m11145IL(strM5246IL3);
                            }
                            String strM5246IL4 = lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.RTP_INFO);
                            if (strM5246IL4 == null) {
                                immutableListIL1Iii = ImmutableList.of();
                            } else {
                                immutableListIL1Iii = iIi1.IL1Iii(strM5246IL4, RtspClient.this.f5791iI1iI);
                            }
                            m5236IiL(new LlLI1(lll1iiILL.f30893IL1Iii, liliiM11145IL, immutableListIL1Iii));
                            return;
                        case 10:
                            String strM5246IL5 = lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.SESSION);
                            String strM5246IL6 = lll1iiILL.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.TRANSPORT);
                            if (strM5246IL5 != null && strM5246IL6 != null) {
                                m5237L11I(new com.google.android.exoplayer2.source.rtsp.IL(lll1iiILL.f30893IL1Iii, RtspMessageUtil.m5254Ll1(strM5246IL5), strM5246IL6));
                                return;
                            }
                            throw ParserException.createForMalformedManifest("Missing mandatory session or transport header", null);
                        default:
                            throw new IllegalStateException();
                    }
                } catch (ParserException e) {
                    RtspClient.this.m5231L11(new RtspMediaSource.RtspPlaybackException(e));
                }
            }
        }
    }

    public final class ILil implements Runnable, Closeable, AutoCloseable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public boolean f5797L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Handler f5799ill = Util.createHandlerForCurrentLooper();

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final long f5800;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f5797L11 = false;
            this.f5799ill.removeCallbacks(this);
        }

        public ILil(long j) {
            this.f5800 = j;
        }

        public void ILil() {
            if (this.f5797L11) {
                return;
            }
            this.f5797L11 = true;
            this.f5799ill.postDelayed(this, this.f5800);
        }

        @Override // java.lang.Runnable
        public void run() {
            RtspClient.this.f26053LLL.Ilil(RtspClient.this.f5791iI1iI, RtspClient.this.f5795li11);
            this.f5799ill.postDelayed(this, this.f5800);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.rtsp.RtspClient$I丨L, reason: invalid class name */
    public final class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26060IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public RtspRequest f26061ILil;

        public IL() {
        }

        public void I1I(Uri uri, String str) {
            m5241IiL(IL1Iii(2, str, ImmutableMap.of(), uri));
        }

        public void Ilil(Uri uri, String str) {
            m5241IiL(IL1Iii(4, str, ImmutableMap.of(), uri));
        }

        public final RtspRequest IL1Iii(int i, String str, Map map, Uri uri) {
            String str2 = RtspClient.this.f5787L11;
            int i2 = this.f26060IL1Iii;
            this.f26060IL1Iii = i2 + 1;
            RtspHeaders.Builder builder = new RtspHeaders.Builder(str2, str, i2);
            if (RtspClient.this.f26054i1 != null) {
                Assertions.checkStateNotNull(RtspClient.this.f5786ILLIi);
                try {
                    builder.add(androidx.media3.exoplayer.rtsp.RtspHeaders.AUTHORIZATION, RtspClient.this.f26054i1.IL1Iii(RtspClient.this.f5786ILLIi, uri, i));
                } catch (ParserException e) {
                    RtspClient.this.m5231L11(new RtspMediaSource.RtspPlaybackException(e));
                }
            }
            builder.addAll((Map<String, String>) map);
            return new RtspRequest(uri, i, builder.build(), "");
        }

        public void ILL(Uri uri, String str) {
            if (RtspClient.this.f5792ili11 == -1 || RtspClient.this.f5792ili11 == 0) {
                return;
            }
            RtspClient.this.f5792ili11 = 0;
            m5241IiL(IL1Iii(12, str, ImmutableMap.of(), uri));
        }

        public void ILil() {
            Assertions.checkStateNotNull(this.f26061ILil);
            ImmutableListMultimap immutableListMultimapILil = this.f26061ILil.f26075I1I.ILil();
            HashMap map = new HashMap();
            Iterator<Object> it = immutableListMultimapILil.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!str.equals(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ) && !str.equals("User-Agent") && !str.equals(androidx.media3.exoplayer.rtsp.RtspHeaders.SESSION) && !str.equals(androidx.media3.exoplayer.rtsp.RtspHeaders.AUTHORIZATION)) {
                    map.put(str, (String) LllL.m6323iILLL1(immutableListMultimapILil.get((Object) str)));
                }
            }
            m5241IiL(IL1Iii(this.f26061ILil.f26077ILil, RtspClient.this.f5795li11, map, this.f26061ILil.f26076IL1Iii));
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m5240IL(int i) {
            m5242L11I(new llL1ii(TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE, new RtspHeaders.Builder(RtspClient.this.f5787L11, RtspClient.this.f5795li11, i).build()));
            this.f26060IL1Iii = Math.max(this.f26060IL1Iii, i + 1);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m5241IiL(RtspRequest rtspRequest) {
            int i = Integer.parseInt((String) Assertions.checkNotNull(rtspRequest.f26075I1I.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ)));
            Assertions.checkState(RtspClient.this.f5794lliiI1.get(i) == null);
            RtspClient.this.f5794lliiI1.append(i, rtspRequest);
            ImmutableList immutableListLlLI1 = RtspMessageUtil.LlLI1(rtspRequest);
            RtspClient.this.m5230IIiI(immutableListLlLI1);
            RtspClient.this.f5784I1L11L.m5248iILLL1(immutableListLlLI1);
            this.f26061ILil = rtspRequest;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m5243iILLL1(Uri uri, long j, String str) {
            boolean z = true;
            if (RtspClient.this.f5792ili11 != 1 && RtspClient.this.f5792ili11 != 2) {
                z = false;
            }
            Assertions.checkState(z);
            m5241IiL(IL1Iii(6, str, ImmutableMap.of("Range", lIlii.ILil(j)), uri));
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m5244lLi1LL(Uri uri, String str) {
            Assertions.checkState(RtspClient.this.f5792ili11 == 2);
            m5241IiL(IL1Iii(5, str, ImmutableMap.of(), uri));
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m5245il(Uri uri, String str, String str2) {
            RtspClient.this.f5792ili11 = 0;
            m5241IiL(IL1Iii(10, str2, ImmutableMap.of(androidx.media3.exoplayer.rtsp.RtspHeaders.TRANSPORT, str), uri));
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m5242L11I(llL1ii lll1ii) {
            ImmutableList immutableListM5259llL1ii = RtspMessageUtil.m5259llL1ii(lll1ii);
            RtspClient.this.m5230IIiI(immutableListM5259llL1ii);
            RtspClient.this.f5784I1L11L.m5248iILLL1(immutableListM5259llL1ii);
        }
    }

    public interface PlaybackEventListener {
        void onPlaybackError(RtspMediaSource.RtspPlaybackException rtspPlaybackException);

        void onPlaybackStarted(long j, ImmutableList<iIi1> immutableList);

        void onRtspSetupCompleted();
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RtspState {
    }

    public interface SessionInfoListener {
        void onSessionTimelineRequestFailed(String str, @Nullable Throwable th);

        void onSessionTimelineUpdated(lIlii lilii, ImmutableList<com.google.android.exoplayer2.source.rtsp.I1I> immutableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static ImmutableList m5221ill(SessionDescription sessionDescription, Uri uri) {
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        for (int i = 0; i < sessionDescription.f26081ILil.size(); i++) {
            MediaDescription mediaDescription = (MediaDescription) sessionDescription.f26081ILil.get(i);
            if (RtpPayloadFormat.isFormatSupported(mediaDescription)) {
                iL1Iii.IL1Iii(new com.google.android.exoplayer2.source.rtsp.I1I(mediaDescription, uri));
            }
        }
        return iL1Iii.Ilil();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m5229I1L11L(long j) {
        this.f26053LLL.m5244lLi1LL(this.f5791iI1iI, (String) Assertions.checkNotNull(this.f5795li11));
        this.f5790LlLiLL = j;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m5230IIiI(List list) {
        if (this.f5789LlIl) {
            Log.d("RtspClient", C1168il.m433IiL(IOUtils.LINE_SEPARATOR_UNIX).m435IL(list));
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m5231L11(Throwable th) {
        RtspMediaSource.RtspPlaybackException rtspPlaybackException = th instanceof RtspMediaSource.RtspPlaybackException ? (RtspMediaSource.RtspPlaybackException) th : new RtspMediaSource.RtspPlaybackException(th);
        if (this.f5788LIl) {
            this.f5796.onPlaybackError(rtspPlaybackException);
        } else {
            this.f5793ill.onSessionTimelineRequestFailed(I11li1.Ilil(th.getMessage()), th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ILil iLil = this.f26056iIilII1;
        if (iLil != null) {
            iLil.close();
            this.f26056iIilII1 = null;
            this.f26053LLL.ILL(this.f5791iI1iI, (String) Assertions.checkNotNull(this.f5795li11));
        }
        this.f5784I1L11L.close();
    }

    public void i1(long j) {
        this.f26053LLL.m5243iILLL1(this.f5791iI1iI, j, (String) Assertions.checkNotNull(this.f5795li11));
    }

    public void iIilII1() throws IOException {
        try {
            this.f5784I1L11L.Ilil(m5216LlIl(this.f5791iI1iI));
            this.f26053LLL.Ilil(this.f5791iI1iI, this.f5795li11);
        } catch (IOException e) {
            Util.closeQuietly(this.f5784I1L11L);
            throw e;
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m5232lliiI1(int i, RtspMessageChannel.InterleavedBinaryDataListener interleavedBinaryDataListener) {
        this.f5784I1L11L.m5249lLi1LL(i, interleavedBinaryDataListener);
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m5233li11(List list) {
        this.f5785IIiI.addAll(list);
        m5234();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m5234() {
        ILil.IL il2 = (ILil.IL) this.f5785IIiI.pollFirst();
        if (il2 == null) {
            this.f5796.onRtspSetupCompleted();
        } else {
            this.f26053LLL.m5245il(il2.I1I(), il2.m5202IL(), this.f5795li11);
        }
    }

    public RtspClient(SessionInfoListener sessionInfoListener, PlaybackEventListener playbackEventListener, String str, Uri uri, boolean z) {
        this.f5793ill = sessionInfoListener;
        this.f5796 = playbackEventListener;
        this.f5787L11 = str;
        this.f5789LlIl = z;
        this.f5791iI1iI = RtspMessageUtil.Lil(uri);
        this.f5786ILLIi = RtspMessageUtil.m5257lIiI(uri);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static boolean m5209ILLIi(List list) {
        if (!list.isEmpty() && !list.contains(2)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static Socket m5216LlIl(Uri uri) {
        boolean z;
        int port;
        if (uri.getHost() != null) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (uri.getPort() > 0) {
            port = uri.getPort();
        } else {
            port = androidx.media3.exoplayer.rtsp.RtspMessageChannel.DEFAULT_RTSP_PORT;
        }
        return SocketFactory.getDefault().createSocket((String) Assertions.checkNotNull(uri.getHost()), port);
    }

    public void LLL() {
        try {
            close();
            RtspMessageChannel rtspMessageChannel = new RtspMessageChannel(new I1I());
            this.f5784I1L11L = rtspMessageChannel;
            rtspMessageChannel.Ilil(m5216LlIl(this.f5791iI1iI));
            this.f5795li11 = null;
            this.f26055iI = false;
            this.f26054i1 = null;
        } catch (IOException e) {
            this.f5796.onPlaybackError(new RtspMediaSource.RtspPlaybackException(e));
        }
    }
}
