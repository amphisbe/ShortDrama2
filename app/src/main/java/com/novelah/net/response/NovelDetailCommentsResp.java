package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/novelah/net/response/NovelDetailCommentsResp;", "", "commendList", "", "Lcom/novelah/net/response/ArticleCommentResponse;", "commentCount", "", "<init>", "(Ljava/util/List;I)V", "getCommendList", "()Ljava/util/List;", "setCommendList", "(Ljava/util/List;)V", "getCommentCount", "()I", "setCommentCount", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NovelDetailCommentsResp {

    @NotNull
    private List<? extends ArticleCommentResponse> commendList;
    private int commentCount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NovelDetailCommentsResp copy$default(NovelDetailCommentsResp novelDetailCommentsResp, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = novelDetailCommentsResp.commendList;
        }
        if ((i2 & 2) != 0) {
            i = novelDetailCommentsResp.commentCount;
        }
        return novelDetailCommentsResp.copy(list, i);
    }

    @NotNull
    public final List<ArticleCommentResponse> component1() {
        return this.commendList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCommentCount() {
        return this.commentCount;
    }

    @NotNull
    public final NovelDetailCommentsResp copy(@NotNull List<? extends ArticleCommentResponse> commendList, int commentCount) {
        Intrinsics.checkNotNullParameter(commendList, "commendList");
        return new NovelDetailCommentsResp(commendList, commentCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NovelDetailCommentsResp)) {
            return false;
        }
        NovelDetailCommentsResp novelDetailCommentsResp = (NovelDetailCommentsResp) other;
        return Intrinsics.areEqual(this.commendList, novelDetailCommentsResp.commendList) && this.commentCount == novelDetailCommentsResp.commentCount;
    }

    public int hashCode() {
        return (this.commendList.hashCode() * 31) + this.commentCount;
    }

    @NotNull
    public String toString() {
        return "NovelDetailCommentsResp(commendList=" + this.commendList + ", commentCount=" + this.commentCount + ")";
    }

    public NovelDetailCommentsResp(@NotNull List<? extends ArticleCommentResponse> commendList, int i) {
        Intrinsics.checkNotNullParameter(commendList, "commendList");
        this.commendList = commendList;
        this.commentCount = i;
    }

    @NotNull
    public final List<ArticleCommentResponse> getCommendList() {
        return this.commendList;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final void setCommendList(@NotNull List<? extends ArticleCommentResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.commendList = list;
    }

    public final void setCommentCount(int i) {
        this.commentCount = i;
    }
}
