package p017IiLi;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: renamed from: Ii丨丨Li.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC0014 {
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract Task mo469IL(String str);

    public static Task IL1Iii(IIi iIi, RecaptchaAction recaptchaAction, String str, Continuation continuation) {
        Task taskILil = iIi.ILil(str, Boolean.FALSE, recaptchaAction);
        return taskILil.continueWithTask(continuation).continueWithTask(new llI(str, iIi, recaptchaAction, continuation));
    }

    public final Task I1I(final FirebaseAuth firebaseAuth, final String str, final RecaptchaAction recaptchaAction, String str2) {
        final Continuation continuation = new Continuation() { // from class: Ii丨丨Li.l1IIi1丨
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                AbstractC0014 abstractC0014 = this.f21506IL1Iii;
                if (task.isSuccessful()) {
                    return abstractC0014.mo469IL((String) task.getResult());
                }
                ((Exception) Preconditions.checkNotNull(task.getException())).getMessage();
                return abstractC0014.mo469IL("NO_RECAPTCHA");
            }
        };
        IIi iIiLlI = firebaseAuth.llI();
        return (iIiLlI == null || !iIiLlI.Ilil(str2)) ? mo469IL(null).continueWithTask(new Continuation() { // from class: Ii丨丨Li.丨丨LLlI1
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return AbstractC0014.ILil(recaptchaAction, firebaseAuth, str, continuation, task);
            }
        }) : IL1Iii(iIiLlI, recaptchaAction, str, continuation);
    }

    public static /* synthetic */ Task ILil(RecaptchaAction recaptchaAction, FirebaseAuth firebaseAuth, String str, Continuation continuation, Task task) {
        if (task.isSuccessful()) {
            return Tasks.forResult(task.getResult());
        }
        Exception exc = (Exception) Preconditions.checkNotNull(task.getException());
        if (zzadg.zzd(exc)) {
            if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                String.valueOf(recaptchaAction);
            }
            if (firebaseAuth.llI() == null) {
                firebaseAuth.m6475l(new IIi(firebaseAuth.I1I(), firebaseAuth));
            }
            return IL1Iii(firebaseAuth.llI(), recaptchaAction, str, continuation);
        }
        String.valueOf(recaptchaAction);
        exc.getMessage();
        return Tasks.forException(exc);
    }
}
