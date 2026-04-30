package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/novelah/net/request/SaveLoginExceptionReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "exceptionMsg", "", "(Ljava/lang/String;)V", "getExceptionMsg", "()Ljava/lang/String;", "setExceptionMsg", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveLoginExceptionReq extends BaseRequest {
    public String exceptionMsg;

    public SaveLoginExceptionReq() {
        super("saveLoginException", "2.0");
    }

    @NotNull
    public final String getExceptionMsg() {
        String str = this.exceptionMsg;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("exceptionMsg");
        return null;
    }

    public final void setExceptionMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exceptionMsg = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SaveLoginExceptionReq(@NotNull String exceptionMsg) {
        this();
        Intrinsics.checkNotNullParameter(exceptionMsg, "exceptionMsg");
        setExceptionMsg(exceptionMsg);
    }
}
