package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.drake.brv.item.ItemHover;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\tHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003Ji\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u00101\u001a\u00020\u00102\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00068"}, d2 = {"Lcom/novelah/net/response/BookRecommend;", "Lcom/drake/brv/item/ItemHover;", "type", "", "novelBean", "Lcom/novelah/net/response/NovelBean;", "novelBeanList", "", "bannerList", "", "Lcom/novelah/net/response/Banner;", "recommendCategoryList", "Lcom/novelah/net/response/RecommendCategory;", "shortList", "Lcom/novelah/net/response/ShortVideoPlay;", "itemHover", "", "<init>", "(ILcom/novelah/net/response/NovelBean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getType", "()I", "setType", "(I)V", "getNovelBean", "()Lcom/novelah/net/response/NovelBean;", "setNovelBean", "(Lcom/novelah/net/response/NovelBean;)V", "getNovelBeanList", "()Ljava/util/List;", "setNovelBeanList", "(Ljava/util/List;)V", "getBannerList", "setBannerList", "getRecommendCategoryList", "setRecommendCategoryList", "getShortList", "setShortList", "getItemHover", "()Z", "setItemHover", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BookRecommend implements ItemHover {
    private static final int BANANER = 0;

    @NotNull
    private List<Banner> bannerList;
    private boolean itemHover;

    @Nullable
    private NovelBean novelBean;

    @NotNull
    private List<NovelBean> novelBeanList;

    @NotNull
    private List<RecommendCategory> recommendCategoryList;

    @NotNull
    private List<? extends ShortVideoPlay> shortList;
    private int type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int RecommendTAG = 1;
    private static final int TASK = 2;
    private static final int GOODSLIST = 3;
    private static final int NEW_BOOK = 4;
    private static final int ERROR_CORRECT = 5;
    private static final int LIMIT_INTEGRAL = 6;
    private static final int HOT = 7;
    private static final int LIKE = 8;
    private static final int LIKE_ITEM = 9;
    private static final int HOT_SHORT_LIST = 10;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/novelah/net/response/BookRecommend$Companion;", "", "<init>", "()V", "BANANER", "", "getBANANER", "()I", "RecommendTAG", "getRecommendTAG", "TASK", "getTASK", "GOODSLIST", "getGOODSLIST", "NEW_BOOK", "getNEW_BOOK", "ERROR_CORRECT", "getERROR_CORRECT", "LIMIT_INTEGRAL", "getLIMIT_INTEGRAL", "HOT", "getHOT", "LIKE", "getLIKE", "LIKE_ITEM", "getLIKE_ITEM", "HOT_SHORT_LIST", "getHOT_SHORT_LIST", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getBANANER() {
            return BookRecommend.BANANER;
        }

        public final int getERROR_CORRECT() {
            return BookRecommend.ERROR_CORRECT;
        }

        public final int getGOODSLIST() {
            return BookRecommend.GOODSLIST;
        }

        public final int getHOT() {
            return BookRecommend.HOT;
        }

        public final int getHOT_SHORT_LIST() {
            return BookRecommend.HOT_SHORT_LIST;
        }

        public final int getLIKE() {
            return BookRecommend.LIKE;
        }

        public final int getLIKE_ITEM() {
            return BookRecommend.LIKE_ITEM;
        }

        public final int getLIMIT_INTEGRAL() {
            return BookRecommend.LIMIT_INTEGRAL;
        }

        public final int getNEW_BOOK() {
            return BookRecommend.NEW_BOOK;
        }

        public final int getRecommendTAG() {
            return BookRecommend.RecommendTAG;
        }

        public final int getTASK() {
            return BookRecommend.TASK;
        }
    }

    public BookRecommend(int i, @Nullable NovelBean novelBean, @NotNull List<NovelBean> novelBeanList, @NotNull List<Banner> bannerList, @NotNull List<RecommendCategory> recommendCategoryList, @NotNull List<? extends ShortVideoPlay> shortList, boolean z) {
        Intrinsics.checkNotNullParameter(novelBeanList, "novelBeanList");
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(recommendCategoryList, "recommendCategoryList");
        Intrinsics.checkNotNullParameter(shortList, "shortList");
        this.type = i;
        this.novelBean = novelBean;
        this.novelBeanList = novelBeanList;
        this.bannerList = bannerList;
        this.recommendCategoryList = recommendCategoryList;
        this.shortList = shortList;
        this.itemHover = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookRecommend copy$default(BookRecommend bookRecommend, int i, NovelBean novelBean, List list, List list2, List list3, List list4, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bookRecommend.type;
        }
        if ((i2 & 2) != 0) {
            novelBean = bookRecommend.novelBean;
        }
        if ((i2 & 4) != 0) {
            list = bookRecommend.novelBeanList;
        }
        if ((i2 & 8) != 0) {
            list2 = bookRecommend.bannerList;
        }
        if ((i2 & 16) != 0) {
            list3 = bookRecommend.recommendCategoryList;
        }
        if ((i2 & 32) != 0) {
            list4 = bookRecommend.shortList;
        }
        if ((i2 & 64) != 0) {
            z = bookRecommend.itemHover;
        }
        List list5 = list4;
        boolean z2 = z;
        List list6 = list3;
        List list7 = list;
        return bookRecommend.copy(i, novelBean, list7, list2, list6, list5, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NovelBean getNovelBean() {
        return this.novelBean;
    }

    @NotNull
    public final List<NovelBean> component3() {
        return this.novelBeanList;
    }

    @NotNull
    public final List<Banner> component4() {
        return this.bannerList;
    }

    @NotNull
    public final List<RecommendCategory> component5() {
        return this.recommendCategoryList;
    }

    @NotNull
    public final List<ShortVideoPlay> component6() {
        return this.shortList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getItemHover() {
        return this.itemHover;
    }

    @NotNull
    public final BookRecommend copy(int type, @Nullable NovelBean novelBean, @NotNull List<NovelBean> novelBeanList, @NotNull List<Banner> bannerList, @NotNull List<RecommendCategory> recommendCategoryList, @NotNull List<? extends ShortVideoPlay> shortList, boolean itemHover) {
        Intrinsics.checkNotNullParameter(novelBeanList, "novelBeanList");
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(recommendCategoryList, "recommendCategoryList");
        Intrinsics.checkNotNullParameter(shortList, "shortList");
        return new BookRecommend(type, novelBean, novelBeanList, bannerList, recommendCategoryList, shortList, itemHover);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookRecommend)) {
            return false;
        }
        BookRecommend bookRecommend = (BookRecommend) other;
        return this.type == bookRecommend.type && Intrinsics.areEqual(this.novelBean, bookRecommend.novelBean) && Intrinsics.areEqual(this.novelBeanList, bookRecommend.novelBeanList) && Intrinsics.areEqual(this.bannerList, bookRecommend.bannerList) && Intrinsics.areEqual(this.recommendCategoryList, bookRecommend.recommendCategoryList) && Intrinsics.areEqual(this.shortList, bookRecommend.shortList) && this.itemHover == bookRecommend.itemHover;
    }

    public int hashCode() {
        int i = this.type * 31;
        NovelBean novelBean = this.novelBean;
        return ((((((((((i + (novelBean == null ? 0 : novelBean.hashCode())) * 31) + this.novelBeanList.hashCode()) * 31) + this.bannerList.hashCode()) * 31) + this.recommendCategoryList.hashCode()) * 31) + this.shortList.hashCode()) * 31) + IL1Iii.IL1Iii(this.itemHover);
    }

    @NotNull
    public String toString() {
        return "BookRecommend(type=" + this.type + ", novelBean=" + this.novelBean + ", novelBeanList=" + this.novelBeanList + ", bannerList=" + this.bannerList + ", recommendCategoryList=" + this.recommendCategoryList + ", shortList=" + this.shortList + ", itemHover=" + this.itemHover + ")";
    }

    @NotNull
    public final List<Banner> getBannerList() {
        return this.bannerList;
    }

    @Override // com.drake.brv.item.ItemHover
    public boolean getItemHover() {
        return this.itemHover;
    }

    @Nullable
    public final NovelBean getNovelBean() {
        return this.novelBean;
    }

    @NotNull
    public final List<NovelBean> getNovelBeanList() {
        return this.novelBeanList;
    }

    @NotNull
    public final List<RecommendCategory> getRecommendCategoryList() {
        return this.recommendCategoryList;
    }

    @NotNull
    public final List<ShortVideoPlay> getShortList() {
        return this.shortList;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBannerList(@NotNull List<Banner> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bannerList = list;
    }

    @Override // com.drake.brv.item.ItemHover
    public void setItemHover(boolean z) {
        this.itemHover = z;
    }

    public final void setNovelBean(@Nullable NovelBean novelBean) {
        this.novelBean = novelBean;
    }

    public final void setNovelBeanList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.novelBeanList = list;
    }

    public final void setRecommendCategoryList(@NotNull List<RecommendCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recommendCategoryList = list;
    }

    public final void setShortList(@NotNull List<? extends ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shortList = list;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public /* synthetic */ BookRecommend(int i, NovelBean novelBean, List list, List list2, List list3, List list4, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : novelBean, (i2 & 4) != 0 ? new ArrayList() : list, (i2 & 8) != 0 ? new ArrayList() : list2, (i2 & 16) != 0 ? new ArrayList() : list3, (i2 & 32) != 0 ? new ArrayList() : list4, (i2 & 64) != 0 ? false : z);
    }
}
