package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "", "taskId", "", "periodId", "watchedVideoCount", "requiredVideoCount", "<init>", "(IIII)V", "getTaskId", "()I", "setTaskId", "(I)V", "getPeriodId", "setPeriodId", "getWatchedVideoCount", "setWatchedVideoCount", "getRequiredVideoCount", "setRequiredVideoCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsReviveResp {
    private int periodId;
    private int requiredVideoCount;
    private int taskId;
    private int watchedVideoCount;

    public static /* synthetic */ DailyTaskBillionPointsReviveResp copy$default(DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = dailyTaskBillionPointsReviveResp.taskId;
        }
        if ((i5 & 2) != 0) {
            i2 = dailyTaskBillionPointsReviveResp.periodId;
        }
        if ((i5 & 4) != 0) {
            i3 = dailyTaskBillionPointsReviveResp.watchedVideoCount;
        }
        if ((i5 & 8) != 0) {
            i4 = dailyTaskBillionPointsReviveResp.requiredVideoCount;
        }
        return dailyTaskBillionPointsReviveResp.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPeriodId() {
        return this.periodId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWatchedVideoCount() {
        return this.watchedVideoCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRequiredVideoCount() {
        return this.requiredVideoCount;
    }

    @NotNull
    public final DailyTaskBillionPointsReviveResp copy(int taskId, int periodId, int watchedVideoCount, int requiredVideoCount) {
        return new DailyTaskBillionPointsReviveResp(taskId, periodId, watchedVideoCount, requiredVideoCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsReviveResp)) {
            return false;
        }
        DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp = (DailyTaskBillionPointsReviveResp) other;
        return this.taskId == dailyTaskBillionPointsReviveResp.taskId && this.periodId == dailyTaskBillionPointsReviveResp.periodId && this.watchedVideoCount == dailyTaskBillionPointsReviveResp.watchedVideoCount && this.requiredVideoCount == dailyTaskBillionPointsReviveResp.requiredVideoCount;
    }

    public int hashCode() {
        return (((((this.taskId * 31) + this.periodId) * 31) + this.watchedVideoCount) * 31) + this.requiredVideoCount;
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsReviveResp(taskId=" + this.taskId + ", periodId=" + this.periodId + ", watchedVideoCount=" + this.watchedVideoCount + ", requiredVideoCount=" + this.requiredVideoCount + ")";
    }

    public final int getPeriodId() {
        return this.periodId;
    }

    public final int getRequiredVideoCount() {
        return this.requiredVideoCount;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final int getWatchedVideoCount() {
        return this.watchedVideoCount;
    }

    public final void setPeriodId(int i) {
        this.periodId = i;
    }

    public final void setRequiredVideoCount(int i) {
        this.requiredVideoCount = i;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }

    public final void setWatchedVideoCount(int i) {
        this.watchedVideoCount = i;
    }

    public DailyTaskBillionPointsReviveResp(int i, int i2, int i3, int i4) {
        this.taskId = i;
        this.periodId = i2;
        this.watchedVideoCount = i3;
        this.requiredVideoCount = i4;
    }
}
