package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;", "", "tomorrowEnd", "", "clockDays", "clockInCount", "periodNo", "<init>", "(IIII)V", "getTomorrowEnd", "()I", "setTomorrowEnd", "(I)V", "getClockDays", "setClockDays", "getClockInCount", "setClockInCount", "getPeriodNo", "setPeriodNo", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsClockInResp {
    private int clockDays;
    private int clockInCount;
    private int periodNo;
    private int tomorrowEnd;

    public static /* synthetic */ DailyTaskBillionPointsClockInResp copy$default(DailyTaskBillionPointsClockInResp dailyTaskBillionPointsClockInResp, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = dailyTaskBillionPointsClockInResp.tomorrowEnd;
        }
        if ((i5 & 2) != 0) {
            i2 = dailyTaskBillionPointsClockInResp.clockDays;
        }
        if ((i5 & 4) != 0) {
            i3 = dailyTaskBillionPointsClockInResp.clockInCount;
        }
        if ((i5 & 8) != 0) {
            i4 = dailyTaskBillionPointsClockInResp.periodNo;
        }
        return dailyTaskBillionPointsClockInResp.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTomorrowEnd() {
        return this.tomorrowEnd;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getClockDays() {
        return this.clockDays;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getClockInCount() {
        return this.clockInCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPeriodNo() {
        return this.periodNo;
    }

    @NotNull
    public final DailyTaskBillionPointsClockInResp copy(int tomorrowEnd, int clockDays, int clockInCount, int periodNo) {
        return new DailyTaskBillionPointsClockInResp(tomorrowEnd, clockDays, clockInCount, periodNo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsClockInResp)) {
            return false;
        }
        DailyTaskBillionPointsClockInResp dailyTaskBillionPointsClockInResp = (DailyTaskBillionPointsClockInResp) other;
        return this.tomorrowEnd == dailyTaskBillionPointsClockInResp.tomorrowEnd && this.clockDays == dailyTaskBillionPointsClockInResp.clockDays && this.clockInCount == dailyTaskBillionPointsClockInResp.clockInCount && this.periodNo == dailyTaskBillionPointsClockInResp.periodNo;
    }

    public int hashCode() {
        return (((((this.tomorrowEnd * 31) + this.clockDays) * 31) + this.clockInCount) * 31) + this.periodNo;
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsClockInResp(tomorrowEnd=" + this.tomorrowEnd + ", clockDays=" + this.clockDays + ", clockInCount=" + this.clockInCount + ", periodNo=" + this.periodNo + ")";
    }

    public final int getClockDays() {
        return this.clockDays;
    }

    public final int getClockInCount() {
        return this.clockInCount;
    }

    public final int getPeriodNo() {
        return this.periodNo;
    }

    public final int getTomorrowEnd() {
        return this.tomorrowEnd;
    }

    public final void setClockDays(int i) {
        this.clockDays = i;
    }

    public final void setClockInCount(int i) {
        this.clockInCount = i;
    }

    public final void setPeriodNo(int i) {
        this.periodNo = i;
    }

    public final void setTomorrowEnd(int i) {
        this.tomorrowEnd = i;
    }

    public DailyTaskBillionPointsClockInResp(int i, int i2, int i3, int i4) {
        this.tomorrowEnd = i;
        this.clockDays = i2;
        this.clockInCount = i3;
        this.periodNo = i4;
    }
}
