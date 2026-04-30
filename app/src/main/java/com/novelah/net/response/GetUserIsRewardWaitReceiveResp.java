package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "", "isShowImg", "", "suspensionList", "", "Lcom/novelah/net/response/InteractiveTask;", "<init>", "(ILjava/util/List;)V", "()I", "setShowImg", "(I)V", "getSuspensionList", "()Ljava/util/List;", "setSuspensionList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetUserIsRewardWaitReceiveResp {
    private int isShowImg;

    @NotNull
    private List<InteractiveTask> suspensionList;

    public GetUserIsRewardWaitReceiveResp(int i, @NotNull List<InteractiveTask> suspensionList) {
        Intrinsics.checkNotNullParameter(suspensionList, "suspensionList");
        this.isShowImg = i;
        this.suspensionList = suspensionList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetUserIsRewardWaitReceiveResp copy$default(GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getUserIsRewardWaitReceiveResp.isShowImg;
        }
        if ((i2 & 2) != 0) {
            list = getUserIsRewardWaitReceiveResp.suspensionList;
        }
        return getUserIsRewardWaitReceiveResp.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShowImg() {
        return this.isShowImg;
    }

    @NotNull
    public final List<InteractiveTask> component2() {
        return this.suspensionList;
    }

    @NotNull
    public final GetUserIsRewardWaitReceiveResp copy(int isShowImg, @NotNull List<InteractiveTask> suspensionList) {
        Intrinsics.checkNotNullParameter(suspensionList, "suspensionList");
        return new GetUserIsRewardWaitReceiveResp(isShowImg, suspensionList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetUserIsRewardWaitReceiveResp)) {
            return false;
        }
        GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp = (GetUserIsRewardWaitReceiveResp) other;
        return this.isShowImg == getUserIsRewardWaitReceiveResp.isShowImg && Intrinsics.areEqual(this.suspensionList, getUserIsRewardWaitReceiveResp.suspensionList);
    }

    public int hashCode() {
        return (this.isShowImg * 31) + this.suspensionList.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetUserIsRewardWaitReceiveResp(isShowImg=" + this.isShowImg + ", suspensionList=" + this.suspensionList + ")";
    }

    @NotNull
    public final List<InteractiveTask> getSuspensionList() {
        return this.suspensionList;
    }

    public final int isShowImg() {
        return this.isShowImg;
    }

    public final void setShowImg(int i) {
        this.isShowImg = i;
    }

    public final void setSuspensionList(@NotNull List<InteractiveTask> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.suspensionList = list;
    }

    public /* synthetic */ GetUserIsRewardWaitReceiveResp(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, list);
    }
}
