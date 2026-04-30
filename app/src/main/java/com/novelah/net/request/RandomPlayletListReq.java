package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/novelah/net/request/RandomPlayletListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "playletId", "", "isOwnPlay", "", "<init>", "(JZ)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "()Z", "setOwnPlay", "(Z)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RandomPlayletListReq extends BaseRequest {
    private boolean isOwnPlay;
    private long playletId;

    public /* synthetic */ RandomPlayletListReq(long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? true : z);
    }

    public RandomPlayletListReq(long j, boolean z) {
        super("randomPlayletList", "1.0");
        this.playletId = j;
        this.isOwnPlay = z;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: isOwnPlay, reason: from getter */
    public final boolean getIsOwnPlay() {
        return this.isOwnPlay;
    }

    public final void setOwnPlay(boolean z) {
        this.isOwnPlay = z;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }
}
