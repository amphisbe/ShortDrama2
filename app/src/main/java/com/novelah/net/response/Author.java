package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003Jc\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0005HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b!\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016¨\u00063"}, d2 = {"Lcom/novelah/net/response/Author;", "", "penName", "", "authonId", "", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "homePageName", "homePageIntro", "bookNum", "fansNum", "isFans", "words", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIII)V", "getPenName", "()Ljava/lang/String;", "setPenName", "(Ljava/lang/String;)V", "getAuthonId", "()I", "setAuthonId", "(I)V", "getPhoto", "setPhoto", "getHomePageName", "setHomePageName", "getHomePageIntro", "setHomePageIntro", "getBookNum", "setBookNum", "getFansNum", "setFansNum", "setFans", "getWords", "setWords", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Author {
    private int authonId;
    private int bookNum;
    private int fansNum;
    private String homePageIntro;
    private String homePageName;
    private int isFans;
    private String penName;
    private String photo;
    private int words;

    public static /* synthetic */ Author copy$default(Author author, String str, int i, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = author.penName;
        }
        if ((i6 & 2) != 0) {
            i = author.authonId;
        }
        if ((i6 & 4) != 0) {
            str2 = author.photo;
        }
        if ((i6 & 8) != 0) {
            str3 = author.homePageName;
        }
        if ((i6 & 16) != 0) {
            str4 = author.homePageIntro;
        }
        if ((i6 & 32) != 0) {
            i2 = author.bookNum;
        }
        if ((i6 & 64) != 0) {
            i3 = author.fansNum;
        }
        if ((i6 & 128) != 0) {
            i4 = author.isFans;
        }
        if ((i6 & 256) != 0) {
            i5 = author.words;
        }
        int i7 = i4;
        int i8 = i5;
        int i9 = i2;
        int i10 = i3;
        String str5 = str4;
        String str6 = str2;
        return author.copy(str, i, str6, str3, str5, i9, i10, i7, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPenName() {
        return this.penName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAuthonId() {
        return this.authonId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHomePageName() {
        return this.homePageName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHomePageIntro() {
        return this.homePageIntro;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBookNum() {
        return this.bookNum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFansNum() {
        return this.fansNum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIsFans() {
        return this.isFans;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getWords() {
        return this.words;
    }

    public final Author copy(String penName, int authonId, String photo, String homePageName, String homePageIntro, int bookNum, int fansNum, int isFans, int words) {
        Intrinsics.checkNotNullParameter(penName, "penName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(homePageName, "homePageName");
        Intrinsics.checkNotNullParameter(homePageIntro, "homePageIntro");
        return new Author(penName, authonId, photo, homePageName, homePageIntro, bookNum, fansNum, isFans, words);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Author)) {
            return false;
        }
        Author author = (Author) other;
        return Intrinsics.areEqual(this.penName, author.penName) && this.authonId == author.authonId && Intrinsics.areEqual(this.photo, author.photo) && Intrinsics.areEqual(this.homePageName, author.homePageName) && Intrinsics.areEqual(this.homePageIntro, author.homePageIntro) && this.bookNum == author.bookNum && this.fansNum == author.fansNum && this.isFans == author.isFans && this.words == author.words;
    }

    public int hashCode() {
        return (((((((((((((((this.penName.hashCode() * 31) + this.authonId) * 31) + this.photo.hashCode()) * 31) + this.homePageName.hashCode()) * 31) + this.homePageIntro.hashCode()) * 31) + this.bookNum) * 31) + this.fansNum) * 31) + this.isFans) * 31) + this.words;
    }

    public String toString() {
        return "Author(penName=" + this.penName + ", authonId=" + this.authonId + ", photo=" + this.photo + ", homePageName=" + this.homePageName + ", homePageIntro=" + this.homePageIntro + ", bookNum=" + this.bookNum + ", fansNum=" + this.fansNum + ", isFans=" + this.isFans + ", words=" + this.words + ")";
    }

    public Author(String penName, int i, String photo, String homePageName, String homePageIntro, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(penName, "penName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(homePageName, "homePageName");
        Intrinsics.checkNotNullParameter(homePageIntro, "homePageIntro");
        this.penName = penName;
        this.authonId = i;
        this.photo = photo;
        this.homePageName = homePageName;
        this.homePageIntro = homePageIntro;
        this.bookNum = i2;
        this.fansNum = i3;
        this.isFans = i4;
        this.words = i5;
    }

    public final int getAuthonId() {
        return this.authonId;
    }

    public final int getBookNum() {
        return this.bookNum;
    }

    public final int getFansNum() {
        return this.fansNum;
    }

    public final String getHomePageIntro() {
        return this.homePageIntro;
    }

    public final String getHomePageName() {
        return this.homePageName;
    }

    public final String getPenName() {
        return this.penName;
    }

    public final String getPhoto() {
        return this.photo;
    }

    public final int getWords() {
        return this.words;
    }

    public final int isFans() {
        return this.isFans;
    }

    public final void setAuthonId(int i) {
        this.authonId = i;
    }

    public final void setBookNum(int i) {
        this.bookNum = i;
    }

    public final void setFans(int i) {
        this.isFans = i;
    }

    public final void setFansNum(int i) {
        this.fansNum = i;
    }

    public final void setHomePageIntro(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homePageIntro = str;
    }

    public final void setHomePageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homePageName = str;
    }

    public final void setPenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.penName = str;
    }

    public final void setPhoto(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setWords(int i) {
        this.words = i;
    }
}
