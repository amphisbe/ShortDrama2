package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0011HÆ\u0003J\u008b\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010A\u001a\u00020\u00112\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u00100\"\u0004\b1\u00102¨\u0006F"}, d2 = {"Lcom/novelah/net/response/QueryHeChengTaskDetailResp;", "", "taskId", "", "beginTimeLocal", "endTimeLocal", "concatCardName", "rewardType", "rewardPointsStr", "monetaryUnit", "rewardCashStr", "rewardOther", "countDownTime", "", "taskTitle", "totalHeChengCount", "isShowRankingList", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Z)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getBeginTimeLocal", "setBeginTimeLocal", "getEndTimeLocal", "setEndTimeLocal", "getConcatCardName", "setConcatCardName", "getRewardType", "setRewardType", "getRewardPointsStr", "setRewardPointsStr", "getMonetaryUnit", "setMonetaryUnit", "getRewardCashStr", "setRewardCashStr", "getRewardOther", "setRewardOther", "getCountDownTime", "()J", "setCountDownTime", "(J)V", "getTaskTitle", "setTaskTitle", "getTotalHeChengCount", "setTotalHeChengCount", "()Z", "setShowRankingList", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueryHeChengTaskDetailResp {

    @NotNull
    private String beginTimeLocal;

    @NotNull
    private String concatCardName;
    private long countDownTime;

    @NotNull
    private String endTimeLocal;
    private boolean isShowRankingList;

    @NotNull
    private String monetaryUnit;

    @NotNull
    private String rewardCashStr;

    @NotNull
    private String rewardOther;

    @NotNull
    private String rewardPointsStr;

    @NotNull
    private String rewardType;

    @NotNull
    private String taskId;

    @NotNull
    private String taskTitle;

    @NotNull
    private String totalHeChengCount;

    public QueryHeChengTaskDetailResp(@NotNull String taskId, @NotNull String beginTimeLocal, @NotNull String endTimeLocal, @NotNull String concatCardName, @NotNull String rewardType, @NotNull String rewardPointsStr, @NotNull String monetaryUnit, @NotNull String rewardCashStr, @NotNull String rewardOther, long j, @NotNull String taskTitle, @NotNull String totalHeChengCount, boolean z) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(beginTimeLocal, "beginTimeLocal");
        Intrinsics.checkNotNullParameter(endTimeLocal, "endTimeLocal");
        Intrinsics.checkNotNullParameter(concatCardName, "concatCardName");
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        Intrinsics.checkNotNullParameter(rewardPointsStr, "rewardPointsStr");
        Intrinsics.checkNotNullParameter(monetaryUnit, "monetaryUnit");
        Intrinsics.checkNotNullParameter(rewardCashStr, "rewardCashStr");
        Intrinsics.checkNotNullParameter(rewardOther, "rewardOther");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(totalHeChengCount, "totalHeChengCount");
        this.taskId = taskId;
        this.beginTimeLocal = beginTimeLocal;
        this.endTimeLocal = endTimeLocal;
        this.concatCardName = concatCardName;
        this.rewardType = rewardType;
        this.rewardPointsStr = rewardPointsStr;
        this.monetaryUnit = monetaryUnit;
        this.rewardCashStr = rewardCashStr;
        this.rewardOther = rewardOther;
        this.countDownTime = j;
        this.taskTitle = taskTitle;
        this.totalHeChengCount = totalHeChengCount;
        this.isShowRankingList = z;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getCountDownTime() {
        return this.countDownTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTotalHeChengCount() {
        return this.totalHeChengCount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsShowRankingList() {
        return this.isShowRankingList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBeginTimeLocal() {
        return this.beginTimeLocal;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndTimeLocal() {
        return this.endTimeLocal;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConcatCardName() {
        return this.concatCardName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRewardType() {
        return this.rewardType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRewardPointsStr() {
        return this.rewardPointsStr;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMonetaryUnit() {
        return this.monetaryUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRewardCashStr() {
        return this.rewardCashStr;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRewardOther() {
        return this.rewardOther;
    }

    @NotNull
    public final QueryHeChengTaskDetailResp copy(@NotNull String taskId, @NotNull String beginTimeLocal, @NotNull String endTimeLocal, @NotNull String concatCardName, @NotNull String rewardType, @NotNull String rewardPointsStr, @NotNull String monetaryUnit, @NotNull String rewardCashStr, @NotNull String rewardOther, long countDownTime, @NotNull String taskTitle, @NotNull String totalHeChengCount, boolean isShowRankingList) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(beginTimeLocal, "beginTimeLocal");
        Intrinsics.checkNotNullParameter(endTimeLocal, "endTimeLocal");
        Intrinsics.checkNotNullParameter(concatCardName, "concatCardName");
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        Intrinsics.checkNotNullParameter(rewardPointsStr, "rewardPointsStr");
        Intrinsics.checkNotNullParameter(monetaryUnit, "monetaryUnit");
        Intrinsics.checkNotNullParameter(rewardCashStr, "rewardCashStr");
        Intrinsics.checkNotNullParameter(rewardOther, "rewardOther");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(totalHeChengCount, "totalHeChengCount");
        return new QueryHeChengTaskDetailResp(taskId, beginTimeLocal, endTimeLocal, concatCardName, rewardType, rewardPointsStr, monetaryUnit, rewardCashStr, rewardOther, countDownTime, taskTitle, totalHeChengCount, isShowRankingList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryHeChengTaskDetailResp)) {
            return false;
        }
        QueryHeChengTaskDetailResp queryHeChengTaskDetailResp = (QueryHeChengTaskDetailResp) other;
        return Intrinsics.areEqual(this.taskId, queryHeChengTaskDetailResp.taskId) && Intrinsics.areEqual(this.beginTimeLocal, queryHeChengTaskDetailResp.beginTimeLocal) && Intrinsics.areEqual(this.endTimeLocal, queryHeChengTaskDetailResp.endTimeLocal) && Intrinsics.areEqual(this.concatCardName, queryHeChengTaskDetailResp.concatCardName) && Intrinsics.areEqual(this.rewardType, queryHeChengTaskDetailResp.rewardType) && Intrinsics.areEqual(this.rewardPointsStr, queryHeChengTaskDetailResp.rewardPointsStr) && Intrinsics.areEqual(this.monetaryUnit, queryHeChengTaskDetailResp.monetaryUnit) && Intrinsics.areEqual(this.rewardCashStr, queryHeChengTaskDetailResp.rewardCashStr) && Intrinsics.areEqual(this.rewardOther, queryHeChengTaskDetailResp.rewardOther) && this.countDownTime == queryHeChengTaskDetailResp.countDownTime && Intrinsics.areEqual(this.taskTitle, queryHeChengTaskDetailResp.taskTitle) && Intrinsics.areEqual(this.totalHeChengCount, queryHeChengTaskDetailResp.totalHeChengCount) && this.isShowRankingList == queryHeChengTaskDetailResp.isShowRankingList;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.taskId.hashCode() * 31) + this.beginTimeLocal.hashCode()) * 31) + this.endTimeLocal.hashCode()) * 31) + this.concatCardName.hashCode()) * 31) + this.rewardType.hashCode()) * 31) + this.rewardPointsStr.hashCode()) * 31) + this.monetaryUnit.hashCode()) * 31) + this.rewardCashStr.hashCode()) * 31) + this.rewardOther.hashCode()) * 31) + IL1Iii.IL1Iii(this.countDownTime)) * 31) + this.taskTitle.hashCode()) * 31) + this.totalHeChengCount.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.isShowRankingList);
    }

    @NotNull
    public String toString() {
        return "QueryHeChengTaskDetailResp(taskId=" + this.taskId + ", beginTimeLocal=" + this.beginTimeLocal + ", endTimeLocal=" + this.endTimeLocal + ", concatCardName=" + this.concatCardName + ", rewardType=" + this.rewardType + ", rewardPointsStr=" + this.rewardPointsStr + ", monetaryUnit=" + this.monetaryUnit + ", rewardCashStr=" + this.rewardCashStr + ", rewardOther=" + this.rewardOther + ", countDownTime=" + this.countDownTime + ", taskTitle=" + this.taskTitle + ", totalHeChengCount=" + this.totalHeChengCount + ", isShowRankingList=" + this.isShowRankingList + ")";
    }

    @NotNull
    public final String getBeginTimeLocal() {
        return this.beginTimeLocal;
    }

    @NotNull
    public final String getConcatCardName() {
        return this.concatCardName;
    }

    public final long getCountDownTime() {
        return this.countDownTime;
    }

    @NotNull
    public final String getEndTimeLocal() {
        return this.endTimeLocal;
    }

    @NotNull
    public final String getMonetaryUnit() {
        return this.monetaryUnit;
    }

    @NotNull
    public final String getRewardCashStr() {
        return this.rewardCashStr;
    }

    @NotNull
    public final String getRewardOther() {
        return this.rewardOther;
    }

    @NotNull
    public final String getRewardPointsStr() {
        return this.rewardPointsStr;
    }

    @NotNull
    public final String getRewardType() {
        return this.rewardType;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    @NotNull
    public final String getTotalHeChengCount() {
        return this.totalHeChengCount;
    }

    public final boolean isShowRankingList() {
        return this.isShowRankingList;
    }

    public final void setBeginTimeLocal(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beginTimeLocal = str;
    }

    public final void setConcatCardName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.concatCardName = str;
    }

    public final void setCountDownTime(long j) {
        this.countDownTime = j;
    }

    public final void setEndTimeLocal(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endTimeLocal = str;
    }

    public final void setMonetaryUnit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.monetaryUnit = str;
    }

    public final void setRewardCashStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardCashStr = str;
    }

    public final void setRewardOther(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardOther = str;
    }

    public final void setRewardPointsStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardPointsStr = str;
    }

    public final void setRewardType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardType = str;
    }

    public final void setShowRankingList(boolean z) {
        this.isShowRankingList = z;
    }

    public final void setTaskId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public final void setTaskTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskTitle = str;
    }

    public final void setTotalHeChengCount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalHeChengCount = str;
    }

    public /* synthetic */ QueryHeChengTaskDetailResp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10, String str11, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i & 512) != 0 ? 0L : j, str10, str11, (i & 4096) != 0 ? false : z);
    }
}
