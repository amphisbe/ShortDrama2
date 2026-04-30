package LLlIiil;

import com.google.firebase.auth.FirebaseAuth;
import java.util.Iterator;

/* JADX INFO: renamed from: LLlIiil.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class iILLl implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ FirebaseAuth f1675ill;

    public iILLl(FirebaseAuth firebaseAuth) {
        this.f1675ill = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f1675ill.f7217IL.iterator();
        if (it.hasNext()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
            throw null;
        }
    }
}
