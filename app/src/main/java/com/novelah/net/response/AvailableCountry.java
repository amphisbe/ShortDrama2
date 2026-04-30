package com.novelah.net.response;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/novelah/net/response/AvailableCountry;", "", "countryCode", "", "countryName", "mobileRegionCode", "goldExchangeRate", "enableMobileRegister", "registerMsg", "isSelect", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "getCountryName", "setCountryName", "getMobileRegionCode", "setMobileRegionCode", "getGoldExchangeRate", "setGoldExchangeRate", "getEnableMobileRegister", "setEnableMobileRegister", "getRegisterMsg", "setRegisterMsg", "()Z", "setSelect", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AvailableCountry {

    @NotNull
    private String countryCode;

    @NotNull
    private String countryName;

    @NotNull
    private String enableMobileRegister;

    @NotNull
    private String goldExchangeRate;
    private boolean isSelect;

    @NotNull
    private String mobileRegionCode;

    @NotNull
    private String registerMsg;

    public AvailableCountry(@NotNull String countryCode, @NotNull String countryName, @NotNull String mobileRegionCode, @NotNull String goldExchangeRate, @NotNull String enableMobileRegister, @NotNull String registerMsg, boolean z) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(mobileRegionCode, "mobileRegionCode");
        Intrinsics.checkNotNullParameter(goldExchangeRate, "goldExchangeRate");
        Intrinsics.checkNotNullParameter(enableMobileRegister, "enableMobileRegister");
        Intrinsics.checkNotNullParameter(registerMsg, "registerMsg");
        this.countryCode = countryCode;
        this.countryName = countryName;
        this.mobileRegionCode = mobileRegionCode;
        this.goldExchangeRate = goldExchangeRate;
        this.enableMobileRegister = enableMobileRegister;
        this.registerMsg = registerMsg;
        this.isSelect = z;
    }

    public static /* synthetic */ AvailableCountry copy$default(AvailableCountry availableCountry, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availableCountry.countryCode;
        }
        if ((i & 2) != 0) {
            str2 = availableCountry.countryName;
        }
        if ((i & 4) != 0) {
            str3 = availableCountry.mobileRegionCode;
        }
        if ((i & 8) != 0) {
            str4 = availableCountry.goldExchangeRate;
        }
        if ((i & 16) != 0) {
            str5 = availableCountry.enableMobileRegister;
        }
        if ((i & 32) != 0) {
            str6 = availableCountry.registerMsg;
        }
        if ((i & 64) != 0) {
            z = availableCountry.isSelect;
        }
        String str7 = str6;
        boolean z2 = z;
        String str8 = str5;
        String str9 = str3;
        return availableCountry.copy(str, str2, str9, str4, str8, str7, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryName() {
        return this.countryName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMobileRegionCode() {
        return this.mobileRegionCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGoldExchangeRate() {
        return this.goldExchangeRate;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEnableMobileRegister() {
        return this.enableMobileRegister;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRegisterMsg() {
        return this.registerMsg;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    public final AvailableCountry copy(@NotNull String countryCode, @NotNull String countryName, @NotNull String mobileRegionCode, @NotNull String goldExchangeRate, @NotNull String enableMobileRegister, @NotNull String registerMsg, boolean isSelect) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(mobileRegionCode, "mobileRegionCode");
        Intrinsics.checkNotNullParameter(goldExchangeRate, "goldExchangeRate");
        Intrinsics.checkNotNullParameter(enableMobileRegister, "enableMobileRegister");
        Intrinsics.checkNotNullParameter(registerMsg, "registerMsg");
        return new AvailableCountry(countryCode, countryName, mobileRegionCode, goldExchangeRate, enableMobileRegister, registerMsg, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableCountry)) {
            return false;
        }
        AvailableCountry availableCountry = (AvailableCountry) other;
        return Intrinsics.areEqual(this.countryCode, availableCountry.countryCode) && Intrinsics.areEqual(this.countryName, availableCountry.countryName) && Intrinsics.areEqual(this.mobileRegionCode, availableCountry.mobileRegionCode) && Intrinsics.areEqual(this.goldExchangeRate, availableCountry.goldExchangeRate) && Intrinsics.areEqual(this.enableMobileRegister, availableCountry.enableMobileRegister) && Intrinsics.areEqual(this.registerMsg, availableCountry.registerMsg) && this.isSelect == availableCountry.isSelect;
    }

    public int hashCode() {
        return (((((((((((this.countryCode.hashCode() * 31) + this.countryName.hashCode()) * 31) + this.mobileRegionCode.hashCode()) * 31) + this.goldExchangeRate.hashCode()) * 31) + this.enableMobileRegister.hashCode()) * 31) + this.registerMsg.hashCode()) * 31) + IL1Iii.IL1Iii(this.isSelect);
    }

    @NotNull
    public String toString() {
        return "AvailableCountry(countryCode=" + this.countryCode + ", countryName=" + this.countryName + ", mobileRegionCode=" + this.mobileRegionCode + ", goldExchangeRate=" + this.goldExchangeRate + ", enableMobileRegister=" + this.enableMobileRegister + ", registerMsg=" + this.registerMsg + ", isSelect=" + this.isSelect + ")";
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getCountryName() {
        return this.countryName;
    }

    @NotNull
    public final String getEnableMobileRegister() {
        return this.enableMobileRegister;
    }

    @NotNull
    public final String getGoldExchangeRate() {
        return this.goldExchangeRate;
    }

    @NotNull
    public final String getMobileRegionCode() {
        return this.mobileRegionCode;
    }

    @NotNull
    public final String getRegisterMsg() {
        return this.registerMsg;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setCountryName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryName = str;
    }

    public final void setEnableMobileRegister(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enableMobileRegister = str;
    }

    public final void setGoldExchangeRate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.goldExchangeRate = str;
    }

    public final void setMobileRegionCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mobileRegionCode = str;
    }

    public final void setRegisterMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.registerMsg = str;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public /* synthetic */ AvailableCountry(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? false : z);
    }
}
