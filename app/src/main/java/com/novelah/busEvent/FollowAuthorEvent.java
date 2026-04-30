package com.novelah.busEvent;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J$\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/novelah/busEvent/FollowAuthorEvent;", "", "authorId", "", "followed", "", "<init>", "(Ljava/lang/Integer;Z)V", "getAuthorId", "()Ljava/lang/Integer;", "setAuthorId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFollowed", "()Z", "setFollowed", "(Z)V", "component1", "component2", "copy", "(Ljava/lang/Integer;Z)Lcom/novelah/busEvent/FollowAuthorEvent;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FollowAuthorEvent {

    @Nullable
    private Integer authorId;
    private boolean followed;

    public static /* synthetic */ FollowAuthorEvent copy$default(FollowAuthorEvent followAuthorEvent, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = followAuthorEvent.authorId;
        }
        if ((i & 2) != 0) {
            z = followAuthorEvent.followed;
        }
        return followAuthorEvent.copy(num, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFollowed() {
        return this.followed;
    }

    @NotNull
    public final FollowAuthorEvent copy(@Nullable Integer authorId, boolean followed) {
        return new FollowAuthorEvent(authorId, followed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowAuthorEvent)) {
            return false;
        }
        FollowAuthorEvent followAuthorEvent = (FollowAuthorEvent) other;
        return Intrinsics.areEqual(this.authorId, followAuthorEvent.authorId) && this.followed == followAuthorEvent.followed;
    }

    public int hashCode() {
        Integer num = this.authorId;
        return ((num == null ? 0 : num.hashCode()) * 31) + IL1Iii.IL1Iii(this.followed);
    }

    @NotNull
    public String toString() {
        return "FollowAuthorEvent(authorId=" + this.authorId + ", followed=" + this.followed + ")";
    }

    @Nullable
    public final Integer getAuthorId() {
        return this.authorId;
    }

    public final boolean getFollowed() {
        return this.followed;
    }

    public final void setAuthorId(@Nullable Integer num) {
        this.authorId = num;
    }

    public final void setFollowed(boolean z) {
        this.followed = z;
    }

    public FollowAuthorEvent(@Nullable Integer num, boolean z) {
        this.authorId = num;
        this.followed = z;
    }
}
