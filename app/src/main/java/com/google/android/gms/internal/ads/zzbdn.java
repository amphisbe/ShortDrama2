package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzbdn implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzbdf zza;
    final /* synthetic */ zzcca zzb;
    final /* synthetic */ zzbdp zzc;

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }

    public zzbdn(zzbdp zzbdpVar, zzbdf zzbdfVar, zzcca zzccaVar) {
        this.zza = zzbdfVar;
        this.zzb = zzccaVar;
        Objects.requireNonNull(zzbdpVar);
        this.zzc = zzbdpVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle bundle) {
        zzbdp zzbdpVar = this.zzc;
        synchronized (zzbdpVar.zzf()) {
            try {
                if (zzbdpVar.zzd()) {
                    return;
                }
                zzbdpVar.zze(true);
                final zzbde zzbdeVarZzc = zzbdpVar.zzc();
                if (zzbdeVarZzc == null) {
                    return;
                }
                zzgus zzgusVar = zzcbv.zza;
                final zzbdf zzbdfVar = this.zza;
                final zzcca zzccaVar = this.zzb;
                final com.google.common.util.concurrent.lL lLVarZza = zzgusVar.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbdm
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcca zzccaVar2 = zzccaVar;
                        zzbde zzbdeVar = zzbdeVarZzc;
                        zzbdn zzbdnVar = this.zza;
                        try {
                            zzbdh zzbdhVarZzq = zzbdeVar.zzq();
                            boolean zZzp = zzbdeVar.zzp();
                            zzbdf zzbdfVar2 = zzbdfVar;
                            zzbdc zzbdcVarZzf = zZzp ? zzbdhVarZzq.zzf(zzbdfVar2) : zzbdhVarZzq.zze(zzbdfVar2);
                            if (!zzbdcVarZzf.zza()) {
                                zzccaVar2.zzd(new RuntimeException("No entry contents."));
                                zzbdnVar.zzc.zzb();
                                return;
                            }
                            zzbdk zzbdkVar = new zzbdk(zzbdnVar, zzbdcVarZzf.zzb(), 1);
                            int i = zzbdkVar.read();
                            if (i == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            zzbdkVar.unread(i);
                            zzccaVar2.zzc(zzbdr.zza(zzbdkVar, zzbdcVarZzf.zzd(), zzbdcVarZzf.zzg(), zzbdcVarZzf.zzf(), zzbdcVarZzf.zze()));
                        } catch (RemoteException e) {
                            e = e;
                            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", e);
                            zzccaVar2.zzd(e);
                            zzbdnVar.zzc.zzb();
                        } catch (IOException e2) {
                            e = e2;
                            int i22 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", e);
                            zzccaVar2.zzd(e);
                            zzbdnVar.zzc.zzb();
                        }
                    }
                });
                zzccaVar.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbdl
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        if (zzccaVar.isCancelled()) {
                            lLVarZza.cancel(true);
                        }
                    }
                }, zzcbv.zzg);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
