package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/novelah/net/request/LikeNovelsReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "feelCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getFeelCode", "setFeelCode", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LikeNovelsReq extends BaseRequest {

    @NotNull
    private String feelCode;

    @NotNull
    private String novelId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeNovelsReq(@NotNull String novelId, @NotNull String feelCode) {
        super("likeNovels", "1.0");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(feelCode, "feelCode");
        this.novelId = novelId;
        this.feelCode = feelCode;
    }

    @NotNull
    public final String getFeelCode() {
        return this.feelCode;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    public final void setFeelCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.feelCode = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }
}
