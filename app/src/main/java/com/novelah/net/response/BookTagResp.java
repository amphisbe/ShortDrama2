package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/novelah/net/response/BookTagResp;", "", "tagName", "", "novelTagList", "", "Lcom/novelah/net/response/NovelBean;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTagName", "()Ljava/lang/String;", "setTagName", "(Ljava/lang/String;)V", "getNovelTagList", "()Ljava/util/List;", "setNovelTagList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BookTagResp {

    @NotNull
    private List<? extends NovelBean> novelTagList;

    @NotNull
    private String tagName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookTagResp copy$default(BookTagResp bookTagResp, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bookTagResp.tagName;
        }
        if ((i & 2) != 0) {
            list = bookTagResp.novelTagList;
        }
        return bookTagResp.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    @NotNull
    public final List<NovelBean> component2() {
        return this.novelTagList;
    }

    @NotNull
    public final BookTagResp copy(@NotNull String tagName, @NotNull List<? extends NovelBean> novelTagList) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(novelTagList, "novelTagList");
        return new BookTagResp(tagName, novelTagList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookTagResp)) {
            return false;
        }
        BookTagResp bookTagResp = (BookTagResp) other;
        return Intrinsics.areEqual(this.tagName, bookTagResp.tagName) && Intrinsics.areEqual(this.novelTagList, bookTagResp.novelTagList);
    }

    public int hashCode() {
        return (this.tagName.hashCode() * 31) + this.novelTagList.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookTagResp(tagName=" + this.tagName + ", novelTagList=" + this.novelTagList + ")";
    }

    public BookTagResp(@NotNull String tagName, @NotNull List<? extends NovelBean> novelTagList) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(novelTagList, "novelTagList");
        this.tagName = tagName;
        this.novelTagList = novelTagList;
    }

    @NotNull
    public final List<NovelBean> getNovelTagList() {
        return this.novelTagList;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public final void setNovelTagList(@NotNull List<? extends NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.novelTagList = list;
    }

    public final void setTagName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagName = str;
    }
}
