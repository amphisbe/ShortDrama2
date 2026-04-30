package p017IiLi;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.internal.zzbw;

/* JADX INFO: renamed from: Ii丨丨Li.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LIll implements Continuation {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ RecaptchaAction f21478IL1Iii;

    public LIll(IIi iIi, RecaptchaAction recaptchaAction) {
        this.f21478IL1Iii = recaptchaAction;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            return ((RecaptchaTasksClient) task.getResult()).executeTask(this.f21478IL1Iii);
        }
        Exception exc = (Exception) Preconditions.checkNotNull(task.getException());
        if (exc instanceof zzbw) {
            if (Log.isLoggable("RecaptchaHandler", 4)) {
                exc.getMessage();
            }
            return Tasks.forResult("");
        }
        return Tasks.forException(exc);
    }
}
