package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/response/PangelAdConfigResp;", "", "isPangelAggregate", "", "<init>", "(I)V", "()I", "setPangelAggregate", "component1", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PangelAdConfigResp {
    private int isPangelAggregate;

    public static /* synthetic */ PangelAdConfigResp copy$default(PangelAdConfigResp pangelAdConfigResp, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pangelAdConfigResp.isPangelAggregate;
        }
        return pangelAdConfigResp.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsPangelAggregate() {
        return this.isPangelAggregate;
    }

    @NotNull
    public final PangelAdConfigResp copy(int isPangelAggregate) {
        return new PangelAdConfigResp(isPangelAggregate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PangelAdConfigResp) && this.isPangelAggregate == ((PangelAdConfigResp) other).isPangelAggregate;
    }

    public int hashCode() {
        return this.isPangelAggregate;
    }

    @NotNull
    public String toString() {
        return "PangelAdConfigResp(isPangelAggregate=" + this.isPangelAggregate + ")";
    }

    public final int isPangelAggregate() {
        return this.isPangelAggregate;
    }

    public final void setPangelAggregate(int i) {
        this.isPangelAggregate = i;
    }

    public PangelAdConfigResp(int i) {
        this.isPangelAggregate = i;
    }
}
