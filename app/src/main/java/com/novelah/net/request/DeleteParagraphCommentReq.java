package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/request/DeleteParagraphCommentReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterId", "", "paragraphId", "commentId", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNovelId", "()J", "setNovelId", "(J)V", "getChapterId", "()Ljava/lang/String;", "setChapterId", "(Ljava/lang/String;)V", "getParagraphId", "setParagraphId", "getCommentId", "setCommentId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeleteParagraphCommentReq extends BaseRequest {

    @NotNull
    private String chapterId;

    @NotNull
    private String commentId;
    private long novelId;

    @NotNull
    private String paragraphId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteParagraphCommentReq(long j, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String commentId) {
        super("deleteNovelParagraphComment", null, 2, null);
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        this.novelId = j;
        this.chapterId = chapterId;
        this.paragraphId = paragraphId;
        this.commentId = commentId;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getCommentId() {
        return this.commentId;
    }

    public final long getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getParagraphId() {
        return this.paragraphId;
    }

    public final void setChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterId = str;
    }

    public final void setCommentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentId = str;
    }

    public final void setNovelId(long j) {
        this.novelId = j;
    }

    public final void setParagraphId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paragraphId = str;
    }
}
