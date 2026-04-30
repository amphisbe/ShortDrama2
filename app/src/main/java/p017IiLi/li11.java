package p017IiLi;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuthException;

/* JADX INFO: renamed from: Ii丨丨Li.l丨丨i11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class li11 implements OnFailureListener {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f21524IL1Iii;

    public li11(I1I i1i, TaskCompletionSource taskCompletionSource) {
        this.f21524IL1Iii = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        String unused = I1I.f21454ILil;
        String.format("Failed to get reCAPTCHA token with error [%s]- calling backend without app verification", exc.getMessage());
        if ((exc instanceof FirebaseAuthException) && ((FirebaseAuthException) exc).getErrorCode().endsWith("UNAUTHORIZED_DOMAIN")) {
            this.f21524IL1Iii.setException(exc);
        } else {
            this.f21524IL1Iii.setResult(new iILilI().IL1Iii());
        }
    }
}
