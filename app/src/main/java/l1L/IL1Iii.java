package l1L;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p061Li1IL1.I1I;
import p061Li1IL1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface IL1Iii extends IInterface {

    /* JADX INFO: renamed from: l1L.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static abstract class AbstractBinderC1089IL1Iii extends ILil implements IL1Iii {

        /* JADX INFO: renamed from: l1L.IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C1090IL1Iii extends p061Li1IL1.IL1Iii implements IL1Iii {
            public C1090IL1Iii(IBinder iBinder) {
                super(iBinder);
            }

            @Override // l1L.IL1Iii
            public final Bundle c(Bundle bundle) {
                Parcel parcelM2301Ll1 = m2301Ll1();
                I1I.ILil(parcelM2301Ll1, bundle);
                Parcel parcelM2302lIiI = m2302lIiI(parcelM2301Ll1);
                Bundle bundle2 = (Bundle) I1I.IL1Iii(parcelM2302lIiI, Bundle.CREATOR);
                parcelM2302lIiI.recycle();
                return bundle2;
            }
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static IL1Iii m12843Ll1(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof IL1Iii ? (IL1Iii) iInterfaceQueryLocalInterface : new C1090IL1Iii(iBinder);
        }
    }

    Bundle c(Bundle bundle) throws RemoteException;
}
