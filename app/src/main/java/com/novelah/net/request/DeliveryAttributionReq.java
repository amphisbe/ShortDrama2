package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/net/request/DeliveryAttributionReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "af_id", "", "contentObj", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "getAf_id", "()Ljava/lang/String;", "setAf_id", "(Ljava/lang/String;)V", "getContentObj", "()Lorg/json/JSONObject;", "setContentObj", "(Lorg/json/JSONObject;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeliveryAttributionReq extends BaseRequest {

    @NotNull
    private String af_id;

    @NotNull
    private JSONObject contentObj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryAttributionReq(@NotNull String af_id, @NotNull JSONObject contentObj) {
        super("deliveryAttribution", "1.0");
        Intrinsics.checkNotNullParameter(af_id, "af_id");
        Intrinsics.checkNotNullParameter(contentObj, "contentObj");
        this.af_id = af_id;
        this.contentObj = contentObj;
    }

    @NotNull
    public final String getAf_id() {
        return this.af_id;
    }

    @NotNull
    public final JSONObject getContentObj() {
        return this.contentObj;
    }

    public final void setAf_id(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.af_id = str;
    }

    public final void setContentObj(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.contentObj = jSONObject;
    }
}
