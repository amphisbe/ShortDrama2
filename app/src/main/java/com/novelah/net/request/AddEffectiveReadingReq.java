package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/AddEffectiveReadingReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "chapterId", "pageNumber", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "getChapterId", "setChapterId", "getPageNumber", "()I", "setPageNumber", "(I)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddEffectiveReadingReq extends BaseRequest {

    @NotNull
    private String chapterId;

    @NotNull
    private String novelId;
    private int pageNumber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddEffectiveReadingReq(@NotNull String novelId, @NotNull String chapterId, int i) {
        super("addEffectiveReading", null, 2, null);
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        this.novelId = novelId;
        this.chapterId = chapterId;
        this.pageNumber = i;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getNovelId() {
        return this.novelId;
    }

    public final int getPageNumber() {
        return this.pageNumber;
    }

    public final void setChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterId = str;
    }

    public final void setNovelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setPageNumber(int i) {
        this.pageNumber = i;
    }
}
