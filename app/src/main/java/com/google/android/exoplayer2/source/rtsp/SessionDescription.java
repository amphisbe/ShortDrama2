package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class SessionDescription {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26078I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ImmutableMap f26079IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final String f26080ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ImmutableList f26081ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f26082Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f5818IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f5819IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final String f5820Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String f5821L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Uri f5822iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f5823lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String f5824il;

    public static final class Builder {

        @Nullable
        private String connection;

        @Nullable
        private String emailAddress;

        @Nullable
        private String key;

        @Nullable
        private String origin;

        @Nullable
        private String phoneNumber;

        @Nullable
        private String sessionInfo;

        @Nullable
        private String sessionName;

        @Nullable
        private String timing;

        @Nullable
        private Uri uri;
        private final HashMap<String, String> attributes = new HashMap<>();
        private final ImmutableList.IL1Iii mediaDescriptionListBuilder = new ImmutableList.IL1Iii();
        private int bitrate = -1;

        public Builder addAttribute(String str, String str2) {
            this.attributes.put(str, str2);
            return this;
        }

        public Builder addMediaDescription(MediaDescription mediaDescription) {
            this.mediaDescriptionListBuilder.IL1Iii(mediaDescription);
            return this;
        }

        public SessionDescription build() {
            if (this.sessionName == null || this.origin == null || this.timing == null) {
                throw new IllegalStateException("One of more mandatory SDP fields are not set.");
            }
            return new SessionDescription(this);
        }

        public Builder setBitrate(int i) {
            this.bitrate = i;
            return this;
        }

        public Builder setConnection(String str) {
            this.connection = str;
            return this;
        }

        public Builder setEmailAddress(String str) {
            this.emailAddress = str;
            return this;
        }

        public Builder setKey(String str) {
            this.key = str;
            return this;
        }

        public Builder setOrigin(String str) {
            this.origin = str;
            return this;
        }

        public Builder setPhoneNumber(String str) {
            this.phoneNumber = str;
            return this;
        }

        public Builder setSessionInfo(String str) {
            this.sessionInfo = str;
            return this;
        }

        public Builder setSessionName(String str) {
            this.sessionName = str;
            return this;
        }

        public Builder setTiming(String str) {
            this.timing = str;
            return this;
        }

        public Builder setUri(Uri uri) {
            this.uri = uri;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SessionDescription.class == obj.getClass()) {
            SessionDescription sessionDescription = (SessionDescription) obj;
            if (this.f5823lLi1LL == sessionDescription.f5823lLi1LL && this.f26079IL1Iii.equals(sessionDescription.f26079IL1Iii) && this.f26081ILil.equals(sessionDescription.f26081ILil) && this.f5818IL.equals(sessionDescription.f5818IL) && this.f26078I1I.equals(sessionDescription.f26078I1I) && this.f26082Ilil.equals(sessionDescription.f26082Ilil) && Util.areEqual(this.f5820Ll1, sessionDescription.f5820Ll1) && Util.areEqual(this.f5822iILLL1, sessionDescription.f5822iILLL1) && Util.areEqual(this.f5824il, sessionDescription.f5824il) && Util.areEqual(this.f26080ILL, sessionDescription.f26080ILL) && Util.areEqual(this.f5819IiL, sessionDescription.f5819IiL) && Util.areEqual(this.f5821L11I, sessionDescription.f5821L11I)) {
                return true;
            }
        }
        return false;
    }

    public SessionDescription(Builder builder) {
        this.f26079IL1Iii = ImmutableMap.copyOf((Map) builder.attributes);
        this.f26081ILil = builder.mediaDescriptionListBuilder.Ilil();
        this.f26078I1I = (String) Util.castNonNull(builder.sessionName);
        this.f5818IL = (String) Util.castNonNull(builder.origin);
        this.f26082Ilil = (String) Util.castNonNull(builder.timing);
        this.f5822iILLL1 = builder.uri;
        this.f5819IiL = builder.connection;
        this.f5823lLi1LL = builder.bitrate;
        this.f5821L11I = builder.key;
        this.f5824il = builder.emailAddress;
        this.f26080ILL = builder.phoneNumber;
        this.f5820Ll1 = builder.sessionInfo;
    }

    public int hashCode() {
        int iHashCode = (((((((((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f26079IL1Iii.hashCode()) * 31) + this.f26081ILil.hashCode()) * 31) + this.f5818IL.hashCode()) * 31) + this.f26078I1I.hashCode()) * 31) + this.f26082Ilil.hashCode()) * 31) + this.f5823lLi1LL) * 31;
        String str = this.f5820Ll1;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f5822iILLL1;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.f5824il;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26080ILL;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f5819IiL;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f5821L11I;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }
}
