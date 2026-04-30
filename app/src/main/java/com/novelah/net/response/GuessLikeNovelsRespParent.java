package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/response/GuessLikeNovelsRespParent;", "", "guessLikeList", "", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "<init>", "(Ljava/util/List;)V", "getGuessLikeList", "()Ljava/util/List;", "setGuessLikeList", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GuessLikeNovelsRespParent {

    @Nullable
    private List<GuessLikeNovelsResp> guessLikeList;

    public GuessLikeNovelsRespParent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuessLikeNovelsRespParent copy$default(GuessLikeNovelsRespParent guessLikeNovelsRespParent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guessLikeNovelsRespParent.guessLikeList;
        }
        return guessLikeNovelsRespParent.copy(list);
    }

    @Nullable
    public final List<GuessLikeNovelsResp> component1() {
        return this.guessLikeList;
    }

    @NotNull
    public final GuessLikeNovelsRespParent copy(@Nullable List<GuessLikeNovelsResp> guessLikeList) {
        return new GuessLikeNovelsRespParent(guessLikeList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuessLikeNovelsRespParent) && Intrinsics.areEqual(this.guessLikeList, ((GuessLikeNovelsRespParent) other).guessLikeList);
    }

    public int hashCode() {
        List<GuessLikeNovelsResp> list = this.guessLikeList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuessLikeNovelsRespParent(guessLikeList=" + this.guessLikeList + ")";
    }

    public GuessLikeNovelsRespParent(@Nullable List<GuessLikeNovelsResp> list) {
        this.guessLikeList = list;
    }

    @Nullable
    public final List<GuessLikeNovelsResp> getGuessLikeList() {
        return this.guessLikeList;
    }

    public final void setGuessLikeList(@Nullable List<GuessLikeNovelsResp> list) {
        this.guessLikeList = list;
    }

    public /* synthetic */ GuessLikeNovelsRespParent(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }
}
