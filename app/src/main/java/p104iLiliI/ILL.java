package p104iLiliI;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILL implements InterfaceC3371ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final TaskCompletionSource f30140IL1Iii;

    @Override // p104iLiliI.InterfaceC3371ILl
    public boolean IL1Iii(Exception exc) {
        return false;
    }

    public ILL(TaskCompletionSource taskCompletionSource) {
        this.f30140IL1Iii = taskCompletionSource;
    }

    @Override // p104iLiliI.InterfaceC3371ILl
    public boolean ILil(ILil iLil) {
        if (!iLil.m6722Ll1() && !iLil.ILL() && !iLil.m6723L11I()) {
            return false;
        }
        this.f30140IL1Iii.trySetResult(iLil.mo6714IL());
        return true;
    }
}
