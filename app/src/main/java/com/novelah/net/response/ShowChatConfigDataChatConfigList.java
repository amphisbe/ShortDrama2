package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/novelah/net/response/ShowChatConfigDataChatConfigList;", "", "chatType", "", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "chatTypeName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChatType", "()Ljava/lang/String;", "setChatType", "(Ljava/lang/String;)V", "getPhoto", "setPhoto", "getChatTypeName", "setChatTypeName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShowChatConfigDataChatConfigList {

    @NotNull
    private String chatType;

    @NotNull
    private String chatTypeName;

    @NotNull
    private String photo;

    public static /* synthetic */ ShowChatConfigDataChatConfigList copy$default(ShowChatConfigDataChatConfigList showChatConfigDataChatConfigList, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showChatConfigDataChatConfigList.chatType;
        }
        if ((i & 2) != 0) {
            str2 = showChatConfigDataChatConfigList.photo;
        }
        if ((i & 4) != 0) {
            str3 = showChatConfigDataChatConfigList.chatTypeName;
        }
        return showChatConfigDataChatConfigList.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChatType() {
        return this.chatType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChatTypeName() {
        return this.chatTypeName;
    }

    @NotNull
    public final ShowChatConfigDataChatConfigList copy(@NotNull String chatType, @NotNull String photo, @NotNull String chatTypeName) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(chatTypeName, "chatTypeName");
        return new ShowChatConfigDataChatConfigList(chatType, photo, chatTypeName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowChatConfigDataChatConfigList)) {
            return false;
        }
        ShowChatConfigDataChatConfigList showChatConfigDataChatConfigList = (ShowChatConfigDataChatConfigList) other;
        return Intrinsics.areEqual(this.chatType, showChatConfigDataChatConfigList.chatType) && Intrinsics.areEqual(this.photo, showChatConfigDataChatConfigList.photo) && Intrinsics.areEqual(this.chatTypeName, showChatConfigDataChatConfigList.chatTypeName);
    }

    public int hashCode() {
        return (((this.chatType.hashCode() * 31) + this.photo.hashCode()) * 31) + this.chatTypeName.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowChatConfigDataChatConfigList(chatType=" + this.chatType + ", photo=" + this.photo + ", chatTypeName=" + this.chatTypeName + ")";
    }

    public ShowChatConfigDataChatConfigList(@NotNull String chatType, @NotNull String photo, @NotNull String chatTypeName) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(chatTypeName, "chatTypeName");
        this.chatType = chatType;
        this.photo = photo;
        this.chatTypeName = chatTypeName;
    }

    @NotNull
    public final String getChatType() {
        return this.chatType;
    }

    @NotNull
    public final String getChatTypeName() {
        return this.chatTypeName;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final void setChatType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatType = str;
    }

    public final void setChatTypeName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatTypeName = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }
}
