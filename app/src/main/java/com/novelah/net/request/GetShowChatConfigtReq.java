package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/novelah/net/request/GetShowChatConfigtReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "showPosition", "", "<init>", "(Ljava/lang/String;)V", "getShowPosition", "()Ljava/lang/String;", "setShowPosition", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetShowChatConfigtReq extends BaseRequest {

    @NotNull
    private String showPosition;

    public GetShowChatConfigtReq() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ GetShowChatConfigtReq(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? QuerySubscriptionReq.RECHARGE_PAGE : str);
    }

    @NotNull
    public final String getShowPosition() {
        return this.showPosition;
    }

    public final void setShowPosition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showPosition = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetShowChatConfigtReq(@NotNull String showPosition) {
        super("getShowChatConfig", "1.0");
        Intrinsics.checkNotNullParameter(showPosition, "showPosition");
        this.showPosition = showPosition;
    }
}
