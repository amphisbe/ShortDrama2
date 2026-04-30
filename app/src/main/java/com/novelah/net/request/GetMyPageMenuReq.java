package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001d\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/novelah/net/request/GetMyPageMenuReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "isexamine", "", "menuPosition", "(Ljava/lang/String;Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetMyPageMenuReq extends BaseRequest {

    @NotNull
    private String isexamine;

    @NotNull
    private String menuPosition;

    public GetMyPageMenuReq() {
        super("GetMyPageMenu", "1.0");
        this.isexamine = "2";
        this.menuPosition = "1";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetMyPageMenuReq(@NotNull String isexamine, @NotNull String menuPosition) {
        this();
        Intrinsics.checkNotNullParameter(isexamine, "isexamine");
        Intrinsics.checkNotNullParameter(menuPosition, "menuPosition");
        this.isexamine = isexamine;
        this.menuPosition = menuPosition;
    }

    public /* synthetic */ GetMyPageMenuReq(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "2" : str, (i & 2) != 0 ? "1" : str2);
    }
}
