package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006("}, d2 = {"Lcom/novelah/net/response/GetLastReadResp;", "", "novelId", "", "name", "", "novelChapterId", "chapterNo", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "collect", "<init>", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getNovelId", "()I", "setNovelId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getNovelChapterId", "setNovelChapterId", "getChapterNo", "setChapterNo", "getPhoto", "setPhoto", "getCollect", "setCollect", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetLastReadResp {
    private int chapterNo;

    @NotNull
    private String collect;

    @NotNull
    private String name;
    private int novelChapterId;
    private int novelId;

    @NotNull
    private String photo;

    public static /* synthetic */ GetLastReadResp copy$default(GetLastReadResp getLastReadResp, int i, String str, int i2, int i3, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = getLastReadResp.novelId;
        }
        if ((i4 & 2) != 0) {
            str = getLastReadResp.name;
        }
        if ((i4 & 4) != 0) {
            i2 = getLastReadResp.novelChapterId;
        }
        if ((i4 & 8) != 0) {
            i3 = getLastReadResp.chapterNo;
        }
        if ((i4 & 16) != 0) {
            str2 = getLastReadResp.photo;
        }
        if ((i4 & 32) != 0) {
            str3 = getLastReadResp.collect;
        }
        String str4 = str2;
        String str5 = str3;
        return getLastReadResp.copy(i, str, i2, i3, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNovelId() {
        return this.novelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNovelChapterId() {
        return this.novelChapterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getChapterNo() {
        return this.chapterNo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCollect() {
        return this.collect;
    }

    @NotNull
    public final GetLastReadResp copy(int novelId, @NotNull String name, int novelChapterId, int chapterNo, @NotNull String photo, @NotNull String collect) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(collect, "collect");
        return new GetLastReadResp(novelId, name, novelChapterId, chapterNo, photo, collect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetLastReadResp)) {
            return false;
        }
        GetLastReadResp getLastReadResp = (GetLastReadResp) other;
        return this.novelId == getLastReadResp.novelId && Intrinsics.areEqual(this.name, getLastReadResp.name) && this.novelChapterId == getLastReadResp.novelChapterId && this.chapterNo == getLastReadResp.chapterNo && Intrinsics.areEqual(this.photo, getLastReadResp.photo) && Intrinsics.areEqual(this.collect, getLastReadResp.collect);
    }

    public int hashCode() {
        return (((((((((this.novelId * 31) + this.name.hashCode()) * 31) + this.novelChapterId) * 31) + this.chapterNo) * 31) + this.photo.hashCode()) * 31) + this.collect.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetLastReadResp(novelId=" + this.novelId + ", name=" + this.name + ", novelChapterId=" + this.novelChapterId + ", chapterNo=" + this.chapterNo + ", photo=" + this.photo + ", collect=" + this.collect + ")";
    }

    public GetLastReadResp(int i, @NotNull String name, int i2, int i3, @NotNull String photo, @NotNull String collect) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(collect, "collect");
        this.novelId = i;
        this.name = name;
        this.novelChapterId = i2;
        this.chapterNo = i3;
        this.photo = photo;
        this.collect = collect;
    }

    public final int getChapterNo() {
        return this.chapterNo;
    }

    @NotNull
    public final String getCollect() {
        return this.collect;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getNovelChapterId() {
        return this.novelChapterId;
    }

    public final int getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final void setChapterNo(int i) {
        this.chapterNo = i;
    }

    public final void setCollect(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.collect = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNovelChapterId(int i) {
        this.novelChapterId = i;
    }

    public final void setNovelId(int i) {
        this.novelId = i;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }
}
