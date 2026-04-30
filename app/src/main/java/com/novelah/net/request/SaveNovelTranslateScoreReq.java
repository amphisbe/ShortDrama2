package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/request/SaveNovelTranslateScoreReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterId", "translateScore", "", "translateScoreId", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getChapterId", "setChapterId", "getTranslateScore", "()I", "setTranslateScore", "(I)V", "getTranslateScoreId", "setTranslateScoreId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveNovelTranslateScoreReq extends BaseRequest {

    @NotNull
    private String chapterId;

    @NotNull
    private String novelId;
    private int translateScore;
    private int translateScoreId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveNovelTranslateScoreReq(@NotNull String novelId, @NotNull String chapterId, int i, int i2) {
        super("saveNovelTranslateScore", null, 2, null);
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        this.novelId = novelId;
        this.chapterId = chapterId;
        this.translateScore = i;
        this.translateScoreId = i2;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    public final int getTranslateScore() {
        return this.translateScore;
    }

    public final int getTranslateScoreId() {
        return this.translateScoreId;
    }

    public final void setChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterId = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setTranslateScore(int i) {
        this.translateScore = i;
    }

    public final void setTranslateScoreId(int i) {
        this.translateScoreId = i;
    }
}
