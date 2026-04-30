package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import com.tapjoy.TJAdUnitConstants;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfpe implements WebViewCompat.WebMessageListener {
    final /* synthetic */ zzfpg zza;

    public zzfpe(zzfpg zzfpgVar) {
        Objects.requireNonNull(zzfpgVar);
        this.zza = zzfpgVar;
    }

    @Override // androidx.webkit.WebViewCompat.WebMessageListener
    public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        try {
            JSONObject jSONObject = new JSONObject(webMessageCompat.getData());
            String string = jSONObject.getString(TJAdUnitConstants.String.METHOD);
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (!string.equals("startSession")) {
                if (!string.equals("finishSession")) {
                    zzfor.zza.getClass();
                    return;
                } else {
                    this.zza.zzg(string2);
                    return;
                }
            }
            this.zza.zzf(string2);
        } catch (JSONException e) {
            zzfqp.zza("Error parsing JS message in JavaScriptSessionService.", e);
        }
    }
}
