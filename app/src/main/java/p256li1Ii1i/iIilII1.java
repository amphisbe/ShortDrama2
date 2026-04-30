package p256li1Ii1i;

import L1ii1.InterfaceC1231il;
import android.content.Context;
import p176lIli1lL.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iIilII1 implements InterfaceC1231il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f33702I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f33703IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f33704ILil;

    public static li11 I1I(Context context, String str, int i) {
        return new li11(context, str, i);
    }

    public static iIilII1 IL1Iii(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3) {
        return new iIilII1(iL1Iii, iL1Iii2, iL1Iii3);
    }

    @Override // p176lIli1lL.IL1Iii
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public li11 get() {
        return I1I((Context) this.f33703IL1Iii.get(), (String) this.f33704ILil.get(), ((Integer) this.f33702I1I.get()).intValue());
    }

    public iIilII1(IL1Iii iL1Iii, IL1Iii iL1Iii2, IL1Iii iL1Iii3) {
        this.f33703IL1Iii = iL1Iii;
        this.f33704ILil = iL1Iii2;
        this.f33702I1I = iL1Iii3;
    }
}
