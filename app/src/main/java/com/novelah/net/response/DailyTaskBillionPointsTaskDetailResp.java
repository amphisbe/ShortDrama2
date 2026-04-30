package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsTaskDetailResp;", "", "taskId", "", "periodId", "joinUserCount", "periodNo", "periodsRewardPoints", "periodsRewardPointsFormat", "", "<init>", "(IIIIILjava/lang/String;)V", "getTaskId", "()I", "setTaskId", "(I)V", "getPeriodId", "setPeriodId", "getJoinUserCount", "setJoinUserCount", "getPeriodNo", "setPeriodNo", "getPeriodsRewardPoints", "setPeriodsRewardPoints", "getPeriodsRewardPointsFormat", "()Ljava/lang/String;", "setPeriodsRewardPointsFormat", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsTaskDetailResp {
    private int joinUserCount;
    private int periodId;
    private int periodNo;
    private int periodsRewardPoints;

    @NotNull
    private String periodsRewardPointsFormat;
    private int taskId;

    public static /* synthetic */ DailyTaskBillionPointsTaskDetailResp copy$default(DailyTaskBillionPointsTaskDetailResp dailyTaskBillionPointsTaskDetailResp, int i, int i2, int i3, int i4, int i5, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = dailyTaskBillionPointsTaskDetailResp.taskId;
        }
        if ((i6 & 2) != 0) {
            i2 = dailyTaskBillionPointsTaskDetailResp.periodId;
        }
        if ((i6 & 4) != 0) {
            i3 = dailyTaskBillionPointsTaskDetailResp.joinUserCount;
        }
        if ((i6 & 8) != 0) {
            i4 = dailyTaskBillionPointsTaskDetailResp.periodNo;
        }
        if ((i6 & 16) != 0) {
            i5 = dailyTaskBillionPointsTaskDetailResp.periodsRewardPoints;
        }
        if ((i6 & 32) != 0) {
            str = dailyTaskBillionPointsTaskDetailResp.periodsRewardPointsFormat;
        }
        int i7 = i5;
        String str2 = str;
        return dailyTaskBillionPointsTaskDetailResp.copy(i, i2, i3, i4, i7, str2);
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
    public final int getJoinUserCount() {
        return this.joinUserCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPeriodNo() {
        return this.periodNo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPeriodsRewardPoints() {
        return this.periodsRewardPoints;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    @NotNull
    public final DailyTaskBillionPointsTaskDetailResp copy(int taskId, int periodId, int joinUserCount, int periodNo, int periodsRewardPoints, @NotNull String periodsRewardPointsFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        return new DailyTaskBillionPointsTaskDetailResp(taskId, periodId, joinUserCount, periodNo, periodsRewardPoints, periodsRewardPointsFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsTaskDetailResp)) {
            return false;
        }
        DailyTaskBillionPointsTaskDetailResp dailyTaskBillionPointsTaskDetailResp = (DailyTaskBillionPointsTaskDetailResp) other;
        return this.taskId == dailyTaskBillionPointsTaskDetailResp.taskId && this.periodId == dailyTaskBillionPointsTaskDetailResp.periodId && this.joinUserCount == dailyTaskBillionPointsTaskDetailResp.joinUserCount && this.periodNo == dailyTaskBillionPointsTaskDetailResp.periodNo && this.periodsRewardPoints == dailyTaskBillionPointsTaskDetailResp.periodsRewardPoints && Intrinsics.areEqual(this.periodsRewardPointsFormat, dailyTaskBillionPointsTaskDetailResp.periodsRewardPointsFormat);
    }

    public int hashCode() {
        return (((((((((this.taskId * 31) + this.periodId) * 31) + this.joinUserCount) * 31) + this.periodNo) * 31) + this.periodsRewardPoints) * 31) + this.periodsRewardPointsFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsTaskDetailResp(taskId=" + this.taskId + ", periodId=" + this.periodId + ", joinUserCount=" + this.joinUserCount + ", periodNo=" + this.periodNo + ", periodsRewardPoints=" + this.periodsRewardPoints + ", periodsRewardPointsFormat=" + this.periodsRewardPointsFormat + ")";
    }

    public DailyTaskBillionPointsTaskDetailResp(int i, int i2, int i3, int i4, int i5, @NotNull String periodsRewardPointsFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        this.taskId = i;
        this.periodId = i2;
        this.joinUserCount = i3;
        this.periodNo = i4;
        this.periodsRewardPoints = i5;
        this.periodsRewardPointsFormat = periodsRewardPointsFormat;
    }

    public final int getJoinUserCount() {
        return this.joinUserCount;
    }

    public final int getPeriodId() {
        return this.periodId;
    }

    public final int getPeriodNo() {
        return this.periodNo;
    }

    public final int getPeriodsRewardPoints() {
        return this.periodsRewardPoints;
    }

    @NotNull
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final void setJoinUserCount(int i) {
        this.joinUserCount = i;
    }

    public final void setPeriodId(int i) {
        this.periodId = i;
    }

    public final void setPeriodNo(int i) {
        this.periodNo = i;
    }

    public final void setPeriodsRewardPoints(int i) {
        this.periodsRewardPoints = i;
    }

    public final void setPeriodsRewardPointsFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.periodsRewardPointsFormat = str;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }
}
