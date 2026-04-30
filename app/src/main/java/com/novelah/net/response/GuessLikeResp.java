package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/response/GuessLikeResp;", "", "guessLikeList", "", "Lcom/novelah/net/response/NovelBean;", "<init>", "(Ljava/util/List;)V", "getGuessLikeList", "()Ljava/util/List;", "setGuessLikeList", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GuessLikeResp {

    @NotNull
    private List<? extends NovelBean> guessLikeList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuessLikeResp copy$default(GuessLikeResp guessLikeResp, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guessLikeResp.guessLikeList;
        }
        return guessLikeResp.copy(list);
    }

    @NotNull
    public final List<NovelBean> component1() {
        return this.guessLikeList;
    }

    @NotNull
    public final GuessLikeResp copy(@NotNull List<? extends NovelBean> guessLikeList) {
        Intrinsics.checkNotNullParameter(guessLikeList, "guessLikeList");
        return new GuessLikeResp(guessLikeList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuessLikeResp) && Intrinsics.areEqual(this.guessLikeList, ((GuessLikeResp) other).guessLikeList);
    }

    public int hashCode() {
        return this.guessLikeList.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuessLikeResp(guessLikeList=" + this.guessLikeList + ")";
    }

    public GuessLikeResp(@NotNull List<? extends NovelBean> guessLikeList) {
        Intrinsics.checkNotNullParameter(guessLikeList, "guessLikeList");
        this.guessLikeList = guessLikeList;
    }

    @NotNull
    public final List<NovelBean> getGuessLikeList() {
        return this.guessLikeList;
    }

    public final void setGuessLikeList(@NotNull List<? extends NovelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guessLikeList = list;
    }
}
