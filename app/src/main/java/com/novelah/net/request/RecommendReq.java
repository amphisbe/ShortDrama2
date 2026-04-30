package com.novelah.net.request;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.example.mvvm.baseNet.BaseRequest;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B9\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n¢\u0006\u0004\b\u0002\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\fR\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/RecommendReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "recommendCode", "", "pageIndex", "pageSize", "novelIdArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNovelIdArray", "()Ljava/util/ArrayList;", "setNovelIdArray", "(Ljava/util/ArrayList;)V", "bannerHistory", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendReq extends BaseRequest {
    private int bannerHistory;

    @Nullable
    private ArrayList<String> novelIdArray;

    @NotNull
    private String pageIndex;

    @NotNull
    private String pageSize;

    @NotNull
    private String recommendCode;

    public RecommendReq() {
        super("getHomePageRecommendList", "1.0");
        this.pageSize = "6";
        this.pageIndex = "1";
        this.recommendCode = TtmlNode.COMBINE_ALL;
        this.bannerHistory = 1;
    }

    @Nullable
    public final ArrayList<String> getNovelIdArray() {
        return this.novelIdArray;
    }

    public final void setNovelIdArray(@Nullable ArrayList<String> arrayList) {
        this.novelIdArray = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendReq(@NotNull String recommendCode, @NotNull String pageIndex, @NotNull String pageSize, @NotNull ArrayList<String> novelIdArray) {
        this();
        Intrinsics.checkNotNullParameter(recommendCode, "recommendCode");
        Intrinsics.checkNotNullParameter(pageIndex, "pageIndex");
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        Intrinsics.checkNotNullParameter(novelIdArray, "novelIdArray");
        this.recommendCode = recommendCode;
        this.pageSize = pageSize;
        this.pageIndex = pageIndex;
        this.novelIdArray = novelIdArray;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendReq(@NotNull String recommendCode, @NotNull String pageIndex, @NotNull String pageSize) {
        this();
        Intrinsics.checkNotNullParameter(recommendCode, "recommendCode");
        Intrinsics.checkNotNullParameter(pageIndex, "pageIndex");
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        this.recommendCode = recommendCode;
        this.pageSize = pageSize;
        this.pageIndex = pageIndex;
    }
}
