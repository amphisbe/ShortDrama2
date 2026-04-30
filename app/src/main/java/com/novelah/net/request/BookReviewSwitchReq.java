package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/BookReviewSwitchReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "novelId", "", "userSwitch", "", "<init>", "(JI)V", "getNovelId", "()J", "setNovelId", "(J)V", "getUserSwitch", "()I", "setUserSwitch", "(I)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookReviewSwitchReq extends BaseRequest {
    private long novelId;
    private int userSwitch;

    public BookReviewSwitchReq(long j, int i) {
        super("bookReviewSwitch", "1.0");
        this.novelId = j;
        this.userSwitch = i;
    }

    public final long getNovelId() {
        return this.novelId;
    }

    public final int getUserSwitch() {
        return this.userSwitch;
    }

    public final void setNovelId(long j) {
        this.novelId = j;
    }

    public final void setUserSwitch(int i) {
        this.userSwitch = i;
    }
}
