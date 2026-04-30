package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/response/SubscribeCouponsResp;", "Ljava/io/Serializable;", "overTime", "", "<init>", "(J)V", "getOverTime", "()J", "setOverTime", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubscribeCouponsResp implements Serializable {
    private long overTime;

    public static /* synthetic */ SubscribeCouponsResp copy$default(SubscribeCouponsResp subscribeCouponsResp, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = subscribeCouponsResp.overTime;
        }
        return subscribeCouponsResp.copy(j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getOverTime() {
        return this.overTime;
    }

    @NotNull
    public final SubscribeCouponsResp copy(long overTime) {
        return new SubscribeCouponsResp(overTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SubscribeCouponsResp) && this.overTime == ((SubscribeCouponsResp) other).overTime;
    }

    public int hashCode() {
        return IL1Iii.IL1Iii(this.overTime);
    }

    @NotNull
    public String toString() {
        return "SubscribeCouponsResp(overTime=" + this.overTime + ")";
    }

    public final long getOverTime() {
        return this.overTime;
    }

    public final void setOverTime(long j) {
        this.overTime = j;
    }

    public SubscribeCouponsResp(long j) {
        this.overTime = j;
    }
}
