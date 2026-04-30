package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/novelah/net/request/CollectionMediaHistoryListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "pageIndex", "", "pageSize", "(II)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollectionMediaHistoryListReq extends BaseRequest {
    private int pageIndex;
    private int pageSize;

    public CollectionMediaHistoryListReq() {
        super("queryAuthorHomePageVisit", "1.0");
        this.pageIndex = 1;
        this.pageSize = 10;
    }

    public CollectionMediaHistoryListReq(int i, int i2) {
        this();
        this.pageIndex = i;
        this.pageSize = i2;
    }

    public /* synthetic */ CollectionMediaHistoryListReq(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 10 : i2);
    }
}
