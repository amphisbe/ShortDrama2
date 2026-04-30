package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003JQ\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\"\"\u0004\b#\u0010$¨\u00061"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailResp;", "", "existTask", "", "taskDetail", "Lcom/novelah/net/response/BillionPointsDetail;", "userTaskDetail", "Lcom/novelah/net/response/BillionPointsUserDetail;", "existDialog", "rankList", "", "Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailRank;", "isExpand", "", "<init>", "(ILcom/novelah/net/response/BillionPointsDetail;Lcom/novelah/net/response/BillionPointsUserDetail;ILjava/util/List;Z)V", "getExistTask", "()I", "setExistTask", "(I)V", "getTaskDetail", "()Lcom/novelah/net/response/BillionPointsDetail;", "setTaskDetail", "(Lcom/novelah/net/response/BillionPointsDetail;)V", "getUserTaskDetail", "()Lcom/novelah/net/response/BillionPointsUserDetail;", "setUserTaskDetail", "(Lcom/novelah/net/response/BillionPointsUserDetail;)V", "getExistDialog", "setExistDialog", "getRankList", "()Ljava/util/List;", "setRankList", "(Ljava/util/List;)V", "()Z", "setExpand", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsLastDetailResp {
    private int existDialog;
    private int existTask;
    private boolean isExpand;

    @Nullable
    private List<DailyTaskBillionPointsLastDetailRank> rankList;

    @Nullable
    private BillionPointsDetail taskDetail;

    @Nullable
    private BillionPointsUserDetail userTaskDetail;

    public DailyTaskBillionPointsLastDetailResp(int i, @Nullable BillionPointsDetail billionPointsDetail, @Nullable BillionPointsUserDetail billionPointsUserDetail, int i2, @Nullable List<DailyTaskBillionPointsLastDetailRank> list, boolean z) {
        this.existTask = i;
        this.taskDetail = billionPointsDetail;
        this.userTaskDetail = billionPointsUserDetail;
        this.existDialog = i2;
        this.rankList = list;
        this.isExpand = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyTaskBillionPointsLastDetailResp copy$default(DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp, int i, BillionPointsDetail billionPointsDetail, BillionPointsUserDetail billionPointsUserDetail, int i2, List list, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dailyTaskBillionPointsLastDetailResp.existTask;
        }
        if ((i3 & 2) != 0) {
            billionPointsDetail = dailyTaskBillionPointsLastDetailResp.taskDetail;
        }
        if ((i3 & 4) != 0) {
            billionPointsUserDetail = dailyTaskBillionPointsLastDetailResp.userTaskDetail;
        }
        if ((i3 & 8) != 0) {
            i2 = dailyTaskBillionPointsLastDetailResp.existDialog;
        }
        if ((i3 & 16) != 0) {
            list = dailyTaskBillionPointsLastDetailResp.rankList;
        }
        if ((i3 & 32) != 0) {
            z = dailyTaskBillionPointsLastDetailResp.isExpand;
        }
        List list2 = list;
        boolean z2 = z;
        return dailyTaskBillionPointsLastDetailResp.copy(i, billionPointsDetail, billionPointsUserDetail, i2, list2, z2);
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
    public final List<DailyTaskBillionPointsLastDetailRank> component5() {
        return this.rankList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsExpand() {
        return this.isExpand;
    }

    @NotNull
    public final DailyTaskBillionPointsLastDetailResp copy(int existTask, @Nullable BillionPointsDetail taskDetail, @Nullable BillionPointsUserDetail userTaskDetail, int existDialog, @Nullable List<DailyTaskBillionPointsLastDetailRank> rankList, boolean isExpand) {
        return new DailyTaskBillionPointsLastDetailResp(existTask, taskDetail, userTaskDetail, existDialog, rankList, isExpand);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyTaskBillionPointsLastDetailResp)) {
            return false;
        }
        DailyTaskBillionPointsLastDetailResp dailyTaskBillionPointsLastDetailResp = (DailyTaskBillionPointsLastDetailResp) other;
        return this.existTask == dailyTaskBillionPointsLastDetailResp.existTask && Intrinsics.areEqual(this.taskDetail, dailyTaskBillionPointsLastDetailResp.taskDetail) && Intrinsics.areEqual(this.userTaskDetail, dailyTaskBillionPointsLastDetailResp.userTaskDetail) && this.existDialog == dailyTaskBillionPointsLastDetailResp.existDialog && Intrinsics.areEqual(this.rankList, dailyTaskBillionPointsLastDetailResp.rankList) && this.isExpand == dailyTaskBillionPointsLastDetailResp.isExpand;
    }

    public int hashCode() {
        int i = this.existTask * 31;
        BillionPointsDetail billionPointsDetail = this.taskDetail;
        int iHashCode = (i + (billionPointsDetail == null ? 0 : billionPointsDetail.hashCode())) * 31;
        BillionPointsUserDetail billionPointsUserDetail = this.userTaskDetail;
        int iHashCode2 = (((iHashCode + (billionPointsUserDetail == null ? 0 : billionPointsUserDetail.hashCode())) * 31) + this.existDialog) * 31;
        List<DailyTaskBillionPointsLastDetailRank> list = this.rankList;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + IL1Iii.IL1Iii(this.isExpand);
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsLastDetailResp(existTask=" + this.existTask + ", taskDetail=" + this.taskDetail + ", userTaskDetail=" + this.userTaskDetail + ", existDialog=" + this.existDialog + ", rankList=" + this.rankList + ", isExpand=" + this.isExpand + ")";
    }

    public final int getExistDialog() {
        return this.existDialog;
    }

    public final int getExistTask() {
        return this.existTask;
    }

    @Nullable
    public final List<DailyTaskBillionPointsLastDetailRank> getRankList() {
        return this.rankList;
    }

    @Nullable
    public final BillionPointsDetail getTaskDetail() {
        return this.taskDetail;
    }

    @Nullable
    public final BillionPointsUserDetail getUserTaskDetail() {
        return this.userTaskDetail;
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final void setExistDialog(int i) {
        this.existDialog = i;
    }

    public final void setExistTask(int i) {
        this.existTask = i;
    }

    public final void setExpand(boolean z) {
        this.isExpand = z;
    }

    public final void setRankList(@Nullable List<DailyTaskBillionPointsLastDetailRank> list) {
        this.rankList = list;
    }

    public final void setTaskDetail(@Nullable BillionPointsDetail billionPointsDetail) {
        this.taskDetail = billionPointsDetail;
    }

    public final void setUserTaskDetail(@Nullable BillionPointsUserDetail billionPointsUserDetail) {
        this.userTaskDetail = billionPointsUserDetail;
    }

    public /* synthetic */ DailyTaskBillionPointsLastDetailResp(int i, BillionPointsDetail billionPointsDetail, BillionPointsUserDetail billionPointsUserDetail, int i2, List list, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, billionPointsDetail, billionPointsUserDetail, i2, list, (i3 & 32) != 0 ? false : z);
    }
}
