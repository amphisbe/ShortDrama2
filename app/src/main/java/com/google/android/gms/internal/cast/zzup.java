package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzup implements zzvj {
    private static final zzuv zza = new zzun();
    private final zzuv zzb;

    public zzup() {
        zzuv zzuvVar;
        zztl zztlVarZza = zztl.zza();
        try {
            zzuvVar = (zzuv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            zzuvVar = zza;
        }
        zzuo zzuoVar = new zzuo(zztlVarZza, zzuvVar);
        byte[] bArr = zzty.zzd;
        this.zzb = zzuoVar;
    }

    private static boolean zzb(zzuu zzuuVar) {
        if (zzuuVar.zzc() - 1 != 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzvj
    public final zzvi zza(Class cls) {
        zzvk.zzp(cls);
        zzuu zzuuVarZzb = this.zzb.zzb(cls);
        if (zzuuVarZzb.zzb()) {
            if (zztp.class.isAssignableFrom(cls)) {
                return zzvb.zzi(zzvk.zzn(), zzth.zzb(), zzuuVarZzb.zza());
            }
            return zzvb.zzi(zzvk.zzm(), zzth.zza(), zzuuVarZzb.zza());
        }
        if (zztp.class.isAssignableFrom(cls)) {
            if (zzb(zzuuVarZzb)) {
                return zzva.zzi(cls, zzuuVarZzb, zzvd.zzb(), zzul.zzd(), zzvk.zzn(), zzth.zzb(), zzut.zzb());
            }
            return zzva.zzi(cls, zzuuVarZzb, zzvd.zzb(), zzul.zzd(), zzvk.zzn(), null, zzut.zzb());
        }
        if (zzb(zzuuVarZzb)) {
            return zzva.zzi(cls, zzuuVarZzb, zzvd.zza(), zzul.zzc(), zzvk.zzm(), zzth.zza(), zzut.zza());
        }
        return zzva.zzi(cls, zzuuVarZzb, zzvd.zza(), zzul.zzc(), zzvk.zzm(), null, zzut.zza());
    }
}
