package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u0006/"}, d2 = {"Lcom/novelah/net/response/DailyTaskReservationDetailResp;", "", "taskId", "", "status", "gold", "goldFormat", "", "countdowntime", "", "rewardId", "adFloatIsShow", "<init>", "(IIILjava/lang/String;JII)V", "getTaskId", "()I", "setTaskId", "(I)V", "getStatus", "setStatus", "getGold", "setGold", "getGoldFormat", "()Ljava/lang/String;", "setGoldFormat", "(Ljava/lang/String;)V", "getCountdowntime", "()J", "setCountdowntime", "(J)V", "getRewardId", "setRewardId", "getAdFloatIsShow", "setAdFloatIsShow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskReservationDetailResp {
    private int adFloatIsShow;
    private long countdowntime;
    private int gold;

    @NotNull
    private String goldFormat;
    private int rewardId;
    private int status;
    private int taskId;

    public static /* synthetic */ DailyTaskReservationDetailResp copy$default(DailyTaskReservationDetailResp dailyTaskReservationDetailResp, int i, int i2, int i3, String str, long j, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = dailyTaskReservationDetailResp.taskId;
        }
        if ((i6 & 2) != 0) {
            i2 = dailyTaskReservationDetailResp.status;
        }
        if ((i6 & 4) != 0) {
            i3 = dailyTaskReservationDetailResp.gold;
        }
        if ((i6 & 8) != 0) {
            str = dailyTaskReservationDetailResp.goldFormat;
        }
        if ((i6 & 16) != 0) {
            j = dailyTaskReservationDetailResp.countdowntime;
        }
        if ((i6 & 32) != 0) {
            i4 = dailyTaskReservationDetailResp.rewardId;
        }
        if ((i6 & 64) != 0) {
            i5 = dailyTaskReservationDetailResp.adFloatIsShow;
        }
        long j2 = j;
        int i7 = i3;
        String str2 = str;
        return dailyTaskReservationDetailResp.copy(i, i2, i7, str2, j2, i4, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGold() {
        return this.gold;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGoldFormat() {
        return this.goldFormat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCountdowntime() {
        return this.countdowntime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRewardId() {
        return this.rewardId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAdFloatIsShow() {
        return this.adFloatIsShow;
    }

    @NotNull
    public final DailyTaskReservationDetailResp copy(int taskId, int status, int gold, @NotNull String goldFormat, long countdowntime, int rewardId, int adFloatIsShow) {
        Intrinsics.checkNotNullParameter(goldFormat, "goldFormat");
        return new DailyTaskReservationDetailResp(taskId, status, gold, goldFormat, countdowntime, rewardId, adFloatIsShow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskReservationDetailResp)) {
            return false;
        }
        DailyTaskReservationDetailResp dailyTaskReservationDetailResp = (DailyTaskReservationDetailResp) other;
        return this.taskId == dailyTaskReservationDetailResp.taskId && this.status == dailyTaskReservationDetailResp.status && this.gold == dailyTaskReservationDetailResp.gold && Intrinsics.areEqual(this.goldFormat, dailyTaskReservationDetailResp.goldFormat) && this.countdowntime == dailyTaskReservationDetailResp.countdowntime && this.rewardId == dailyTaskReservationDetailResp.rewardId && this.adFloatIsShow == dailyTaskReservationDetailResp.adFloatIsShow;
    }

    public int hashCode() {
        return (((((((((((this.taskId * 31) + this.status) * 31) + this.gold) * 31) + this.goldFormat.hashCode()) * 31) + IL1Iii.IL1Iii(this.countdowntime)) * 31) + this.rewardId) * 31) + this.adFloatIsShow;
    }

    @NotNull
    public String toString() {
        return "DailyTaskReservationDetailResp(taskId=" + this.taskId + ", status=" + this.status + ", gold=" + this.gold + ", goldFormat=" + this.goldFormat + ", countdowntime=" + this.countdowntime + ", rewardId=" + this.rewardId + ", adFloatIsShow=" + this.adFloatIsShow + ")";
    }

    public DailyTaskReservationDetailResp(int i, int i2, int i3, @NotNull String goldFormat, long j, int i4, int i5) {
        Intrinsics.checkNotNullParameter(goldFormat, "goldFormat");
        this.taskId = i;
        this.status = i2;
        this.gold = i3;
        this.goldFormat = goldFormat;
        this.countdowntime = j;
        this.rewardId = i4;
        this.adFloatIsShow = i5;
    }

    public final int getAdFloatIsShow() {
        return this.adFloatIsShow;
    }

    public final long getCountdowntime() {
        return this.countdowntime;
    }

    public final int getGold() {
        return this.gold;
    }

    @NotNull
    public final String getGoldFormat() {
        return this.goldFormat;
    }

    public final int getRewardId() {
        return this.rewardId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final void setAdFloatIsShow(int i) {
        this.adFloatIsShow = i;
    }

    public final void setCountdowntime(long j) {
        this.countdowntime = j;
    }

    public final void setGold(int i) {
        this.gold = i;
    }

    public final void setGoldFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.goldFormat = str;
    }

    public final void setRewardId(int i) {
        this.rewardId = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }
}
