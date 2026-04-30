package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/novelah/net/response/VotePopupInfoResp;", "", "playletEpisodesId", "", "shouldPopup", "", "voteInterval", "currentVotes", "", "Lcom/novelah/net/response/VoteSubtitleInfo;", "<init>", "(JZJLjava/util/List;)V", "getPlayletEpisodesId", "()J", "setPlayletEpisodesId", "(J)V", "getShouldPopup", "()Z", "setShouldPopup", "(Z)V", "getVoteInterval", "setVoteInterval", "getCurrentVotes", "()Ljava/util/List;", "setCurrentVotes", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VotePopupInfoResp {

    @NotNull
    private List<VoteSubtitleInfo> currentVotes;
    private long playletEpisodesId;
    private boolean shouldPopup;
    private long voteInterval;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VotePopupInfoResp copy$default(VotePopupInfoResp votePopupInfoResp, long j, boolean z, long j2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = votePopupInfoResp.playletEpisodesId;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            z = votePopupInfoResp.shouldPopup;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            j2 = votePopupInfoResp.voteInterval;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            list = votePopupInfoResp.currentVotes;
        }
        return votePopupInfoResp.copy(j3, z2, j4, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldPopup() {
        return this.shouldPopup;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getVoteInterval() {
        return this.voteInterval;
    }

    @NotNull
    public final List<VoteSubtitleInfo> component4() {
        return this.currentVotes;
    }

    @NotNull
    public final VotePopupInfoResp copy(long playletEpisodesId, boolean shouldPopup, long voteInterval, @NotNull List<VoteSubtitleInfo> currentVotes) {
        Intrinsics.checkNotNullParameter(currentVotes, "currentVotes");
        return new VotePopupInfoResp(playletEpisodesId, shouldPopup, voteInterval, currentVotes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VotePopupInfoResp)) {
            return false;
        }
        VotePopupInfoResp votePopupInfoResp = (VotePopupInfoResp) other;
        return this.playletEpisodesId == votePopupInfoResp.playletEpisodesId && this.shouldPopup == votePopupInfoResp.shouldPopup && this.voteInterval == votePopupInfoResp.voteInterval && Intrinsics.areEqual(this.currentVotes, votePopupInfoResp.currentVotes);
    }

    public int hashCode() {
        return (((((IL1Iii.IL1Iii(this.playletEpisodesId) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.shouldPopup)) * 31) + IL1Iii.IL1Iii(this.voteInterval)) * 31) + this.currentVotes.hashCode();
    }

    @NotNull
    public String toString() {
        return "VotePopupInfoResp(playletEpisodesId=" + this.playletEpisodesId + ", shouldPopup=" + this.shouldPopup + ", voteInterval=" + this.voteInterval + ", currentVotes=" + this.currentVotes + ")";
    }

    public VotePopupInfoResp(long j, boolean z, long j2, @NotNull List<VoteSubtitleInfo> currentVotes) {
        Intrinsics.checkNotNullParameter(currentVotes, "currentVotes");
        this.playletEpisodesId = j;
        this.shouldPopup = z;
        this.voteInterval = j2;
        this.currentVotes = currentVotes;
    }

    @NotNull
    public final List<VoteSubtitleInfo> getCurrentVotes() {
        return this.currentVotes;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final boolean getShouldPopup() {
        return this.shouldPopup;
    }

    public final long getVoteInterval() {
        return this.voteInterval;
    }

    public final void setCurrentVotes(@NotNull List<VoteSubtitleInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.currentVotes = list;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setShouldPopup(boolean z) {
        this.shouldPopup = z;
    }

    public final void setVoteInterval(long j) {
        this.voteInterval = j;
    }
}
