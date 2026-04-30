package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.LllL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class RtspHeaders {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final RtspHeaders f26062ILil = new Builder().build();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ImmutableListMultimap f26063IL1Iii;

    public static final class Builder {
        private final ImmutableListMultimap.IL1Iii namesAndValuesBuilder;

        public Builder addAll(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] strArrSplitAtFirst = Util.splitAtFirst(list.get(i), ":\\s?");
                if (strArrSplitAtFirst.length == 2) {
                    add(strArrSplitAtFirst[0], strArrSplitAtFirst[1]);
                }
            }
            return this;
        }

        public Builder() {
            this.namesAndValuesBuilder = new ImmutableListMultimap.IL1Iii();
        }

        public Builder add(String str, String str2) {
            this.namesAndValuesBuilder.mo5987lLi1LL(RtspHeaders.I1I(str.trim()), str2.trim());
            return this;
        }

        public RtspHeaders build() {
            return new RtspHeaders(this);
        }

        public Builder(String str, @Nullable String str2, int i) {
            this();
            add("User-Agent", str);
            add(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ, String.valueOf(i));
            if (str2 != null) {
                add(androidx.media3.exoplayer.rtsp.RtspHeaders.SESSION, str2);
            }
        }

        public Builder addAll(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                add(entry.getKey(), entry.getValue());
            }
            return this;
        }

        private Builder(ImmutableListMultimap.IL1Iii iL1Iii) {
            this.namesAndValuesBuilder = iL1Iii;
        }
    }

    public RtspHeaders(Builder builder) {
        this.f26063IL1Iii = builder.namesAndValuesBuilder.ILL();
    }

    public static String I1I(String str) {
        return p016IiL.I1I.IL1Iii(str, "Accept") ? "Accept" : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.ALLOW) ? androidx.media3.exoplayer.rtsp.RtspHeaders.ALLOW : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.AUTHORIZATION) ? androidx.media3.exoplayer.rtsp.RtspHeaders.AUTHORIZATION : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.BANDWIDTH) ? androidx.media3.exoplayer.rtsp.RtspHeaders.BANDWIDTH : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.BLOCKSIZE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.BLOCKSIZE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CACHE_CONTROL) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CACHE_CONTROL : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CONNECTION) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CONNECTION : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_BASE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_BASE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_ENCODING) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_ENCODING : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_LANGUAGE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_LANGUAGE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_LENGTH) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_LENGTH : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_LOCATION) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CONTENT_LOCATION : p016IiL.I1I.IL1Iii(str, "Content-Type") ? "Content-Type" : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ) ? androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.DATE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.DATE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.EXPIRES) ? androidx.media3.exoplayer.rtsp.RtspHeaders.EXPIRES : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.LOCATION) ? androidx.media3.exoplayer.rtsp.RtspHeaders.LOCATION : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.PROXY_AUTHENTICATE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.PROXY_AUTHENTICATE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.PROXY_REQUIRE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.PROXY_REQUIRE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.PUBLIC) ? androidx.media3.exoplayer.rtsp.RtspHeaders.PUBLIC : p016IiL.I1I.IL1Iii(str, "Range") ? "Range" : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.RTP_INFO) ? androidx.media3.exoplayer.rtsp.RtspHeaders.RTP_INFO : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.RTCP_INTERVAL) ? androidx.media3.exoplayer.rtsp.RtspHeaders.RTCP_INTERVAL : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.SCALE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.SCALE : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.SESSION) ? androidx.media3.exoplayer.rtsp.RtspHeaders.SESSION : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.SPEED) ? androidx.media3.exoplayer.rtsp.RtspHeaders.SPEED : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.SUPPORTED) ? androidx.media3.exoplayer.rtsp.RtspHeaders.SUPPORTED : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.TIMESTAMP) ? androidx.media3.exoplayer.rtsp.RtspHeaders.TIMESTAMP : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.TRANSPORT) ? androidx.media3.exoplayer.rtsp.RtspHeaders.TRANSPORT : p016IiL.I1I.IL1Iii(str, "User-Agent") ? "User-Agent" : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.VIA) ? androidx.media3.exoplayer.rtsp.RtspHeaders.VIA : p016IiL.I1I.IL1Iii(str, androidx.media3.exoplayer.rtsp.RtspHeaders.WWW_AUTHENTICATE) ? androidx.media3.exoplayer.rtsp.RtspHeaders.WWW_AUTHENTICATE : str;
    }

    public ImmutableListMultimap ILil() {
        return this.f26063IL1Iii;
    }

    public ImmutableList Ilil(String str) {
        return this.f26063IL1Iii.get(I1I(str));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtspHeaders) {
            return this.f26063IL1Iii.equals(((RtspHeaders) obj).f26063IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return this.f26063IL1Iii.hashCode();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m5246IL(String str) {
        ImmutableList immutableListIlil = Ilil(str);
        if (immutableListIlil.isEmpty()) {
            return null;
        }
        return (String) LllL.m6323iILLL1(immutableListIlil);
    }
}
