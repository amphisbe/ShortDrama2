package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003JU\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u00101\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0006HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00065"}, d2 = {"Lcom/novelah/net/response/VoteSubtitleInfo;", "", "startTime", "", "endTime", "reward", "", "options", "", "Lcom/novelah/net/response/SubtitleInfo;", "endTimeMillis", "", "startTimeMillis", "hasShownVotePopup", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;JJZ)V", "getStartTime", "()Ljava/lang/String;", "setStartTime", "(Ljava/lang/String;)V", "getEndTime", "setEndTime", "getReward", "()I", "setReward", "(I)V", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "getEndTimeMillis", "()J", "setEndTimeMillis", "(J)V", "getStartTimeMillis", "setStartTimeMillis", "getHasShownVotePopup", "()Z", "setHasShownVotePopup", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoteSubtitleInfo {

    @NotNull
    private String endTime;
    private long endTimeMillis;
    private boolean hasShownVotePopup;

    @NotNull
    private List<SubtitleInfo> options;
    private int reward;

    @NotNull
    private String startTime;
    private long startTimeMillis;

    public VoteSubtitleInfo(@NotNull String startTime, @NotNull String endTime, int i, @NotNull List<SubtitleInfo> options, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(options, "options");
        this.startTime = startTime;
        this.endTime = endTime;
        this.reward = i;
        this.options = options;
        this.endTimeMillis = j;
        this.startTimeMillis = j2;
        this.hasShownVotePopup = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoteSubtitleInfo copy$default(VoteSubtitleInfo voteSubtitleInfo, String str, String str2, int i, List list, long j, long j2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = voteSubtitleInfo.startTime;
        }
        if ((i2 & 2) != 0) {
            str2 = voteSubtitleInfo.endTime;
        }
        if ((i2 & 4) != 0) {
            i = voteSubtitleInfo.reward;
        }
        if ((i2 & 8) != 0) {
            list = voteSubtitleInfo.options;
        }
        if ((i2 & 16) != 0) {
            j = voteSubtitleInfo.endTimeMillis;
        }
        if ((i2 & 32) != 0) {
            j2 = voteSubtitleInfo.startTimeMillis;
        }
        if ((i2 & 64) != 0) {
            z = voteSubtitleInfo.hasShownVotePopup;
        }
        boolean z2 = z;
        long j3 = j2;
        long j4 = j;
        return voteSubtitleInfo.copy(str, str2, i, list, j4, j3, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReward() {
        return this.reward;
    }

    @NotNull
    public final List<SubtitleInfo> component4() {
        return this.options;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEndTimeMillis() {
        return this.endTimeMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasShownVotePopup() {
        return this.hasShownVotePopup;
    }

    @NotNull
    public final VoteSubtitleInfo copy(@NotNull String startTime, @NotNull String endTime, int reward, @NotNull List<SubtitleInfo> options, long endTimeMillis, long startTimeMillis, boolean hasShownVotePopup) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(options, "options");
        return new VoteSubtitleInfo(startTime, endTime, reward, options, endTimeMillis, startTimeMillis, hasShownVotePopup);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteSubtitleInfo)) {
            return false;
        }
        VoteSubtitleInfo voteSubtitleInfo = (VoteSubtitleInfo) other;
        return Intrinsics.areEqual(this.startTime, voteSubtitleInfo.startTime) && Intrinsics.areEqual(this.endTime, voteSubtitleInfo.endTime) && this.reward == voteSubtitleInfo.reward && Intrinsics.areEqual(this.options, voteSubtitleInfo.options) && this.endTimeMillis == voteSubtitleInfo.endTimeMillis && this.startTimeMillis == voteSubtitleInfo.startTimeMillis && this.hasShownVotePopup == voteSubtitleInfo.hasShownVotePopup;
    }

    public int hashCode() {
        return (((((((((((this.startTime.hashCode() * 31) + this.endTime.hashCode()) * 31) + this.reward) * 31) + this.options.hashCode()) * 31) + IL1Iii.IL1Iii(this.endTimeMillis)) * 31) + IL1Iii.IL1Iii(this.startTimeMillis)) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.hasShownVotePopup);
    }

    @NotNull
    public String toString() {
        return "VoteSubtitleInfo(startTime=" + this.startTime + ", endTime=" + this.endTime + ", reward=" + this.reward + ", options=" + this.options + ", endTimeMillis=" + this.endTimeMillis + ", startTimeMillis=" + this.startTimeMillis + ", hasShownVotePopup=" + this.hasShownVotePopup + ")";
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    public final long getEndTimeMillis() {
        return this.endTimeMillis;
    }

    public final boolean getHasShownVotePopup() {
        return this.hasShownVotePopup;
    }

    @NotNull
    public final List<SubtitleInfo> getOptions() {
        return this.options;
    }

    public final int getReward() {
        return this.reward;
    }

    @NotNull
    public final String getStartTime() {
        return this.startTime;
    }

    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    public final void setEndTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endTime = str;
    }

    public final void setEndTimeMillis(long j) {
        this.endTimeMillis = j;
    }

    public final void setHasShownVotePopup(boolean z) {
        this.hasShownVotePopup = z;
    }

    public final void setOptions(@NotNull List<SubtitleInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.options = list;
    }

    public final void setReward(int i) {
        this.reward = i;
    }

    public final void setStartTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startTime = str;
    }

    public final void setStartTimeMillis(long j) {
        this.startTimeMillis = j;
    }

    public /* synthetic */ VoteSubtitleInfo(String str, String str2, int i, List list, long j, long j2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, list, j, j2, (i2 & 64) != 0 ? false : z);
    }
}
