package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b \u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019¨\u0006."}, d2 = {"Lcom/novelah/net/request/AdRewardCallbackReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "returnJson", "Lorg/json/JSONObject;", "currency", "", "publisherRevenue", "networkName", "adCode", "adPositionClass", "adgroupName", "adunitId", "impressionId", "playletId", "", "adType", "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getReturnJson", "()Lorg/json/JSONObject;", "setReturnJson", "(Lorg/json/JSONObject;)V", "getCurrency", "()Ljava/lang/String;", "setCurrency", "(Ljava/lang/String;)V", "getPublisherRevenue", "setPublisherRevenue", "getNetworkName", "setNetworkName", "getAdCode", "setAdCode", "getAdPositionClass", "setAdPositionClass", "getAdgroupName", "setAdgroupName", "getAdunitId", "setAdunitId", "getImpressionId", "setImpressionId", "getPlayletId", "()J", "setPlayletId", "(J)V", "getAdType", "setAdType", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdRewardCallbackReq extends BaseRequest {

    @NotNull
    private String adCode;

    @NotNull
    private String adPositionClass;

    @NotNull
    private String adType;

    @NotNull
    private String adgroupName;

    @NotNull
    private String adunitId;

    @NotNull
    private String currency;

    @NotNull
    private String impressionId;

    @NotNull
    private String networkName;
    private long playletId;

    @NotNull
    private String publisherRevenue;

    @Nullable
    private JSONObject returnJson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRewardCallbackReq(@Nullable JSONObject jSONObject, @NotNull String currency, @NotNull String publisherRevenue, @NotNull String networkName, @NotNull String adCode, @NotNull String adPositionClass, @NotNull String adgroupName, @NotNull String adunitId, @NotNull String impressionId, long j, @NotNull String adType) {
        super("adRewardCallback", "1.0");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(publisherRevenue, "publisherRevenue");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        Intrinsics.checkNotNullParameter(adCode, "adCode");
        Intrinsics.checkNotNullParameter(adPositionClass, "adPositionClass");
        Intrinsics.checkNotNullParameter(adgroupName, "adgroupName");
        Intrinsics.checkNotNullParameter(adunitId, "adunitId");
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.returnJson = jSONObject;
        this.currency = currency;
        this.publisherRevenue = publisherRevenue;
        this.networkName = networkName;
        this.adCode = adCode;
        this.adPositionClass = adPositionClass;
        this.adgroupName = adgroupName;
        this.adunitId = adunitId;
        this.impressionId = impressionId;
        this.playletId = j;
        this.adType = adType;
    }

    @NotNull
    public final String getAdCode() {
        return this.adCode;
    }

    @NotNull
    public final String getAdPositionClass() {
        return this.adPositionClass;
    }

    @NotNull
    public final String getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getAdgroupName() {
        return this.adgroupName;
    }

    @NotNull
    public final String getAdunitId() {
        return this.adunitId;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getImpressionId() {
        return this.impressionId;
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @NotNull
    public final String getPublisherRevenue() {
        return this.publisherRevenue;
    }

    @Nullable
    public final JSONObject getReturnJson() {
        return this.returnJson;
    }

    public final void setAdCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adCode = str;
    }

    public final void setAdPositionClass(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adPositionClass = str;
    }

    public final void setAdType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adType = str;
    }

    public final void setAdgroupName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adgroupName = str;
    }

    public final void setAdunitId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adunitId = str;
    }

    public final void setCurrency(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currency = str;
    }

    public final void setImpressionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.impressionId = str;
    }

    public final void setNetworkName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.networkName = str;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setPublisherRevenue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publisherRevenue = str;
    }

    public final void setReturnJson(@Nullable JSONObject jSONObject) {
        this.returnJson = jSONObject;
    }
}
