package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006$"}, d2 = {"Lcom/novelah/net/response/UserCard;", "", "taskCardId", "", "novelId", "cardType", "", "itemImage", "cardName", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTaskCardId", "()Ljava/lang/String;", "setTaskCardId", "(Ljava/lang/String;)V", "getNovelId", "setNovelId", "getCardType", "()I", "setCardType", "(I)V", "getItemImage", "setItemImage", "getCardName", "setCardName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserCard {

    @Nullable
    private String cardName;
    private int cardType;

    @Nullable
    private String itemImage;

    @Nullable
    private String novelId;

    @Nullable
    private String taskCardId;

    public UserCard() {
        this(null, null, 0, null, null, 31, null);
    }

    public static /* synthetic */ UserCard copy$default(UserCard userCard, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userCard.taskCardId;
        }
        if ((i2 & 2) != 0) {
            str2 = userCard.novelId;
        }
        if ((i2 & 4) != 0) {
            i = userCard.cardType;
        }
        if ((i2 & 8) != 0) {
            str3 = userCard.itemImage;
        }
        if ((i2 & 16) != 0) {
            str4 = userCard.cardName;
        }
        String str5 = str4;
        int i3 = i;
        return userCard.copy(str, str2, i3, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskCardId() {
        return this.taskCardId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNovelId() {
        return this.novelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemImage() {
        return this.itemImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    public final UserCard copy(@Nullable String taskCardId, @Nullable String novelId, int cardType, @Nullable String itemImage, @Nullable String cardName) {
        return new UserCard(taskCardId, novelId, cardType, itemImage, cardName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCard)) {
            return false;
        }
        UserCard userCard = (UserCard) other;
        return Intrinsics.areEqual(this.taskCardId, userCard.taskCardId) && Intrinsics.areEqual(this.novelId, userCard.novelId) && this.cardType == userCard.cardType && Intrinsics.areEqual(this.itemImage, userCard.itemImage) && Intrinsics.areEqual(this.cardName, userCard.cardName);
    }

    public int hashCode() {
        String str = this.taskCardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.novelId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.cardType) * 31;
        String str3 = this.itemImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserCard(taskCardId=" + this.taskCardId + ", novelId=" + this.novelId + ", cardType=" + this.cardType + ", itemImage=" + this.itemImage + ", cardName=" + this.cardName + ")";
    }

    public UserCard(@Nullable String str, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4) {
        this.taskCardId = str;
        this.novelId = str2;
        this.cardType = i;
        this.itemImage = str3;
        this.cardName = str4;
    }

    @Nullable
    public final String getCardName() {
        return this.cardName;
    }

    public final int getCardType() {
        return this.cardType;
    }

    @Nullable
    public final String getItemImage() {
        return this.itemImage;
    }

    @Nullable
    public final String getNovelId() {
        return this.novelId;
    }

    @Nullable
    public final String getTaskCardId() {
        return this.taskCardId;
    }

    public final void setCardName(@Nullable String str) {
        this.cardName = str;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setItemImage(@Nullable String str) {
        this.itemImage = str;
    }

    public final void setNovelId(@Nullable String str) {
        this.novelId = str;
    }

    public final void setTaskCardId(@Nullable String str) {
        this.taskCardId = str;
    }

    public /* synthetic */ UserCard(String str, String str2, int i, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }
}
