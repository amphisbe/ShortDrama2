package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/novelah/net/response/ShortVideoListResp;", "", "shortSeriesList", "", "Lcom/novelah/net/response/ShortVideoPlay;", "hotRankList", "voteShortSeriesList", "totalCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getShortSeriesList", "()Ljava/util/List;", "setShortSeriesList", "(Ljava/util/List;)V", "getHotRankList", "setHotRankList", "getVoteShortSeriesList", "setVoteShortSeriesList", "getTotalCount", "()I", "setTotalCount", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShortVideoListResp {

    @NotNull
    private List<ShortVideoPlay> hotRankList;

    @NotNull
    private List<ShortVideoPlay> shortSeriesList;
    private int totalCount;

    @NotNull
    private List<ShortVideoPlay> voteShortSeriesList;

    public ShortVideoListResp(@NotNull List<ShortVideoPlay> shortSeriesList, @NotNull List<ShortVideoPlay> hotRankList, @NotNull List<ShortVideoPlay> voteShortSeriesList, int i) {
        Intrinsics.checkNotNullParameter(shortSeriesList, "shortSeriesList");
        Intrinsics.checkNotNullParameter(hotRankList, "hotRankList");
        Intrinsics.checkNotNullParameter(voteShortSeriesList, "voteShortSeriesList");
        this.shortSeriesList = shortSeriesList;
        this.hotRankList = hotRankList;
        this.voteShortSeriesList = voteShortSeriesList;
        this.totalCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShortVideoListResp copy$default(ShortVideoListResp shortVideoListResp, List list, List list2, List list3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = shortVideoListResp.shortSeriesList;
        }
        if ((i2 & 2) != 0) {
            list2 = shortVideoListResp.hotRankList;
        }
        if ((i2 & 4) != 0) {
            list3 = shortVideoListResp.voteShortSeriesList;
        }
        if ((i2 & 8) != 0) {
            i = shortVideoListResp.totalCount;
        }
        return shortVideoListResp.copy(list, list2, list3, i);
    }

    @NotNull
    public final List<ShortVideoPlay> component1() {
        return this.shortSeriesList;
    }

    @NotNull
    public final List<ShortVideoPlay> component2() {
        return this.hotRankList;
    }

    @NotNull
    public final List<ShortVideoPlay> component3() {
        return this.voteShortSeriesList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final ShortVideoListResp copy(@NotNull List<ShortVideoPlay> shortSeriesList, @NotNull List<ShortVideoPlay> hotRankList, @NotNull List<ShortVideoPlay> voteShortSeriesList, int totalCount) {
        Intrinsics.checkNotNullParameter(shortSeriesList, "shortSeriesList");
        Intrinsics.checkNotNullParameter(hotRankList, "hotRankList");
        Intrinsics.checkNotNullParameter(voteShortSeriesList, "voteShortSeriesList");
        return new ShortVideoListResp(shortSeriesList, hotRankList, voteShortSeriesList, totalCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShortVideoListResp)) {
            return false;
        }
        ShortVideoListResp shortVideoListResp = (ShortVideoListResp) other;
        return Intrinsics.areEqual(this.shortSeriesList, shortVideoListResp.shortSeriesList) && Intrinsics.areEqual(this.hotRankList, shortVideoListResp.hotRankList) && Intrinsics.areEqual(this.voteShortSeriesList, shortVideoListResp.voteShortSeriesList) && this.totalCount == shortVideoListResp.totalCount;
    }

    public int hashCode() {
        return (((((this.shortSeriesList.hashCode() * 31) + this.hotRankList.hashCode()) * 31) + this.voteShortSeriesList.hashCode()) * 31) + this.totalCount;
    }

    @NotNull
    public String toString() {
        return "ShortVideoListResp(shortSeriesList=" + this.shortSeriesList + ", hotRankList=" + this.hotRankList + ", voteShortSeriesList=" + this.voteShortSeriesList + ", totalCount=" + this.totalCount + ")";
    }

    @NotNull
    public final List<ShortVideoPlay> getHotRankList() {
        return this.hotRankList;
    }

    @NotNull
    public final List<ShortVideoPlay> getShortSeriesList() {
        return this.shortSeriesList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final List<ShortVideoPlay> getVoteShortSeriesList() {
        return this.voteShortSeriesList;
    }

    public final void setHotRankList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotRankList = list;
    }

    public final void setShortSeriesList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shortSeriesList = list;
    }

    public final void setTotalCount(int i) {
        this.totalCount = i;
    }

    public final void setVoteShortSeriesList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.voteShortSeriesList = list;
    }

    public /* synthetic */ ShortVideoListResp(List list, List list2, List list3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, (i2 & 8) != 0 ? 0 : i);
    }
}
