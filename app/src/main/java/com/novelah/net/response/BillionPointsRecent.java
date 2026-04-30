package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/novelah/net/response/BillionPointsRecent;", "", "periodsRewardPoints", "", "periodsRewardPointsFormat", "", "<init>", "(ILjava/lang/String;)V", "getPeriodsRewardPoints", "()I", "setPeriodsRewardPoints", "(I)V", "getPeriodsRewardPointsFormat", "()Ljava/lang/String;", "setPeriodsRewardPointsFormat", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BillionPointsRecent {
    private int periodsRewardPoints;

    @NotNull
    private String periodsRewardPointsFormat;

    public static /* synthetic */ BillionPointsRecent copy$default(BillionPointsRecent billionPointsRecent, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = billionPointsRecent.periodsRewardPoints;
        }
        if ((i2 & 2) != 0) {
            str = billionPointsRecent.periodsRewardPointsFormat;
        }
        return billionPointsRecent.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPeriodsRewardPoints() {
        return this.periodsRewardPoints;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    @NotNull
    public final BillionPointsRecent copy(int periodsRewardPoints, @NotNull String periodsRewardPointsFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        return new BillionPointsRecent(periodsRewardPoints, periodsRewardPointsFormat);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillionPointsRecent)) {
            return false;
        }
        BillionPointsRecent billionPointsRecent = (BillionPointsRecent) other;
        return this.periodsRewardPoints == billionPointsRecent.periodsRewardPoints && Intrinsics.areEqual(this.periodsRewardPointsFormat, billionPointsRecent.periodsRewardPointsFormat);
    }

    public int hashCode() {
        return (this.periodsRewardPoints * 31) + this.periodsRewardPointsFormat.hashCode();
    }

    @NotNull
    public String toString() {
        return "BillionPointsRecent(periodsRewardPoints=" + this.periodsRewardPoints + ", periodsRewardPointsFormat=" + this.periodsRewardPointsFormat + ")";
    }

    public BillionPointsRecent(int i, @NotNull String periodsRewardPointsFormat) {
        Intrinsics.checkNotNullParameter(periodsRewardPointsFormat, "periodsRewardPointsFormat");
        this.periodsRewardPoints = i;
        this.periodsRewardPointsFormat = periodsRewardPointsFormat;
    }

    public final int getPeriodsRewardPoints() {
        return this.periodsRewardPoints;
    }

    @NotNull
    public final String getPeriodsRewardPointsFormat() {
        return this.periodsRewardPointsFormat;
    }

    public final void setPeriodsRewardPoints(int i) {
        this.periodsRewardPoints = i;
    }

    public final void setPeriodsRewardPointsFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.periodsRewardPointsFormat = str;
    }
}
