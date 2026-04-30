package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zbo extends com.google.android.gms.internal.p084authapi.zbb implements zbp {
    @Override // com.google.android.gms.internal.p084authapi.zbb
    public final boolean zba(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zbc();
        } else {
            if (i != 2) {
                return false;
            }
            zbb();
        }
        return true;
    }

    public zbo() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }
}
