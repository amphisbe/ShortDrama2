package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zznm {
    private ArrayList<zznp> zza = new ArrayList<>();
    private zzng zzb = zzng.zza;
    private Integer zzc = null;

    public final zznm zza(zzbr zzbrVar, int i, String str, String str2) {
        ArrayList<zznp> arrayList = this.zza;
        if (arrayList == null) {
            throw new IllegalStateException("addEntry cannot be called after build()");
        }
        arrayList.add(new zznp(zzbrVar, i, str, str2));
        return this;
    }

    public final zznm zza(zzng zzngVar) {
        if (this.zza != null) {
            this.zzb = zzngVar;
            return this;
        }
        throw new IllegalStateException("setAnnotations cannot be called after build()");
    }

    public final zznm zza(int i) {
        if (this.zza != null) {
            this.zzc = Integer.valueOf(i);
            return this;
        }
        throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
    }

    public final zznn zza() throws GeneralSecurityException {
        if (this.zza != null) {
            Integer num = this.zzc;
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList<zznp> arrayList = this.zza;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    zznp zznpVar = arrayList.get(i);
                    i++;
                    if (zznpVar.zza() == iIntValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            zznn zznnVar = new zznn(this.zzb, Collections.unmodifiableList(this.zza), this.zzc);
            this.zza = null;
            return zznnVar;
        }
        throw new IllegalStateException("cannot call build() twice");
    }
}
