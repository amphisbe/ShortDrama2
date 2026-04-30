package p272IiI1l;

import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public llL1ii f33999IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f34000ILil = new HashSet(20);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f33998I1I = new HashMap(20);

    public void ILil(IL il2) {
        synchronized (il2.f20365LIl) {
            il2.f20365LIl.notifyAll();
        }
    }

    public I1I(llL1ii lll1ii) {
        this.f33999IL1Iii = lll1ii;
    }

    public void IL1Iii(IL il2) {
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (this) {
            try {
                IL1Iii.IL1Iii(this.f33998I1I.get(threadCurrentThread));
                if (il2.L1li1() != null) {
                    ILil(il2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
