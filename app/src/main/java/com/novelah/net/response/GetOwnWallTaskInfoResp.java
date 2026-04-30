package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00060"}, d2 = {"Lcom/novelah/net/response/GetOwnWallTaskInfoResp;", "", "taskId", "", "taskTitle", "taskImage", ViewHierarchyConstants.TAG_KEY, "rewardGold", "status", "", "taskPackageName", "pageIndicator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskTitle", "setTaskTitle", "getTaskImage", "setTaskImage", "getTag", "setTag", "getRewardGold", "setRewardGold", "getStatus", "()I", "setStatus", "(I)V", "getTaskPackageName", "setTaskPackageName", "getPageIndicator", "setPageIndicator", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetOwnWallTaskInfoResp {

    @Nullable
    private String pageIndicator;

    @NotNull
    private String rewardGold;
    private int status;

    @NotNull
    private String tag;

    @NotNull
    private String taskId;

    @NotNull
    private String taskImage;

    @NotNull
    private String taskPackageName;

    @NotNull
    private String taskTitle;

    public GetOwnWallTaskInfoResp(@NotNull String taskId, @NotNull String taskTitle, @NotNull String taskImage, @NotNull String tag, @NotNull String rewardGold, int i, @NotNull String taskPackageName, @Nullable String str) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(taskImage, "taskImage");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(taskPackageName, "taskPackageName");
        this.taskId = taskId;
        this.taskTitle = taskTitle;
        this.taskImage = taskImage;
        this.tag = tag;
        this.rewardGold = rewardGold;
        this.status = i;
        this.taskPackageName = taskPackageName;
        this.pageIndicator = str;
    }

    public static /* synthetic */ GetOwnWallTaskInfoResp copy$default(GetOwnWallTaskInfoResp getOwnWallTaskInfoResp, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getOwnWallTaskInfoResp.taskId;
        }
        if ((i2 & 2) != 0) {
            str2 = getOwnWallTaskInfoResp.taskTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = getOwnWallTaskInfoResp.taskImage;
        }
        if ((i2 & 8) != 0) {
            str4 = getOwnWallTaskInfoResp.tag;
        }
        if ((i2 & 16) != 0) {
            str5 = getOwnWallTaskInfoResp.rewardGold;
        }
        if ((i2 & 32) != 0) {
            i = getOwnWallTaskInfoResp.status;
        }
        if ((i2 & 64) != 0) {
            str6 = getOwnWallTaskInfoResp.taskPackageName;
        }
        if ((i2 & 128) != 0) {
            str7 = getOwnWallTaskInfoResp.pageIndicator;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        int i3 = i;
        return getOwnWallTaskInfoResp.copy(str, str2, str3, str4, str10, i3, str8, str9);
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
    public final String getTaskImage() {
        return this.taskImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRewardGold() {
        return this.rewardGold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTaskPackageName() {
        return this.taskPackageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPageIndicator() {
        return this.pageIndicator;
    }

    @NotNull
    public final GetOwnWallTaskInfoResp copy(@NotNull String taskId, @NotNull String taskTitle, @NotNull String taskImage, @NotNull String tag, @NotNull String rewardGold, int status, @NotNull String taskPackageName, @Nullable String pageIndicator) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskTitle, "taskTitle");
        Intrinsics.checkNotNullParameter(taskImage, "taskImage");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(taskPackageName, "taskPackageName");
        return new GetOwnWallTaskInfoResp(taskId, taskTitle, taskImage, tag, rewardGold, status, taskPackageName, pageIndicator);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetOwnWallTaskInfoResp)) {
            return false;
        }
        GetOwnWallTaskInfoResp getOwnWallTaskInfoResp = (GetOwnWallTaskInfoResp) other;
        return Intrinsics.areEqual(this.taskId, getOwnWallTaskInfoResp.taskId) && Intrinsics.areEqual(this.taskTitle, getOwnWallTaskInfoResp.taskTitle) && Intrinsics.areEqual(this.taskImage, getOwnWallTaskInfoResp.taskImage) && Intrinsics.areEqual(this.tag, getOwnWallTaskInfoResp.tag) && Intrinsics.areEqual(this.rewardGold, getOwnWallTaskInfoResp.rewardGold) && this.status == getOwnWallTaskInfoResp.status && Intrinsics.areEqual(this.taskPackageName, getOwnWallTaskInfoResp.taskPackageName) && Intrinsics.areEqual(this.pageIndicator, getOwnWallTaskInfoResp.pageIndicator);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.taskId.hashCode() * 31) + this.taskTitle.hashCode()) * 31) + this.taskImage.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.rewardGold.hashCode()) * 31) + this.status) * 31) + this.taskPackageName.hashCode()) * 31;
        String str = this.pageIndicator;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "GetOwnWallTaskInfoResp(taskId=" + this.taskId + ", taskTitle=" + this.taskTitle + ", taskImage=" + this.taskImage + ", tag=" + this.tag + ", rewardGold=" + this.rewardGold + ", status=" + this.status + ", taskPackageName=" + this.taskPackageName + ", pageIndicator=" + this.pageIndicator + ")";
    }

    @Nullable
    public final String getPageIndicator() {
        return this.pageIndicator;
    }

    @NotNull
    public final String getRewardGold() {
        return this.rewardGold;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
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

    @NotNull
    public final String getTaskTitle() {
        return this.taskTitle;
    }

    public final void setPageIndicator(@Nullable String str) {
        this.pageIndicator = str;
    }

    public final void setRewardGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardGold = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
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

    public final void setTaskTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskTitle = str;
    }

    public /* synthetic */ GetOwnWallTaskInfoResp(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i2 & 32) != 0 ? 0 : i, str6, (i2 & 128) != 0 ? "" : str7);
    }
}
