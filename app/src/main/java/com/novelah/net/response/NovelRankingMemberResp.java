package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/response/NovelRankingMemberResp;", "", "rankingMember", "", "Lcom/novelah/net/response/NovelRankingMemberRespChild;", "<init>", "(Ljava/util/List;)V", "getRankingMember", "()Ljava/util/List;", "setRankingMember", "component1", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NovelRankingMemberResp {
    private List<NovelRankingMemberRespChild> rankingMember;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NovelRankingMemberResp copy$default(NovelRankingMemberResp novelRankingMemberResp, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = novelRankingMemberResp.rankingMember;
        }
        return novelRankingMemberResp.copy(list);
    }

    public final List<NovelRankingMemberRespChild> component1() {
        return this.rankingMember;
    }

    public final NovelRankingMemberResp copy(List<NovelRankingMemberRespChild> rankingMember) {
        Intrinsics.checkNotNullParameter(rankingMember, "rankingMember");
        return new NovelRankingMemberResp(rankingMember);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NovelRankingMemberResp) && Intrinsics.areEqual(this.rankingMember, ((NovelRankingMemberResp) other).rankingMember);
    }

    public int hashCode() {
        return this.rankingMember.hashCode();
    }

    public String toString() {
        return "NovelRankingMemberResp(rankingMember=" + this.rankingMember + ")";
    }

    public NovelRankingMemberResp(List<NovelRankingMemberRespChild> rankingMember) {
        Intrinsics.checkNotNullParameter(rankingMember, "rankingMember");
        this.rankingMember = rankingMember;
    }

    public final List<NovelRankingMemberRespChild> getRankingMember() {
        return this.rankingMember;
    }

    public final void setRankingMember(List<NovelRankingMemberRespChild> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.rankingMember = list;
    }
}
