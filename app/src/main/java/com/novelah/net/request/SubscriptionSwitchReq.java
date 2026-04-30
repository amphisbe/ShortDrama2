package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/SubscriptionSwitchReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "openStatus", "", "<init>", "(Ljava/lang/String;I)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getOpenStatus", "()I", "setOpenStatus", "(I)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionSwitchReq extends BaseRequest {

    @NotNull
    private String novelId;
    private int openStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscriptionSwitchReq(@NotNull String novelId, int i) {
        super("subscriptionSwitch", "1.0");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        this.novelId = novelId;
        this.openStatus = i;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    public final int getOpenStatus() {
        return this.openStatus;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setOpenStatus(int i) {
        this.openStatus = i;
    }
}
