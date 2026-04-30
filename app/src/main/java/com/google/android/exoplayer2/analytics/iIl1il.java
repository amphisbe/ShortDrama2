package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.analytics.iIl1il丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class iIl1il {
    public static void I1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2) {
    }

    public static void I11L(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void I11li1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void I1I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j) {
    }

    public static void I1IILIIL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static void m4782I1L11L(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static void m4783IIiI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void IL1Iii(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
    }

    public static void ILL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static void m4784ILLIi(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    public static void ILil(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m4785ILl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Player.Commands commands) {
    }

    public static void Ilil(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static void m4786I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static void m4787IIi(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m4788IL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m4789IiL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format) {
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static void m4790L11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m4791L111(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    public static void L1iI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    public static void LI11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static void m4792LIl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static void m4793LIll(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
    }

    public static void LL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    public static void LL1IL(AnalyticsListener analyticsListener, Player player, AnalyticsListener.Events events) {
    }

    public static void LLL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
    }

    public static void LiL1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j, int i) {
    }

    public static void Liil1L1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format) {
    }

    public static void Lil(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static void m4794LlIl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    public static void LlLI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static void m4795LlLiLL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m4796Ll1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static void m4797L1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m4798L11I(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m4799LlLLL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void i1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Object obj, long j) {
    }

    public static void iI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static void m4800iI1iI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void iIi1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, Format format) {
    }

    public static void iIilII1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static void m4801iIl1il(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    public static void iIlLiL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static void m4802iI1LI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m4803iILLL1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static void m4804iILilI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static void m4805iiIIi11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static void m4806ili11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void ill1LI1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j) {
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static void m4807ill(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public static void m4808i1I1I1l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static void m4809l1IIi1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
    }

    public static void l1Lll(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static void m4810lIIiIlL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m4811lIiI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static void m4812lIII(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j) {
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m4813lIlii(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, String str, long j) {
    }

    public static void lL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, TracksInfo tracksInfo) {
    }

    public static void llI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    public static void llliI(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m4814llL1ii(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m4815lLi1LL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static void m4816lliiI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static void m4817li11(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static void m48181(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, float f) {
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static void m4819i11i(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static void m4820i11LL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, String str) {
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static void m4821iILLl(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m4822il(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, long j) {
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m4823lL(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m4824l(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static void m4825(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static void m4826LLlI1(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m48271(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static void m4828(AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }
}
