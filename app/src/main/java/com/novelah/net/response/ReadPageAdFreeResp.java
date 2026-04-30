package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/novelah/net/response/ReadPageAdFreeResp;", "", "freeMinutes", "", "<init>", "(I)V", "getFreeMinutes", "()I", "setFreeMinutes", "component1", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReadPageAdFreeResp {
    private int freeMinutes;

    public static /* synthetic */ ReadPageAdFreeResp copy$default(ReadPageAdFreeResp readPageAdFreeResp, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = readPageAdFreeResp.freeMinutes;
        }
        return readPageAdFreeResp.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFreeMinutes() {
        return this.freeMinutes;
    }

    @NotNull
    public final ReadPageAdFreeResp copy(int freeMinutes) {
        return new ReadPageAdFreeResp(freeMinutes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReadPageAdFreeResp) && this.freeMinutes == ((ReadPageAdFreeResp) other).freeMinutes;
    }

    public int hashCode() {
        return this.freeMinutes;
    }

    @NotNull
    public String toString() {
        return "ReadPageAdFreeResp(freeMinutes=" + this.freeMinutes + ")";
    }

    public final int getFreeMinutes() {
        return this.freeMinutes;
    }

    public final void setFreeMinutes(int i) {
        this.freeMinutes = i;
    }

    public ReadPageAdFreeResp(int i) {
        this.freeMinutes = i;
    }
}
