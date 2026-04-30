package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzpz implements zzpd<zzqa, zzqa> {
    private static final zzpz zza = new zzpz();

    private zzpz() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzqa> zza() {
        return zzqa.class;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final /* synthetic */ zzqa zza(zzoz<zzqa> zzozVar) throws GeneralSecurityException {
        if (zzozVar == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (zzozVar.zzb() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator<List<zzpb<zzqa>>> it = zzozVar.zzd().iterator();
        while (it.hasNext()) {
            Iterator<zzpb<zzqa>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().zzd();
            }
        }
        return new zzqc(zzozVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzqa> zzb() {
        return zzqa.class;
    }

    public static void zzc() throws GeneralSecurityException {
        zzoc.zza().zza(zza);
    }
}
