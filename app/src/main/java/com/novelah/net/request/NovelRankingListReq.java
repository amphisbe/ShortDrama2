package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/net/request/NovelRankingListReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "rankingType", "", "(Ljava/lang/String;)V", "limit", "", "(Ljava/lang/String;I)V", "getRankingType", "()Ljava/lang/String;", "setRankingType", "getLimit", "()I", "setLimit", "(I)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelRankingListReq extends BaseRequest {
    private int limit;
    public String rankingType;

    public NovelRankingListReq() {
        super("novelRankingList", "1.0");
    }

    public final int getLimit() {
        return this.limit;
    }

    @NotNull
    public final String getRankingType() {
        String str = this.rankingType;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rankingType");
        return null;
    }

    public final void setLimit(int i) {
        this.limit = i;
    }

    public final void setRankingType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rankingType = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NovelRankingListReq(@NotNull String rankingType) {
        this();
        Intrinsics.checkNotNullParameter(rankingType, "rankingType");
        setRankingType(rankingType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NovelRankingListReq(@NotNull String rankingType, int i) {
        this();
        Intrinsics.checkNotNullParameter(rankingType, "rankingType");
        setRankingType(rankingType);
        this.limit = i;
    }
}
