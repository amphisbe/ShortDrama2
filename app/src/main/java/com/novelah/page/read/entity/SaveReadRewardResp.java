package com.novelah.page.read.entity;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/novelah/page/read/entity/SaveReadRewardResp;", "Ljava/io/Serializable;", "rewardGold", "", "highestReward", "interstitialPlay", "existTask", "taskInfo", "Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;", "<init>", "(IIIILcom/novelah/page/read/entity/QueryReadRewardTaskInfo;)V", "getRewardGold", "()I", "setRewardGold", "(I)V", "getHighestReward", "setHighestReward", "getInterstitialPlay", "setInterstitialPlay", "getExistTask", "setExistTask", "getTaskInfo", "()Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;", "setTaskInfo", "(Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SaveReadRewardResp implements Serializable {
    private int existTask;
    private int highestReward;
    private int interstitialPlay;
    private int rewardGold;

    @Nullable
    private QueryReadRewardTaskInfo taskInfo;

    public SaveReadRewardResp() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public static /* synthetic */ SaveReadRewardResp copy$default(SaveReadRewardResp saveReadRewardResp, int i, int i2, int i3, int i4, QueryReadRewardTaskInfo queryReadRewardTaskInfo, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = saveReadRewardResp.rewardGold;
        }
        if ((i5 & 2) != 0) {
            i2 = saveReadRewardResp.highestReward;
        }
        if ((i5 & 4) != 0) {
            i3 = saveReadRewardResp.interstitialPlay;
        }
        if ((i5 & 8) != 0) {
            i4 = saveReadRewardResp.existTask;
        }
        if ((i5 & 16) != 0) {
            queryReadRewardTaskInfo = saveReadRewardResp.taskInfo;
        }
        QueryReadRewardTaskInfo queryReadRewardTaskInfo2 = queryReadRewardTaskInfo;
        int i6 = i3;
        return saveReadRewardResp.copy(i, i2, i6, i4, queryReadRewardTaskInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRewardGold() {
        return this.rewardGold;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHighestReward() {
        return this.highestReward;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInterstitialPlay() {
        return this.interstitialPlay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExistTask() {
        return this.existTask;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QueryReadRewardTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    @NotNull
    public final SaveReadRewardResp copy(int rewardGold, int highestReward, int interstitialPlay, int existTask, @Nullable QueryReadRewardTaskInfo taskInfo) {
        return new SaveReadRewardResp(rewardGold, highestReward, interstitialPlay, existTask, taskInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveReadRewardResp)) {
            return false;
        }
        SaveReadRewardResp saveReadRewardResp = (SaveReadRewardResp) other;
        return this.rewardGold == saveReadRewardResp.rewardGold && this.highestReward == saveReadRewardResp.highestReward && this.interstitialPlay == saveReadRewardResp.interstitialPlay && this.existTask == saveReadRewardResp.existTask && Intrinsics.areEqual(this.taskInfo, saveReadRewardResp.taskInfo);
    }

    public int hashCode() {
        int i = ((((((this.rewardGold * 31) + this.highestReward) * 31) + this.interstitialPlay) * 31) + this.existTask) * 31;
        QueryReadRewardTaskInfo queryReadRewardTaskInfo = this.taskInfo;
        return i + (queryReadRewardTaskInfo == null ? 0 : queryReadRewardTaskInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "SaveReadRewardResp(rewardGold=" + this.rewardGold + ", highestReward=" + this.highestReward + ", interstitialPlay=" + this.interstitialPlay + ", existTask=" + this.existTask + ", taskInfo=" + this.taskInfo + ")";
    }

    public SaveReadRewardResp(int i, int i2, int i3, int i4, @Nullable QueryReadRewardTaskInfo queryReadRewardTaskInfo) {
        this.rewardGold = i;
        this.highestReward = i2;
        this.interstitialPlay = i3;
        this.existTask = i4;
        this.taskInfo = queryReadRewardTaskInfo;
    }

    public final int getExistTask() {
        return this.existTask;
    }

    public final int getHighestReward() {
        return this.highestReward;
    }

    public final int getInterstitialPlay() {
        return this.interstitialPlay;
    }

    public final int getRewardGold() {
        return this.rewardGold;
    }

    @Nullable
    public final QueryReadRewardTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final void setExistTask(int i) {
        this.existTask = i;
    }

    public final void setHighestReward(int i) {
        this.highestReward = i;
    }

    public final void setInterstitialPlay(int i) {
        this.interstitialPlay = i;
    }

    public final void setRewardGold(int i) {
        this.rewardGold = i;
    }

    public final void setTaskInfo(@Nullable QueryReadRewardTaskInfo queryReadRewardTaskInfo) {
        this.taskInfo = queryReadRewardTaskInfo;
    }

    public /* synthetic */ SaveReadRewardResp(int i, int i2, int i3, int i4, QueryReadRewardTaskInfo queryReadRewardTaskInfo, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? null : queryReadRewardTaskInfo);
    }
}
