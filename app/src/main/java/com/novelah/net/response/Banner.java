package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003JE\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\nHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/novelah/net/response/Banner;", "", "imageUrl", "", "jumpurl", "extra", "type", "novelId", "", "bannerId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getJumpurl", "setJumpurl", "getExtra", "setExtra", "getType", "setType", "getNovelId", "()J", "setNovelId", "(J)V", "getBannerId", "()I", "setBannerId", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Banner {
    private int bannerId;

    @NotNull
    private String extra;

    @NotNull
    private String imageUrl;

    @NotNull
    private String jumpurl;
    private long novelId;

    @NotNull
    private String type;

    public static /* synthetic */ Banner copy$default(Banner banner, String str, String str2, String str3, String str4, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = banner.imageUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = banner.jumpurl;
        }
        if ((i2 & 4) != 0) {
            str3 = banner.extra;
        }
        if ((i2 & 8) != 0) {
            str4 = banner.type;
        }
        if ((i2 & 16) != 0) {
            j = banner.novelId;
        }
        if ((i2 & 32) != 0) {
            i = banner.bannerId;
        }
        int i3 = i;
        long j2 = j;
        return banner.copy(str, str2, str3, str4, j2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJumpurl() {
        return this.jumpurl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getNovelId() {
        return this.novelId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBannerId() {
        return this.bannerId;
    }

    @NotNull
    public final Banner copy(@NotNull String imageUrl, @NotNull String jumpurl, @NotNull String extra, @NotNull String type, long novelId, int bannerId) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(jumpurl, "jumpurl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Banner(imageUrl, jumpurl, extra, type, novelId, bannerId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) other;
        return Intrinsics.areEqual(this.imageUrl, banner.imageUrl) && Intrinsics.areEqual(this.jumpurl, banner.jumpurl) && Intrinsics.areEqual(this.extra, banner.extra) && Intrinsics.areEqual(this.type, banner.type) && this.novelId == banner.novelId && this.bannerId == banner.bannerId;
    }

    public int hashCode() {
        return (((((((((this.imageUrl.hashCode() * 31) + this.jumpurl.hashCode()) * 31) + this.extra.hashCode()) * 31) + this.type.hashCode()) * 31) + IL1Iii.IL1Iii(this.novelId)) * 31) + this.bannerId;
    }

    @NotNull
    public String toString() {
        return "Banner(imageUrl=" + this.imageUrl + ", jumpurl=" + this.jumpurl + ", extra=" + this.extra + ", type=" + this.type + ", novelId=" + this.novelId + ", bannerId=" + this.bannerId + ")";
    }

    public Banner(@NotNull String imageUrl, @NotNull String jumpurl, @NotNull String extra, @NotNull String type, long j, int i) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(jumpurl, "jumpurl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(type, "type");
        this.imageUrl = imageUrl;
        this.jumpurl = jumpurl;
        this.extra = extra;
        this.type = type;
        this.novelId = j;
        this.bannerId = i;
    }

    public final int getBannerId() {
        return this.bannerId;
    }

    @NotNull
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getJumpurl() {
        return this.jumpurl;
    }

    public final long getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setBannerId(int i) {
        this.bannerId = i;
    }

    public final void setExtra(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setJumpurl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpurl = str;
    }

    public final void setNovelId(long j) {
        this.novelId = j;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
