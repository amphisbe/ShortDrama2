package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/novelah/net/request/UpdateNoticeIsReadReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "articleid", "", "<init>", "(Ljava/lang/String;)V", "getArticleid", "()Ljava/lang/String;", "setArticleid", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateNoticeIsReadReq extends BaseRequest {

    @NotNull
    private String articleid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateNoticeIsReadReq(@NotNull String articleid) {
        super("ArticleNoticleIsRead", "1.0");
        Intrinsics.checkNotNullParameter(articleid, "articleid");
        this.articleid = articleid;
    }

    @NotNull
    public final String getArticleid() {
        return this.articleid;
    }

    public final void setArticleid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.articleid = str;
    }
}
