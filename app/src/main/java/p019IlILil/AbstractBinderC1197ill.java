package p019IlILil;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: IlIL丨il.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractBinderC1197ill extends I11L implements InterfaceC0021 {
    @Override // p019IlILil.I11L
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 2) {
            return false;
        }
        Bundle bundle = (Bundle) l.IL1Iii(parcel, Bundle.CREATOR);
        l.ILil(parcel);
        b(bundle);
        return true;
    }

    public AbstractBinderC1197ill() {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
    }
}
