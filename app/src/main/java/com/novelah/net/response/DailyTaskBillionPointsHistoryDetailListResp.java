package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/response/DailyTaskBillionPointsHistoryDetailListResp;", "", "list", "", "Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailResp;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DailyTaskBillionPointsHistoryDetailListResp {

    @NotNull
    private List<DailyTaskBillionPointsLastDetailResp> list;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyTaskBillionPointsHistoryDetailListResp copy$default(DailyTaskBillionPointsHistoryDetailListResp dailyTaskBillionPointsHistoryDetailListResp, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dailyTaskBillionPointsHistoryDetailListResp.list;
        }
        return dailyTaskBillionPointsHistoryDetailListResp.copy(list);
    }

    @NotNull
    public final List<DailyTaskBillionPointsLastDetailResp> component1() {
        return this.list;
    }

    @NotNull
    public final DailyTaskBillionPointsHistoryDetailListResp copy(@NotNull List<DailyTaskBillionPointsLastDetailResp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new DailyTaskBillionPointsHistoryDetailListResp(list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DailyTaskBillionPointsHistoryDetailListResp) && Intrinsics.areEqual(this.list, ((DailyTaskBillionPointsHistoryDetailListResp) other).list);
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyTaskBillionPointsHistoryDetailListResp(list=" + this.list + ")";
    }

    public DailyTaskBillionPointsHistoryDetailListResp(@NotNull List<DailyTaskBillionPointsLastDetailResp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    @NotNull
    public final List<DailyTaskBillionPointsLastDetailResp> getList() {
        return this.list;
    }

    public final void setList(@NotNull List<DailyTaskBillionPointsLastDetailResp> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }
}
