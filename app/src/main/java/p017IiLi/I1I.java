package p017IiLi;

import android.app.Activity;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.android.gms.internal.p086firebaseauthapi.zzaep;
import com.google.android.gms.internal.p086firebaseauthapi.zzafb;
import com.google.android.gms.internal.p086firebaseauthapi.zzagh;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final I1I f21453I1I = new I1I();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String f21454ILil = "I1I";

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f21455IL1Iii;

    public static I1I IL1Iii() {
        return f21453I1I;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m441L11I(Exception exc) {
        if (exc instanceof FirebaseAuthMissingActivityForRecaptchaException) {
            return true;
        }
        return (exc instanceof FirebaseAuthException) && ((FirebaseAuthException) exc).getErrorCode().endsWith("UNAUTHORIZED_DOMAIN");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m443IiL(final FirebaseAuth firebaseAuth, String str, final Activity activity, boolean z, boolean z2, final iI1iI ii1ii, final TaskCompletionSource taskCompletionSource) {
        if (!z || z2) {
            m444iILLL1(firebaseAuth, ii1ii, activity, taskCompletionSource);
        } else {
            (!TextUtils.isEmpty(this.f21455IL1Iii) ? Tasks.forResult(new zzagh(this.f21455IL1Iii)) : firebaseAuth.Lil()).continueWithTask(firebaseAuth.m6457IIiI(), new iIilII1(this, str, IntegrityManagerFactory.create(firebaseAuth.I1I().m6751Ll1()))).addOnCompleteListener(new OnCompleteListener() { // from class: Ii丨丨Li.丨lL
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f21531IL1Iii.Ilil(taskCompletionSource, firebaseAuth, ii1ii, activity, task);
                }
            });
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m444iILLL1(FirebaseAuth firebaseAuth, iI1iI ii1ii, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task task;
        if (activity == null) {
            taskCompletionSource.setException(new FirebaseAuthMissingActivityForRecaptchaException());
            return;
        }
        LL1IL.m453IL(firebaseAuth.I1I().m6751Ll1(), firebaseAuth);
        Preconditions.checkNotNull(activity);
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (iIlLiL.IL1Iii().Ilil(activity, taskCompletionSource2)) {
            new zzaep(firebaseAuth, activity).zza();
            task = taskCompletionSource2.getTask();
        } else {
            task = Tasks.forException(zzadg.zza(new Status(17057, "reCAPTCHA flow already in progress")));
        }
        task.addOnSuccessListener(new ili11(this, taskCompletionSource)).addOnFailureListener(new li11(this, taskCompletionSource));
    }

    public final Task ILil(final FirebaseAuth firebaseAuth, final String str, final Activity activity, final boolean z, boolean z2, boolean z3, final RecaptchaAction recaptchaAction) {
        boolean z4;
        IiL iiL = (IiL) firebaseAuth.m6471lLi1LL();
        final iI1iI ii1iiM464IL = iI1iI.m464IL();
        if (!zzafb.zza(firebaseAuth.I1I()) && !iiL.Ilil()) {
            iiL.I1I();
            if (!z2 && !iiL.I1I()) {
                z4 = false;
            } else {
                z4 = true;
            }
            boolean z5 = z4;
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            Task taskI1I = ii1iiM464IL.I1I();
            if (taskI1I != null) {
                if (taskI1I.isSuccessful()) {
                    return Tasks.forResult(new iILilI().mo463IL((String) taskI1I.getResult()).IL1Iii());
                }
                taskI1I.getException().getMessage();
            }
            if (!z5 && !z3) {
                Task taskM6474il = firebaseAuth.m6474il();
                final boolean z6 = false;
                OnCompleteListener onCompleteListener = new OnCompleteListener() { // from class: Ii丨丨Li.L11丨
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        this.f21472IL1Iii.m445lLi1LL(taskCompletionSource, firebaseAuth, recaptchaAction, str, activity, z, z6, ii1iiM464IL, task);
                    }
                };
                taskCompletionSource = taskCompletionSource;
                taskM6474il.addOnCompleteListener(onCompleteListener);
            } else {
                m443IiL(firebaseAuth, str, activity, z, z5, ii1iiM464IL, taskCompletionSource);
            }
            return taskCompletionSource.getTask();
        }
        return Tasks.forResult(new iILilI().IL1Iii());
    }

    public final /* synthetic */ void Ilil(TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, iI1iI ii1ii, Activity activity, Task task) {
        if (task.isSuccessful() && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            taskCompletionSource.setResult(new iILilI().ILil(((IntegrityTokenResponse) task.getResult()).token()).IL1Iii());
            return;
        }
        if (task.getException() != null) {
            task.getException().getMessage();
        }
        m444iILLL1(firebaseAuth, ii1ii, activity, taskCompletionSource);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final /* synthetic */ void m445lLi1LL(TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, RecaptchaAction recaptchaAction, String str, Activity activity, boolean z, boolean z2, iI1iI ii1ii, Task task) {
        if (!task.isSuccessful()) {
            task.getException().getMessage();
        }
        if (firebaseAuth.llI() != null && firebaseAuth.llI().Ilil("PHONE_PROVIDER")) {
            firebaseAuth.llI().ILil(firebaseAuth.m6460IiL(), Boolean.FALSE, recaptchaAction).addOnSuccessListener(new I1L11L(this, taskCompletionSource)).addOnFailureListener(new ILLIi(this, firebaseAuth, str, activity, z, z2, ii1ii, taskCompletionSource));
        } else {
            m443IiL(firebaseAuth, str, activity, z, z2, ii1ii, taskCompletionSource);
        }
    }
}
