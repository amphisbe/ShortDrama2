package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\bM\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0007HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0007HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\u000f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\t\u0010V\u001a\u00020\u0007HÆ\u0003J\t\u0010W\u001a\u00020\u0007HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0014HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0007HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0007HÆ\u0003J×\u0001\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0007HÆ\u0001J\u0013\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010d\u001a\u00020\u0003HÖ\u0001J\t\u0010e\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010%\"\u0004\b9\u0010'R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001d\"\u0004\bE\u0010\u001fR\u001a\u0010\u0017\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010%\"\u0004\bG\u0010'R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR\u001a\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010%\"\u0004\bK\u0010'¨\u0006f"}, d2 = {"Lcom/novelah/net/response/BillionPointsDetail;", "", "taskId", "", "periodId", "joinUserCount", "joinUserCountFormat", "", "periodNo", "periodsRewardPoints", "periodsRewardPointsFormat", "playletDuration", "requiredVideoCount", "investPointList", "", "beginDateFormat", "endDateFormat", "cycleDays", "clockDays", "countDownTime", "", "remainClockDays", "successUserCount", "successUserCountFormat", "failUserCount", "failUserCountFormat", "<init>", "(IIILjava/lang/String;IILjava/lang/String;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;IIJIILjava/lang/String;ILjava/lang/String;)V", "getTaskId", "()I", "setTaskId", "(I)V", "getPeriodId", "setPeriodId", "getJoinUserCount", "setJoinUserCount", "getJoinUserCountFormat", "()Ljava/lang/String;", "setJoinUserCountFormat", "(Ljava/lang/String;)V", "getPeriodNo", "setPeriodNo", "getPeriodsRewardPoints", "setPeriodsRewardPoints", "getPeriodsRewardPointsFormat", "setPeriodsRewardPointsFormat", "getPlayletDuration", "setPlayletDuration", "getRequiredVideoCount", "setRequiredVideoCount", "getInvestPointList", "()Ljava/util/List;", "setInvestPointList", "(Ljava/util/List;)V", "getBeginDateFormat", "setBeginDateFormat", "getEndDateFormat", "setEndDateFormat", "getCycleDays", "setCycleDays", "getClockDays", "setClockDays", "getCountDownTime", "()J", "setCountDownTime", "(J)V", "getRemainClockDays", "setRemainClockDays", "getSuccessUserCount", "setSuccessUserCount", "getSuccessUserCountFormat", "setSuccessUserCountFormat", "getFailUserCount", "setFailUserCount", "getFailUserCountFormat", "setFailUserCountFormat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BillionPointsDetail {

    @NotNull
    private String beginDateFormat;
    private int clockDays;
    private long countDownTime;
    private int cycleDays;

    @NotNull
    private String endDateFormat;
    private int failUserCount;

    @NotNull
    private String failUserCountFormat;

    @NotNull
    private List<Integer> investPointList;
    private int joinUserCount;

    @NotNull
    private String joinUserCountFormat;
    private int periodId;
    private int periodNo;
    private int periodsRewardPoints;

    @NotNull
    private String periodsRewardPointsFormat;
    private int playletDuration;
    private int remainClockDays;
    private int requiredVideoCount;
    private int successUserCount;

    @NotNull
    private String successUserCountFormat;
    private int taskId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BillionPointsDetail copy$default(BillionPointsDetail billionPointsDetail, int i, int i2, int i3, String str, int i4, int i5, String str2, int i6, int i7, List list, String str3, String str4, int i8, int i9, long j, int i10, int i11, String str5, int i12, String str6, int i13, Object obj) {
        String str7;
        int i14;
        int i15 = (i13 & 1) != 0 ? billionPointsDetail.taskId : i;
        int i16 = (i13 & 2) != 0 ? billionPointsDetail.periodId : i2;
        int i17 = (i13 & 4) != 0 ? billionPointsDetail.joinUserCount : i3;
        String str8 = (i13 & 8) != 0 ? billionPointsDetail.joinUserCountFormat : str;
        int i18 = (i13 & 16) != 0 ? billionPointsDetail.periodNo : i4;
        int i19 = (i13 & 32) != 0 ? billionPointsDetail.periodsRewardPoints : i5;
        String str9 = (i13 & 64) != 0 ? billionPointsDetail.periodsRewardPointsFormat : str2;
        int i20 = (i13 & 128) != 0 ? billionPointsDetail.playletDuration : i6;
        int i21 = (i13 & 256) != 0 ? billionPointsDetail.requiredVideoCount : i7;
        List list2 = (i13 & 512) != 0 ? billionPointsDetail.investPointList : list;
        String str10 = (i13 & 1024) != 0 ? billionPointsDetail.beginDateFormat : str3;
        String str11 = (i13 & 2048) != 0 ? billionPointsDetail.endDateFormat : str4;
        int i22 = (i13 & 4096) != 0 ? billionPointsDetail.cycleDays : i8;
        int i23 = (i13 & 8192) != 0 ? billionPointsDetail.clockDays : i9;
        int i24 = i15;
        long j2 = (i13 & 16384) != 0 ? billionPointsDetail.countDownTime : j;
        int i25 = (i13 & 32768) != 0 ? billionPointsDetail.remainClockDays : i10;
        int i26 = (i13 & 65536) != 0 ? billionPointsDetail.successUserCount : i11;
        int i27 = i25;
        String str12 = (i13 & 131072) != 0 ? billionPointsDetail.successUserCountFormat : str5;
        int i28 = (i13 & 262144) != 0 ? billionPointsDetail.failUserCount : i12;
        if ((i13 & 524288) != 0) {
            i14 = i28;
            str7 = billionPointsDetail.failUserCountFormat;
        } else {
            str7 = str6;
            i14 = i28;
        }
        return billionPointsDetail.copy(i24, i16, i17, str8, i18, i19, str9, i20, i21, list2, str10, str11, i22, i23, j2, i27, i26, str12, i14, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final List<Integer> component10() {
        return this.investPointList;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBeginDateFormat() {
        return this.beginDateFormat;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEndDateFormat() {
        return this.endDateFormat;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getCycleDays() {
        return this.cycleDays;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getClockDays() {
        return this.clockDays;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getCountDownTime() {
        return this.countDownTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getRemainClockDays() {
        return this.remainClockDays;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getSuccessUserCount() {
        return this.successUserCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSuccessUserCountFormat() {
        return this.successUserCountFormat;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getFailUserCount() {
        return this.failUserCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPeriodId() {
        return this.periodId;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFailUserCountFormat() {
        return this.failUserCountFormat;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getJoinUserCount() {
        return this.joinUserCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJoinUserCountFormat() {
        return this.joinUserCountFormat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPeriodNo() {
        return this.periodNo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPeriodsRewardPoints() {
        return this.periodsRewardPoints;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPlayletDuration() {
        return this.playletDuration;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getRequiredVideoCount() {
        return this.requiredVideoCount;
    }

    @NotNull
    public final BillionPointsDetail copy(int taskId, int periodId, int joinUserCount, @NotNull String joinUserCountFormat, int periodNo, int periodsRewardPoints, @NotNull String periodsRewardPointsFormat, int playletDuration, int requiredVideoCount, @NotNull List<Integer> investPointList, @NotNull String beginDateFormat, @NotNull String endDateFormat, int cycleDays, int clockDays, long countDownTime, int remainClockDays, int successUserCount, @NotNull String successUserCountFormat, int failUserCount, @NotNull String failUserCountFormat) {
        Intrinsics.checkNotNullParameter(joinUserCountFormat, "joinUserCountFormat");
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        Intrinsics.checkNotNullParameter(investPointList, "investPointList");
        Intrinsics.checkNotNullParameter(beginDateFormat, "beginDateFormat");
        Intrinsics.checkNotNullParameter(endDateFormat, "endDateFormat");
        Intrinsics.checkNotNullParameter(successUserCountFormat, "successUserCountFormat");
        Intrinsics.checkNotNullParameter(failUserCountFormat, "failUserCountFormat");
        return new BillionPointsDetail(taskId, periodId, joinUserCount, joinUserCountFormat, periodNo, periodsRewardPoints, periodsRewardPointsFormat, playletDuration, requiredVideoCount, investPointList, beginDateFormat, endDateFormat, cycleDays, clockDays, countDownTime, remainClockDays, successUserCount, successUserCountFormat, failUserCount, failUserCountFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillionPointsDetail)) {
            return false;
        }
        BillionPointsDetail billionPointsDetail = (BillionPointsDetail) other;
        return this.taskId == billionPointsDetail.taskId && this.periodId == billionPointsDetail.periodId && this.joinUserCount == billionPointsDetail.joinUserCount && Intrinsics.areEqual(this.joinUserCountFormat, billionPointsDetail.joinUserCountFormat) && this.periodNo == billionPointsDetail.periodNo && this.periodsRewardPoints == billionPointsDetail.periodsRewardPoints && Intrinsics.areEqual(this.periodsRewardPointsFormat, billionPointsDetail.periodsRewardPointsFormat) && this.playletDuration == billionPointsDetail.playletDuration && this.requiredVideoCount == billionPointsDetail.requiredVideoCount && Intrinsics.areEqual(this.investPointList, billionPointsDetail.investPointList) && Intrinsics.areEqual(this.beginDateFormat, billionPointsDetail.beginDateFormat) && Intrinsics.areEqual(this.endDateFormat, billionPointsDetail.endDateFormat) && this.cycleDays == billionPointsDetail.cycleDays && this.clockDays == billionPointsDetail.clockDays && this.countDownTime == billionPointsDetail.countDownTime && this.remainClockDays == billionPointsDetail.remainClockDays && this.successUserCount == billionPointsDetail.successUserCount && Intrinsics.areEqual(this.successUserCountFormat, billionPointsDetail.successUserCountFormat) && this.failUserCount == billionPointsDetail.failUserCount && Intrinsics.areEqual(this.failUserCountFormat, billionPointsDetail.failUserCountFormat);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((this.taskId * 31) + this.periodId) * 31) + this.joinUserCount) * 31) + this.joinUserCountFormat.hashCode()) * 31) + this.periodNo) * 31) + this.periodsRewardPoints) * 31) + this.periodsRewardPointsFormat.hashCode()) * 31) + this.playletDuration) * 31) + this.requiredVideoCount) * 31) + this.investPointList.hashCode()) * 31) + this.beginDateFormat.hashCode()) * 31) + this.endDateFormat.hashCode()) * 31) + this.cycleDays) * 31) + this.clockDays) * 31) + IL1Iii.IL1Iii(this.countDownTime)) * 31) + this.remainClockDays) * 31) + this.successUserCount) * 31) + this.successUserCountFormat.hashCode()) * 31) + this.failUserCount) * 31) + this.failUserCountFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "BillionPointsDetail(taskId=" + this.taskId + ", periodId=" + this.periodId + ", joinUserCount=" + this.joinUserCount + ", joinUserCountFormat=" + this.joinUserCountFormat + ", periodNo=" + this.periodNo + ", periodsRewardPoints=" + this.periodsRewardPoints + ", periodsRewardPointsFormat=" + this.periodsRewardPointsFormat + ", playletDuration=" + this.playletDuration + ", requiredVideoCount=" + this.requiredVideoCount + ", investPointList=" + this.investPointList + ", beginDateFormat=" + this.beginDateFormat + ", endDateFormat=" + this.endDateFormat + ", cycleDays=" + this.cycleDays + ", clockDays=" + this.clockDays + ", countDownTime=" + this.countDownTime + ", remainClockDays=" + this.remainClockDays + ", successUserCount=" + this.successUserCount + ", successUserCountFormat=" + this.successUserCountFormat + ", failUserCount=" + this.failUserCount + ", failUserCountFormat=" + this.failUserCountFormat + ")";
    }

    public BillionPointsDetail(int i, int i2, int i3, @NotNull String joinUserCountFormat, int i4, int i5, @NotNull String periodsRewardPointsFormat, int i6, int i7, @NotNull List<Integer> investPointList, @NotNull String beginDateFormat, @NotNull String endDateFormat, int i8, int i9, long j, int i10, int i11, @NotNull String successUserCountFormat, int i12, @NotNull String failUserCountFormat) {
        Intrinsics.checkNotNullParameter(joinUserCountFormat, "joinUserCountFormat");
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        Intrinsics.checkNotNullParameter(investPointList, "investPointList");
        Intrinsics.checkNotNullParameter(beginDateFormat, "beginDateFormat");
        Intrinsics.checkNotNullParameter(endDateFormat, "endDateFormat");
        Intrinsics.checkNotNullParameter(successUserCountFormat, "successUserCountFormat");
        Intrinsics.checkNotNullParameter(failUserCountFormat, "failUserCountFormat");
        this.taskId = i;
        this.periodId = i2;
        this.joinUserCount = i3;
        this.joinUserCountFormat = joinUserCountFormat;
        this.periodNo = i4;
        this.periodsRewardPoints = i5;
        this.periodsRewardPointsFormat = periodsRewardPointsFormat;
        this.playletDuration = i6;
        this.requiredVideoCount = i7;
        this.investPointList = investPointList;
        this.beginDateFormat = beginDateFormat;
        this.endDateFormat = endDateFormat;
        this.cycleDays = i8;
        this.clockDays = i9;
        this.countDownTime = j;
        this.remainClockDays = i10;
        this.successUserCount = i11;
        this.successUserCountFormat = successUserCountFormat;
        this.failUserCount = i12;
        this.failUserCountFormat = failUserCountFormat;
    }

    @NotNull
    public final String getBeginDateFormat() {
        return this.beginDateFormat;
    }

    public final int getClockDays() {
        return this.clockDays;
    }

    public final long getCountDownTime() {
        return this.countDownTime;
    }

    public final int getCycleDays() {
        return this.cycleDays;
    }

    @NotNull
    public final String getEndDateFormat() {
        return this.endDateFormat;
    }

    public final int getFailUserCount() {
        return this.failUserCount;
    }

    @NotNull
    public final String getFailUserCountFormat() {
        return this.failUserCountFormat;
    }

    @NotNull
    public final List<Integer> getInvestPointList() {
        return this.investPointList;
    }

    public final int getJoinUserCount() {
        return this.joinUserCount;
    }

    @NotNull
    public final String getJoinUserCountFormat() {
        return this.joinUserCountFormat;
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

    public final int getPlayletDuration() {
        return this.playletDuration;
    }

    public final int getRemainClockDays() {
        return this.remainClockDays;
    }

    public final int getRequiredVideoCount() {
        return this.requiredVideoCount;
    }

    public final int getSuccessUserCount() {
        return this.successUserCount;
    }

    @NotNull
    public final String getSuccessUserCountFormat() {
        return this.successUserCountFormat;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final void setBeginDateFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beginDateFormat = str;
    }

    public final void setClockDays(int i) {
        this.clockDays = i;
    }

    public final void setCountDownTime(long j) {
        this.countDownTime = j;
    }

    public final void setCycleDays(int i) {
        this.cycleDays = i;
    }

    public final void setEndDateFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDateFormat = str;
    }

    public final void setFailUserCount(int i) {
        this.failUserCount = i;
    }

    public final void setFailUserCountFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.failUserCountFormat = str;
    }

    public final void setInvestPointList(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.investPointList = list;
    }

    public final void setJoinUserCount(int i) {
        this.joinUserCount = i;
    }

    public final void setJoinUserCountFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinUserCountFormat = str;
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

    public final void setPlayletDuration(int i) {
        this.playletDuration = i;
    }

    public final void setRemainClockDays(int i) {
        this.remainClockDays = i;
    }

    public final void setRequiredVideoCount(int i) {
        this.requiredVideoCount = i;
    }

    public final void setSuccessUserCount(int i) {
        this.successUserCount = i;
    }

    public final void setSuccessUserCountFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.successUserCountFormat = str;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }
}
