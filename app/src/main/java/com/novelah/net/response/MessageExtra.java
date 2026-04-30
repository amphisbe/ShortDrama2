package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/novelah/net/response/MessageExtra;", "", "articleid", "", "topicId", "offerwallAppid", "novelId", "authorId", "playletId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getArticleid", "()Ljava/lang/String;", "setArticleid", "(Ljava/lang/String;)V", "getTopicId", "setTopicId", "getOfferwallAppid", "setOfferwallAppid", "getNovelId", "setNovelId", "getAuthorId", "setAuthorId", "getPlayletId", "()J", "setPlayletId", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MessageExtra {
    private String articleid;
    private String authorId;
    private String novelId;
    private String offerwallAppid;
    private long playletId;
    private String topicId;

    public static /* synthetic */ MessageExtra copy$default(MessageExtra messageExtra, String str, String str2, String str3, String str4, String str5, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageExtra.articleid;
        }
        if ((i & 2) != 0) {
            str2 = messageExtra.topicId;
        }
        if ((i & 4) != 0) {
            str3 = messageExtra.offerwallAppid;
        }
        if ((i & 8) != 0) {
            str4 = messageExtra.novelId;
        }
        if ((i & 16) != 0) {
            str5 = messageExtra.authorId;
        }
        if ((i & 32) != 0) {
            j = messageExtra.playletId;
        }
        long j2 = j;
        String str6 = str5;
        String str7 = str3;
        return messageExtra.copy(str, str2, str7, str4, str6, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArticleid() {
        return this.articleid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTopicId() {
        return this.topicId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferwallAppid() {
        return this.offerwallAppid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNovelId() {
        return this.novelId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getPlayletId() {
        return this.playletId;
    }

    public final MessageExtra copy(String articleid, String topicId, String offerwallAppid, String novelId, String authorId, long playletId) {
        Intrinsics.checkNotNullParameter(articleid, "articleid");
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        Intrinsics.checkNotNullParameter(offerwallAppid, "offerwallAppid");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        return new MessageExtra(articleid, topicId, offerwallAppid, novelId, authorId, playletId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageExtra)) {
            return false;
        }
        MessageExtra messageExtra = (MessageExtra) other;
        return Intrinsics.areEqual(this.articleid, messageExtra.articleid) && Intrinsics.areEqual(this.topicId, messageExtra.topicId) && Intrinsics.areEqual(this.offerwallAppid, messageExtra.offerwallAppid) && Intrinsics.areEqual(this.novelId, messageExtra.novelId) && Intrinsics.areEqual(this.authorId, messageExtra.authorId) && this.playletId == messageExtra.playletId;
    }

    public int hashCode() {
        return (((((((((this.articleid.hashCode() * 31) + this.topicId.hashCode()) * 31) + this.offerwallAppid.hashCode()) * 31) + this.novelId.hashCode()) * 31) + this.authorId.hashCode()) * 31) + IL1Iii.IL1Iii(this.playletId);
    }

    public String toString() {
        return "MessageExtra(articleid=" + this.articleid + ", topicId=" + this.topicId + ", offerwallAppid=" + this.offerwallAppid + ", novelId=" + this.novelId + ", authorId=" + this.authorId + ", playletId=" + this.playletId + ")";
    }

    public MessageExtra(String articleid, String topicId, String offerwallAppid, String novelId, String authorId, long j) {
        Intrinsics.checkNotNullParameter(articleid, "articleid");
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        Intrinsics.checkNotNullParameter(offerwallAppid, "offerwallAppid");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.articleid = articleid;
        this.topicId = topicId;
        this.offerwallAppid = offerwallAppid;
        this.novelId = novelId;
        this.authorId = authorId;
        this.playletId = j;
    }

    public final String getArticleid() {
        return this.articleid;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getNovelId() {
        return this.novelId;
    }

    public final String getOfferwallAppid() {
        return this.offerwallAppid;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final void setArticleid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.articleid = str;
    }

    public final void setAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorId = str;
    }

    public final void setNovelId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelId = str;
    }

    public final void setOfferwallAppid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerwallAppid = str;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setTopicId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topicId = str;
    }
}
