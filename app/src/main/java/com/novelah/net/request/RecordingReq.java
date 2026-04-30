package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/RecordingReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "offerwallType", "", "identifierId", "timeout", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getOfferwallType", "()Ljava/lang/String;", "setOfferwallType", "(Ljava/lang/String;)V", "getIdentifierId", "setIdentifierId", "getTimeout", "()Z", "setTimeout", "(Z)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordingReq extends BaseRequest {

    @NotNull
    private String identifierId;

    @NotNull
    private String offerwallType;
    private boolean timeout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordingReq(@NotNull String offerwallType, @NotNull String identifierId, boolean z) {
        super("recording", "1.0");
        Intrinsics.checkNotNullParameter(offerwallType, "offerwallType");
        Intrinsics.checkNotNullParameter(identifierId, "identifierId");
        this.offerwallType = offerwallType;
        this.identifierId = identifierId;
        this.timeout = z;
    }

    @NotNull
    public final String getIdentifierId() {
        return this.identifierId;
    }

    @NotNull
    public final String getOfferwallType() {
        return this.offerwallType;
    }

    public final boolean getTimeout() {
        return this.timeout;
    }

    public final void setIdentifierId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.identifierId = str;
    }

    public final void setOfferwallType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerwallType = str;
    }

    public final void setTimeout(boolean z) {
        this.timeout = z;
    }
}
