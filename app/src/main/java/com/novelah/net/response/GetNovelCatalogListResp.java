package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\tHÆ\u0003JM\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/novelah/net/response/GetNovelCatalogListResp;", "Ljava/io/Serializable;", "catalogId", "", "catalogName", "recommend", "isLoadHotComment", "code", "children", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCatalogId", "()Ljava/lang/String;", "setCatalogId", "(Ljava/lang/String;)V", "getCatalogName", "setCatalogName", "getRecommend", "setRecommend", "setLoadHotComment", "getCode", "setCode", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetNovelCatalogListResp implements Serializable {

    @NotNull
    private String catalogId;

    @NotNull
    private String catalogName;

    @Nullable
    private List<GetNovelCatalogListResp> children;

    @NotNull
    private String code;

    @NotNull
    private String isLoadHotComment;

    @NotNull
    private String recommend;

    public GetNovelCatalogListResp(@NotNull String catalogId, @NotNull String catalogName, @NotNull String recommend, @NotNull String isLoadHotComment, @NotNull String code, @Nullable List<GetNovelCatalogListResp> list) {
        Intrinsics.checkNotNullParameter(catalogId, "catalogId");
        Intrinsics.checkNotNullParameter(catalogName, "catalogName");
        Intrinsics.checkNotNullParameter(recommend, "recommend");
        Intrinsics.checkNotNullParameter(isLoadHotComment, "isLoadHotComment");
        Intrinsics.checkNotNullParameter(code, "code");
        this.catalogId = catalogId;
        this.catalogName = catalogName;
        this.recommend = recommend;
        this.isLoadHotComment = isLoadHotComment;
        this.code = code;
        this.children = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetNovelCatalogListResp copy$default(GetNovelCatalogListResp getNovelCatalogListResp, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getNovelCatalogListResp.catalogId;
        }
        if ((i & 2) != 0) {
            str2 = getNovelCatalogListResp.catalogName;
        }
        if ((i & 4) != 0) {
            str3 = getNovelCatalogListResp.recommend;
        }
        if ((i & 8) != 0) {
            str4 = getNovelCatalogListResp.isLoadHotComment;
        }
        if ((i & 16) != 0) {
            str5 = getNovelCatalogListResp.code;
        }
        if ((i & 32) != 0) {
            list = getNovelCatalogListResp.children;
        }
        String str6 = str5;
        List list2 = list;
        return getNovelCatalogListResp.copy(str, str2, str3, str4, str6, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCatalogId() {
        return this.catalogId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCatalogName() {
        return this.catalogName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRecommend() {
        return this.recommend;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsLoadHotComment() {
        return this.isLoadHotComment;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final List<GetNovelCatalogListResp> component6() {
        return this.children;
    }

    @NotNull
    public final GetNovelCatalogListResp copy(@NotNull String catalogId, @NotNull String catalogName, @NotNull String recommend, @NotNull String isLoadHotComment, @NotNull String code, @Nullable List<GetNovelCatalogListResp> children) {
        Intrinsics.checkNotNullParameter(catalogId, "catalogId");
        Intrinsics.checkNotNullParameter(catalogName, "catalogName");
        Intrinsics.checkNotNullParameter(recommend, "recommend");
        Intrinsics.checkNotNullParameter(isLoadHotComment, "isLoadHotComment");
        Intrinsics.checkNotNullParameter(code, "code");
        return new GetNovelCatalogListResp(catalogId, catalogName, recommend, isLoadHotComment, code, children);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetNovelCatalogListResp)) {
            return false;
        }
        GetNovelCatalogListResp getNovelCatalogListResp = (GetNovelCatalogListResp) other;
        return Intrinsics.areEqual(this.catalogId, getNovelCatalogListResp.catalogId) && Intrinsics.areEqual(this.catalogName, getNovelCatalogListResp.catalogName) && Intrinsics.areEqual(this.recommend, getNovelCatalogListResp.recommend) && Intrinsics.areEqual(this.isLoadHotComment, getNovelCatalogListResp.isLoadHotComment) && Intrinsics.areEqual(this.code, getNovelCatalogListResp.code) && Intrinsics.areEqual(this.children, getNovelCatalogListResp.children);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.catalogId.hashCode() * 31) + this.catalogName.hashCode()) * 31) + this.recommend.hashCode()) * 31) + this.isLoadHotComment.hashCode()) * 31) + this.code.hashCode()) * 31;
        List<GetNovelCatalogListResp> list = this.children;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "GetNovelCatalogListResp(catalogId=" + this.catalogId + ", catalogName=" + this.catalogName + ", recommend=" + this.recommend + ", isLoadHotComment=" + this.isLoadHotComment + ", code=" + this.code + ", children=" + this.children + ")";
    }

    @NotNull
    public final String getCatalogId() {
        return this.catalogId;
    }

    @NotNull
    public final String getCatalogName() {
        return this.catalogName;
    }

    @Nullable
    public final List<GetNovelCatalogListResp> getChildren() {
        return this.children;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getRecommend() {
        return this.recommend;
    }

    @NotNull
    public final String isLoadHotComment() {
        return this.isLoadHotComment;
    }

    public final void setCatalogId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.catalogId = str;
    }

    public final void setCatalogName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.catalogName = str;
    }

    public final void setChildren(@Nullable List<GetNovelCatalogListResp> list) {
        this.children = list;
    }

    public final void setCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final void setLoadHotComment(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isLoadHotComment = str;
    }

    public final void setRecommend(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recommend = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GetNovelCatalogListResp(String str, String str2, String str3, String str4, String str5, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        String str6;
        String str7;
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        str3 = (i & 4) != 0 ? "" : str3;
        if ((i & 8) != 0) {
            list2 = list;
            str6 = str5;
            str7 = "";
        } else {
            list2 = list;
            str6 = str5;
            str7 = str4;
        }
        this(str, str2, str3, str7, str6, list2);
    }
}
