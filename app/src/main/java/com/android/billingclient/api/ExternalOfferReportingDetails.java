package com.android.billingclient.api;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@zzh
public final class ExternalOfferReportingDetails {
    private final String externalTransactionToken;

    @NonNull
    public String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public ExternalOfferReportingDetails(String str) throws JSONException {
        this.externalTransactionToken = new JSONObject(str).optString("externalTransactionToken");
    }
}
