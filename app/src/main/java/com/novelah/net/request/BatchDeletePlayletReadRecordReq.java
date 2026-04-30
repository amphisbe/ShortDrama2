package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/novelah/net/request/BatchDeletePlayletReadRecordReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "playletIdList", "", "", "<init>", "(Ljava/util/List;)V", "getPlayletIdList", "()Ljava/util/List;", "setPlayletIdList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BatchDeletePlayletReadRecordReq extends BaseRequest {

    @NotNull
    private List<Long> playletIdList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchDeletePlayletReadRecordReq(@NotNull List<Long> playletIdList) {
        super("batchDeletePlayletReadRecord", null, 2, null);
        Intrinsics.checkNotNullParameter(playletIdList, "playletIdList");
        this.playletIdList = playletIdList;
    }

    @NotNull
    public final List<Long> getPlayletIdList() {
        return this.playletIdList;
    }

    public final void setPlayletIdList(@NotNull List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.playletIdList = list;
    }
}
