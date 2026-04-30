package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/response/VoteResponse;", "", "adoption", "", "adoptionChapter", "<init>", "(II)V", "getAdoption", "()I", "setAdoption", "(I)V", "getAdoptionChapter", "setAdoptionChapter", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoteResponse {
    private int adoption;
    private int adoptionChapter;

    public static /* synthetic */ VoteResponse copy$default(VoteResponse voteResponse, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = voteResponse.adoption;
        }
        if ((i3 & 2) != 0) {
            i2 = voteResponse.adoptionChapter;
        }
        return voteResponse.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdoption() {
        return this.adoption;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAdoptionChapter() {
        return this.adoptionChapter;
    }

    @NotNull
    public final VoteResponse copy(int adoption, int adoptionChapter) {
        return new VoteResponse(adoption, adoptionChapter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteResponse)) {
            return false;
        }
        VoteResponse voteResponse = (VoteResponse) other;
        return this.adoption == voteResponse.adoption && this.adoptionChapter == voteResponse.adoptionChapter;
    }

    public int hashCode() {
        return (this.adoption * 31) + this.adoptionChapter;
    }

    @NotNull
    public String toString() {
        return "VoteResponse(adoption=" + this.adoption + ", adoptionChapter=" + this.adoptionChapter + ")";
    }

    public final int getAdoption() {
        return this.adoption;
    }

    public final int getAdoptionChapter() {
        return this.adoptionChapter;
    }

    public final void setAdoption(int i) {
        this.adoption = i;
    }

    public final void setAdoptionChapter(int i) {
        this.adoptionChapter = i;
    }

    public VoteResponse(int i, int i2) {
        this.adoption = i;
        this.adoptionChapter = i2;
    }
}
