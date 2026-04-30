package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.internal.ads.zzbxj;
import com.google.android.gms.internal.ads.zzeax;
import com.google.android.gms.internal.ads.zzeck;
import com.google.android.gms.internal.ads.zzgtq;
import com.google.android.gms.internal.ads.zzgui;
import com.google.common.util.concurrent.lL;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzbh implements zzgtq {
    private final Executor zza;
    private final zzeax zzb;

    public zzbh(Executor executor, zzeax zzeaxVar) {
        this.zza = executor;
        this.zzb = zzeaxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* bridge */ /* synthetic */ lL zza(Object obj) throws Exception {
        final zzbxj zzbxjVar = (zzbxj) obj;
        return zzgui.zzj(this.zzb.zza(zzbxjVar), new zzgtq() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbg
            @Override // com.google.android.gms.internal.ads.zzgtq
            public final /* synthetic */ lL zza(Object obj2) {
                zzeck zzeckVar = (zzeck) obj2;
                zzbj zzbjVar = new zzbj(new JsonReader(new InputStreamReader(zzeckVar.zza())), zzeckVar.zzb());
                zzbxj zzbxjVar2 = zzbxjVar;
                try {
                    zzbjVar.zzb = com.google.android.gms.ads.internal.client.zzbb.zza().zzm(zzbxjVar2.zza).toString();
                } catch (JSONException unused) {
                    zzbjVar.zzb = JsonUtils.EMPTY_JSON;
                }
                Bundle bundle = zzbxjVar2.zzn;
                if (!bundle.isEmpty()) {
                    try {
                        zzbjVar.zzc = com.google.android.gms.ads.internal.client.zzbb.zza().zzm(bundle).toString();
                    } catch (JSONException unused2) {
                    }
                }
                return zzgui.zza(zzbjVar);
            }
        }, this.zza);
    }
}
