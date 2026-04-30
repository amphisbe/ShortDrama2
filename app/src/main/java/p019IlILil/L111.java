package p019IlILil;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: IlIL丨il.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class L111 extends I11L implements InterfaceC1200LLlI1 {
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static InterfaceC1200LLlI1 m995Ll1(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC1200LLlI1 ? (InterfaceC1200LLlI1) iInterfaceQueryLocalInterface : new LL1IL(iBinder);
    }
}
