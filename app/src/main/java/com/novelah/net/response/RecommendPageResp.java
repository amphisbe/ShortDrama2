package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B½\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\t\u0010E\u001a\u00020\fHÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u000eHÆ\u0003J\t\u0010K\u001a\u00020\u0015HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017HÆ\u0003J×\u0001\u0010M\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017HÆ\u0001J\u0013\u0010N\u001a\u00020\u00152\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\fHÖ\u0001J\t\u0010Q\u001a\u00020RHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010\u001e¨\u0006S"}, d2 = {"Lcom/novelah/net/response/RecommendPageResp;", "", "topList", "", "Lcom/novelah/net/response/NovelBean;", "recentlyList", "goodList", "correctionList", "limitFreeList", "bannerImageList", "Lcom/novelah/net/response/Banner;", "type", "", "bookRecommendList", "Lcom/novelah/net/response/BookRecommend;", "bannerList", "recommendCategoryList", "Lcom/novelah/net/response/RecommendCategory;", "guessLikeList", "bookRecommend", "flag", "", "shortList", "", "Lcom/novelah/net/response/ShortVideoPlay;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/novelah/net/response/BookRecommend;ZLjava/util/List;)V", "getTopList", "()Ljava/util/List;", "setTopList", "(Ljava/util/List;)V", "getRecentlyList", "setRecentlyList", "getGoodList", "setGoodList", "getCorrectionList", "setCorrectionList", "getLimitFreeList", "setLimitFreeList", "getBannerImageList", "setBannerImageList", "getType", "()I", "setType", "(I)V", "getBookRecommendList", "setBookRecommendList", "getBannerList", "setBannerList", "getRecommendCategoryList", "setRecommendCategoryList", "getGuessLikeList", "setGuessLikeList", "getBookRecommend", "()Lcom/novelah/net/response/BookRecommend;", "setBookRecommend", "(Lcom/novelah/net/response/BookRecommend;)V", "getFlag", "()Z", "setFlag", "(Z)V", "getShortList", "setShortList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecommendPageResp {

    @NotNull
    private List<Banner> bannerImageList;

    @NotNull
    private List<Banner> bannerList;

    @NotNull
    private BookRecommend bookRecommend;

    @NotNull
    private List<BookRecommend> bookRecommendList;

    @NotNull
    private List<NovelBean> correctionList;
    private boolean flag;

    @NotNull
    private List<NovelBean> goodList;

    @NotNull
    private List<NovelBean> guessLikeList;

    @NotNull
    private List<NovelBean> limitFreeList;

    @NotNull
    private List<NovelBean> recentlyList;

    @NotNull
    private List<RecommendCategory> recommendCategoryList;

    @NotNull
    private List<? extends ShortVideoPlay> shortList;

    @NotNull
    private List<NovelBean> topList;
    private int type;

    public RecommendPageResp(@NotNull List<NovelBean> topList, @NotNull List<NovelBean> recentlyList, @NotNull List<NovelBean> goodList, @NotNull List<NovelBean> correctionList, @NotNull List<NovelBean> limitFreeList, @NotNull List<Banner> bannerImageList, int i, @NotNull List<BookRecommend> bookRecommendList, @NotNull List<Banner> bannerList, @NotNull List<RecommendCategory> recommendCategoryList, @NotNull List<NovelBean> guessLikeList, @NotNull BookRecommend bookRecommend, boolean z, @NotNull List<? extends ShortVideoPlay> shortList) {
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(recentlyList, "recentlyList");
        Intrinsics.checkNotNullParameter(goodList, "goodList");
        Intrinsics.checkNotNullParameter(correctionList, "correctionList");
        Intrinsics.checkNotNullParameter(limitFreeList, "limitFreeList");
        Intrinsics.checkNotNullParameter(bannerImageList, "bannerImageList");
        Intrinsics.checkNotNullParameter(bookRecommendList, "bookRecommendList");
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(recommendCategoryList, "recommendCategoryList");
        Intrinsics.checkNotNullParameter(guessLikeList, "guessLikeList");
        Intrinsics.checkNotNullParameter(bookRecommend, "bookRecommend");
        Intrinsics.checkNotNullParameter(shortList, "shortList");
        this.topList = topList;
        this.recentlyList = recentlyList;
        this.goodList = goodList;
        this.correctionList = correctionList;
        this.limitFreeList = limitFreeList;
        this.bannerImageList = bannerImageList;
        this.type = i;
        this.bookRecommendList = bookRecommendList;
        this.bannerList = bannerList;
        this.recommendCategoryList = recommendCategoryList;
        this.guessLikeList = guessLikeList;
        this.bookRecommend = bookRecommend;
        this.flag = z;
        this.shortList = shortList;
    }

    @NotNull
    public final List<NovelBean> component1() {
        return this.topList;
    }

    @NotNull
    public final List<RecommendCategory> component10() {
        return this.recommendCategoryList;
    }

    @NotNull
    public final List<NovelBean> component11() {
        return this.guessLikeList;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final BookRecommend getBookRecommend() {
        return this.bookRecommend;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getFlag() {
        return this.flag;
    }

    @NotNull
    public final List<ShortVideoPlay> component14() {
        return this.shortList;
    }

    @NotNull
    public final List<NovelBean> component2() {
        return this.recentlyList;
    }

    @NotNull
    public final List<NovelBean> component3() {
        return this.goodList;
    }

    @NotNull
    public final List<NovelBean> component4() {
        return this.correctionList;
    }

    @NotNull
    public final List<NovelBean> component5() {
        return this.limitFreeList;
    }

    @NotNull
    public final List<Banner> component6() {
        return this.bannerImageList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final List<BookRecommend> component8() {
        return this.bookRecommendList;
    }

    @NotNull
    public final List<Banner> component9() {
        return this.bannerList;
    }

    @NotNull
    public final RecommendPageResp copy(@NotNull List<NovelBean> topList, @NotNull List<NovelBean> recentlyList, @NotNull List<NovelBean> goodList, @NotNull List<NovelBean> correctionList, @NotNull List<NovelBean> limitFreeList, @NotNull List<Banner> bannerImageList, int type, @NotNull List<BookRecommend> bookRecommendList, @NotNull List<Banner> bannerList, @NotNull List<RecommendCategory> recommendCategoryList, @NotNull List<NovelBean> guessLikeList, @NotNull BookRecommend bookRecommend, boolean flag, @NotNull List<? extends ShortVideoPlay> shortList) {
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(recentlyList, "recentlyList");
        Intrinsics.checkNotNullParameter(goodList, "goodList");
        Intrinsics.checkNotNullParameter(correctionList, "correctionList");
        Intrinsics.checkNotNullParameter(limitFreeList, "limitFreeList");
        Intrinsics.checkNotNullParameter(bannerImageList, "bannerImageList");
        Intrinsics.checkNotNullParameter(bookRecommendList, "bookRecommendList");
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(recommendCategoryList, "recommendCategoryList");
        Intrinsics.checkNotNullParameter(guessLikeList, "guessLikeList");
        Intrinsics.checkNotNullParameter(bookRecommend, "bookRecommend");
        Intrinsics.checkNotNullParameter(shortList, "shortList");
        return new RecommendPageResp(topList, recentlyList, goodList, correctionList, limitFreeList, bannerImageList, type, bookRecommendList, bannerList, recommendCategoryList, guessLikeList, bookRecommend, flag, shortList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendPageResp)) {
            return false;
        }
        RecommendPageResp recommendPageResp = (RecommendPageResp) other;
        return Intrinsics.areEqual(this.topList, recommendPageResp.topList) && Intrinsics.areEqual(this.recentlyList, recommendPageResp.recentlyList) && Intrinsics.areEqual(this.goodList, recommendPageResp.goodList) && Intrinsics.areEqual(this.correctionList, recommendPageResp.correctionList) && Intrinsics.areEqual(this.limitFreeList, recommendPageResp.limitFreeList) && Intrinsics.areEqual(this.bannerImageList, recommendPageResp.bannerImageList) && this.type == recommendPageResp.type && Intrinsics.areEqual(this.bookRecommendList, recommendPageResp.bookRecommendList) && Intrinsics.areEqual(this.bannerList, recommendPageResp.bannerList) && Intrinsics.areEqual(this.recommendCategoryList, recommendPageResp.recommendCategoryList) && Intrinsics.areEqual(this.guessLikeList, recommendPageResp.guessLikeList) && Intrinsics.areEqual(this.bookRecommend, recommendPageResp.bookRecommend) && this.flag == recommendPageResp.flag && Intrinsics.areEqual(this.shortList, recommendPageResp.shortList);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.topList.hashCode() * 31) + this.recentlyList.hashCode()) * 31) + this.goodList.hashCode()) * 31) + this.correctionList.hashCode()) * 31) + this.limitFreeList.hashCode()) * 31) + this.bannerImageList.hashCode()) * 31) + this.type) * 31) + this.bookRecommendList.hashCode()) * 31) + this.bannerList.hashCode()) * 31) + this.recommendCategoryList.hashCode()) * 31) + this.guessLikeList.hashCode()) * 31) + this.bookRecommend.hashCode()) * 31) + IL1Iii.IL1Iii(this.flag)) * 31) + this.shortList.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommendPageResp(topList=" + this.topList + ", recentlyList=" + this.recentlyList + ", goodList=" + this.goodList + ", correctionList=" + this.correctionList + ", limitFreeList=" + this.limitFreeList + ", bannerImageList=" + this.bannerImageList + ", type=" + this.type + ", bookRecommendList=" + this.bookRecommendList + ", bannerList=" + this.bannerList + ", recommendCategoryList=" + this.recommendCategoryList + ", guessLikeList=" + this.guessLikeList + ", bookRecommend=" + this.bookRecommend + ", flag=" + this.flag + ", shortList=" + this.shortList + ")";
    }

    @NotNull
    public final List<Banner> getBannerImageList() {
        return this.bannerImageList;
    }

    @NotNull
    public final List<Banner> getBannerList() {
        return this.bannerList;
    }

    @NotNull
    public final BookRecommend getBookRecommend() {
        return this.bookRecommend;
    }

    @NotNull
    public final List<BookRecommend> getBookRecommendList() {
        return this.bookRecommendList;
    }

    @NotNull
    public final List<NovelBean> getCorrectionList() {
        return this.correctionList;
    }

    public final boolean getFlag() {
        return this.flag;
    }

    @NotNull
    public final List<NovelBean> getGoodList() {
        return this.goodList;
    }

    @NotNull
    public final List<NovelBean> getGuessLikeList() {
        return this.guessLikeList;
    }

    @NotNull
    public final List<NovelBean> getLimitFreeList() {
        return this.limitFreeList;
    }

    @NotNull
    public final List<NovelBean> getRecentlyList() {
        return this.recentlyList;
    }

    @NotNull
    public final List<RecommendCategory> getRecommendCategoryList() {
        return this.recommendCategoryList;
    }

    @NotNull
    public final List<ShortVideoPlay> getShortList() {
        return this.shortList;
    }

    @NotNull
    public final List<NovelBean> getTopList() {
        return this.topList;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBannerImageList(@NotNull List<Banner> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bannerImageList = list;
    }

    public final void setBannerList(@NotNull List<Banner> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bannerList = list;
    }

    public final void setBookRecommend(@NotNull BookRecommend bookRecommend) {
        Intrinsics.checkNotNullParameter(bookRecommend, "<set-?>");
        this.bookRecommend = bookRecommend;
    }

    public final void setBookRecommendList(@NotNull List<BookRecommend> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bookRecommendList = list;
    }

    public final void setCorrectionList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.correctionList = list;
    }

    public final void setFlag(boolean z) {
        this.flag = z;
    }

    public final void setGoodList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.goodList = list;
    }

    public final void setGuessLikeList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guessLikeList = list;
    }

    public final void setLimitFreeList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.limitFreeList = list;
    }

    public final void setRecentlyList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recentlyList = list;
    }

    public final void setRecommendCategoryList(@NotNull List<RecommendCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recommendCategoryList = list;
    }

    public final void setShortList(@NotNull List<? extends ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shortList = list;
    }

    public final void setTopList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.topList = list;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public /* synthetic */ RecommendPageResp(List list, List list2, List list3, List list4, List list5, List list6, int i, List list7, List list8, List list9, List list10, BookRecommend bookRecommend, boolean z, List list11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5, list6, i, list7, list8, list9, list10, bookRecommend, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? new ArrayList() : list11);
    }
}
