package p017IiLi;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.FirebaseNetworkException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iIi1 implements OnFailureListener {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ LlLI1 f21493IL1Iii;

    public iIi1(LlLI1 llLI1) {
        this.f21493IL1Iii = llLI1;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        if (exc instanceof FirebaseNetworkException) {
            llL1ii.f341IiL.v("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            this.f21493IL1Iii.f338.m466IL();
        }
    }
}
