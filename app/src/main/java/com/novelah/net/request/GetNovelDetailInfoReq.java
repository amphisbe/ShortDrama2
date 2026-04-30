package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/novelah/net/request/GetNovelDetailInfoReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "language", "", "novelId", "(Ljava/lang/String;Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetNovelDetailInfoReq extends BaseRequest {
    private String language;
    private String novelId;

    public GetNovelDetailInfoReq() {
        super("getNovelDetailInfo", "1.0");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetNovelDetailInfoReq(@NotNull String language, @NotNull String novelId) {
        this();
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        this.language = language;
        this.novelId = novelId;
    }

    public /* synthetic */ GetNovelDetailInfoReq(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, str2);
    }
}
