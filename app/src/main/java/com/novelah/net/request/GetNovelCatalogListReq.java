package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/novelah/net/request/GetNovelCatalogListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "isexamine", "", "(Ljava/lang/String;)V", "getIsexamine", "()Ljava/lang/String;", "setIsexamine", "isShowRankAndHotTag", "setShowRankAndHotTag", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetNovelCatalogListReq extends BaseRequest {

    @NotNull
    private String isShowRankAndHotTag;
    public String isexamine;

    public GetNovelCatalogListReq() {
        super("classifyList", "1.0");
        this.isShowRankAndHotTag = "1";
    }

    @NotNull
    public final String getIsexamine() {
        String str = this.isexamine;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isexamine");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: isShowRankAndHotTag, reason: from getter */
    public final String getIsShowRankAndHotTag() {
        return this.isShowRankAndHotTag;
    }

    public final void setIsexamine(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isexamine = str;
    }

    public final void setShowRankAndHotTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isShowRankAndHotTag = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetNovelCatalogListReq(@NotNull String isexamine) {
        this();
        Intrinsics.checkNotNullParameter(isexamine, "isexamine");
        setIsexamine(isexamine);
    }

    public /* synthetic */ GetNovelCatalogListReq(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "2" : str);
    }
}
