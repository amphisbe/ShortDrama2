package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzlp implements zzml {
    private static final zzlv zza = new zzln();
    private final zzlv zzb;

    public zzlp() {
        zzlv zzlvVar;
        zzkl zzklVarZza = zzkl.zza();
        try {
            zzlvVar = (zzlv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            zzlvVar = zza;
        }
        zzlo zzloVar = new zzlo(zzklVarZza, zzlvVar);
        byte[] bArr = zzla.zzb;
        this.zzb = zzloVar;
    }

    private static boolean zzb(zzlu zzluVar) {
        if (zzluVar.zzc() - 1 != 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzml
    public final zzmk zza(Class cls) {
        zzmm.zzs(cls);
        zzlu zzluVarZzb = this.zzb.zzb(cls);
        if (zzluVarZzb.zzb()) {
            if (zzks.class.isAssignableFrom(cls)) {
                return zzmb.zzc(zzmm.zzn(), zzkg.zzb(), zzluVarZzb.zza());
            }
            return zzmb.zzc(zzmm.zzm(), zzkg.zza(), zzluVarZzb.zza());
        }
        zzke zzkeVarZzb = null;
        if (zzks.class.isAssignableFrom(cls)) {
            zzmd zzmdVarZzb = zzme.zzb();
            zzlk zzlkVarZzb = zzll.zzb();
            zznb zznbVarZzn = zzmm.zzn();
            if (zzb(zzluVarZzb)) {
                zzkeVarZzb = zzkg.zzb();
            }
            return zzma.zzm(cls, zzluVarZzb, zzmdVarZzb, zzlkVarZzb, zznbVarZzn, zzkeVarZzb, zzlt.zzb());
        }
        zzke zzkeVarZza = null;
        zzmd zzmdVarZza = zzme.zza();
        zzlk zzlkVarZza = zzll.zza();
        zznb zznbVarZzm = zzmm.zzm();
        if (zzb(zzluVarZzb)) {
            zzkeVarZza = zzkg.zza();
        }
        return zzma.zzm(cls, zzluVarZzb, zzmdVarZza, zzlkVarZza, zznbVarZzm, zzkeVarZza, zzlt.zza());
    }
}
