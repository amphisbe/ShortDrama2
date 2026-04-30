package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\t\u0010=\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006>"}, d2 = {"Lcom/novelah/net/response/EarnPointTaskListResp;", "", "taskId", "", "taskTitle", "", "taskIntro", "taskSubTitle", "taskSubIntro", "totalReward", "totalGold", "taskClassCode", "rewardList", "", "Lcom/novelah/net/response/RewardListListResp;", "extraReward", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/util/List;Lcom/novelah/net/response/RewardListListResp;)V", "getTaskId", "()I", "setTaskId", "(I)V", "getTaskTitle", "()Ljava/lang/String;", "setTaskTitle", "(Ljava/lang/String;)V", "getTaskIntro", "setTaskIntro", "getTaskSubTitle", "setTaskSubTitle", "getTaskSubIntro", "setTaskSubIntro", "getTotalReward", "setTotalReward", "getTotalGold", "setTotalGold", "getTaskClassCode", "setTaskClassCode", "getRewardList", "()Ljava/util/List;", "setRewardList", "(Ljava/util/List;)V", "getExtraReward", "()Lcom/novelah/net/response/RewardListListResp;", "setExtraReward", "(Lcom/novelah/net/response/RewardListListResp;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EarnPointTaskListResp {

    @Nullable
    private RewardListListResp extraReward;

    @NotNull
    private List<RewardListListResp> rewardList;

    @NotNull
    private String taskClassCode;
    private int taskId;

    @NotNull
    private String taskIntro;

    @NotNull
    private String taskSubIntro;

    @NotNull
    private String taskSubTitle;

    @NotNull
    private String taskTitle;
    private int totalGold;
    private int totalReward;

    public EarnPointTaskListResp(int i, @NotNull String taskTitle, @NotNull String taskIntro, @NotNull String taskSubTitle, @NotNull String taskSubIntro, int i2, int i3, @NotNull String taskClassCode, @NotNull List<RewardListListResp> rewardList, @Nullable RewardListListResp rewardListListResp) {
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(taskIntro, "taskIntro");
        Intrinsics.checkNotNullParameter(taskSubTitle, "taskSubTitle");
        Intrinsics.checkNotNullParameter(taskSubIntro, "taskSubIntro");
        Intrinsics.checkNotNullParameter(taskClassCode, "taskClassCode");
        Intrinsics.checkNotNullParameter(rewardList, "rewardList");
        this.taskId = i;
        this.taskTitle = taskTitle;
        this.taskIntro = taskIntro;
        this.taskSubTitle = taskSubTitle;
        this.taskSubIntro = taskSubIntro;
        this.totalReward = i2;
        this.totalGold = i3;
        this.taskClassCode = taskClassCode;
        this.rewardList = rewardList;
        this.extraReward = rewardListListResp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EarnPointTaskListResp copy$default(EarnPointTaskListResp earnPointTaskListResp, int i, String str, String str2, String str3, String str4, int i2, int i3, String str5, List list, RewardListListResp rewardListListResp, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = earnPointTaskListResp.taskId;
        }
        if ((i4 & 2) != 0) {
            str = earnPointTaskListResp.taskTitle;
        }
        if ((i4 & 4) != 0) {
            str2 = earnPointTaskListResp.taskIntro;
        }
        if ((i4 & 8) != 0) {
            str3 = earnPointTaskListResp.taskSubTitle;
        }
        if ((i4 & 16) != 0) {
            str4 = earnPointTaskListResp.taskSubIntro;
        }
        if ((i4 & 32) != 0) {
            i2 = earnPointTaskListResp.totalReward;
        }
        if ((i4 & 64) != 0) {
            i3 = earnPointTaskListResp.totalGold;
        }
        if ((i4 & 128) != 0) {
            str5 = earnPointTaskListResp.taskClassCode;
        }
        if ((i4 & 256) != 0) {
            list = earnPointTaskListResp.rewardList;
        }
        if ((i4 & 512) != 0) {
            rewardListListResp = earnPointTaskListResp.extraReward;
        }
        List list2 = list;
        RewardListListResp rewardListListResp2 = rewardListListResp;
        int i5 = i3;
        String str6 = str5;
        String str7 = str4;
        int i6 = i2;
        return earnPointTaskListResp.copy(i, str, str2, str3, str7, i6, i5, str6, list2, rewardListListResp2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final RewardListListResp getExtraReward() {
        return this.extraReward;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskIntro() {
        return this.taskIntro;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTaskSubTitle() {
        return this.taskSubTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTaskSubIntro() {
        return this.taskSubIntro;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotalReward() {
        return this.totalReward;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalGold() {
        return this.totalGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTaskClassCode() {
        return this.taskClassCode;
    }

    @NotNull
    public final List<RewardListListResp> component9() {
        return this.rewardList;
    }

    @NotNull
    public final EarnPointTaskListResp copy(int taskId, @NotNull String taskTitle, @NotNull String taskIntro, @NotNull String taskSubTitle, @NotNull String taskSubIntro, int totalReward, int totalGold, @NotNull String taskClassCode, @NotNull List<RewardListListResp> rewardList, @Nullable RewardListListResp extraReward) {
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(taskIntro, "taskIntro");
        Intrinsics.checkNotNullParameter(taskSubTitle, "taskSubTitle");
        Intrinsics.checkNotNullParameter(taskSubIntro, "taskSubIntro");
        Intrinsics.checkNotNullParameter(taskClassCode, "taskClassCode");
        Intrinsics.checkNotNullParameter(rewardList, "rewardList");
        return new EarnPointTaskListResp(taskId, taskTitle, taskIntro, taskSubTitle, taskSubIntro, totalReward, totalGold, taskClassCode, rewardList, extraReward);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarnPointTaskListResp)) {
            return false;
        }
        EarnPointTaskListResp earnPointTaskListResp = (EarnPointTaskListResp) other;
        return this.taskId == earnPointTaskListResp.taskId && Intrinsics.areEqual(this.taskTitle, earnPointTaskListResp.taskTitle) && Intrinsics.areEqual(this.taskIntro, earnPointTaskListResp.taskIntro) && Intrinsics.areEqual(this.taskSubTitle, earnPointTaskListResp.taskSubTitle) && Intrinsics.areEqual(this.taskSubIntro, earnPointTaskListResp.taskSubIntro) && this.totalReward == earnPointTaskListResp.totalReward && this.totalGold == earnPointTaskListResp.totalGold && Intrinsics.areEqual(this.taskClassCode, earnPointTaskListResp.taskClassCode) && Intrinsics.areEqual(this.rewardList, earnPointTaskListResp.rewardList) && Intrinsics.areEqual(this.extraReward, earnPointTaskListResp.extraReward);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.taskId * 31) + this.taskTitle.hashCode()) * 31) + this.taskIntro.hashCode()) * 31) + this.taskSubTitle.hashCode()) * 31) + this.taskSubIntro.hashCode()) * 31) + this.totalReward) * 31) + this.totalGold) * 31) + this.taskClassCode.hashCode()) * 31) + this.rewardList.hashCode()) * 31;
        RewardListListResp rewardListListResp = this.extraReward;
        return iHashCode + (rewardListListResp == null ? 0 : rewardListListResp.hashCode());
    }

    @NotNull
    public String toString() {
        return "EarnPointTaskListResp(taskId=" + this.taskId + ", taskTitle=" + this.taskTitle + ", taskIntro=" + this.taskIntro + ", taskSubTitle=" + this.taskSubTitle + ", taskSubIntro=" + this.taskSubIntro + ", totalReward=" + this.totalReward + ", totalGold=" + this.totalGold + ", taskClassCode=" + this.taskClassCode + ", rewardList=" + this.rewardList + ", extraReward=" + this.extraReward + ")";
    }

    @Nullable
    public final RewardListListResp getExtraReward() {
        return this.extraReward;
    }

    @NotNull
    public final List<RewardListListResp> getRewardList() {
        return this.rewardList;
    }

    @NotNull
    public final String getTaskClassCode() {
        return this.taskClassCode;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getTaskIntro() {
        return this.taskIntro;
    }

    @NotNull
    public final String getTaskSubIntro() {
        return this.taskSubIntro;
    }

    @NotNull
    public final String getTaskSubTitle() {
        return this.taskSubTitle;
    }

    @NotNull
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    public final int getTotalGold() {
        return this.totalGold;
    }

    public final int getTotalReward() {
        return this.totalReward;
    }

    public final void setExtraReward(@Nullable RewardListListResp rewardListListResp) {
        this.extraReward = rewardListListResp;
    }

    public final void setRewardList(@NotNull List<RewardListListResp> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.rewardList = list;
    }

    public final void setTaskClassCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskClassCode = str;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }

    public final void setTaskIntro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskIntro = str;
    }

    public final void setTaskSubIntro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskSubIntro = str;
    }

    public final void setTaskSubTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskSubTitle = str;
    }

    public final void setTaskTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskTitle = str;
    }

    public final void setTotalGold(int i) {
        this.totalGold = i;
    }

    public final void setTotalReward(int i) {
        this.totalReward = i;
    }

    public /* synthetic */ EarnPointTaskListResp(int i, String str, String str2, String str3, String str4, int i2, int i3, String str5, List list, RewardListListResp rewardListListResp, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, str4, i2, i3, str5, list, (i4 & 512) != 0 ? null : rewardListListResp);
    }
}
