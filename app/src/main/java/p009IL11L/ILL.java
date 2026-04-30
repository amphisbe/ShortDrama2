package p009IL11L;

import L1ii1.InterfaceC1231il;
import android.content.Context;
import p176lIli1lL.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILL implements InterfaceC1231il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f21253IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f21254ILil;

    public static C1162il I1I(Context context, Object obj) {
        return new C1162il(context, (IiL) obj);
    }

    public static ILL IL1Iii(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        return new ILL(iL1Iii, iL1Iii2);
    }

    @Override // p176lIli1lL.IL1Iii
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public C1162il get() {
        return I1I((Context) this.f21253IL1Iii.get(), this.f21254ILil.get());
    }

    public ILL(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        this.f21253IL1Iii = iL1Iii;
        this.f21254ILil = iL1Iii2;
    }
}
