package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/novelah/net/request/ReportAllReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "methodReq", "", "shieldType", "authorId", "novelId", "commentId", "releaseUserId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getShieldType", "()Ljava/lang/String;", "getAuthorId", "getNovelId", "getCommentId", "getReleaseUserId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportAllReq extends BaseRequest {

    @NotNull
    private final String authorId;

    @NotNull
    private final String commentId;

    @NotNull
    private final String novelId;

    @NotNull
    private final String releaseUserId;

    @NotNull
    private final String shieldType;

    public ReportAllReq() {
        this(null, null, null, null, null, null, 63, null);
    }

    public /* synthetic */ ReportAllReq(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }

    @NotNull
    public final String getAuthorId() {
        return this.authorId;
    }

    @NotNull
    public final String getCommentId() {
        return this.commentId;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getReleaseUserId() {
        return this.releaseUserId;
    }

    @NotNull
    public final String getShieldType() {
        return this.shieldType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportAllReq(@NotNull String methodReq, @NotNull String shieldType, @NotNull String authorId, @NotNull String novelId, @NotNull String commentId, @NotNull String releaseUserId) {
        super(methodReq, "1.0");
        Intrinsics.checkNotNullParameter(methodReq, "methodReq");
        Intrinsics.checkNotNullParameter(shieldType, "shieldType");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(releaseUserId, "releaseUserId");
        this.shieldType = shieldType;
        this.authorId = authorId;
        this.novelId = novelId;
        this.commentId = commentId;
        this.releaseUserId = releaseUserId;
    }
}
