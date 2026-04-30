package p061Li1IL1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii implements IInterface {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final IBinder f1743ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f1744 = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1743ill;
    }

    public IL1Iii(IBinder iBinder) {
        this.f1743ill = iBinder;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Parcel m2301Ll1() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f1744);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final Parcel m2302lIiI(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f1743ill.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }
}
