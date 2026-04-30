package com.novelah.net.response;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/novelah/net/response/GetFindInitInformationResp;", "", "<init>", "()V", "newestUpdateState", "", "getNewestUpdateState", "()I", "setNewestUpdateState", "(I)V", "hotCommentState", "getHotCommentState", "setHotCommentState", "authorRecommendState", "getAuthorRecommendState", "setAuthorRecommendState", "bannerItem", "", "Lcom/novelah/net/response/Banner;", "getBannerItem", "()Ljava/util/List;", "setBannerItem", "(Ljava/util/List;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetFindInitInformationResp {
    private int authorRecommendState;

    @Nullable
    private List<Banner> bannerItem;
    private int hotCommentState;
    private int newestUpdateState;

    public final int getAuthorRecommendState() {
        return this.authorRecommendState;
    }

    @Nullable
    public final List<Banner> getBannerItem() {
        return this.bannerItem;
    }

    public final int getHotCommentState() {
        return this.hotCommentState;
    }

    public final int getNewestUpdateState() {
        return this.newestUpdateState;
    }

    public final void setAuthorRecommendState(int i) {
        this.authorRecommendState = i;
    }

    public final void setBannerItem(@Nullable List<Banner> list) {
        this.bannerItem = list;
    }

    public final void setHotCommentState(int i) {
        this.hotCommentState = i;
    }

    public final void setNewestUpdateState(int i) {
        this.newestUpdateState = i;
    }
}
