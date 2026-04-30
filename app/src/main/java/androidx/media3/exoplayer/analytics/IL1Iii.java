package androidx.media3.exoplayer.analytics;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract /* synthetic */ class IL1Iii {
    public static void I1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void I11L(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void I11li1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
    }

    public static void I1I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j) {
    }

    public static void I1IILIIL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static void m3176I1L11L(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static void m3177IIiI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    public static void IL1Iii(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
    }

    public static void ILI1Ll(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, float f) {
    }

    public static void ILL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static void m3178ILLIi(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    public static void ILil(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m3179ILl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    public static void Ilil(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static void m3180I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static void m3181IIi(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m3182IL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m3183IiL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static void m3184L11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m3185L111(AnalyticsListener analyticsListener, Player player, AnalyticsListener.Events events) {
    }

    public static void L1iI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    public static void LI11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static void m3186LIl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static void m3187LIll(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    public static void LL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    public static void LL1IL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j) {
    }

    public static void LLL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void LiL1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    public static void Liil1L1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    public static void Lil(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Player.Commands commands) {
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static void m3188LlIl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }

    public static void LlLI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static void m3189LlLiLL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2, boolean z) {
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m3190Ll1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static void m3191L1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m3192L11I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m3193LlLLL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    public static void i1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    public static void iI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Object obj, long j) {
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static void m3194iI1iI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void iIi1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
    }

    public static void iIilII1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static void m3195iIl1il(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j) {
    }

    public static void iIlLiL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, boolean z) {
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static void m3196iI1LI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m3197iILLL1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static void m3198iILilI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static void m3199iiIIi11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static void m3200ili11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void ill1LI1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Tracks tracks) {
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static void m3201ill(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public static void m3202i1I1I1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j, int i) {
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public static void m3203iILiiLl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static void m3204l1IIi1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    public static void l1Lll(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static void m3205lIIiIlL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m3206lIiI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static void m3207lIII(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m3208lIlii(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, List list) {
    }

    public static void lL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2) {
    }

    public static void llI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    public static void llliI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m3209llL1ii(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m3210lLi1LL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static void m3211lliiI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static void m3212li11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static void m32131(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static void m3214i11i(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static void m3215i11LL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static void m3216iILLl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m3217il(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m3218lL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m3219l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static void m3220(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static void m3221LLlI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m32221(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static void m3223(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
    }
}
