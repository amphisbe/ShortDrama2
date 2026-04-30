package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/novelah/net/request/SaveChapterQuestionAnswerReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterId", "questionId", "", "answerId", "rightAnswer", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getChapterId", "setChapterId", "getQuestionId", "()I", "setQuestionId", "(I)V", "getAnswerId", "setAnswerId", "getRightAnswer", "setRightAnswer", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveChapterQuestionAnswerReq extends BaseRequest {
    private int answerId;

    @NotNull
    private String chapterId;

    @NotNull
    private String novelId;
    private int questionId;
    private int rightAnswer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveChapterQuestionAnswerReq(@NotNull String novelId, @NotNull String chapterId, int i, int i2, int i3) {
        super("saveChapterQuestionAnswer", null, 2, null);
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        this.novelId = novelId;
        this.chapterId = chapterId;
        this.questionId = i;
        this.answerId = i2;
        this.rightAnswer = i3;
    }

    public final int getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    public final int getQuestionId() {
        return this.questionId;
    }

    public final int getRightAnswer() {
        return this.rightAnswer;
    }

    public final void setAnswerId(int i) {
        this.answerId = i;
    }

    public final void setChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterId = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setQuestionId(int i) {
        this.questionId = i;
    }

    public final void setRightAnswer(int i) {
        this.rightAnswer = i;
    }
}
