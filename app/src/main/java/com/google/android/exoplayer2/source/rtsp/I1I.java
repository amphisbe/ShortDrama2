package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final RtpPayloadFormat f26023IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Uri f26024ILil;

    public static byte[] I1I(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        byte[] bArr = NalUnitUtil.NAL_START_CODE;
        byte[] bArr2 = new byte[length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bArrDecode, 0, bArr2, bArr.length, bArrDecode.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m5179IL(int i, String str) {
        return i != -1 ? i : str.equals("audio/ac3") ? 6 : 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I1I.class == obj.getClass()) {
            I1I i1i = (I1I) obj;
            if (this.f26023IL1Iii.equals(i1i.f26023IL1Iii) && this.f26024ILil.equals(i1i.f26024ILil)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat ILil(com.google.android.exoplayer2.source.rtsp.MediaDescription r10) {
        /*
            com.google.android.exoplayer2.Format$Builder r0 = new com.google.android.exoplayer2.Format$Builder
            r0.<init>()
            int r1 = r10.f26048Ilil
            if (r1 <= 0) goto Lc
            r0.setAverageBitrate(r1)
        Lc:
            com.google.android.exoplayer2.source.rtsp.MediaDescription$RtpMapAttribute r1 = r10.f5777il
            int r2 = r1.payloadType
            java.lang.String r1 = r1.mediaEncoding
            java.lang.String r1 = com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat.getMimeTypeFromRtpMediaType(r1)
            r0.setSampleMimeType(r1)
            com.google.android.exoplayer2.source.rtsp.MediaDescription$RtpMapAttribute r3 = r10.f5777il
            int r3 = r3.clockRate
            java.lang.String r4 = "audio"
            java.lang.String r5 = r10.f26046IL1Iii
            boolean r4 = r4.equals(r5)
            r5 = -1
            if (r4 == 0) goto L38
            com.google.android.exoplayer2.source.rtsp.MediaDescription$RtpMapAttribute r4 = r10.f5777il
            int r4 = r4.encodingParameters
            int r4 = m5179IL(r4, r1)
            com.google.android.exoplayer2.Format$Builder r6 = r0.setSampleRate(r3)
            r6.setChannelCount(r4)
            goto L39
        L38:
            r4 = r5
        L39:
            com.google.common.collect.ImmutableMap r10 = r10.IL1Iii()
            int r6 = r1.hashCode()
            r7 = -53558318(0xfffffffffccec3d2, float:-8.588679E36)
            r8 = 0
            r9 = 1
            if (r6 == r7) goto L67
            r7 = 187078296(0xb269698, float:3.208373E-32)
            if (r6 == r7) goto L5d
            r7 = 1331836730(0x4f62373a, float:3.79527014E9)
            if (r6 == r7) goto L53
            goto L71
        L53:
            java.lang.String r6 = "video/avc"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L71
            r1 = r9
            goto L72
        L5d:
            java.lang.String r6 = "audio/ac3"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L71
            r1 = 2
            goto L72
        L67:
            java.lang.String r6 = "audio/mp4a-latm"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L71
            r1 = r8
            goto L72
        L71:
            r1 = r5
        L72:
            if (r1 == 0) goto L83
            if (r1 == r9) goto L77
            goto L96
        L77:
            boolean r1 = r10.isEmpty()
            r1 = r1 ^ r9
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            m5180lLi1LL(r0, r10)
            goto L96
        L83:
            if (r4 == r5) goto L87
            r1 = r9
            goto L88
        L87:
            r1 = r8
        L88:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            boolean r1 = r10.isEmpty()
            r1 = r1 ^ r9
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            Ilil(r0, r10, r4, r3)
        L96:
            if (r3 <= 0) goto L9a
            r1 = r9
            goto L9b
        L9a:
            r1 = r8
        L9b:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            r1 = 96
            if (r2 < r1) goto La3
            r8 = r9
        La3:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r8)
            com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat r1 = new com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat
            com.google.android.exoplayer2.Format r0 = r0.build()
            r1.<init>(r0, r2, r3, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.rtsp.I1I.ILil(com.google.android.exoplayer2.source.rtsp.MediaDescription):com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat");
    }

    public static void Ilil(Format.Builder builder, ImmutableMap immutableMap, int i, int i2) {
        Assertions.checkArgument(immutableMap.containsKey("profile-level-id"));
        String strValueOf = String.valueOf((String) Assertions.checkNotNull((String) immutableMap.get("profile-level-id")));
        builder.setCodecs(strValueOf.length() != 0 ? "mp4a.40.".concat(strValueOf) : new String("mp4a.40."));
        builder.setInitializationData(ImmutableList.of(AacUtil.buildAacLcAudioSpecificConfig(i2, i)));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m5180lLi1LL(Format.Builder builder, ImmutableMap immutableMap) {
        Assertions.checkArgument(immutableMap.containsKey("sprop-parameter-sets"));
        String[] strArrSplit = Util.split((String) Assertions.checkNotNull((String) immutableMap.get("sprop-parameter-sets")), ",");
        Assertions.checkArgument(strArrSplit.length == 2);
        ImmutableList immutableListOf = ImmutableList.of(I1I(strArrSplit[0]), I1I(strArrSplit[1]));
        builder.setInitializationData(immutableListOf);
        byte[] bArr = immutableListOf.get(0);
        NalUnitUtil.SpsData spsNalUnit = NalUnitUtil.parseSpsNalUnit(bArr, NalUnitUtil.NAL_START_CODE.length, bArr.length);
        builder.setPixelWidthHeightRatio(spsNalUnit.pixelWidthHeightRatio);
        builder.setHeight(spsNalUnit.height);
        builder.setWidth(spsNalUnit.width);
        String str = (String) immutableMap.get("profile-level-id");
        if (str != null) {
            builder.setCodecs(str.length() != 0 ? "avc1.".concat(str) : new String("avc1."));
        } else {
            builder.setCodecs(CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit.profileIdc, spsNalUnit.constraintsFlagsAndReservedZero2Bits, spsNalUnit.levelIdc));
        }
    }

    public int hashCode() {
        return ((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f26023IL1Iii.hashCode()) * 31) + this.f26024ILil.hashCode();
    }

    public I1I(MediaDescription mediaDescription, Uri uri) {
        Assertions.checkArgument(mediaDescription.f5774L11I.containsKey(androidx.media3.exoplayer.rtsp.SessionDescription.ATTR_CONTROL));
        this.f26023IL1Iii = ILil(mediaDescription);
        this.f26024ILil = IL1Iii(uri, (String) Util.castNonNull((String) mediaDescription.f5774L11I.get(androidx.media3.exoplayer.rtsp.SessionDescription.ATTR_CONTROL)));
    }

    public static Uri IL1Iii(Uri uri, String str) {
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        if (str.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return uri;
        }
        return uri.buildUpon().appendEncodedPath(str).build();
    }
}
