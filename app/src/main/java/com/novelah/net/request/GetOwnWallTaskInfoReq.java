package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/novelah/net/request/GetOwnWallTaskInfoReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "pageStart", "", "pageSize", "status", "pageIndicator", "", "<init>", "(IIILjava/lang/String;)V", "getPageStart", "()I", "setPageStart", "(I)V", "getPageSize", "setPageSize", "getStatus", "setStatus", "getPageIndicator", "()Ljava/lang/String;", "setPageIndicator", "(Ljava/lang/String;)V", "gaid", "getGaid", "setGaid", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetOwnWallTaskInfoReq extends BaseRequest {

    @NotNull
    private String gaid;

    @NotNull
    private String pageIndicator;
    private int pageSize;
    private int pageStart;
    private int status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetOwnWallTaskInfoReq(int i, int i2, int i3, @NotNull String pageIndicator) {
        super("getOwnWallTaskInfo", "1.0");
        Intrinsics.checkNotNullParameter(pageIndicator, "pageIndicator");
        this.pageStart = i;
        this.pageSize = i2;
        this.status = i3;
        this.pageIndicator = pageIndicator;
        this.gaid = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "");
    }

    @NotNull
    public final String getGaid() {
        return this.gaid;
    }

    @NotNull
    public final String getPageIndicator() {
        return this.pageIndicator;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getPageStart() {
        return this.pageStart;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setGaid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gaid = str;
    }

    public final void setPageIndicator(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageIndicator = str;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void setPageStart(int i) {
        this.pageStart = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
