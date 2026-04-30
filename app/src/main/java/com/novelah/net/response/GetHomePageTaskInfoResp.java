package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/novelah/net/response/GetHomePageTaskInfoResp;", "", "taskId", "", "taskImage", "rewardGold", "taskDetails", "downloadUrl", "taskPackageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskImage", "setTaskImage", "getRewardGold", "setRewardGold", "getTaskDetails", "setTaskDetails", "getDownloadUrl", "setDownloadUrl", "getTaskPackageName", "setTaskPackageName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetHomePageTaskInfoResp {

    @NotNull
    private String downloadUrl;

    @NotNull
    private String rewardGold;

    @NotNull
    private String taskDetails;

    @NotNull
    private String taskId;

    @NotNull
    private String taskImage;

    @NotNull
    private String taskPackageName;

    public static /* synthetic */ GetHomePageTaskInfoResp copy$default(GetHomePageTaskInfoResp getHomePageTaskInfoResp, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getHomePageTaskInfoResp.taskId;
        }
        if ((i & 2) != 0) {
            str2 = getHomePageTaskInfoResp.taskImage;
        }
        if ((i & 4) != 0) {
            str3 = getHomePageTaskInfoResp.rewardGold;
        }
        if ((i & 8) != 0) {
            str4 = getHomePageTaskInfoResp.taskDetails;
        }
        if ((i & 16) != 0) {
            str5 = getHomePageTaskInfoResp.downloadUrl;
        }
        if ((i & 32) != 0) {
            str6 = getHomePageTaskInfoResp.taskPackageName;
        }
        String str7 = str5;
        String str8 = str6;
        return getHomePageTaskInfoResp.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskImage() {
        return this.taskImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTaskDetails() {
        return this.taskDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTaskPackageName() {
        return this.taskPackageName;
    }

    @NotNull
    public final GetHomePageTaskInfoResp copy(@NotNull String taskId, @NotNull String taskImage, @NotNull String rewardGold, @NotNull String taskDetails, @NotNull String downloadUrl, @NotNull String taskPackageName) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskImage, "taskImage");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(taskDetails, "taskDetails");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(taskPackageName, "taskPackageName");
        return new GetHomePageTaskInfoResp(taskId, taskImage, rewardGold, taskDetails, downloadUrl, taskPackageName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetHomePageTaskInfoResp)) {
            return false;
        }
        GetHomePageTaskInfoResp getHomePageTaskInfoResp = (GetHomePageTaskInfoResp) other;
        return Intrinsics.areEqual(this.taskId, getHomePageTaskInfoResp.taskId) && Intrinsics.areEqual(this.taskImage, getHomePageTaskInfoResp.taskImage) && Intrinsics.areEqual(this.rewardGold, getHomePageTaskInfoResp.rewardGold) && Intrinsics.areEqual(this.taskDetails, getHomePageTaskInfoResp.taskDetails) && Intrinsics.areEqual(this.downloadUrl, getHomePageTaskInfoResp.downloadUrl) && Intrinsics.areEqual(this.taskPackageName, getHomePageTaskInfoResp.taskPackageName);
    }

    public int hashCode() {
        return (((((((((this.taskId.hashCode() * 31) + this.taskImage.hashCode()) * 31) + this.rewardGold.hashCode()) * 31) + this.taskDetails.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.taskPackageName.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetHomePageTaskInfoResp(taskId=" + this.taskId + ", taskImage=" + this.taskImage + ", rewardGold=" + this.rewardGold + ", taskDetails=" + this.taskDetails + ", downloadUrl=" + this.downloadUrl + ", taskPackageName=" + this.taskPackageName + ")";
    }

    public GetHomePageTaskInfoResp(@NotNull String taskId, @NotNull String taskImage, @NotNull String rewardGold, @NotNull String taskDetails, @NotNull String downloadUrl, @NotNull String taskPackageName) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskImage, "taskImage");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(taskDetails, "taskDetails");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(taskPackageName, "taskPackageName");
        this.taskId = taskId;
        this.taskImage = taskImage;
        this.rewardGold = rewardGold;
        this.taskDetails = taskDetails;
        this.downloadUrl = downloadUrl;
        this.taskPackageName = taskPackageName;
    }

    @NotNull
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    @NotNull
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    public final String getTaskDetails() {
        return this.taskDetails;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getTaskImage() {
        return this.taskImage;
    }

    @NotNull
    public final String getTaskPackageName() {
        return this.taskPackageName;
    }

    public final void setDownloadUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadUrl = str;
    }

    public final void setRewardGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardGold = str;
    }

    public final void setTaskDetails(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskDetails = str;
    }

    public final void setTaskId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public final void setTaskImage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskImage = str;
    }

    public final void setTaskPackageName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskPackageName = str;
    }
}
