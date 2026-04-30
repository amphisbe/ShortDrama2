package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/RemovePlayletFavoritesReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "playletId", "", "playletIdList", "", "<init>", "(JLjava/util/List;)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletIdList", "()Ljava/util/List;", "setPlayletIdList", "(Ljava/util/List;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemovePlayletFavoritesReq extends BaseRequest {
    private long playletId;

    @Nullable
    private List<Long> playletIdList;

    public /* synthetic */ RemovePlayletFavoritesReq(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : list);
    }

    public RemovePlayletFavoritesReq(long j, @Nullable List<Long> list) {
        super("removePlayletFavorites", null, 2, null);
        this.playletId = j;
        this.playletIdList = list;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @Nullable
    public final List<Long> getPlayletIdList() {
        return this.playletIdList;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setPlayletIdList(@Nullable List<Long> list) {
        this.playletIdList = list;
    }
}
