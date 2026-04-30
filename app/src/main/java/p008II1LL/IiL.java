package p008II1LL;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import com.google.firebase.dynamiclinks.internal.ShortDynamicLinkImpl;

/* JADX INFO: renamed from: II丨丨1LL.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface IiL extends IInterface {

    /* JADX INFO: renamed from: II丨丨1LL.I丨iL$IL1Iii */
    public static abstract class IL1Iii extends Binder implements IiL {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
                return true;
            }
            if (i == 1) {
                mo267IiL((Status) ILil.ILil(parcel, Status.CREATOR), (DynamicLinkData) ILil.ILil(parcel, DynamicLinkData.CREATOR));
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                mo268L11I((Status) ILil.ILil(parcel, Status.CREATOR), (ShortDynamicLinkImpl) ILil.ILil(parcel, ShortDynamicLinkImpl.CREATOR));
            }
            return true;
        }

        public IL1Iii() {
            attachInterface(this, "com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    void mo267IiL(Status status, DynamicLinkData dynamicLinkData) throws RemoteException;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    void mo268L11I(Status status, ShortDynamicLinkImpl shortDynamicLinkImpl) throws RemoteException;

    /* JADX INFO: renamed from: II丨丨1LL.I丨iL$ILil */
    public static class ILil {
        public static Object ILil(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }
}
