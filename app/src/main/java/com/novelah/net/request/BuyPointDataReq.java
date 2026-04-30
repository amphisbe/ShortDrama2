package com.novelah.net.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/novelah/net/request/BuyPointDataReq;", "", "participate", "", "<init>", "(Ljava/lang/String;)V", "Method", "getMethod", "()Ljava/lang/String;", "setMethod", "getParticipate", "setParticipate", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuyPointDataReq {

    @NotNull
    public static final String AllData = "frontPage";

    @NotNull
    public static final String LimitData = "other";

    @NotNull
    private String Method;
    public String participate;

    public BuyPointDataReq(@NotNull String participate) {
        Intrinsics.checkNotNullParameter(participate, "participate");
        this.Method = "saveTopUpItems";
        setParticipate(participate);
    }

    @NotNull
    public final String getMethod() {
        return this.Method;
    }

    @NotNull
    public final String getParticipate() {
        String str = this.participate;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("participate");
        return null;
    }

    public final void setMethod(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Method = str;
    }

    public final void setParticipate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.participate = str;
    }
}
