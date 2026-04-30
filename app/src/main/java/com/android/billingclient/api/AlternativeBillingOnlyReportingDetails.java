package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@zzf
@KeepForSdk
public final class AlternativeBillingOnlyReportingDetails {
    private final String externalTransactionToken;

    @NonNull
    public String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    public AlternativeBillingOnlyReportingDetails(String str) throws JSONException {
        this.externalTransactionToken = new JSONObject(str).optString("externalTransactionToken");
    }
}
