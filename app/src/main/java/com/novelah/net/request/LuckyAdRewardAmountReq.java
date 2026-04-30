package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/LuckyAdRewardAmountReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "getGold", "", "usedDouble", "", "prizeId", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getGetGold", "()Ljava/lang/String;", "setGetGold", "(Ljava/lang/String;)V", "getUsedDouble", "()I", "setUsedDouble", "(I)V", "getPrizeId", "setPrizeId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LuckyAdRewardAmountReq extends BaseRequest {

    @NotNull
    private String getGold;

    @NotNull
    private String prizeId;
    private int usedDouble;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuckyAdRewardAmountReq(@NotNull String getGold, int i, @NotNull String prizeId) {
        super("luckyAdRewardAmount", "1.0");
        Intrinsics.checkNotNullParameter(getGold, "getGold");
        Intrinsics.checkNotNullParameter(prizeId, "prizeId");
        this.getGold = getGold;
        this.usedDouble = i;
        this.prizeId = prizeId;
    }

    @NotNull
    public final String getGetGold() {
        return this.getGold;
    }

    @NotNull
    public final String getPrizeId() {
        return this.prizeId;
    }

    public final int getUsedDouble() {
        return this.usedDouble;
    }

    public final void setGetGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getGold = str;
    }

    public final void setPrizeId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prizeId = str;
    }

    public final void setUsedDouble(int i) {
        this.usedDouble = i;
    }
}
