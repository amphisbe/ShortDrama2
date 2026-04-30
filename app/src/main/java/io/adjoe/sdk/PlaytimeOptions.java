package io.adjoe.sdk;

import io.adjoe.sdk.Playtime;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class PlaytimeOptions {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Playtime.CampaignType f30544I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30545IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30546ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public PlaytimeParams f30547Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public PlaytimeUserProfile f15882IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f15883iILLL1 = "java";

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public PlaytimeExtensions f15884lLi1LL;

    @Nullable
    public final String getApplicationProcessName() {
        return this.f30546ILil;
    }

    @Nullable
    public final Playtime.CampaignType getCampaignType() {
        return this.f30544I1I;
    }

    @NotNull
    public final PlaytimeExtensions getExtensions() {
        PlaytimeExtensions playtimeExtensions = this.f15884lLi1LL;
        return playtimeExtensions == null ? PlaytimeExtensions.Companion.getEMPTY() : playtimeExtensions;
    }

    @NotNull
    public final PlaytimeParams getParams() {
        PlaytimeParams playtimeParams = this.f30547Ilil;
        return playtimeParams == null ? PlaytimeParams.EMPTY : playtimeParams;
    }

    @Nullable
    public final String getUserId() {
        return this.f30545IL1Iii;
    }

    @Nullable
    public final PlaytimeUserProfile getUserProfile() {
        return this.f15882IL;
    }

    @Nullable
    public final String getWrapper() {
        return this.f15883iILLL1;
    }

    @NotNull
    public final PlaytimeOptions setApplicationProcessName(@Nullable String str) {
        this.f30546ILil = str;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setCampaignType(@NotNull Playtime.CampaignType campaignType) {
        Intrinsics.checkNotNullParameter(campaignType, "campaignType");
        this.f30544I1I = campaignType;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setExtensions(@NotNull PlaytimeExtensions extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.f15884lLi1LL = extensions;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setParams(@Nullable PlaytimeParams playtimeParams) {
        this.f30547Ilil = playtimeParams;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setUserId(@Nullable String str) {
        if (str != null && str.length() != 0) {
            this.f30545IL1Iii = str;
        }
        return this;
    }

    @NotNull
    public final PlaytimeOptions setUserProfile(@Nullable PlaytimeUserProfile playtimeUserProfile) {
        this.f15882IL = playtimeUserProfile;
        return this;
    }

    public final void setWrapper(@Nullable String str) {
        this.f15883iILLL1 = str;
    }

    public final void w(@Nullable String str) {
        this.f15883iILLL1 = str;
    }
}
