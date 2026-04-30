package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class zzhxd extends IOException {
    private boolean zza;

    public zzhxd(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public final void zza() {
        this.zza = true;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public zzhxd(String str) {
        super(str);
    }

    public zzhxd(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
    }
}
