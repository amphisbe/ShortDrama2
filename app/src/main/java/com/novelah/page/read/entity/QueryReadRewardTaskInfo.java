package com.novelah.page.read.entity;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;", "Ljava/io/Serializable;", "taskId", "", "curPartRewardGold", "curPartTotalGold", "isCompleted", "remainGold", "rewardInfo", "Lcom/novelah/page/read/entity/RewardInfo;", "<init>", "(IIIIILcom/novelah/page/read/entity/RewardInfo;)V", "getTaskId", "()I", "setTaskId", "(I)V", "getCurPartRewardGold", "setCurPartRewardGold", "getCurPartTotalGold", "setCurPartTotalGold", "setCompleted", "getRemainGold", "setRemainGold", "getRewardInfo", "()Lcom/novelah/page/read/entity/RewardInfo;", "setRewardInfo", "(Lcom/novelah/page/read/entity/RewardInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueryReadRewardTaskInfo implements Serializable {
    private int curPartRewardGold;
    private int curPartTotalGold;
    private int isCompleted;
    private int remainGold;

    @Nullable
    private RewardInfo rewardInfo;
    private int taskId;

    public QueryReadRewardTaskInfo(int i, int i2, int i3, int i4, int i5, @Nullable RewardInfo rewardInfo) {
        this.taskId = i;
        this.curPartRewardGold = i2;
        this.curPartTotalGold = i3;
        this.isCompleted = i4;
        this.remainGold = i5;
        this.rewardInfo = rewardInfo;
    }

    public static /* synthetic */ QueryReadRewardTaskInfo copy$default(QueryReadRewardTaskInfo queryReadRewardTaskInfo, int i, int i2, int i3, int i4, int i5, RewardInfo rewardInfo, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = queryReadRewardTaskInfo.taskId;
        }
        if ((i6 & 2) != 0) {
            i2 = queryReadRewardTaskInfo.curPartRewardGold;
        }
        if ((i6 & 4) != 0) {
            i3 = queryReadRewardTaskInfo.curPartTotalGold;
        }
        if ((i6 & 8) != 0) {
            i4 = queryReadRewardTaskInfo.isCompleted;
        }
        if ((i6 & 16) != 0) {
            i5 = queryReadRewardTaskInfo.remainGold;
        }
        if ((i6 & 32) != 0) {
            rewardInfo = queryReadRewardTaskInfo.rewardInfo;
        }
        int i7 = i5;
        RewardInfo rewardInfo2 = rewardInfo;
        return queryReadRewardTaskInfo.copy(i, i2, i3, i4, i7, rewardInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurPartRewardGold() {
        return this.curPartRewardGold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCurPartTotalGold() {
        return this.curPartTotalGold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIsCompleted() {
        return this.isCompleted;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRemainGold() {
        return this.remainGold;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RewardInfo getRewardInfo() {
        return this.rewardInfo;
    }

    @NotNull
    public final QueryReadRewardTaskInfo copy(int taskId, int curPartRewardGold, int curPartTotalGold, int isCompleted, int remainGold, @Nullable RewardInfo rewardInfo) {
        return new QueryReadRewardTaskInfo(taskId, curPartRewardGold, curPartTotalGold, isCompleted, remainGold, rewardInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryReadRewardTaskInfo)) {
            return false;
        }
        QueryReadRewardTaskInfo queryReadRewardTaskInfo = (QueryReadRewardTaskInfo) other;
        return this.taskId == queryReadRewardTaskInfo.taskId && this.curPartRewardGold == queryReadRewardTaskInfo.curPartRewardGold && this.curPartTotalGold == queryReadRewardTaskInfo.curPartTotalGold && this.isCompleted == queryReadRewardTaskInfo.isCompleted && this.remainGold == queryReadRewardTaskInfo.remainGold && Intrinsics.areEqual(this.rewardInfo, queryReadRewardTaskInfo.rewardInfo);
    }

    public int hashCode() {
        int i = ((((((((this.taskId * 31) + this.curPartRewardGold) * 31) + this.curPartTotalGold) * 31) + this.isCompleted) * 31) + this.remainGold) * 31;
        RewardInfo rewardInfo = this.rewardInfo;
        return i + (rewardInfo == null ? 0 : rewardInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "QueryReadRewardTaskInfo(taskId=" + this.taskId + ", curPartRewardGold=" + this.curPartRewardGold + ", curPartTotalGold=" + this.curPartTotalGold + ", isCompleted=" + this.isCompleted + ", remainGold=" + this.remainGold + ", rewardInfo=" + this.rewardInfo + ")";
    }

    public final int getCurPartRewardGold() {
        return this.curPartRewardGold;
    }

    public final int getCurPartTotalGold() {
        return this.curPartTotalGold;
    }

    public final int getRemainGold() {
        return this.remainGold;
    }

    @Nullable
    public final RewardInfo getRewardInfo() {
        return this.rewardInfo;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final int isCompleted() {
        return this.isCompleted;
    }

    public final void setCompleted(int i) {
        this.isCompleted = i;
    }

    public final void setCurPartRewardGold(int i) {
        this.curPartRewardGold = i;
    }

    public final void setCurPartTotalGold(int i) {
        this.curPartTotalGold = i;
    }

    public final void setRemainGold(int i) {
        this.remainGold = i;
    }

    public final void setRewardInfo(@Nullable RewardInfo rewardInfo) {
        this.rewardInfo = rewardInfo;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }

    public /* synthetic */ QueryReadRewardTaskInfo(int i, int i2, int i3, int i4, int i5, RewardInfo rewardInfo, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, (i6 & 32) != 0 ? null : rewardInfo);
    }
}
