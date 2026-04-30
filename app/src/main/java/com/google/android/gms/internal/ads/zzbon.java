package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class zzbon extends zzbam implements zzboo {
    @Override // com.google.android.gms.internal.ads.zzbam
    public final boolean zzdi(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            parcel.readInt();
            zzban.zzh(parcel);
        }
        parcel2.writeNoException();
        return true;
    }

    public zzbon() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }
}
