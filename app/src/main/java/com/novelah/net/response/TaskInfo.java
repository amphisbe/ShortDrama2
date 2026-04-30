package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\tHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006,"}, d2 = {"Lcom/novelah/net/response/TaskInfo;", "", "taskId", "", "taskTitle", "taskIntro", "rewardGold", "taskState", "remainSecond", "", "jumpType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskTitle", "setTaskTitle", "getTaskIntro", "setTaskIntro", "getRewardGold", "setRewardGold", "getTaskState", "setTaskState", "getRemainSecond", "()I", "setRemainSecond", "(I)V", "getJumpType", "setJumpType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskInfo {

    @NotNull
    private String jumpType;
    private int remainSecond;

    @NotNull
    private String rewardGold;

    @NotNull
    private String taskId;

    @NotNull
    private String taskIntro;

    @NotNull
    private String taskState;

    @NotNull
    private String taskTitle;

    public static /* synthetic */ TaskInfo copy$default(TaskInfo taskInfo, String str, String str2, String str3, String str4, String str5, int i, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = taskInfo.taskId;
        }
        if ((i2 & 2) != 0) {
            str2 = taskInfo.taskTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = taskInfo.taskIntro;
        }
        if ((i2 & 8) != 0) {
            str4 = taskInfo.rewardGold;
        }
        if ((i2 & 16) != 0) {
            str5 = taskInfo.taskState;
        }
        if ((i2 & 32) != 0) {
            i = taskInfo.remainSecond;
        }
        if ((i2 & 64) != 0) {
            str6 = taskInfo.jumpType;
        }
        int i3 = i;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return taskInfo.copy(str, str2, str9, str4, str8, i3, str7);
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
    public final String getTaskIntro() {
        return this.taskIntro;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTaskState() {
        return this.taskState;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRemainSecond() {
        return this.remainSecond;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getJumpType() {
        return this.jumpType;
    }

    @NotNull
    public final TaskInfo copy(@NotNull String taskId, @NotNull String taskTitle, @NotNull String taskIntro, @NotNull String rewardGold, @NotNull String taskState, int remainSecond, @NotNull String jumpType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(taskIntro, "taskIntro");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(taskState, "taskState");
        Intrinsics.checkNotNullParameter(jumpType, "jumpType");
        return new TaskInfo(taskId, taskTitle, taskIntro, rewardGold, taskState, remainSecond, jumpType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskInfo)) {
            return false;
        }
        TaskInfo taskInfo = (TaskInfo) other;
        return Intrinsics.areEqual(this.taskId, taskInfo.taskId) && Intrinsics.areEqual(this.taskTitle, taskInfo.taskTitle) && Intrinsics.areEqual(this.taskIntro, taskInfo.taskIntro) && Intrinsics.areEqual(this.rewardGold, taskInfo.rewardGold) && Intrinsics.areEqual(this.taskState, taskInfo.taskState) && this.remainSecond == taskInfo.remainSecond && Intrinsics.areEqual(this.jumpType, taskInfo.jumpType);
    }

    public int hashCode() {
        return (((((((((((this.taskId.hashCode() * 31) + this.taskTitle.hashCode()) * 31) + this.taskIntro.hashCode()) * 31) + this.rewardGold.hashCode()) * 31) + this.taskState.hashCode()) * 31) + this.remainSecond) * 31) + this.jumpType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TaskInfo(taskId=" + this.taskId + ", taskTitle=" + this.taskTitle + ", taskIntro=" + this.taskIntro + ", rewardGold=" + this.rewardGold + ", taskState=" + this.taskState + ", remainSecond=" + this.remainSecond + ", jumpType=" + this.jumpType + ")";
    }

    public TaskInfo(@NotNull String taskId, @NotNull String taskTitle, @NotNull String taskIntro, @NotNull String rewardGold, @NotNull String taskState, int i, @NotNull String jumpType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(taskIntro, "taskIntro");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(taskState, "taskState");
        Intrinsics.checkNotNullParameter(jumpType, "jumpType");
        this.taskId = taskId;
        this.taskTitle = taskTitle;
        this.taskIntro = taskIntro;
        this.rewardGold = rewardGold;
        this.taskState = taskState;
        this.remainSecond = i;
        this.jumpType = jumpType;
    }

    @NotNull
    public final String getJumpType() {
        return this.jumpType;
    }

    public final int getRemainSecond() {
        return this.remainSecond;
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
    public final String getTaskIntro() {
        return this.taskIntro;
    }

    @NotNull
    public final String getTaskState() {
        return this.taskState;
    }

    @NotNull
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    public final void setJumpType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpType = str;
    }

    public final void setRemainSecond(int i) {
        this.remainSecond = i;
    }

    public final void setRewardGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardGold = str;
    }

    public final void setTaskId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public final void setTaskIntro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskIntro = str;
    }

    public final void setTaskState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskState = str;
    }

    public final void setTaskTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskTitle = str;
    }
}
