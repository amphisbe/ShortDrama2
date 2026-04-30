package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003Jm\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0005HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010%\"\u0004\b(\u0010'¨\u00068"}, d2 = {"Lcom/novelah/net/response/AuthorFollow;", "", "collectionId", "", "authonId", "", "authonName", "authonPhoto", "penName", "bookNum", "fansNum", "homePageIntro", "isFans", "", "isSelect", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZZ)V", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "getAuthonId", "()I", "setAuthonId", "(I)V", "getAuthonName", "setAuthonName", "getAuthonPhoto", "setAuthonPhoto", "getPenName", "setPenName", "getBookNum", "setBookNum", "getFansNum", "setFansNum", "getHomePageIntro", "setHomePageIntro", "()Z", "setFans", "(Z)V", "setSelect", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AuthorFollow {
    private int authonId;

    @NotNull
    private String authonName;

    @NotNull
    private String authonPhoto;
    private int bookNum;

    @NotNull
    private String collectionId;
    private int fansNum;

    @NotNull
    private String homePageIntro;
    private boolean isFans;
    private boolean isSelect;

    @NotNull
    private String penName;

    public AuthorFollow(@NotNull String collectionId, int i, @NotNull String authonName, @NotNull String authonPhoto, @NotNull String penName, int i2, int i3, @NotNull String homePageIntro, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(authonName, "authonName");
        Intrinsics.checkNotNullParameter(authonPhoto, "authonPhoto");
        Intrinsics.checkNotNullParameter(penName, "penName");
        Intrinsics.checkNotNullParameter(homePageIntro, "homePageIntro");
        this.collectionId = collectionId;
        this.authonId = i;
        this.authonName = authonName;
        this.authonPhoto = authonPhoto;
        this.penName = penName;
        this.bookNum = i2;
        this.fansNum = i3;
        this.homePageIntro = homePageIntro;
        this.isFans = z;
        this.isSelect = z2;
    }

    public static /* synthetic */ AuthorFollow copy$default(AuthorFollow authorFollow, String str, int i, String str2, String str3, String str4, int i2, int i3, String str5, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = authorFollow.collectionId;
        }
        if ((i4 & 2) != 0) {
            i = authorFollow.authonId;
        }
        if ((i4 & 4) != 0) {
            str2 = authorFollow.authonName;
        }
        if ((i4 & 8) != 0) {
            str3 = authorFollow.authonPhoto;
        }
        if ((i4 & 16) != 0) {
            str4 = authorFollow.penName;
        }
        if ((i4 & 32) != 0) {
            i2 = authorFollow.bookNum;
        }
        if ((i4 & 64) != 0) {
            i3 = authorFollow.fansNum;
        }
        if ((i4 & 128) != 0) {
            str5 = authorFollow.homePageIntro;
        }
        if ((i4 & 256) != 0) {
            z = authorFollow.isFans;
        }
        if ((i4 & 512) != 0) {
            z2 = authorFollow.isSelect;
        }
        boolean z3 = z;
        boolean z4 = z2;
        int i5 = i3;
        String str6 = str5;
        String str7 = str4;
        int i6 = i2;
        return authorFollow.copy(str, i, str2, str3, str7, i6, i5, str6, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAuthonId() {
        return this.authonId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthonName() {
        return this.authonName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAuthonPhoto() {
        return this.authonPhoto;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPenName() {
        return this.penName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBookNum() {
        return this.bookNum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFansNum() {
        return this.fansNum;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHomePageIntro() {
        return this.homePageIntro;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsFans() {
        return this.isFans;
    }

    @NotNull
    public final AuthorFollow copy(@NotNull String collectionId, int authonId, @NotNull String authonName, @NotNull String authonPhoto, @NotNull String penName, int bookNum, int fansNum, @NotNull String homePageIntro, boolean isFans, boolean isSelect) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(authonName, "authonName");
        Intrinsics.checkNotNullParameter(authonPhoto, "authonPhoto");
        Intrinsics.checkNotNullParameter(penName, "penName");
        Intrinsics.checkNotNullParameter(homePageIntro, "homePageIntro");
        return new AuthorFollow(collectionId, authonId, authonName, authonPhoto, penName, bookNum, fansNum, homePageIntro, isFans, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorFollow)) {
            return false;
        }
        AuthorFollow authorFollow = (AuthorFollow) other;
        return Intrinsics.areEqual(this.collectionId, authorFollow.collectionId) && this.authonId == authorFollow.authonId && Intrinsics.areEqual(this.authonName, authorFollow.authonName) && Intrinsics.areEqual(this.authonPhoto, authorFollow.authonPhoto) && Intrinsics.areEqual(this.penName, authorFollow.penName) && this.bookNum == authorFollow.bookNum && this.fansNum == authorFollow.fansNum && Intrinsics.areEqual(this.homePageIntro, authorFollow.homePageIntro) && this.isFans == authorFollow.isFans && this.isSelect == authorFollow.isSelect;
    }

    public int hashCode() {
        return (((((((((((((((((this.collectionId.hashCode() * 31) + this.authonId) * 31) + this.authonName.hashCode()) * 31) + this.authonPhoto.hashCode()) * 31) + this.penName.hashCode()) * 31) + this.bookNum) * 31) + this.fansNum) * 31) + this.homePageIntro.hashCode()) * 31) + IL1Iii.IL1Iii(this.isFans)) * 31) + IL1Iii.IL1Iii(this.isSelect);
    }

    @NotNull
    public String toString() {
        return "AuthorFollow(collectionId=" + this.collectionId + ", authonId=" + this.authonId + ", authonName=" + this.authonName + ", authonPhoto=" + this.authonPhoto + ", penName=" + this.penName + ", bookNum=" + this.bookNum + ", fansNum=" + this.fansNum + ", homePageIntro=" + this.homePageIntro + ", isFans=" + this.isFans + ", isSelect=" + this.isSelect + ")";
    }

    public final int getAuthonId() {
        return this.authonId;
    }

    @NotNull
    public final String getAuthonName() {
        return this.authonName;
    }

    @NotNull
    public final String getAuthonPhoto() {
        return this.authonPhoto;
    }

    public final int getBookNum() {
        return this.bookNum;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    public final int getFansNum() {
        return this.fansNum;
    }

    @NotNull
    public final String getHomePageIntro() {
        return this.homePageIntro;
    }

    @NotNull
    public final String getPenName() {
        return this.penName;
    }

    public final boolean isFans() {
        return this.isFans;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setAuthonId(int i) {
        this.authonId = i;
    }

    public final void setAuthonName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authonName = str;
    }

    public final void setAuthonPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authonPhoto = str;
    }

    public final void setBookNum(int i) {
        this.bookNum = i;
    }

    public final void setCollectionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.collectionId = str;
    }

    public final void setFans(boolean z) {
        this.isFans = z;
    }

    public final void setFansNum(int i) {
        this.fansNum = i;
    }

    public final void setHomePageIntro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homePageIntro = str;
    }

    public final void setPenName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.penName = str;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public /* synthetic */ AuthorFollow(String str, int i, String str2, String str3, String str4, int i2, int i3, String str5, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, str4, i2, i3, str5, (i4 & 256) != 0 ? false : z, (i4 & 512) != 0 ? false : z2);
    }
}
