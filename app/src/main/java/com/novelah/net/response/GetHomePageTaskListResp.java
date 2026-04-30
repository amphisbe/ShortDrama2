package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/novelah/net/response/GetHomePageTaskListResp;", "", "isShowTaskModule", "", "taskInfoList", "", "Lcom/novelah/net/response/TaskModule;", "<init>", "(ILjava/util/List;)V", "()I", "setShowTaskModule", "(I)V", "getTaskInfoList", "()Ljava/util/List;", "setTaskInfoList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetHomePageTaskListResp {
    private int isShowTaskModule;

    @NotNull
    private List<TaskModule> taskInfoList;

    public GetHomePageTaskListResp(int i, @NotNull List<TaskModule> taskInfoList) {
        Intrinsics.checkNotNullParameter(taskInfoList, "taskInfoList");
        this.isShowTaskModule = i;
        this.taskInfoList = taskInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetHomePageTaskListResp copy$default(GetHomePageTaskListResp getHomePageTaskListResp, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getHomePageTaskListResp.isShowTaskModule;
        }
        if ((i2 & 2) != 0) {
            list = getHomePageTaskListResp.taskInfoList;
        }
        return getHomePageTaskListResp.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsShowTaskModule() {
        return this.isShowTaskModule;
    }

    @NotNull
    public final List<TaskModule> component2() {
        return this.taskInfoList;
    }

    @NotNull
    public final GetHomePageTaskListResp copy(int isShowTaskModule, @NotNull List<TaskModule> taskInfoList) {
        Intrinsics.checkNotNullParameter(taskInfoList, "taskInfoList");
        return new GetHomePageTaskListResp(isShowTaskModule, taskInfoList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetHomePageTaskListResp)) {
            return false;
        }
        GetHomePageTaskListResp getHomePageTaskListResp = (GetHomePageTaskListResp) other;
        return this.isShowTaskModule == getHomePageTaskListResp.isShowTaskModule && Intrinsics.areEqual(this.taskInfoList, getHomePageTaskListResp.taskInfoList);
    }

    public int hashCode() {
        return (this.isShowTaskModule * 31) + this.taskInfoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetHomePageTaskListResp(isShowTaskModule=" + this.isShowTaskModule + ", taskInfoList=" + this.taskInfoList + ")";
    }

    @NotNull
    public final List<TaskModule> getTaskInfoList() {
        return this.taskInfoList;
    }

    public final int isShowTaskModule() {
        return this.isShowTaskModule;
    }

    public final void setShowTaskModule(int i) {
        this.isShowTaskModule = i;
    }

    public final void setTaskInfoList(@NotNull List<TaskModule> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.taskInfoList = list;
    }

    public /* synthetic */ GetHomePageTaskListResp(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, list);
    }
}
