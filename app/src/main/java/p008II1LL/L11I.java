package p008II1LL;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: renamed from: II丨丨1LL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface L11I extends IInterface {

    /* JADX INFO: renamed from: II丨丨1LL.L丨1丨1丨I$IL1Iii */
    public static abstract class IL1Iii extends Binder implements L11I {

        /* JADX INFO: renamed from: II丨丨1LL.L丨1丨1丨I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C0004IL1Iii implements L11I {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public IBinder f190ill;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f190ill;
            }

            public C0004IL1Iii(IBinder iBinder) {
                this.f190ill = iBinder;
            }

            @Override // p008II1LL.L11I
            /* JADX INFO: renamed from: iI丨LLL1 */
            public void mo269iILLL1(IiL iiL, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                    parcelObtain.writeStrongInterface(iiL);
                    ILil.ILil(parcelObtain, bundle, 0);
                    this.f190ill.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p008II1LL.L11I
            /* JADX INFO: renamed from: 丨il */
            public void mo270il(IiL iiL, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                    parcelObtain.writeStrongInterface(iiL);
                    parcelObtain.writeString(str);
                    this.f190ill.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static L11I m271Ll1(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof L11I)) ? new C0004IL1Iii(iBinder) : (L11I) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL.L丨1丨1丨I$ILil */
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

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    void mo269iILLL1(IiL iiL, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    void mo270il(IiL iiL, String str) throws RemoteException;
}
