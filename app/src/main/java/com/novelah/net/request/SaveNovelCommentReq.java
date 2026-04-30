package com.novelah.net.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/SaveNovelCommentReq;", "", "novelId", "", "message", "novelScore", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getNovelScore", "setNovelScore", "Method", "getMethod", "setMethod", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveNovelCommentReq {

    @NotNull
    private String Method;

    @Nullable
    private String message;

    @Nullable
    private String novelId;

    @Nullable
    private String novelScore;

    public SaveNovelCommentReq(@NotNull String novelId, @NotNull String message, @NotNull String novelScore) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(novelScore, "novelScore");
        this.Method = "saveNovelCommend";
        this.novelId = novelId;
        this.message = message;
        this.novelScore = novelScore;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getMethod() {
        return this.Method;
    }

    @Nullable
    public final String getNovelId() {
        return this.novelId;
    }

    @Nullable
    public final String getNovelScore() {
        return this.novelScore;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }

    public final void setMethod(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Method = str;
    }

    public final void setNovelId(@Nullable String str) {
        this.novelId = str;
    }

    public final void setNovelScore(@Nullable String str) {
        this.novelScore = str;
    }
}
