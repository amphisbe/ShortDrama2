package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.novelah.util.EventUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003Jm\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00107\u001a\u00020\u000f2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\rHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0013\"\u0004\b \u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010)\"\u0004\b*\u0010+¨\u0006;"}, d2 = {"Lcom/novelah/net/response/MyReadHistoryBean;", "", "novelChapterId", "", EventUtils.AUTHOR, "summary", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "name", "title", "isCollect", "novelId", "", "contractOnlyOne", "", "isSelect", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZ)V", "getNovelChapterId", "()Ljava/lang/String;", "setNovelChapterId", "(Ljava/lang/String;)V", "getAuthor", "setAuthor", "getSummary", "setSummary", "getPhoto", "setPhoto", "getName", "setName", "getTitle", "setTitle", "setCollect", "getNovelId", "()J", "setNovelId", "(J)V", "getContractOnlyOne", "()I", "setContractOnlyOne", "(I)V", "()Z", "setSelect", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MyReadHistoryBean {

    @NotNull
    private String author;
    private int contractOnlyOne;

    @NotNull
    private String isCollect;
    private boolean isSelect;

    @NotNull
    private String name;

    @NotNull
    private String novelChapterId;
    private long novelId;

    @NotNull
    private String photo;

    @NotNull
    private String summary;

    @NotNull
    private String title;

    public MyReadHistoryBean(@NotNull String novelChapterId, @NotNull String author, @NotNull String summary, @NotNull String photo, @NotNull String name, @NotNull String title, @NotNull String isCollect, long j, int i, boolean z) {
        Intrinsics.checkNotNullParameter(novelChapterId, "novelChapterId");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(isCollect, "isCollect");
        this.novelChapterId = novelChapterId;
        this.author = author;
        this.summary = summary;
        this.photo = photo;
        this.name = name;
        this.title = title;
        this.isCollect = isCollect;
        this.novelId = j;
        this.contractOnlyOne = i;
        this.isSelect = z;
    }

    public static /* synthetic */ MyReadHistoryBean copy$default(MyReadHistoryBean myReadHistoryBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = myReadHistoryBean.novelChapterId;
        }
        if ((i2 & 2) != 0) {
            str2 = myReadHistoryBean.author;
        }
        if ((i2 & 4) != 0) {
            str3 = myReadHistoryBean.summary;
        }
        if ((i2 & 8) != 0) {
            str4 = myReadHistoryBean.photo;
        }
        if ((i2 & 16) != 0) {
            str5 = myReadHistoryBean.name;
        }
        if ((i2 & 32) != 0) {
            str6 = myReadHistoryBean.title;
        }
        if ((i2 & 64) != 0) {
            str7 = myReadHistoryBean.isCollect;
        }
        if ((i2 & 128) != 0) {
            j = myReadHistoryBean.novelId;
        }
        if ((i2 & 256) != 0) {
            i = myReadHistoryBean.contractOnlyOne;
        }
        if ((i2 & 512) != 0) {
            z = myReadHistoryBean.isSelect;
        }
        long j2 = j;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        return myReadHistoryBean.copy(str, str2, str12, str10, str11, str8, str9, j2, i, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNovelChapterId() {
        return this.novelChapterId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIsCollect() {
        return this.isCollect;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getNovelId() {
        return this.novelId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getContractOnlyOne() {
        return this.contractOnlyOne;
    }

    @NotNull
    public final MyReadHistoryBean copy(@NotNull String novelChapterId, @NotNull String author, @NotNull String summary, @NotNull String photo, @NotNull String name, @NotNull String title, @NotNull String isCollect, long novelId, int contractOnlyOne, boolean isSelect) {
        Intrinsics.checkNotNullParameter(novelChapterId, "novelChapterId");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(isCollect, "isCollect");
        return new MyReadHistoryBean(novelChapterId, author, summary, photo, name, title, isCollect, novelId, contractOnlyOne, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyReadHistoryBean)) {
            return false;
        }
        MyReadHistoryBean myReadHistoryBean = (MyReadHistoryBean) other;
        return Intrinsics.areEqual(this.novelChapterId, myReadHistoryBean.novelChapterId) && Intrinsics.areEqual(this.author, myReadHistoryBean.author) && Intrinsics.areEqual(this.summary, myReadHistoryBean.summary) && Intrinsics.areEqual(this.photo, myReadHistoryBean.photo) && Intrinsics.areEqual(this.name, myReadHistoryBean.name) && Intrinsics.areEqual(this.title, myReadHistoryBean.title) && Intrinsics.areEqual(this.isCollect, myReadHistoryBean.isCollect) && this.novelId == myReadHistoryBean.novelId && this.contractOnlyOne == myReadHistoryBean.contractOnlyOne && this.isSelect == myReadHistoryBean.isSelect;
    }

    public int hashCode() {
        return (((((((((((((((((this.novelChapterId.hashCode() * 31) + this.author.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.photo.hashCode()) * 31) + this.name.hashCode()) * 31) + this.title.hashCode()) * 31) + this.isCollect.hashCode()) * 31) + IL1Iii.IL1Iii(this.novelId)) * 31) + this.contractOnlyOne) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.isSelect);
    }

    @NotNull
    public String toString() {
        return "MyReadHistoryBean(novelChapterId=" + this.novelChapterId + ", author=" + this.author + ", summary=" + this.summary + ", photo=" + this.photo + ", name=" + this.name + ", title=" + this.title + ", isCollect=" + this.isCollect + ", novelId=" + this.novelId + ", contractOnlyOne=" + this.contractOnlyOne + ", isSelect=" + this.isSelect + ")";
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    public final int getContractOnlyOne() {
        return this.contractOnlyOne;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNovelChapterId() {
        return this.novelChapterId;
    }

    public final long getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String isCollect() {
        return this.isCollect;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setAuthor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.author = str;
    }

    public final void setCollect(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isCollect = str;
    }

    public final void setContractOnlyOne(int i) {
        this.contractOnlyOne = i;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNovelChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelChapterId = str;
    }

    public final void setNovelId(long j) {
        this.novelId = j;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setSummary(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summary = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public /* synthetic */ MyReadHistoryBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, j, i, (i2 & 512) != 0 ? false : z);
    }
}
