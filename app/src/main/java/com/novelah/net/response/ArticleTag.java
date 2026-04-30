package com.novelah.net.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J5\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010¨\u0006)"}, d2 = {"Lcom/novelah/net/response/ArticleTag;", "Landroid/os/Parcelable;", "labelId", "", "labelName", "", "labalColor", "displayStyle", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getLabelId", "()I", "setLabelId", "(I)V", "getLabelName", "()Ljava/lang/String;", "setLabelName", "(Ljava/lang/String;)V", "getLabalColor", "setLabalColor", "getDisplayStyle", "setDisplayStyle", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "CREATOR", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArticleTag implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int displayStyle;

    @Nullable
    private String labalColor;
    private int labelId;

    @Nullable
    private String labelName;

    /* JADX INFO: renamed from: com.novelah.net.response.ArticleTag$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/novelah/net/response/ArticleTag$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/novelah/net/response/ArticleTag;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/novelah/net/response/ArticleTag;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ArticleTag> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ArticleTag createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ArticleTag(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ArticleTag[] newArray(int size) {
            return new ArticleTag[size];
        }
    }

    public ArticleTag(int i, @Nullable String str, @Nullable String str2, int i2) {
        this.labelId = i;
        this.labelName = str;
        this.labalColor = str2;
        this.displayStyle = i2;
    }

    public static /* synthetic */ ArticleTag copy$default(ArticleTag articleTag, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = articleTag.labelId;
        }
        if ((i3 & 2) != 0) {
            str = articleTag.labelName;
        }
        if ((i3 & 4) != 0) {
            str2 = articleTag.labalColor;
        }
        if ((i3 & 8) != 0) {
            i2 = articleTag.displayStyle;
        }
        return articleTag.copy(i, str, str2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLabelId() {
        return this.labelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabelName() {
        return this.labelName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabalColor() {
        return this.labalColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDisplayStyle() {
        return this.displayStyle;
    }

    @NotNull
    public final ArticleTag copy(int labelId, @Nullable String labelName, @Nullable String labalColor, int displayStyle) {
        return new ArticleTag(labelId, labelName, labalColor, displayStyle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleTag)) {
            return false;
        }
        ArticleTag articleTag = (ArticleTag) other;
        return this.labelId == articleTag.labelId && Intrinsics.areEqual(this.labelName, articleTag.labelName) && Intrinsics.areEqual(this.labalColor, articleTag.labalColor) && this.displayStyle == articleTag.displayStyle;
    }

    public int hashCode() {
        int i = this.labelId * 31;
        String str = this.labelName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.labalColor;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.displayStyle;
    }

    @NotNull
    public String toString() {
        return "ArticleTag(labelId=" + this.labelId + ", labelName=" + this.labelName + ", labalColor=" + this.labalColor + ", displayStyle=" + this.displayStyle + ")";
    }

    public final int getDisplayStyle() {
        return this.displayStyle;
    }

    @Nullable
    public final String getLabalColor() {
        return this.labalColor;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    @Nullable
    public final String getLabelName() {
        return this.labelName;
    }

    public final void setDisplayStyle(int i) {
        this.displayStyle = i;
    }

    public final void setLabalColor(@Nullable String str) {
        this.labalColor = str;
    }

    public final void setLabelId(int i) {
        this.labelId = i;
    }

    public final void setLabelName(@Nullable String str) {
        this.labelName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.labelId);
        parcel.writeString(this.labelName);
        parcel.writeString(this.labalColor);
        parcel.writeInt(this.displayStyle);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArticleTag(@NotNull Parcel parcel) {
        this(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
