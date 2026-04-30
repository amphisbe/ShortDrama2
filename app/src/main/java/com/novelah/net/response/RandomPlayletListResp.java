package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003Ja\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\nHÖ\u0001J\t\u0010/\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u00060"}, d2 = {"Lcom/novelah/net/response/RandomPlayletListResp;", "", "shortSeriesList", "", "Lcom/novelah/net/response/ShortVideoPlay;", "title", "", "shortLikeSeriesList", "likeTitle", "intervalTime", "", "showShortSeriesList", "showTitle", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getShortSeriesList", "()Ljava/util/List;", "setShortSeriesList", "(Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getShortLikeSeriesList", "setShortLikeSeriesList", "getLikeTitle", "setLikeTitle", "getIntervalTime", "()I", "setIntervalTime", "(I)V", "getShowShortSeriesList", "setShowShortSeriesList", "getShowTitle", "setShowTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RandomPlayletListResp {
    private int intervalTime;

    @NotNull
    private String likeTitle;

    @NotNull
    private List<ShortVideoPlay> shortLikeSeriesList;

    @NotNull
    private List<ShortVideoPlay> shortSeriesList;

    @NotNull
    private List<ShortVideoPlay> showShortSeriesList;

    @NotNull
    private String showTitle;

    @NotNull
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RandomPlayletListResp copy$default(RandomPlayletListResp randomPlayletListResp, List list, String str, List list2, String str2, int i, List list3, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = randomPlayletListResp.shortSeriesList;
        }
        if ((i2 & 2) != 0) {
            str = randomPlayletListResp.title;
        }
        if ((i2 & 4) != 0) {
            list2 = randomPlayletListResp.shortLikeSeriesList;
        }
        if ((i2 & 8) != 0) {
            str2 = randomPlayletListResp.likeTitle;
        }
        if ((i2 & 16) != 0) {
            i = randomPlayletListResp.intervalTime;
        }
        if ((i2 & 32) != 0) {
            list3 = randomPlayletListResp.showShortSeriesList;
        }
        if ((i2 & 64) != 0) {
            str3 = randomPlayletListResp.showTitle;
        }
        List list4 = list3;
        String str4 = str3;
        int i3 = i;
        List list5 = list2;
        return randomPlayletListResp.copy(list, str, list5, str2, i3, list4, str4);
    }

    @NotNull
    public final List<ShortVideoPlay> component1() {
        return this.shortSeriesList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<ShortVideoPlay> component3() {
        return this.shortLikeSeriesList;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLikeTitle() {
        return this.likeTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIntervalTime() {
        return this.intervalTime;
    }

    @NotNull
    public final List<ShortVideoPlay> component6() {
        return this.showShortSeriesList;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShowTitle() {
        return this.showTitle;
    }

    @NotNull
    public final RandomPlayletListResp copy(@NotNull List<ShortVideoPlay> shortSeriesList, @NotNull String title, @NotNull List<ShortVideoPlay> shortLikeSeriesList, @NotNull String likeTitle, int intervalTime, @NotNull List<ShortVideoPlay> showShortSeriesList, @NotNull String showTitle) {
        Intrinsics.checkNotNullParameter(shortSeriesList, "shortSeriesList");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(shortLikeSeriesList, "shortLikeSeriesList");
        Intrinsics.checkNotNullParameter(likeTitle, "likeTitle");
        Intrinsics.checkNotNullParameter(showShortSeriesList, "showShortSeriesList");
        Intrinsics.checkNotNullParameter(showTitle, "showTitle");
        return new RandomPlayletListResp(shortSeriesList, title, shortLikeSeriesList, likeTitle, intervalTime, showShortSeriesList, showTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RandomPlayletListResp)) {
            return false;
        }
        RandomPlayletListResp randomPlayletListResp = (RandomPlayletListResp) other;
        return Intrinsics.areEqual(this.shortSeriesList, randomPlayletListResp.shortSeriesList) && Intrinsics.areEqual(this.title, randomPlayletListResp.title) && Intrinsics.areEqual(this.shortLikeSeriesList, randomPlayletListResp.shortLikeSeriesList) && Intrinsics.areEqual(this.likeTitle, randomPlayletListResp.likeTitle) && this.intervalTime == randomPlayletListResp.intervalTime && Intrinsics.areEqual(this.showShortSeriesList, randomPlayletListResp.showShortSeriesList) && Intrinsics.areEqual(this.showTitle, randomPlayletListResp.showTitle);
    }

    public int hashCode() {
        return (((((((((((this.shortSeriesList.hashCode() * 31) + this.title.hashCode()) * 31) + this.shortLikeSeriesList.hashCode()) * 31) + this.likeTitle.hashCode()) * 31) + this.intervalTime) * 31) + this.showShortSeriesList.hashCode()) * 31) + this.showTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "RandomPlayletListResp(shortSeriesList=" + this.shortSeriesList + ", title=" + this.title + ", shortLikeSeriesList=" + this.shortLikeSeriesList + ", likeTitle=" + this.likeTitle + ", intervalTime=" + this.intervalTime + ", showShortSeriesList=" + this.showShortSeriesList + ", showTitle=" + this.showTitle + ")";
    }

    public RandomPlayletListResp(@NotNull List<ShortVideoPlay> shortSeriesList, @NotNull String title, @NotNull List<ShortVideoPlay> shortLikeSeriesList, @NotNull String likeTitle, int i, @NotNull List<ShortVideoPlay> showShortSeriesList, @NotNull String showTitle) {
        Intrinsics.checkNotNullParameter(shortSeriesList, "shortSeriesList");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(shortLikeSeriesList, "shortLikeSeriesList");
        Intrinsics.checkNotNullParameter(likeTitle, "likeTitle");
        Intrinsics.checkNotNullParameter(showShortSeriesList, "showShortSeriesList");
        Intrinsics.checkNotNullParameter(showTitle, "showTitle");
        this.shortSeriesList = shortSeriesList;
        this.title = title;
        this.shortLikeSeriesList = shortLikeSeriesList;
        this.likeTitle = likeTitle;
        this.intervalTime = i;
        this.showShortSeriesList = showShortSeriesList;
        this.showTitle = showTitle;
    }

    public final int getIntervalTime() {
        return this.intervalTime;
    }

    @NotNull
    public final String getLikeTitle() {
        return this.likeTitle;
    }

    @NotNull
    public final List<ShortVideoPlay> getShortLikeSeriesList() {
        return this.shortLikeSeriesList;
    }

    @NotNull
    public final List<ShortVideoPlay> getShortSeriesList() {
        return this.shortSeriesList;
    }

    @NotNull
    public final List<ShortVideoPlay> getShowShortSeriesList() {
        return this.showShortSeriesList;
    }

    @NotNull
    public final String getShowTitle() {
        return this.showTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setIntervalTime(int i) {
        this.intervalTime = i;
    }

    public final void setLikeTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.likeTitle = str;
    }

    public final void setShortLikeSeriesList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shortLikeSeriesList = list;
    }

    public final void setShortSeriesList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shortSeriesList = list;
    }

    public final void setShowShortSeriesList(@NotNull List<ShortVideoPlay> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.showShortSeriesList = list;
    }

    public final void setShowTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showTitle = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
