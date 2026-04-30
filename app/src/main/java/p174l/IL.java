package p174l;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: l丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface IL extends IInterface {

    /* JADX INFO: renamed from: l丨.I丨L$IL1Iii */
    public static abstract class IL1Iii extends Binder implements IL {

        /* JADX INFO: renamed from: l丨.I丨L$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C1109IL1Iii implements IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public IBinder f17524ill;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f17524ill;
            }

            public C1109IL1Iii(IBinder iBinder) {
                this.f17524ill = iBinder;
            }

            @Override // p174l.IL
            public int Ilil(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
                    ILil.ILil(parcelObtain, bundle, 0);
                    this.f17524ill.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static IL m13691Ll1(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IL)) ? new C1109IL1Iii(iBinder) : (IL) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: l丨.I丨L$ILil */
    public static class ILil {
        public static void ILil(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }
    }

    int Ilil(Bundle bundle) throws RemoteException;
}
