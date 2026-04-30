package androidx.media3.exoplayer.rtsp;

import androidx.annotation.Nullable;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.LllL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class RtspHeaders {
    public static final String ACCEPT = "Accept";
    public static final String ALLOW = "Allow";
    public static final String AUTHORIZATION = "Authorization";
    public static final String BANDWIDTH = "Bandwidth";
    public static final String BLOCKSIZE = "Blocksize";
    public static final String CACHE_CONTROL = "Cache-Control";
    public static final String CONNECTION = "Connection";
    public static final String CONTENT_BASE = "Content-Base";
    public static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_LANGUAGE = "Content-Language";
    public static final String CONTENT_LENGTH = "Content-Length";
    public static final String CONTENT_LOCATION = "Content-Location";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CSEQ = "CSeq";
    public static final String DATE = "Date";
    public static final RtspHeaders EMPTY = new Builder().build();
    public static final String EXPIRES = "Expires";
    public static final String LOCATION = "Location";
    public static final String PROXY_AUTHENTICATE = "Proxy-Authenticate";
    public static final String PROXY_REQUIRE = "Proxy-Require";
    public static final String PUBLIC = "Public";
    public static final String RANGE = "Range";
    public static final String RTCP_INTERVAL = "RTCP-Interval";
    public static final String RTP_INFO = "RTP-Info";
    public static final String SCALE = "Scale";
    public static final String SESSION = "Session";
    public static final String SPEED = "Speed";
    public static final String SUPPORTED = "Supported";
    public static final String TIMESTAMP = "Timestamp";
    public static final String TRANSPORT = "Transport";
    public static final String USER_AGENT = "User-Agent";
    public static final String VIA = "Via";
    public static final String WWW_AUTHENTICATE = "WWW-Authenticate";
    private final ImmutableListMultimap<String, String> namesAndValues;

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
            this.namesAndValuesBuilder.mo5987lLi1LL(RtspHeaders.convertToStandardHeaderName(str.trim()), str2.trim());
            return this;
        }

        public RtspHeaders build() {
            return new RtspHeaders(this);
        }

        public Builder(String str, @Nullable String str2, int i) {
            this();
            add("User-Agent", str);
            add(RtspHeaders.CSEQ, String.valueOf(i));
            if (str2 != null) {
                add(RtspHeaders.SESSION, str2);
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

    private RtspHeaders(Builder builder) {
        this.namesAndValues = builder.namesAndValuesBuilder.ILL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String convertToStandardHeaderName(String str) {
        return p016IiL.I1I.IL1Iii(str, "Accept") ? "Accept" : p016IiL.I1I.IL1Iii(str, ALLOW) ? ALLOW : p016IiL.I1I.IL1Iii(str, AUTHORIZATION) ? AUTHORIZATION : p016IiL.I1I.IL1Iii(str, BANDWIDTH) ? BANDWIDTH : p016IiL.I1I.IL1Iii(str, BLOCKSIZE) ? BLOCKSIZE : p016IiL.I1I.IL1Iii(str, CACHE_CONTROL) ? CACHE_CONTROL : p016IiL.I1I.IL1Iii(str, CONNECTION) ? CONNECTION : p016IiL.I1I.IL1Iii(str, CONTENT_BASE) ? CONTENT_BASE : p016IiL.I1I.IL1Iii(str, CONTENT_ENCODING) ? CONTENT_ENCODING : p016IiL.I1I.IL1Iii(str, CONTENT_LANGUAGE) ? CONTENT_LANGUAGE : p016IiL.I1I.IL1Iii(str, CONTENT_LENGTH) ? CONTENT_LENGTH : p016IiL.I1I.IL1Iii(str, CONTENT_LOCATION) ? CONTENT_LOCATION : p016IiL.I1I.IL1Iii(str, "Content-Type") ? "Content-Type" : p016IiL.I1I.IL1Iii(str, CSEQ) ? CSEQ : p016IiL.I1I.IL1Iii(str, DATE) ? DATE : p016IiL.I1I.IL1Iii(str, EXPIRES) ? EXPIRES : p016IiL.I1I.IL1Iii(str, LOCATION) ? LOCATION : p016IiL.I1I.IL1Iii(str, PROXY_AUTHENTICATE) ? PROXY_AUTHENTICATE : p016IiL.I1I.IL1Iii(str, PROXY_REQUIRE) ? PROXY_REQUIRE : p016IiL.I1I.IL1Iii(str, PUBLIC) ? PUBLIC : p016IiL.I1I.IL1Iii(str, "Range") ? "Range" : p016IiL.I1I.IL1Iii(str, RTP_INFO) ? RTP_INFO : p016IiL.I1I.IL1Iii(str, RTCP_INTERVAL) ? RTCP_INTERVAL : p016IiL.I1I.IL1Iii(str, SCALE) ? SCALE : p016IiL.I1I.IL1Iii(str, SESSION) ? SESSION : p016IiL.I1I.IL1Iii(str, SPEED) ? SPEED : p016IiL.I1I.IL1Iii(str, SUPPORTED) ? SUPPORTED : p016IiL.I1I.IL1Iii(str, TIMESTAMP) ? TIMESTAMP : p016IiL.I1I.IL1Iii(str, TRANSPORT) ? TRANSPORT : p016IiL.I1I.IL1Iii(str, "User-Agent") ? "User-Agent" : p016IiL.I1I.IL1Iii(str, VIA) ? VIA : p016IiL.I1I.IL1Iii(str, WWW_AUTHENTICATE) ? WWW_AUTHENTICATE : str;
    }

    public ImmutableListMultimap<String, String> asMultiMap() {
        return this.namesAndValues;
    }

    public Builder buildUpon() {
        ImmutableListMultimap.IL1Iii iL1Iii = new ImmutableListMultimap.IL1Iii();
        iL1Iii.Lil(this.namesAndValues);
        return new Builder(iL1Iii);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtspHeaders) {
            return this.namesAndValues.equals(((RtspHeaders) obj).namesAndValues);
        }
        return false;
    }

    public int hashCode() {
        return this.namesAndValues.hashCode();
    }

    public ImmutableList<String> values(String str) {
        return this.namesAndValues.get(convertToStandardHeaderName(str));
    }

    @Nullable
    public String get(String str) {
        ImmutableList<String> immutableListValues = values(str);
        if (immutableListValues.isEmpty()) {
            return null;
        }
        return (String) LllL.m6323iILLL1(immutableListValues);
    }
}
