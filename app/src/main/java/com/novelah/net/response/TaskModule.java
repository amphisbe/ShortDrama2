package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u0091\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010/\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\nHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001dR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010!¨\u00063"}, d2 = {"Lcom/novelah/net/response/TaskModule;", "", "taskId", "", "taskName", "taskTag", "taskImage", "jumpMode", "taskPackageName", "taskStatus", "", "isIntegralWall", TJAdUnitConstants.String.WEIGHT, "downloadUrl", "extra", "isMorePack", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Z)V", "getTaskId", "()Ljava/lang/String;", "setTaskId", "(Ljava/lang/String;)V", "getTaskName", "getTaskTag", "getTaskImage", "getJumpMode", "getTaskPackageName", "getTaskStatus", "()I", "getWeight", "getDownloadUrl", "getExtra", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskModule {

    @Nullable
    private final String downloadUrl;

    @Nullable
    private final String extra;
    private final int isIntegralWall;
    private final boolean isMorePack;

    @Nullable
    private final String jumpMode;

    @Nullable
    private String taskId;

    @Nullable
    private final String taskImage;

    @Nullable
    private final String taskName;

    @Nullable
    private final String taskPackageName;
    private final int taskStatus;

    @Nullable
    private final String taskTag;
    private final int weight;

    public TaskModule() {
        this(null, null, null, null, null, null, 0, 0, 0, null, null, false, 4095, null);
    }

    public static /* synthetic */ TaskModule copy$default(TaskModule taskModule, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, String str7, String str8, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = taskModule.taskId;
        }
        if ((i4 & 2) != 0) {
            str2 = taskModule.taskName;
        }
        if ((i4 & 4) != 0) {
            str3 = taskModule.taskTag;
        }
        if ((i4 & 8) != 0) {
            str4 = taskModule.taskImage;
        }
        if ((i4 & 16) != 0) {
            str5 = taskModule.jumpMode;
        }
        if ((i4 & 32) != 0) {
            str6 = taskModule.taskPackageName;
        }
        if ((i4 & 64) != 0) {
            i = taskModule.taskStatus;
        }
        if ((i4 & 128) != 0) {
            i2 = taskModule.isIntegralWall;
        }
        if ((i4 & 256) != 0) {
            i3 = taskModule.weight;
        }
        if ((i4 & 512) != 0) {
            str7 = taskModule.downloadUrl;
        }
        if ((i4 & 1024) != 0) {
            str8 = taskModule.extra;
        }
        if ((i4 & 2048) != 0) {
            z = taskModule.isMorePack;
        }
        String str9 = str8;
        boolean z2 = z;
        int i5 = i3;
        String str10 = str7;
        int i6 = i;
        int i7 = i2;
        String str11 = str5;
        String str12 = str6;
        return taskModule.copy(str, str2, str3, str4, str11, str12, i6, i7, i5, str10, str9, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsMorePack() {
        return this.isMorePack;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskName() {
        return this.taskName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskTag() {
        return this.taskTag;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTaskImage() {
        return this.taskImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getJumpMode() {
        return this.jumpMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTaskPackageName() {
        return this.taskPackageName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIsIntegralWall() {
        return this.isIntegralWall;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    @NotNull
    public final TaskModule copy(@Nullable String taskId, @Nullable String taskName, @Nullable String taskTag, @Nullable String taskImage, @Nullable String jumpMode, @Nullable String taskPackageName, int taskStatus, int isIntegralWall, int weight, @Nullable String downloadUrl, @Nullable String extra, boolean isMorePack) {
        return new TaskModule(taskId, taskName, taskTag, taskImage, jumpMode, taskPackageName, taskStatus, isIntegralWall, weight, downloadUrl, extra, isMorePack);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskModule)) {
            return false;
        }
        TaskModule taskModule = (TaskModule) other;
        return Intrinsics.areEqual(this.taskId, taskModule.taskId) && Intrinsics.areEqual(this.taskName, taskModule.taskName) && Intrinsics.areEqual(this.taskTag, taskModule.taskTag) && Intrinsics.areEqual(this.taskImage, taskModule.taskImage) && Intrinsics.areEqual(this.jumpMode, taskModule.jumpMode) && Intrinsics.areEqual(this.taskPackageName, taskModule.taskPackageName) && this.taskStatus == taskModule.taskStatus && this.isIntegralWall == taskModule.isIntegralWall && this.weight == taskModule.weight && Intrinsics.areEqual(this.downloadUrl, taskModule.downloadUrl) && Intrinsics.areEqual(this.extra, taskModule.extra) && this.isMorePack == taskModule.isMorePack;
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskTag;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.taskImage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.jumpMode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.taskPackageName;
        int iHashCode6 = (((((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.taskStatus) * 31) + this.isIntegralWall) * 31) + this.weight) * 31;
        String str7 = this.downloadUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.extra;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + IL1Iii.IL1Iii(this.isMorePack);
    }

    @NotNull
    public String toString() {
        return "TaskModule(taskId=" + this.taskId + ", taskName=" + this.taskName + ", taskTag=" + this.taskTag + ", taskImage=" + this.taskImage + ", jumpMode=" + this.jumpMode + ", taskPackageName=" + this.taskPackageName + ", taskStatus=" + this.taskStatus + ", isIntegralWall=" + this.isIntegralWall + ", weight=" + this.weight + ", downloadUrl=" + this.downloadUrl + ", extra=" + this.extra + ", isMorePack=" + this.isMorePack + ")";
    }

    public TaskModule(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, int i, int i2, int i3, @Nullable String str7, @Nullable String str8, boolean z) {
        this.taskId = str;
        this.taskName = str2;
        this.taskTag = str3;
        this.taskImage = str4;
        this.jumpMode = str5;
        this.taskPackageName = str6;
        this.taskStatus = i;
        this.isIntegralWall = i2;
        this.weight = i3;
        this.downloadUrl = str7;
        this.extra = str8;
        this.isMorePack = z;
    }

    @Nullable
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    @Nullable
    public final String getJumpMode() {
        return this.jumpMode;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final String getTaskImage() {
        return this.taskImage;
    }

    @Nullable
    public final String getTaskName() {
        return this.taskName;
    }

    @Nullable
    public final String getTaskPackageName() {
        return this.taskPackageName;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    @Nullable
    public final String getTaskTag() {
        return this.taskTag;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final int isIntegralWall() {
        return this.isIntegralWall;
    }

    public final boolean isMorePack() {
        return this.isMorePack;
    }

    public final void setTaskId(@Nullable String str) {
        this.taskId = str;
    }

    public /* synthetic */ TaskModule(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, String str7, String str8, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) != 0 ? null : str4, (i4 & 16) != 0 ? null : str5, (i4 & 32) != 0 ? null : str6, (i4 & 64) != 0 ? 0 : i, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? null : str7, (i4 & 1024) == 0 ? str8 : null, (i4 & 2048) != 0 ? false : z);
    }
}
