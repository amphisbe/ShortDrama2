package com.example.mvvm.bean;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u0097\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\u0013\u00105\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0007HÖ\u0001J\t\u00108\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001e¨\u00069"}, d2 = {"Lcom/example/mvvm/bean/UserBean;", "", "admin", "", "chapterTops", "", "coinCount", "", "collectIds", "", "email", "", "icon", "id", "nickname", "password", "publicName", BidResponsed.KEY_TOKEN, "type", AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, "<init>", "(ZLjava/util/List;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getAdmin", "()Z", "getChapterTops", "()Ljava/util/List;", "getCoinCount", "()I", "getCollectIds", "getEmail", "()Ljava/lang/String;", "getIcon", "getId", "getNickname", "getPassword", "getPublicName", "getToken", "getType", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserBean {
    private final boolean admin;

    @NotNull
    private final List<Object> chapterTops;
    private final int coinCount;

    @NotNull
    private final List<Integer> collectIds;

    @NotNull
    private final String email;

    @NotNull
    private final String icon;
    private final int id;

    @NotNull
    private final String nickname;

    @NotNull
    private final String password;

    @NotNull
    private final String publicName;

    @NotNull
    private final String token;
    private final int type;

    @NotNull
    private final String username;

    public UserBean(boolean z, @NotNull List<? extends Object> chapterTops, int i, @NotNull List<Integer> collectIds, @NotNull String email, @NotNull String icon, int i2, @NotNull String nickname, @NotNull String password, @NotNull String publicName, @NotNull String token, int i3, @NotNull String username) {
        Intrinsics.checkNotNullParameter(chapterTops, "chapterTops");
        Intrinsics.checkNotNullParameter(collectIds, "collectIds");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(publicName, "publicName");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(username, "username");
        this.admin = z;
        this.chapterTops = chapterTops;
        this.coinCount = i;
        this.collectIds = collectIds;
        this.email = email;
        this.icon = icon;
        this.id = i2;
        this.nickname = nickname;
        this.password = password;
        this.publicName = publicName;
        this.token = token;
        this.type = i3;
        this.username = username;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserBean copy$default(UserBean userBean, boolean z, List list, int i, List list2, String str, String str2, int i2, String str3, String str4, String str5, String str6, int i3, String str7, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = userBean.admin;
        }
        return userBean.copy(z, (i4 & 2) != 0 ? userBean.chapterTops : list, (i4 & 4) != 0 ? userBean.coinCount : i, (i4 & 8) != 0 ? userBean.collectIds : list2, (i4 & 16) != 0 ? userBean.email : str, (i4 & 32) != 0 ? userBean.icon : str2, (i4 & 64) != 0 ? userBean.id : i2, (i4 & 128) != 0 ? userBean.nickname : str3, (i4 & 256) != 0 ? userBean.password : str4, (i4 & 512) != 0 ? userBean.publicName : str5, (i4 & 1024) != 0 ? userBean.token : str6, (i4 & 2048) != 0 ? userBean.type : i3, (i4 & 4096) != 0 ? userBean.username : str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAdmin() {
        return this.admin;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPublicName() {
        return this.publicName;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final List<Object> component2() {
        return this.chapterTops;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCoinCount() {
        return this.coinCount;
    }

    @NotNull
    public final List<Integer> component4() {
        return this.collectIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final UserBean copy(boolean admin, @NotNull List<? extends Object> chapterTops, int coinCount, @NotNull List<Integer> collectIds, @NotNull String email, @NotNull String icon, int id, @NotNull String nickname, @NotNull String password, @NotNull String publicName, @NotNull String token, int type, @NotNull String username) {
        Intrinsics.checkNotNullParameter(chapterTops, "chapterTops");
        Intrinsics.checkNotNullParameter(collectIds, "collectIds");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(publicName, "publicName");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(username, "username");
        return new UserBean(admin, chapterTops, coinCount, collectIds, email, icon, id, nickname, password, publicName, token, type, username);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserBean)) {
            return false;
        }
        UserBean userBean = (UserBean) other;
        return this.admin == userBean.admin && Intrinsics.areEqual(this.chapterTops, userBean.chapterTops) && this.coinCount == userBean.coinCount && Intrinsics.areEqual(this.collectIds, userBean.collectIds) && Intrinsics.areEqual(this.email, userBean.email) && Intrinsics.areEqual(this.icon, userBean.icon) && this.id == userBean.id && Intrinsics.areEqual(this.nickname, userBean.nickname) && Intrinsics.areEqual(this.password, userBean.password) && Intrinsics.areEqual(this.publicName, userBean.publicName) && Intrinsics.areEqual(this.token, userBean.token) && this.type == userBean.type && Intrinsics.areEqual(this.username, userBean.username);
    }

    public int hashCode() {
        return (((((((((((((((((((((((IL1Iii.IL1Iii(this.admin) * 31) + this.chapterTops.hashCode()) * 31) + this.coinCount) * 31) + this.collectIds.hashCode()) * 31) + this.email.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.id) * 31) + this.nickname.hashCode()) * 31) + this.password.hashCode()) * 31) + this.publicName.hashCode()) * 31) + this.token.hashCode()) * 31) + this.type) * 31) + this.username.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserBean(admin=" + this.admin + ", chapterTops=" + this.chapterTops + ", coinCount=" + this.coinCount + ", collectIds=" + this.collectIds + ", email=" + this.email + ", icon=" + this.icon + ", id=" + this.id + ", nickname=" + this.nickname + ", password=" + this.password + ", publicName=" + this.publicName + ", token=" + this.token + ", type=" + this.type + ", username=" + this.username + ")";
    }

    public final boolean getAdmin() {
        return this.admin;
    }

    @NotNull
    public final List<Object> getChapterTops() {
        return this.chapterTops;
    }

    public final int getCoinCount() {
        return this.coinCount;
    }

    @NotNull
    public final List<Integer> getCollectIds() {
        return this.collectIds;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getPublicName() {
        return this.publicName;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }
}
