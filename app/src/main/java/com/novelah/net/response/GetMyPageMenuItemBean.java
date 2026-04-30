package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003Jw\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000eHÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006<"}, d2 = {"Lcom/novelah/net/response/GetMyPageMenuItemBean;", "", "menucode", "", "menutype", "linkurl", "menuname", "menuicon", "menuintro", "fontstyle", "displayorder", "menustyle", "isnewmenu", "subscribeState", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getMenucode", "()Ljava/lang/String;", "setMenucode", "(Ljava/lang/String;)V", "getMenutype", "setMenutype", "getLinkurl", "setLinkurl", "getMenuname", "setMenuname", "getMenuicon", "setMenuicon", "getMenuintro", "setMenuintro", "getFontstyle", "setFontstyle", "getDisplayorder", "setDisplayorder", "getMenustyle", "setMenustyle", "getIsnewmenu", "setIsnewmenu", "getSubscribeState", "()I", "setSubscribeState", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetMyPageMenuItemBean {

    @NotNull
    private String displayorder;

    @NotNull
    private String fontstyle;

    @NotNull
    private String isnewmenu;

    @NotNull
    private String linkurl;

    @NotNull
    private String menucode;

    @NotNull
    private String menuicon;

    @NotNull
    private String menuintro;

    @NotNull
    private String menuname;

    @NotNull
    private String menustyle;

    @NotNull
    private String menutype;
    private int subscribeState;

    public GetMyPageMenuItemBean(@NotNull String menucode, @NotNull String menutype, @NotNull String linkurl, @NotNull String menuname, @NotNull String menuicon, @NotNull String menuintro, @NotNull String fontstyle, @NotNull String displayorder, @NotNull String menustyle, @NotNull String isnewmenu, int i) {
        Intrinsics.checkNotNullParameter(menucode, "menucode");
        Intrinsics.checkNotNullParameter(menutype, "menutype");
        Intrinsics.checkNotNullParameter(linkurl, "linkurl");
        Intrinsics.checkNotNullParameter(menuname, "menuname");
        Intrinsics.checkNotNullParameter(menuicon, "menuicon");
        Intrinsics.checkNotNullParameter(menuintro, "menuintro");
        Intrinsics.checkNotNullParameter(fontstyle, "fontstyle");
        Intrinsics.checkNotNullParameter(displayorder, "displayorder");
        Intrinsics.checkNotNullParameter(menustyle, "menustyle");
        Intrinsics.checkNotNullParameter(isnewmenu, "isnewmenu");
        this.menucode = menucode;
        this.menutype = menutype;
        this.linkurl = linkurl;
        this.menuname = menuname;
        this.menuicon = menuicon;
        this.menuintro = menuintro;
        this.fontstyle = fontstyle;
        this.displayorder = displayorder;
        this.menustyle = menustyle;
        this.isnewmenu = isnewmenu;
        this.subscribeState = i;
    }

    public static /* synthetic */ GetMyPageMenuItemBean copy$default(GetMyPageMenuItemBean getMyPageMenuItemBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getMyPageMenuItemBean.menucode;
        }
        if ((i2 & 2) != 0) {
            str2 = getMyPageMenuItemBean.menutype;
        }
        if ((i2 & 4) != 0) {
            str3 = getMyPageMenuItemBean.linkurl;
        }
        if ((i2 & 8) != 0) {
            str4 = getMyPageMenuItemBean.menuname;
        }
        if ((i2 & 16) != 0) {
            str5 = getMyPageMenuItemBean.menuicon;
        }
        if ((i2 & 32) != 0) {
            str6 = getMyPageMenuItemBean.menuintro;
        }
        if ((i2 & 64) != 0) {
            str7 = getMyPageMenuItemBean.fontstyle;
        }
        if ((i2 & 128) != 0) {
            str8 = getMyPageMenuItemBean.displayorder;
        }
        if ((i2 & 256) != 0) {
            str9 = getMyPageMenuItemBean.menustyle;
        }
        if ((i2 & 512) != 0) {
            str10 = getMyPageMenuItemBean.isnewmenu;
        }
        if ((i2 & 1024) != 0) {
            i = getMyPageMenuItemBean.subscribeState;
        }
        String str11 = str10;
        int i3 = i;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return getMyPageMenuItemBean.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMenucode() {
        return this.menucode;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIsnewmenu() {
        return this.isnewmenu;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSubscribeState() {
        return this.subscribeState;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMenutype() {
        return this.menutype;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinkurl() {
        return this.linkurl;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMenuname() {
        return this.menuname;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMenuicon() {
        return this.menuicon;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMenuintro() {
        return this.menuintro;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFontstyle() {
        return this.fontstyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayorder() {
        return this.displayorder;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMenustyle() {
        return this.menustyle;
    }

    @NotNull
    public final GetMyPageMenuItemBean copy(@NotNull String menucode, @NotNull String menutype, @NotNull String linkurl, @NotNull String menuname, @NotNull String menuicon, @NotNull String menuintro, @NotNull String fontstyle, @NotNull String displayorder, @NotNull String menustyle, @NotNull String isnewmenu, int subscribeState) {
        Intrinsics.checkNotNullParameter(menucode, "menucode");
        Intrinsics.checkNotNullParameter(menutype, "menutype");
        Intrinsics.checkNotNullParameter(linkurl, "linkurl");
        Intrinsics.checkNotNullParameter(menuname, "menuname");
        Intrinsics.checkNotNullParameter(menuicon, "menuicon");
        Intrinsics.checkNotNullParameter(menuintro, "menuintro");
        Intrinsics.checkNotNullParameter(fontstyle, "fontstyle");
        Intrinsics.checkNotNullParameter(displayorder, "displayorder");
        Intrinsics.checkNotNullParameter(menustyle, "menustyle");
        Intrinsics.checkNotNullParameter(isnewmenu, "isnewmenu");
        return new GetMyPageMenuItemBean(menucode, menutype, linkurl, menuname, menuicon, menuintro, fontstyle, displayorder, menustyle, isnewmenu, subscribeState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMyPageMenuItemBean)) {
            return false;
        }
        GetMyPageMenuItemBean getMyPageMenuItemBean = (GetMyPageMenuItemBean) other;
        return Intrinsics.areEqual(this.menucode, getMyPageMenuItemBean.menucode) && Intrinsics.areEqual(this.menutype, getMyPageMenuItemBean.menutype) && Intrinsics.areEqual(this.linkurl, getMyPageMenuItemBean.linkurl) && Intrinsics.areEqual(this.menuname, getMyPageMenuItemBean.menuname) && Intrinsics.areEqual(this.menuicon, getMyPageMenuItemBean.menuicon) && Intrinsics.areEqual(this.menuintro, getMyPageMenuItemBean.menuintro) && Intrinsics.areEqual(this.fontstyle, getMyPageMenuItemBean.fontstyle) && Intrinsics.areEqual(this.displayorder, getMyPageMenuItemBean.displayorder) && Intrinsics.areEqual(this.menustyle, getMyPageMenuItemBean.menustyle) && Intrinsics.areEqual(this.isnewmenu, getMyPageMenuItemBean.isnewmenu) && this.subscribeState == getMyPageMenuItemBean.subscribeState;
    }

    public int hashCode() {
        return (((((((((((((((((((this.menucode.hashCode() * 31) + this.menutype.hashCode()) * 31) + this.linkurl.hashCode()) * 31) + this.menuname.hashCode()) * 31) + this.menuicon.hashCode()) * 31) + this.menuintro.hashCode()) * 31) + this.fontstyle.hashCode()) * 31) + this.displayorder.hashCode()) * 31) + this.menustyle.hashCode()) * 31) + this.isnewmenu.hashCode()) * 31) + this.subscribeState;
    }

    @NotNull
    public String toString() {
        return "GetMyPageMenuItemBean(menucode=" + this.menucode + ", menutype=" + this.menutype + ", linkurl=" + this.linkurl + ", menuname=" + this.menuname + ", menuicon=" + this.menuicon + ", menuintro=" + this.menuintro + ", fontstyle=" + this.fontstyle + ", displayorder=" + this.displayorder + ", menustyle=" + this.menustyle + ", isnewmenu=" + this.isnewmenu + ", subscribeState=" + this.subscribeState + ")";
    }

    @NotNull
    public final String getDisplayorder() {
        return this.displayorder;
    }

    @NotNull
    public final String getFontstyle() {
        return this.fontstyle;
    }

    @NotNull
    public final String getIsnewmenu() {
        return this.isnewmenu;
    }

    @NotNull
    public final String getLinkurl() {
        return this.linkurl;
    }

    @NotNull
    public final String getMenucode() {
        return this.menucode;
    }

    @NotNull
    public final String getMenuicon() {
        return this.menuicon;
    }

    @NotNull
    public final String getMenuintro() {
        return this.menuintro;
    }

    @NotNull
    public final String getMenuname() {
        return this.menuname;
    }

    @NotNull
    public final String getMenustyle() {
        return this.menustyle;
    }

    @NotNull
    public final String getMenutype() {
        return this.menutype;
    }

    public final int getSubscribeState() {
        return this.subscribeState;
    }

    public final void setDisplayorder(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayorder = str;
    }

    public final void setFontstyle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontstyle = str;
    }

    public final void setIsnewmenu(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isnewmenu = str;
    }

    public final void setLinkurl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.linkurl = str;
    }

    public final void setMenucode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menucode = str;
    }

    public final void setMenuicon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuicon = str;
    }

    public final void setMenuintro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuintro = str;
    }

    public final void setMenuname(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuname = str;
    }

    public final void setMenustyle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menustyle = str;
    }

    public final void setMenutype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menutype = str;
    }

    public final void setSubscribeState(int i) {
        this.subscribeState = i;
    }

    public /* synthetic */ GetMyPageMenuItemBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i2 & 1024) != 0 ? 0 : i);
    }
}
