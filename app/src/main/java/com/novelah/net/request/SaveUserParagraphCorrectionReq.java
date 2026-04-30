package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/request/SaveUserParagraphCorrectionReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterId", "paragraphId", "paragraphNo", "changedParagraphContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getChapterId", "setChapterId", "getParagraphId", "setParagraphId", "getParagraphNo", "setParagraphNo", "getChangedParagraphContent", "setChangedParagraphContent", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveUserParagraphCorrectionReq extends BaseRequest {

    @NotNull
    private String changedParagraphContent;

    @NotNull
    private String chapterId;

    @NotNull
    private String novelId;

    @NotNull
    private String paragraphId;

    @NotNull
    private String paragraphNo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveUserParagraphCorrectionReq(@NotNull String novelId, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String paragraphNo, @NotNull String changedParagraphContent) {
        super("saveUserParagraphCorrection", null, 2, null);
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(paragraphNo, "paragraphNo");
        Intrinsics.checkNotNullParameter(changedParagraphContent, "changedParagraphContent");
        this.novelId = novelId;
        this.chapterId = chapterId;
        this.paragraphId = paragraphId;
        this.paragraphNo = paragraphNo;
        this.changedParagraphContent = changedParagraphContent;
    }

    @NotNull
    public final String getChangedParagraphContent() {
        return this.changedParagraphContent;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getParagraphId() {
        return this.paragraphId;
    }

    @NotNull
    public final String getParagraphNo() {
        return this.paragraphNo;
    }

    public final void setChangedParagraphContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.changedParagraphContent = str;
    }

    public final void setChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterId = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setParagraphId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paragraphId = str;
    }

    public final void setParagraphNo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paragraphNo = str;
    }
}
