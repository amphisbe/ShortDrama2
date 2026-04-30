package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/GiveBubbleRewardsReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "bubbleUuid", "", "rewardAmount", "", "motivationalVideo", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getBubbleUuid", "()Ljava/lang/String;", "setBubbleUuid", "(Ljava/lang/String;)V", "getRewardAmount", "()I", "setRewardAmount", "(I)V", "getMotivationalVideo", "setMotivationalVideo", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiveBubbleRewardsReq extends BaseRequest {

    @NotNull
    private String bubbleUuid;

    @NotNull
    private String motivationalVideo;
    private int rewardAmount;

    public /* synthetic */ GiveBubbleRewardsReq(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? "N" : str2);
    }

    @NotNull
    public final String getBubbleUuid() {
        return this.bubbleUuid;
    }

    @NotNull
    public final String getMotivationalVideo() {
        return this.motivationalVideo;
    }

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public final void setBubbleUuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bubbleUuid = str;
    }

    public final void setMotivationalVideo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.motivationalVideo = str;
    }

    public final void setRewardAmount(int i) {
        this.rewardAmount = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiveBubbleRewardsReq(@NotNull String bubbleUuid, int i, @NotNull String motivationalVideo) {
        super("giveBubbleRewards", "1.0");
        Intrinsics.checkNotNullParameter(bubbleUuid, "bubbleUuid");
        Intrinsics.checkNotNullParameter(motivationalVideo, "motivationalVideo");
        this.bubbleUuid = bubbleUuid;
        this.rewardAmount = i;
        this.motivationalVideo = motivationalVideo;
    }
}
