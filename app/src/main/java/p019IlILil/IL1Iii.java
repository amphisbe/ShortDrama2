package p019IlILil;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii implements IInterface {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final IBinder f582ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f583;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f582ill;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m991lIiI(int i, Parcel parcel) {
        try {
            this.f582ill.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public IL1Iii(IBinder iBinder, String str) {
        this.f582ill = iBinder;
        this.f583 = str;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Parcel m990Ll1() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f583);
        return parcelObtain;
    }
}
