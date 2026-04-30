package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzsf implements zzst {
    private final zzgmv zza;
    private final zzgmv zzb;

    public zzsf(final int i) {
        zzgmv zzgmvVar = new zzgmv() { // from class: com.google.android.gms.internal.ads.zzse
            @Override // com.google.android.gms.internal.ads.zzgmv
            public final /* synthetic */ Object zza() {
                return new HandlerThread(zzsg.zzt(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            }
        };
        zzgmv zzgmvVar2 = new zzgmv() { // from class: com.google.android.gms.internal.ads.zzsd
            @Override // com.google.android.gms.internal.ads.zzgmv
            public final /* synthetic */ Object zza() {
                return new HandlerThread(zzsg.zzt(i, "ExoPlayer:MediaCodecQueueingThread:"));
            }
        };
        this.zza = zzgmvVar;
        this.zzb = zzgmvVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzst
    public final /* bridge */ /* synthetic */ zzsv zzb(zzss zzssVar) throws IOException {
        throw null;
    }

    public final zzsg zza(zzss zzssVar) throws Exception {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        zzsg zzsgVar;
        zzsy zzsyVar = zzssVar.zza;
        String str = zzsyVar.zza;
        zzsg zzsgVar2 = null;
        try {
            StringBuilder sb = new StringBuilder(str.length() + 12);
            sb.append("createCodec:");
            sb.append(str);
            Trace.beginSection(sb.toString());
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                zzsgVar = new zzsg(mediaCodecCreateByCodecName, (HandlerThread) this.zza.zza(), new zzsj(mediaCodecCreateByCodecName, (HandlerThread) this.zzb.zza()), zzssVar.zzf, null);
            } catch (Exception e) {
                exc = e;
            }
        } catch (Exception e2) {
            exc = e2;
            mediaCodecCreateByCodecName = null;
        }
        try {
            Trace.endSection();
            Surface surface = zzssVar.zzd;
            int i = 0;
            if (surface == null && zzsyVar.zzh && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            }
            zzsgVar.zzq(zzssVar.zzb, surface, null, i);
            return zzsgVar;
        } catch (Exception e3) {
            exc = e3;
            zzsgVar2 = zzsgVar;
            if (zzsgVar2 != null) {
                zzsgVar2.zzk();
                throw exc;
            }
            if (mediaCodecCreateByCodecName == null) {
                throw exc;
            }
            mediaCodecCreateByCodecName.release();
            throw exc;
        }
    }
}
