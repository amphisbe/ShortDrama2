package com.novelah.net.response;

import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R\u001a\u0010#\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001c\u0010&\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R\u001a\u0010)\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010,\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001f¨\u0006/"}, d2 = {"Lcom/novelah/net/response/Content;", "", "<init>", "()V", "novelId", "", "getNovelId", "()Ljava/lang/Long;", "setNovelId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "novelName", "", "getNovelName", "()Ljava/lang/String;", "setNovelName", "(Ljava/lang/String;)V", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "getPhoto", "setPhoto", "summary", "getSummary", "setSummary", "novelChapterId", "getNovelChapterId", "setNovelChapterId", "chapterNo", "", "getChapterNo", "()I", "setChapterNo", "(I)V", "chapterTitle", "getChapterTitle", "setChapterTitle", "commentNum", "getCommentNum", "setCommentNum", "scoreAvg", "getScoreAvg", "setScoreAvg", "type", "getType", "setType", "contractOnlyOne", "getContractOnlyOne", "setContractOnlyOne", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Content {
    private int chapterNo;
    private String chapterTitle;
    private int commentNum;
    private int contractOnlyOne;
    private String novelChapterId;
    private Long novelId;
    private String novelName = "";
    private String photo = "";
    private String scoreAvg;
    private String summary;
    private int type;

    public final int getChapterNo() {
        return this.chapterNo;
    }

    public final String getChapterTitle() {
        return this.chapterTitle;
    }

    public final int getCommentNum() {
        return this.commentNum;
    }

    public final int getContractOnlyOne() {
        return this.contractOnlyOne;
    }

    public final String getNovelChapterId() {
        return this.novelChapterId;
    }

    public final Long getNovelId() {
        return this.novelId;
    }

    public final String getNovelName() {
        return this.novelName;
    }

    public final String getPhoto() {
        return this.photo;
    }

    public final String getScoreAvg() {
        return this.scoreAvg;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final int getType() {
        return this.type;
    }

    public final void setChapterNo(int i) {
        this.chapterNo = i;
    }

    public final void setChapterTitle(String str) {
        this.chapterTitle = str;
    }

    public final void setCommentNum(int i) {
        this.commentNum = i;
    }

    public final void setContractOnlyOne(int i) {
        this.contractOnlyOne = i;
    }

    public final void setNovelChapterId(String str) {
        this.novelChapterId = str;
    }

    public final void setNovelId(Long l) {
        this.novelId = l;
    }

    public final void setNovelName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelName = str;
    }

    public final void setPhoto(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setScoreAvg(String str) {
        this.scoreAvg = str;
    }

    public final void setSummary(String str) {
        this.summary = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
