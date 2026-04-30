package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/novelah/net/request/GetUserIsRewardWaitReceiveReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", b.b0, "", "<init>", "(Ljava/lang/String;)V", "getPosition", "()Ljava/lang/String;", "setPosition", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetUserIsRewardWaitReceiveReq extends BaseRequest {

    @NotNull
    public static final String HOMEPAGE = "homePage";

    @NotNull
    public static final String ME = "me";

    @NotNull
    private String position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserIsRewardWaitReceiveReq(@NotNull String position) {
        super("getUserIsRewardWaitReceive", "2.0");
        Intrinsics.checkNotNullParameter(position, "position");
        this.position = position;
    }

    @NotNull
    public final String getPosition() {
        return this.position;
    }

    public final void setPosition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.position = str;
    }
}
