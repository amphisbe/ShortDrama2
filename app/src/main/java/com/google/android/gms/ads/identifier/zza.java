package com.google.android.gms.ads.identifier;

import android.net.Uri;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zza extends Thread {
    private final /* synthetic */ Map zzl;

    public zza(AdvertisingIdClient advertisingIdClient, Map map) {
        this.zzl = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzc();
        Map map = this.zzl;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string = builderBuildUpon.build().toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            try {
                int iHttpUrlConnectionGetResponseCode = AdMobNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                if (iHttpUrlConnectionGetResponseCode < 200 || iHttpUrlConnectionGetResponseCode >= 300) {
                    new StringBuilder(String.valueOf(string).length() + 65);
                }
            } finally {
                AdMobNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            }
        } catch (IOException e) {
            e = e;
            new StringBuilder(String.valueOf(string).length() + 27 + String.valueOf(e.getMessage()).length());
        } catch (IndexOutOfBoundsException e2) {
            new StringBuilder(String.valueOf(string).length() + 32 + String.valueOf(e2.getMessage()).length());
        } catch (RuntimeException e3) {
            e = e3;
            new StringBuilder(String.valueOf(string).length() + 27 + String.valueOf(e.getMessage()).length());
        }
    }
}
