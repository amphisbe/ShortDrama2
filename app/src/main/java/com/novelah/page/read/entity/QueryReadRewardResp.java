package com.novelah.page.read.entity;

import androidx.core.app.FrameMetricsAggregator;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003Je\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/novelah/page/read/entity/QueryReadRewardResp;", "Ljava/io/Serializable;", "readMinute", "", "accumulatedPoints", "readLevel", "readSeconds", "highestReward", "limitGoldPerDay", "advertising", "existTask", "taskInfo", "Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;", "<init>", "(IIIIIIIILcom/novelah/page/read/entity/QueryReadRewardTaskInfo;)V", "getReadMinute", "()I", "setReadMinute", "(I)V", "getAccumulatedPoints", "setAccumulatedPoints", "getReadLevel", "setReadLevel", "getReadSeconds", "setReadSeconds", "getHighestReward", "setHighestReward", "getLimitGoldPerDay", "setLimitGoldPerDay", "getAdvertising", "setAdvertising", "getExistTask", "setExistTask", "getTaskInfo", "()Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;", "setTaskInfo", "(Lcom/novelah/page/read/entity/QueryReadRewardTaskInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueryReadRewardResp implements Serializable {
    private int accumulatedPoints;
    private int advertising;
    private int existTask;
    private int highestReward;
    private int limitGoldPerDay;
    private int readLevel;
    private int readMinute;
    private int readSeconds;

    @Nullable
    private QueryReadRewardTaskInfo taskInfo;

    public QueryReadRewardResp() {
        this(0, 0, 0, 0, 0, 0, 0, 0, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ QueryReadRewardResp copy$default(QueryReadRewardResp queryReadRewardResp, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, QueryReadRewardTaskInfo queryReadRewardTaskInfo, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i = queryReadRewardResp.readMinute;
        }
        if ((i9 & 2) != 0) {
            i2 = queryReadRewardResp.accumulatedPoints;
        }
        if ((i9 & 4) != 0) {
            i3 = queryReadRewardResp.readLevel;
        }
        if ((i9 & 8) != 0) {
            i4 = queryReadRewardResp.readSeconds;
        }
        if ((i9 & 16) != 0) {
            i5 = queryReadRewardResp.highestReward;
        }
        if ((i9 & 32) != 0) {
            i6 = queryReadRewardResp.limitGoldPerDay;
        }
        if ((i9 & 64) != 0) {
            i7 = queryReadRewardResp.advertising;
        }
        if ((i9 & 128) != 0) {
            i8 = queryReadRewardResp.existTask;
        }
        if ((i9 & 256) != 0) {
            queryReadRewardTaskInfo = queryReadRewardResp.taskInfo;
        }
        int i10 = i8;
        QueryReadRewardTaskInfo queryReadRewardTaskInfo2 = queryReadRewardTaskInfo;
        int i11 = i6;
        int i12 = i7;
        int i13 = i5;
        int i14 = i3;
        return queryReadRewardResp.copy(i, i2, i14, i4, i13, i11, i12, i10, queryReadRewardTaskInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getReadMinute() {
        return this.readMinute;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAccumulatedPoints() {
        return this.accumulatedPoints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReadLevel() {
        return this.readLevel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReadSeconds() {
        return this.readSeconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHighestReward() {
        return this.highestReward;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLimitGoldPerDay() {
        return this.limitGoldPerDay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAdvertising() {
        return this.advertising;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getExistTask() {
        return this.existTask;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final QueryReadRewardTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    @NotNull
    public final QueryReadRewardResp copy(int readMinute, int accumulatedPoints, int readLevel, int readSeconds, int highestReward, int limitGoldPerDay, int advertising, int existTask, @Nullable QueryReadRewardTaskInfo taskInfo) {
        return new QueryReadRewardResp(readMinute, accumulatedPoints, readLevel, readSeconds, highestReward, limitGoldPerDay, advertising, existTask, taskInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryReadRewardResp)) {
            return false;
        }
        QueryReadRewardResp queryReadRewardResp = (QueryReadRewardResp) other;
        return this.readMinute == queryReadRewardResp.readMinute && this.accumulatedPoints == queryReadRewardResp.accumulatedPoints && this.readLevel == queryReadRewardResp.readLevel && this.readSeconds == queryReadRewardResp.readSeconds && this.highestReward == queryReadRewardResp.highestReward && this.limitGoldPerDay == queryReadRewardResp.limitGoldPerDay && this.advertising == queryReadRewardResp.advertising && this.existTask == queryReadRewardResp.existTask && Intrinsics.areEqual(this.taskInfo, queryReadRewardResp.taskInfo);
    }

    public int hashCode() {
        int i = ((((((((((((((this.readMinute * 31) + this.accumulatedPoints) * 31) + this.readLevel) * 31) + this.readSeconds) * 31) + this.highestReward) * 31) + this.limitGoldPerDay) * 31) + this.advertising) * 31) + this.existTask) * 31;
        QueryReadRewardTaskInfo queryReadRewardTaskInfo = this.taskInfo;
        return i + (queryReadRewardTaskInfo == null ? 0 : queryReadRewardTaskInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "QueryReadRewardResp(readMinute=" + this.readMinute + ", accumulatedPoints=" + this.accumulatedPoints + ", readLevel=" + this.readLevel + ", readSeconds=" + this.readSeconds + ", highestReward=" + this.highestReward + ", limitGoldPerDay=" + this.limitGoldPerDay + ", advertising=" + this.advertising + ", existTask=" + this.existTask + ", taskInfo=" + this.taskInfo + ")";
    }

    public QueryReadRewardResp(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @Nullable QueryReadRewardTaskInfo queryReadRewardTaskInfo) {
        this.readMinute = i;
        this.accumulatedPoints = i2;
        this.readLevel = i3;
        this.readSeconds = i4;
        this.highestReward = i5;
        this.limitGoldPerDay = i6;
        this.advertising = i7;
        this.existTask = i8;
        this.taskInfo = queryReadRewardTaskInfo;
    }

    public final int getAccumulatedPoints() {
        return this.accumulatedPoints;
    }

    public final int getAdvertising() {
        return this.advertising;
    }

    public final int getExistTask() {
        return this.existTask;
    }

    public final int getHighestReward() {
        return this.highestReward;
    }

    public final int getLimitGoldPerDay() {
        return this.limitGoldPerDay;
    }

    public final int getReadLevel() {
        return this.readLevel;
    }

    public final int getReadMinute() {
        return this.readMinute;
    }

    public final int getReadSeconds() {
        return this.readSeconds;
    }

    @Nullable
    public final QueryReadRewardTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final void setAccumulatedPoints(int i) {
        this.accumulatedPoints = i;
    }

    public final void setAdvertising(int i) {
        this.advertising = i;
    }

    public final void setExistTask(int i) {
        this.existTask = i;
    }

    public final void setHighestReward(int i) {
        this.highestReward = i;
    }

    public final void setLimitGoldPerDay(int i) {
        this.limitGoldPerDay = i;
    }

    public final void setReadLevel(int i) {
        this.readLevel = i;
    }

    public final void setReadMinute(int i) {
        this.readMinute = i;
    }

    public final void setReadSeconds(int i) {
        this.readSeconds = i;
    }

    public final void setTaskInfo(@Nullable QueryReadRewardTaskInfo queryReadRewardTaskInfo) {
        this.taskInfo = queryReadRewardTaskInfo;
    }

    public /* synthetic */ QueryReadRewardResp(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, QueryReadRewardTaskInfo queryReadRewardTaskInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i, (i9 & 2) != 0 ? 0 : i2, (i9 & 4) != 0 ? 0 : i3, (i9 & 8) != 0 ? 0 : i4, (i9 & 16) != 0 ? 0 : i5, (i9 & 32) != 0 ? 0 : i6, (i9 & 64) != 0 ? 0 : i7, (i9 & 128) != 0 ? 0 : i8, (i9 & 256) != 0 ? null : queryReadRewardTaskInfo);
    }
}
