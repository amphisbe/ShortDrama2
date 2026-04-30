package p017IiLi;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class llI implements Continuation {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ RecaptchaAction f21514I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ String f21515IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ IIi f21516ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ Continuation f340IL;

    public llI(String str, IIi iIi, RecaptchaAction recaptchaAction, Continuation continuation) {
        this.f21515IL1Iii = str;
        this.f21516ILil = iIi;
        this.f21514I1I = recaptchaAction;
        this.f340IL = continuation;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (!task.isSuccessful() && zzadg.zzc((Exception) Preconditions.checkNotNull(task.getException()))) {
            Log.isLoggable("RecaptchaCallWrapper", 4);
            return this.f21516ILil.ILil(this.f21515IL1Iii, Boolean.TRUE, this.f21514I1I).continueWithTask(this.f340IL);
        }
        return task;
    }
}
