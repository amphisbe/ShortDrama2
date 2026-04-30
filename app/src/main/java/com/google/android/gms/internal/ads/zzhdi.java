package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class zzhdi {
    final zzhdh zza;
    final long[] zzb;

    public zzhdi(zzhdh zzhdhVar, long[] jArr) {
        this.zza = zzhdhVar;
        this.zzb = jArr;
    }

    public static /* synthetic */ zzhdi zza(zzhdi zzhdiVar, zzhdg zzhdgVar) {
        zzb(zzhdiVar, zzhdgVar);
        return zzhdiVar;
    }

    public zzhdi() {
        this(new zzhdh(), new long[10]);
    }

    private static zzhdi zzb(zzhdi zzhdiVar, zzhdg zzhdgVar) {
        zzhdh zzhdhVar = zzhdgVar.zza;
        zzhdh zzhdhVar2 = zzhdiVar.zza;
        long[] jArr = zzhdhVar2.zza;
        long[] jArr2 = zzhdhVar.zza;
        long[] jArr3 = zzhdgVar.zzb;
        zzhdq.zze(jArr, jArr2, jArr3);
        long[] jArr4 = zzhdhVar2.zzb;
        long[] jArr5 = zzhdhVar.zzb;
        long[] jArr6 = zzhdhVar.zzc;
        zzhdq.zze(jArr4, jArr5, jArr6);
        zzhdq.zze(zzhdhVar2.zzc, jArr6, jArr3);
        zzhdq.zze(zzhdiVar.zzb, jArr2, jArr5);
        return zzhdiVar;
    }

    public zzhdi(zzhdg zzhdgVar) {
        this();
        zzb(this, zzhdgVar);
    }
}
