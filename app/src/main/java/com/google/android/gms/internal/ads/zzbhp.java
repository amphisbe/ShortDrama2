package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzbhp extends zzbal implements IInterface {
    public zzbhp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
    }

    public final void zze(zzbwl zzbwlVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzban.zze(parcelZza, zzbwlVar);
        zzdf(1, parcelZza);
    }
}
