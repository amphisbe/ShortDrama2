package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.novelah.page.video.LandscapeVideoActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/novelah/net/response/GetMyPageMenuResponse;", "", "parentid", "", LandscapeVideoActivity.EXTRA_ITEM, "", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getParentid", "()Ljava/lang/String;", "setParentid", "(Ljava/lang/String;)V", "getItem", "()Ljava/util/List;", "setItem", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetMyPageMenuResponse {

    @NotNull
    private List<GetMyPageMenuItemBean> item;

    @NotNull
    private String parentid;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetMyPageMenuResponse copy$default(GetMyPageMenuResponse getMyPageMenuResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getMyPageMenuResponse.parentid;
        }
        if ((i & 2) != 0) {
            list = getMyPageMenuResponse.item;
        }
        return getMyPageMenuResponse.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParentid() {
        return this.parentid;
    }

    @NotNull
    public final List<GetMyPageMenuItemBean> component2() {
        return this.item;
    }

    @NotNull
    public final GetMyPageMenuResponse copy(@NotNull String parentid, @NotNull List<GetMyPageMenuItemBean> item) {
        Intrinsics.checkNotNullParameter(parentid, "parentid");
        Intrinsics.checkNotNullParameter(item, "item");
        return new GetMyPageMenuResponse(parentid, item);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMyPageMenuResponse)) {
            return false;
        }
        GetMyPageMenuResponse getMyPageMenuResponse = (GetMyPageMenuResponse) other;
        return Intrinsics.areEqual(this.parentid, getMyPageMenuResponse.parentid) && Intrinsics.areEqual(this.item, getMyPageMenuResponse.item);
    }

    public int hashCode() {
        return (this.parentid.hashCode() * 31) + this.item.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetMyPageMenuResponse(parentid=" + this.parentid + ", item=" + this.item + ")";
    }

    public GetMyPageMenuResponse(@NotNull String parentid, @NotNull List<GetMyPageMenuItemBean> item) {
        Intrinsics.checkNotNullParameter(parentid, "parentid");
        Intrinsics.checkNotNullParameter(item, "item");
        this.parentid = parentid;
        this.item = item;
    }

    @NotNull
    public final List<GetMyPageMenuItemBean> getItem() {
        return this.item;
    }

    @NotNull
    public final String getParentid() {
        return this.parentid;
    }

    public final void setItem(@NotNull List<GetMyPageMenuItemBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.item = list;
    }

    public final void setParentid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parentid = str;
    }
}
