package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/novelah/net/request/MulRewardConfigReceiveReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "actionId", "", b.b0, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "setActionId", "(Ljava/lang/String;)V", "getPosition", "setPosition", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MulRewardConfigReceiveReq extends BaseRequest {

    @Nullable
    private String actionId;

    @NotNull
    private String position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MulRewardConfigReceiveReq(@Nullable String str, @NotNull String position) {
        super("mulRewardConfigReceive", "1.0");
        Intrinsics.checkNotNullParameter(position, "position");
        this.actionId = str;
        this.position = position;
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    public final String getPosition() {
        return this.position;
    }

    public final void setActionId(@Nullable String str) {
        this.actionId = str;
    }

    public final void setPosition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.position = str;
    }
}
