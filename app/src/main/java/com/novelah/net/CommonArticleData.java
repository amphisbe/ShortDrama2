package com.novelah.net;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\fHÆ\u0003J[\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fHÆ\u0001J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010#\u001a\u00020\u0004HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/novelah/net/CommonArticleData;", "T", "", "curPage", "", "offset", "over", "", "pageCount", "size", "total", "datas", "", "<init>", "(IIZIIILjava/util/List;)V", "getCurPage", "()I", "getOffset", "getOver", "()Z", "getPageCount", "getSize", "getTotal", "getDatas", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommonArticleData<T> {
    private final int curPage;

    @NotNull
    private final List<T> datas;
    private final int offset;
    private final boolean over;
    private final int pageCount;
    private final int size;
    private final int total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommonArticleData copy$default(CommonArticleData commonArticleData, int i, int i2, boolean z, int i3, int i4, int i5, List list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = commonArticleData.curPage;
        }
        if ((i6 & 2) != 0) {
            i2 = commonArticleData.offset;
        }
        if ((i6 & 4) != 0) {
            z = commonArticleData.over;
        }
        if ((i6 & 8) != 0) {
            i3 = commonArticleData.pageCount;
        }
        if ((i6 & 16) != 0) {
            i4 = commonArticleData.size;
        }
        if ((i6 & 32) != 0) {
            i5 = commonArticleData.total;
        }
        if ((i6 & 64) != 0) {
            list = commonArticleData.datas;
        }
        int i7 = i5;
        List list2 = list;
        int i8 = i4;
        boolean z2 = z;
        return commonArticleData.copy(i, i2, z2, i3, i8, i7, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurPage() {
        return this.curPage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOver() {
        return this.over;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final List<T> component7() {
        return this.datas;
    }

    @NotNull
    public final CommonArticleData<T> copy(int curPage, int offset, boolean over, int pageCount, int size, int total, @NotNull List<? extends T> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        return new CommonArticleData<>(curPage, offset, over, pageCount, size, total, datas);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonArticleData)) {
            return false;
        }
        CommonArticleData commonArticleData = (CommonArticleData) other;
        return this.curPage == commonArticleData.curPage && this.offset == commonArticleData.offset && this.over == commonArticleData.over && this.pageCount == commonArticleData.pageCount && this.size == commonArticleData.size && this.total == commonArticleData.total && Intrinsics.areEqual(this.datas, commonArticleData.datas);
    }

    public int hashCode() {
        return (((((((((((this.curPage * 31) + this.offset) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.over)) * 31) + this.pageCount) * 31) + this.size) * 31) + this.total) * 31) + this.datas.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommonArticleData(curPage=" + this.curPage + ", offset=" + this.offset + ", over=" + this.over + ", pageCount=" + this.pageCount + ", size=" + this.size + ", total=" + this.total + ", datas=" + this.datas + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonArticleData(int i, int i2, boolean z, int i3, int i4, int i5, @NotNull List<? extends T> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.curPage = i;
        this.offset = i2;
        this.over = z;
        this.pageCount = i3;
        this.size = i4;
        this.total = i5;
        this.datas = datas;
    }

    public final int getCurPage() {
        return this.curPage;
    }

    @NotNull
    public final List<T> getDatas() {
        return this.datas;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final boolean getOver() {
        return this.over;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getTotal() {
        return this.total;
    }
}
