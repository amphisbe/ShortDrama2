package p019IlILil;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: IlIL丨il.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractBinderC0020 extends I11L implements llI {
    @Override // p019IlILil.I11L
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            Bundle bundle = (Bundle) l.IL1Iii(parcel, Bundle.CREATOR);
            l.ILil(parcel);
            e(bundle);
            return true;
        }
        if (i == 3) {
            Bundle bundle2 = (Bundle) l.IL1Iii(parcel, Bundle.CREATOR);
            l.ILil(parcel);
            c(bundle2);
            return true;
        }
        if (i == 4) {
            Bundle bundle3 = (Bundle) l.IL1Iii(parcel, Bundle.CREATOR);
            l.ILil(parcel);
            d(bundle3);
            return true;
        }
        if (i != 5) {
            return false;
        }
        Bundle bundle4 = (Bundle) l.IL1Iii(parcel, Bundle.CREATOR);
        l.ILil(parcel);
        b(bundle4);
        return true;
    }

    public AbstractBinderC0020() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }
}
