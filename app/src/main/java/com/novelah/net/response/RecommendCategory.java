package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/novelah/net/response/RecommendCategory;", "", "category", "", "hasIcon", "", "hasSelect", "<init>", "(Ljava/lang/String;ZZ)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getHasIcon", "()Z", "setHasIcon", "(Z)V", "getHasSelect", "setHasSelect", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecommendCategory {

    @NotNull
    private String category;
    private boolean hasIcon;
    private boolean hasSelect;

    public RecommendCategory(@NotNull String category, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.category = category;
        this.hasIcon = z;
        this.hasSelect = z2;
    }

    public static /* synthetic */ RecommendCategory copy$default(RecommendCategory recommendCategory, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendCategory.category;
        }
        if ((i & 2) != 0) {
            z = recommendCategory.hasIcon;
        }
        if ((i & 4) != 0) {
            z2 = recommendCategory.hasSelect;
        }
        return recommendCategory.copy(str, z, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasIcon() {
        return this.hasIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasSelect() {
        return this.hasSelect;
    }

    @NotNull
    public final RecommendCategory copy(@NotNull String category, boolean hasIcon, boolean hasSelect) {
        Intrinsics.checkNotNullParameter(category, "category");
        return new RecommendCategory(category, hasIcon, hasSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendCategory)) {
            return false;
        }
        RecommendCategory recommendCategory = (RecommendCategory) other;
        return Intrinsics.areEqual(this.category, recommendCategory.category) && this.hasIcon == recommendCategory.hasIcon && this.hasSelect == recommendCategory.hasSelect;
    }

    public int hashCode() {
        return (((this.category.hashCode() * 31) + IL1Iii.IL1Iii(this.hasIcon)) * 31) + IL1Iii.IL1Iii(this.hasSelect);
    }

    @NotNull
    public String toString() {
        return "RecommendCategory(category=" + this.category + ", hasIcon=" + this.hasIcon + ", hasSelect=" + this.hasSelect + ")";
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final boolean getHasIcon() {
        return this.hasIcon;
    }

    public final boolean getHasSelect() {
        return this.hasSelect;
    }

    public final void setCategory(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.category = str;
    }

    public final void setHasIcon(boolean z) {
        this.hasIcon = z;
    }

    public final void setHasSelect(boolean z) {
        this.hasSelect = z;
    }

    public /* synthetic */ RecommendCategory(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }
}
