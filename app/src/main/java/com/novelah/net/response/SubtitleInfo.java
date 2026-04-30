package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/novelah/net/response/SubtitleInfo;", "Ljava/io/Serializable;", "subtitleId", "", "subtitleText", "", "sequenceNumber", "isSelect", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Z)V", "getSubtitleId", "()J", "setSubtitleId", "(J)V", "getSubtitleText", "()Ljava/lang/String;", "setSubtitleText", "(Ljava/lang/String;)V", "getSequenceNumber", "setSequenceNumber", "()Z", "setSelect", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubtitleInfo implements Serializable {
    private boolean isSelect;

    @NotNull
    private String sequenceNumber;
    private long subtitleId;

    @NotNull
    private String subtitleText;

    public SubtitleInfo(long j, @NotNull String subtitleText, @NotNull String sequenceNumber, boolean z) {
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        Intrinsics.checkNotNullParameter(sequenceNumber, "sequenceNumber");
        this.subtitleId = j;
        this.subtitleText = subtitleText;
        this.sequenceNumber = sequenceNumber;
        this.isSelect = z;
    }

    public static /* synthetic */ SubtitleInfo copy$default(SubtitleInfo subtitleInfo, long j, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = subtitleInfo.subtitleId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = subtitleInfo.subtitleText;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = subtitleInfo.sequenceNumber;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = subtitleInfo.isSelect;
        }
        return subtitleInfo.copy(j2, str3, str4, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSubtitleId() {
        return this.subtitleId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSequenceNumber() {
        return this.sequenceNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    public final SubtitleInfo copy(long subtitleId, @NotNull String subtitleText, @NotNull String sequenceNumber, boolean isSelect) {
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        Intrinsics.checkNotNullParameter(sequenceNumber, "sequenceNumber");
        return new SubtitleInfo(subtitleId, subtitleText, sequenceNumber, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitleInfo)) {
            return false;
        }
        SubtitleInfo subtitleInfo = (SubtitleInfo) other;
        return this.subtitleId == subtitleInfo.subtitleId && Intrinsics.areEqual(this.subtitleText, subtitleInfo.subtitleText) && Intrinsics.areEqual(this.sequenceNumber, subtitleInfo.sequenceNumber) && this.isSelect == subtitleInfo.isSelect;
    }

    public int hashCode() {
        return (((((IL1Iii.IL1Iii(this.subtitleId) * 31) + this.subtitleText.hashCode()) * 31) + this.sequenceNumber.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.isSelect);
    }

    @NotNull
    public String toString() {
        return "SubtitleInfo(subtitleId=" + this.subtitleId + ", subtitleText=" + this.subtitleText + ", sequenceNumber=" + this.sequenceNumber + ", isSelect=" + this.isSelect + ")";
    }

    @NotNull
    public final String getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final long getSubtitleId() {
        return this.subtitleId;
    }

    @NotNull
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setSequenceNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sequenceNumber = str;
    }

    public final void setSubtitleId(long j) {
        this.subtitleId = j;
    }

    public final void setSubtitleText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitleText = str;
    }

    public /* synthetic */ SubtitleInfo(long j, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, (i & 8) != 0 ? false : z);
    }
}
