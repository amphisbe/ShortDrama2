package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JK\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011¨\u0006,"}, d2 = {"Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "", "rewardTotalGold", "", "totalAmount", "taskInfo", "", "Lcom/novelah/net/response/TaskInfo;", "amountUnit", "whetherShow", "", "imgSrc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;)V", "getRewardTotalGold", "()Ljava/lang/String;", "setRewardTotalGold", "(Ljava/lang/String;)V", "getTotalAmount", "setTotalAmount", "getTaskInfo", "()Ljava/util/List;", "setTaskInfo", "(Ljava/util/List;)V", "getAmountUnit", "setAmountUnit", "getWhetherShow", "()I", "setWhetherShow", "(I)V", "getImgSrc", "setImgSrc", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetUserFirstTaskInfoResp {

    @NotNull
    private String amountUnit;

    @NotNull
    private String imgSrc;

    @NotNull
    private String rewardTotalGold;

    @NotNull
    private List<TaskInfo> taskInfo;

    @NotNull
    private String totalAmount;
    private int whetherShow;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetUserFirstTaskInfoResp copy$default(GetUserFirstTaskInfoResp getUserFirstTaskInfoResp, String str, String str2, List list, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getUserFirstTaskInfoResp.rewardTotalGold;
        }
        if ((i2 & 2) != 0) {
            str2 = getUserFirstTaskInfoResp.totalAmount;
        }
        if ((i2 & 4) != 0) {
            list = getUserFirstTaskInfoResp.taskInfo;
        }
        if ((i2 & 8) != 0) {
            str3 = getUserFirstTaskInfoResp.amountUnit;
        }
        if ((i2 & 16) != 0) {
            i = getUserFirstTaskInfoResp.whetherShow;
        }
        if ((i2 & 32) != 0) {
            str4 = getUserFirstTaskInfoResp.imgSrc;
        }
        int i3 = i;
        String str5 = str4;
        return getUserFirstTaskInfoResp.copy(str, str2, list, str3, i3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRewardTotalGold() {
        return this.rewardTotalGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalAmount() {
        return this.totalAmount;
    }

    @NotNull
    public final List<TaskInfo> component3() {
        return this.taskInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmountUnit() {
        return this.amountUnit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWhetherShow() {
        return this.whetherShow;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImgSrc() {
        return this.imgSrc;
    }

    @NotNull
    public final GetUserFirstTaskInfoResp copy(@NotNull String rewardTotalGold, @NotNull String totalAmount, @NotNull List<TaskInfo> taskInfo, @NotNull String amountUnit, int whetherShow, @NotNull String imgSrc) {
        Intrinsics.checkNotNullParameter(rewardTotalGold, "rewardTotalGold");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(amountUnit, "amountUnit");
        Intrinsics.checkNotNullParameter(imgSrc, "imgSrc");
        return new GetUserFirstTaskInfoResp(rewardTotalGold, totalAmount, taskInfo, amountUnit, whetherShow, imgSrc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetUserFirstTaskInfoResp)) {
            return false;
        }
        GetUserFirstTaskInfoResp getUserFirstTaskInfoResp = (GetUserFirstTaskInfoResp) other;
        return Intrinsics.areEqual(this.rewardTotalGold, getUserFirstTaskInfoResp.rewardTotalGold) && Intrinsics.areEqual(this.totalAmount, getUserFirstTaskInfoResp.totalAmount) && Intrinsics.areEqual(this.taskInfo, getUserFirstTaskInfoResp.taskInfo) && Intrinsics.areEqual(this.amountUnit, getUserFirstTaskInfoResp.amountUnit) && this.whetherShow == getUserFirstTaskInfoResp.whetherShow && Intrinsics.areEqual(this.imgSrc, getUserFirstTaskInfoResp.imgSrc);
    }

    public int hashCode() {
        return (((((((((this.rewardTotalGold.hashCode() * 31) + this.totalAmount.hashCode()) * 31) + this.taskInfo.hashCode()) * 31) + this.amountUnit.hashCode()) * 31) + this.whetherShow) * 31) + this.imgSrc.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetUserFirstTaskInfoResp(rewardTotalGold=" + this.rewardTotalGold + ", totalAmount=" + this.totalAmount + ", taskInfo=" + this.taskInfo + ", amountUnit=" + this.amountUnit + ", whetherShow=" + this.whetherShow + ", imgSrc=" + this.imgSrc + ")";
    }

    public GetUserFirstTaskInfoResp(@NotNull String rewardTotalGold, @NotNull String totalAmount, @NotNull List<TaskInfo> taskInfo, @NotNull String amountUnit, int i, @NotNull String imgSrc) {
        Intrinsics.checkNotNullParameter(rewardTotalGold, "rewardTotalGold");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(amountUnit, "amountUnit");
        Intrinsics.checkNotNullParameter(imgSrc, "imgSrc");
        this.rewardTotalGold = rewardTotalGold;
        this.totalAmount = totalAmount;
        this.taskInfo = taskInfo;
        this.amountUnit = amountUnit;
        this.whetherShow = i;
        this.imgSrc = imgSrc;
    }

    @NotNull
    public final String getAmountUnit() {
        return this.amountUnit;
    }

    @NotNull
    public final String getImgSrc() {
        return this.imgSrc;
    }

    @NotNull
    public final String getRewardTotalGold() {
        return this.rewardTotalGold;
    }

    @NotNull
    public final List<TaskInfo> getTaskInfo() {
        return this.taskInfo;
    }

    @NotNull
    public final String getTotalAmount() {
        return this.totalAmount;
    }

    public final int getWhetherShow() {
        return this.whetherShow;
    }

    public final void setAmountUnit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amountUnit = str;
    }

    public final void setImgSrc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgSrc = str;
    }

    public final void setRewardTotalGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardTotalGold = str;
    }

    public final void setTaskInfo(@NotNull List<TaskInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.taskInfo = list;
    }

    public final void setTotalAmount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalAmount = str;
    }

    public final void setWhetherShow(int i) {
        this.whetherShow = i;
    }
}
