package p019IlILil;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LL1IL extends IL1Iii implements InterfaceC1200LLlI1 {
    public LL1IL(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019IlILil.InterfaceC1200LLlI1
    public final void IL1Iii(Bundle bundle, InterfaceC0021 interfaceC0021) {
        Parcel parcelM990Ll1 = m990Ll1();
        l.I1I(parcelM990Ll1, bundle);
        parcelM990Ll1.writeStrongBinder(interfaceC0021);
        m991lIiI(6, parcelM990Ll1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019IlILil.InterfaceC1200LLlI1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void mo996IL(Bundle bundle, llI lli2) {
        Parcel parcelM990Ll1 = m990Ll1();
        l.I1I(parcelM990Ll1, bundle);
        parcelM990Ll1.writeStrongBinder(lli2);
        m991lIiI(3, parcelM990Ll1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019IlILil.InterfaceC1200LLlI1
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void mo997lLi1LL(Bundle bundle, llI lli2) {
        Parcel parcelM990Ll1 = m990Ll1();
        l.I1I(parcelM990Ll1, bundle);
        parcelM990Ll1.writeStrongBinder(lli2);
        m991lIiI(2, parcelM990Ll1);
    }
}
