package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/novelah/net/response/ShortPageResp;", "", "type", "", "bannerList", "", "Lcom/novelah/net/response/Banner;", "hotShortList", "", "Lcom/novelah/net/response/ShortVideoPlay;", "newShortList", "hotNovelList", "Lcom/novelah/net/response/NovelBean;", "shortVideo", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/novelah/net/response/ShortVideoPlay;)V", "getType", "()I", "setType", "(I)V", "getBannerList", "()Ljava/util/List;", "setBannerList", "(Ljava/util/List;)V", "getHotShortList", "setHotShortList", "getNewShortList", "setNewShortList", "getHotNovelList", "setHotNovelList", "getShortVideo", "()Lcom/novelah/net/response/ShortVideoPlay;", "setShortVideo", "(Lcom/novelah/net/response/ShortVideoPlay;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShortPageResp {
    private static final int BANANER = 0;

    @NotNull
    private List<Banner> bannerList;

    @NotNull
    private List<NovelBean> hotNovelList;

    @NotNull
    private List<ShortVideoPlay> hotShortList;

    @NotNull
    private List<ShortVideoPlay> newShortList;

    @Nullable
    private ShortVideoPlay shortVideo;
    private int type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int HOT_SHORT_LIST = 1;
    private static final int NEW_SHORT_LIST = 2;
    private static final int POPULAR_SHORT_LIST = 3;
    private static final int SHORT_VIDEO = 4;
    private static final int HomeTask = 5;
    private static final int HOT_NOVEL_LIST = 6;
    private static final int RANK_SHORT_LIST = 7;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/response/ShortPageResp$Companion;", "", "<init>", "()V", "BANANER", "", "getBANANER", "()I", "HOT_SHORT_LIST", "getHOT_SHORT_LIST", "NEW_SHORT_LIST", "getNEW_SHORT_LIST", "POPULAR_SHORT_LIST", "getPOPULAR_SHORT_LIST", "SHORT_VIDEO", "getSHORT_VIDEO", "HomeTask", "getHomeTask", "HOT_NOVEL_LIST", "getHOT_NOVEL_LIST", "RANK_SHORT_LIST", "getRANK_SHORT_LIST", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getBANANER() {
            return ShortPageResp.BANANER;
        }

        public final int getHOT_NOVEL_LIST() {
            return ShortPageResp.HOT_NOVEL_LIST;
        }

        public final int getHOT_SHORT_LIST() {
            return ShortPageResp.HOT_SHORT_LIST;
        }

        public final int getHomeTask() {
            return ShortPageResp.HomeTask;
        }

        public final int getNEW_SHORT_LIST() {
            return ShortPageResp.NEW_SHORT_LIST;
        }

        public final int getPOPULAR_SHORT_LIST() {
            return ShortPageResp.POPULAR_SHORT_LIST;
        }

        public final int getRANK_SHORT_LIST() {
            return ShortPageResp.RANK_SHORT_LIST;
        }

        public final int getSHORT_VIDEO() {
            return ShortPageResp.SHORT_VIDEO;
        }
    }

    public ShortPageResp(int i, @NotNull List<Banner> bannerList, @NotNull List<ShortVideoPlay> hotShortList, @NotNull List<ShortVideoPlay> newShortList, @NotNull List<NovelBean> hotNovelList, @Nullable ShortVideoPlay shortVideoPlay) {
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(hotShortList, "hotShortList");
        Intrinsics.checkNotNullParameter(newShortList, "newShortList");
        Intrinsics.checkNotNullParameter(hotNovelList, "hotNovelList");
        this.type = i;
        this.bannerList = bannerList;
        this.hotShortList = hotShortList;
        this.newShortList = newShortList;
        this.hotNovelList = hotNovelList;
        this.shortVideo = shortVideoPlay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShortPageResp copy$default(ShortPageResp shortPageResp, int i, List list, List list2, List list3, List list4, ShortVideoPlay shortVideoPlay, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = shortPageResp.type;
        }
        if ((i2 & 2) != 0) {
            list = shortPageResp.bannerList;
        }
        if ((i2 & 4) != 0) {
            list2 = shortPageResp.hotShortList;
        }
        if ((i2 & 8) != 0) {
            list3 = shortPageResp.newShortList;
        }
        if ((i2 & 16) != 0) {
            list4 = shortPageResp.hotNovelList;
        }
        if ((i2 & 32) != 0) {
            shortVideoPlay = shortPageResp.shortVideo;
        }
        List list5 = list4;
        ShortVideoPlay shortVideoPlay2 = shortVideoPlay;
        return shortPageResp.copy(i, list, list2, list3, list5, shortVideoPlay2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final List<Banner> component2() {
        return this.bannerList;
    }

    @NotNull
    public final List<ShortVideoPlay> component3() {
        return this.hotShortList;
    }

    @NotNull
    public final List<ShortVideoPlay> component4() {
        return this.newShortList;
    }

    @NotNull
    public final List<NovelBean> component5() {
        return this.hotNovelList;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ShortVideoPlay getShortVideo() {
        return this.shortVideo;
    }

    @NotNull
    public final ShortPageResp copy(int type, @NotNull List<Banner> bannerList, @NotNull List<ShortVideoPlay> hotShortList, @NotNull List<ShortVideoPlay> newShortList, @NotNull List<NovelBean> hotNovelList, @Nullable ShortVideoPlay shortVideo) {
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(hotShortList, "hotShortList");
        Intrinsics.checkNotNullParameter(newShortList, "newShortList");
        Intrinsics.checkNotNullParameter(hotNovelList, "hotNovelList");
        return new ShortPageResp(type, bannerList, hotShortList, newShortList, hotNovelList, shortVideo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShortPageResp)) {
            return false;
        }
        ShortPageResp shortPageResp = (ShortPageResp) other;
        return this.type == shortPageResp.type && Intrinsics.areEqual(this.bannerList, shortPageResp.bannerList) && Intrinsics.areEqual(this.hotShortList, shortPageResp.hotShortList) && Intrinsics.areEqual(this.newShortList, shortPageResp.newShortList) && Intrinsics.areEqual(this.hotNovelList, shortPageResp.hotNovelList) && Intrinsics.areEqual(this.shortVideo, shortPageResp.shortVideo);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.type * 31) + this.bannerList.hashCode()) * 31) + this.hotShortList.hashCode()) * 31) + this.newShortList.hashCode()) * 31) + this.hotNovelList.hashCode()) * 31;
        ShortVideoPlay shortVideoPlay = this.shortVideo;
        return iHashCode + (shortVideoPlay == null ? 0 : shortVideoPlay.hashCode());
    }

    @NotNull
    public String toString() {
        return "ShortPageResp(type=" + this.type + ", bannerList=" + this.bannerList + ", hotShortList=" + this.hotShortList + ", newShortList=" + this.newShortList + ", hotNovelList=" + this.hotNovelList + ", shortVideo=" + this.shortVideo + ")";
    }

    @NotNull
    public final List<Banner> getBannerList() {
        return this.bannerList;
    }

    @NotNull
    public final List<NovelBean> getHotNovelList() {
        return this.hotNovelList;
    }

    @NotNull
    public final List<ShortVideoPlay> getHotShortList() {
        return this.hotShortList;
    }

    @NotNull
    public final List<ShortVideoPlay> getNewShortList() {
        return this.newShortList;
    }

    @Nullable
    public final ShortVideoPlay getShortVideo() {
        return this.shortVideo;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBannerList(@NotNull List<Banner> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bannerList = list;
    }

    public final void setHotNovelList(@NotNull List<NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotNovelList = list;
    }

    public final void setHotShortList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotShortList = list;
    }

    public final void setNewShortList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.newShortList = list;
    }

    public final void setShortVideo(@Nullable ShortVideoPlay shortVideoPlay) {
        this.shortVideo = shortVideoPlay;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public /* synthetic */ ShortPageResp(int i, List list, List list2, List list3, List list4, ShortVideoPlay shortVideoPlay, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : list, (i2 & 4) != 0 ? new ArrayList() : list2, (i2 & 8) != 0 ? new ArrayList() : list3, (i2 & 16) != 0 ? new ArrayList() : list4, (i2 & 32) != 0 ? null : shortVideoPlay);
    }
}
