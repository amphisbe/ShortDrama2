package p019IlILil;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: IlIL丨il.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IIi extends I11L implements LIll {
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

    public IIi() {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
    }
}
