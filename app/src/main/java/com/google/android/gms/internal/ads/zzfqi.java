package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.smartdigimkt.f3.b;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class zzfqi {
    private final String zza;
    private zzfrk zzb;
    private long zzc;
    private int zzd;

    public void zza() {
    }

    public void zzk(zzfoy zzfoyVar, zzfow zzfowVar) {
        zzl(zzfoyVar, zzfowVar, null);
    }

    public void zzb() {
        this.zzb.clear();
    }

    public final void zzc(WebView webView) {
        this.zzb = new zzfrk(webView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zzd() {
        return (WebView) this.zzb.get();
    }

    public final boolean zze() {
        return this.zzb.get() != 0;
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzfpz.zza().zze(zzd(), this.zza, str);
        }
    }

    public final void zzi(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzfpz.zza().zze(zzd(), this.zza, str);
    }

    public final void zzn(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfqo.zzc(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        zzfpz.zza().zzi(zzd(), jSONObject);
    }

    public zzfqi(String str) {
        zzp();
        this.zza = str;
        this.zzb = new zzfrk(null);
    }

    public final void zzf(boolean z) {
        String str;
        if (zze()) {
            if (true != z) {
                str = "backgrounded";
            } else {
                str = "foregrounded";
            }
            zzfpz.zza().zzf(zzd(), this.zza, str);
        }
    }

    public final void zzg(boolean z) {
        String str;
        if (zze()) {
            if (true != z) {
                str = "unlocked";
            } else {
                str = "locked";
            }
            zzfpz.zza().zzg(zzd(), this.zza, str);
        }
    }

    public final void zzj(zzfov zzfovVar) {
        zzfpz.zza().zzb(zzd(), this.zza, zzfovVar.zzb());
    }

    public final void zzl(zzfoy zzfoyVar, zzfow zzfowVar, JSONObject jSONObject) {
        String strZzh = zzfoyVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfqo.zzc(jSONObject2, "environment", "app");
        zzfqo.zzc(jSONObject2, "adSessionType", zzfowVar.zzi());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("; ");
        sb.append(str2);
        zzfqo.zzc(jSONObject3, "deviceType", sb.toString());
        zzfqo.zzc(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfqo.zzc(jSONObject3, "os", "Android");
        zzfqo.zzc(jSONObject2, "deviceInfo", jSONObject3);
        zzfqo.zzc(jSONObject2, "deviceCategory", zzfqn.zzb().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfqo.zzc(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfqo.zzc(jSONObject4, "partnerName", zzfowVar.zzc().zzb());
        zzfqo.zzc(jSONObject4, "partnerVersion", zzfowVar.zzc().zzc());
        zzfqo.zzc(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfqo.zzc(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        zzfqo.zzc(jSONObject5, b.u, zzfpx.zza().zzb().getApplicationContext().getPackageName());
        zzfqo.zzc(jSONObject2, "app", jSONObject5);
        if (zzfowVar.zzg() != null) {
            zzfqo.zzc(jSONObject2, "contentUrl", zzfowVar.zzg());
        }
        if (zzfowVar.zzh() != null) {
            zzfqo.zzc(jSONObject2, "customReferenceData", zzfowVar.zzh());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzfowVar.zzd().iterator();
        if (!it.hasNext()) {
            zzfpz.zza().zzc(zzd(), strZzh, jSONObject2, jSONObject6, jSONObject);
        } else {
            throw null;
        }
    }

    public final void zzm() {
        zzfpz.zza().zzd(zzd(), this.zza);
    }

    public final void zzo(float f) {
        zzfpz.zza().zzh(zzd(), this.zza, f);
    }

    public final void zzp() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }
}
