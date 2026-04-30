package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class zzkn extends zzkm implements zzly {
    @Override // com.google.android.recaptcha.internal.zzkm, com.google.android.recaptcha.internal.zzlw
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzko zzk() {
        if (!((zzko) this.zza).zzI()) {
            return (zzko) this.zza;
        }
        ((zzko) this.zza).zzb.zzg();
        return (zzko) super.zzk();
    }

    public zzkn(zzko zzkoVar) {
        super(zzkoVar);
    }

    @Override // com.google.android.recaptcha.internal.zzkm
    public final void zzn() {
        super.zzn();
        if (((zzko) this.zza).zzb != zzki.zzd()) {
            zzko zzkoVar = (zzko) this.zza;
            zzkoVar.zzb = zzkoVar.zzb.clone();
        }
    }
}
