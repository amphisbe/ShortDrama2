package p104iLiliI;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.ILil;

/* JADX INFO: renamed from: iLiliI丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3372il implements InterfaceC3371ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f30148IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final TaskCompletionSource f30149ILil;

    @Override // p104iLiliI.InterfaceC3371ILl
    public boolean IL1Iii(Exception exc) {
        this.f30149ILil.trySetException(exc);
        return true;
    }

    public C3372il(Lil lil, TaskCompletionSource taskCompletionSource) {
        this.f30148IL1Iii = lil;
        this.f30149ILil = taskCompletionSource;
    }

    @Override // p104iLiliI.InterfaceC3371ILl
    public boolean ILil(ILil iLil) {
        if (iLil.ILL() && !this.f30148IL1Iii.m10290lLi1LL(iLil)) {
            this.f30149ILil.setResult(Ll1.IL1Iii().ILil(iLil.ILil()).mo10286IL(iLil.I1I()).I1I(iLil.mo6715IiL()).IL1Iii());
            return true;
        }
        return false;
    }
}
