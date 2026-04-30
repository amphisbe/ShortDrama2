package I1iIl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public interface IL1Iii extends IInterface {

    /* JADX INFO: renamed from: I1iIl.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0002IL1Iii extends Binder implements IL1Iii {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.snail.antifake.IEmulatorCheck");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.snail.antifake.IEmulatorCheck");
                return true;
            }
            if (i == 1) {
                boolean zILil = ILil();
                parcel2.writeNoException();
                parcel2.writeInt(zILil ? 1 : 0);
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ILL();
                parcel2.writeNoException();
            }
            return true;
        }

        public AbstractBinderC0002IL1Iii() {
            attachInterface(this, "com.snail.antifake.IEmulatorCheck");
        }
    }

    void ILL() throws RemoteException;

    boolean ILil() throws RemoteException;
}
