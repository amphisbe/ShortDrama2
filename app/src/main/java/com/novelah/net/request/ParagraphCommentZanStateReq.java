package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/novelah/net/request/ParagraphCommentZanStateReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterId", "", "paragraphId", "commentId", "zanState", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getNovelId", "()J", "setNovelId", "(J)V", "getChapterId", "()Ljava/lang/String;", "setChapterId", "(Ljava/lang/String;)V", "getParagraphId", "setParagraphId", "getCommentId", "setCommentId", "getZanState", "()Z", "setZanState", "(Z)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParagraphCommentZanStateReq extends BaseRequest {

    @NotNull
    private String chapterId;

    @NotNull
    private String commentId;
    private long novelId;

    @NotNull
    private String paragraphId;
    private boolean zanState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphCommentZanStateReq(long j, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String commentId, boolean z) {
        super("updateNovelParagraphCommentZanState", null, 2, null);
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        this.novelId = j;
        this.chapterId = chapterId;
        this.paragraphId = paragraphId;
        this.commentId = commentId;
        this.zanState = z;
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

    public final boolean getZanState() {
        return this.zanState;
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

    public final void setZanState(boolean z) {
        this.zanState = z;
    }
}
