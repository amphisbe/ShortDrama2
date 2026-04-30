package p019IlILil;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: IlIL丨il.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class L1l extends I11L implements iILLl {
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static iILLl m998Ll1(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
        return iInterfaceQueryLocalInterface instanceof iILLl ? (iILLl) iInterfaceQueryLocalInterface : new l1IIi1(iBinder);
    }
}
