package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.safedk.android.analytics.brandsafety.m;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class MediaDescription {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26045I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26046IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26047ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f26048Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f5772IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f5773IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ImmutableMap f5774L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f5775iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f5776lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final RtpMapAttribute f5777il;

    public static final class Builder {
        private final HashMap<String, String> attributes = new HashMap<>();
        private int bitrate = -1;

        @Nullable
        private String connection;

        @Nullable
        private String key;

        @Nullable
        private String mediaTitle;
        private final String mediaType;
        private final int payloadType;
        private final int port;
        private final String transportProtocol;

        public Builder addAttribute(String str, String str2) {
            this.attributes.put(str, str2);
            return this;
        }

        public MediaDescription build() {
            try {
                Assertions.checkState(this.attributes.containsKey(androidx.media3.exoplayer.rtsp.SessionDescription.ATTR_RTPMAP));
                return new MediaDescription(this, ImmutableMap.copyOf((Map) this.attributes), RtpMapAttribute.parse((String) Util.castNonNull(this.attributes.get(androidx.media3.exoplayer.rtsp.SessionDescription.ATTR_RTPMAP))));
            } catch (ParserException e) {
                throw new IllegalStateException(e);
            }
        }

        public Builder setBitrate(int i) {
            this.bitrate = i;
            return this;
        }

        public Builder setConnection(String str) {
            this.connection = str;
            return this;
        }

        public Builder setKey(String str) {
            this.key = str;
            return this;
        }

        public Builder setMediaTitle(String str) {
            this.mediaTitle = str;
            return this;
        }

        public Builder(String str, int i, String str2, int i2) {
            this.mediaType = str;
            this.port = i;
            this.transportProtocol = str2;
            this.payloadType = i2;
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    public static final class RtpMapAttribute {
        public final int clockRate;
        public final int encodingParameters;
        public final String mediaEncoding;
        public final int payloadType;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && RtpMapAttribute.class == obj.getClass()) {
                RtpMapAttribute rtpMapAttribute = (RtpMapAttribute) obj;
                if (this.payloadType == rtpMapAttribute.payloadType && this.mediaEncoding.equals(rtpMapAttribute.mediaEncoding) && this.clockRate == rtpMapAttribute.clockRate && this.encodingParameters == rtpMapAttribute.encodingParameters) {
                    return true;
                }
            }
            return false;
        }

        public static RtpMapAttribute parse(String str) throws ParserException {
            String[] strArrSplitAtFirst = Util.splitAtFirst(str, " ");
            Assertions.checkArgument(strArrSplitAtFirst.length == 2);
            int iM5256iILLL1 = RtspMessageUtil.m5256iILLL1(strArrSplitAtFirst[0]);
            String[] strArrSplit = Util.split(strArrSplitAtFirst[1].trim(), "/");
            Assertions.checkArgument(strArrSplit.length >= 2);
            return new RtpMapAttribute(iM5256iILLL1, strArrSplit[0], RtspMessageUtil.m5256iILLL1(strArrSplit[1]), strArrSplit.length == 3 ? RtspMessageUtil.m5256iILLL1(strArrSplit[2]) : -1);
        }

        public int hashCode() {
            return ((((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.payloadType) * 31) + this.mediaEncoding.hashCode()) * 31) + this.clockRate) * 31) + this.encodingParameters;
        }

        private RtpMapAttribute(int i, String str, int i2, int i3) {
            this.payloadType = i;
            this.mediaEncoding = str;
            this.clockRate = i2;
            this.encodingParameters = i3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MediaDescription.class == obj.getClass()) {
            MediaDescription mediaDescription = (MediaDescription) obj;
            if (this.f26046IL1Iii.equals(mediaDescription.f26046IL1Iii) && this.f26047ILil == mediaDescription.f26047ILil && this.f26045I1I.equals(mediaDescription.f26045I1I) && this.f5772IL == mediaDescription.f5772IL && this.f26048Ilil == mediaDescription.f26048Ilil && this.f5774L11I.equals(mediaDescription.f5774L11I) && this.f5777il.equals(mediaDescription.f5777il) && Util.areEqual(this.f5776lLi1LL, mediaDescription.f5776lLi1LL) && Util.areEqual(this.f5775iILLL1, mediaDescription.f5775iILLL1) && Util.areEqual(this.f5773IiL, mediaDescription.f5773IiL)) {
                return true;
            }
        }
        return false;
    }

    public MediaDescription(Builder builder, ImmutableMap immutableMap, RtpMapAttribute rtpMapAttribute) {
        this.f26046IL1Iii = builder.mediaType;
        this.f26047ILil = builder.port;
        this.f26045I1I = builder.transportProtocol;
        this.f5772IL = builder.payloadType;
        this.f5776lLi1LL = builder.mediaTitle;
        this.f5775iILLL1 = builder.connection;
        this.f26048Ilil = builder.bitrate;
        this.f5773IiL = builder.key;
        this.f5774L11I = immutableMap;
        this.f5777il = rtpMapAttribute;
    }

    public ImmutableMap IL1Iii() {
        String str = (String) this.f5774L11I.get(androidx.media3.exoplayer.rtsp.SessionDescription.ATTR_FMTP);
        if (str == null) {
            return ImmutableMap.of();
        }
        String[] strArrSplitAtFirst = Util.splitAtFirst(str, " ");
        Assertions.checkArgument(strArrSplitAtFirst.length == 2, str);
        String[] strArrSplit = strArrSplitAtFirst[1].split(";\\s?", 0);
        ImmutableMap.ILil iLil = new ImmutableMap.ILil();
        for (String str2 : strArrSplit) {
            String[] strArrSplitAtFirst2 = Util.splitAtFirst(str2, m.ae);
            iLil.mo5967IiL(strArrSplitAtFirst2[0], strArrSplitAtFirst2[1]);
        }
        return iLil.IL1Iii();
    }

    public int hashCode() {
        int iHashCode = (((((((((((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f26046IL1Iii.hashCode()) * 31) + this.f26047ILil) * 31) + this.f26045I1I.hashCode()) * 31) + this.f5772IL) * 31) + this.f26048Ilil) * 31) + this.f5774L11I.hashCode()) * 31) + this.f5777il.hashCode()) * 31;
        String str = this.f5776lLi1LL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f5775iILLL1;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f5773IiL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
