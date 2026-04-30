package io.adjoe.sdk;

import android.text.TextUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class PlaytimeExtensions {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final PlaytimeExtensions f15879lLi1LL = new Builder().build();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30536I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30537IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30538ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f30539Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f15880IL;

    public static final class Builder {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f30540I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f30541IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f30542ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f30543Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f15881IL;

        @NotNull
        public final PlaytimeExtensions build() {
            return new PlaytimeExtensions(this.f30541IL1Iii, this.f30542ILil, this.f30540I1I, this.f15881IL, this.f30543Ilil);
        }

        @NotNull
        public final Builder setSubId1(@Nullable String str) {
            this.f30541IL1Iii = str;
            return this;
        }

        @NotNull
        public final Builder setSubId2(@Nullable String str) {
            this.f30542ILil = str;
            return this;
        }

        @NotNull
        public final Builder setSubId3(@Nullable String str) {
            this.f30540I1I = str;
            return this;
        }

        @NotNull
        public final Builder setSubId4(@Nullable String str) {
            this.f15881IL = str;
            return this;
        }

        @NotNull
        public final Builder setSubId5(@Nullable String str) {
            this.f30543Ilil = str;
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaytimeExtensions getEMPTY() {
            return PlaytimeExtensions.f15879lLi1LL;
        }
    }

    public static /* synthetic */ PlaytimeExtensions copy$default(PlaytimeExtensions playtimeExtensions, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playtimeExtensions.f30537IL1Iii;
        }
        if ((i & 2) != 0) {
            str2 = playtimeExtensions.f30538ILil;
        }
        if ((i & 4) != 0) {
            str3 = playtimeExtensions.f30536I1I;
        }
        if ((i & 8) != 0) {
            str4 = playtimeExtensions.f15880IL;
        }
        if ((i & 16) != 0) {
            str5 = playtimeExtensions.f30539Ilil;
        }
        String str6 = str5;
        String str7 = str3;
        return playtimeExtensions.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    public final String component1() {
        return this.f30537IL1Iii;
    }

    @Nullable
    public final String component2() {
        return this.f30538ILil;
    }

    @Nullable
    public final String component3() {
        return this.f30536I1I;
    }

    @Nullable
    public final String component4() {
        return this.f15880IL;
    }

    @Nullable
    public final String component5() {
        return this.f30539Ilil;
    }

    @NotNull
    public final PlaytimeExtensions copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        return new PlaytimeExtensions(str, str2, str3, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaytimeExtensions)) {
            return false;
        }
        PlaytimeExtensions playtimeExtensions = (PlaytimeExtensions) obj;
        return Intrinsics.areEqual(this.f30537IL1Iii, playtimeExtensions.f30537IL1Iii) && Intrinsics.areEqual(this.f30538ILil, playtimeExtensions.f30538ILil) && Intrinsics.areEqual(this.f30536I1I, playtimeExtensions.f30536I1I) && Intrinsics.areEqual(this.f15880IL, playtimeExtensions.f15880IL) && Intrinsics.areEqual(this.f30539Ilil, playtimeExtensions.f30539Ilil);
    }

    public int hashCode() {
        String str = this.f30537IL1Iii;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f30538ILil;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f30536I1I;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f15880IL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f30539Ilil;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public final Builder buildUpon() {
        return new Builder().setSubId1(this.f30537IL1Iii).setSubId2(this.f30538ILil).setSubId3(this.f30536I1I).setSubId4(this.f15880IL).setSubId5(this.f30539Ilil);
    }

    @Nullable
    public final String getSubId1() {
        return this.f30537IL1Iii;
    }

    @Nullable
    public final String getSubId2() {
        return this.f30538ILil;
    }

    @Nullable
    public final String getSubId3() {
        return this.f30536I1I;
    }

    @Nullable
    public final String getSubId4() {
        return this.f15880IL;
    }

    @Nullable
    public final String getSubId5() {
        return this.f30539Ilil;
    }

    @NotNull
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f30537IL1Iii)) {
            jSONObject.put("SubID1", this.f30537IL1Iii);
        }
        if (!TextUtils.isEmpty(this.f30538ILil)) {
            jSONObject.put("SubID2", this.f30538ILil);
        }
        if (!TextUtils.isEmpty(this.f30536I1I)) {
            jSONObject.put("SubID3", this.f30536I1I);
        }
        if (!TextUtils.isEmpty(this.f15880IL)) {
            jSONObject.put("SubID4", this.f15880IL);
        }
        if (!TextUtils.isEmpty(this.f30539Ilil)) {
            jSONObject.put("SubID5", this.f30539Ilil);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("PlaytimeExtensions(subId1=");
        sbIL1Iii.append(this.f30537IL1Iii);
        sbIL1Iii.append(", subId2=");
        sbIL1Iii.append(this.f30538ILil);
        sbIL1Iii.append(", subId3=");
        sbIL1Iii.append(this.f30536I1I);
        sbIL1Iii.append(", subId4=");
        sbIL1Iii.append(this.f15880IL);
        sbIL1Iii.append(", subId5=");
        sbIL1Iii.append(this.f30539Ilil);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }

    public PlaytimeExtensions(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.f30537IL1Iii = str;
        this.f30538ILil = str2;
        this.f30536I1I = str3;
        this.f15880IL = str4;
        this.f30539Ilil = str5;
    }
}
