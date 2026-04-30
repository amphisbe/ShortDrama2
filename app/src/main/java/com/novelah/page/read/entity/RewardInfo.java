package com.novelah.page.read.entity;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/read/entity/RewardInfo;", "Ljava/io/Serializable;", "rewardId", "", "rewardGold", "<init>", "(II)V", "getRewardId", "()I", "setRewardId", "(I)V", "getRewardGold", "setRewardGold", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RewardInfo implements Serializable {
    private int rewardGold;
    private int rewardId;

    public static /* synthetic */ RewardInfo copy$default(RewardInfo rewardInfo, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = rewardInfo.rewardId;
        }
        if ((i3 & 2) != 0) {
            i2 = rewardInfo.rewardGold;
        }
        return rewardInfo.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRewardId() {
        return this.rewardId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    public final RewardInfo copy(int rewardId, int rewardGold) {
        return new RewardInfo(rewardId, rewardGold);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardInfo)) {
            return false;
        }
        RewardInfo rewardInfo = (RewardInfo) other;
        return this.rewardId == rewardInfo.rewardId && this.rewardGold == rewardInfo.rewardGold;
    }

    public int hashCode() {
        return (this.rewardId * 31) + this.rewardGold;
    }

    @NotNull
    public String toString() {
        return "RewardInfo(rewardId=" + this.rewardId + ", rewardGold=" + this.rewardGold + ")";
    }

    public final int getRewardGold() {
        return this.rewardGold;
    }

    public final int getRewardId() {
        return this.rewardId;
    }

    public final void setRewardGold(int i) {
        this.rewardGold = i;
    }

    public final void setRewardId(int i) {
        this.rewardId = i;
    }

    public RewardInfo(int i, int i2) {
        this.rewardId = i;
        this.rewardGold = i2;
    }
}
