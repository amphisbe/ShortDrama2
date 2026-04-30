package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzbhq extends zzbia {
    static final int zza;
    static final int zzb;
    private static final int zzc;
    private final String zzd;
    private final List zze = new ArrayList();
    private final List zzf = new ArrayList();
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;

    @Override // com.google.android.gms.internal.ads.zzbib
    public final String zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbib
    public final List zzc() {
        return this.zzf;
    }

    public final List zzd() {
        return this.zze;
    }

    public final int zze() {
        return this.zzg;
    }

    public final int zzf() {
        return this.zzh;
    }

    public final int zzg() {
        return this.zzi;
    }

    public final int zzh() {
        return this.zzj;
    }

    public final int zzi() {
        return this.zzk;
    }

    static {
        int iRgb = Color.rgb(12, 174, 206);
        zzc = iRgb;
        zza = Color.rgb(204, 204, 204);
        zzb = iRgb;
    }

    public zzbhq(String str, List list, Integer num, Integer num2, Integer num3, int i, int i2, boolean z) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        this.zzd = str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzbht zzbhtVar = (zzbht) list.get(i3);
            this.zze.add(zzbhtVar);
            this.zzf.add(zzbhtVar);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = zza;
        }
        this.zzg = iIntValue;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = zzb;
        }
        this.zzh = iIntValue2;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 12;
        }
        this.zzi = iIntValue3;
        this.zzj = i;
        this.zzk = i2;
    }
}
