package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J7\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\t\u0010&\u001a\u00020\nHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Lcom/novelah/net/response/QueryTaskCardListResp;", "", "list", "", "Lcom/novelah/net/response/WordCard;", "queryTime", "", "cardType", "", "cardName", "", "<init>", "(Ljava/util/List;JILjava/lang/String;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getQueryTime", "()J", "setQueryTime", "(J)V", "getCardType", "()I", "setCardType", "(I)V", "getCardName", "()Ljava/lang/String;", "setCardName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueryTaskCardListResp {

    @NotNull
    private String cardName;
    private int cardType;

    @NotNull
    private List<? extends WordCard> list;
    private long queryTime;

    public QueryTaskCardListResp(@NotNull List<? extends WordCard> list, long j, int i, @NotNull String cardName) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        this.list = list;
        this.queryTime = j;
        this.cardType = i;
        this.cardName = cardName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryTaskCardListResp copy$default(QueryTaskCardListResp queryTaskCardListResp, List list, long j, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = queryTaskCardListResp.list;
        }
        if ((i2 & 2) != 0) {
            j = queryTaskCardListResp.queryTime;
        }
        if ((i2 & 4) != 0) {
            i = queryTaskCardListResp.cardType;
        }
        if ((i2 & 8) != 0) {
            str = queryTaskCardListResp.cardName;
        }
        return queryTaskCardListResp.copy(list, j, i, str);
    }

    @NotNull
    public final List<WordCard> component1() {
        return this.list;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getQueryTime() {
        return this.queryTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCardType() {
        return this.cardType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    public final QueryTaskCardListResp copy(@NotNull List<? extends WordCard> list, long queryTime, int cardType, @NotNull String cardName) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        return new QueryTaskCardListResp(list, queryTime, cardType, cardName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryTaskCardListResp)) {
            return false;
        }
        QueryTaskCardListResp queryTaskCardListResp = (QueryTaskCardListResp) other;
        return Intrinsics.areEqual(this.list, queryTaskCardListResp.list) && this.queryTime == queryTaskCardListResp.queryTime && this.cardType == queryTaskCardListResp.cardType && Intrinsics.areEqual(this.cardName, queryTaskCardListResp.cardName);
    }

    public int hashCode() {
        return (((((this.list.hashCode() * 31) + IL1Iii.IL1Iii(this.queryTime)) * 31) + this.cardType) * 31) + this.cardName.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueryTaskCardListResp(list=" + this.list + ", queryTime=" + this.queryTime + ", cardType=" + this.cardType + ", cardName=" + this.cardName + ")";
    }

    @NotNull
    public final String getCardName() {
        return this.cardName;
    }

    public final int getCardType() {
        return this.cardType;
    }

    @NotNull
    public final List<WordCard> getList() {
        return this.list;
    }

    public final long getQueryTime() {
        return this.queryTime;
    }

    public final void setCardName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardName = str;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setList(@NotNull List<? extends WordCard> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setQueryTime(long j) {
        this.queryTime = j;
    }

    public /* synthetic */ QueryTaskCardListResp(List list, long j, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? 0L : j, i, str);
    }
}
