package p019IlILil;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class LLL extends LlIl {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final /* synthetic */ iILLL1 f588L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f589ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ LlIl f590;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LLL(iILLL1 iilll1, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, LlIl llIl2) {
        super(taskCompletionSource);
        this.f589ill = taskCompletionSource2;
        this.f590 = llIl2;
        Objects.requireNonNull(iilll1);
        this.f588L11 = iilll1;
    }

    @Override // p019IlILil.LlIl
    public final void b() {
        iILLL1 iilll1 = this.f588L11;
        synchronized (iilll1.f602lLi1LL) {
            try {
                iILLL1.LlLI1(iilll1, this.f589ill);
                if (iilll1.f598Ll1.getAndIncrement() > 0) {
                    iilll1.f21763ILil.m994IL("Already connected to the service.", new Object[0]);
                }
                iILLL1.m1006lIlii(iilll1, this.f590);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
