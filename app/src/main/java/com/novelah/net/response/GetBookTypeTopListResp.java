package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/novelah/net/response/GetBookTypeTopListResp;", "", "topList", "", "Lcom/novelah/net/response/NovelBean;", "recentlyList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTopList", "()Ljava/util/List;", "setTopList", "(Ljava/util/List;)V", "getRecentlyList", "setRecentlyList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetBookTypeTopListResp {

    @NotNull
    private List<? extends NovelBean> recentlyList;

    @NotNull
    private List<? extends NovelBean> topList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetBookTypeTopListResp copy$default(GetBookTypeTopListResp getBookTypeTopListResp, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getBookTypeTopListResp.topList;
        }
        if ((i & 2) != 0) {
            list2 = getBookTypeTopListResp.recentlyList;
        }
        return getBookTypeTopListResp.copy(list, list2);
    }

    @NotNull
    public final List<NovelBean> component1() {
        return this.topList;
    }

    @NotNull
    public final List<NovelBean> component2() {
        return this.recentlyList;
    }

    @NotNull
    public final GetBookTypeTopListResp copy(@NotNull List<? extends NovelBean> topList, @NotNull List<? extends NovelBean> recentlyList) {
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(recentlyList, "recentlyList");
        return new GetBookTypeTopListResp(topList, recentlyList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetBookTypeTopListResp)) {
            return false;
        }
        GetBookTypeTopListResp getBookTypeTopListResp = (GetBookTypeTopListResp) other;
        return Intrinsics.areEqual(this.topList, getBookTypeTopListResp.topList) && Intrinsics.areEqual(this.recentlyList, getBookTypeTopListResp.recentlyList);
    }

    public int hashCode() {
        return (this.topList.hashCode() * 31) + this.recentlyList.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetBookTypeTopListResp(topList=" + this.topList + ", recentlyList=" + this.recentlyList + ")";
    }

    public GetBookTypeTopListResp(@NotNull List<? extends NovelBean> topList, @NotNull List<? extends NovelBean> recentlyList) {
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(recentlyList, "recentlyList");
        this.topList = topList;
        this.recentlyList = recentlyList;
    }

    @NotNull
    public final List<NovelBean> getRecentlyList() {
        return this.recentlyList;
    }

    @NotNull
    public final List<NovelBean> getTopList() {
        return this.topList;
    }

    public final void setRecentlyList(@NotNull List<? extends NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recentlyList = list;
    }

    public final void setTopList(@NotNull List<? extends NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.topList = list;
    }
}
