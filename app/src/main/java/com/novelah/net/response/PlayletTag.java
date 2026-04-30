package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J?\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006%"}, d2 = {"Lcom/novelah/net/response/PlayletTag;", "Ljava/io/Serializable;", "tagId", "", "tagName", "", "fontStyle", "frameStyle", "tagType", "<init>", "(ILjava/lang/String;Ljava/lang/String;II)V", "getTagId", "()I", "setTagId", "(I)V", "getTagName", "()Ljava/lang/String;", "setTagName", "(Ljava/lang/String;)V", "getFontStyle", "setFontStyle", "getFrameStyle", "setFrameStyle", "getTagType", "setTagType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlayletTag implements Serializable {

    @Nullable
    private String fontStyle;
    private int frameStyle;
    private int tagId;

    @Nullable
    private String tagName;
    private int tagType;

    public static /* synthetic */ PlayletTag copy$default(PlayletTag playletTag, int i, String str, String str2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = playletTag.tagId;
        }
        if ((i4 & 2) != 0) {
            str = playletTag.tagName;
        }
        if ((i4 & 4) != 0) {
            str2 = playletTag.fontStyle;
        }
        if ((i4 & 8) != 0) {
            i2 = playletTag.frameStyle;
        }
        if ((i4 & 16) != 0) {
            i3 = playletTag.tagType;
        }
        int i5 = i3;
        String str3 = str2;
        return playletTag.copy(i, str, str3, i2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTagId() {
        return this.tagId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFontStyle() {
        return this.fontStyle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFrameStyle() {
        return this.frameStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTagType() {
        return this.tagType;
    }

    @NotNull
    public final PlayletTag copy(int tagId, @Nullable String tagName, @Nullable String fontStyle, int frameStyle, int tagType) {
        return new PlayletTag(tagId, tagName, fontStyle, frameStyle, tagType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayletTag)) {
            return false;
        }
        PlayletTag playletTag = (PlayletTag) other;
        return this.tagId == playletTag.tagId && Intrinsics.areEqual(this.tagName, playletTag.tagName) && Intrinsics.areEqual(this.fontStyle, playletTag.fontStyle) && this.frameStyle == playletTag.frameStyle && this.tagType == playletTag.tagType;
    }

    public int hashCode() {
        int i = this.tagId * 31;
        String str = this.tagName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fontStyle;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.frameStyle) * 31) + this.tagType;
    }

    @NotNull
    public String toString() {
        return "PlayletTag(tagId=" + this.tagId + ", tagName=" + this.tagName + ", fontStyle=" + this.fontStyle + ", frameStyle=" + this.frameStyle + ", tagType=" + this.tagType + ")";
    }

    @Nullable
    public final String getFontStyle() {
        return this.fontStyle;
    }

    public final int getFrameStyle() {
        return this.frameStyle;
    }

    public final int getTagId() {
        return this.tagId;
    }

    @Nullable
    public final String getTagName() {
        return this.tagName;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public final void setFontStyle(@Nullable String str) {
        this.fontStyle = str;
    }

    public final void setFrameStyle(int i) {
        this.frameStyle = i;
    }

    public final void setTagId(int i) {
        this.tagId = i;
    }

    public final void setTagName(@Nullable String str) {
        this.tagName = str;
    }

    public final void setTagType(int i) {
        this.tagType = i;
    }

    public PlayletTag(int i, @Nullable String str, @Nullable String str2, int i2, int i3) {
        this.tagId = i;
        this.tagName = str;
        this.fontStyle = str2;
        this.frameStyle = i2;
        this.tagType = i3;
    }
}
