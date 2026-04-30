package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/novelah/net/response/GetHomePageFloatInfoResp;", "", "taskId", "", "taskTitle", "rewardGold", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskTitle", "setTaskTitle", "getRewardGold", "setRewardGold", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetHomePageFloatInfoResp {

    @NotNull
    private String rewardGold;

    @NotNull
    private String taskId;

    @NotNull
    private String taskTitle;

    public static /* synthetic */ GetHomePageFloatInfoResp copy$default(GetHomePageFloatInfoResp getHomePageFloatInfoResp, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getHomePageFloatInfoResp.taskId;
        }
        if ((i & 2) != 0) {
            str2 = getHomePageFloatInfoResp.taskTitle;
        }
        if ((i & 4) != 0) {
            str3 = getHomePageFloatInfoResp.rewardGold;
        }
        return getHomePageFloatInfoResp.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    public final GetHomePageFloatInfoResp copy(@NotNull String taskId, @NotNull String taskTitle, @NotNull String rewardGold) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        return new GetHomePageFloatInfoResp(taskId, taskTitle, rewardGold);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetHomePageFloatInfoResp)) {
            return false;
        }
        GetHomePageFloatInfoResp getHomePageFloatInfoResp = (GetHomePageFloatInfoResp) other;
        return Intrinsics.areEqual(this.taskId, getHomePageFloatInfoResp.taskId) && Intrinsics.areEqual(this.taskTitle, getHomePageFloatInfoResp.taskTitle) && Intrinsics.areEqual(this.rewardGold, getHomePageFloatInfoResp.rewardGold);
    }

    public int hashCode() {
        return (((this.taskId.hashCode() * 31) + this.taskTitle.hashCode()) * 31) + this.rewardGold.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetHomePageFloatInfoResp(taskId=" + this.taskId + ", taskTitle=" + this.taskTitle + ", rewardGold=" + this.rewardGold + ")";
    }

    public GetHomePageFloatInfoResp(@NotNull String taskId, @NotNull String taskTitle, @NotNull String rewardGold) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        this.taskId = taskId;
        this.taskTitle = taskTitle;
        this.rewardGold = rewardGold;
    }

    @NotNull
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    public final void setRewardGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardGold = str;
    }

    public final void setTaskId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public final void setTaskTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskTitle = str;
    }
}
