package p017IiLi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LlLI1 implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f337ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ llL1ii f338;

    public LlLI1(llL1ii lll1ii, String str) {
        this.f338 = lll1ii;
        this.f337ill = Preconditions.checkNotEmpty(str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(lLi1LL.m6746ILl(this.f337ill));
        if (firebaseAuth.m6459IL() != null) {
            Task taskILil = firebaseAuth.ILil(true);
            llL1ii.f341IiL.v("Token refreshing started", new Object[0]);
            taskILil.addOnFailureListener(new iIi1(this));
        }
    }
}
