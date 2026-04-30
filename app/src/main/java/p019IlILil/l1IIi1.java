package p019IlILil;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: IlIL丨il.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class l1IIi1 extends IL1Iii implements iILLl {
    public l1IIi1(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019IlILil.iILLl
    public final void I1I(Bundle bundle, LIll lIll) {
        Parcel parcelM990Ll1 = m990Ll1();
        l.I1I(parcelM990Ll1, bundle);
        parcelM990Ll1.writeStrongBinder(lIll);
        m991lIiI(2, parcelM990Ll1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019IlILil.iILLl
    public final void IL1Iii(Bundle bundle, InterfaceC0021 interfaceC0021) {
        Parcel parcelM990Ll1 = m990Ll1();
        l.I1I(parcelM990Ll1, bundle);
        parcelM990Ll1.writeStrongBinder(interfaceC0021);
        m991lIiI(3, parcelM990Ll1);
    }
}
