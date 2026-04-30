package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/MessageListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "pagesize", "", "pagestart", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPagesize", "()Ljava/lang/String;", "setPagesize", "(Ljava/lang/String;)V", "getPagestart", "setPagestart", "getType", "setType", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageListReq extends BaseRequest {

    @NotNull
    private String pagesize;

    @NotNull
    private String pagestart;

    @NotNull
    private String type;

    public MessageListReq() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ MessageListReq(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "10" : str, (i & 2) != 0 ? "0" : str2, (i & 4) != 0 ? "0" : str3);
    }

    @NotNull
    public final String getPagesize() {
        return this.pagesize;
    }

    @NotNull
    public final String getPagestart() {
        return this.pagestart;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setPagesize(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pagesize = str;
    }

    public final void setPagestart(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pagestart = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageListReq(@NotNull String pagesize, @NotNull String pagestart, @NotNull String type) {
        super("MessageList", "1.0");
        Intrinsics.checkNotNullParameter(pagesize, "pagesize");
        Intrinsics.checkNotNullParameter(pagestart, "pagestart");
        Intrinsics.checkNotNullParameter(type, "type");
        this.pagesize = pagesize;
        this.pagestart = pagestart;
        this.type = type;
    }
}
