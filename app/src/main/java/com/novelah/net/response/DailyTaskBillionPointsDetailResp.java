package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003JS\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00063"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsDetailResp;", "", "existTask", "", "taskDetail", "Lcom/novelah/net/response/BillionPointsDetail;", "userTaskDetail", "Lcom/novelah/net/response/BillionPointsUserDetail;", "existDialog", "dialogDetail", "Lcom/novelah/net/response/BillionPointsDialogDetail;", "recentList", "", "Lcom/novelah/net/response/BillionPointsRecent;", "<init>", "(ILcom/novelah/net/response/BillionPointsDetail;Lcom/novelah/net/response/BillionPointsUserDetail;ILcom/novelah/net/response/BillionPointsDialogDetail;Ljava/util/List;)V", "getExistTask", "()I", "setExistTask", "(I)V", "getTaskDetail", "()Lcom/novelah/net/response/BillionPointsDetail;", "setTaskDetail", "(Lcom/novelah/net/response/BillionPointsDetail;)V", "getUserTaskDetail", "()Lcom/novelah/net/response/BillionPointsUserDetail;", "setUserTaskDetail", "(Lcom/novelah/net/response/BillionPointsUserDetail;)V", "getExistDialog", "setExistDialog", "getDialogDetail", "()Lcom/novelah/net/response/BillionPointsDialogDetail;", "setDialogDetail", "(Lcom/novelah/net/response/BillionPointsDialogDetail;)V", "getRecentList", "()Ljava/util/List;", "setRecentList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsDetailResp {

    @Nullable
    private BillionPointsDialogDetail dialogDetail;
    private int existDialog;
    private int existTask;

    @Nullable
    private List<BillionPointsRecent> recentList;

    @Nullable
    private BillionPointsDetail taskDetail;

    @Nullable
    private BillionPointsUserDetail userTaskDetail;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyTaskBillionPointsDetailResp copy$default(DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp, int i, BillionPointsDetail billionPointsDetail, BillionPointsUserDetail billionPointsUserDetail, int i2, BillionPointsDialogDetail billionPointsDialogDetail, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dailyTaskBillionPointsDetailResp.existTask;
        }
        if ((i3 & 2) != 0) {
            billionPointsDetail = dailyTaskBillionPointsDetailResp.taskDetail;
        }
        if ((i3 & 4) != 0) {
            billionPointsUserDetail = dailyTaskBillionPointsDetailResp.userTaskDetail;
        }
        if ((i3 & 8) != 0) {
            i2 = dailyTaskBillionPointsDetailResp.existDialog;
        }
        if ((i3 & 16) != 0) {
            billionPointsDialogDetail = dailyTaskBillionPointsDetailResp.dialogDetail;
        }
        if ((i3 & 32) != 0) {
            list = dailyTaskBillionPointsDetailResp.recentList;
        }
        BillionPointsDialogDetail billionPointsDialogDetail2 = billionPointsDialogDetail;
        List list2 = list;
        return dailyTaskBillionPointsDetailResp.copy(i, billionPointsDetail, billionPointsUserDetail, i2, billionPointsDialogDetail2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExistTask() {
        return this.existTask;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillionPointsDetail getTaskDetail() {
        return this.taskDetail;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BillionPointsUserDetail getUserTaskDetail() {
        return this.userTaskDetail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExistDialog() {
        return this.existDialog;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BillionPointsDialogDetail getDialogDetail() {
        return this.dialogDetail;
    }

    @Nullable
    public final List<BillionPointsRecent> component6() {
        return this.recentList;
    }

    @NotNull
    public final DailyTaskBillionPointsDetailResp copy(int existTask, @Nullable BillionPointsDetail taskDetail, @Nullable BillionPointsUserDetail userTaskDetail, int existDialog, @Nullable BillionPointsDialogDetail dialogDetail, @Nullable List<BillionPointsRecent> recentList) {
        return new DailyTaskBillionPointsDetailResp(existTask, taskDetail, userTaskDetail, existDialog, dialogDetail, recentList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsDetailResp)) {
            return false;
        }
        DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = (DailyTaskBillionPointsDetailResp) other;
        return this.existTask == dailyTaskBillionPointsDetailResp.existTask && Intrinsics.areEqual(this.taskDetail, dailyTaskBillionPointsDetailResp.taskDetail) && Intrinsics.areEqual(this.userTaskDetail, dailyTaskBillionPointsDetailResp.userTaskDetail) && this.existDialog == dailyTaskBillionPointsDetailResp.existDialog && Intrinsics.areEqual(this.dialogDetail, dailyTaskBillionPointsDetailResp.dialogDetail) && Intrinsics.areEqual(this.recentList, dailyTaskBillionPointsDetailResp.recentList);
    }

    public int hashCode() {
        int i = this.existTask * 31;
        BillionPointsDetail billionPointsDetail = this.taskDetail;
        int iHashCode = (i + (billionPointsDetail == null ? 0 : billionPointsDetail.hashCode())) * 31;
        BillionPointsUserDetail billionPointsUserDetail = this.userTaskDetail;
        int iHashCode2 = (((iHashCode + (billionPointsUserDetail == null ? 0 : billionPointsUserDetail.hashCode())) * 31) + this.existDialog) * 31;
        BillionPointsDialogDetail billionPointsDialogDetail = this.dialogDetail;
        int iHashCode3 = (iHashCode2 + (billionPointsDialogDetail == null ? 0 : billionPointsDialogDetail.hashCode())) * 31;
        List<BillionPointsRecent> list = this.recentList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsDetailResp(existTask=" + this.existTask + ", taskDetail=" + this.taskDetail + ", userTaskDetail=" + this.userTaskDetail + ", existDialog=" + this.existDialog + ", dialogDetail=" + this.dialogDetail + ", recentList=" + this.recentList + ")";
    }

    @Nullable
    public final BillionPointsDialogDetail getDialogDetail() {
        return this.dialogDetail;
    }

    public final int getExistDialog() {
        return this.existDialog;
    }

    public final int getExistTask() {
        return this.existTask;
    }

    @Nullable
    public final List<BillionPointsRecent> getRecentList() {
        return this.recentList;
    }

    @Nullable
    public final BillionPointsDetail getTaskDetail() {
        return this.taskDetail;
    }

    @Nullable
    public final BillionPointsUserDetail getUserTaskDetail() {
        return this.userTaskDetail;
    }

    public final void setDialogDetail(@Nullable BillionPointsDialogDetail billionPointsDialogDetail) {
        this.dialogDetail = billionPointsDialogDetail;
    }

    public final void setExistDialog(int i) {
        this.existDialog = i;
    }

    public final void setExistTask(int i) {
        this.existTask = i;
    }

    public final void setRecentList(@Nullable List<BillionPointsRecent> list) {
        this.recentList = list;
    }

    public final void setTaskDetail(@Nullable BillionPointsDetail billionPointsDetail) {
        this.taskDetail = billionPointsDetail;
    }

    public final void setUserTaskDetail(@Nullable BillionPointsUserDetail billionPointsUserDetail) {
        this.userTaskDetail = billionPointsUserDetail;
    }

    public DailyTaskBillionPointsDetailResp(int i, @Nullable BillionPointsDetail billionPointsDetail, @Nullable BillionPointsUserDetail billionPointsUserDetail, int i2, @Nullable BillionPointsDialogDetail billionPointsDialogDetail, @Nullable List<BillionPointsRecent> list) {
        this.existTask = i;
        this.taskDetail = billionPointsDetail;
        this.userTaskDetail = billionPointsUserDetail;
        this.existDialog = i2;
        this.dialogDetail = billionPointsDialogDetail;
        this.recentList = list;
    }
}
