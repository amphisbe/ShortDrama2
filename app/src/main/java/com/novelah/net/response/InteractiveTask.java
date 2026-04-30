package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000e\"\u0004\b\u001d\u0010\u0010¨\u0006+"}, d2 = {"Lcom/novelah/net/response/InteractiveTask;", "", TJAdUnitConstants.String.WEIGHT, "", "type", "", "taskId", "extra", "jumpUrl", "imageUrl", "isGif", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getWeight", "()I", "setWeight", "(I)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getTaskId", "setTaskId", "getExtra", "setExtra", "getJumpUrl", "setJumpUrl", "getImageUrl", "setImageUrl", "setGif", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InteractiveTask {

    @NotNull
    private String extra;

    @NotNull
    private String imageUrl;
    private int isGif;

    @NotNull
    private String jumpUrl;

    @NotNull
    private String taskId;

    @NotNull
    private String type;
    private int weight;

    public InteractiveTask(int i, @NotNull String type, @NotNull String taskId, @NotNull String extra, @NotNull String jumpUrl, @NotNull String imageUrl, int i2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.weight = i;
        this.type = type;
        this.taskId = taskId;
        this.extra = extra;
        this.jumpUrl = jumpUrl;
        this.imageUrl = imageUrl;
        this.isGif = i2;
    }

    public static /* synthetic */ InteractiveTask copy$default(InteractiveTask interactiveTask, int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = interactiveTask.weight;
        }
        if ((i3 & 2) != 0) {
            str = interactiveTask.type;
        }
        if ((i3 & 4) != 0) {
            str2 = interactiveTask.taskId;
        }
        if ((i3 & 8) != 0) {
            str3 = interactiveTask.extra;
        }
        if ((i3 & 16) != 0) {
            str4 = interactiveTask.jumpUrl;
        }
        if ((i3 & 32) != 0) {
            str5 = interactiveTask.imageUrl;
        }
        if ((i3 & 64) != 0) {
            i2 = interactiveTask.isGif;
        }
        String str6 = str5;
        int i4 = i2;
        String str7 = str4;
        String str8 = str2;
        return interactiveTask.copy(i, str, str8, str3, str7, str6, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIsGif() {
        return this.isGif;
    }

    @NotNull
    public final InteractiveTask copy(int weight, @NotNull String type, @NotNull String taskId, @NotNull String extra, @NotNull String jumpUrl, @NotNull String imageUrl, int isGif) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new InteractiveTask(weight, type, taskId, extra, jumpUrl, imageUrl, isGif);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractiveTask)) {
            return false;
        }
        InteractiveTask interactiveTask = (InteractiveTask) other;
        return this.weight == interactiveTask.weight && Intrinsics.areEqual(this.type, interactiveTask.type) && Intrinsics.areEqual(this.taskId, interactiveTask.taskId) && Intrinsics.areEqual(this.extra, interactiveTask.extra) && Intrinsics.areEqual(this.jumpUrl, interactiveTask.jumpUrl) && Intrinsics.areEqual(this.imageUrl, interactiveTask.imageUrl) && this.isGif == interactiveTask.isGif;
    }

    public int hashCode() {
        return (((((((((((this.weight * 31) + this.type.hashCode()) * 31) + this.taskId.hashCode()) * 31) + this.extra.hashCode()) * 31) + this.jumpUrl.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.isGif;
    }

    @NotNull
    public String toString() {
        return "InteractiveTask(weight=" + this.weight + ", type=" + this.type + ", taskId=" + this.taskId + ", extra=" + this.extra + ", jumpUrl=" + this.jumpUrl + ", imageUrl=" + this.imageUrl + ", isGif=" + this.isGif + ")";
    }

    @NotNull
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final int isGif() {
        return this.isGif;
    }

    public final void setExtra(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setGif(int i) {
        this.isGif = i;
    }

    public final void setImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setJumpUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpUrl = str;
    }

    public final void setTaskId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskId = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public /* synthetic */ InteractiveTask(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, str2, str3, str4, str5, i2);
    }
}
