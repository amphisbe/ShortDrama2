package com.novelah.net.response;

import com.facebook.appevents.iap.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J;\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/novelah/net/response/BubbleListItem;", "", "bubbleUuid", "", "bubbleType", "adType", "probability", "", "rewardAmount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DI)V", "getBubbleUuid", "()Ljava/lang/String;", "setBubbleUuid", "(Ljava/lang/String;)V", "getBubbleType", "setBubbleType", "getAdType", "setAdType", "getProbability", "()D", "setProbability", "(D)V", "getRewardAmount", "()I", "setRewardAmount", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BubbleListItem {

    @NotNull
    private String adType;

    @NotNull
    private String bubbleType;

    @NotNull
    private String bubbleUuid;
    private double probability;
    private int rewardAmount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String AD = "ad";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/net/response/BubbleListItem$Companion;", "", "<init>", "()V", "AD", "", "getAD", "()Ljava/lang/String;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final String getAD() {
            return BubbleListItem.AD;
        }
    }

    public static /* synthetic */ BubbleListItem copy$default(BubbleListItem bubbleListItem, String str, String str2, String str3, double d, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bubbleListItem.bubbleUuid;
        }
        if ((i2 & 2) != 0) {
            str2 = bubbleListItem.bubbleType;
        }
        if ((i2 & 4) != 0) {
            str3 = bubbleListItem.adType;
        }
        if ((i2 & 8) != 0) {
            d = bubbleListItem.probability;
        }
        if ((i2 & 16) != 0) {
            i = bubbleListItem.rewardAmount;
        }
        int i3 = i;
        String str4 = str3;
        return bubbleListItem.copy(str, str2, str4, d, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBubbleUuid() {
        return this.bubbleUuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBubbleType() {
        return this.bubbleType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdType() {
        return this.adType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getProbability() {
        return this.probability;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    @NotNull
    public final BubbleListItem copy(@NotNull String bubbleUuid, @NotNull String bubbleType, @NotNull String adType, double probability, int rewardAmount) {
        Intrinsics.checkNotNullParameter(bubbleUuid, "bubbleUuid");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(adType, "adType");
        return new BubbleListItem(bubbleUuid, bubbleType, adType, probability, rewardAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleListItem)) {
            return false;
        }
        BubbleListItem bubbleListItem = (BubbleListItem) other;
        return Intrinsics.areEqual(this.bubbleUuid, bubbleListItem.bubbleUuid) && Intrinsics.areEqual(this.bubbleType, bubbleListItem.bubbleType) && Intrinsics.areEqual(this.adType, bubbleListItem.adType) && Double.compare(this.probability, bubbleListItem.probability) == 0 && this.rewardAmount == bubbleListItem.rewardAmount;
    }

    public int hashCode() {
        return (((((((this.bubbleUuid.hashCode() * 31) + this.bubbleType.hashCode()) * 31) + this.adType.hashCode()) * 31) + IL1Iii.IL1Iii(this.probability)) * 31) + this.rewardAmount;
    }

    @NotNull
    public String toString() {
        return "BubbleListItem(bubbleUuid=" + this.bubbleUuid + ", bubbleType=" + this.bubbleType + ", adType=" + this.adType + ", probability=" + this.probability + ", rewardAmount=" + this.rewardAmount + ")";
    }

    public BubbleListItem(@NotNull String bubbleUuid, @NotNull String bubbleType, @NotNull String adType, double d, int i) {
        Intrinsics.checkNotNullParameter(bubbleUuid, "bubbleUuid");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.bubbleUuid = bubbleUuid;
        this.bubbleType = bubbleType;
        this.adType = adType;
        this.probability = d;
        this.rewardAmount = i;
    }

    @NotNull
    public final String getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getBubbleType() {
        return this.bubbleType;
    }

    @NotNull
    public final String getBubbleUuid() {
        return this.bubbleUuid;
    }

    public final double getProbability() {
        return this.probability;
    }

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public final void setAdType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adType = str;
    }

    public final void setBubbleType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bubbleType = str;
    }

    public final void setBubbleUuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bubbleUuid = str;
    }

    public final void setProbability(double d) {
        this.probability = d;
    }

    public final void setRewardAmount(int i) {
        this.rewardAmount = i;
    }
}
