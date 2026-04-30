package com.google.android.gms.internal.auth;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public interface zzm extends IInterface {
    void zzb(Status status, @Nullable AccountChangeEventsResponse accountChangeEventsResponse) throws RemoteException;
}
